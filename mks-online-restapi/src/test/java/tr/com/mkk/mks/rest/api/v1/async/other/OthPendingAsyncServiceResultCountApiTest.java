package tr.com.mkk.mks.rest.api.v1.async.other;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncResultCntService;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncResultCntServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.PendingAsyncServiceResultCnt;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class OthPendingAsyncServiceResultCountApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/async-oth/othPendingAsyncServiceResultCount";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			PendingAsyncResultCntService request = new PendingAsyncResultCntService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			PendingAsyncServiceResultCnt pendingInfo = new PendingAsyncServiceResultCnt();
			pendingInfo.setProcessDate("20240103");
			pendingInfo.setMemberId("TIB");
			pendingInfo.setServiceName(AsyncServiceName.fromValue("IncomingDepotTransfer"));
			request.setPendingAsyncServiceResultCnt(pendingInfo);
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(PendingAsyncResultCntServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			PendingAsyncResultCntService request = new PendingAsyncResultCntService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			PendingAsyncServiceResultCnt pendingInfo = new PendingAsyncServiceResultCnt();
			pendingInfo.setProcessDate("20240103");
			pendingInfo.setMemberId("TIB");
			pendingInfo.setServiceName(AsyncServiceName.fromValue("HatalıSenaryo"));
			request.setPendingAsyncServiceResultCnt(pendingInfo);
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
}
