package tr.com.mkk.ksp.collateral.presentation.aurora;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_REQUEST_TYPE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CEKILECEK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CHOICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MEMBER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSJ_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REQUEST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MEMBER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_VEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.RT20;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * REhin/Teminat çıkış işlemleri için yazılmış bir sınıftır
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
public class RT20AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	/**
	 * Ekran üzerinden Rehin/Teminat çıkış işlevini gerçekleştirir
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT20_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			int totalSize  = inBag.getSize(PARAM_KEY_MKK_RT_TABLE);
			if (totalSize == 0)
				ExceptionHandler.throwCSException("Lütfen Çekilecek Kıymet Detayını Girerek Tekrar Deneyiniz");

			boolean check = false;
			for (int i = 0; i < totalSize; i++) {
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0")
						|| inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0.000"))) {
					check = true;
					break;
				}
			}

			if (!check)
				ExceptionHandler.throwCSException("İşlemi Gerçekleştirmek İçin Kıymet Detayına Adet Giriniz");

			SP spOut = createMessage(inBag, KSPConstants.REHIN_TEMINAT, CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);

			String senderUserOid = spOut.getAsString(MESSAGE_PARAM_SENDER_USER_OID);
			String request       = inBag.get(PARAM_KEY_MKK_RT_REQUEST).toString(); // Update or  New

			SP msgRelParam = new SP();
			msgRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, inBag.get(PARAM_KEY_MKK_RT_FROM_MBR_CODE).toString());// Gönderen
			msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE   , inBag.get(PARAM_KEY_MKK_RT_VALOR_DATE).toString());// Valör
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE  , inBag.get(PARAM_KEY_MKK_RT_TO_MBR_CODE).toString());// Saklamacı
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT   , inBag.get(PARAM_KEY_MKK_RT_TO_ACCOUNT).toString());// Alacakli
			msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, inBag.get(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).toString());// Saklama
			msgRelParam.put(PARAM_KEY_MKK_RT_REF          , inBag.get(PARAM_KEY_MKK_RT_REF).toString());// RT
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER       , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER,  CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
	
			RT20.orderFreeCheck(msgRelParam);

			SP orderRelParam = new SP();
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_ENTRY);
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE       , "");
			orderRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE      , msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE   , msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE     , msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT      , msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT   , msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_REF             , msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID      , spOut.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID          , spOut.getAsString(PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER          , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER   , CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, spOut.get(PARAM_KEY_MSG_FUNCTION_OID).toString());
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE            , KSPConstants.REHIN_TEMINAT);
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE         , CollateralConstants.RT20_PURPOSE_EXIT_ENTRY);

			String serviceResult;
			StringBuilder errorMessageBuilder = new StringBuilder();
			
			// Get Order Related Information
			for (int i = 0; i < totalSize; i++) {
				if (!(inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0")
						|| inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString().equals("0.000"))) {

					orderRelParam.put(PARAM_KEY_MKK_RT_ORDER_NO           , i + 1);// Emir Sıra Numarası
					orderRelParam.put(PARAM_KEY_MKK_RT_NEDEN              , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_NEDEN).toString());// RT  Verme Nedeni
					orderRelParam.put(PARAM_KEY_MKK_RT_MIC                , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_MIC).toString());// MIC
					orderRelParam.put(PARAM_KEY_MKK_RT_ISIN               , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_ISIN).toString());// ISIN
					orderRelParam.put(PARAM_KEY_MKK_RT_EK_TANIM           , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_EK_TANIM).toString());// Ek Tanım
					orderRelParam.put(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO).toString());// Gönderen Yatırımcı Hesabı
					orderRelParam.put(PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO).toString());// Gönderen Yatırımcı Alt Hesap
					orderRelParam.put(PARAM_KEY_MKK_RT_CEKILECEK_ADET     , inBag.get(PARAM_KEY_MKK_RT_TABLE, i, PARAM_KEY_MKK_RT_CEKILECEK_ADET).toString());// Adet
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP                , inBag.get(PARAM_KEY_MKK_RT_EXP).toString());// Açıklama

					if (request.equals(RT_REQUEST_TYPE_UPDATE)) {
						orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, inBag.get(PARAM_KEY_MKK_RT_MSGID).toString());
						orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, inBag.get(PARAM_KEY_MKK_RT_EMIR_SIRA_NO).toString());
					}
					
					serviceResult = CollateralUtil.checkOrderParamExecuteServiceInNewTxWithoutException(orderRelParam, i);
					if (StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (errorMessageBuilder.length() == 0)
				createScreenMessage(outBag, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID) + " Referans Numarası ile RT Çıkış İşlemleriniz Gerçekleştirilmiştir");
			else
				createScreenMessage(outBag, CollateralUtil.getErrorMessage(orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID), errorMessageBuilder));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Rehin/Teminat Giriş İşlemi Yapılmış ve Onaylanmış Bilgileri Çıkış İçin
	 * Ekrana Getiren Servistir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT20_TRANSFER_TO_PORTFOLIO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT20_TRANSFER_TO_PORTFOLIO)
	public static CSBag transfer2Portfolio(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		CollateralUtil.validateTransfer2PortfolioForRT2030(inBag);
		try {
			Session session = HibernateUtil.getSession();

			createRemoteCallLog(inBag);
			
			// Get Related Information from The Bag
			String csdMemberCode = inBag.get(PARAM_KEY_CUSTODIAN_MEMBER_CODE).toString().trim();
			String csdAccountNumber = inBag.get(PARAM_KEY_CUSTODIAN_ACCOUNT_NUMBER).toString().trim();
			String csdSubAccountNumber = inBag.get(PARAM_KEY_CUSTODIAN_SUB_ACCOUNT_NUMBER).toString().trim();
			String memberCode = inBag.get(PARAM_KEY_MEMBER_CODE).toString().trim();
			String reference = inBag.get(PARAM_KEY_REFERENCE).toString().trim();
			String sndAccNo = inBag.get(PARAM_KEY_RT_VEREN_HESAP).toString().trim();

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put(PARAM_KEY_ACC_NO, csdAccountNumber);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String csdAccountOid = "";
			if (!tempSp.isEmpty())
				csdAccountOid = tempSp.get(PARAM_KEY_ACC_OID).toString();
			else
				ExceptionHandler.throwCSException("Saklama Hesabı bulunamadı!");

			String subAccountOid = "";
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put(QUERY_PARAM_SUB_ACC_CODE, csdSubAccountNumber);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty()) {
				ExceptionHandler.throwCSException("Saklama Alt Hesabı bulunamadı!");
			}
			else
				subAccountOid = tempSp.get(QUERY_PARAM_SUB_ACC_OID).toString();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, csdMemberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String csdMemberOid = "";
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Saklamacı Üye Bulunamadı");
			else
				csdMemberOid = tempSp.get(PARAM_KEY_MBR_OID).toString();

			String fromMemberOid = "";
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put(PARAM_KEY_MEMBER_ID, memberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.isEmpty())
				ExceptionHandler.throwCSException("Gönderen Üye Bulunamadı");
			else
				fromMemberOid = tempSp.get(PARAM_KEY_MBR_OID).toString();

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			tempSp.put(PARAM_KEY_ACC_NO, sndAccNo);
			tempSp.put(PARAM_KEY_MEMBER_ID, memberCode);
			tempSp = ServiceExecuter.execute(tempSp);
			String sndrAccIdOid = "";
			if (!tempSp.isEmpty())
				sndrAccIdOid = tempSp.get(PARAM_KEY_ACC_OID).toString();
			else
				ExceptionHandler.throwCSException("RT Veren Hesabı bulunamadı!");

			if (reference.trim().equals(""))
				reference = " ";
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ple from PlList ple  ");
			queryBuilder.append(" where ple.memberByRcvMbrIdOid=:csdMemberOid ");
			queryBuilder.append("   and ple.accountBySdrAccIdOid=:sndrAccIdOid ");
			queryBuilder.append("   and ple.accountByPlRcvAccIdOid=:AccountObjid ");
			queryBuilder.append("   and ple.rcvSubaccNoOid=:SubAccountObjid ");
			queryBuilder.append("   and ple.memberBySdrMbrIdOid=:memberOid ");
			queryBuilder.append("   and ple.plContractno=:reference ");
			
			Query<PlList> query = session.createQuery(queryBuilder.toString());
			query.setParameter("csdMemberOid", csdMemberOid);
			query.setParameter("AccountObjid", csdAccountOid);
			query.setParameter("sndrAccIdOid", sndrAccIdOid);
			query.setParameter("SubAccountObjid", subAccountOid);
			query.setParameter("memberOid", fromMemberOid);
			query.setParameter("reference", reference);

			List<PlList> plListList = query.list();

			int index = 0;

			for (PlList plList : plListList) {
				String plListOid = plList.getObjid();

				List<PlBalance> list = getPLBalanceList(plListOid);
				if (!list.isEmpty()) {
					for (int i = 0; i < list.size(); i++) {
						PlBalance plBalance = list.get(i);
						if (!plBalance.getPlBalance().equals(BigDecimal.ZERO)) {
							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
							tempSp.put(PARAM_KEY_OID, plList.getAccountBySdrAccIdOid());
							tempSp = ServiceExecuter.execute(tempSp);
							String senderAccountNo = "";
							if (!tempSp.isEmpty())
								senderAccountNo = tempSp.get(PARAM_KEY_ACC_NO).toString();

							String senderMbrId = tempSp.get(PARAM_KEY_MEMBER_ID).toString();

							outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_CHOICE, 0);
							outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO, senderAccountNo);
							outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_NEDEN, plList.getPlReason());

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
							tempSp.put(PARAM_KEY_MEMBER_ID, senderMbrId);
							tempSp.put(PARAM_KEY_ACC_NO, senderAccountNo);
							tempSp = ServiceExecuter.execute(tempSp);
							String senderTitle = "";
							if (!tempSp.isEmpty())
								senderTitle = tempSp.getAsString(PARAM_KEY_TITLE);

							outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_SENDER_TITLE, senderTitle);

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
							tempSp.put(PARAM_KEY_ISIN_MIC_OID, plBalance.getIsinsMicOid());
							tempSp = ServiceExecuter.execute(tempSp);
							if (tempSp.isEmpty()) {
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_MIC, "");
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_ISIN, "");
							}
							else {
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_MIC, tempSp.get(PARAM_KEY_MIC).toString());
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_ISIN, tempSp.get(PARAM_KEY_ISIN).toString());
							}

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
							tempSp.put(PARAM_KEY_ADD_DEF_OID, plBalance.getSecAdditionalDefOid());
							tempSp = ServiceExecuter.execute(tempSp);
							if (tempSp.isEmpty())
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_EK_TANIM, "");
							else
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_EK_TANIM, tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString());

							outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_RT_BAKIYE, plBalance.getPlBalance().toString());

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
							tempSp.put(QUERY_PARAM_SUB_ACC_OID, plList.getSdrSubaccNoOid());
							tempSp = ServiceExecuter.execute(tempSp);
							if (tempSp.isEmpty())
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, "");
							else
								outBag.put(PARAM_KEY_ENTRY_TABLE, index, PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString());

							index++;
						}
					}
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * Rehin/Teminat Çıkış Bilgilerinin Detay Olarak Gösterilmesini Sağlamak
	 * İçin Yazılmış Bir Servistir.
	 * 
	 * @author gerdogdu
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_RT20_SHOW_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_RT20_SHOW_DETAIL)
	public static CSBag showRtExitDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String plEntryOid = inBag.get(PARAM_KEY_MKK_RT_OID).toString();

			// Tablo Bilgileri

			String mesajNo = "";
			String emirSiraNo = "";
			String valorTarihi = "";
			String mesajDate = "";
			String toMember = "";
			String toMemberName = "";
			String toAccount = "";
			String toSub = "";
			String fromMember = "";
			String fromMemberName = "";
			String contractNo = "";
			String expl = "";
			String fromAccount = "";
			String reason = "";
			String mic = "";
			String isin = "";
			String ekTanim = "";
			String adet = "0";
			String fromSub = "";
			
			// Create Related Query
			Query<PlEntry> query = session.createQuery("select pl from PlEntry pl where pl.objid =:objid and pl.altArtFlag is null ");
			query.setParameter(QUERY_PARAM_OBJID, plEntryOid);
			List<PlEntry> plEntryList = query.list();

			if (!plEntryList.isEmpty()) {
				PlEntry plEntry = plEntryList.get(0);

				String plListOid = CollateralUtil.findPlList(plEntry);
				PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

				SP tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
				tempSp.put(PARAM_KEY_MESSAGE_OID, plEntry.getMsgIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mesajDate = tempSp.get(KSPConstants.MESSAGE_PARAM_PREPARATION_DATE).toString();
					mesajNo = tempSp.get(KSPConstants.MESSAGE_PARAM_MESSAGE_ID).toString();
				}

				// Valor Tarihi
				if (plEntry.getValorDate() != null) {
					valorTarihi = plEntry.getValorDate();
				}

				// Emir Sıra No
				if (plEntry.getMsgSeqNo() != -1) {
					emirSiraNo = String.valueOf(plEntry.getMsgSeqNo());
				}

				// Mic,isin
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				tempSp.put(PARAM_KEY_ISIN_MIC_OID, plEntry.getIsinsMicOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					mic = tempSp.get(PARAM_KEY_MIC).toString();
					isin = tempSp.get(PARAM_KEY_ISIN).toString();
				}

				// Ek Tanim
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					ekTanim = tempSp.get(PARAM_KEY_ADD_DEF_CODE).toString();
				}

				// Gönderen Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberBySdrMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
				}

				// Gönderen Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountBySdrAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
				}

				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_MEMBER_ID, fromMember);
				tempSp.put(PARAM_KEY_ACC_NO, fromAccount);
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty())
					fromMemberName = tempSp.getAsString(PARAM_KEY_TITLE);

				// Gönderen Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getSdrSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					fromSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				}

				// Adet Bilgisi
				if (!plEntry.getAmount().equals(new BigDecimal("-1"))) {
					adet = plEntry.getAmount().toString();
				}

				// Alan Üye
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put(PARAM_KEY_OID, plEntry.getMemberByRcvMbrIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toMember = tempSp.get(PARAM_KEY_MBR_ID).toString();
					toMemberName = tempSp.get(PARAM_KEY_MBR_TITLE).toString();
				}

				// Alan Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				tempSp.put(PARAM_KEY_OID, plEntry.getAccountByPlRcvAccIdOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toAccount = tempSp.get(PARAM_KEY_ACC_NO).toString();
				}

				// Alan Alt Hesap
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				tempSp.put(QUERY_PARAM_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
				tempSp = ServiceExecuter.execute(tempSp);
				if (!tempSp.isEmpty()) {
					toSub = tempSp.get(QUERY_PARAM_SUB_ACC_CODE).toString();
				}

				// Açıklama
				if (plEntry.getPlComment() != null) {
					expl = plEntry.getPlComment();
				}

				// Referans
				if (plEntry.getPlContractno() != null) {
					contractNo = plEntry.getPlContractno();
				}

				// Reaosn
				if (plEntry.getPlReason() != null) {
					reason = plEntry.getPlReason();
				}

				outBag.put(PARAM_KEY_MKK_RT_MKK_MSJ_NO, mesajNo);
				outBag.put(PARAM_KEY_MKK_RT_MSJ_DATE, mesajDate);
				outBag.put(PARAM_KEY_MKK_RT_VALOR_DATE, valorTarihi);
				outBag.put(PARAM_KEY_MKK_RT_REFERANS, contractNo);
				outBag.put(PARAM_KEY_MKK_RT_REASON, reason);
				outBag.put(PARAM_KEY_MKK_RT_SENDER, fromMember);
				outBag.put(PARAM_KEY_MKK_RT_SENDER_ACCOUNT, fromAccount);
				outBag.put(PARAM_KEY_MKK_RT_SENDER_SUB_ACCOUNT, fromSub);
				outBag.put(PARAM_KEY_MKK_RT_RECEIVER, toMember);
				outBag.put(PARAM_KEY_MKK_RT_SAKLAMACI_HESAP_NO, toAccount);
				outBag.put(PARAM_KEY_MKK_RT_SAKLAMACI_ALT_HESAP, toSub);
				outBag.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, emirSiraNo);
				outBag.put(PARAM_KEY_MKK_RT_MIC, mic);
				outBag.put(PARAM_KEY_MKK_RT_ISIN, isin);
				outBag.put(PARAM_KEY_MKK_RT_EK_TANIM, ekTanim);
				if (plBalance != null) // Fix for plBalance null condition
					outBag.put(PARAM_KEY_MKK_RT_BAKIYE, plBalance.getPlBalance().toString());
				else
					outBag.put(PARAM_KEY_MKK_RT_BAKIYE, "");
				
				outBag.put(PARAM_KEY_MKK_RT_AMOUNT, adet);
				outBag.put(PARAM_KEY_MKK_RT_ACIKLAMA, expl);
				outBag.put(PARAM_KEY_MKK_RT_TO_MEMBER_NAME, toMemberName);
				outBag.put(PARAM_KEY_MKK_RT_FROM_MEMBER_NAME, fromMemberName);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	private static List<PlBalance> getPLBalanceList(String plListOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<PlBalance> query = session.createQuery("select plBal from PlBalance plBal where plBal.plOid = :plListOid");
			query.setParameter(QUERY_PARAM_PL_LIST_OID, plListOid);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}
}