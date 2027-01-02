class Solution {
    public int secondHighest(String s) {

        char[] a = s.toCharArray();
        int[] arr = new int[a.length];

        int index = 0;

        for (int i = 0; i < a.length; i++) {
             if (a[i] >= '0' && a[i] <= '9') {
                arr[index++] = a[i] - '0';
            }
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < index; i++) {

            if (arr[i] > first) {
                second = first;
                first = arr[i];
            }
            else if (arr[i] > second && arr[i] != first) {
                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            return -1;
        }

        return second;
    }
}

/*
1796. Second Largest Digit in a String
https://leetcode.com/problems/second-largest-digit-in-a-string/

Difficulty : Easy
Topics     : Hash Table, String
Runtime    : 1 ms
Memory     : 43.9 MB

------------------------------------------------------------

Given an alphanumeric string `s`, return the second largest numerical digit that appears in `s`, or `-1` if it does not exist.

An alphanumeric string is a string consisting of lowercase English letters and digits.

Example 1:

    Input: s = "dfa12321afd"
    Output: 2
    Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

Example 2:

    Input: s = "abc1111"
    Output: -1
    Explanation: The digits that appear in s are [1]. There is no second largest digit.

Constraints:

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters and digits.

Hints:
  1. First of all, get the distinct characters since we are only interested in those
  2. Let's note that there might not be any digits.
*/
