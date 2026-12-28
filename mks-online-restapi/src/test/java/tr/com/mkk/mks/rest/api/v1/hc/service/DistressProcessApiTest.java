package tr.com.mkk.mks.rest.api.v1.hc.service;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.hc.model.Distress;
import tr.com.mkk.mks.rest.api.v1.hc.model.DistressProcessRequest;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

public class DistressProcessApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/hc/distress-process";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			DistressProcessRequest request = new DistressProcessRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");
			request.setRequestHeader(header);
			
			request.setProcessType("2");
			request.setLevyDistressFileNo("a");
			request.setLevyDistressNotifyAgency("b");
			request.setFileNo("c");
			request.setNotifyAgency("d");
			request.setTotalDebts("e");
			request.setOrder("C");
			request.setLevyDistressCause("g");
			request.setDistInvsRegNo("6655449898");
			request.setExplanation("i");
			Distress distress = new Distress();
			distress.setAmount("2");
			distress.setDistAccNo("k");
			distress.setDistMemberCode("j");
			distress.setDistSubAccNo("l");
			distress.setIsin("n");
			distress.setMic("m");
			distress.setSecAddDefCode("o");
			List<Distress> list = new ArrayList<Distress>();
			list.add(distress);
			request.setDistressRecs(list);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(200, response.getStatusCode());
			assertEquals("U001", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {

			DistressProcessRequest request = new DistressProcessRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ACA");
			header.setSender("ACA991");
			request.setRequestHeader(header);
			request.setDistressRecs(null);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			assertEquals(400, response.getStatusCode());

		} catch (Exception e) {
			throw new AssertionError(" Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
}
