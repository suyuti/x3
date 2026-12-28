package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.GetTransactionDetailsRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.GetTransactionDetailsResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TransactionDetailsInfo;

public class GetTransactionDetailsServiceApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "ttd/turib/transaction-detail";
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void successfullCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			GetTransactionDetailsRequest request = new GetTransactionDetailsRequest();
			request.setRequestHeader(header);
			
			
			TransactionDetailsInfo info = new TransactionDetailsInfo();
			info.setIsin("FTHTEST10064");
			info.setLwMemberCode("20250917");
			info.setPlcDetail("G");
			info.setValueDate("20250616");
			request.setTransactionDetailsInfo(info);
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals(ErrorConstants.T094_errorCode,	response.as(GetTransactionDetailsResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void businessErrorCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			GetTransactionDetailsRequest request = new GetTransactionDetailsRequest();
			request.setRequestHeader(header);
			request.setTransactionDetailsInfo(null);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
