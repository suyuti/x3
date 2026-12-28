package tr.com.mkk.mks.rest.api.v1.oe.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryResponse;

public class MessageQueryApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "oe/message-query";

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

			MessageQueryRequest messageQueryRequest = new MessageQueryRequest();
			messageQueryRequest.setRequestHeader(header);
			messageQueryRequest.setEntryKey("AKR98349834");
			messageQueryRequest.setMsgSenderRef("AKR98349834");
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, messageQueryRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("BS026", response.as(MessageQueryResponse.class).getResponse().getResponseCode());
		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
	// Status Code : 200
		@Test
		public void test2() {
			try {

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("TIB");
				header.setSender("TIB991");

				MessageQueryRequest messageQueryRequest = new MessageQueryRequest();
				messageQueryRequest.setRequestHeader(header);
				messageQueryRequest.setEntryKey("8a8ae4e347aa3f9f0147aa612bba2227");
				messageQueryRequest.setMsgSenderRef("C0648");
				
				Response response = ApiTestBase.sendPostRequest(END_POINT, messageQueryRequest);

				ApiTestBase.logResponse(response);

				assertEquals(200, response.getStatusCode());
				assertEquals("SOAP", response.as(MessageQueryResponse.class).getMessageQueryResult().getApiType());
			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}
	
	@Test
	public void test3() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			MessageQueryRequest messageQueryRequest = new MessageQueryRequest();

			messageQueryRequest.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, messageQueryRequest);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
