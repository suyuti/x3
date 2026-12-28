package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static org.junit.Assert.*;

import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import io.restassured.response.Response;
import tr.com.mkk.mks.rest.api.util.ApiTestBase;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractResponse;

public class CreateContractApiTest {

	private static final String BASE_URL = "http://127.0.0.1:7001/api/v1";
	private static final String END_POINT = "/ttd/turib/create-contract";
	
	@Before
	public void setUp() {
		ApiTestBase.setBaseUrl(BASE_URL);
	}
	
	@Test
	public void test1() {
		try {
			
			CreateContractRequest request = new CreateContractRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
			header.setSender("TIB991");
			request.setRequestHeader(header);
			
			List<CreateContractInfo> createContractInfoList = new ArrayList<CreateContractInfo>();
			CreateContractInfo createContractInfo = new CreateContractInfo();
			
			createContractInfo.setContractNo("FTHTEST100");
			createContractInfo.setSettlementDate("20250919");
			createContractInfo.setTransactionDate("20250919");
			createContractInfo.setSellerMemberId("TIB");
			createContractInfo.setSellerAccNo("250153");
			createContractInfo.setBuyerMemberId("ACA");
			createContractInfo.setBuyerAccNo("1");
			createContractInfo.setIsin("TRXYYY111113");
			createContractInfo.setAddDefCode("A");
			createContractInfo.setAmount("1");
			createContractInfo.setContractType("0");
			
			createContractInfoList.add(createContractInfo);
			request.setCreateContractInfoList(createContractInfoList);

			Response response = ApiTestBase.sendPostRequest(END_POINT, request);

			// Yanıtı Logla
			ApiTestBase.logResponse(response);
			
			assertEquals(200, response.getStatusCode());
			assertEquals("0000", response.as(CreateContractResponse.class).getResponse().getResponseCode());

		} catch (Exception e) {
			throw new AssertionError("Test Başarız Oldu : " + e.getMessage(), e);
		}
	}
	
	@Test
	public void test2() {
		try {
			
			CreateContractRequest request = new CreateContractRequest();
			RequestHeader header = new RequestHeader();
			header.setSenderReference(UUID.randomUUID().toString());
			header.setSenderMember("TIB");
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
