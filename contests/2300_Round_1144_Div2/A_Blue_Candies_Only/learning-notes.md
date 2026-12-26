# [2300A — Blue Candies Only](https://codeforces.com/contest/2300/problem/A)

## Approach

Scan from left to right. Whenever the previous candy is red, merge it with the current candy and treat the result as blue. If the last candy is still red after the scan, merge it with the blue candy to its left. Subtract one from the initial count for each merge.

## Proof of correctness

Let $k_1,\ldots,k_s$ be the lengths of the maximal runs of red candies in the original string. Each merge reduces the number of candies by one, so maximizing the final count is equivalent to minimizing the number of merges.

**Lower bound on merges.** Track each original red candy until its first merge. Every original red must participate in a merge, since otherwise it would still be red at the end.

Two untouched original reds from different runs can never become adjacent. Initially there is at least one candy between them. While both reds remain untouched, any merge affecting the interval between them replaces two candies inside it with one, so the interval stays nonempty. This holds even for $BB\to R$. The new red can participate in a later $RR\to B$ merge, but that merge consumes at most one untouched original red.

Consequently, a single merge can account for the first merge of at most two original reds, both from the same run. Run $i$ therefore requires at least $\lceil k_i/2\rceil$ distinct merges, and no such merge can count toward two different runs.

**Attainment.** The scan merges consecutive reds in pairs, using $\lfloor k_i/2\rfloor$ merges in run $i$. If the run has odd length, its last red merges with the next blue. If that red ends the string, it merges with the blue on its left. Such a neighbor exists because $n\ge 2$ and the preceding candy either was blue or came from a merged pair.

The scan thus leaves only blue candies and uses exactly $\lceil k_i/2\rceil$ merges per run. It attains the lower bound, so the maximum number of remaining candies is

$$
n-\sum_{i=1}^{s}\left\lceil\frac{k_i}{2}\right\rceil.
$$
