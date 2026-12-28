package tr.com.mkk.mks.rest.api.v1.yf;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkAsyncService;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkAsyncServiceResponse;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkService;

public class BulkAsyncServiceApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/yf/bulkAsyncService";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			BulkAsyncService request = new BulkAsyncService();

			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			BulkService bulkService = new BulkService();
			bulkService.setMbrId("TIB");
			bulkService.setMsgId("874378073");
			bulkService.setFirstMsgSeqNo("1");
			bulkService.setLastMsgSeqNo("5000");

			request.setBulkServiceRequest(bulkService);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("RP100", response.as(BulkAsyncServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	// Status Code : 400
	@Test
	public void test2() {
		try {

			BulkAsyncService request = new BulkAsyncService();

			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			BulkService bulkService = new BulkService();
			// bulkService.setMbrId("TIB"); 
			bulkService.setMsgId("874378073");
			bulkService.setFirstMsgSeqNo("1");
			bulkService.setLastMsgSeqNo("5000");

			request.setBulkServiceRequest(bulkService);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

}
