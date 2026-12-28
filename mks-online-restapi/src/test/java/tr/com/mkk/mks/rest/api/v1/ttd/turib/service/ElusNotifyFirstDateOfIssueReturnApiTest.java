package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusNotifyFirstDateOfIssueReturnRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusNotifyFirstDateOfIssueReturnResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.NotifyFirstDateOfIssueInfo;

public class ElusNotifyFirstDateOfIssueReturnApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ttd/turib/notify-first-issue-date";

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

			ElusNotifyFirstDateOfIssueReturnRequest elusNotifyFirstDateOfIssueReturnRequest = new ElusNotifyFirstDateOfIssueReturnRequest();
			elusNotifyFirstDateOfIssueReturnRequest.setRequestHeader(header);
			NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo = new NotifyFirstDateOfIssueInfo();
			notifyFirstDateOfIssueInfo.setIsin("TREMREELUS13");
			elusNotifyFirstDateOfIssueReturnRequest.setNotifyFirstDateOfIssueInfo(notifyFirstDateOfIssueInfo);

			Response response = ApiTestBase.sendPostRequest(END_POINT, elusNotifyFirstDateOfIssueReturnRequest);

			ApiTestBase.logResponse(response);
			assertEquals(200, response.getStatusCode());
			assertEquals("0000",
					response.as(ElusNotifyFirstDateOfIssueReturnResponse.class).getResponse().getResponseCode());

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

			ElusNotifyFirstDateOfIssueReturnRequest elusNotifyFirstDateOfIssueReturnRequest = new ElusNotifyFirstDateOfIssueReturnRequest();
			// elusNotifyFirstDateOfIssueReturnRequest.setRequestHeader(header);
			NotifyFirstDateOfIssueInfo notifyFirstDateOfIssueInfo = new NotifyFirstDateOfIssueInfo();
			notifyFirstDateOfIssueInfo.setIsin("TREMREELUS13");
			elusNotifyFirstDateOfIssueReturnRequest.setNotifyFirstDateOfIssueInfo(notifyFirstDateOfIssueInfo);

			Response response = ApiTestBase.sendPostRequest(END_POINT, elusNotifyFirstDateOfIssueReturnRequest);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
