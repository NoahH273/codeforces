# [2304A — Tired Knights](https://codeforces.com/contest/2304/problem/A)

Let $M$ be the maximum initial strength. Return $M-1$ if either endpoint has strength $M$, and $M-2$ otherwise.

## Proof of correctness

For each position $i$, let $d_i$ be the number of nonempty sides of $i$ in the original array. Thus $d_i=1$ at an endpoint and $d_i=2$ in the interior. We claim that the optimal final strength is

$$
\max_{1\le i\le n}(a_i-d_i).
$$

### Upper bound

Consider any sequence of duels. Trace the final strength backward through each duel by following the larger of its two inputs, breaking ties arbitrarily. Since each duel returns $\max(x,y)-1$, tracing back to position $i$ through $t$ duels gives a final strength of $a_i-t$.

Each surviving group represents a contiguous interval of original positions because only adjacent groups can fight. A duel involving the group containing $i$ can extend that interval to the left or to the right, but never both at once. To cover the entire array, this group must therefore participate in at least $d_i$ duels. Hence

$$
a_i-t\le a_i-d_i\le \max_r(a_r-d_r).
$$

### Attaining the bound

Choose $i$ maximizing $a_i-d_i$. Reduce each nonempty side independently to one knight by repeatedly merging adjacent pairs. Then merge the group containing $i$ with each remaining neighbor.

If the current group has strength $x$, the next duel produces $\max(x,y)-1\ge x-1$. After $d_i$ such duels, the final strength is at least $a_i-d_i$. This meets the upper bound, even if a different knight wins a duel.

### Why scanning for the maximum is enough

If an endpoint has strength $M$, its score is $M-1$, the largest possible score. Otherwise every maximum is interior and scores $M-2$. Since strengths are integers, each endpoint has strength at most $M-1$ and therefore scores at most $M-2$.

This explains the tie handling in the code. The scan keeps the first maximum, which favors the left endpoint, and the final check also gives priority to the right endpoint.
