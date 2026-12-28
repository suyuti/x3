package tr.com.mkk.ksp.edistress;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EDistressDS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.JOB_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.KIMLIK_GERCEK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_DIBS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_FON;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_HS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SP_PARAM_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_CEVAP_HESAP_YOK_DIGER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_CEVAP_HESAP_YOK_IPTAL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_DEFAULT_BRANCH_CODE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_KIYMET_SINIFI_DIGER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_KIYMET_SINIFI_FON;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_KIYMET_SINIFI_HS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_KIYMET_SINIFI_OST;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.EHACIZ_KIYMET_TUR_DIGER;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ACC_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AD;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_AMOUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BABA_ADI;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_BIRTH_DATE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_REQUEST_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DIST_TYPE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_DURUM;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_FATHER_NAME;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_FIRST_NAME;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_GERCEK_TUZEL;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_HBNO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_LAST_NAME;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MEMBER_ID_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_MERNIS;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_PACKAGE_ID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_REF_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_RESPONSE_ACC_OID;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SECURITY_PRICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_SOYAD;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TABLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_NO;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TAX_OFFICE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_TITLE;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.SP_PARAM_VDKOD;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.GP_MAX_PARTICIPATION_COUNT;
import static tr.com.mkk.ksp.edistress.internal.EDistressConstants.GP_MIN_SEC_AMOUNT;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.interfaces.EDistressPackageInf;
import tr.com.mkk.dao.interfaces.EDistressResponseInf;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.edistress.internal.EDistressConstants;
import tr.com.mkk.ksp.edistress.internal.EDistressResponsePreparerEngine;
import tr.com.mkk.ksp.edistress.internal.EDistressUtil;
import tr.com.mkk.ksp.edistress.internal.enums.DistressType;
import tr.com.mkk.ksp.edistress.internal.enums.PackageType;
import tr.com.mkk.ksp.edistress.internal.enums.RequestReplyFlag;
import tr.com.mkk.ksp.edistress.internal.enums.RequestStatusCode;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressRequest;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponse;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponseAccount;
import tr.com.mkk.ksp.edistress.orm.ESGKDistressResponseAccountDHA;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EDistress)
public class HC152 extends EDistressResponsePreparerEngine  {
	
	// Important Flag !!
	private static final boolean IS_FOR_SGK = true;
	
