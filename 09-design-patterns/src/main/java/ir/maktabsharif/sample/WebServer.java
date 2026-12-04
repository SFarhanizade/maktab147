package ir.maktabsharif.sample;

import ir.maktab.webserver.HttpRequest;
import ir.maktab.webserver.SimpleHttpServer;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;

@RequiredArgsConstructor
public class WebServer {
    private final CalculatorController calculatorController;

    public void run() {
        BiConsumer<HttpRequest, OutputStream> handler = (httpRequest, outputStream) -> {
            try {
                var result = calculatorController.process(httpRequest);
                sendSuccessResponse(
                        outputStream,
                        "application/json",
                        """
                                {
                                  "result": "%s"
                                }""".formatted(result)
                                .getBytes(StandardCharsets.UTF_8)
                );
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        };
        SimpleHttpServer server = new SimpleHttpServer(8080, handler);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutting down server...");
            server.stop();
        }));

        try {
            server.start();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
            server.stop();
        }
    }

    private void sendSuccessResponse(OutputStream output, String contentType, byte[] content) throws IOException {
        String headers =
                "HTTP/1.1 200 OK\r\n" +
                "Content-Type: " + contentType + "\r\n" +
                "Content-Length: " + content.length + "\r\n" +
                "Connection: close\r\n" +
                "\r\n";

        output.write(headers.getBytes(StandardCharsets.US_ASCII));
        output.write(content);
        output.flush();
    }

}
