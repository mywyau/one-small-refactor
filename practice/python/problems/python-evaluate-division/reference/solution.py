class Solution:
    def calc_equation(self, equations: list[list[str]], values: list[float], queries: list[list[str]]) -> list[float]:
        indices = {}
        capacity = 2 * len(equations) + 1
        edges = [[0.0] * capacity for _ in range(capacity)]
        nextIndex = 1
        for index in range(len(equations)):
            first = equations[index][0]
            second = equations[index][1]
            if indices.get(first, 0) == 0:
                indices[first] = nextIndex
                nextIndex += 1
            if indices.get(second, 0) == 0:
                indices[second] = nextIndex
                nextIndex += 1
            a = indices.get(first, 0)
            b = indices.get(second, 0)
            edges[a][b] = values[index]
            edges[b][a] = 1.0 / values[index]
        result = [0.0] * len(queries)
        for index in range(len(queries)):
            origin = indices.get(queries[index][0], 0)
            target = indices.get(queries[index][1], 0)
            result[index] = -1.0
            if origin > 0 and target > 0:
                visited = [False] * nextIndex
                result[index] = self.ratio(edges, visited, origin, target)
        return result

    def ratio(self, edges: list[list[float]], visited: list[bool], current: int, target: int) -> float:
        if current == target:
            return 1.0
        visited[current] = True
        for neighbour in range(1, len(visited)):
            if not visited[neighbour] and edges[current][neighbour] > 0.0:
                remainder = self.ratio(edges, visited, neighbour, target)
                if remainder > 0.0:
                    return edges[current][neighbour] * remainder
        return -1.0
