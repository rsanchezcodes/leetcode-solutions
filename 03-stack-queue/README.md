# 03 · Stack & Queue

## What this pattern covers

Using stacks to solve nesting, matching, and "next element that satisfies X" problems, and queues to process by level or in arrival order.

## What to recognize in the problem statement

- Mentions **parentheses, brackets, or braces** that need to be validated or matched.
- Asks for the "next greater/smaller element" of each position (monotonic stack).
- Something needs to be **undone** in reverse order of recent operations (undo, expression evaluation).
- Asks to process something **level by level** (this usually connects to BFS in trees/graphs, folder 05) — there the queue is the underlying structure.

## Extended notes

<!-- Link to the corresponding note in Obsidian/Zettelkasten, if any -->

## Solved problems

| # LeetCode | Name | Language | Time complexity | Space complexity | Notes |
|---|---|---|---|---|---|
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Java | O(n) | O(n) | Stack of expected closing brackets (map opening → closing), early return on mismatch and empty-stack guard before peek() |
| 402 | [Remove K Digits](https://leetcode.com/problems/remove-k-digits/) | Java | O(n) | O(n) | Stack of digits waiting for a smaller one to be popped (greedy). If removals remain, pop the top of the stack. Leading zeros are removed from the bottom of the deque in O(1) |
| 496 | [Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) | Java | O(m + n) | O(n) | Monotonic stack of numbers waiting for the next greater number. Used hashMap to map each number with the next grater, achieving O(1) lookups |
| 503 | [Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/) | Java | O(n) | O(n) | Monotonic stack of indices waiting for the next greater number. The circular part is handled doing a second pass that only pops from the stack, no push is done |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Python | O(n) | O(n) | Monotonic stack of indices waiting for a warmer day; brute force would be O(n^2) |