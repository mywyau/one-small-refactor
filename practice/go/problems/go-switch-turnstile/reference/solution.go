package exercise

func countEntries(events []string) int {
	unlocked := false
	entries := 0
	for _, event := range events {
		switch event {
		case "coin":
			unlocked = true
		case "push":
			if unlocked {
				entries++
				unlocked = false
			}
		case "reset":
			unlocked = false
		}
	}
	return entries
}
