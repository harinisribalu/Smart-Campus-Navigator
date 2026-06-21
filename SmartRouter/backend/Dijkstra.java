package backend;
import java.util.*;

public class Dijkstra {

    static class Node {

        String location;
        int distance;

        Node(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }
    }

    static class Result {

        int distance;
        List<String> path;

        Result(int distance, List<String> path) {
            this.distance = distance;
            this.path = path;
        }
    }

    public static Result findShortestPath(
            Graph graph,
            String source,
            String destination) {

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        PriorityQueue<Node> pq =
                new PriorityQueue<>(
                        Comparator.comparingInt(n -> n.distance)
                );

        for (String location :
                graph.getAdjacencyList().keySet()) {

            distances.put(location, Integer.MAX_VALUE);
        }

        distances.put(source, 0);

        pq.offer(new Node(source, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            if (current.location.equals(destination)) {
                break;
            }

            List<Graph.Edge> neighbors =
                    graph.getAdjacencyList()
                            .get(current.location);

            if (neighbors == null) {
                continue;
            }

            for (Graph.Edge edge : neighbors) {

                int newDistance =
                        distances.get(current.location)
                                + edge.weight;

                if (newDistance <
                        distances.getOrDefault(
                                edge.destination,
                                Integer.MAX_VALUE)) {

                    distances.put(
                            edge.destination,
                            newDistance
                    );

                    previous.put(
                            edge.destination,
                            current.location
                    );

                    pq.offer(
                            new Node(
                                    edge.destination,
                                    newDistance
                            )
                    );
                }
            }
        }

        List<String> path = new ArrayList<>();

        String current = destination;

        while (current != null) {

            path.add(current);

            current = previous.get(current);
        }

        Collections.reverse(path);

        int shortestDistance =
                distances.getOrDefault(
                        destination,
                        Integer.MAX_VALUE
                );

        return new Result(
                shortestDistance,
                path
        );
    }
}