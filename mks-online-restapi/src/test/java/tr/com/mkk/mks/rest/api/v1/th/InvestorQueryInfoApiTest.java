package tr.com.mkk.mks.rest.api.v1.th;

import static org.junit.Assert.assertEquals;
import java.util.UUID;
import org.junit.Before;
import org.junit.Test;
import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.inv.model.InvestorResultInfoServiceRequest;
import tr.com.mkk.mks.rest.api.v1.inv.model.InvestorResultInfoServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class InvestorQueryInfoApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/th/investor-query-info";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void testGetInvestorQueryInfoSuccess() {
		try {

			InvestorResultInfoServiceRequest request = new InvestorResultInfoServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");

			request.setIdentityNumber("56179511724");
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü
			assertEquals("EYÜP", response.as(InvestorResultInfoServiceResponse.class).getInvestorInfoServiceResultList().get(0).getFatherName());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void testGetInvestorQueryInvalidRequest() {
		try {
			InvestorResultInfoServiceRequest request = new InvestorResultInfoServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");

			request.setTaxIdentityNo("56179511724dsds");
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

	@Test
	public void testGetInvestorQueryUnauthorized() {
		try {
			InvestorResultInfoServiceRequest request = new InvestorResultInfoServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");

			// request.setTaxIdentityNo("56179511724");
			request.setRequestHeader(header);

			ApiTestBase.setBaseUrl("http://127.0.0.1:7001/api/v1/invalid");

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
