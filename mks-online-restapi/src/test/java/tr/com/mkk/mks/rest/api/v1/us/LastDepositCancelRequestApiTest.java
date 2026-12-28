package tr.com.mkk.mks.rest.api.v1.us;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.us.model.LastDepositCancelRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.LastDepositCancelRequestCancelInfos;
import tr.com.mkk.mks.rest.api.v1.us.model.LastDepositCancelRequestDepositorInfos;
import tr.com.mkk.mks.rest.api.v1.us.model.LastDepositCancelResponse;

public class LastDepositCancelRequestApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "us/ld-last-deposit-cancel";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			LastDepositCancelRequest lastDepositCancelRequest = new LastDepositCancelRequest();

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			lastDepositCancelRequest.setRequestHeader(header);
			lastDepositCancelRequest.setBranchCode("MERKEZASL");
			lastDepositCancelRequest.setLdMemberCode("TRASLDS");

			LastDepositCancelRequestDepositorInfos lastDepositCancelRequestDepositorInfos = new LastDepositCancelRequestDepositorInfos();

			lastDepositCancelRequestDepositorInfos.setAccountNo("1234");
			lastDepositCancelRequestDepositorInfos.setIdentityOrTaxNo("12345678912");
			lastDepositCancelRequestDepositorInfos.setMemberCode("KTK");
			lastDepositCancelRequest.setDepositorInfos(lastDepositCancelRequestDepositorInfos);

			LastDepositCancelRequestCancelInfos lastDepositCancelRequestCancelInfos = new LastDepositCancelRequestCancelInfos();

			lastDepositCancelRequestCancelInfos.setAmount("10");
			lastDepositCancelRequestCancelInfos.setExactExportReference("123456");
			lastDepositCancelRequestCancelInfos.setIsin("TRXERMAN1234");
			lastDepositCancelRequestCancelInfos.setReason("C");
			lastDepositCancelRequestCancelInfos.setType("K");
			lastDepositCancelRequest.setCancelInfos(lastDepositCancelRequestCancelInfos);

			Response response = ApiTestBase.sendPostRequest(END_POINT, lastDepositCancelRequest);
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("MY04", response.as(LastDepositCancelResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

	// Status Code : 400
	@Test
	public void test2() {
		try {

			LastDepositCancelRequest lastDepositCancelRequest = new LastDepositCancelRequest();

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			lastDepositCancelRequest.setRequestHeader(header);
			// lastDepositCancelRequest.setBranchCode("MERKEZASL"); (Eksik zorunlu alan)
			lastDepositCancelRequest.setLdMemberCode("TRASLDS");

			LastDepositCancelRequestDepositorInfos lastDepositCancelRequestDepositorInfos = new LastDepositCancelRequestDepositorInfos();

			lastDepositCancelRequestDepositorInfos.setAccountNo("1234");
			lastDepositCancelRequestDepositorInfos.setIdentityOrTaxNo("12345678912");
			lastDepositCancelRequestDepositorInfos.setMemberCode("KTK");
			lastDepositCancelRequest.setDepositorInfos(lastDepositCancelRequestDepositorInfos);

			LastDepositCancelRequestCancelInfos lastDepositCancelRequestCancelInfos = new LastDepositCancelRequestCancelInfos();

			lastDepositCancelRequestCancelInfos.setAmount("10");
			lastDepositCancelRequestCancelInfos.setExactExportReference("123456");
			lastDepositCancelRequestCancelInfos.setIsin("TRXERMAN1234");
			lastDepositCancelRequestCancelInfos.setReason("C");
			lastDepositCancelRequestCancelInfos.setType("K");
			lastDepositCancelRequest.setCancelInfos(lastDepositCancelRequestCancelInfos);

			Response response = ApiTestBase.sendPostRequest(END_POINT, lastDepositCancelRequest);
			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
