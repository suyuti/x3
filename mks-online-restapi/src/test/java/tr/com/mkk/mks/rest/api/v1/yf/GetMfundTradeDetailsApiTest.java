package tr.com.mkk.mks.rest.api.v1.yf;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeDetailsService;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeDetailsServiceResponse;

public class GetMfundTradeDetailsApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "yf/getMfundTradeDetails";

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

			MfundTradeDetailsService mfundTradeDetailsService = new MfundTradeDetailsService();

			mfundTradeDetailsService.setRequestHeader(header);
			mfundTradeDetailsService.setQueryType("I");
			mfundTradeDetailsService.setIssuerMemberCode("TRISP");
			mfundTradeDetailsService.setMbrId("TIB");
			mfundTradeDetailsService.setProcessDate("20230718");
			mfundTradeDetailsService.setOpStat("ON");

			Response response = ApiTestBase.sendPostRequest(END_POINT, mfundTradeDetailsService);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("MY04", response.as(MfundTradeDetailsServiceResponse.class).getResponse().getResponseCode());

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

			MfundTradeDetailsService mfundTradeDetailsService = new MfundTradeDetailsService();

			mfundTradeDetailsService.setRequestHeader(header);
			//mfundTradeDetailsService.setQueryType("I");
			mfundTradeDetailsService.setIssuerMemberCode("TRISP");
			mfundTradeDetailsService.setMbrId("TIB");
			mfundTradeDetailsService.setProcessDate("20230718");
			mfundTradeDetailsService.setOpStat("ON");

			Response response = ApiTestBase.sendPostRequest(END_POINT, mfundTradeDetailsService);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
}
