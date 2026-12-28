package tr.com.mkk.mks.rest.api.v1.db.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.db.model.DibsTradeRequest;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
public class DibsTradeApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/db/dibs-trade";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	//Status Code : 200
	@Test
	public void test1() {
		try {

			RequestHeader header = new RequestHeader();

			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");

			DibsTradeRequest dibsTradeRequest = new DibsTradeRequest();
			

			dibsTradeRequest.setRequestHeader(header);
			dibsTradeRequest.setMemberCode("TIB");
			dibsTradeRequest.setTradeAccNo("DBDEPO");
			dibsTradeRequest.setInvestorAccNo("19999999");
			dibsTradeRequest.setIsin("TRT160266T12");
			dibsTradeRequest.setTradeType("S");
			dibsTradeRequest.setProcessType("B");
			dibsTradeRequest.setAmount("100");
			dibsTradeRequest.setExplanation("AÇIKLAMA");

			Response response = ApiTestBase.sendPostRequest(END_POINT, dibsTradeRequest);

			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("Y179", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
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

				DibsTradeRequest dibsTradeRequest = new DibsTradeRequest();

				dibsTradeRequest.setRequestHeader(header);
				dibsTradeRequest.setMemberCode("TIB");
				dibsTradeRequest.setTradeAccNo("DBDEPO");
				//dibsTradeRequest.setInvestorAccNo("1"); Eksik parametre
				dibsTradeRequest.setIsin("TRT160266T12");
				dibsTradeRequest.setTradeType("S");
				dibsTradeRequest.setProcessType("B");
				dibsTradeRequest.setAmount("100");
				dibsTradeRequest.setExplanation("AÇIKLAMA");

				Response response = ApiTestBase.sendPostRequest(END_POINT, dibsTradeRequest);

				ApiTestBase.logResponse(response);
				assertEquals(400, response.getStatusCode());

			} catch (Exception e) {
				throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
			}
		}

}
