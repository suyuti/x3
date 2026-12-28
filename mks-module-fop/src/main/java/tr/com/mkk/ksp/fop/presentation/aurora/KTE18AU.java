package tr.com.mkk.ksp.fop.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopExtAcc;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author scelik
 */

public class KTE18AU extends AuroraScreenUI implements FopConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE18_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout = new SP();
		SP spMessage;
		String message = "";

		try {

			String intExtFlag = inBag.get("INTEXT_FLAG").toString();
			boolean flagInternal = intExtFlag.equals(KSPConstants.FOP_INTERNAL_FLAG);

			String islem = inBag.get("ISLEM").toString();
			if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_UPDATE))
				spMessage = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_UPDATE_ENTRY_FOP_TRANSFER);
			else
				spMessage = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_CANCEL_ENTRY_FOP_TRANSFER);

			spout.putAll(spMessage);

			SP privilage = new SP();
			privilage.put("USER_CODE", spout.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spout.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spout.getAsString("PURPOSE"));
			privilage.put("MBR_ID", spout.getAsString("SENDER_MEMBER"));
			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			spout.put("GONDERIM_ALIM", inBag.get("GONDERIM_ALIM").toString());

			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("FOP_LIST"); i++) {
				if (inBag.get("FOP_LIST", i, "SECIM").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("FOP_LIST", i, "OBJID").toString())) {
					recordSelected = true;
					spout.put("ORDER_INDEX", index);
					spout.put("INTEXT_FLAG", inBag.get("INTEXT_FLAG").toString());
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
					spout.put("TAKAS_TARIHI", inBag.get("FOP_LIST", i, "VALOR_TARIHI").toString());
					spout.put("ALIS_TARIHI", inBag.get("FOP_LIST", i, "ALIS_TARIHI").toString());
					spout.put("ISLEM_TARIHI", inBag.get("FOP_LIST", i, "ISLEM_TARIHI").toString());
					spout.put("PARCALI", inBag.get("FOP_LIST", i, "PARCALI").toString());
					spout.put("ONCELIK", inBag.get("FOP_LIST", i, "ONCELIK").toString());
					spout.put("YATIRIMCI_REF", inBag.get("FOP_LIST", i, "GONDEREN_REF").toString());
					spout.put("ISLEM_REF", inBag.get("FOP_LIST", i, "ISLEM_REF").toString());
					spout.put("FOP_TYPE", inBag.get("FOP_LIST", i, "FOP_TYPE").toString());
					spout.put("TAKAS_YERI", !flagInternal ? inBag.get("FOP_LIST", i, "TAKAS_YERI").toString() : "");
					spout.put("FOP_95P", !flagInternal ? inBag.get("FOP_LIST", i, "FOP_95P").toString() : "");
					spout.put("FOP_97A", !flagInternal ? inBag.get("FOP_LIST", i, "FOP_97A").toString() : "");
					spout.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
					index++;

					if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_UPDATE)) {
						spout.setServiceName(MksServiceEnum.FOP_UPDATE_ENTRY_TRANS);
					}
					else if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_CANCEL))
						spout.setServiceName(MksServiceEnum.FOP_CANCEL_ENTRY_TRANS);
					ServiceExecuter.execute(spout);
				}
			}
			if (!recordSelected)
				ExceptionHandler.throwCSException("Onay ve Iptal işlemi için kayıt seçiniz.");
			message = " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
			outBag.put("CORE_MESSAGE", message);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
			outBag.put("ERROR", "N");
			outBag.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız  hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE18_GET_FOP_OPDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE18_GET_FOP_OPDER_LIST)
 public static CSBag getFopOrderList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		String isin = inBag.get("ISIN").toString();
		String gonderenUye = inBag.get("GONDEREN_UYE").toString();
		String gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
		String alanUye = inBag.get("ALAN_UYE").toString();
		String alanHesap = inBag.get("ALAN_HESAP").toString();
		String islemRef = inBag.get("ISLEM_REF").toString();
		String gonderimAlim = inBag.get("GONDERIM_ALIM").toString();
		String msjID = inBag.get("MSJ_ID").toString();
		String intExtFlag = inBag.get("INTEXT_FLAG").toString();
		String talimatDurum = inBag.get("FOP_TYPE").toString();
		boolean flagExternal = intExtFlag.equals(KSPConstants.FOP_EXTERNAL_FLAG);
		boolean islemTipiSeller = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_SELLER);
		boolean islemTipiBuyer = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_BUYER);
		String takasYeri = flagExternal ? inBag.get("TAKAS_YERI").toString() : "";
		int index = 0;
		String alanUyeOid = "";
		String gonderenUyeOid = "";
		boolean useAlanUyeParam = false;
		boolean useGonderenUyeParam = false;
		boolean useAlanHesapParam = false;
		boolean useGonderenHesapParam = false;

		try {
			session = HibernateUtil.getSession();
			String sql = "select fop from FopOrder fop ";
			if (StringUtils.isNotEmpty(isin))
				sql += ", IsinsMic im ";
			if ((StringUtils.isNotEmpty(gonderenUye) && !flagExternal) || (StringUtils.isNotEmpty(gonderenUye) && flagExternal && islemTipiSeller))
				sql += ", Member m1 ";
			if ((StringUtils.isNotEmpty(alanUye) && !flagExternal) || (StringUtils.isNotEmpty(alanUye) && flagExternal && islemTipiBuyer))
				sql += ", Member m2 ";
			if ((StringUtils.isNotEmpty(alanHesap) && !flagExternal) || (StringUtils.isNotEmpty(alanHesap) && flagExternal && islemTipiBuyer))
				sql += ", AccsInMbr aim2";
			if ((StringUtils.isNotEmpty(gonderenHesap) && !flagExternal)
					|| (StringUtils.isNotEmpty(gonderenHesap) && flagExternal && islemTipiSeller))
				sql += ", AccsInMbr aim1";
			if (StringUtils.isNotEmpty(msjID))
				sql += ", Message mes ";

			sql += " where  fop.fopMsgType = :gonderimAlim  and fop.intExtFlag = :intExtFlag ";
			if ((StringUtils.isNotEmpty(talimatDurum) && talimatDurum.equals("U")))
				sql += " and fop.fopType = 'U'";
			else if ((StringUtils.isNotEmpty(talimatDurum) && talimatDurum.equals("M")))
				sql += " and fop.fopType = '' ";
			else if (StringUtils.isEmpty(talimatDurum) || flagExternal)
				sql += " and fop.fopType in ('U') ";

			if (StringUtils.isNotEmpty(isin))
				sql += " and fop.isinMicOid = im.objid and im.isin.isin =:isin  ";

			if (flagExternal && islemTipiSeller) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					useGonderenUyeParam = true;
					sql += " and fop.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				}

				if (StringUtils.isNotEmpty(gonderenHesap)) {
					useGonderenHesapParam = true;
					sql += " and fop.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					sql += " and fop.accExtIdOid = :alanUyeOid ";
					alanUyeOid = FopUtil.getFopExtAccForExtMember(alanUye).getObjid();
				}
			}
			else if (flagExternal && islemTipiBuyer) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					sql += " and fop.accExtIdOid = :gonderenUyeOid ";
					gonderenUyeOid = FopUtil.getFopExtAccForExtMember(gonderenUye).getObjid();
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					useAlanUyeParam = true;
					sql += " and  fop.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				}

				if (StringUtils.isNotEmpty(alanHesap)) {
					useAlanHesapParam = true;
					sql += " and fop.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				}

			}
			else {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					useGonderenUyeParam = true;
					sql += " and fop.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				}

				if (StringUtils.isNotEmpty(gonderenHesap)) {
					useGonderenHesapParam = true;
					sql += " and fop.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					useAlanUyeParam = true;
					sql += " and fop.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				}

				if (StringUtils.isNotEmpty(alanHesap)) {
					useAlanHesapParam = true;
					sql += " and fop.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				}

			}

			if (StringUtils.isNotEmpty(msjID))
				sql += " and fop.msgIdOid = mes.objid and mes.messageId = :msjID ";
			if (StringUtils.isNotEmpty(islemRef))
				sql += " and fop.fopMsgRef =:islemRef ";
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				sql += " and fop.placeOfSettlExt = :takasYeri ";

			Query<?> query = session.createQuery(sql);

			if (StringUtils.isNotEmpty(isin))
				query.setParameter("isin", isin);
			if (useGonderenUyeParam)
				query.setParameter("gonderenUye", gonderenUye);
			if (useAlanUyeParam)
				query.setParameter("alanUye", alanUye);
			if (StringUtils.isNotEmpty(alanUyeOid))
				query.setParameter("alanUyeOid", alanUyeOid);
			if (StringUtils.isNotEmpty(gonderenUyeOid))
				query.setParameter("gonderenUyeOid", gonderenUyeOid);
			if (useAlanHesapParam)
				query.setParameter("alanHesap", alanHesap);
			if (useGonderenHesapParam)
				query.setParameter("gonderenHesap", gonderenHesap);
			if (StringUtils.isNotEmpty(msjID))
				query.setParameter("msjID", msjID);
			if (StringUtils.isNotEmpty(islemRef))
				query.setParameter("islemRef", islemRef);
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				query.setParameter("takasYeri", takasYeri);
			query.setParameter("gonderimAlim", gonderimAlim);
			query.setParameter("intExtFlag", intExtFlag);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopOrder fop = (FopOrder) list.get(i);

				String sdrMember = (flagExternal && islemTipiBuyer) ? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getSdrMbrIdOid()).getAsString("MBR_ID");
				String sdrAcc = "";

				if (flagExternal && islemTipiBuyer)
					sdrAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getSdrInvAccOid() != null) || (flagExternal && islemTipiSeller && fop.getSdrInvAccOid() != null))
					sdrAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMember, fop.getSdrInvAccOid());

				String rcvMember = (flagExternal && islemTipiSeller) ? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getRcvMbrIdOid()).getAsString("MBR_ID");
				String rcvAcc = "";

				if (flagExternal && islemTipiSeller)
					rcvAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getRcvInvAccOid() != null) || (flagExternal && islemTipiBuyer && fop.getRcvInvAccOid() != null))
					rcvAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMember, fop.getRcvInvAccOid());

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
				outBag.put("FOP_LIST", index, "GONDEREN_UYE", sdrMember);
				outBag.put("FOP_LIST", index, "GONDEREN_HESAP", sdrAcc);
				outBag.put("FOP_LIST", index, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("FOP_LIST", index, "EK_TANIM", addDefSp.getAsString("ADD_DEF_CODE"));
				outBag.put("FOP_LIST", index, "ADET", fop.getTransferAmount().toString());

				outBag.put("FOP_LIST", index, "ALAN_UYE", rcvMember);
				outBag.put("FOP_LIST", index, "ALAN_HESAP", rcvAcc);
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
				outBag.put("FOP_LIST", index, "GERCEKLESEN_ADET", "");// !instSp.isEmpty()?instSp.getAsString("EXECUTED_AMOUNT"):"");
				outBag.put("FOP_LIST", index, "OBJID", fop.getObjid().toString());
				outBag.put("FOP_LIST", index, "TAKAS_YERI",
						(flagExternal && fop.getPlaceOfSettlExt() != null) ? fop.getPlaceOfSettlExt().toString() : "");
				outBag.put("FOP_LIST", index, "FOP_95P", fop.getFop95P() == null ? "" : fop.getFop95P().toString());
				outBag.put("FOP_LIST", index, "FOP_97A", fop.getFop97A() == null ? "" : fop.getFop97A().toString());
				outBag.put("FOP_LIST", index, "FOP_TYPE", fop.getFopType());
				index++;
			}

			// match olan kayıtları da listelemek için olan kısım.
			sql = "";
			list = null;
			query = null;

			if (flagExternal)
				sql = "select fop, 0, 0 from FopOrder fop ";
			else
				sql = "select fop, inst.amount, inst.remainder from FopOrder fop, Instruction inst, FopMatchedOrder fopm ";
			if (StringUtils.isNotEmpty(isin))
				sql += ", IsinsMic im ";
			if ((StringUtils.isNotEmpty(gonderenUye) && !flagExternal) || (StringUtils.isNotEmpty(gonderenUye) && flagExternal && islemTipiSeller))
				sql += ", Member m1 ";
			if ((StringUtils.isNotEmpty(alanUye) && !flagExternal) || (StringUtils.isNotEmpty(alanUye) && flagExternal && islemTipiBuyer))
				sql += ", Member m2 ";
			if ((StringUtils.isNotEmpty(alanHesap) && !flagExternal) || (StringUtils.isNotEmpty(alanHesap) && flagExternal && islemTipiBuyer))
				sql += ", AccsInMbr aim2";
			if ((StringUtils.isNotEmpty(gonderenHesap) && !flagExternal)
					|| (StringUtils.isNotEmpty(gonderenHesap) && flagExternal && islemTipiSeller))
				sql += ", AccsInMbr aim1";
			if (StringUtils.isNotEmpty(msjID))
				sql += ", Message mes ";

			sql += " where  fop.fopMsgType = :gonderimAlim  and fop.intExtFlag = :intExtFlag ";

			if ((StringUtils.isNotEmpty(talimatDurum) && talimatDurum.equals("U")))
				sql += " and fop.fopType = 'U'";
			else if ((StringUtils.isNotEmpty(talimatDurum) && talimatDurum.equals("M")))
				sql += " and fop.fopType = 'M' ";
			else if (StringUtils.isEmpty(talimatDurum) || flagExternal)
				sql += " and fop.fopType in ('M') ";
			if (!flagExternal) {
				sql += " and fopm.opType ='A' ";
				sql += " and ( (fopm.fopOrderOid = fop.objid and fopm.instructionOid = inst.objid) or (fopm.fopMatchedOrderOid = fop.objid and  fopm.instructionOid = inst.objid) )  ";
			}
			if (StringUtils.isNotEmpty(isin))
				sql += " and fop.isinMicOid = im.objid and im.isin.isin =:isin  ";

			if (flagExternal && islemTipiSeller) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					useGonderenUyeParam = true;
					sql += " and fop.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				}

				if (StringUtils.isNotEmpty(gonderenHesap)) {
					useGonderenHesapParam = true;
					sql += " and fop.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					sql += " and fop.accExtIdOid = :alanUyeOid ";
					alanUyeOid = FopUtil.getFopExtAccForExtMember(alanUye).getObjid();
				}
			}
			else if (flagExternal && islemTipiBuyer) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					sql += " and fop.accExtIdOid = :gonderenUyeOid ";
					gonderenUyeOid = FopUtil.getFopExtAccForExtMember(gonderenUye).getObjid();
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					useAlanUyeParam = true;
					sql += " and  fop.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				}

				if (StringUtils.isNotEmpty(alanHesap)) {
					useAlanHesapParam = true;
					sql += " and fop.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				}

			}
			else {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					useGonderenUyeParam = true;
					sql += " and fop.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				}

				if (StringUtils.isNotEmpty(gonderenHesap)) {
					useGonderenHesapParam = true;
					sql += " and fop.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				}

				if (StringUtils.isNotEmpty(alanUye)) {
					useAlanUyeParam = true;
					sql += " and fop.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				}

				if (StringUtils.isNotEmpty(alanHesap)) {
					useAlanHesapParam = true;
					sql += " and fop.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				}
			}

			if (StringUtils.isNotEmpty(msjID))
				sql += " and fop.msgIdOid = mes.objid and mes.messageId = :msjID ";
			if (StringUtils.isNotEmpty(islemRef))
				sql += " and fop.fopMsgRef =:islemRef ";
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				sql += " and fop.placeOfSettlExt = :takasYeri ";
			if (!flagExternal)
				sql += " and inst.remainder > 0 ";

			query = session.createQuery(sql);

			if (StringUtils.isNotEmpty(isin))
				query.setParameter("isin", isin);
			if (useGonderenUyeParam)
				query.setParameter("gonderenUye", gonderenUye);
			if (StringUtils.isNotEmpty(gonderenUyeOid))
				query.setParameter("gonderenUyeOid", gonderenUyeOid);
			if (useAlanUyeParam)
				query.setParameter("alanUye", alanUye);
			if (StringUtils.isNotEmpty(alanUyeOid))
				query.setParameter("alanUyeOid", alanUyeOid);
			if (useAlanHesapParam)
				query.setParameter("alanHesap", alanHesap);
			if (useGonderenHesapParam)
				query.setParameter("gonderenHesap", gonderenHesap);
			if (StringUtils.isNotEmpty(msjID))
				query.setParameter("msjID", msjID);
			if (StringUtils.isNotEmpty(islemRef))
				query.setParameter("islemRef", islemRef);
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				query.setParameter("takasYeri", takasYeri);
			query.setParameter("gonderimAlim", gonderimAlim);
			query.setParameter("intExtFlag", intExtFlag);

			list = query.list();
			for (int i = 0; i < list.size(); i++) {

				Object[] row = (Object[]) list.get(i);
				FopOrder fop = (FopOrder) row[0];
				BigDecimal instAmount = new BigDecimal(row[1] != null ? row[1].toString() : "0");
				BigDecimal instRemainder = new BigDecimal(row[2] != null ? row[2].toString() : "0");

				String sdrMember = (flagExternal && islemTipiBuyer) ? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getSdrMbrIdOid()).getAsString("MBR_ID");

				String sdrAcc = "";

				if (flagExternal && islemTipiBuyer)
					sdrAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getSdrInvAccOid() != null) || (flagExternal && islemTipiSeller && fop.getSdrInvAccOid() != null))
					sdrAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(sdrMember, fop.getSdrInvAccOid());

				String rcvMember = (flagExternal && islemTipiSeller) ? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getRcvMbrIdOid()).getAsString("MBR_ID");
				String rcvAcc = "";

				if (flagExternal && islemTipiSeller)
					rcvAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getRcvInvAccOid() != null) || (flagExternal && islemTipiBuyer && fop.getRcvInvAccOid() != null))
					rcvAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMember, fop.getRcvInvAccOid());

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
				outBag.put("FOP_LIST", index, "GONDEREN_UYE", sdrMember);
				outBag.put("FOP_LIST", index, "GONDEREN_HESAP", sdrAcc);
				outBag.put("FOP_LIST", index, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("FOP_LIST", index, "EK_TANIM", addDefSp.getAsString("ADD_DEF_CODE"));
				outBag.put("FOP_LIST", index, "ADET", fop.getTransferAmount().toString());

				outBag.put("FOP_LIST", index, "ALAN_UYE", rcvMember);
				outBag.put("FOP_LIST", index, "ALAN_HESAP", rcvAcc);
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
				outBag.put("FOP_LIST", index, "GERCEKLESEN_ADET", instAmount.subtract(instRemainder).toString());
				outBag.put("FOP_LIST", index, "OBJID", fop.getObjid().toString());
				outBag.put("FOP_LIST", index, "TAKAS_YERI",
						(flagExternal && fop.getPlaceOfSettlExt() != null) ? fop.getPlaceOfSettlExt().toString() : "");
				outBag.put("FOP_LIST", index, "FOP_95P", fop.getFop95P() == null ? "" : fop.getFop95P().toString());
				outBag.put("FOP_LIST", index, "FOP_97A", fop.getFop97A() == null ? "" : fop.getFop97A().toString());
				outBag.put("FOP_LIST", index, "FOP_TYPE", fop.getFopType());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	// MKK_SVE14_GET_FOP_OPDER_LIST
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE14_GET_FOP_OPDER_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SVE14_GET_FOP_OPDER_LIST)
 public static CSBag getFopOrderListSVE(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String isin = inBag.get("ISIN").toString();
		String karsiUye = inBag.get("GONDEREN_UYE").toString();
		String karsiHesap = inBag.get("GONDEREN_HESAP").toString();
		String uye = inBag.get("ALAN_UYE").toString();
		String hesap = inBag.get("ALAN_HESAP").toString();
		String gonderimAlim = inBag.get("GONDERIM_ALIM").toString();
		String msjID = inBag.get("MSJ_ID").toString();
		boolean islemTipiSeller = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_SELLER);
		boolean islemTipiBuyer = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_BUYER);

		try {
			session = HibernateUtil.getSession();
			String sql = "select fop from FopOrder fop, Message msg, IsinsMic im where fop.isinMicOid = im.objid and fop.fopType = 'U' and fop.intExtFlag = 'S' and fop.fopMsgType = :fopMsgType and fop.msgIdOid = msg.objid  ";

			String karsiUyeOid = null;
			String baglananUyeOid = null;

			if (!StringUtils.isBlank(uye)) {
				SP baglananUyeSP = FopUtil.call_ACCOUNT_GET_MEMBER(uye, "");
				if (baglananUyeSP.existsKey("MBR_OID"))
					baglananUyeOid = baglananUyeSP.getAsString("MBR_OID");
			}

			if (!StringUtils.isBlank(karsiUye)) {
				SP karsiUyeSP = FopUtil.call_ACCOUNT_GET_MEMBER(karsiUye, "");
				if (karsiUyeSP.existsKey("MBR_OID"))
					karsiUyeOid = karsiUyeSP.getAsString("MBR_OID");
			}

			if (islemTipiSeller) {
				sql += " and fop.sdrMbrIdOid <> :baglananUyeOid   ";
				sql += " and fop.rcvMbrIdOid = :baglananUyeOid   ";
			}

			if (islemTipiBuyer) {
				sql += " and fop.rcvMbrIdOid <> :baglananUyeOid  ";
				sql += " and fop.sdrMbrIdOid = :baglananUyeOid   ";
			}

			if (islemTipiSeller && StringUtils.isNotBlank(karsiUyeOid)) {
				sql += " and fop.sdrMbrIdOid =:karsiUyeOid  ";
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(karsiUyeOid)) {
				sql += " and fop.rcvMbrIdOid =:karsiUyeOid  ";
			}

			String karsiHesapOid = null;

			if (!StringUtils.isBlank(karsiHesap)) {
				karsiHesapOid = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(karsiUye, karsiHesap);
			}

			if (islemTipiSeller && StringUtils.isNotBlank(karsiHesapOid)) {
				sql += " and fop.sdrInvAccOid =:karsiHesapOid  ";
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(karsiHesapOid)) {
				sql += " and fop.rcvInvAccOid =:karsiHesapOid  ";
			}

			String hesapOid = null;

			if (!StringUtils.isBlank(hesap)) {
				hesapOid = FopUtil.call_ACCOUNT_GET_MBRID_ACCNO(uye, hesap);
			}

			if (islemTipiSeller && StringUtils.isNotBlank(hesapOid)) {
				sql += " and fop.rcvInvAccOid =:hesapOid  ";
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(hesapOid)) {
				sql += " and fop.sdrInvAccOid =:hesapOid  ";
			}

			if (StringUtils.isNotBlank(msjID))
				sql += " and msg.messageId =:messageId  ";

			if (StringUtils.isNotBlank(isin))
				sql += " and im.isin.isin =:isin  ";

			Query<?> query = session.createQuery(sql);

			query.setParameter("baglananUyeOid", baglananUyeOid);

			if (islemTipiSeller)
				query.setParameter("fopMsgType", KSPConstants.FOP_MSG_TYPE_SELLER);
			if (islemTipiBuyer)
				query.setParameter("fopMsgType", KSPConstants.FOP_MSG_TYPE_BUYER);

			if (islemTipiSeller && StringUtils.isNotBlank(karsiUyeOid)) {
				query.setParameter("karsiUyeOid", karsiUyeOid);
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(karsiUyeOid)) {
				query.setParameter("karsiUyeOid", karsiUyeOid);
			}

			if (islemTipiSeller && StringUtils.isNotBlank(karsiHesapOid)) {
				query.setParameter("karsiHesapOid", karsiHesapOid);
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(karsiHesapOid)) {
				query.setParameter("karsiHesapOid", karsiHesapOid);
			}

			if (islemTipiSeller && StringUtils.isNotBlank(hesapOid)) {
				query.setParameter("hesapOid", hesapOid);
			}

			if (islemTipiBuyer && StringUtils.isNotBlank(hesapOid)) {
				query.setParameter("hesapOid", hesapOid);
			}

			if (StringUtils.isNotBlank(msjID))
				query.setParameter("messageId", msjID);

			if (StringUtils.isNotBlank(isin))
				query.setParameter("isin", isin);

			int index = 0;
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopOrder fop = (FopOrder) list.get(i);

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
				Currency curr = (Currency) CacheHelper.getCacheByOid(fop.getCurrCodeOid(), Currency.class);
				outBag.put("FOP_LIST", index, "PARA_BIRIMI",
						fop.getCurrCodeOid() != null ? (curr != null ? curr.getCurrencyCode() : "") : "");
				outBag.put("FOP_LIST", index, "KUSURAT_FARK_KABUL", fop.getTlrnFlag() != null ? fop.getTlrnFlag() : "");
				outBag.put("FOP_LIST", index, "TUTAR", fop.getCashAmount() != null ? fop.getCashAmount().toString() : "");
				outBag.put("FOP_LIST", index, "EXPLANATION", fop.getExpl() != null ? fop.getExpl() : "");

				outBag.put("FOP_LIST", index, "YATIRIMCI_REF", fop.getSdrInvRef() == null ? "" : fop.getSdrInvRef().toString());

				if (fop.getSveDtlOid() != null) {
					SVEDetail sveDetail = (SVEDetail) session.get(SVEDetail.class, fop.getSveDtlOid());
					String emktUye = null;
					String emktHesap = null;
					String emktSube = null;
					String emktDepo = null;
					if (sveDetail.getEmktMbrOid() != null)
						emktUye = ((Bank) session.get(Bank.class, sveDetail.getEmktMbrOid())).getBankCode();
					if (sveDetail.getEmktAcc() != null) {
						emktHesap = sveDetail.getEmktAcc();
					}
					if (sveDetail.getEmktBrncOid() != null)
						emktSube = ((BankBranch) session.get(BankBranch.class, sveDetail.getEmktBrncOid())).getBranchCode();
					emktDepo = sveDetail.getEmktDepoId();
					String corrBankMbrId = "";
					if (sveDetail.getCorrBankMbr() != null)
						corrBankMbrId = sveDetail.getCorrBankMbr();
					outBag.put("FOP_LIST", index, "MUH_UYE", corrBankMbrId);
					outBag.put("FOP_LIST", index, "MUH_HESAP", sveDetail.getCorrBankAcc() != null ? sveDetail.getCorrBankAcc() : "");
					outBag.put("FOP_LIST", index, "EMKT_UYE", emktUye);
					outBag.put("FOP_LIST", index, "EMKT_HESAP", emktHesap);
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
		finally {

		}
		return outBag;
	}

}
