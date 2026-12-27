// 402.removeKDigits

// Problem: Remove K Digits (https://leetcode.com/problems/remove-k-digits/)
// Pattern: Monotonic Stack + Greedy
// Complexity: O(n) time (amortized), O(n) space
// First attempt vs. final solution: the first attempt was correct, but it
// stripped leading zeros with deleteCharAt(0), which shifts the whole string
// each time, O(n^2) in the worst case ("1000...0"). The final version removes
// them from the bottom of the deque with removeLast(), O(1) each, and builds the
// result with pollLast(), so no reverse() is needed. It also compares chars
// directly instead of parsing each digit.

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
	public String removeKdigits(String num, int k) {
	
		if (k == num.length()) {
			return "0";
		}
	
		Deque<Character> stack = new ArrayDeque<>();
	
		for (int i = 0; i < num.length(); i++) {
	
			char digit = num.charAt(i);
	
			while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
				stack.pop();
				k--;
			}   
	
			stack.push(digit);
		}
	
		while (!stack.isEmpty() && k > 0) {
			stack.pop();
			k--;
		}
	
		while (stack.size() > 1 && stack.getLast() == '0') {
				stack.removeLast();
			}        
	
			StringBuilder sb = new StringBuilder();
	
			while (!stack.isEmpty()) {
				sb.append(stack.pollLast());
			}
	
		return sb.toString();
	}
}