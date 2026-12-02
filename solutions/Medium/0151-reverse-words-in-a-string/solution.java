// ──────────────────────────────────────────────────
// Problem  : 151. Reverse Words in a String
// Difficulty: Medium
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/reverse-words-in-a-string/
// Runtime  : 7 ms (beats 73%)
// Memory   : 44184000 (beats 48%)
// Language : java
// Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String reverseWords(String s) {
        String[] arr = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i=arr.length-1;i >=0;i--){
            sb.append(arr[i]);
            if(i!=0){
                sb.append(" ");
            }

        }
        return sb.toString();
        


        
    }
}