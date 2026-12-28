package tr.com.mkk.mks.rest.api.v1.oe.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MembersInfoRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MembersInfoResponse;

public class MembersInfoListApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "oe/members-list";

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

			MembersInfoRequest membersInfoRequest = new MembersInfoRequest();

			membersInfoRequest.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, membersInfoRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(MembersInfoResponse.class).getResponse().getResponseCode());
		} catch (Exception e) {
			throw new AssertionError("Test Başarılı Oldu : " + e.getMessage(), e);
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

				MembersInfoRequest membersInfoRequest = new MembersInfoRequest();

				//membersInfoRequest.setRequestHeader(header);

				Response response = ApiTestBase.sendPostRequest(END_POINT, membersInfoRequest);

				ApiTestBase.logResponse(response);

				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
			}
		}

}

