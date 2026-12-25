// 496.nextGreaterElementI

// Problem: Next Greater Element I (https://leetcode.com/problems/next-greater-element-i/)
// Pattern: Monotonic Stack + HashMap
// Complexity: O(m + n) time, O(n) space (m = nums1.length, n = nums2.length)
// First attempt vs. final solution: the first attempt stored the answers for
// nums2 by index, so each nums1 value would have needed a linear search in
// nums2, O(m * n). Since all values are unique, the final version maps each
// value to its next greater element, giving O(1) average lookups, and the
// stack holds values instead of indices.


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Solution {

	public int[] nextGreaterElement(int[] nums1, int[] nums2) {
		
		Deque<Integer> stack = new ArrayDeque<>();
		Map<Integer, Integer> map = new HashMap<>();
		
		
        for (Integer num : nums2) {
        	        	
        	while (!stack.isEmpty() && num > stack.peek()) {
        		map.put(stack.pop(), num);
        	}
           
        	stack.push(num);
        }
	
        int[] answer = new int[nums1.length];
        
        for (int i = 0; i < nums1.length; i++) {
        	
        	answer[i] = map.getOrDefault(nums1[i], -1);
        }
        
        return answer;
    }
	
}