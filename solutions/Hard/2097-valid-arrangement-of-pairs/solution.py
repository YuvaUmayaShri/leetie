# ──────────────────────────────────────────────────
# Problem  : 2097. Valid Arrangement of Pairs
# Difficulty: Hard
# Tags     : Array, Depth-First Search, Graph Theory, Eulerian Circuit, Eulerian Path, Semi-Eulerian Graph
# Link     : https://leetcode.com/problems/valid-arrangement-of-pairs/
# Runtime  : 333 ms (beats 83%)
# Memory   : 82508000 (beats 75%)
# Language : python3
# Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
# Synced by: leetie
# ──────────────────────────────────────────────────

class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        adj = {}
        balance = {}
        
        for u, v in pairs:
            if u not in adj:
                adj[u] = []
            adj[u].append(v)
            balance[u] = balance.get(u, 0) + 1
            balance[v] = balance.get(v, 0) - 1
            
        start = pairs[0][0]
        for node, deg in balance.items():
            if deg == 1:
                start = node
                break
                
        result = [None] * len(pairs)
        write_idx = len(pairs) - 1
        st = [start]
        
        prev_node = -1
        has_prev = False
        
        while st:
            curr = st[-1]
            neighbors = adj.get(curr, None)
            if neighbors:
                next_node = neighbors.pop()
                st.append(next_node)
            else:
                st.pop()
                if has_prev:
                    result[write_idx] = [curr, prev_node]
                    write_idx -= 1
                prev_node = curr
                has_prev = True
                
        return result