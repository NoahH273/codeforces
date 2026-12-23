# [478B — Random Teams](https://codeforces.com/contest/478/problem/B)

A team of size $t$ contributes $f(t)=\binom{t}{2}=t(t-1)/2$ pairs. Adding a participant creates $t$ pairs, and removing one destroys $t-1$ pairs. Only the affected teams change their contributions.

## Proof by exchange

Fix $n$ participants and $m$ nonempty teams, with $1\le m\le n$. There are finitely many valid distributions, so both extrema exist.

### Maximum

Suppose a maximizing distribution has two teams of sizes $a\ge b\ge2$. Move one participant from the smaller team to the larger one. Both teams remain nonempty, and the total number of pairs changes by

$$
\Delta=a-(b-1)\ge1.
$$

This contradicts maximality. Thus at most one team can have more than one participant. Reserving one participant for each of the other $m-1$ teams leaves $n-m+1$ for that team. This distribution is feasible even when $n=m$, so

$$
P_{\max}=f(n-m+1).
$$

### Minimum

Suppose a minimizing distribution has two teams of sizes $a$ and $b$ with $b\ge a+2$. Move one participant from the larger team to the smaller one. The change is

$$
\Delta=a-(b-1)\le-1.
$$

This contradicts minimality. Hence all team sizes differ by at most one. Write $n=qm+r$ with $0\le r<m$. If the smallest team has size $u$, then $u\le n/m<u+1$ because every team has size $u$ or $u+1$ and at least one has size $u$. Thus $u=\lfloor n/m\rfloor=q$. Giving every team $q$ participants leaves $r$ participants, each of whom must join a different team.

This fixes the team sizes up to order, and the distribution is feasible since $q\ge1$. Therefore

$$
P_{\min}=(m-r)f(q)+rf(q+1).
$$

## Alternative proof by induction

Why does choosing the best next team work globally? A distribution with more pairs can have a cheaper next move. For example, $(4,4,2)$ has 13 pairs and can add two pairs, while $(4,3,3)$ has 12 pairs and can add three. Both reach 15. Comparing the costs of the next moves alone misses the difference in starting totals.

Fix $m$. Let $M(k)$ and $F(k)$ denote the maximum and minimum pair counts for $k$ participants. We prove that the concentrated and balanced distributions above attain these values for every $k\ge m$.

**Base case.** At $k=m$, every team is a singleton. Both distributions give zero pairs.

**Inductive hypothesis.** Assume the two proposed distributions attain $M(k)$ and $F(k)$. To bound an arbitrary distribution of $k+1$ participants, we can remove someone from a team of size at least two. The remaining distribution is valid, so its pair count lies between $F(k)$ and $M(k)$ even if it attains neither.

### Maximum step

Every team among $k+1$ participants has size at most $k-m+2$, since the other $m-1$ teams must be nonempty. Removing someone from a largest team therefore destroys at most $k-m+1$ pairs. The remaining teams have at most $M(k)$ pairs, giving

$$
M(k+1)\le M(k)+k-m+1.
$$

By the inductive hypothesis, we can start with $M(k)$ pairs and a team of size $k-m+1$. Adding someone to that team creates exactly $k-m+1$ pairs. This attains the bound and preserves the proposed distribution.

### Minimum step

Write $k=qm+r$ with $0\le r<m$. In any distribution of $k+1$ participants, a largest team has size at least $q+1$. Otherwise the teams could hold at most $qm<k+1$ participants.

Removing someone from that team destroys at least $q$ pairs. At least $F(k)$ pairs remain, so the original distribution had at least $F(k)+q$ pairs. Thus

$$
F(k+1)\ge F(k)+q.
$$

By the inductive hypothesis, a balanced distribution attains $F(k)$. It has $m-r\ge1$ teams of size $q$. Adding someone to one of them creates exactly $q$ pairs and keeps the sizes balanced. This attains the bound and completes the induction.

**The key step** is to bound every possible final distribution before showing that the greedy choice reaches the bound. We never need to assume that removing someone leaves an optimal distribution.

## Implementation

[Main.java](Main.java) evaluates the two formulas in $O(1)$ time and $O(1)$ auxiliary space. The helper returns a count of pairs. In Java, promote one factor to `long` **before** multiplying. For $t=10^9$, the product $t(t-1)$ fits in a `long` but overflows an `int` before division by two.
