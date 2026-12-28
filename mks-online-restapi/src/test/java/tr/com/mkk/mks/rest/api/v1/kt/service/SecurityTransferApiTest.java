package tr.com.mkk.mks.rest.api.v1.kt.service;

import static org.junit.Assert.*;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecInfo;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferService;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class SecurityTransferApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/kt/securityTransfer";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			SecurityTransferService request = new SecurityTransferService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			SecInfo info = new SecInfo();
			info.setAmount(BigDecimal.TEN);
			info.setRcvAccNo("MKK");
			info.setProcessType("1");
			info.setMic("OKKK");
			info.setSendAccNo("IDI8884");
			info.setValueDate("20250410");
			info.setRcvSubAccNo("ODKE");
			info.setIsin("IJD388383976");
			info.setReasonCode("1");
			info.setRcvMemberCode("OKD994");
			info.setSendMemberCode("MKK");
			info.setPriority(10);
			info.setSecAddDefCode("MKK");
			info.setSendSubAccNo("MKKS");
			info.setLastExecutionTime("011530");
			info.setEarliestExecutionTime("011530");
			info.setProcessDate("20250410");
			info.setExpiryDate("20250410");
			request.setSecInfo(info);
			

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			SecurityTransferService request = new SecurityTransferService();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			//header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
