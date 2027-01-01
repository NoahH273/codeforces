# [2301D – Blackboards](https://codeforces.com/problemset/problem/2301/D)

Sort both boards in nonincreasing order. Start with one pair, take each further pair while its sum is positive, then choose the best final adjustment.

## Proof of correctness

### What a group contributes

Split the moves into maximal groups of consecutive picks from one board. Let $x_j$ be the **original** value of the last element in group $j$, and set $x_0=0$.

At the start of group $j$, the chosen board has offset $+x_{j-1}$ from its original values and the other board has offset $-x_{j-1}$. This holds initially. If the original values picked in the group are $v_1,\ldots,v_r=x_j$, the score gained is

$$
(v_1+x_{j-1})+\sum_{i=2}^{r}(v_i-v_{i-1})=x_{j-1}+x_j.
$$

Subtracting this gain from the chosen board and adding it to the other leaves offsets $-x_j$ and $+x_j$, respectively. The next group switches boards, so the claim follows by induction. Over $k$ groups the total is

$$
2\sum_{j=1}^{k-1}x_j+x_k.
$$

### Why there are three final choices

Write the sorted boards as $a_1\ge\cdots\ge a_n$ and $b_1\ge\cdots\ge b_m$. Groups alternate, and both boards must be used. Hence $k=2p$ or $2p+1$ for some $1\le p\le\min(n,m)$.

On each board the coefficients are $2$ for ordinary group endings, $1$ for the final ending if present, and $0$ elsewhere. Assigning larger values to larger coefficients maximizes the score by pairwise exchange. Any such assignment is feasible: alternate the prescribed endings, placing every unused element before its board's first ending in that same group.

Start from the doubled sum $D_p=2\sum_{i=1}^{p}(a_i+b_i)$.

- With $2p$ groups, either board can finish. Reduce the coefficient of the smaller of $a_p,b_p$ from two to one.
- With $2p+1$ groups, one board starts and finishes. Its next value, $a_{p+1}$ or $b_{p+1}$, contributes once.

Thus the best score for $p$ pairs is

$$
F(p)=D_p+\max\bigl\{-\min(a_p,b_p),\ a_{p+1},\ b_{p+1}\bigr\},
$$

omitting unavailable entries.

### Why the greedy stopping point is optimal

Suppose another pair exists. Write its values as $x\ge y$ and let $c=\min(a_p,b_p)$. Both previous entries are at least $y$, so $c\ge y$.

**If $x+y>0$**, then $-c\le -y<x$. Stopping gives $F(p)=D_p+x$. Taking the pair and making $y$ the final ending gives at least

$$
F(p+1)\ge D_p+2x+y=F(p)+(x+y)>F(p).
$$

**If $x+y\le 0$**, making $y$ the final ending gives $D_p+2x+y\le D_p+x$. Any further single ending is at most $x$, and the pair adds $2(x+y)\le 0$. Thus every option at $p+1$ scores at most $D_p+x\le F(p)$.

Pair sums never increase. Starting at the mandatory first pair, the best score therefore increases through all positive additional pairs and cannot improve afterward. The algorithm returns a global maximum.

## Complexity

Sorting takes $O(n\log n+m\log m)$ time. The scan takes $O(\min(n,m))$ time and $O(1)$ extra space. The Java implementation uses $O(n+m)$ space overall, including the arrays and temporary sorting storage.
