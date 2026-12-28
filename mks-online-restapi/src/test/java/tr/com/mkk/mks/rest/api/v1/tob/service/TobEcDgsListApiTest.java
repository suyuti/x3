package tr.com.mkk.mks.rest.api.v1.tob.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListRequestDgsListInfo;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListResponse;

public class TobEcDgsListApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/tob/ec-dgs-list";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void successfullCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			DgsListRequest request = new DgsListRequest();
			request.setRequestHeader(header);
			DgsListRequestDgsListInfo info=new DgsListRequestDgsListInfo();
			info.setTaxNo("1234345678");
			info.setSecTypeDesc("BUĞDAY");
			request.setDgsListInfo(info);


			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals(0, response.as(DgsListResponse.class).getGroupList().size());

		} catch (Exception e) {
			throw new AssertionError("Test başarısız Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void validationErrorCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			DgsListRequest request = new DgsListRequest();
			request.setRequestHeader(header);
			DgsListRequestDgsListInfo info=new DgsListRequestDgsListInfo();
			request.setDgsListInfo(info);


			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
