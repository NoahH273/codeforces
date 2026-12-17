# Codeforces Round 1140 (Div. 3)

## Original Contest

- **Duration:** 2:15 total.
- **A:** Solved at 2:05:30 remaining, correct on first submission.
- **B:** Solved at 1:51:30 remaining, but got first submission rejected due to overflow errors.
- **C:** Did not solve. Got the general algorithm but dealt with overflow errors that led to unnecessarily complicating the approach.

## Upsolving

- **C:** Upsolved shortly after, mostly just correcting overflow errors and returning to the original approach.
- **D:** Upsolved a few days later, with the hint to compare $2^i$ to the geometric series of $2^j$, where $0 \le j \le i-1$.

## Learning Notes

### B/C — Overflow

Calculate the worst-case answer and decide what data type is needed before implementing a solution.

- **`int` max capacity:** $2.15 \times 10^9$, or $2^{31}-1$.
- **`long` max capacity:** $9.22 \times 10^{18}$, or $2^{63}-1$.
- If unsure, just use a `long`.

### D — Mathematical Structure

Use mathematical facts to enforce structure on the problem. For this problem:

- The current move is larger in magnitude than all previous moves combined, so when reversing direction, we pass over all previously marked points on the major axis we are moving on.
- Due to the constraint, we can never reach the same coordinate on the minor axis again after leaving a line, so those points become irrelevant.
