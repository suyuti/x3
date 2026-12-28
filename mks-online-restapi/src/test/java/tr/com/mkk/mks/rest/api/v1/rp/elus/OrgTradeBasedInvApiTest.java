package tr.com.mkk.mks.rest.api.v1.rp.elus;

import static org.junit.Assert.*;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.OrgTradeBasedInvRequest;
import tr.com.mkk.mks.rest.api.v1.rp.elus.model.OrgTradeBasedInvResponse;

public class OrgTradeBasedInvApiTest {
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/rp/elus/org-trade-based-inv";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void successfullTest() {
		try {
			
			OrgTradeBasedInvRequest request = new OrgTradeBasedInvRequest();
			
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			
			request.setRequestHeader(header);
			request.setExchDate(MKKDateTimeUtil.formatAsMKKDate());
			request.setAccountNo("12345");
			request.setIsin("TRXERMAN1234");
			request.setNetDcFlag("D");
			request.setShowItemsHaveBalance(false);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals(0, response.as(OrgTradeBasedInvResponse.class).getOrgMarketTradingInfo().size());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void badRequestTest() {
		try {
			
			OrgTradeBasedInvRequest request = new OrgTradeBasedInvRequest();
			
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			
			request.setRequestHeader(header);
			//request.setExchDate("20250325"); //zorunlu alan
			request.setAccountNo("12345");
			request.setIsin("TRXERMAN1234");
			request.setNetDcFlag("D");
			request.setShowItemsHaveBalance(false);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void businessErrorTest() {
		try {
			
			OrgTradeBasedInvRequest request = new OrgTradeBasedInvRequest();
			
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			
			request.setRequestHeader(header);
			request.setExchDate(MKKDateTimeUtil.formatAsMKKDate());
			request.setAccountNo("12345");
			request.setIsin("TRXERMAN1234");
			request.setNetDcFlag("W"); 
			request.setShowItemsHaveBalance(false);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("US323", response.as(OrgTradeBasedInvResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
}

