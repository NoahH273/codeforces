# [2301B – Eating Contest](https://codeforces.com/contest/2301/problem/B)

## Approach

Alice wins immediately if the uranium is on the border. Otherwise, Alice wins exactly when $nm-5$ is odd.

## Proof of correctness

If the uranium is on the border, Alice can eat it on her first turn. Otherwise, it has four neighbors sharing a side with it. Call every slice other than the uranium and those four neighbors **safe**.

Eating a neighbor exposes the uranium and lets the opponent win immediately. Whenever a legal safe move exists, some optimal move is safe. If a winning move exists, it must be safe. If every move loses, a safe move is just as good as any other.

**A legal safe move always exists while a safe slice remains.** Suppose otherwise. Start at any remaining safe slice and walk in a straight line away from the uranium, increasing the Manhattan distance by one at each step. For example, move up if the starting slice is above the uranium and down otherwise. The distance starts at least two, so every position along the path inside the grid is safe.

Since no remaining safe slice is legal by assumption, each has four uneaten neighbors. Thus each step must lead to another uneaten safe slice. But the finite grid forces the path to reach a border, where the slice is legal. This contradiction proves the claim.

We may therefore choose optimal play for both players that consumes all $nm-5$ safe slices before exposing the uranium. A neighbor of the uranium is then legal because its outward side faces an empty position or the outside of the grid. Whoever moves next must expose the uranium and loses on the following turn.

If $nm-5$ is odd, Bob must expose the uranium and Alice wins. If it is even, Alice must expose it and Bob wins.
