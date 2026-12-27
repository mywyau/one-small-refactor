import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> destinations = new HashMap<>();
        for (List<String> ticket : tickets) {
            destinations.computeIfAbsent(ticket.get(0), ignored -> new PriorityQueue<>()).add(ticket.get(1));
        }

        List<String> reversed = new ArrayList<>();
        Deque<String> path = new ArrayDeque<>();
        path.push("JFK");
        while (!path.isEmpty()) {
            PriorityQueue<String> outgoing = destinations.get(path.peek());
            if (outgoing == null || outgoing.isEmpty()) {
                reversed.add(path.pop());
            } else {
                path.push(outgoing.remove());
            }
        }

        Collections.reverse(reversed);
        return reversed;
    }
}
