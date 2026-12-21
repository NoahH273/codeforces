# [2292C – Finding Shapes in the Clouds](https://codeforces.com/contest/2292/problem/C)

**A string can be cleared exactly when its length is even and it contains `00` or `11`.**

## How to find the condition

Start with the smallest strings where a move can go wrong. In `1000`, deleting the last two zeros leaves `10`, which is stuck. Deleting positions 2 and 4 instead flips the middle zero and leaves `11`, which clears.

An equal adjacent pair is useful because we can **keep it while shrinking the rest of the string**. Deleting it immediately can lose the very property we need.

## Why the condition is necessary

Each move removes two characters, so an odd length can never reach zero.

If there is no equal adjacent pair, the string alternates. Every legal move preserves that pattern. Track each surviving character by how far it shifts left.

| Original location | Shift left | Bit flipped? |
| --- | --- | --- |
| Before the first deletion | 0 | No |
| Between the deletions | 1 | Yes |
| After the second deletion | 2 | No |

In an alternating pattern, moving one position changes the expected bit and moving two leaves it unchanged. The operation flips exactly the bits that switch position parity. Every survivor therefore matches the original pattern at its new index.

An even alternating string eventually reaches `01` or `10`. Neither has a legal move.

## Why the condition is sufficient

Use induction on even lengths. At length 2, the equal pair clears immediately.

**Length 4.** Pick an equal adjacent pair. If the other two bits match each other, delete the adjacent pair first and then the remaining pair. Otherwise the string has three copies of one bit and one of the other. Reversing the string or swapping 0 and 1 preserves solvability, so there are just two cases (1-based indices).

| String | Delete positions | Remaining string |
| --- | --- | --- |
| `0001` | 1 and 3 | `11` |
| `0010` | 2 and 4 | `00` |

**Even length n ≥ 6.** Protect an equal adjacent pair. Among the other n − 2 characters, at least two match by the pigeonhole principle. Delete those two. Because no endpoint can fall between the protected neighbors, the operation flips both or neither. They remain adjacent and equal, so the shorter string satisfies the induction hypothesis.

The two directions use different arguments. For an alternating string, **every** move preserves alternation. For a solvable string, we only need **one** move that preserves an equal pair until we reach a base case.

## Implementation and takeaway

Reject odd lengths. Otherwise scan neighboring characters and return YES on the first match, or NO if the scan finishes. This takes O(n) worst-case time, O(1) auxiliary space, and O(n) space including the input string.

When a simulation seems to require many choices, look for the smallest condition that separates winning and losing cases. Test it on small inputs, then ask whether you can preserve it while reducing the input to a case you already know how to solve.
