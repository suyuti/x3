package tr.com.mkk.mks.rest.api.v1.th;

import static org.junit.Assert.assertEquals;

import java.util.UUID;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.th.model.MatchIdentitiesServiceRequest;

public class MatchIdentitiesApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/th/match-identities";

	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}

	@Test
	public void test1() {
		try {

			MatchIdentitiesServiceRequest request = new MatchIdentitiesServiceRequest();

			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("ATA");
			header.setSender("ATA991");
			
			request.getMatch().setMemberCode("ATA");
			request.getMatch().setAccountNumber("2958946274");
			
			
//			request.getMatch().getParticipants().getAccountParticipant().setCustomerId("49712223");
//			request.getMatch().getParticipants().getAccountParticipant().setRegistryNumber("43436508");
//			request.getMatch().getParticipants().getAccountParticipant().setTaxpayerType("L");
//			request.getMatch().getParticipants().getAccountParticipant().setPartnershipRatio("100");
//			
//			request.getMatch().getParticipants().getAccountParticipant().getParticipant().getDomesticReal().setName("SALİM");
//			request.getMatch().getParticipants().getAccountParticipant().getParticipant().getDomesticReal().setSurname("KILIÇ");
//			request.getMatch().getParticipants().getAccountParticipant().getParticipant().getDomesticReal().setIdentityNumber("23456789122");
//			request.getMatch().getParticipants().getAccountParticipant().getParticipant().getDomesticReal().setBirthDate("19851214");
//			
//			request.getMatch().getParticipants().getAccountParticipant().getAddress().setAddressType("A");
//			request.getMatch().getParticipants().getAccountParticipant().getAddress().setCellTelephoneNumber("5369817003");
		 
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
			MatchIdentitiesServiceRequest request = new MatchIdentitiesServiceRequest();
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
