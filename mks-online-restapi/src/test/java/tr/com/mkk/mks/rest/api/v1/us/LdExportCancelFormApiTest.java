package tr.com.mkk.mks.rest.api.v1.us;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.us.model.LdExportCancelFormRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.LdExportCancelFormResponse;

public class LdExportCancelFormApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "us/ld-export-cancel/form-pdf";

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

			LdExportCancelFormRequest ldExportCancelFormRequest = new LdExportCancelFormRequest();

			ldExportCancelFormRequest.setRequestHeader(header);
			ldExportCancelFormRequest.setFormId("21565");

			Response response = ApiTestBase.sendPostRequest(END_POINT, ldExportCancelFormRequest);
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("MY04", response.as(LdExportCancelFormResponse.class).getResponse().getResponseCode());


		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
	// Status Code : 400
		@Test
		public void test2() {
			try {

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("TIB");
				header.setSender("TIB991");

				LdExportCancelFormRequest ldExportCancelFormRequest = new LdExportCancelFormRequest();

				ldExportCancelFormRequest.setRequestHeader(header);
				//ldExportCancelFormRequest.setFormId("21565");

				Response response = ApiTestBase.sendPostRequest(END_POINT, ldExportCancelFormRequest);
				ApiTestBase.logResponse(response);

				assertEquals(400, response.getStatusCode());
				

			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}

}
