# [2301C – Learning Bitwise Operations](https://codeforces.com/contest/2301/problem/C)

Process bits from 19 down to 0. At each bit, partition the current candidates by whether that bit is set. Recurse on each group of size at least $k$ and take the smaller available cost. If neither group qualifies, pay for the current bit and recurse on the entire current list.

## Proof of correctness

A bit contributes to the penalty exactly when the chosen elements disagree there. If they agree, the OR and AND have the same bit. If they disagree, the OR has a 1 and the AND has a 0.

Let $F(b,A)$ be the minimum penalty from bits $b$ through $0$ over all choices of $k$ elements from $A$, where $|A| \ge k$. We prove by induction on the number of remaining bits that `getCost(b, A, k)` returns $F(b,A)$.

With no bits left, $F(-1,A)=0$, as returned by the base case. For $b \ge 0$, assume the recursive calls correctly minimize the penalty on the lower bits. Partition $A$ into $A_0$ and $A_1$ according to bit $b$.

- **At least one group has size $k$ or greater.** Choosing entirely within such a group costs at most $2^b-1$, the sum of all lower bit weights. Any choice using both groups costs at least $2^b$. Hence every optimum lies entirely within a qualifying group. The algorithm considers each such group and takes the minimum of its recursive costs, so it finds the optimum even when both groups qualify.
- **Both groups have fewer than $k$ elements.** Every choice of $k$ elements from $A$ uses both groups and pays $2^b$. Since this cost is the same for every choice, all choices remain eligible when minimizing the lower bits. Thus $F(b,A)=2^b+F(b-1,A)$, exactly what the algorithm returns.

Both cases preserve the optimum, so the initial call on bit 19 and the full input minimizes the entire penalty.

## Complexity

At each depth, the candidate lists are disjoint by input position. A call either splits its list into disjoint children or passes the whole list to a single child. Each depth therefore processes at most $n$ elements. For $B$ bits, the running time is $O(nB)$ and the lists retained along a recursion path use at most $O(nB)$ auxiliary space. Here $B=20$, so both bounds are linear in $n$.
