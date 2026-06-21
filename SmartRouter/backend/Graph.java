package backend;
import java.util.*;

public class Graph {

    static class Edge {

        String destination;
        int weight;

        Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addLocation(String location) {
        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }

    public void addEdge(
            String source,
            String destination,
            int distance) {

        addLocation(source);
        addLocation(destination);

        adjacencyList.get(source)
                .add(new Edge(destination, distance));

        adjacencyList.get(destination)
                .add(new Edge(source, distance));
    }

    public Map<String, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    public static Graph createCampusGraph() {

        Graph graph = new Graph();

        graph.addEdge("MainGate", "AdminBlock", 100);

        graph.addEdge("AdminBlock", "Library", 80);

        graph.addEdge("Library", "CSEBlock", 60);

        graph.addEdge("Library", "ECEBlock", 70);

        graph.addEdge("CSEBlock", "Cafeteria", 50);

        graph.addEdge("ECEBlock", "Auditorium", 90);

        graph.addEdge("Cafeteria", "Hostel", 120);

        graph.addEdge("Hostel", "SportsComplex", 110);

        graph.addEdge("SportsComplex", "MedicalCenter", 100);

        graph.addEdge("Library", "PlacementCell", 140);

        graph.addEdge("PlacementCell", "Auditorium", 60);

        graph.addEdge("MedicalCenter", "PlacementCell", 130);

        graph.addEdge("MechanicalBlock", "AdminBlock", 150);

        graph.addEdge("MechanicalBlock", "Auditorium", 100);

        graph.addEdge("Hostel", "MedicalCenter", 180);

        graph.addEdge("Cafeteria", "PlacementCell", 90);

        graph.addEdge("Library", "Auditorium", 160);

        graph.addEdge("MainGate", "MechanicalBlock", 220);

        return graph;
    }
}