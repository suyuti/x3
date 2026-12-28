package tr.com.mkk.mks.rest.api.v1.auth.service;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.auth.model.AuthMessage;
import tr.com.mkk.mks.rest.api.v1.auth.model.AuthResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class AuthApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/auth";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			AuthMessage request = new AuthMessage();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			request.setUsername("DDD");
			request.setPassword("");


			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals(Boolean.TRUE, response.as(AuthResponse.class).getReason().contains("MY199"));

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test3() {
		try {
			
			AuthMessage request = new AuthMessage();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			ApiTestBase.setBaseUrl("http://127.0.0.1:7001/api/v1/kimlik");

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
