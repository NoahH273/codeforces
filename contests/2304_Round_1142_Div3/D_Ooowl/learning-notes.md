# [2304D — Ooowl](https://codeforces.com/contest/2304/problem/D)

An owl subsequence consists of one or more copies of `o` followed by `w` and `l`. Choose how many replacements to reserve for the final two letters, then maximize the number of leading o's.

## Proof of correctness

Use zero-based indices. Let $i<j$ be the chosen positions of the w and l, and let $b\ge 0$ be the remaining replacement budget. Write $O(i)$ for the number of o's in the original prefix of length $i$, excluding position $i$.

### Best length for fixed positions

All leading o's must appear strictly before $i$. The prefix already contains $O(i)$ of them, and each replacement can add at most one. Only $i-O(i)$ positions in the prefix can be converted. Therefore the largest achievable number of leading o's is

$$
Q(i,b)=O(i)+\min(b,i-O(i))=\min(O(i)+b,i).
$$

This bound is attained by keeping every existing o and converting as many other prefix characters as the budget allows. If $Q(i,b)=0$, this pair gives no valid subsequence and contributes zero. Otherwise it contributes $Q(i,b)+2$.

### Why the rightmost feasible w is optimal

For fixed $b$, both $O(i)+b$ and $i$ are nondecreasing in $i$. Their minimum is also nondecreasing. Thus moving the w farther right can never reduce the best length, provided some l can still follow it.

Although $j$ does not appear in $Q$, it determines which positions $i$ are feasible. For example, with `owlowo` and $k=1$, the only original l is at index $2$. Changing the last character to l makes the w at index $4$ usable, increasing the best length from $3$ to $4$.

### Four choices for the final two letters

“Force” means reserving one replacement to put the required letter at a position of our choice. Skip a row if the budget is insufficient or the required positions do not exist.

| Choice | Rightmost feasible positions | Remaining budget |
| --- | --- | --- |
| Keep both | Last original w with an original l after it, followed by any such l | $k$ |
| Force w | Last original l at $j$, with $i=j-1$ | $k-1$ |
| Force l | Set $j=n-1$ and take the last original w strictly before it | $k-1$ |
| Force both | Set $i=n-2$ and $j=n-1$ | $k-2$ |

In each row the chosen $i$ is as large as the restrictions allow. Forcing w allows it to sit immediately before the last usable l. Forcing l at the end makes every earlier w eligible. When forcing both, the w can go no farther right than the penultimate position because the l still needs one position.

### Global optimality

Take any optimal subsequence and inspect its two final positions in the original string. Each position either already contains the required letter or needs a replacement. Choose the row that forces exactly the letters that need changing. The row leaves at least as much budget for the prefix as the optimal subsequence uses there, and its chosen w is at least as far right. By monotonicity, its candidate is at least as long as the optimum.

Conversely, every candidate is achievable. If a forced position already contains the desired letter, it costs nothing and we may leave the reserved replacement unused. The prefix construction uses at most the remaining budget. Thus no candidate exceeds the optimum, and taking their maximum gives the answer, with zero if all candidates are invalid.

### Connection to the scan

When an original l appears, the code checks the most recent w if it has changed since the preceding l. An unchanged w would give the same candidate again. The other three rows are evaluated after the scan. If the last character is w, forcing l there requires the **previous** w. The prefix counts also exclude any o occupying a position used for the final two letters.
