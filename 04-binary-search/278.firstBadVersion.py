# 278.firstBadVersion

# Problem: First Bad Version (https://leetcode.com/problems/first-bad-version/)
# Pattern: Binary Search (first position satisfying a monotonic condition)
# Complexity: O(log n) time, O(1) space
# First attempt vs. final solution: the first attempts, one recursive and one iterative, checked the
# versions one by one, which is O(n) and too slow for n up to 2^31 - 1. Since every version after a bad
# one is also bad, the final version uses binary search: a bad mid is kept as a candidate (right = mid)
# and a good mid is discarded (left = mid + 1), until a single candidate remains.

# The isBadVersion API is already defined for you.
# def isBadVersion(version: int) -> bool:

class Solution:
    def firstBadVersion(self, n: int) -> int:
        
        left, right = 1, n

        while left < right:
            
            mid = left + (right - left) // 2

            if isBadVersion(mid):
                right = mid
            else:
                left = mid + 1
        
        return left



    