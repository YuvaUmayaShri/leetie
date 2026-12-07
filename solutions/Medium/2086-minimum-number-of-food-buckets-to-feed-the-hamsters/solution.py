# ──────────────────────────────────────────────────
# Problem  : 2086. Minimum Number of Food Buckets to Feed the Hamsters
# Difficulty: Medium
# Tags     : String, Dynamic Programming, Greedy
# Link     : https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
# Runtime  : 28 ms (beats 76%)
# Memory   : 19532000 (beats 98%)
# Language : python3
# Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
# Synced by: leetie
# ──────────────────────────────────────────────────

class Solution:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        buckets = 0
        i = 0
        while i < n:
            if hamsters[i] != 'H':
                i += 1
                continue
            if i + 1 < n and hamsters[i + 1] == '.':
                buckets += 1
                i += 2
            elif i > 0 and hamsters[i - 1] == '.':
                buckets += 1
            else:
                return -1
            i += 1
        return buckets