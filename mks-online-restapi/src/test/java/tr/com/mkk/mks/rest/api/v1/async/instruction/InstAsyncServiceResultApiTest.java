package tr.com.mkk.mks.rest.api.v1.async.instruction;

import static org.junit.Assert.*;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.async.instruction.model.InstAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class InstAsyncServiceResultApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/async/instAsyncServiceResult";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			AsyncResultService request = new AsyncResultService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			AsyncServiceResult asyncInfo = new AsyncServiceResult();
			asyncInfo.setProcessDate("20240103");
			asyncInfo.setMemberId("TIB");
			asyncInfo.setServiceName(AsyncServiceName.fromValue("InstructionReturn"));
			asyncInfo.setOrderId(BigDecimal.ONE);
			request.setAsyncServiceResult(asyncInfo);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("BS040", response.as(InstAsyncResultServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			AsyncResultService request = new AsyncResultService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			AsyncServiceResult asyncInfo = new AsyncServiceResult();
			asyncInfo.setProcessDate("20240103");
			asyncInfo.setMemberId("TIB");
			asyncInfo.setServiceName(AsyncServiceName.fromValue("InstructionReturn2"));
			asyncInfo.setOrderId(BigDecimal.ONE);
			request.setAsyncServiceResult(asyncInfo);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("BS043", response.as(InstAsyncResultServiceResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test3() {
		try {
			
			AsyncResultService request = new AsyncResultService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			AsyncServiceResult asyncInfo = new AsyncServiceResult();
			asyncInfo.setProcessDate("20240103");
			asyncInfo.setMemberId("TIB");
			asyncInfo.setServiceName(AsyncServiceName.fromValue("InstructionReturn"));
			asyncInfo.setOrderId(BigDecimal.ONE);
			request.setAsyncServiceResult(asyncInfo);

			ApiTestBase.setBaseUrl("http://127.0.0.1:7001/api/v1/match");

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
