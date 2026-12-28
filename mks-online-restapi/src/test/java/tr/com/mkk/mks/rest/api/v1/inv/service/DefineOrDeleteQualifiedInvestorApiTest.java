package tr.com.mkk.mks.rest.api.v1.inv.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.inv.model.DefineOrDeleteQualifiedInvestorServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class DefineOrDeleteQualifiedInvestorApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/inv/dod-qualified-investor";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			DefineOrDeleteQualifiedInvestorServiceRequest request = new DefineOrDeleteQualifiedInvestorServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			
			request.setProcessType("E");
			request.setMemberCode("ATA");
			request.setRegistryNumber("14127867");

 
		 
			request.setRequestHeader(header);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü

			assertEquals("TH251", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {
			DefineOrDeleteQualifiedInvestorServiceRequest request = new DefineOrDeleteQualifiedInvestorServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			request.setRequestHeader(header);
			

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 400 Beklenen Başarılı Yanıt
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}


}
