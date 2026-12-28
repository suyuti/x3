package tr.com.mkk.mks.rest.api.v1.yf;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.ApproveMfundTrade;

public class ApproveMFundTradeApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "yf/approveMfundTrade";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			ApproveMfundTrade approveMFundTrade = new ApproveMfundTrade();

			approveMFundTrade.setRequestHeader(header);
			approveMFundTrade.setIssuerMemberCode("TRISP");
			approveMFundTrade.setMessageId("870850100");

			Response response = ApiTestBase.sendPostRequest(END_POINT, approveMFundTrade);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("YF90", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

	// Status Code : 400
	@Test
	public void test2() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			ApproveMfundTrade approveMFundTrade = new ApproveMfundTrade();

			approveMFundTrade.setRequestHeader(header);
			//approveMFundTrade.setIssuerMemberCode("TRISP");
			approveMFundTrade.setMessageId("870850100");

			Response response = ApiTestBase.sendPostRequest(END_POINT, approveMFundTrade);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
