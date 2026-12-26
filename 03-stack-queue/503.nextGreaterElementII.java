// 503.nextGreaterElementII

// Problem: Next Greater Element II (https://leetcode.com/problems/next-greater-element-ii/)
// Pattern: Monotonic Stack (circular array)
// Complexity: O(n) time (amortized), O(n) space
// First attempt vs. final solution: the first attempt was already correct. The
// stack holds indices instead of values (unlike 496) because duplicates are
// allowed, so a value does not identify a single element. The circular part is
// handled with a second pass that only pops: indices still in the stack look for
// a greater element from the start of the array, and nothing is pushed again.

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {

	public int[] nextGreaterElements(int[] nums) {
		
		Deque<Integer> stack = new ArrayDeque<>();
		int[] answer = new int[nums.length];
		
		for (int i = 0; i < nums.length; i++) {
			
			answer[i] = -1;
			
			while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
				answer[stack.pop()] = nums[i];
			}
			
			stack.push(i);
		}
		
		for (int i = 0; i < nums.length; i++) {
			
			while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
				
				answer[stack.pop()] = nums[i];
				
			}
			
		}
		
        return answer;
    }
}