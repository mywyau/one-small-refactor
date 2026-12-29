class Solution:
    def h_index(self, citations: list[int]) -> int:
        papers = len(citations)
        counts = [0] * (papers + 1)
        for value in citations:
            counts[min(value, papers)] += 1
        atLeast = 0
        for h in range(papers, -1, -1):
            atLeast += counts[h]
            if atLeast >= h:
                return h
        return 0
