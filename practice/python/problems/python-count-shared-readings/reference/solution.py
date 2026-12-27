class Solution:
    def count_shared_readings(self, first: list[int], second: list[int]) -> int:
        first_index = 0
        second_index = 0
        matches = 0
        while first_index < len(first) and second_index < len(second):
            if first[first_index] < second[second_index]:
                first_index += 1
            elif first[first_index] > second[second_index]:
                second_index += 1
            else:
                matches += 1
                first_index += 1
                second_index += 1
        return matches
