// ──────────────────────────────────────────────────
// Problem  : 66. Plus One
// Difficulty: Easy
// Tags     : Array, Math
// Link     : https://leetcode.com/problems/plus-one/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42716000 (beats 82%)
// Language : java
// Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}
