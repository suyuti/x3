package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsChangesRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsChangesResponse;

public class ElusIsinDetailsChangesApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "ttd/turib/isin-details-changes";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void successfullResponse() {
		try {

			ElusIsinDetailsChangesRequest request=new ElusIsinDetailsChangesRequest();

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			request.setRequestHeader(header);
			request.setChangeDate("20250505");

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals(0, response.as(ElusIsinDetailsChangesResponse.class).getIsinDetailChangeInfoList().size());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
	// Status Code : 400
		@Test
		public void validationExceptionReulst() {
			try {

				ElusIsinDetailsChangesRequest request=new ElusIsinDetailsChangesRequest();

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("TIB");
				header.setSender("TIB991");

				request.setRequestHeader(header);
			//	request.setChangeDate("20250505"); zorunlu alan

				Response response = ApiTestBase.sendPostRequest(END_POINT, request);
				ApiTestBase.logResponse(response);

				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}


}
