package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TevCancelBlockageInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TevCancelBlockageServiceRequest;


public class TevCancelBlockageApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ttd/turib/tev-cancel-blockage";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			TevCancelBlockageServiceRequest tevCancelBlockageServiceRequest = new TevCancelBlockageServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			tevCancelBlockageServiceRequest.setRequestHeader(header);
			
			TevCancelBlockageInfo info = new TevCancelBlockageInfo();

			info.setOrderId("1985");
			info.setCancelOrderId("1");
			info.setAmount("10");
			tevCancelBlockageServiceRequest.setCancelBlockageInfo(info);
		 
		

			Response response = ApiTestBase.sendPostRequest(END_POINT, tevCancelBlockageServiceRequest);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü

			assertEquals("M031", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {
			TevCancelBlockageServiceRequest request = new TevCancelBlockageServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			request.setRequestHeader(header);
			

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 400 Beklenen Başarılı Yanıt
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}


}
