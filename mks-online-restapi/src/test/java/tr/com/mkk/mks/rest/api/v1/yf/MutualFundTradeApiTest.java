package tr.com.mkk.mks.rest.api.v1.yf;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.MutualFundTrade;
import tr.com.mkk.mks.rest.api.v1.yf.model.Trades;

public class MutualFundTradeApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/yf/mutualFundTrade";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			MutualFundTrade request = new MutualFundTrade();

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			Trades trades = new Trades();

			request.setIsin("TRYTISB00026");
			request.setMbrId("TIB");
			request.setProcessDate("20230718");
			request.setTradesInfo(trades);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("YF33", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

	// Status Code : 400
		@Test
		public void test2() {
			try {

				MutualFundTrade request = new MutualFundTrade();

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				//header.setSenderMember("TIB");
				header.setSender("TIB991");
				request.setRequestHeader(header);

				Trades trades = new Trades();

				request.setIsin("TRYTISB00026");
				request.setMbrId("TIB");
				request.setProcessDate("20230718");
				request.setTradesInfo(trades);

				Response response = ApiTestBase.sendPostRequest(END_POINT, request);

				ApiTestBase.logResponse(response);

				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}

	
}
