package tr.com.mkk.mks.rest.api.v1.us.ld.service;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.us.ld.model.Analyse;
import tr.com.mkk.mks.rest.api.v1.us.ld.model.NewExportRequest;
import tr.com.mkk.mks.rest.api.v1.us.ld.model.NewExportResponse;

public class NewExportApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/us/ld-new-export";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			NewExportRequest request = new NewExportRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			request.setIsin("A11138682736");
			request.setInvsAccNo("MKK7474");
			request.setInstCode("MKK73");
			request.setAmount("");
			request.setAnalyses(new ArrayList<Analyse>());
			request.setReason("dwdw3");
			request.setDepositMernisTaxNo("2838492579");
			request.setCustodyType("K");
			request.setDepositDate("fef");


			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("SP001", response.as(NewExportResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			NewExportRequest request = new NewExportRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			request.setIsin(null);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
