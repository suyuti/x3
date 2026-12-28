package tr.com.mkk.mks.rest.api.v1.th;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.hk.model.DefineGrossDividendServiceRequest;
import tr.com.mkk.mks.rest.api.v1.hk.model.DefineGrossDividendServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class DefineGrossDividendApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/hk/define-gross-dividend-request";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			DefineGrossDividendServiceRequest request = new DefineGrossDividendServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			
			request.setRepresentativeTitle("TEST TEMSİLCİ ÜNVAN");
			request.setResidentCountryCode("LU");
			request.setHasRepresentative("N");
			request.setInvsAccNo("TESTHN123");
			request.setTaxIdentityNo("1234567890");
			request.setTaxDepartment("TEST VD");
			request.setInstCode("TEST");	
			request.setAddress("TEST ADRES 123");
			request.setTitle("ÜNVAN");
			
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü

			assertEquals("Y179", response.as(DefineGrossDividendServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {
			DefineGrossDividendServiceRequest request = new DefineGrossDividendServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			request.setRequestHeader(header);
			

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 400 Beklenen Başarılı Yanıt
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}


}
