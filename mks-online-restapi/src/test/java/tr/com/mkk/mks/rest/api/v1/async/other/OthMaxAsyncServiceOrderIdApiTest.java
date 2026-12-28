package tr.com.mkk.mks.rest.api.v1.async.other;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncOrderIdService;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncOrderIdServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.MaxAsyncServiceOrderIdResult;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class OthMaxAsyncServiceOrderIdApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/async-oth/othMaxAsyncServiceOrderIdApi";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			MaxAsyncOrderIdService request = new MaxAsyncOrderIdService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			MaxAsyncServiceOrderIdResult maxAsyncServiceOrderIdResult = new MaxAsyncServiceOrderIdResult();
			maxAsyncServiceOrderIdResult.setProcessDate("20240103");
			maxAsyncServiceOrderIdResult.setMemberId("TIB");
			maxAsyncServiceOrderIdResult.setServiceName(AsyncServiceName.fromValue("IncomingDepotTransfer"));
			request.setMaxAsyncServiceOrderIdResult(maxAsyncServiceOrderIdResult);
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(MaxAsyncOrderIdServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			MaxAsyncOrderIdService request = new MaxAsyncOrderIdService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			MaxAsyncServiceOrderIdResult maxAsyncServiceOrderIdResult = new MaxAsyncServiceOrderIdResult();
			maxAsyncServiceOrderIdResult.setProcessDate("20240103");
			maxAsyncServiceOrderIdResult.setMemberId("TIB");
			//maxAsyncServiceOrderIdResult.setServiceName(AsyncServiceName.fromValue("IncomingDepotTransfer"));
			request.setMaxAsyncServiceOrderIdResult(maxAsyncServiceOrderIdResult);
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
}