	/**
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128414
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC152_PREPARE_EDISTRESS_RESPONSES)
	public SP processResponse(SP spIn) throws KSPException {
		int orderCount = 0;
		try {
			int maxQueryCount = Integer.parseInt(spIn.getAsString(SP_PARAM_MAX_QUERY_COUNT));
			
			// Get PackageInfo (BANKA_IN) >>   packageType : 1, opStat = GR
			List<EDistressPackageInf> requestPackageList = EDistressUtil.getEDistressPackage(PackageType.HACIZ_ISTEK, IS_FOR_SGK);
		
			// Process each package
			orderCount = processRequestPackageList(requestPackageList, maxQueryCount, IS_FOR_SGK);
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.FATAL, "Error occured while processing HC152 Engine...", ex);
		}
		finally {
			spIn.put(JOB_QUERY_SIZE, orderCount);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC152_PREPARE_EDISTRESS_RESPONSE_RECORD)
	public SP prepareRequestRecord(SP spIn) throws KSPException {
		return prepareResponseInNewTx(spIn, IS_FOR_SGK);
	}
	
	/**
	 * EHaciz kısa cevap hazırlamak için yazılmış servis MKK_HC152_CREATE_EHACIZ_SHORT_RESPONSE
	 * 
	 * @param eDistressRequest
	 * @param paketId
	 * @param durum
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC152_CREATE_EHACIZ_SHORT_RESPONSE)
	public SP prepareEDistressShortResponse(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession(EDistressDS);

			ESGKDistressRequest distressRequest = session.get(ESGKDistressRequest.class, spIn.getAsString(SP_PARAM_DIST_REQUEST_OID));

			// Lock request object
			EDistressUtil.lockObject(distressRequest, session);
			
			// Get response list
			List<EDistressResponseInf> responseList = EDistressUtil.getEDistressResponseList(distressRequest.getPackageId(), distressRequest.getTaxOffice(), distressRequest.getHbno(), IS_FOR_SGK);
			
			if (!responseList.isEmpty()) {
				distressRequest.setReplyFlag(RequestReplyFlag.CEVAP_MEVCUT.getDbValue());
				session.update(distressRequest);
				session.flush();

				StringBuilder logBuilder = new StringBuilder();
				logBuilder.append("HC152 Kısa Cevap Hazırlama süreci cevabı olan bir kayıt için hata almıştır !\n");
				logBuilder.append("DistressRequest objesinin ReplyFlag degeri 2 yapılmıştır.");
				logBuilder.append("\n * DistressRequest.objid = " + distressRequest.getObjid());
				logBuilder.append("\n * Cevap sayisi = " + responseList.size());
				MkkLogger.log(MkkLevel.WARN, logBuilder.toString());

				return new SP();
			}

			ESGKDistressResponse response = new ESGKDistressResponse();
			response.setName            (spIn.getAsString(SP_PARAM_AD));
			response.setSurname         (spIn.getAsString(SP_PARAM_SOYAD));
			response.setFatherName      (spIn.getAsString(SP_PARAM_BABA_ADI));
			response.setMernis          (spIn.getAsString(SP_PARAM_MERNIS));
			response.setHbno            (spIn.getAsString(SP_PARAM_HBNO));
			response.setTaxNo           (spIn.getAsString(SP_PARAM_TAX_NO));
			response.setTaxOffice       (EDistressUtil.eightDigitFormattedTaxOffice(spIn.getAsString(SP_PARAM_TAX_OFFICE)));
			response.setFatherName      (spIn.getAsString(SP_PARAM_BABA_ADI));
			response.setRequestPackageId(spIn.getAsString(SP_PARAM_PACKAGE_ID));
			response.setOpStat(StringUtils.equals(spIn.getAsString(SP_PARAM_DURUM), RequestStatusCode.HACIZ_IPTAL.getDbValue()) ? EHACIZ_CEVAP_HESAP_YOK_IPTAL : EHACIZ_CEVAP_HESAP_YOK_DIGER);
			
			session.save(response);
			session.flush();
			
			distressRequest.setReplyFlag(RequestReplyFlag.YANIT_VERILDI.getDbValue());
			session.update(distressRequest);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Bakiyesi olanlar için cevabı ehaciz cevabı hazırlayan servis MKK_HC152_CREATE_EHACIZ_RESPONSE
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC152_CREATE_EHACIZ_RESPONSE)
	public SP createResponse(SP spIn) throws KSPException {
		SP tempSP = new SP();
		try {
			Session session = HibernateUtil.getSession(EDistressDS);
			
			BigDecimal minSecPrice =  new BigDecimal(CacheUtil.getGeneralParamByKeyCode(GP_MIN_SEC_AMOUNT, "0.01").getKeyValue());
			
			// Genel bilgilerin hazırlandığı yer
			ESGKDistressResponse response = new ESGKDistressResponse();
			response.setTaxOffice       (EDistressUtil.eightDigitFormattedTaxOffice(spIn.getAsString(SP_PARAM_TAX_OFFICE)));
			response.setHbno            (spIn.getAsString(SP_PARAM_HBNO));
			response.setMernis          (spIn.getAsString(SP_PARAM_MERNIS));
			response.setTaxNo           (spIn.getAsString(SP_PARAM_TAX_NO));
			response.setRequestPackageId(spIn.getAsString(SP_PARAM_PACKAGE_ID));
			
			List<DistressInformation> distInfoList = EDistressUtil.getDistressInformationListByOpStat(DistressType.E_SGK_HACIZ.getDbValue(), spIn.getAsString(SP_PARAM_HBNO), EDistressUtil.sixDigitFormattedTaxOffice(spIn.getAsString(SP_PARAM_TAX_OFFICE)));
			if (!distInfoList.isEmpty()) {
				tempSP.put(SP_PARAM_OID, distInfoList.get(0).getDistressInvOid());
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
				tempSP = ServiceExecuter.execute(tempSP);
				if(!tempSP.existsKey(SP_PARAM_GERCEK_TUZEL))
					throw new KSPException(ErrorConstants.HC005_errorCode, "Yatirimci Sicil Numarasi Sistemde Bulunamadi");
				
				if (tempSP.getAsString(SP_PARAM_GERCEK_TUZEL).equals(KIMLIK_GERCEK)) {
					response.setName(StringUtils.substring(tempSP.getAsString(SP_PARAM_FIRST_NAME), 0, 20));
					response.setSurname(StringUtils.substring(tempSP.getAsString(SP_PARAM_LAST_NAME), 0, 32));
					response.setFatherName(StringUtils.substring(tempSP.getAsString(SP_PARAM_FATHER_NAME), 0, 20));
				}
				else {
					response.setSurname(StringUtils.substring(tempSP.getAsString(SP_PARAM_TITLE), 0, 32));
					response.setName(StringUtils.substring(tempSP.getAsString(SP_PARAM_TITLE), 33, 52));
					response.setFatherName(StringUtils.substring(tempSP.getAsString(SP_PARAM_TITLE), 53, 72));
				}

				response.setDogumTarihi(StringUtils.isEmpty(tempSP.getAsString(SP_PARAM_BIRTH_DATE)) ? ""
				        : MKKDateTimeUtil.formatAsMKKDate((MKKDateTimeUtil.parseMKKDateFormattedString(tempSP.getAsString(SP_PARAM_BIRTH_DATE)))));
			}
			else
				throw new KSPException(ErrorConstants.HC071_errorCode, "Haciz bilgilerine (DIST_INFO) ulaşılamamıştır.");

			session.save(response);
			session.flush();

			ESGKDistressRequest distressRequest = session.get(ESGKDistressRequest.class, spIn.getAsString(SP_PARAM_DIST_REQUEST_OID));
			
			// Lock ESGKDistressRequest object
			EDistressUtil.lockObject(distressRequest, session);

			distressRequest.setReplyFlag(RequestReplyFlag.YANIT_VERILDI.getDbValue());
			session.update(distressRequest);
			session.flush();

		    // Hesap bilgilerinin hazırlandığı yer
			if (spIn.getAsString(SP_PARAM_DURUM).equals(RequestStatusCode.BAKIYE_VAR.getDbValue()) || spIn.getAsString(SP_PARAM_DURUM).equals(RequestStatusCode.MUTABAKAT_SONRASI_BAKIYE_YOK_TEKRARLI.getDbValue())) {
				SP balanceSP;
				SP secPriceSP;
				SP istirakBilgisi;
				
				BigDecimal amount;
				BigDecimal secPrice;
				BigDecimal reference;
				BigDecimal tryAmount;
				
				String isinMicOid;
				String addDefCodeOid;
				String responseAccountOid;
				
				boolean bakiyeVar = false;
				
				// İştirakler için DHA bilgisi oluşturma için kullanılıyor
				DistressInformation distressInformation = EDistressUtil.getDistressInformation(DistressType.E_SGK_HACIZ.getDbValue(), spIn.getAsString(SP_PARAM_HBNO), EDistressUtil.sixDigitFormattedTaxOffice(spIn.getAsString(SP_PARAM_TAX_OFFICE)));
				
				
				int index = 0;
				int maxParticipationCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(GP_MAX_PARTICIPATION_COUNT, "30").getKeyValue());
				
				List<BigDecimal> referenceList = EDistressUtil.getDistInfoRelReferenceList(DistressType.E_SGK_HACIZ.getDbValue(), spIn.getAsString(SP_PARAM_HBNO),  EDistressUtil.sixDigitFormattedTaxOffice(spIn.getAsString(SP_PARAM_TAX_OFFICE)));
				
				BigDecimal scaleAmount = BigDecimal.ZERO;
				
				for (int i = 0; i < referenceList.size(); i++) {
					reference = referenceList.get(i);
					istirakBilgisi = EDistressUtil.getIstirakSayisi(reference);
					
					// Get distressList
					List<DistressList> distressLists = EDistressUtil.getDistressList(reference);
					
					for (DistressList distressList : distressLists) {
						balanceSP = EDistressUtil.getDistBalance(distressList.getObjid());
						
						for (int j = 0; j < balanceSP.getSize(SP_PARAM_TABLE); j++) {
							index = 1;
							isinMicOid    = balanceSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_ISIN_MIC_OID);
							addDefCodeOid = balanceSP.getAsString(SP_PARAM_TABLE, j, SP_PARAM_ADD_DEF_CODE_OID);
							amount        = balanceSP.get(SP_PARAM_TABLE, j, SP_PARAM_AMOUNT).toBigDecimal();
							
							// Get Security Price
							secPriceSP = EDistressUtil.getIsinPriceAndDate(isinMicOid);
							secPrice = secPriceSP.get(SP_PARAM_SECURITY_PRICE).toBigDecimal();
							
							// ESGKDistressResponseAccountDHA.amount
							tryAmount = amount.multiply(secPrice).setScale(2, RoundingMode.HALF_EVEN);
							
							scaleAmount = amount.setScale(2, RoundingMode.HALF_EVEN) ;
							
							MkkLogger.log(MkkLevel.INFO, "minSecPrice : " + minSecPrice);

							//Kıymet Miktarı 0.01 den büyükse ENT_HACIZ_CVP_HESAP_BIL, ENT_HACIZ_CVP_HESAP_BIL_DHA oluşturulmakta.
							if (scaleAmount.compareTo(minSecPrice) >= 0) {
								bakiyeVar     = true;
								// Create ESGKDistressResponseAccount record
								responseAccountOid = createResponseAccountRecord(response.getObjid(), distressList, addDefCodeOid, isinMicOid, amount, tryAmount, IS_FOR_SGK);
								
								// Rehin için DHA bilgisi oluşturuluyor
								if (index <= maxParticipationCount  && !StringUtils.isEmpty(distressList.getPlListOid()))
								{
									createDistressResponseAccountDHA(index, responseAccountOid, "", tryAmount, distressList.getPlListOid());
									index++;
								}
								
								// İştirakler için DHA bilgisi oluşturulmakta
								if (index <= maxParticipationCount  && istirakBilgisi.getSize(SP_PARAM_TABLE) > 1) {
									for (int k = 0; k < istirakBilgisi.getSize(SP_PARAM_TABLE); k++) {
										if (index <= maxParticipationCount
												&& (distressInformation != null)
										        && (!((StringUtils.defaultString(istirakBilgisi.getAsString(SP_PARAM_TABLE, k, SP_PARAM_VDKOD))).equals(distressInformation.getTaxOffice()))
										                || !istirakBilgisi.getAsString(SP_PARAM_TABLE, k, SP_PARAM_HBNO).equals(distressInformation.getFileNo()))) {
	
											createDistressResponseAccountDHA(index, responseAccountOid, istirakBilgisi.getAsString(SP_PARAM_TABLE, k, SP_PARAM_DIST_TYPE), tryAmount, istirakBilgisi.getAsString(SP_PARAM_TABLE, k, SP_PARAM_REF_NO));
											index++;
										}
									}
								}
							}
							else {
								MkkLogger.log(MkkLevel.INFO, "distListOid : " + distressList.getObjid() + " , " + isinMicOid + "isinMicOid'li isinin kıymet miktarı 0.01'den küçüktür.");
							}
						}

						HibernateUtil.evict(distressList);
					}
				}
				if (!bakiyeVar) {
					ESGKDistressResponse result = session.get(ESGKDistressResponse.class, response.getObjid());
					result.setOpStat(EHACIZ_CEVAP_HESAP_YOK_DIGER);
					session.update(result);
					session.flush();
					
					distressRequest.setOpStat(RequestStatusCode.CEVAP_HAZIRLARKEN_BAKIYE_YOK.getDbValue());
					session.update(distressRequest);
					session.flush();
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC152_CREATE_EDISTRESS_RESPONSE_ACCOUNT)
	public SP createResponseAccount(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String responseOid     =  spIn.getAsString(EDistressConstants.SP_PARAM_DIST_RESPONSE_OID);
			String addDefCodeOid   =  spIn.getAsString(EDistressConstants.SP_PARAM_ADD_DEF_CODE_OID);
			String isinMicOid      =  spIn.getAsString(EDistressConstants.SP_PARAM_ISIN_MIC_OID);
			String plListOid       =  spIn.getAsString(EDistressConstants.SP_PARAM_PL_LIST_OID);
			String fromSubAccIdOid =  spIn.getAsString(EDistressConstants.SP_PARAM_SUB_ACC_ID_OID);
			String fromCsdAccIdOid =  spIn.getAsString(EDistressConstants.SP_PARAM_CSD_ACC_ID_OID);
			String fromMbrIdOid    =  spIn.getAsString(EDistressConstants.SP_PARAM_MBR_ID_OID);
			BigDecimal amount      =  spIn.get(EDistressConstants.SP_PARAM_AMOUNT).toBigDecimal();
			BigDecimal tryAmount   =  spIn.get(EDistressConstants.SP_PARAM_TOTAL_TRL_AMOUNT).toBigDecimal();

			Member accMember;
			PlList plListRecord;
			SP accountSP = null;

			// Get isin
			SP isinSP   = EDistressUtil.getIsinSP(isinMicOid);
			String isin = isinSP.getAsString(EDistressConstants.SP_PARAM_ISIN);
			
			// Find secClass of isin
			String secClassCode = EDistressUtil.getSecClassCode(isin);

			ESGKDistressResponseAccount responseAccount = new ESGKDistressResponseAccount();
			responseAccount.setBlockAmount(tryAmount);
			
			if (secClassCode.equals(SECURITY_CLASS_CODE_FON)) {
				responseAccount.setSecClass(EHACIZ_KIYMET_SINIFI_FON);
			}
			else if (secClassCode.equals(SECURITY_CLASS_CODE_HS)) {
				responseAccount.setSecClass(EHACIZ_KIYMET_SINIFI_HS);
			}
			else if (secClassCode.equals(SECURITY_CLASS_CODE_DIBS) || secClassCode.equals(SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				responseAccount.setSecClass(EHACIZ_KIYMET_SINIFI_OST);
			}
			else {
				responseAccount.setSecClass(EHACIZ_KIYMET_SINIFI_DIGER);
			}

			Session session = HibernateUtil.getSession();

			// Rehindeki bilgileri için PLList tablosuna gidilmektedir
			if (!StringUtils.isEmpty(plListOid)) {
				plListRecord = session.get(PlList.class, plListOid);

				accountSP = EDistressUtil.getAccountSP(plListRecord.getAccountBySdrAccIdOid());
				accMember = session.get(Member.class, accountSP.getAsString(SP_PARAM_MEMBER_ID_OID));
				responseAccount.setAccountNo(accountSP.getAsString(SP_PARAM_ACC_NO));
				responseAccount.setMbrId(EDistressUtil.getMemberId(plListRecord.getMemberBySdrMbrIdOid()));
			}
			else {
				accountSP = EDistressUtil.getAccountSP(fromCsdAccIdOid);
				accMember = session.get(Member.class, accountSP.getAsString(SP_PARAM_MEMBER_ID_OID));
				responseAccount.setAccountNo(accountSP.getAsString(SP_PARAM_ACC_NO));
				responseAccount.setMbrId(EDistressUtil.getMemberId(fromMbrIdOid));
			}
			
			String uniqueAccountId32Char = java.util.UUID.randomUUID().toString().replace("-", "");
			
			responseAccount.setDistressResponseOid(responseOid);
			responseAccount.setAddDefCode(EDistressUtil.getAddDefCode(addDefCodeOid));
			responseAccount.setIsin(isin);
			responseAccount.setIsinAmount(amount.setScale(2, RoundingMode.HALF_EVEN));
			responseAccount.setSecType(EHACIZ_KIYMET_TUR_DIGER);
			responseAccount.setSubAccount(EDistressUtil.getSubAccountCode(fromSubAccIdOid));
			responseAccount.setBranchCode(EHACIZ_DEFAULT_BRANCH_CODE);
			responseAccount.setBranchName(accMember.getTitle());
			responseAccount.setAccountId(uniqueAccountId32Char); 

			Session eDistressSession = HibernateUtil.getSession(EDistressDS);
			eDistressSession.save(responseAccount);
			eDistressSession.flush();

			spOut.put(SP_PARAM_RESPONSE_ACC_OID, responseAccount.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private static void createDistressResponseAccountDHA(int index, String responseAccountOid, String distType, BigDecimal tryAmount, String refNo) throws KSPException {
		try {
			ESGKDistressResponseAccountDHA disAccountDHA = new ESGKDistressResponseAccountDHA();
			disAccountDHA.setAmount(tryAmount);
			disAccountDHA.setDistressResponseAccountOid(responseAccountOid);
			disAccountDHA.setExplanation(refNo);
			disAccountDHA.setDistressOrderId(index);
			
			if (StringUtils.isNotEmpty(distType))
				disAccountDHA.setCode(Integer.parseInt(distType));
			else
				disAccountDHA.setCode(Integer.parseInt(DistressType.REHINDEN_HACIZ.getDbValue()));
			
			EntityUtil.saveOrUpdateEntity(disAccountDHA, EDistressDS);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}