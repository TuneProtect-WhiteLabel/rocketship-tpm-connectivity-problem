import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;

public class HttpsConnectivityTest_2 {

    record Endpoint(String name, String url) {}

    public static void main(String[] args) throws Exception {
        var endpoints = List.of(
            new Endpoint(
                "TPM AGY API UAT",
                "https://10.10.2.142/AGYAPI/epolicy_ws.asmx"
            ),
            // new Endpoint(
            //     "BEECEPTOR SOAP",
            //     "https://soap-service-free.mock.beeceptor.com/CountryInfoService?WSDL"
            // ),
            new Endpoint(
                "TPM UAT B2C",
                "https://10.10.2.142/B2C/epolicy_ws.asmx"
            ),
            new Endpoint(
                "TPM LIVE B2C",
                "https://tpmlive.tuneprotect.com/B2C/epolicy_ws.asmx"
            )
            // ),
            // new Endpoint(
            //     "UAT SHOP API",
            //     "https://uat-shop.tuneprotect.com/ecapi/api/v1/lookup/airportLounges"
            // )
        );

        int intervalSeconds = Integer.parseInt(
            System.getenv().getOrDefault("INTERVAL_SECONDS", "60")
        );

        System.out.println("HTTPS Connectivity Monitor Started");
        System.out.println(
            "Java Version : " + System.getProperty("java.version")
        );
        System.out.println("Interval     : " + intervalSeconds + " seconds");

        SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
        sslContext.init(null, null, null);
        // Build ONCE — reused for the whole process lifetime.
        // TLS protocol selection is JVM/JSSE default (TLSv1.2/1.3 on JDK 17);
        // pass a custom SSLContext here if you need to restrict it explicitly.
        HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .sslContext(sslContext)
            .version(HttpClient.Version.HTTP_1_1) // <-- add this, Java needs this EXPLICITLY set to allow for deprecated graceful downgrade
            .build();

        while (true) {
            System.out.println();
            System.out.println(
                "===================================================="
            );
            System.out.println("START TEST CYCLE : " + Instant.now());
            System.out.println(
                "===================================================="
            );

            for (var endpoint : endpoints) {
                testEndpoint(client, endpoint.name(), endpoint.url());
            }

            System.out.println(
                "===================================================="
            );
            System.out.println("Sleeping for " + intervalSeconds + " seconds");
            System.out.println(
                "===================================================="
            );

            Thread.sleep(Duration.ofSeconds(intervalSeconds).toMillis());
        }
    }

    static void testEndpoint(HttpClient client, String testName, String url) {
        try {
            System.out.println("--------------------------------------------");
            System.out.println("TEST : " + testName);
            System.out.println("--------------------------------------------");

            var request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10)) // per-request timeout, set here
                .GET()
                .build();

            var start = Instant.now();
            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );
            var elapsedMs = Duration.between(start, Instant.now()).toMillis();

            System.out.println("STATUS       : SUCCESS");
            System.out.println("URL          : " + url);
            System.out.println("HTTP CODE    : " + response.statusCode());
            System.out.println("DURATION MS  : " + elapsedMs);
        } catch (Exception ex) {
            System.out.println("STATUS       : FAILED");
            System.out.println("URL          : " + url);
            System.out.println("ERROR TYPE   : " + ex.getClass().getName());
            System.out.println("ERROR MSG    : " + ex.getMessage());

            Throwable cause = ex.getCause();
            while (cause != null) {
                System.out.println(
                    "CAUSE TYPE   : " + cause.getClass().getName()
                );
                System.out.println("CAUSE MSG    : " + cause.getMessage());
                cause = cause.getCause();
            }
        }
    }
}
