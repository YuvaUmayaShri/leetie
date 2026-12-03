// ──────────────────────────────────────────────────
// Problem  : 881. Boats to Save People
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy, Sorting, Timsort
// Link     : https://leetcode.com/problems/boats-to-save-people/
// Runtime  : 21 ms (beats 32%)
// Memory   : 56156000 (beats 40%)
// Language : java
// Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────


import java.util.*;

class Solution {
    public int numRescueBoats(int[] people, int limit) {

        Arrays.sort(people);

        int left = 0;
        int right = people.length - 1;
        int count = 0;

        while (left <= right) {

            if (people[left] + people[right] <= limit) {
                left++;
            }

            right--;
            count++;
        }

        return count;
    }
}
