package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_KABUL;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ILK_RED;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_DUZELTME;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.KABUL_ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.ONAY;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALAN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRECT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_ADD_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_NEW_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_NEW_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_NEW_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_NEW_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_OLD_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_PL_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RT_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_TARIHI;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressInfoRelation;
import tr.com.mkk.ksp.distress.orm.DistressList;
import tr.com.mkk.ksp.distress.orm.DistressTransactions;

/**
 * Çıkış RT Bilgisinin Kabul Onay/Red Onay/Güncelleme Yapılması İşlemi için yazılmış sınıf.
 * 
 * @author memek
 * @ex-author vdogan
 * @ex-author gerdogdu
 * @param inSp
 * @return SP
 * @throws KSPException
 */
@Component(name = MksComponent.Collateral)
public final class RT26 implements ErrorConstants {

	/**
	 * MKK_RT_EXIT_PL_ACCEPT
	 * 
	 * Çıkış İlk Kabul Almış Kayıtların Kabul Alması İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_ACCEPT)
	public SP processOrderExitPlAccept(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId    = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String acceptedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderUserCode  = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember    = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
		
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, acceptedOrderNo);
			
			// Emir Sıra Numaralarının Durumu KG Olmalıdır
			if (!plEntry.getOpStat().equals(ILK_KABUL))
				throw new KSPException(M029_errorCode, "Emir Sıra Numaralarının Durumu KG Olmalıdır");

			// ELUS icin zorunlu ve tekil olmali!
			CollateralUtil.checkContractNo(plEntry, RT_CIKIS);
			
			// Saklamacı Uye Kodunu alalim
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(plEntry.getMemberByRcvMbrIdOid());

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT26_PURPOSE_ACCEPT);
			
			// Making common validations for RT22/24/26
			CollateralUtil.makeCommonValidationsForExitApprove(plEntry, senderUserCode, senderMember, CollateralConstants.RT26_PURPOSE_ACCEPT);

			// PlEntry i lock layalim
			EntityUtil.lockObjectWithNoWait(plEntry);

			String msgIdOid = plEntry.getMsgIdOid();
			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String secAddDefOid = plEntry.getSecAdditionalDefOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String valorDate = plEntry.getValorDate();

			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

			// RT SATIS ISLEMELERI (U030)
			if (StringUtils.isEmpty(plEntry.getDistListOid()))
				checkRetransferFlag(fromMemberOid);

			String plListOid = CollateralUtil.findPlList(plEntry);

			PlBalance plBalance = CollateralUtil.investorAccountListExist(plListOid, plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());
			
			DistressBalance distBalance = CollateralUtil.getDefinedDistressBalance(plEntry.getDistListOid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());
			
			if (!StringUtils.isEmpty(plEntry.getDistListOid())) {
				if (plEntry.getAmount().compareTo(distBalance.getAmount()) > 0)
					throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır ");
			}
			else {
				if (plBalance != null) {
					EntityUtil.lockObjectWithNoWait(plBalance);

					if (CollateralUtil.isPlExitFlagY(plBalance.getObjid()))
						throw new KSPException(RT26_errorCode, "PL_EXIT_FLAG = Y ise rehin teminat çıkış işlemi yapılamaz");

					if (plBalance.getPlBalance().compareTo(plEntry.getAmount()) < 0)
						throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
				}
				else
					throw new KSPException(B056_errorCode, "Yatırımcı İşlem Listesinde Bakiye Olmalıdır");
			}

			String instId = talimatId; // Talimat Numarası Servisten Alınacak
			String instSeqNo = Integer.toString(1);
			String instCodeOid = CollateralUtil.findInstCodeOidByCode(KSPConstants.REHIN_TEMINAT_CIKIS_TALIMATI).getAsString(PARAM_KEY_MKK_INST_CODE_OID);
			String instDate = new MKKDateTime(true).toDateString();
			String addDefCodeOid = plEntry.getSecAdditionalDefOid();
			String instStatus = KSPConstants.ANLIK;
			String instTime = new MKKDateTime(false).toTimeString();
			BigDecimal amount = plEntry.getAmount();
			String startDate = new MKKDateTime(valorDate).toString();
			String startTime = KSPConstants.DEFAULT_INST_START_TIME;
			String endDate = new MKKDateTime(valorDate).toString();
			String endTime = KSPConstants.DEFAULT_INST_END_TIME;
			String pieced = "N";
			BigDecimal priority = new BigDecimal("50");
			BigDecimal csdType = new BigDecimal("0");
			BigDecimal msgSequence = new BigDecimal(plEntry.getMsgSeqNo());

			plEntry.setOpStat(KABUL_ONAY);

			SP tempSp = new SP();
			
			if (StringUtils.isEmpty(plEntry.getDistListOid())) {
				// Creating instruction without elus isin balance operations
				SP instructionSP = new SP();
				instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				instructionSP.put(PARAM_KEY_MKK_INST_ID, instId);
				instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO, instSeqNo);
				instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID, instCodeOid);
				instructionSP.put(PARAM_KEY_MKK_INST_DATE, instDate);
				instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, addDefCodeOid);
				instructionSP.put(PARAM_KEY_MKK_INST_STATUS, instStatus);
				instructionSP.put(PARAM_KEY_MKK_INST_TIME, instTime);
				instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT, amount.toString());
				instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER, amount.toString());
				instructionSP.put(PARAM_KEY_MKK_INST_START_DATE, startDate);
				instructionSP.put(PARAM_KEY_MKK_INST_START_TIME, startTime);
				instructionSP.put(PARAM_KEY_MKK_INST_END_DATE, endDate);
				instructionSP.put(PARAM_KEY_MKK_INST_END_TIME, endTime);
				instructionSP.put(PARAM_KEY_MKK_INST_PIECED, pieced);
				instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY, priority.toString());
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID, toMemberOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID, fromMemberOid);
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID, toAccountOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID, fromAccountOid);
				instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID, isinMicOid);
				instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID, toSubAccOid);
				instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID, fromSubAccOid);
				instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY, csdType.toString());
				instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO, msgSequence);
				instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID, msgIdOid);
				instructionSP.put(PARAM_KEY_MKK_INST_DONT_ADD_ELUS_BALANCE_LOG, true);

				tempSp = ServiceExecuter.execute(instructionSP);

				plEntry.setInstOid(tempSp.getAsString(PARAM_KEY_MKK_INST_OID));

				session.update(plEntry);
				session.flush();

				// Update elus balance log entry record
				CollateralUtil.updateElusEntryRecord(plEntry, tempSp.getAsString(PARAM_KEY_MKK_INST_OID), false);
				
				// Manually adding Elus Isin Balance record after setting instOid
				instructionSP.put(PARAM_KEY_MKK_INST_OID, tempSp.getAsString(PARAM_KEY_MKK_INST_OID));
				instructionSP.setServiceName(MksServiceEnum.INST_ADD_ELUS_ISIN_BALANCE_BY_INSTRUCTION);
				ServiceExecuter.execute(instructionSP);

				String oldBalance = plBalance.getPlBalance().toString();
				plBalance.setPlBalance(plBalance.getPlBalance().subtract(plEntry.getAmount()));

				session.update(plBalance);
				session.flush();

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				tempSp.put(PARAM_KEY_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
				tempSp = ServiceExecuter.execute(tempSp);
				
				if (!tempSp.isEmpty()) {
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_HK_UPDATE_RIGHT_USERS);
					tempSp.put(PARAM_KEY_HK_ISIN_MIC_OID, plEntry.getIsinsMicOid());
					tempSp.put(PARAM_KEY_HK_ADD_DEF_OID, plEntry.getSecAdditionalDefOid());
					tempSp.put(PARAM_KEY_HK_MBR_ID_OID, plEntry.getMemberByRcvMbrIdOid());
					tempSp.put(PARAM_KEY_HK_ACC_OID, plEntry.getAccountByRcvAccIdOid());
					tempSp.put(PARAM_KEY_HK_SUB_ACC_OID, plEntry.getRcvSubaccNoOid());
					tempSp.put(PARAM_KEY_HK_PL_LIST_OID, plListOid);
					tempSp.put(PARAM_KEY_RT_AMOUNT, plEntry.getAmount());
					tempSp.put(PARAM_KEY_HK_OLD_BALANCE, oldBalance);
					tempSp.put(PARAM_KEY_HK_NEW_BALANCE, plBalance.getPlBalance().toString());
					tempSp.put(PARAM_KEY_SENDER, senderUserCode);
					tempSp.put(PARAM_KEY_HK_NEW_MBR_OID, plEntry.getMemberBySdrMbrIdOid());
					tempSp.put(PARAM_KEY_HK_NEW_ACC_OID, plEntry.getAccountBySdrAccIdOid());
					tempSp.put(PARAM_KEY_HK_NEW_SUB_ACC_CODE_OID, plEntry.getSdrSubaccNoOid());
					ServiceExecuter.execute(tempSp);
					
					tempSp.clear();
					tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
					tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				}
				else
					throw new KSPException(H014_errorCode, "Ek Tanım Sistemde Bulunamadı");

			}
			else {
				tempSp.clear();
				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE));

				session.update(plEntry);
				session.flush();

				distBalance.setAmount(distBalance.getAmount().subtract(plEntry.getAmount()));
				session.update(distBalance);
				session.flush();

				DistressInfoRelation dir = CollateralUtil.findRelatedRefNo(plEntry.getDistListOid());
				
				// çıkış hareket kaydı
				DistressTransactions disTrans = new DistressTransactions();
				disTrans.setAmount(plEntry.getAmount());
				disTrans.setTrlAmount(null);
				disTrans.setDistListOid(plEntry.getDistListOid());
				disTrans.setExecAmount(plEntry.getAmount());
				disTrans.setIsinMicOid(isinMicOid);
				disTrans.setOpStat(ONAY);
				disTrans.setOpType("C");
				disTrans.setSecAddDefOid(addDefCodeOid);
				disTrans.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				disTrans.setRelatedRefOid(dir.getDistInfo().getObjid());
				disTrans.setExchPriceDate(null);
				disTrans.setInstOid("");
				disTrans.setTransDate(new MKKDateTime().getDateTime());
				disTrans.setTransReason(CollateralConstants.HACIZLI_RT_CIKIS);
				
				Query<Object[]> queryRef = session.createQuery("select pl,dl from DistressList dl,PlList pl where dl.objid =:distListOid and pl.objid = dl.plListOid");
				queryRef.setParameter("distListOid", plEntry.getDistListOid());
				List<Object[]> resultList = queryRef.list();
				
				PlList pl = new PlList();
				DistressList dl = new DistressList();
				if (!resultList.isEmpty()) {
					Object[] obj = resultList.get(0);
					pl = (PlList) obj[0];
					dl = (DistressList) obj[1];
				}
				
				DistressList distList = CollateralUtil.findRelatedDistList(dl, pl);
				DistressBalance dbalance = CollateralUtil.getDefinedDistressBalance(distList.getObjid(), isinMicOid, addDefCodeOid);
				if (null != dbalance) {
					dbalance.setAmount(dbalance.getAmount().add(plEntry.getAmount()));
				}
				else {
					dbalance = new DistressBalance();
					dbalance.setAmount(plEntry.getAmount());
					dbalance.setDistListOid(distList.getObjid());
					dbalance.setIsinsMicOid(isinMicOid);
					dbalance.setSecAddDefOid(secAddDefOid);
				}
				
				dir = CollateralUtil.findRelatedRefNo(distList.getObjid());
				
				// giriş hareket kaydı
				DistressTransactions disTransGiris = new DistressTransactions();
				disTransGiris.setAmount(plEntry.getAmount());
				disTransGiris.setTrlAmount(null);
				disTransGiris.setDistListOid(distList.getObjid());
				disTransGiris.setExecAmount(plEntry.getAmount());
				disTransGiris.setIsinMicOid(isinMicOid);
				disTransGiris.setOpStat(ONAY);
				disTransGiris.setOpType("G");
				disTransGiris.setSecAddDefOid(addDefCodeOid);
				disTransGiris.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				disTransGiris.setRelatedRefOid(dir.getDistInfo().getObjid());
				disTransGiris.setExchPriceDate(null);
				disTransGiris.setInstOid("");
				disTransGiris.setTransDate(new MKKDateTime().getDateTime());
				disTransGiris.setTransReason(CollateralConstants.HACIZLI_RT_CIKIS);
			
				session.saveOrUpdate(dbalance);
				session.save(disTransGiris);
				session.save(disTrans);
				session.flush();
			}
			
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MESSAGE_ID, inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, acceptedOrderNo);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, CollateralUtil.getAccFromMbrAccOid("", toAccountOid));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put(PARAM_KEY_ALAN_HESAP, CollateralUtil.getAccFromMbrAccOid("", plEntry.getAccountByPlRcvAccIdOid()));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_ISIN, CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_EK_TANIM, CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, CollateralUtil.getAccFromMbrAccOid("", fromAccountOid));
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_REFUSE
	 * 
	 * İlk Red Almış Çıkış Kayıtlarının Red Edilmesi İçin Yazılmış Bir Servistir
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_REFUSE)
	public SP processOrderExitPlRefuse(SP inSp) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();

			String relatedMsgId   = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String refusedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String refusedExp     = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);
			String senderUserCode = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");

			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, refusedOrderNo);
			
			// Saklamacı Uye Kodunu alalim
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(plEntry.getMemberByRcvMbrIdOid());

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT26_PURPOSE_REFUSE);

			CollateralUtil.lockObjectWithNoWait(plEntry);
			
			// Emir Sıra Numaralarının Durumu RG Olmalıdır
			if (!plEntry.getOpStat().equals(ILK_RED))
				throw new KSPException(MF21_errorCode, "Emir Sıra Numaralrının Durumu İlk Red Olmalıdır");

			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String valorDate = plEntry.getValorDate();
			BigDecimal amount = plEntry.getAmount();

			// ToMember Kodunu alalim
			String toMbrCode = CollateralUtil.getMbrCodeFromOid(toMemberOid);

			// FromMember Kodunu alalim
			String fromMbrId = CollateralUtil.getMbrCodeFromOid(fromMemberOid);

			plEntry.setOpStat("RO");
			plEntry.setPlComment(refusedExp);

			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, refusedOrderNo);
			tempSp.put(PARAM_KEY_CANCEL_EXP, refusedExp);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, CollateralUtil.getAccFromMbrAccOid(toMbrCode, toAccountOid));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put(PARAM_KEY_ALAN_HESAP, CollateralUtil.getAccFromMbrAccOid(toMbrCode, plEntry.getAccountByPlRcvAccIdOid()));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_ISIN, CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_EK_TANIM, CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, CollateralUtil.getAccFromMbrAccOid(fromMbrId, fromAccountOid));
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);
			
			if (StringUtils.isEmpty(plEntry.getDistListOid())) {
				tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			}
			else {
				tempSp.clear();
				tempSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION, CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE);
				tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, CollateralUtil.getMsgFunctionOid(CollateralConstants.RT26_DISTRESS_MAIL_PURPOSE));
			}

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * MKK_RT_EXIT_PL_FINAL_CORRECTION
	 * 
	 * Cıkışı yapılmak istenen RT Kayıtlarını Düzeltmek İçin Yazılmış Bir
	 * Servisitr.
	 * 
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_RT_EXIT_PL_FINAL_CORRECTION)
	public SP processOrderExitPlFinalCorrection(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String relatedMsgId     = inSp.getAsString(PARAM_KEY_MKK_RT_MKK_MSJ_NO);
			String correctedOrderNo = inSp.getAsString(PARAM_KEY_MKK_RT_EMIR_SIRA_NO);
			String senderUserCode   = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER);
			String senderMember     = inSp.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER);
			String expl             = inSp.getAsString(PARAM_KEY_MKK_RT_EXP);

			String userType = CollateralUtil.getUserType(senderUserCode);

			// Mesaj REferansını Bulalım
			String refMessageOid = CollateralUtil.getMessageOid(relatedMsgId);
			if (StringUtils.isEmpty(refMessageOid))
				throw new KSPException(MF31_errorCode, "Sistem Hatası. Kabul Edilecek Referans Numarası Sistemde Bulunamadı!.");
			
			PlEntry plEntry = CollateralUtil.findOrderStatus(refMessageOid, correctedOrderNo);

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			String rcvMbrId = CollateralUtil.getMbrCodeFromOid(plEntry.getMemberByRcvMbrIdOid());

			// Gönderen Kullanıcının Saklamacı Üyede İşlem Yapma Yetkisi Olmalıdır
			CollateralUtil.checkHasPrivilage(senderUserCode, rcvMbrId, CollateralConstants.RT26_PURPOSE_CORRECTION);
			
			CollateralUtil.lockObjectWithNoWait(plEntry);
			
			if (!(plEntry.getOpStat().equals(ILK_KABUL) || plEntry.getOpStat().equals(ILK_RED)))
				throw new KSPException(M029_errorCode, "Gönderilen Emirin Durumu İlk Kabul veya İlk Red Olmalıdr");

			String fromMemberOid = plEntry.getMemberBySdrMbrIdOid();
			String toMemberOid = plEntry.getMemberByRcvMbrIdOid();
			String fromAccountOid = plEntry.getAccountBySdrAccIdOid();
			String toAccountOid = plEntry.getAccountByRcvAccIdOid();
			String fromSubAccOid = plEntry.getSdrSubaccNoOid();
			String toSubAccOid = plEntry.getRcvSubaccNoOid();
			String isinMicOid = plEntry.getIsinsMicOid();
			String plRef = plEntry.getPlContractno();
			String plReason = plEntry.getPlReason();
			String explanation = plEntry.getPlComment();
			String addDefOid = plEntry.getSecAdditionalDefOid();
			String valorDate = plEntry.getValorDate();
			BigDecimal amount = plEntry.getAmount();

			// Saklamacı Üye Kontrolü
			CollateralUtil.validateMemberByOid(userType, CollateralConstants.RT26_PURPOSE_CORRECTION, KSPConstants.RECEIVER, plEntry.getMemberByRcvMbrIdOid());

			plEntry.setOpStat(KABUL_DUZELTME);
			plEntry.setPlComment(expl);

			session.update(plEntry);
			session.flush();

			SP tempSp = new SP();
			tempSp.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			tempSp.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			tempSp.put(PARAM_KEY_ORDER_INDEX, inSp.getAsString(PARAM_KEY_ORDER_INDEX));
			tempSp.put(PARAM_KEY_MESSAGE_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
			tempSp.put(PARAM_KEY_MSG_FUNCTION_OID, inSp.getAsString(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
			tempSp.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			tempSp.put(PARAM_KEY_MESAJ_NO, relatedMsgId);
			tempSp.put(PARAM_KEY_EMIR_SIRA_NO, correctedOrderNo);
			tempSp.put(PARAM_KEY_CORRECT_EXP, expl);
			tempSp.put(PARAM_KEY_TYPE, inSp.getAsString(PARAM_KEY_MKK_RT_TYPE));
			tempSp.put(PARAM_KEY_PURPOSE, inSp.getAsString(PARAM_KEY_MKK_RT_PURPOSE));
			tempSp.put(PARAM_KEY_GONDEREN_UYE_KODU, CollateralUtil.getMbrCodeFromOid(fromMemberOid));
			tempSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, CollateralUtil.getMbrCodeFromOid(toMemberOid));
			tempSp.put(PARAM_KEY_ALAN_HESAP, CollateralUtil.getAccFromMbrAccOid("", plEntry.getAccountByPlRcvAccIdOid()));
			tempSp.put(PARAM_KEY_VALOR_TARIHI, valorDate);
			tempSp.put(PARAM_KEY_SAKLAMA_HESAP, CollateralUtil.getAccFromMbrAccOid("", toAccountOid));
			tempSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(toSubAccOid));
			tempSp.put(PARAM_KEY_REFERANS, plRef);
			tempSp.put(PARAM_KEY_NEDEN, plReason);
			tempSp.put(PARAM_KEY_MIC, CollateralUtil.getMicFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_ISIN, CollateralUtil.getIsinFromIsinMicOid(isinMicOid));
			tempSp.put(PARAM_KEY_EK_TANIM, CollateralUtil.getAddDefCodeFromOid(addDefOid));
			tempSp.put(PARAM_KEY_GONDEREN_HESAP, CollateralUtil.getAccFromMbrAccOid("", fromAccountOid));
			tempSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, CollateralUtil.getSubAccCodeFromOid(fromSubAccOid));
			tempSp.put(PARAM_KEY_ADET, amount);
			tempSp.put(PARAM_KEY_ACIKLAMA, explanation);

			CollateralUtil.makeCollateralNotificationInTx(tempSp);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	private void checkRetransferFlag(String memberOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<String> query =  session.createQuery("select plSales.retransferFlag from PlSalesEntry plSales where plSales.opStat=:opStat and plSales.plSdrMbrIdOid=:mbrOid");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, KSPConstants.ONAY);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_OID, memberOid);

			List<String> list = query.list();
			for (String retransferFlag : list) {
				if (!retransferFlag.equals("Y"))
					throw new KSPException(U030_errorCode, "Oransal Satış Değişiklik Yapılmadan Çıkış İşlemi Yapılamaz!.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}