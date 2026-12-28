package tr.com.mkk.ksp.trade;

import java.io.UnsupportedEncodingException;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.IiCiSettlementDc;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

// AS_AS112_DELETE_TRADE_CORRECTION
// Nasdaq AS112 Alım-Satım-Net Düzeltme Bilgilerinin Alınması

@Component(name = MksComponent.Trade)
public class AS112 implements KSPConstants {


	@MksService(serviceName = MksServiceEnum.AS_AS112_DELETE_MICRO_TRADE_CORRECTION)
	public SP deleteMicroTradeCorrection(SP spin) throws KSPException, UnsupportedEncodingException {
		Session session = null;
		SP spOut = new SP();
		List<?> iterInv = null;
		List<?> iterInvWithError = null;
		List<?> iterII = null;
		List<?> iterIICI = null;

		SP spInvSettlementDcObject = new SP();

		try {

			String settDate = spin.getAsString("settDate");
			String csdInstCode = spin.getAsString("csdInstCode");
			String invsAccNo = spin.getAsString("invsAccNo");
			String debitOrCredit = spin.getAsString("debitOrCredit");
			String ccpFlag = spin.getAsString("ccpFlag");
			String bpFlag = spin.getAsString("bpFlag");
			String amount = spin.getAsString("amount");
			String intInstOID = spin.getAsString("MEMBER_OID");
			String addDefOID = new SecAdditionalDefModel().findByAddDefCode(KSPConstants.ADD_DEF_CODE_A).getObjid();
			String isinMicOID = spin.getAsString("ISIN_MIC_OID");
			String isinKod = spin.getAsStringNotFound("isinKod");
			String settlementType = spin.getAsString("SETTLEMENT_TYPE");
			boolean isBrut = settlementType.equals(KSPConstants.SETTLEMENT_TYPE_BRUT);

			session = HibernateUtil.getSession();
			InvSettlementDc invSettlementDc = null;
			IiSettlementDc iiSettlementDC = null;
			IiCiSettlementDc iiCiSettlementDc = null;
			SP srvOut;
			// 6. ARACI KURUM KONTROL
			if (!spin.getAsString("MEMBER_VALIDATION_CODE").equals(ErrorConstants._0000_errorCode)) {
				throw new KSPException(spin.getAsString("MEMBER_VALIDATION_CODE"), "");
			}

			// MIC+ISIN bilgilerini kontrol et
			if (!spin.getAsString("ISIN_MIC_VALIDATION_CODE").equals(ErrorConstants._0000_errorCode) && !spin.getAsString("ISIN_MIC_VALIDATION_CODE").equals(ErrorConstants.H103_errorCode)) {
				throw new KSPException(spin.getAsString("ISIN_MIC_VALIDATION_CODE"), "");
			}

			String csdInstOID = "";
			if (new MemberModel().findByMbrId(csdInstCode) != null)
				csdInstOID = new MemberModel().findByMbrId(csdInstCode).getObjid();

			boolean KAYIT_VAR = false;
			// INV_SETTLEMENT_DC tablosundaki kaydı iptal et
			MkkLogger.log(MkkLevel.INFO, "AS112 >> settDate " + settDate + ", intInstOID "+ intInstOID +", csdInstOID " + csdInstOID + ", invsAccNo " + invsAccNo + ", isinMicOID" + isinMicOID +", isinKod " + isinKod +", addDefOID " + addDefOID +", debitOrCredit " + debitOrCredit + ", amount " + amount +", settlementType " + settlementType +", ccpFlag " + ccpFlag);
			iterInv = TradeUtil.getInvSettlementDc(settDate, intInstOID, csdInstOID, invsAccNo, isinMicOID, isinKod, addDefOID, debitOrCredit, amount, settlementType, ccpFlag);
			if (iterInv.size() > 0) {
				KAYIT_VAR = true;
				// b.Bekleyen Talimat dosyasından ilgili Mesaj MKK Referans
				// No’lu talimatlar bulunur ve tümü iptal edilir (bk. OR12
				// Talimat İptali Use Case’i)
				invSettlementDc = (InvSettlementDc) iterInv.get(0);
				int size = 0;

				boolean checkCancelIISettlementDc = false;

				if (spin.existsKey("cancelInstSP")) {
					SP cancelInstSP = spin.get("cancelInstSP").toSP();
					String keyCancelInst;
					if (isBrut) {
						keyCancelInst = intInstOID + "#" + isinKod + "#" + debitOrCredit + "#" + ccpFlag;
					}
					else {
						keyCancelInst = intInstOID + "#" + isinKod + "#" + ccpFlag;
					}

					MkkLogger.log(MkkLevel.INFO, "AS112 >> invSettlementDc.objid: " + invSettlementDc.getObjid() + " keyCancelInst: " + keyCancelInst);

					if (cancelInstSP.existsKey(keyCancelInst)) {

						MkkLogger.log(MkkLevel.INFO, "AS112 >> invSettlementDc.objid: " + invSettlementDc.getObjid() + " keyCancelInst: " + keyCancelInst + " EXIST");

						if (cancelInstSP.getAsString(keyCancelInst).equals("1")) {
							MkkLogger.log(MkkLevel.INFO, "AS112 >> invSettlementDc.objid: " + invSettlementDc.getObjid() + " keyCancelInst: " + keyCancelInst + " EXIST & true");
							checkCancelIISettlementDc = true;
						}
					}
				}

				if (StringUtils.isBlank(isinMicOID))
					isinMicOID = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(isinKod, KSPConstants.MICS_XIST).getAsString("ISIN_MIC_OID");

				if (checkCancelIISettlementDc) {

					// II_SETTLEMENT_DC (Netleştirme_II) tabloundaki kaydı iptal et
					iterII = TradeUtil.getIISettlementDcByOID(settDate, intInstOID, isinMicOID, addDefOID, isBrut ? debitOrCredit : null, settlementType, ccpFlag, bpFlag);
					if (iterII.size() > 0) {
						iiSettlementDC = (IiSettlementDc) iterII.get(0);

						srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiSettlementDC.getInstId(), iiSettlementDC.getInstDate());
						size = srvOut.getSize("INST_TABLE");
						for (int i = 0; i < size; i++) {
							SP spCancelAs12Instruction = new SP();
							spCancelAs12Instruction.put("MKK_INST_CANCEL_OID", srvOut.getAsString("INST_TABLE", i, "INST_OID"));
							spCancelAs12Instruction.put("MSG_ID_OID", invSettlementDc.getMsgIdOid());
							spCancelAs12Instruction.put("SETTLEMENT_DATE", invSettlementDc.getSettlementDate());
							spCancelAs12Instruction.put("SETTLEMENT_TYPE", settlementType);
							spCancelAs12Instruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
							ServiceExecuter.execute(spCancelAs12Instruction);
						}
						iiSettlementDC.setRecordStatus(STATUS_DELETED);
						session.update(iiSettlementDC);
					}
				}

				// II_CI_SETTLEMENT_DC (Netleştirme_IICI) tabloundaki kaydı
				// iptal et
				String iiCiAccIdOid = invSettlementDc.getIiCiAccIdOid();
				iterIICI = TradeUtil.getIICISettlementDcByOID(settDate, intInstOID, csdInstOID, iiCiAccIdOid, isinMicOID, addDefOID, isBrut ? debitOrCredit : null,
						settlementType, ccpFlag);
				if (iterIICI.size() > 0) {
					iiCiSettlementDc = (IiCiSettlementDc) iterIICI.get(0);
					srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(iiCiSettlementDc.getInstId(), iiCiSettlementDc.getInstDate());
					size = srvOut.getSize("INST_TABLE");
					for (int i = 0; i < size; i++) {
						SP spCancelAs12Instruction = new SP();
						spCancelAs12Instruction.put("MKK_INST_CANCEL_OID", srvOut.getAsString("INST_TABLE", i, "INST_OID"));
						spCancelAs12Instruction.put("MSG_ID_OID", invSettlementDc.getMsgIdOid());
						spCancelAs12Instruction.put("SETTLEMENT_DATE", invSettlementDc.getSettlementDate());
						spCancelAs12Instruction.put("SETTLEMENT_TYPE", settlementType);
						spCancelAs12Instruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
						ServiceExecuter.execute(spCancelAs12Instruction);
					}
					iiCiSettlementDc.setRecordStatus(STATUS_DELETED);
					session.update(iiCiSettlementDc);
				}

				srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(invSettlementDc.getInstId(), invSettlementDc.getInstDate());
				size = srvOut.getSize("INST_TABLE");
				for (int i = size - 1; i >= 0; i--) {
					SP spCancelAs12Instruction = new SP();
					spCancelAs12Instruction.put("MKK_INST_CANCEL_OID", srvOut.getAsString("INST_TABLE", i, "INST_OID"));
					spCancelAs12Instruction.put("MSG_ID_OID", invSettlementDc.getMsgIdOid());
					spCancelAs12Instruction.put("SETTLEMENT_DATE", invSettlementDc.getSettlementDate());
					spCancelAs12Instruction.put("SETTLEMENT_TYPE", settlementType);
					spCancelAs12Instruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
					ServiceExecuter.execute(spCancelAs12Instruction);
				}

				invSettlementDc.setOpDate(new MKKDateTime(true).getTime());

				// c.ALIM-SATIM-NET dosyasından ilgili kayıt bulunur ve iptal
				// mesaj id kaydedilir, loglanarak kayıt silinir.
				invSettlementDc.setRecordStatus(STATUS_DELETED);
				invSettlementDc.setMsgIdOid(spin.getAsString("msgIdOID"));
				session.update(invSettlementDc);
				session.flush();

			}

			// Hatalı Kaydi Bul
			if (!KAYIT_VAR) {
				iterInvWithError = TradeUtil.getInvSettlementDcWithError(settDate, intInstOID, csdInstOID, invsAccNo, isinMicOID, addDefOID,
						debitOrCredit, amount, settlementType, ccpFlag);
				if (iterInvWithError.size() > 0) {
					KAYIT_VAR = true;
					invSettlementDc = (InvSettlementDc) iterInvWithError.get(0);
					if (settDate.length() > 0 && intInstOID.length() > 0) {// AS306
																			// AS12
																			// 3.ii.1.a
						srvOut = TradeUtil.call_MKK_INST_FIND_INSTRUCTION_BY_ID(invSettlementDc.getInstId(), invSettlementDc.getInstDate());
						int size = srvOut.getSize("INST_TABLE");
						for (int i = 0; i < size; i++) {
							SP spCancelAs12Instruction = new SP();
							spCancelAs12Instruction.put("MKK_INST_CANCEL_OID", srvOut.getAsString("INST_TABLE", i, "INST_OID"));
							spCancelAs12Instruction.put("MSG_ID_OID", invSettlementDc.getMsgIdOid());
							spCancelAs12Instruction.put("SETTLEMENT_DATE", invSettlementDc.getSettlementDate());
							spCancelAs12Instruction.put("SETTLEMENT_TYPE", settlementType);
							spCancelAs12Instruction.setServiceName(MksServiceEnum.AS_AS17_CANCELINSTRUCTION);
							ServiceExecuter.execute(spCancelAs12Instruction);
						}
					}


					invSettlementDc.setOpDate(new MKKDateTime(true).getTime());

					// b.Bekleyen Talimat dosyasından ilgili Mesaj MKK Referans
					// No’lu talimatlar bulunur ve tümü iptal edilir (bk. OR12
					// Talimat İptali Use Case’i)
					invSettlementDc.setRecordStatus(STATUS_DELETED);
					// c.ALIM-SATIM-NET dosyasından ilgili kayıt bulunur ve
					// iptal mesaj id kaydedilir, loglanarak kayıt silinir.
					invSettlementDc.setMsgIdOid(spin.getAsString("msgIdOID"));
					session.update(invSettlementDc);
					session.flush();

				}
			}

			if (!KAYIT_VAR) {
				MkkLogger.log(MkkLevel.INFO, "AS112 >> D012 >> settDate " + settDate + ", intInstOID "+ intInstOID +", csdInstOID " + csdInstOID + ", invsAccNo " + invsAccNo + ", isinMicOID" + isinMicOID +", isinKod " + isinKod +", addDefOID " + addDefOID +", debitOrCredit " + debitOrCredit + ", amount " + amount +", settlementType " + settlementType +", ccpFlag " + ccpFlag);
				throw new KSPException(ErrorConstants.D012_errorCode, "Kayıt Bulunamadı");
			}

			session.flush();

			spInvSettlementDcObject.put("IS_INV_SETTLEMENT_DC_CREATED", false);
			spInvSettlementDcObject.put("ERROR_CODE", ErrorConstants._0000_errorCode);


		}
		catch (Exception e) {
			try {
				ExceptionHandler.throwException(e);
			}
			catch (KSPException kex) {

				MkkLogger.log(MkkLevel.WARN, null, e);
				spInvSettlementDcObject.put("IS_INV_SETTLEMENT_DC_CREATED", false);
				spInvSettlementDcObject.put("ERROR_CODE", kex.getCode());
				if (kex.mustBeRecovered())
					throw kex;
			}
		}
		finally {
			spOut.put("spInvSettlementDcObject", spInvSettlementDcObject);
		}

		return spOut;
	}
}