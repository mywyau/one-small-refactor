package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 9, openingHour("mon"))
	expect(t, 9, openingHour("tue"))
	expect(t, 9, openingHour("wed"))
	expect(t, 9, openingHour("thu"))
	expect(t, 9, openingHour("fri"))
	expect(t, 10, openingHour("sat"))
	expect(t, 10, openingHour("sun"))
	expect(t, -1, openingHour("Monday"))
	expect(t, -1, openingHour(""))
}
