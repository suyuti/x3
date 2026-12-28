package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.IPTAL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY_IPTAL;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlSalesEntry;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * RT Gerçekleşen Satış İptallerinin Onay/Red İşlemlerinin Gerçekleşmesi İçin Yazılmış Bir Sınıftır.
 * 
 * @author vdogan
 * @ex-author gerdogdu
 */
@Component(name = MksComponent.Collateral)
public final class RT46 implements ErrorConstants {
	
	private static final String B020_ERROR_DESC = "R/T Hesabında Satılan Adetten Büyük Eşit Miktarda Bakiye Olmalıdır";

	/**
	 * MKK_RT_SOLD_CANCEL_PL_ACCEPT
	 * 
	 * İptal Edilen Satışı Onaylamak İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT)
	public SP processOrderSoldCancelPlAccept(SP inSp) throws KSPException {
		Session session = null;
		SP tempSp = new SP();
		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString("MKK_RT_MKK_MSJ_NO");
			String msgIdOid = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID);
			String plSalesEntryOid = inSp.getAsStringNotFound("MKK_PL_SALES_ENTRY_OID");
			String sender = inSp.getAsString("MKK_RT_SENDER");
			String senderMember = inSp.getAsString("MKK_RT_SENDER_MEMBER");
			String refMessageOid = "";

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_CODE, sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);

			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT46_PURPOSE_ACCEPT);
			
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_ID, relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_OID).toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			List<PlSalesEntry> plSalesEntryList = null;
			if (StringUtils.isNotBlank(plSalesEntryOid)) {
				plSalesEntryList = new ArrayList<>();
				plSalesEntryList.add(session.get(PlSalesEntry.class, plSalesEntryOid));
			}
			else
				plSalesEntryList = CollateralUtil.findPlSalesEntryByMsgId(refMessageOid);


			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT_INNER_PROCESS);
			executeSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			for (PlSalesEntry plSalesEntry:plSalesEntryList) {
				executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, plSalesEntry.getObjid());
				executeSP.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, msgIdOid);
				ServiceExecuter.execute(executeSP);
			} // end of while

			RT60.giveBackPlSalesTransaction(refMessageOid);

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, inSp.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(KSPParameterConstants.PARAM_KEY_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE));
			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}// end of method processOrderFirstAccept
	
	
	
	
	/**
	 * MKK_RT_SOLD_CANCEL_PL_ACCEPT_INNER_PROCESS
	 * 
	 * İptal Edilen Satışı Onaylamak İçin Yazılmış İç Çalışma Servisidir.
	 * 
	 * @param spin
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_ACCEPT_INNER_PROCESS)
	public SP soldCancelPlAcceptInnerProcess(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));
			String userType = spin.getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);
			
			CollateralUtil.lockObjectWithNoWait(plSalesEntry);

			String portfoyAccountOid = plSalesEntry.getAccountByRcvAccIdOid();
			String portfoySubAccountOid = plSalesEntry.getRcvSubaccNoOid();
			String isinsMicOid = plSalesEntry.getIsinMicOid();
			String additionalDefOid = plSalesEntry.getAddDefCodeOid();
			String custMemberOid = plSalesEntry.getMember();

			if (!plSalesEntry.getOpStat().equals(ONAY_IPTAL))
				throw new KSPException(M034_errorCode, "");

			SP tempSp = new SP();
			// Saklamacı Üye Kontrol İşlemleri
			CollateralUtil.validateMemberByOid(userType, CollateralConstants.RT46_PURPOSE_ACCEPT, KSPConstants.SENDER, plSalesEntry.getMember());

			// Isin, Mic Validation
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT42_PURPOSE_APPROVE);
			tempSp = ServiceExecuter.execute(tempSp);

			// Ek Tanm Kontrolu
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_OID, additionalDefOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_TYPE, KSPConstants.REHIN_TEMINAT);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT42_PURPOSE_APPROVE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_RECEIVER, KSPConstants.RECEIVER);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MBR_OID, custMemberOid);
			tempSp = ServiceExecuter.execute(tempSp);

			// Balance Control
			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ACCOUNT_OID, portfoyAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID, portfoySubAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID, additionalDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			boolean isB020error = false;
			if (tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
				if (tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE).toBigDecimal().compareTo(plSalesEntry.getAmount()) < 0)
					isB020error = true;
			}
			else
				isB020error = true;
			
			if(isB020error)
				throw new KSPException(B020_errorCode, B020_ERROR_DESC);

			plSalesEntry.setOpStat(IPTAL);
			session.update(plSalesEntry);
			session.flush();

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_MSGOID);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_OID, plSalesEntry.getMsgIdOid());
			tempSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, plSalesEntry.getMsgSeqNo());

			tempSp = ServiceExecuter.execute(tempSp);
			String instCodeOid = CollateralUtil.findInstCodeOidByCode(KSPConstants.RT_SAKLAMA_HESABINDAN_SATIS_IPTAL_TALIMATI).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID);
			SP findInstSp = new SP();
			SP createInstSp = new SP();
			
			String instDateStr = new MKKDateTime(true).toDateString();
			String instTimeStr = new MKKDateTime(false).toTimeString();

			SP instSP = new SP();
			instSP.setServiceName(MksServiceEnum.CREATE_INSTRUCTION_ID);				

			for (int i = 0; i < tempSp.getSize(KSPParameterConstants.PARAM_KEY_INST_TABLE); i++) {
				findInstSp.clear();
				findInstSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_BY_OID);
				findInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_OID, tempSp.get(KSPParameterConstants.PARAM_KEY_INST_TABLE, i, KSPParameterConstants.PARAM_KEY_INST_OID).toString());
				findInstSp = ServiceExecuter.execute(findInstSp);

				createInstSp.clear();
				createInstSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO, "1");
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_DATE, instDateStr);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS, KSPConstants.ANLIK);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TIME, instTimeStr);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME, KSPConstants.DEFAULT_INST_START_TIME);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME, KSPConstants.DEFAULT_INST_END_TIME);
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED, "N");
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY, "50");
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY, "0");
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID, plSalesEntry.getMember());
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID, plSalesEntry.getMember());
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID,instCodeOid);				
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ID, ServiceExecuter.execute(instSP).getAsString(KSPParameterConstants.PARAM_KEY_MKK_INST_ID));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, findInstSp.getAsString(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT, findInstSp.getAsString("AMOUNT"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER, findInstSp.getAsString("AMOUNT"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE, findInstSp.getAsString("VL_END_DATE"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE, findInstSp.getAsString("VL_END_DATE"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID, findInstSp.getAsString("RCV_ACC_OID"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID, findInstSp.getAsString("FROM_ACC_OID"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID, findInstSp.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID, findInstSp.getAsString("RCV_SUBACC_OID"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID, findInstSp.getAsString("FROM_SUBACC_OID"));
				createInstSp.put(KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID, spin.get(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
				ServiceExecuter.execute(createInstSp);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	

	/**
	 * MKK_RT_SOLD_CANCEL_PL_REFUSE
	 * 
	 * İptal Edilmiş Olan Satış İşlemini Red İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_REFUSE)
	public SP processOrderSoldCancelPlRefuse(SP inSp) throws KSPException {
		Session session = null;
		SP tempSp = new SP();
		Iterator<PlSalesEntry> listIterator = null;
		try {
			session = HibernateUtil.getSession();

			String relatedMsgId = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSG_ID);
			String plSalesEntryOid = inSp.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MKK_PL_SALES_ENTRY_OID);
			String sender = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER);
			String senderMember = inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String refMessageOid = "";

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_USER_CODE, sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);

			String userType = ServiceExecuter.execute(tempSp).getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);

			tempSp = CollateralUtil.askForPrivilage(sender, senderMember, CollateralConstants.RT46_PURPOSE_REFUSE);
			
			if (tempSp.isEmpty())
				throw new KSPException(MY04_errorCode, "Gönderen Kullanıcının Bu İşlemi Yapmaya Yetkisi Yoktur!.");

			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_MESSAGE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_ID, relatedMsgId);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				refMessageOid = tempSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_OID).toString();
			else
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Red Edilecek Referans Numarası Sistemde Bulunamadı!.");

			ArrayList<PlSalesEntry> plSalesEntryList = null;
			if (StringUtils.isNotBlank(plSalesEntryOid)) {
				plSalesEntryList = new ArrayList<>();
				plSalesEntryList.add(session.get(PlSalesEntry.class, plSalesEntryOid));
			}
			else
				plSalesEntryList = (ArrayList<PlSalesEntry>) CollateralUtil.findPlSalesEntryByMsgId(refMessageOid);

			listIterator = plSalesEntryList.iterator();

			PlSalesEntry plSalesEntry;
			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_REFUSE_INNER_PROCESS);
			executeSP.put(KSPParameterConstants.PARAM_KEY_USER_TYPE, userType);
			while (listIterator.hasNext()) {
				plSalesEntry = listIterator.next();
				executeSP.put(KSPParameterConstants.PARAM_KEY_OBJID, plSalesEntry.getObjid());
				ServiceExecuter.execute(executeSP);
			} // end of while

			tempSp = new SP();
			tempSp.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, inSp.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(KSPParameterConstants.PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(KSPParameterConstants.PARAM_KEY_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(KSPParameterConstants.PARAM_KEY_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE));
			CollateralUtil.makeCollateralNotificationInTx(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(listIterator);
		}

		return new SP();
	}// end of method processOrderFirstRefuse
	
	
	/**
	 * MKK_RT_SOLD_CANCEL_PL_REFUSE_INNER_PROCESS
	 * 
	 * İptal Edilmiş Olan Satış İşlemini Red İçin Yazılmış İç Çalışma Servisidir.
	 * 
	 * @param spin
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_SOLD_CANCEL_PL_REFUSE_INNER_PROCESS)
	public SP soldCancelPlRefuseInnerProcess(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			PlSalesEntry plSalesEntry = session.get(PlSalesEntry.class, spin.getAsString(KSPParameterConstants.PARAM_KEY_OBJID));

			String portfoySubAccountOid = plSalesEntry.getRcvSubaccNoOid();
			String portfoyAccountOid = plSalesEntry.getAccountByRcvAccIdOid();
			String isinsMicOid = plSalesEntry.getIsinMicOid();
			String additionalDefOid = plSalesEntry.getAddDefCodeOid();

			// Saklamacı Üye Kontrol İşlemleri
			SP tempSp = new SP();
			
			CollateralUtil.validateMemberByOid(spin.getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE), CollateralConstants.RT46_PURPOSE_REFUSE, KSPConstants.SENDER, plSalesEntry.getMember());

			// Balance Control
			tempSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ACCOUNT_OID, portfoyAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_SUBACCOUNT_OID, portfoySubAccountOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
			tempSp.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID, additionalDefOid);
			tempSp = ServiceExecuter.execute(tempSp);
			if (tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE_COUNT).toInteger() != 0) {
				if (new BigDecimal(tempSp.get(KSPParameterConstants.PARAM_KEY_BALANCE).toString()).compareTo(plSalesEntry.getAmount()) < 0)
					throw new KSPException(B020_errorCode, B020_ERROR_DESC);
			}
			else
				throw new KSPException(B020_errorCode, B020_ERROR_DESC);

			plSalesEntry.setOpStat(ONAY);
			session.update(plSalesEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
}// end of class