package tr.com.mkk.mks.rest.api.v1.tob.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.tob.model.ExportControlRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.ExportControlResponse;

public class ExportControlApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/tob/export-control";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			ExportControlRequest exportControlRequest = new ExportControlRequest();

			exportControlRequest.setRequestHeader(header);
			exportControlRequest.setIdentity("22229999010");
			exportControlRequest.setTaxNo("9280140050");
			exportControlRequest.setElusExportReference("10138");
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, exportControlRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(ExportControlResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void test2() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			ExportControlRequest exportControlRequest = new ExportControlRequest();

			//exportControlRequest.setRequestHeader(header);
			exportControlRequest.setIdentity("22229999010");
			//exportControlRequest.setTaxNo("9280140050");
			//exportControlRequest.setElusExportReference("11296");
			
			Response response = ApiTestBase.sendPostRequest(END_POINT, exportControlRequest);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
