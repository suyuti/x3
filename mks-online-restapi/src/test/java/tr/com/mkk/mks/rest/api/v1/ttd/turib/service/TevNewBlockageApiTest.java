package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TevCancelBlockageServiceRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TevNewBlockageInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TevNewBlockageServiceRequest;

public class TevNewBlockageApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ttd/turib/tev-new-blockage";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			TevNewBlockageServiceRequest tevNewBlockageServiceRequest = new TevNewBlockageServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			tevNewBlockageServiceRequest.setRequestHeader(header);

			TevNewBlockageInfo info = new TevNewBlockageInfo();

			info.setOrderId("202508232084948");
			info.setMbrCode("VKF");
			info.setAccNo("465573");
			info.setIsin("TRXKTPB01937");
			info.setAddDef("A");
			info.setAmount("11");

			tevNewBlockageServiceRequest.setTevNewBlockageInfo(info);

			Response response = ApiTestBase.sendPostRequest(END_POINT, tevNewBlockageServiceRequest);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü

			assertEquals("U001", response.as(MkkResponse.class).getResponseCode());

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
