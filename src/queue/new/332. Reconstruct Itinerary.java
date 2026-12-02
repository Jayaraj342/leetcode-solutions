// https://leetcode.com/problems/reconstruct-itinerary

class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adj = new HashMap<>();

        // Build the adjacency list with min-heaps for lexical ordering
        for (List<String> ticket : tickets) {
            String from = ticket.get(0), to = ticket.get(1);
            adj.computeIfAbsent(from, k -> new PriorityQueue<>()).add(to);
        }

        LinkedList<String> itinerary = new LinkedList<>();
        dfs("JFK", adj, itinerary);

        return itinerary;
    }

    private void dfs(String airport, Map<String, PriorityQueue<String>> adj, LinkedList<String> itinerary) {
        PriorityQueue<String> destinations = adj.get(airport);

        // Exhaust all outgoing edges from the current airport
        while (destinations != null && !destinations.isEmpty()) {
            String nextAirport = destinations.poll();
            dfs(nextAirport, adj, itinerary);
        }

        // Add to the front of the list once a dead-end is reached
        itinerary.addFirst(airport);
    }
}