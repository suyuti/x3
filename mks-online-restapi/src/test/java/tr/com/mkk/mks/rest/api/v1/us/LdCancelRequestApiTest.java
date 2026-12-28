package tr.com.mkk.mks.rest.api.v1.us;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.us.model.CancelRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.CancelRequestCancelInfos;
import tr.com.mkk.mks.rest.api.v1.us.model.CancelRequestDepositorInfos;
import tr.com.mkk.mks.rest.api.v1.us.model.CancelResponse;

public class LdCancelRequestApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "us/ld-export-cancel";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	// Status Code : 200
	@Test
	public void test1() {
		try {

			CancelRequest cancelRequest = new CancelRequest();

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			cancelRequest.setRequestHeader(header);
			cancelRequest.setLdMemberCode("TRASLDS");
			cancelRequest.setBranchCode("MERKEZASL");

			CancelRequestDepositorInfos cancelRequestDepositorInfos = new CancelRequestDepositorInfos();
			cancelRequestDepositorInfos.setAccountNo("1234");
			cancelRequestDepositorInfos.setIdentityOrTaxNo("12345678912");
			cancelRequestDepositorInfos.setMemberCode("KTK");
			cancelRequest.setDepositorInfos(cancelRequestDepositorInfos);

			CancelRequestCancelInfos cancelRequestCancelInfos = new CancelRequestCancelInfos();
			cancelRequestCancelInfos.setAmount("10");
			cancelRequestCancelInfos.setExactExportReference("123456");
			cancelRequestCancelInfos.setIsin("TRXERMAN1234");
			cancelRequestCancelInfos.setReason("C");
			cancelRequestCancelInfos.setType("K");

			cancelRequest.setCancelInfos(cancelRequestCancelInfos);

			Response response = ApiTestBase.sendPostRequest(END_POINT, cancelRequest);
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("MY04", response.as(CancelResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}
	
	// Status Code : 400
		@Test
		public void test2() {
			try {

				CancelRequest cancelRequest = new CancelRequest();

				RequestHeader header = new RequestHeader();

				header.setSenderReference(UUID.randomUUID().toString());
				header.setSenderMember("TIB");
				header.setSender("TIB991");

				cancelRequest.setRequestHeader(header);
				cancelRequest.setLdMemberCode("TRASLDS");
				//cancelRequest.setBranchCode("MERKEZASL"); (eksik zorunlu alan)

				CancelRequestDepositorInfos cancelRequestDepositorInfos = new CancelRequestDepositorInfos();
				cancelRequestDepositorInfos.setAccountNo("1234");
				cancelRequestDepositorInfos.setIdentityOrTaxNo("12345678912");
				cancelRequestDepositorInfos.setMemberCode("KTK");
				cancelRequest.setDepositorInfos(cancelRequestDepositorInfos);

				CancelRequestCancelInfos cancelRequestCancelInfos = new CancelRequestCancelInfos();
				cancelRequestCancelInfos.setAmount("10");
				cancelRequestCancelInfos.setExactExportReference("123456");
				cancelRequestCancelInfos.setIsin("TRXERMAN1234");
				cancelRequestCancelInfos.setReason("C");
				cancelRequestCancelInfos.setType("K");

				cancelRequest.setCancelInfos(cancelRequestCancelInfos);

				Response response = ApiTestBase.sendPostRequest(END_POINT, cancelRequest);
				ApiTestBase.logResponse(response);

				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
			}
		}

}
