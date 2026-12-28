package tr.com.mkk.ksp.dvpe.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SVE12AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE12_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spout = new SP();
		String message = "";

		try {

			String islem = inBag.get("PROCESS_TYPE").toString();

			if (StringUtils.equals(islem, DVPEConstants.OP_STAT_APPROVE)) {
				spout = createMessage(inBag, KSPConstants.SARTLI_VIRMAN_ESLESTIRME, DVPEConstants.PURPOSE_SVE12_APPROVE);
				spout.setServiceName(MksServiceEnum.SVE12_APPROVE);
			}
			else if (StringUtils.equals(islem, DVPEConstants.OP_STAT_CANCEL)) {
				spout = createMessage(inBag, KSPConstants.SARTLI_VIRMAN_ESLESTIRME, DVPEConstants.PURPOSE_SVE12_CANCEL);
				spout.setServiceName(MksServiceEnum.SVE12_CANCEL);
			}

			spout.put("GONDERIM_ALIM", inBag.get("GONDERIM_ALIM").toString());

			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("FOP_LIST"); i++) {
				if (inBag.get("FOP_LIST", i, "SECIM").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("FOP_LIST", i, "OBJID").toString())) {
					recordSelected = true;
					spout.put("ORDER_INDEX", index);
					spout.put("OBJID", inBag.get("FOP_LIST", i, "OBJID").toString());
					spout.put("EK_TANIM", inBag.get("FOP_LIST", i, "EK_TANIM").toString());
					spout.put("ISIN", inBag.get("FOP_LIST", i, "ISIN").toString());
					spout.put("ADET", inBag.get("FOP_LIST", i, "ADET").toString());
					spout.put("GONDEREN_UYE", inBag.get("FOP_LIST", i, "GONDEREN_UYE").toString());
					spout.put("GONDEREN_HESAP", inBag.get("FOP_LIST", i, "GONDEREN_HESAP").toString());
					spout.put("ALAN_UYE", inBag.get("FOP_LIST", i, "ALAN_UYE").toString());
					spout.put("ALAN_HESAP", inBag.get("FOP_LIST", i, "ALAN_HESAP").toString());
					spout.put("VERGI_NO", inBag.get("FOP_LIST", i, "VERGI_NO").toString());
					spout.put("ALIS_MALIYETI", inBag.get("FOP_LIST", i, "ALIS_MALIYETI").toString());
					spout.put("TRANSFER_NEDENI", inBag.get("FOP_LIST", i, "TRANSFER_NEDENI").toString());
					spout.put("VERGI_ORANI", inBag.get("FOP_LIST", i, "VERGI_ORANI").toString());
					spout.put("VALOR_TARIHI", inBag.get("FOP_LIST", i, "VALOR_TARIHI").toString());
					spout.put("ALIS_TARIHI", inBag.get("FOP_LIST", i, "ALIS_TARIHI").toString());
					spout.put("ISLEM_TARIHI", inBag.get("FOP_LIST", i, "ISLEM_TARIHI").toString());
					spout.put("PARCALI", inBag.get("FOP_LIST", i, "PARCALI").toString());
					spout.put("ONCELIK", inBag.get("FOP_LIST", i, "ONCELIK").toString());
					spout.put("YATIRIMCI_REF", inBag.get("FOP_LIST", i, "GONDEREN_REF").toString());
					spout.put("KUSURAT_FARK_KABUL", inBag.get("FOP_LIST", i, "KUSURAT_FARK_KABUL").toString());
					spout.put("TUTAR", inBag.get("FOP_LIST", i, "TUTAR").toString());
					spout.put("ACIKLAMA", inBag.get("FOP_LIST", i, "EXPLANATION").toString());
					spout.put("YATIRIMCI_REF", inBag.get("FOP_LIST", i, "GONDEREN_REF").toString());
					spout.put("MUH_UYE", inBag.get("FOP_LIST", i, "MUH_UYE").toString());
					spout.put("MUH_HESAP", inBag.get("FOP_LIST", i, "MUH_HESAP").toString());
					spout.put("EMKT_UYE", inBag.get("FOP_LIST", i, "EMKT_UYE").toString());
					spout.put("EMKT_HESAP", inBag.get("FOP_LIST", i, "EMKT_HESAP").toString());
					spout.put("EMKT_SUBE", inBag.get("FOP_LIST", i, "EMKT_SUBE").toString());
					spout.put("EMKT_DEPO", inBag.get("FOP_LIST", i, "EMKT_DEPO").toString());
					spout.put("PARA_BIRIMI", inBag.get("FOP_LIST", i, "PARA_BIRIMI").toString());
					spout.put("ISLEM_TIPI", inBag.get("OP_STAT").toString());
					spout.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
					index++;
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

	// MKK_SVE12_GET_FOP_OPDER_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE12_GET_FOP_OPDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SVE12_GET_FOP_OPDER_LIST)
 public static CSBag getFopOrderEntryListSVE(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;

		try {
			String isin = inBag.get("ISIN").toString();
			String gonderenUye = inBag.get("GONDEREN_UYE").toString();
			String gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
			String alanUye = inBag.get("ALAN_UYE").toString();
			String alanHesap = inBag.get("ALAN_HESAP").toString();
			String gonderimAlim = inBag.get("GONDERIM_ALIM").toString();
			String msjID = inBag.get("MSJ_ID").toString();
			String opStat = inBag.existsBagKey("OP_STAT") ? inBag.get("OP_STAT").toString() : "";
			boolean islemTipiSeller = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_SELLER);
			boolean islemTipiBuyer = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_BUYER);
			String gonderenUyeOid = "", alanUyeOid = "";
			session = HibernateUtil.getSession();
			String sql = "select fop from FopOrderEntry fop ";
			if (StringUtils.isNotBlank(isin))
				sql += " , IsinsMic im ";
			if (StringUtils.isNotBlank(msjID))
				sql += " , Message msg ";
			sql += "where fop.fopMsgType = :fopMsgType ";
			if (!StringUtils.isBlank(opStat))
				sql += " and fop.opStat =:opStat  ";
			if (!StringUtils.isBlank(gonderenUye))
				gonderenUyeOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(gonderenUye, "").getAsString("MBR_OID");
			if (!StringUtils.isBlank(alanUye))
				alanUyeOid = DVPEUtil.call_ACCOUNT_GET_MEMBER(alanUye, "").getAsString("MBR_OID");

			if (StringUtils.isNotBlank(gonderenUyeOid))
				sql += " and fop.sdrMbrIdOid =:gonderenUyeOid  ";
			if (StringUtils.isNotBlank(alanUyeOid))
				sql += " and fop.rcvMbrIdOid =:alanUyeOid  ";

			String gonderenHesapOid = null;
			if (!StringUtils.isBlank(gonderenHesap))
				gonderenHesapOid = DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(gonderenUye, gonderenHesap);

			if (StringUtils.isNotBlank(gonderenHesapOid))
				sql += " and fop.sdrInvAccOid =:gonderenHesapOid  ";

			String hesapOid = null;
			if (!StringUtils.isBlank(alanHesap))
				hesapOid = DVPEUtil.call_ACCOUNT_GET_MBRID_ACCNO(alanUye, alanHesap);
			if (StringUtils.isNotBlank(hesapOid))
				sql += " and fop.rcvInvAccOid =:hesapOid  ";
			if (StringUtils.isNotBlank(msjID))
				sql += " and fop.msgIdOid = msg.objid and msg.messageId =:messageId  ";
			if (StringUtils.isNotBlank(isin))
				sql += " and im.isin.isin =:isin and fop.isinMicOid = im.objid ";
			Query<?> query = session.createQuery(sql);

			if (islemTipiSeller)
				query.setParameter("fopMsgType", KSPConstants.FOP_MSG_TYPE_SELLER);
			if (islemTipiBuyer)
				query.setParameter("fopMsgType", KSPConstants.FOP_MSG_TYPE_BUYER);

			if (!StringUtils.isBlank(opStat))
				query.setParameter("opStat", opStat);
			if (StringUtils.isNotBlank(gonderenUyeOid))
				query.setParameter("gonderenUyeOid", gonderenUyeOid);
			if (StringUtils.isNotBlank(alanUyeOid))
				query.setParameter("alanUyeOid", alanUyeOid);
			if (StringUtils.isNotBlank(gonderenHesapOid))
				query.setParameter("gonderenHesapOid", gonderenHesapOid);
			if (StringUtils.isNotBlank(hesapOid))
				query.setParameter("hesapOid", hesapOid);
			if (StringUtils.isNotBlank(msjID))
				query.setParameter("messageId", msjID);
			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);

			int index = 0;
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopOrderEntry fop = (FopOrderEntry) list.get(i);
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
				outBag.put("FOP_LIST", index, "TRANSFER_NEDENI", null != fop.getTransferReason() ? fop.getTransferReason() : "");
				outBag.put("FOP_LIST", index, "VALOR_TARIHI",
						null != fop.getValorDate() ? MKKDateTimeUtil.formatAsMKKDate(fop.getValorDate()) : "");
				outBag.put("FOP_LIST", index, "VERGI_NO", null != fop.getSdrInvTaxNo() ? fop.getSdrInvTaxNo() : "");
				outBag.put("FOP_LIST", index, "ALIS_MALIYETI", null != fop.getPurchasingCost() ? fop.getPurchasingCost().toString() : "");
				if (fop.getPurchasingDate() != null) {
					outBag.put("FOP_LIST", index, "ALIS_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fop.getPurchasingDate()));
				}
				outBag.put("FOP_LIST", index, "VERGI_ORANI", null != fop.getTaxRate() ? fop.getTaxRate().toString() : "");
				outBag.put("FOP_LIST", index, "PARCALI", StringUtils.equals(KSPConstants.FOP_CONSTANT_YES, fop.getPieceTransfer()) ? "1" : "0");
				outBag.put("FOP_LIST", index, "ONCELIK", null != fop.getMemberPriority() ? fop.getMemberPriority() : "");
				outBag.put("FOP_LIST", index, "OBJID", fop.getObjid());
				outBag.put("FOP_LIST", index, "PARA_BIRIMI", null != fop.getCurrCodeOid() ? CacheHelper.getCacheByOid(fop.getCurrCodeOid(), Currency.class).getCurrencyCode() : "");
				outBag.put("FOP_LIST", index, "KUSURAT_FARK_KABUL", fop.getTlrnFlag() != null ? fop.getTlrnFlag() : "");
				outBag.put("FOP_LIST", index, "TUTAR", fop.getCashAmount() != null ? fop.getCashAmount().toString() : "");
				outBag.put("FOP_LIST", index, "EXPLANATION", fop.getExpl() != null ? fop.getExpl() : "");

				outBag.put("FOP_LIST", index, "YATIRIMCI_REF", fop.getSdrInvRef() == null ? "" : fop.getSdrInvRef().toString());
				if (StringUtils.isNotEmpty(fop.getSveDtlOid())) {
					SVEDetail sveDetail = session.get(SVEDetail.class, fop.getSveDtlOid());
					String emktUye = null;
					String emktHesap = null;
					String emktDepo = null;
					if (StringUtils.isNotEmpty(sveDetail.getEmktMbrOid()))
						emktUye = DVPEUtil.call_GET_BANK("", sveDetail.getEmktMbrOid()).getAsString("BANK_CODE");
					if (StringUtils.isNotEmpty(sveDetail.getEmktAcc())) {
						emktHesap = sveDetail.getEmktAcc();
					}
					emktDepo = null != sveDetail.getEmktDepoId() ? sveDetail.getEmktDepoId() : "";
					String corrBankMbrId = "";
					if (StringUtils.isNotEmpty(sveDetail.getCorrBankMbr()))
						corrBankMbrId = sveDetail.getCorrBankMbr();
					outBag.put("FOP_LIST", index, "MUH_UYE", corrBankMbrId);
					outBag.put("FOP_LIST", index, "MUH_HESAP", null != sveDetail.getCorrBankAcc() ? sveDetail.getCorrBankAcc() : "");
					outBag.put("FOP_LIST", index, "EMKT_UYE", emktUye);
					outBag.put("FOP_LIST", index, "EMKT_HESAP", emktHesap);
					outBag.put("FOP_LIST", index, "EMKT_SUBE",
							null != sveDetail.getEmktBrncOid() ? DVPEUtil.call_GET_BANK_BRANCH_OID(sveDetail.getEmktBrncOid()) : "");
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
