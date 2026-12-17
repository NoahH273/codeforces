# 1312C — Adding Powers

## Key Insights

### Geometric Series and Greedy Selection

For $k\geq 2$,

$$
\sum_{m=0}^{j-1}k^m=\frac{k^j-1}{k-1}<k^j.
$$

The sum of all smaller powers is less than the next power. Therefore, if a valid representation exists, the largest power not exceeding the remaining target must be included.

This allows us to greedily determine the unique subset of powers that sums to each element and use a boolean array to track previously used powers.

### Base-k Representation

Every nonnegative integer has a unique representation in base $k$:

$$
a=\sum_{j=0}^{m}d_jk^j,\qquad 0\leq d_j<k.
$$

The problem's constraints are therefore equivalent to requiring:

- Every digit of every element in base $k$ is either 0 or 1.
- No two elements have a 1 in the same digit position.

Instead of explicitly calculating powers, extract digits from right to left using:

```java
digit = num % k;
num /= k;
```

Modulo isolates the least significant digit, and integer division removes it. This generalizes binary digit extraction to any integer base $k\geq 2$.

## Complexity

- Time: $O(n\log_k M)$, where $M=\max(a)$.
- Auxiliary space: $O(\log_k M)$.

Since $M\leq 10^{16}$ and $k\geq 2$, there are at most 54 digit positions to consider.

## General Takeaway

When a problem involves sums of distinct exponential powers, consider reframing it using positional number representation. Properties of binary representation often generalize directly to arbitrary integer bases.
