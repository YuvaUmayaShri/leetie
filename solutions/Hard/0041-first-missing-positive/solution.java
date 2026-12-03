// ──────────────────────────────────────────────────
// Problem  : 41. First Missing Positive
// Difficulty: Hard
// Tags     : Array, Hash Table
// Link     : https://leetcode.com/problems/first-missing-positive/
// Runtime  : 2 ms (beats 70%)
// Memory   : 85436000 (beats 28%)
// Language : java
// Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int firstMissingPositive(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
        while(nums[i] >= 1 && nums[i] <= nums.length
      && nums[i] != nums[nums[i] - 1]){ //1 vida perusa erukanum,and mainly number athoda idex la erukumpodhu thirupi swap aga koodathu
            int correctidx = nums[i]-1;
            int  temp = nums[i];
           
            nums[i]=nums[correctidx];
            nums[correctidx]= temp;

        }
        }
         for(int i =0 ; i< nums.length;i++){
             if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // Step 3: All numbers are present
        return nums.length + 1;

        
    }
}