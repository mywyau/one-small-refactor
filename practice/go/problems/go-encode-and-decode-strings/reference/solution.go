package exercise

import (
	"strconv"
	"strings"
)

type Codec struct{}

func (c *Codec) Encode(strs []string) string {
	var encoded strings.Builder
	for _, value := range strs {
		encoded.WriteString(strconv.Itoa(len(value)))
		encoded.WriteByte(':')
		encoded.WriteString(value)
	}
	return encoded.String()
}

func (c *Codec) Decode(s string) []string {
	result := []string{}
	for cursor := 0; cursor < len(s); {
		separator := cursor + strings.IndexByte(s[cursor:], ':')
		length, err := strconv.Atoi(s[cursor:separator])
		if err != nil {
			panic(err)
		}
		start := separator + 1
		cursor = start + length
		result = append(result, s[start:cursor])
	}
	return result
}
