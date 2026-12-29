package exercise

import "strings"

func fullJustify(words []string, maxWidth int) []string {
	result := []string{}
	var first int = 0
	for first < len(words) {
		end := first + 1
		letters := len(words[first])
		for end < len(words) && letters+len(words[end])+end-first <= maxWidth {
			letters += len(words[end])
			end += 1
		}
		gaps := end - first - 1
		line := []string{}
		line = append(line, words[first])
		if end == len(words) || gaps == 0 {
			for index := first + 1; index < end; index++ {
				line = append(line, " ")
				line = append(line, words[index])
			}
			line = append(line, strings.Repeat(" ", maxWidth-letters-gaps))
		} else {
			spacesNeeded := maxWidth - letters
			for index := 0; index < gaps; index++ {
				width := spacesNeeded / gaps
				if index < spacesNeeded%gaps {
					width += 1
				}
				line = append(line, strings.Repeat(" ", width))
				line = append(line, words[first+index+1])
			}
		}
		result = append(result, strings.Join(line, ""))
		first = end
	}
	return result
}
