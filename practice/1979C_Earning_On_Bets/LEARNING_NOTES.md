# [1979C — Earning on Bets](https://codeforces.com/problemset/problem/1979/C)

Let $L=\operatorname{lcm}(k_1,\ldots,k_n)$. Bet $x_i=L/k_i$ on outcome $i$ so that every outcome pays exactly $L$. Print these bets if their total is strictly less than $L$. Otherwise print `-1`.

## Proof of correctness

Write $R=\sum_{i=1}^n 1/k_i$. We show that a winning distribution exists exactly when $R<1$.

**Necessity.** Consider any winning distribution of bets $b_1,\ldots,b_n$ with total $S=\sum_i b_i>0$. For every outcome $i$, the payout must satisfy $k_i b_i>S$, so $b_i>S/k_i$. Summing these inequalities gives

$$
S=\sum_i b_i > S\sum_i\frac{1}{k_i}=SR.
$$

Dividing by $S$ gives $R<1$. This bound applies even when the payouts differ.

**Sufficiency.** Each $k_i$ divides $L$, so each $x_i=L/k_i$ is a positive integer. Since every multiplier lies between $2$ and $20$, $L$ divides $\operatorname{lcm}(1,\ldots,20)=232792560$. Thus each bet lies within the allowed limit of $10^9$.

If $R<1$, the total cost is

$$
\sum_j x_j=L\sum_j\frac{1}{k_j}=LR<L=k_i x_i
$$

for every outcome $i$. The constructed bets therefore guarantee a profit. If the algorithm rejects the construction, then $LR\ge L$, so $R\ge1$. By necessity, no winning distribution exists.

## Implementation

Use a Java `long` for the total cost. Individual bets and payouts fit in an `int`, but their accumulated cost can overflow before the algorithm rejects an infeasible instance. A single comparison of the total against $L$ suffices because all payouts are equal.

With the given multiplier bound, the algorithm takes $O(n)$ time and $O(n)$ space for the arrays and output.
