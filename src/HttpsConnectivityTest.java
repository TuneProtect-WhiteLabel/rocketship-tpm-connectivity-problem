import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.time.LocalDateTime;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public class HttpsConnectivityTest {

    private static final String[][] URLS = {
        {
            "TPM AGY API UAT",
            "https://tpmuat.tuneprotect.com/AGYAPI/epolicy_ws.asmx",
        },
        // {
        //     "BEECEPTOR SOAP",
        //     "https://soap-service-free.mock.beeceptor.com/CountryInfoService?WSDL",
        // },
        { "TPM UAT B2C", "https://tpmuat.tuneprotect.com/B2C/epolicy_ws.asmx" },
        {
            "TPM LIVE B2C",
            "https://tpmlive.tuneprotect.com/B2C/epolicy_ws.asmx",
        },
        // ,
        // {
        //     "UAT SHOP API",
        //     "https://uat-shop.tuneprotect.com/ecapi/api/v1/lookup/airportLounges",
        // },
    };

    // Only TLS 1.2 -- matches the IIS Crypto Schannel config on the target servers
    private static final String[] ENABLED_PROTOCOLS = { "TLSv1.2" };

    // Matches enabled ciphers from IIS Crypto (AES 128/128, AES 256/256) with
    // RSA + ECDH key exchange only. DHE suites deliberately excluded --
    // Diffie-Hellman is unchecked under Schannel > Key Exchanges on the target.
    private static final String[] ENABLED_CIPHER_SUITES = {
        // ECDHE_RSA (forward secret)
        "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384",
        "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256",
        "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA",
        "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA",
        // ECDHE_ECDSA (forward secret, if server presents an ECDSA cert)
        "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384",
        "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256",
        "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384",
        "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256",
        "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA",
        // Static RSA (no forward secrecy, but enabled on the target server)
        "TLS_RSA_WITH_AES_256_GCM_SHA384",
        "TLS_RSA_WITH_AES_128_GCM_SHA256",
        "TLS_RSA_WITH_AES_256_CBC_SHA256",
        "TLS_RSA_WITH_AES_128_CBC_SHA256",
        "TLS_RSA_WITH_AES_256_CBC_SHA",
        "TLS_RSA_WITH_AES_128_CBC_SHA",
    };

    // Wraps the default SSLSocketFactory so enabled protocols/cipher suites
    // are enforced on every socket it creates -- HttpsURLConnection has no
    // setSSLParameters(), so this is the mechanism it does support.
    static class RestrictedSSLSocketFactory extends SSLSocketFactory {

        private final SSLSocketFactory delegate;
        private final String[] protocols;
        private final String[] cipherSuites;

        RestrictedSSLSocketFactory(
            SSLSocketFactory delegate,
            String[] protocols,
            String[] cipherSuites
        ) {
            this.delegate = delegate;
            this.protocols = protocols;
            this.cipherSuites = cipherSuites;
        }

        private Socket configure(Socket socket) {
            if (socket instanceof SSLSocket) {
                SSLSocket sslSocket = (SSLSocket) socket;
                sslSocket.setEnabledProtocols(protocols);
                sslSocket.setEnabledCipherSuites(cipherSuites);
            }
            return socket;
        }

        @Override
        public String[] getDefaultCipherSuites() {
            return delegate.getDefaultCipherSuites();
        }

        @Override
        public String[] getSupportedCipherSuites() {
            return delegate.getSupportedCipherSuites();
        }

        @Override
        public Socket createSocket(
            Socket s,
            String host,
            int port,
            boolean autoClose
        ) throws IOException {
            return configure(delegate.createSocket(s, host, port, autoClose));
        }

        @Override
        public Socket createSocket(String host, int port) throws IOException {
            return configure(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(
            String host,
            int port,
            InetAddress localHost,
            int localPort
        ) throws IOException {
            return configure(
                delegate.createSocket(host, port, localHost, localPort)
            );
        }

        @Override
        public Socket createSocket(InetAddress host, int port)
            throws IOException {
            return configure(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(
            InetAddress address,
            int port,
            InetAddress localAddress,
            int localPort
        ) throws IOException {
            return configure(
                delegate.createSocket(address, port, localAddress, localPort)
            );
        }
    }

    private static SSLSocketFactory restrictedFactory;

    public static void main(String[] args) throws Exception {
        SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
        sslContext.init(null, null, null);

        restrictedFactory = new RestrictedSSLSocketFactory(
            sslContext.getSocketFactory(),
            ENABLED_PROTOCOLS,
            ENABLED_CIPHER_SUITES
        );

        System.out.println(
            "Java Version: " + System.getProperty("java.version")
        );
        System.out.println(
            "Enabled protocols: " + String.join(", ", ENABLED_PROTOCOLS)
        );
        System.out.println(
            "Enabled cipher suites: " +
                ENABLED_CIPHER_SUITES.length +
                " configured"
        );

        String intervalEnv = System.getenv("INTERVAL_SECONDS");
        long interval = intervalEnv == null ? 60 : Long.parseLong(intervalEnv);

        System.out.println("HTTPS Connectivity Monitor Started");
        System.out.println("Polling interval = " + interval + " seconds");

        while (true) {
            System.out.println();
            System.out.println(
                "===================================================="
            );
            System.out.println("START TEST CYCLE : " + LocalDateTime.now());
            System.out.println(
                "===================================================="
            );

            for (String[] endpoint : URLS) {
                testHttps(endpoint[0], endpoint[1]);
            }

            System.out.println("END TEST CYCLE");
            System.out.println("Sleeping for " + interval + " seconds");
            System.out.println(
                "===================================================="
            );

            Thread.sleep(interval * 1000);
        }
    }

    private static void testHttps(String name, String urlStr) {
        try {
            System.out.println("--------------------------------------------");
            System.out.println("TEST : " + name);
            System.out.println("--------------------------------------------");

            URL url = new URL(urlStr);

            HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
            // conn.setSSLSocketFactory(restrictedFactory);

            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            long start = System.currentTimeMillis();

            conn.connect();

            int responseCode = conn.getResponseCode();

            long duration = System.currentTimeMillis() - start;

            System.out.println("STATUS       : SUCCESS");
            System.out.println("URL          : " + urlStr);
            System.out.println("HOST         : " + url.getHost());
            System.out.println("HTTP CODE    : " + responseCode);
            System.out.println("MESSAGE      : " + conn.getResponseMessage());
            System.out.println("CIPHER SUITE : " + conn.getCipherSuite());
            System.out.println("DURATION MS  : " + duration);

            conn.disconnect();
        } catch (Exception e) {
            System.out.println("STATUS       : FAILED");
            System.out.println("URL          : " + urlStr);
            System.out.println("ERROR TYPE   : " + e.getClass().getName());
            System.out.println("ERROR MSG    : " + e.getMessage());

            Throwable cause = e.getCause();
            while (cause != null) {
                System.out.println(
                    "CAUSE        : " + cause.getClass().getName()
                );
                System.out.println("CAUSE MSG    : " + cause.getMessage());
                cause = cause.getCause();
            }
        }
    }
}
