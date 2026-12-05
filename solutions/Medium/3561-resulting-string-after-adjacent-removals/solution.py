# ──────────────────────────────────────────────────
# Problem  : 3561. Resulting String After Adjacent Removals
# Difficulty: Medium
# Tags     : String, Stack, Simulation
# Link     : https://leetcode.com/problems/resulting-string-after-adjacent-removals/
# Runtime  : 339 ms (beats 97%)
# Memory   : 20776000 (beats 95%)
# Language : python3
# Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
# Synced by: leetie
# ──────────────────────────────────────────────────

near = {ch: {ascii_lowercase[i - 1], ascii_lowercase[i - 25]} for i, ch in enumerate(ascii_lowercase)}


class Solution:
    def resultingString(self, s: str) -> str:
        stack = ['']
        for ch in s:
            if stack[-1] in near[ch]:
                stack.pop()
            else:
                stack.append(ch)
        return ''.join(stack)