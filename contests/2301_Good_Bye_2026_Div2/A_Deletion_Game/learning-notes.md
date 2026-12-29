# [2301A – Deletion Game](https://codeforces.com/contest/2301/problem/A)

## Approach

Let $S$ be the set of original numbers and let $A = \{x+y \mid x,y \in S\}$, allowing $x=y$. Store all pair sums in a hash set and count the elements of $S$ that belong to $A$.

## Proof of correctness

Every deletion uses two numbers still on the board. Both were present initially, so every erased number belongs to $S \cap A$. Thus at most $|S \cap A|$ numbers can be erased.

Now scan the strictly increasing input from $a_n$ down to $a_1$, erasing each $a_i \in A$. Write $a_i=x+y$ with $x,y \in S$. Since both addends are positive, each is strictly smaller than $a_i$. Neither has been processed yet, so both are still available, even if $x=y$. Hence every planned deletion is legal.

This achieves the upper bound $|S \cap A|$. The implementation can count in any order because it never changes either set.
