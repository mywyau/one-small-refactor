package exercise

func openingHour(day string) int {
	switch day {
	case "mon", "tue", "wed", "thu", "fri":
		return 9
	case "sat", "sun":
		return 10
	default:
		return -1
	}
}
