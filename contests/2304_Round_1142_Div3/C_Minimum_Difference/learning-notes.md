# [2304C — Minimum Difference](https://codeforces.com/contest/2304/problem/C)

**Start with the smallest possible range.** Shifting every number up by one adds $n$ to the sum and leaves the range unchanged. Only the remainder can force a wider range.

## Construction

Sort the $n$ distinct positive integers as $a_1 < \cdots < a_n$. Since $a_i \ge i$, the minimum possible sum is

$$
S=1+2+\cdots+n=\frac{n(n+1)}{2}.
$$

If $s<S$, print $-1$. Otherwise, write

$$
s-S=qn+r,\qquad 0\le r<n.
$$

Start with $1,2,\ldots,n$, add $q$ to every entry, then add one to the largest $r$ entries.

For $n=4$ and $s=21$, the extra amount is $21-10=2\cdot4+3$.

| Step | Values | Sum | Range |
| --- | --- | ---: | ---: |
| Start | 1, 2, 3, 4 | 10 | 3 |
| Shift every entry by 2 | 3, 4, 5, 6 | 18 | 3 |
| Increment the last 3 entries | 3, 5, 6, 7 | 21 | 4 |

The suffix matters. In a consecutive sequence, incrementing an entry while leaving its successor unchanged creates a duplicate.

## Proof of correctness

The construction adds exactly $qn+r$ to $S$, so the sum is $s$. Every value stays positive. Within the prefix and suffix, adjacent values still differ by one. If $r>0$, the difference at the boundary increases from one to two. Thus all $n$ values remain distinct.

The range is the sum of the $n-1$ adjacent differences. Each is at least one, so the range is at least $n-1$, with equality exactly when the numbers are consecutive.

**If $r=0$**, the constructed sequence is consecutive and attains this lower bound. This includes $n=1$.

**If $r>0$**, exactly one adjacent difference is two, so the range is $n$. A better solution would have to be consecutive. But every consecutive sequence of $n$ positive integers starts at some $1+t$ and has sum $S+nt$ for an integer $t\ge0$. This would make $s-S$ divisible by $n$, contradicting $r>0$. Hence the range $n$ is optimal.

## Implementation

[Main.java](Main.java) computes $q$ by integer division and uses the remaining difference $r$ to split the output into two loops. When $r>0$, the only skipped value is $q+n-r+1$. When $r=0$, the second loop is empty.

Printing the answer takes $O(n)$ time and $O(1)$ auxiliary space. An impossible case takes $O(1)$ time.
