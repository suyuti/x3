package tr.com.mkk.mks.rest.api.v1.um.service;

import static org.junit.Assert.*;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.um.model.ReportQueryInfo;
import tr.com.mkk.mks.rest.api.v1.um.model.ReportQueryRequest;
import tr.com.mkk.mks.rest.api.v1.um.model.ReportQueryResponse;

public class ReportQueryApiTest {
	
	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/um/report-query";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			ReportQueryRequest request = new ReportQueryRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TRBRSLD");
			header.setSender("TRBRSLD991");
			request.setRequestHeader(header);
			ReportQueryInfo reportQueryInfo = new ReportQueryInfo();
			reportQueryInfo.setAccountNumber("1");
			reportQueryInfo.setMemberCode("ACA");
			reportQueryInfo.setReportEndDate("20250526");
			reportQueryInfo.setReportStartDate("20250528");
			request.setReportQueryInfo(reportQueryInfo);


			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("Y350", response.as(ReportQueryResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			ReportQueryRequest request = new ReportQueryRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("MASAK");
			header.setSender("MASAK991");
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
