# [706C — Hard problem](https://codeforces.com/problemset/problem/706/C)

**Keep the cheapest sorted prefix for each orientation of its last string.** The last string sets the lexicographical lower bound for the next one. Two sorted prefixes ending in the same string admit exactly the same continuations.

For example, suppose the first two strings are `ba` and `ac`, and reversing the first costs 5. The cheapest one-string prefix is `ba`, which costs 0. But only `ab` allows us to append `ac` unchanged. We need to keep both possibilities until we know which ones can be extended.

## States and transitions

Use zero-based indices. Let $a_i$ be the original string, $r_i$ its reversal and $c_i$ its reversal cost. For a prefix of **length** $k$, define

- $P(k)$ as the minimum cost of sorting the prefix with its last string unchanged.
- $S(k)$ as the minimum cost of sorting the prefix with its last string reversed.

An impossible state has cost $\infty$. To extend a prefix of length $k$, consider each row of the table whose predecessor is reachable and whose comparison holds.

| Predecessor | Required comparison | Candidate cost | New state |
| --- | --- | --- | --- |
| $P(k)$ | $a_{k-1}\le a_k$ | $P(k)$ | $P(k+1)$ |
| $S(k)$ | $r_{k-1}\le a_k$ | $S(k)$ | $P(k+1)$ |
| $P(k)$ | $a_{k-1}\le r_k$ | $P(k)+c_k$ | $S(k+1)$ |
| $S(k)$ | $r_{k-1}\le r_k$ | $S(k)+c_k$ | $S(k+1)$ |

Take the minimum candidate for each new state. If there are no candidates for a state, its value is $\infty$.

## Proof of correctness

We prove by induction on $k$ that the recurrence computes both minimum costs, including $\infty$ exactly when a state is impossible.

**Base case.** A single string is sorted in either orientation. Leaving it unchanged costs $0$ and reversing it costs $c_0$, so $P(1)=0$ and $S(1)=c_0$.

**Inductive step.** Assume both costs are correct for some $1\le k<n$. Fix either orientation of string $k$. Appending it costs $0$ if unchanged or $c_k$ if reversed.

Take any valid ordering of the first $k+1$ strings with this final orientation. Removing the last string leaves a sorted prefix in one of the two predecessor states. By the induction hypothesis, we can replace that prefix with a minimum-cost prefix in the same state. Its last string is identical, so the comparison with the appended string still holds. The replacement cannot increase the total cost.

Thus the recurrence considers a candidate at least as cheap as every valid ordering of the chosen orientation. Conversely, each finite candidate is attainable by taking a prefix that realizes the predecessor minimum and appending the chosen string. The table checks exactly the one new adjacent comparison. If no candidate exists, no valid ordering can have that final orientation.

This proves both states correct for length $k+1$. By induction, they are correct for length $n$. Every solution ends in one of the two orientations, so the answer is $\min\{P(n),S(n)\}$, or $-1$ if both are infinite.

## Implementation

[Main.java](Main.java) stores $P(k)$ in `noSwap` and $S(k)$ in `swap`. It computes all four candidates before replacing either state. It uses `Long.MAX_VALUE` for infinity and checks reachability before adding a cost, avoiding overflow.

If both states become impossible, every longer prefix is also impossible. The implementation continues reading the input and prints the result once at the end.

Let $L$ be the sum of the string lengths and $M$ the longest length. Each string is reversed once and participates in a constant number of adjacent comparisons. The running time is $O(L)$, with $O(1)$ DP storage, $O(M)$ working space for strings and $O(n)$ storage for the costs.
