# [2304B — The Last Piece](https://codeforces.com/contest/2304/problem/B)

Start with the final square and read the diary backward. If the last entry is `L`, return $-1$. Otherwise start with $m=1$ and apply

$$
m\gets
\begin{cases}
2m+1 & \text{for S},\\
m+1 & \text{for L}.
\end{cases}
$$

## Proof of correctness

For a suffix $t$ of the diary, let $m(t)$ be the minimum initial length from which following $t$ can leave exactly one square. The reverse scan maintains this minimum for the suffix already processed.

Each split produces two positive integer lengths $p_s<p_\ell$. The original length equals their sum.

### Base case

The empty suffix requires length $1$. If the last operation keeps the longer piece, then $p_\ell=1$ would require an integer $0<p_s<1$, which is impossible for any starting length.

If the last operation keeps the shorter piece, then $p_s=1$ and $p_\ell\ge 2$. Splitting $3$ into $1$ and $2$ attains the minimum. Thus every feasible nonempty suffix requires length at least $3$.

### Inductive step

Assume the scan has computed $m=m(t)$ for a feasible nonempty suffix $t$. Prepend one operation. The piece kept by that operation must have some length $x\ge m$, since it must support all of $t$.

**Keep the shorter piece.** The discarded piece has length at least $x+1$, so every feasible starting length is at least

$$
x+(x+1)=2x+1\ge 2m+1.
$$

Splitting $2m+1$ into $m$ and $m+1$ attains this bound and leaves $m$ for $t$.

**Keep the longer piece.** The discarded piece has length at least $1$, so every feasible starting length is at least

$$
x+1\ge m+1.
$$

Splitting $m+1$ into $1$ and $m$ attains the bound because $m\ge3$.

Both updates preserve the minimum and leave it at least $3$. By induction, every diary ending in S is feasible and the reverse scan returns its minimum starting length. Every diary ending in L is impossible.

The key is to bound the cost for **every** feasible retained length $x\ge m$. Constructing the cheapest split for $x=m$ alone would leave open whether a larger retained piece could do better.
