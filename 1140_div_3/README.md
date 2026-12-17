Original contest: - 2:15 total - Solved A at 2:05:30 remaining, correct on first submission. - Solved B at 1:51:30 remaining, but got first submission rejected due to overflow errors. - Did not solve C, got the general algorithm but dealt with overflow errors that lead to unnecessarily complicating the approach.
Upsolving: - Upsolved C shortly after, mostly just correcting overflow errors and returning to the original approach. - Upsolved D a few days later, with the hint to compare 2^i to the geometric series of 2^j where 0 <= j <= i - 1.

Learning notes:
B/C: Calculate worst case answer and decide what data type is needed before implementing a solution. - Int max capacity: 2.15 _ 10^9, or 2^31 - 1. - Long max capacity: 9.22 _ 10^18, or 2^63 - 1. - If unsure, just use a long.
D: Use mathmatical facts to enforce structure on the problem. For this problem, - The current move is larger in magnitude than all previous moves combined => we pass over all points on the major axis we are moving on. - Due to the constraint, we can never reach the same point of the minor axis again, so after leaving an axis, those points become irrelevant.
