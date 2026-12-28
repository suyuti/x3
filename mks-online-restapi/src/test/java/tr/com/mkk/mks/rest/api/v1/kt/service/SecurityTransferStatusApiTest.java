package tr.com.mkk.mks.rest.api.v1.kt.service;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusRequest;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusRequestInfo;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class SecurityTransferStatusApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/kt/security-transfer/statuses";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			SecurityTransferServiceStatusRequest request = new SecurityTransferServiceStatusRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			SecurityTransferServiceStatusRequestInfo info = new SecurityTransferServiceStatusRequestInfo();
			info.setQueryType("S");
			info.setValueDate("20250411");
			info.setProcessDate("20250411");
			request.setSecurityTransferServiceStatus(info);
			

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("KT304", response.as(SecurityTransferServiceStatusResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			SecurityTransferServiceStatusRequest request = new SecurityTransferServiceStatusRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			//header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
