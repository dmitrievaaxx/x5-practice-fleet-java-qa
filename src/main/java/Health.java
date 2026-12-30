// Transport smoke test only. Does not implement the course assignments.
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Health {
    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8000"));
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/health", http -> {
            byte[] data = """
                {"status":"ok","records":{"vehicles":0,"drivers":0,"waybills":0,"fuel_records":0,"maintenance":0,"fuel_norms":0}}
                """.getBytes(StandardCharsets.UTF_8);
            http.getResponseHeaders().set("Content-Type", "application/json");
            http.sendResponseHeaders(200, data.length);
            try (var out = http.getResponseBody()) { out.write(data); }
        });
        server.start();
    }
}
