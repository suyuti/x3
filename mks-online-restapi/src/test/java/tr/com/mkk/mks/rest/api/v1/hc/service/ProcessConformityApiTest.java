package tr.com.mkk.mks.rest.api.v1.hc.service;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.hc.model.ProcessConformityInfo;
import tr.com.mkk.mks.rest.api.v1.hc.model.ProcessConformityRequest;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class ProcessConformityApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/hc/process-conformity";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			ProcessConformityRequest request = new ProcessConformityRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");
			request.setRequestHeader(header);
			ProcessConformityInfo info = new ProcessConformityInfo();
			info.setProcessType("Y");
			info.setMemberCode("ACA");
			info.setAccountNo("36566");
			info.setProcessDate("20080613");
			info.setReferenceNo("1");
			List<ProcessConformityInfo> list = new ArrayList<ProcessConformityInfo>();
			list.add(info);
			request.setProcessConformityInfo(list);


			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("HC012", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			ProcessConformityRequest request = new ProcessConformityRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");
			request.setRequestHeader(header);
			request.setProcessConformityInfo(null);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
