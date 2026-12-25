# [2304E — One-Step Shuffle](https://codeforces.com/contest/2304/problem/E)

**Keep the cheapest prefix for each possible last student.** The next student contributes one new absolute difference, so the last height determines how much it costs to extend the prefix.

For $[2,1,3]$, both orders of the first two students cost $1$. Appending $3$ to $[2,1]$ adds $2$, while appending it to $[1,2]$ adds only $1$. A single minimum for the prefix loses the information needed to distinguish these choices.

## Legal shuffles

Look at the first student in the row. They either stay in place or move one seat to the right. If they move, only the second student can fill the first seat, so the two must swap. Remove the first occupied seat or the swapped pair and repeat on the remaining row.

Thus every legal shuffle consists of disjoint adjacent swaps. Conversely, any collection of disjoint adjacent swaps is legal because each student moves at most one seat and every seat is filled exactly once.

## States

Use zero-based indices as in [Main.java](Main.java). Consider only shuffles within the prefix $a_0,\ldots,a_i$. Write $d(j,k)=|a_j-a_k|$.

| State | Minimum unevenness subject to | Last height |
| --- | --- | --- |
| $K_i$ | Student $i$ stays in place | $a_i$ |
| $S_i$ | Students $i-1$ and $i$ swap | $a_{i-1}$ |

These are columns 0 and 1 of the DP table. Within either state, replacing a prefix by a cheaper one preserves its last height. Any block appended entirely to its right therefore has the same connection cost. This is why two states suffice regardless of how many earlier swaps were made.

## Proof of correctness

We prove by strong induction that both states give the minimum unevenness under their respective constraints.

**Base cases.** With two students, either order has the same cost, so $K_1=S_1=d(0,1)$. This is also the answer when $n=2$.

With three students, keeping student 2 in place lets either of the first two students sit next to them. Swapping students 1 and 2 forces the order $[a_0,a_2,a_1]$. Hence

$$
\begin{aligned}
K_2 &= d(0,1)+\min\{d(0,2),d(1,2)\},\\
S_2 &= d(0,2)+d(2,1).
\end{aligned}
$$

**Inductive step.** Fix $i\ge 3$ and assume the states are correct for all shorter prefixes of length at least two.

**Keep student $i$ in place.** Removing the final student leaves a legal shuffle through $i-1$. Its last height is $a_{i-1}$ in state $K_{i-1}$ or $a_{i-2}$ in state $S_{i-1}$. Appending $a_i$ adds exactly one edge, giving

$$
K_i=\min\{K_{i-1}+d(i-1,i),\ S_{i-1}+d(i-2,i)\}.
$$

**Swap students $i-1$ and $i$.** The row ends in $[a_i,a_{i-1}]$. Removing that pair leaves a legal shuffle through $i-2$. Its last height is $a_{i-2}$ or $a_{i-3}$. Appending the pair adds the edge to $a_i$ and the fixed edge within the pair, giving

$$
S_i=\min\{K_{i-2}+d(i-2,i),\ S_{i-2}+d(i-3,i)\}+d(i,i-1).
$$

For each candidate, the induction hypothesis bounds the cost of the remaining prefix from below, and its state fixes the cost of the new edges. Conversely, take a prefix attaining that state's minimum and append the indicated student or pair. This is legal because the appended block uses only new positions. Every candidate is therefore attainable, and the two recurrences give the exact minima.

Every legal shuffle ends in one of these two ways, so the answer is $\min\{K_{n-1},S_{n-1}\}$.

## Implementation

The code stores each prefix in the row indexed by its **length modulo 2**. Before processing index $i$, row `i % 2` holds the prefix of length $i$, and row `(i + 1) % 2` holds the prefix of length $i-1$. The new length $i+1$ has the same parity as $i-1$, so both new costs are computed before overwriting that older row. The answer is in row `n % 2`.

Each step takes constant time. The algorithm uses $O(n)$ time and $O(1)$ DP space. The Java implementation stores $O(n)$ input data. A single difference is at most $10^9-1$, but the total can reach beyond the range of `int`, so accumulated costs use `long`.
