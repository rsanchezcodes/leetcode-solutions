# 739.dailyTemperatures

# Problem: Daily Temperatures (https://leetcode.com/problems/daily-temperatures/)
# Pattern: Stack (monotonic stack of indices)
# Complexity: O(n) time (amortized), O(n) space
# First attempt vs. final solution: the first attempt pushed temperatures instead of indices, so the
# waiting distance was lost when popping, and it compared with >=, which wrongly resolved days with
# equal temperatures. The final version stores the indices of the days still waiting for a warmer one,
# recovers each temperature from its index, and writes i - j into an answer list pre-filled with zeros.
# Each index is pushed once and popped at most once, so the nested while is still O(n) overall.

class Solution(object):
    def dailyTemperatures(self, temperatures: list[int]) -> list[int]:

        stack = []
        answer = [0]*len(temperatures)
        
        for i in range(len(temperatures)):
            while stack and temperatures[i] > temperatures[stack[-1]]:
                answer[stack[-1]] = i - stack[-1]
                stack.pop()

            stack.append(i)

        return answer
        
        