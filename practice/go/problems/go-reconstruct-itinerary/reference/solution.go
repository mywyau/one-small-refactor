package exercise

import "slices"

func findItinerary(tickets [][]string) []string {
	destinations := make(map[string][]string)
	for _, ticket := range tickets {
		start, end := ticket[0], ticket[1]
		destinations[start] = append(destinations[start], end)
	}
	for _, outgoing := range destinations {
		slices.Sort(outgoing)
		slices.Reverse(outgoing)
	}

	path := []string{"JFK"}
	reversed := make([]string, 0, len(tickets)+1)
	for len(path) > 0 {
		airport := path[len(path)-1]
		outgoing := destinations[airport]
		if len(outgoing) == 0 {
			reversed = append(reversed, airport)
			path = path[:len(path)-1]
		} else {
			last := len(outgoing) - 1
			path = append(path, outgoing[last])
			destinations[airport] = outgoing[:last]
		}
	}
	slices.Reverse(reversed)
	return reversed
}
