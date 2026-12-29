class Solution:
    def min_mutation(self, startGene: str, endGene: str, bank: list[str]) -> int:
        if startGene == endGene:
            return 0
        queue = [''] * (len(bank) + 1)
        distances = [0] * (len(bank) + 1)
        used = [False] * len(bank)
        queue[0] = startGene
        read = 0
        end = 1
        while read < end:
            gene = queue[read]
            distance = distances[read]
            read += 1
            for index in range(len(bank)):
                if not used[index] and self.adjacent(gene, bank[index]):
                    if bank[index] == endGene:
                        return distance + 1
                    used[index] = True
                    queue[end] = bank[index]
                    distances[end] = distance + 1
                    end += 1
        return -1

    def adjacent(self, a: str, b: str) -> bool:
        changes = 0
        for index in range(len(a)):
            if a[index] != b[index]:
                changes += 1
        return changes == 1
