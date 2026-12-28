package tr.com.mkk.mks.rest.api.v1.ha.service;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.ha.model.Orders;
import tr.com.mkk.mks.rest.api.v1.ha.model.PublicOfferingOrder;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class PublicOfferingOrderApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ha/publicOfferingOrder";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			PublicOfferingOrder request = new PublicOfferingOrder();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			request.setIsin("MKK123456789");
			request.setMbrCode("TIB");
			request.setProcessDate("20230315");
			request.setOrdersInfo(new Orders());
			request.setSdrInvsAccNo("1234");
			request.setMic("MKKS");

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("T028", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			PublicOfferingOrder request = new PublicOfferingOrder();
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
