package tr.com.mkk.mks.rest.api.v1.tob.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.tob.model.TobTransactionListRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.TobTransactionListResponse;
import tr.com.mkk.mks.rest.api.v1.tob.model.TransactionListInfo;

public class TobEcTransactionListApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/tob/ec-transaction-list";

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

			TobTransactionListRequest request = new TobTransactionListRequest();
			request.setRequestHeader(header);
			TransactionListInfo info=new TransactionListInfo();
			info.setSecTypeDesc("BUĞDAY");
			info.setIdentity("12123453531");
			request.setTransactionListInfo(info);


			
			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals(0, response.as(TobTransactionListResponse.class).getTransactionList().size());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}

	}

	@Test
	public void businesErrorCase() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");

			TobTransactionListRequest request = new TobTransactionListRequest();
			request.setRequestHeader(header);
			TransactionListInfo info=new TransactionListInfo();
			info.setSecTypeDesc("BUĞDAY");
			request.setTransactionListInfo(info);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			TobTransactionListResponse responseList = response.as(TobTransactionListResponse.class);
			ApiTestBase.logResponse(response);

			assertEquals(ErrorConstants.US170_errorCode, responseList.getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarısız Oldu : " + e.getMessage(), e);
		}
	}

}
