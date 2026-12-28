package tr.com.mkk.mks.rest.api.v1.inv.service;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.inv.model.UpdateInvestorServiceRequest;
import tr.com.mkk.mks.rest.api.v1.inv.model.UpdateInvestorServiceRequestDomesticLegal;
import tr.com.mkk.mks.rest.api.v1.inv.model.UpdateInvestorServiceRequestInvestor;
import tr.com.mkk.mks.rest.api.v1.inv.model.UpdateInvestorServiceRequestParticipant;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;


public class UpdateInvestorApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/inv/update-investor";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			UpdateInvestorServiceRequest request = new UpdateInvestorServiceRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			
			UpdateInvestorServiceRequestInvestor investor = new UpdateInvestorServiceRequestInvestor();
			UpdateInvestorServiceRequestParticipant participant = new UpdateInvestorServiceRequestParticipant();
			UpdateInvestorServiceRequestDomesticLegal domesticLegal = new UpdateInvestorServiceRequestDomesticLegal();

			investor.setMemberCode("ATA");
			investor.setMemberCode("12359196");
			investor.setRegistryNumber("43432323");
			domesticLegal.setTaxpayerType("U");
			domesticLegal.setTaxIdentityNo("7300009208");
			domesticLegal.setTaxDepartment("TEST V.D");
			domesticLegal.setTitle("TEST TEST");
			
			participant.setDomesticLegal(domesticLegal);
			investor.setParticipant(participant);
		 
			request.setRequestHeader(header);
			request.investor(investor);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);

			// 200 Beklenen Başarılı Yanıt
			assertEquals(200, response.getStatusCode());

			// Başarılı test response kontrolü

			assertEquals("DB059", response.as(MkkResponse.class).getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}

	@Test
	public void test2() {
		try {
			UpdateInvestorServiceRequest request = new UpdateInvestorServiceRequest();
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
