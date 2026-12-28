package tr.com.mkk.mks.rest.api.util;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ApiTestBase {
	private static final String DEFAULT_BASE_URL = "http://127.0.0.1:7001/api/v1";

	public static void setBaseUrl(String baseUrl) {
		RestAssured.baseURI = baseUrl != null ? baseUrl : DEFAULT_BASE_URL;

	}

	// Ortak POST isteği Methodu

	public static Response sendPostRequest(String endPoint, Object requestBody) {
		try {

			return given().contentType(ContentType.JSON).body(requestBody).when().post(endPoint).then().extract().response();

		} catch (Exception e) {
			throw new RuntimeException("API isteği sırasında hata oluştu : " + e.getMessage(), e);
		}

	}

	// HTTP Yanıtını Loglama (200,400,401, 500 gibi yanıtları işler)

	public static void logResponse(Response response) {
		try {

			if (response == null)
				throw new RuntimeException("Yanıt Alınamadı! sunucuya ulaşılamıyor.");

			int statusCode = response.getStatusCode();
			String responseBody = response.getBody().asString();

			System.out.println("\n HTTP Yanıt Detayları");
			System.out.println("\n ->  HTTP Yanıt Kodu : " + statusCode);
			System.out.println("\n  -> Yanıt İçeriği :" + responseBody);

			switch (statusCode) {
			case 200:
				System.out.println(" Başarılı İstek (200 OK)");
				break;
			case 400:
				System.out.println(" Geçersiz İstek (400 Bad Request)");
				break;
			case 401:
				System.out.println(" Yetkilendirme Hatası (401 Unauthorized)");
				break;
			case 500:
				System.out.println(" Sunucu Hatası (500 Internal Server Error)");
				break;

			default:
				throw new AssertionError("Bilinmeyen Yanıt Kodu : " + statusCode);
			}
		} catch (Exception e) {

			throw new RuntimeException("Yanıt loglama sırasında hata oluştu: " + e.getMessage(), e);
		}

	}

}
