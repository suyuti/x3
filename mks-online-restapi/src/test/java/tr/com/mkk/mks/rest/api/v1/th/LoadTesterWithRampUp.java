package tr.com.mkk.mks.rest.api.v1.th;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

@SuppressWarnings("restriction")
public class LoadTesterWithRampUp {
    private static final int THREAD_COUNT = 10;
    private static final int REQUESTS_PER_THREAD = 10;
    private static final int RAMP_UP_DELAY_MS = 200; // her thread başına gecikme
    private static final String TARGET_URL = "http://127.0.0.1:7001/integration/JsonHandlerServlet";
    private static final String CSV_FILE = "load_test_results.csv";

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

        try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE))) {
            writer.println("ThreadID,TC,Email,StartTime,EndTime,Duration(ms),StatusCode,CPU(%),FreeRAM(MB),TotalRAM(MB)");

            for (int i = 0; i < THREAD_COUNT; i++) {
                int threadId = i;
                executor.execute(() -> {
                    try {
                        // Ramp-up: Her thread başlatılmadan önce gecikmeli başlatılır
                        Thread.sleep(threadId * RAMP_UP_DELAY_MS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    for (int j = 0; j < REQUESTS_PER_THREAD; j++) {
                        testRequest(threadId, writer);
                    }
                });
            }

            executor.shutdown();
            while (!executor.isTerminated()) {
                Thread.sleep(100);
            }

            System.out.println("✅ Test tamamlandı. Sonuçlar: " + CSV_FILE);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 
	private static synchronized void testRequest(int threadId, PrintWriter writer) {
        try {
            String tc = generateRandomTC();
            String email = "test_" + UUID.randomUUID().toString().substring(0, 8) + "@mail.com";
            String senderRef = "REF_" + System.currentTimeMillis();

            String jsonTemplate = "{"
            			    + "\"serviceName\": \"OI_CREATE_INVESTOR\","
            			    + "\"headerParameters\": {"
            			    + "  \"SENDER_MEMBER\": \"KVMKS\","
            			    + "  \"RECEIVER_MEMBER\": \"KVMKS\","
            			    + "  \"SENDER\": \"KVMKSUSER\","
            			    + "  \"MSG_CHANNEL\": \"KVMKS\","
            			    + "  \"TIMESTAMP\": \"24.03.2025 10:11:43.239\","
            			    + "  \"SENDER_REFERENCE\": \"%s\""
            			    + "},"
            			    + "\"serviceParameters\": {"
            			    + "  \"ADI\": \"AHMET\","
            			    + "  \"SOYADI\": \"YILMAZ\","
            			    + "  \"DOGUM_TARIHI\": \"19970815\","
            			    + "  \"TC_KIMLIK_NO\": \"%s\","
            			    + "  \"UYRUK\": \"D\","
            			    + "  \"KIMLIK_TIPI\": \"R\","
            			    + "  \"MEMBER_ID\": \"KVMKS\","
            			    + "  \"ADRES_IRTIBAT_CEP\": \"05005005050\","
            			    + "  \"ADRES_IRTIBAT_EMAIL1\": \"%s\","
            			    + "  \"ADRES_IRTIBAT_ADRES_TURU\": \"A\","
            			    + "  \"MUKELLEF_TURU\": \"U\""
            			    + "},"
            			    + "\"listParameters\": {}"
            			    + "}";

            			String jsonPayload = String.format(jsonTemplate, senderRef, tc, email);

            Instant start = Instant.now();

            URL url = new URL(TARGET_URL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);

            try (OutputStream os = con.getOutputStream()) {
                byte[] input = jsonPayload.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int responseCode = con.getResponseCode();
            Instant end = Instant.now();
            long duration = Duration.between(start, end).toMillis();

            // Sistem kaynak bilgisi al
            OperatingSystemMXBean osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
            double cpuLoad = osBean.getSystemCpuLoad() * 100;
            long freeRam = osBean.getFreePhysicalMemorySize() / (1024 * 1024);
            long totalRam = osBean.getTotalPhysicalMemorySize() / (1024 * 1024);

            // CSV'ye yaz
            writer.printf("%d,%s,%s,%s,%s,%d,%d,%.2f,%d,%d%n",
                    threadId,
                    tc,
                    email,
                    start,
                    end,
                    duration,
                    responseCode,
                    cpuLoad,
                    freeRam,
                    totalRam
            );
            writer.flush();

            con.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String generateRandomTC() {
        return String.valueOf(10000000000L + (long) (Math.random() * 89999999999L));
    }
}
