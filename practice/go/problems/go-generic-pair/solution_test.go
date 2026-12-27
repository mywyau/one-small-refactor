package exercise

import "testing"

func TestSwappingTypedPairs(t *testing.T) {
	platform := NewPair("platform", 7)
	var reversed Pair[int, string] = platform.Swap()
	var originalLeft string = platform.Left()
	var reversedLeft int = reversed.Left()
	expect(t, "platform", originalLeft)
	expect(t, 7, platform.Right())
	expect(t, 7, reversedLeft)
	expect(t, "platform", reversed.Right())

	message := NewPair(false, "")
	swapped := message.Swap()
	expect(t, "", swapped.Left())
	expect(t, false, swapped.Right())
	expect(t, false, swapped.Swap().Left())
	expect(t, "", swapped.Swap().Right())
}
