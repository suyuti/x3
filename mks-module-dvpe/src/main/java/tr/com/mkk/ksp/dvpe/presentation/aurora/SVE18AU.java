package tr.com.mkk.ksp.dvpe.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SVE18AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE18_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spout = null;
		String message = "";

		try {

			spout = createMessage(inBag, KSPConstants.SARTLI_VIRMAN_ESLESTIRME, DVPEConstants.PURPOSE_SVE18_CANCEL_FOP_ENTRY);

			spout.put("GONDERIM_ALIM", inBag.get("GONDERIM_ALIM").toString());

			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("FOP_LIST"); i++) {
				if (inBag.get("FOP_LIST", i, "SECIM").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("FOP_LIST", i, "OBJID").toString())) {
					recordSelected = true;
					spout.put("ORDER_INDEX", index);
					spout.put("OBJID", inBag.get("FOP_LIST", i, "OBJID").toString());
					spout.put("VALOR_TARIHI", inBag.get("FOP_LIST", i, "VALOR_TARIHI").toString());
					spout.put("GONDEREN_UYE", inBag.get("FOP_LIST", i, "GONDEREN_UYE").toString());
					spout.put("GONDEREN_HESAP", inBag.get("FOP_LIST", i, "GONDEREN_HESAP").toString());
					spout.put("ALAN_UYE", inBag.get("FOP_LIST", i, "ALAN_UYE").toString());
					spout.put("ALAN_HESAP", inBag.get("FOP_LIST", i, "ALAN_HESAP").toString());
					spout.put("ISIN", inBag.get("FOP_LIST", i, "ISIN").toString());
					spout.put("EK_TANIM", inBag.get("FOP_LIST", i, "EK_TANIM").toString());
					spout.put("ADET", inBag.get("FOP_LIST", i, "ADET").toString());
					spout.put("TUTAR", inBag.get("FOP_LIST", i, "TUTAR").toString());
					spout.put("PARA_BIRIMI", inBag.get("FOP_LIST", i, "PARA_BIRIMI").toString());
					spout.put("KUSURAT_FARK_KABUL", inBag.get("FOP_LIST", i, "KUSURAT_FARK_KABUL").toString());
					spout.put("GONDEREN_REF", inBag.get("FOP_LIST", i, "GONDEREN_REF").toString());
					spout.put("VERGI_NO", inBag.get("FOP_LIST", i, "VERGI_NO").toString());
					spout.put("ALIS_MALIYETI", inBag.get("FOP_LIST", i, "ALIS_MALIYETI").toString());
					spout.put("ALIS_TARIHI", inBag.get("FOP_LIST", i, "ALIS_TARIHI").toString());
					spout.put("VERGI_ORANI", inBag.get("FOP_LIST", i, "VERGI_ORANI").toString());
					spout.put("MUH_UYE", inBag.get("FOP_LIST", i, "MUH_UYE").toString());
					spout.put("MUH_HESAP", inBag.get("FOP_LIST", i, "MUH_HESAP").toString());
					spout.put("EMKT_UYE", inBag.get("FOP_LIST", i, "EMKT_UYE").toString());
					spout.put("EMKT_HESAP", inBag.get("FOP_LIST", i, "EMKT_HESAP").toString());
					spout.put("EMKT_SUBE", inBag.get("FOP_LIST", i, "EMKT_SUBE").toString());
					spout.put("EMKT_DEPO", inBag.get("FOP_LIST", i, "EMKT_DEPO").toString());
					spout.put("PARA_BIRIMI_OID", inBag.get("FOP_LIST", i, "PARA_BIRIMI_OID").toString());
					spout.put("ACIKLAMA", inBag.get("FOP_LIST", i, "ACIKLAMA").toString());
					spout.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
					index++;

					spout.setServiceName(MksServiceEnum.SVE18_CANCEL_FOP_ENTRY);
					ServiceExecuter.execute(spout);
				}
			}
			if (!recordSelected)
				ExceptionHandler.throwCSException("Onay ve Iptal işlemi için kayıt seçiniz.");

			createScreenMessage(outBag, " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			outBag.put("ERROR", "N");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız  hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE18_GET_FOP_OPDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SVE18_GET_FOP_OPDER_LIST)
 public static CSBag getFopOrderList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			String isin = inBag.get("ISIN").toString();
			String gonderenUye = inBag.get("GONDEREN_UYE").toString();
			String gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
			String alanUye = inBag.get("ALAN_UYE").toString();
			String alanHesap = inBag.get("ALAN_HESAP").toString();
			String islemRef = inBag.get("ISLEM_REF").toString();
			String gonderimAlim = inBag.get("GONDERIM_ALIM").toString();
			String msjID = inBag.get("MSJ_ID").toString();
			session = HibernateUtil.getSession();
			String sql = "select fop from FopOrder fop ";
			if (StringUtils.isNotEmpty(isin))
				sql += ", IsinsMic im ";
			if (StringUtils.isNotEmpty(gonderenUye))
				sql += ", Member m1 ";
			if (StringUtils.isNotEmpty(alanUye))
				sql += ", Member m2 ";
			if (StringUtils.isNotEmpty(alanHesap))
				sql += ", AccsInMbr aim2";
			if (StringUtils.isNotEmpty(gonderenHesap))
				sql += ", AccsInMbr aim1";
			if (StringUtils.isNotEmpty(msjID))
				sql += ", Message mes ";

			sql += " where  fop.fopMsgType = :gonderimAlim  and fop.intExtFlag = :intExtFlag ";
			sql += " and fop.fopType in (:fopType1,:fopType2,:fopType3) ";

			if (StringUtils.isNotEmpty(isin))
				sql += " and fop.isinMicOid = im.objid and im.isin.isin =:isin  ";
			if (StringUtils.isNotEmpty(gonderenUye))
				sql += " and fop.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
			if (StringUtils.isNotEmpty(gonderenHesap))
				sql += " and fop.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
			if (StringUtils.isNotEmpty(alanUye))
				sql += " and fop.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
			if (StringUtils.isNotEmpty(alanHesap))
				sql += " and fop.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
			if (StringUtils.isNotEmpty(msjID))
				sql += " and fop.msgIdOid = mes.objid and mes.messageId = :msjID ";
			if (StringUtils.isNotEmpty(islemRef))
				sql += " and fop.fopMsgRef =:islemRef ";

			Query<?> query = session.createQuery(sql);

			if (StringUtils.isNotEmpty(isin))
				query.setParameter("isin", isin);
			if (StringUtils.isNotEmpty(gonderenUye))
				query.setParameter("gonderenUye", gonderenUye);
			if (StringUtils.isNotEmpty(alanUye))
				query.setParameter("alanUye", alanUye);
			if (StringUtils.isNotEmpty(alanHesap))
				query.setParameter("alanHesap", alanHesap);
			if (StringUtils.isNotEmpty(gonderenHesap))
				query.setParameter("gonderenHesap", gonderenHesap);
			if (StringUtils.isNotEmpty(msjID))
				query.setParameter("msjID", msjID);
			if (StringUtils.isNotEmpty(islemRef))
				query.setParameter("islemRef", islemRef);
			query.setParameter("gonderimAlim", gonderimAlim);
			query.setParameter("intExtFlag", KSPConstants.FOP_SVE_FLAG);
			query.setParameter("fopType1", KSPConstants.FOP_TYPE_MATCH);
			query.setParameter("fopType2", KSPConstants.FOP_TYPE_UNMATCH);
			query.setParameter("fopType3", KSPConstants.FOP_TYPE_TCMB_WAITING);

			int index = 0;
			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				FopOrder fop = (FopOrder) list.get(i);

				FopMatchedOrder fmo = DVPEUtil.getFopMatchedOrder(fop.getObjid());
				Instruction instruction = (fmo != null) ? (Instruction) session.get(Instruction.class, fmo.getInstructionOid()) : null;
				InstructionCode instCode = (instruction != null) ? (InstructionCode) session.get(InstructionCode.class, instruction.getInstCodeOid()) : null;
				boolean isInstructionCodeESTRN = (instCode != null) ? KSPConstants.EMKT_SARTLI_VIRMAN.equals(instCode.getInstCode()) : false;

				if (isInstructionCodeESTRN && instruction.getInstStat().equals("OK")) {
					continue;
				}

				SP sdrMbrSp = new SP();
				sdrMbrSp.put("OID", fop.getSdrMbrIdOid());
				sdrMbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				sdrMbrSp = ServiceExecuter.execute(sdrMbrSp);
				SP sdrAccSp = new SP();
				if (null != fop.getSdrInvAccOid()) {
					sdrAccSp.put("OID", fop.getSdrInvAccOid());
					sdrAccSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					sdrAccSp = ServiceExecuter.execute(sdrAccSp);
				}

				SP rcvMbrSp = new SP();
				rcvMbrSp.put("OID", fop.getRcvMbrIdOid());
				rcvMbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				rcvMbrSp = ServiceExecuter.execute(rcvMbrSp);
				SP rcvAccSp = new SP();
				rcvAccSp.put("OID", fop.getRcvInvAccOid());
				rcvAccSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				rcvAccSp = ServiceExecuter.execute(rcvAccSp);

				SP isinSp = new SP();
				isinSp.put("ISIN_MIC_OID", fop.getIsinMicOid());
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSp = ServiceExecuter.execute(isinSp);

				SP addDefSp = new SP();
				addDefSp.put("ADD_DEF_OID", fop.getAddDefCodeOid());
				addDefSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefSp = ServiceExecuter.execute(addDefSp);
				if (fop.getTradeDate() != null) {
					outBag.put("FOP_LIST", index, "ISLEM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fop.getTradeDate()));
				}

				outBag.put("FOP_LIST", index, "ISLEM_REF", fop.getFopMsgRef());
				outBag.put("FOP_LIST", index, "GONDEREN_REF", null != fop.getSdrInvRef() ? fop.getSdrInvRef() : "");
				outBag.put("FOP_LIST", index, "GONDEREN_UYE", sdrMbrSp.getAsString("MBR_ID"));
				outBag.put("FOP_LIST", index, "GONDEREN_HESAP", sdrAccSp.existsAndNotBlank("ACC_NO") ? sdrAccSp.getAsString("ACC_NO") : "");
				outBag.put("FOP_LIST", index, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("FOP_LIST", index, "EK_TANIM", addDefSp.getAsString("ADD_DEF_CODE"));
				outBag.put("FOP_LIST", index, "ADET", fop.getTransferAmount().toString());
				outBag.put("FOP_LIST", index, "ALAN_UYE", rcvMbrSp.getAsString("MBR_ID"));
				outBag.put("FOP_LIST", index, "ALAN_HESAP", rcvAccSp.existsAndNotBlank("ACC_NO") ? rcvAccSp.getAsString("ACC_NO") : "");
				outBag.put("FOP_LIST", index, "VALOR_TARIHI",
						null != fop.getValorDate() ? MKKDateTimeUtil.formatAsMKKDate(fop.getValorDate()) : "");
				outBag.put("FOP_LIST", index, "VERGI_NO", null != fop.getSdrInvTaxNo() ? fop.getSdrInvTaxNo() : "");
				outBag.put("FOP_LIST", index, "ALIS_MALIYETI", null != fop.getPurchasingCost() ? fop.getPurchasingCost().toString() : "");
				if (fop.getPurchasingDate() != null) {
					outBag.put("FOP_LIST", index, "ALIS_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fop.getPurchasingDate()));
				}
				outBag.put("FOP_LIST", index, "VERGI_ORANI", null != fop.getTaxRate() ? fop.getTaxRate().toString() : "");
				outBag.put("FOP_LIST", index, "OBJID", fop.getObjid().toString());
				outBag.put("FOP_LIST", index, "ACIKLAMA", null != fop.getExpl() ? fop.getExpl() : "");
				outBag.put("FOP_LIST", index, "PARA_BIRIMI_OID", null != fop.getCurrCodeOid() ? fop.getCurrCodeOid() : "");
				outBag.put("FOP_LIST", index, "PARA_BIRIMI",
						fop.getCurrCodeOid() != null ? ((Currency) CacheHelper.getCacheByOid(fop.getCurrCodeOid(), Currency.class)).getCurrencyCode() : "");
				outBag.put("FOP_LIST", index, "KUSURAT_FARK_KABUL", fop.getTlrnFlag() != null ? fop.getTlrnFlag() : "");
				outBag.put("FOP_LIST", index, "TUTAR", fop.getCashAmount() != null ? fop.getCashAmount().toString() : "");
				if (fop.getSveDtlOid() != null) {
					SVEDetail sveDetail = (SVEDetail) session.get(SVEDetail.class, fop.getSveDtlOid());
					String emktUye = null;
					String emktSube = null;
					String emktDepo = null;
					if (sveDetail.getEmktMbrOid() != null)
						emktUye = ((Bank) session.get(Bank.class, sveDetail.getEmktMbrOid())).getBankCode();

					if (sveDetail.getEmktBrncOid() != null)
						emktSube = ((BankBranch) session.get(BankBranch.class, sveDetail.getEmktBrncOid())).getBranchCode();

					emktDepo = sveDetail.getEmktDepoId();
					String corrBankMbrId = "";
					if (sveDetail.getCorrBankMbr() != null)
						corrBankMbrId = sveDetail.getCorrBankMbr();
					outBag.put("FOP_LIST", index, "MUH_UYE", corrBankMbrId);
					outBag.put("FOP_LIST", index, "MUH_HESAP", sveDetail.getCorrBankAcc() != null ? sveDetail.getCorrBankAcc() : "");
					outBag.put("FOP_LIST", index, "EMKT_UYE", emktUye);
					outBag.put("FOP_LIST", index, "EMKT_HESAP", sveDetail.getEmktAcc() != null ? sveDetail.getEmktAcc() : "");
					outBag.put("FOP_LIST", index, "EMKT_SUBE", emktSube);
					outBag.put("FOP_LIST", index, "EMKT_DEPO", emktDepo);

				}
				else {
					outBag.put("FOP_LIST", index, "MUH_UYE", "");
					outBag.put("FOP_LIST", index, "MUH_HESAP", "");
					outBag.put("FOP_LIST", index, "EMKT_UYE", "");
					outBag.put("FOP_LIST", index, "EMKT_HESAP", "");
					outBag.put("FOP_LIST", index, "EMKT_SUBE", "");
					outBag.put("FOP_LIST", index, "EMKT_DEPO", "");
				}
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
