package tr.com.mkk.mks.rest.api.v1.sgk.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkBalanceQueryInfo;
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkBalanceQueryRequest;
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkBalanceQueryResponse;

public class SgkBalanceQueryApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/sgk/balance-query";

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

			SgkBalanceQueryRequest request = new SgkBalanceQueryRequest();
			request.setRequestHeader(header);
			SgkBalanceQueryInfo info = new SgkBalanceQueryInfo();
			info.setTaxIdentityNo("30830711");
			request.setBalanceQueryInfo(info);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals(0, response.as(SgkBalanceQueryResponse.class).getInvestorBalanceList().size());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void businessErrorCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			SgkBalanceQueryRequest request = new SgkBalanceQueryRequest();
			request.setRequestHeader(header);
			SgkBalanceQueryInfo info = new SgkBalanceQueryInfo();
			info.setTaxIdentityNo("30830711");
			request.setBalanceQueryInfo(info);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(ErrorConstants.TM926_errorCode,
							response.as(SgkBalanceQueryResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
