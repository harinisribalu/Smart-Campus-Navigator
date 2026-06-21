package backend;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws IOException {

        HttpServer server =
                HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/route", (HttpExchange exchange) -> {

            exchange.getResponseHeaders()
                    .add("Access-Control-Allow-Origin", "*");

            if (!exchange.getRequestMethod()
                    .equalsIgnoreCase("GET")) {

                exchange.sendResponseHeaders(405, -1);
                return;
            }

            String query =
                    exchange.getRequestURI().getQuery();

            String source = "";
            String destination = "";

            if (query != null) {

                String[] params = query.split("&");

                for (String param : params) {

                    String[] pair = param.split("=");

                    if (pair.length == 2) {

                        if (pair[0].equals("source")) {
                            source = pair[1];
                        }

                        if (pair[0].equals("destination")) {
                            destination = pair[1];
                        }
                    }
                }
            }

            Graph graph =
                    Graph.createCampusGraph();

            Dijkstra.Result result =
                    Dijkstra.findShortestPath(
                            graph,
                            source,
                            destination
                    );

            String response =
                    "{"
                            + "\"distance\":"
                            + result.distance
                            + ","
                            + "\"path\":\""
                            + String.join(" -> ", result.path)
                            + "\""
                            + "}";

            exchange.sendResponseHeaders(
                    200,
                    response.getBytes().length
            );

            OutputStream os =
                    exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();
        });

        server.setExecutor(null);

        server.start();

        System.out.println(
                "Smart Campus Navigator Server Running on http://localhost:8080"
        );
    }
}