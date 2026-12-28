package tr.com.mkk.mks.rest.api.v1.async.other;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.async.other.model.OthAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class OthNextAsyncServiceResultApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/async-oth/othNextAsyncServiceResult";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			NextAsyncResultService request = new NextAsyncResultService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			NextAsyncServiceResult asyncServiceResult = new NextAsyncServiceResult();
			asyncServiceResult.setProcessDate("20240103");
			asyncServiceResult.setMemberId("TIB");
			asyncServiceResult.setOrderId(new BigDecimal(3));
			asyncServiceResult.setServiceName(AsyncServiceName.fromValue("IncomingDepotTransfer"));
			request.setNextAsyncServiceResult(asyncServiceResult);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("BS042", response.as(OthAsyncResultServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {

			NextAsyncResultService request = new NextAsyncResultService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			NextAsyncServiceResult asyncServiceResult = new NextAsyncServiceResult();
			asyncServiceResult.setProcessDate("20240103");
			asyncServiceResult.setMemberId("TIB");
			asyncServiceResult.setOrderId(null);
			asyncServiceResult.setServiceName(AsyncServiceName.fromValue("IncomingDepotTransfer"));
			request.setNextAsyncServiceResult(asyncServiceResult);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
}
