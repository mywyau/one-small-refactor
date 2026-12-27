package exercise

import "strconv"

func countDistinctNeighbours(limit int) int {
	digits := strconv.Itoa(limit)
	memo := make([][]int, len(digits))
	for row := range memo {
		memo[row] = make([]int, 11)
	}
	for index := 0; index < len(digits); index++ {
		for previous := 0; previous < 11; previous++ {
			memo[index][previous] = -1
		}
	}
	return countWays(digits, 0, 10, true, memo)
}

func countWays(digits string, index int, previous int, tight bool, memo [][]int) int {
	if index == len(digits) {
		if previous == 10 {
			return 0
		}
		return 1
	}
	if !tight && memo[index][previous] != -1 {
		return memo[index][previous]
	}
	limitDigit := int(digits[index]) - int('0')
	var top int = 9
	if tight {
		top = limitDigit
	}
	var result int = 0
	for digit := 0; digit < top+1; digit++ {
		if digit != previous {
			nextPrevious := digit
			if previous == 10 && digit == 0 {
				nextPrevious = 10
			}
			result += countWays(digits, index+1, nextPrevious, tight && digit == limitDigit, memo)
		}
	}
	if !tight {
		memo[index][previous] = result
	}
	return result
}
