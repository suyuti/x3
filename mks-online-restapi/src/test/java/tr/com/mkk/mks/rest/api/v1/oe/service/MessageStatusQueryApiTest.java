package tr.com.mkk.mks.rest.api.v1.oe.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageStatusQueryRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageStatusQueryResponse;

public class MessageStatusQueryApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "oe/message-status-query";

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

			MessageStatusQueryRequest messageStatusQueryRequest = new MessageStatusQueryRequest();
			messageStatusQueryRequest.setRequestHeader(header);
			messageStatusQueryRequest.setMsgSenderRef("AKR98349834");
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, messageStatusQueryRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(MessageStatusQueryResponse.class).getResponse().getResponseCode());
		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			MessageStatusQueryRequest messageStatusQueryRequest = new MessageStatusQueryRequest();

			messageStatusQueryRequest.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, messageStatusQueryRequest);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
