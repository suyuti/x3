/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.fop.presentation.aurora;

import java.util.Iterator;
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
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopExtAcc;
import tr.com.mkk.ksp.fop.orm.FopOrderEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 *
 */

public class KTE12AU extends AuroraScreenUI implements FopConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE12_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE12_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String isin = inBag.get("ISIN").toString();
		String gonderenUye = inBag.get("GONDEREN_UYE").toString();
		String gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
		String alanUye = inBag.get("ALAN_UYE").toString();
		String alanHesap = inBag.get("ALAN_HESAP").toString();
		String islemRef = inBag.get("ISLEM_REF").toString();
		String islemTipi = inBag.get("ISLEM_TIPI").toString();
		String gonderimAlim = inBag.get("GONDERIM_ALIM").toString();
		String msjID = inBag.get("MSJ_ID").toString();
		String member = inBag.get("MEMBER").toString();
		String userOid = inBag.get("USER").toString();
		String intExtFlag = inBag.get("INTEXT_FLAG").toString();
		boolean flagExternal = intExtFlag.equals(KSPConstants.FOP_EXTERNAL_FLAG);
		boolean islemTipiSeller = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_SELLER);
		boolean islemTipiBuyer = gonderimAlim.equals(KSPConstants.FOP_MSG_TYPE_BUYER);
		String takasYeri = flagExternal ? inBag.get("TAKAS_YERI").toString() : "";

		Query<?> query = null;
		String sql = "";

		try {
			session = HibernateUtil.getSession();
			Query<?> queryAuth = session.createQuery(
					"select fnp from FopNotifParam fnp ,Member m where m.objid = fnp.mbrIdOid and m.mbrId = :mbrId and fnp.userAuthFlag = :islemYapabilir ");
			queryAuth.setParameter("mbrId", member);
			queryAuth.setParameter("islemYapabilir", FopConstants.PROCESS_TO_END_FLAG_IS_FALSE);
			Iterator<?> it = queryAuth.iterate();
			sql = "select foe from FopOrderEntry foe ";
			if (!it.hasNext())
				sql += " , Message m ";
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

			sql += " where foe.opStat = :islemTipi  and foe.fopMsgType = :gonderimAlim and foe.intExtFlag = :intExtFlag and foe.acceptMsgIdOid is null ";
			if (!it.hasNext())
				sql += "  and foe.msgIdOid = m.objid and m.sdrUsercodeOid <> :sdrUsercodeOid ";
			if (StringUtils.isNotEmpty(isin))
				sql += " and foe.isinMicOid = im.objid and im.isin.isin =:isin  ";

			if (flagExternal && islemTipiSeller) {

				if (StringUtils.isNotEmpty(gonderenUye))
					sql += " and foe.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				if (StringUtils.isNotEmpty(gonderenHesap))
					sql += " and foe.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				if (StringUtils.isNotEmpty(alanUye)) {
					sql += " and  foe.accExtIdOid = :alanUye ";
					alanUye = FopUtil.getFopExtAccForExtMember(alanUye).getObjid();
				}
				if (StringUtils.isNotEmpty(alanHesap)) {
					sql += " and foe.accExtIdOid = :alanHesap";
					alanHesap = alanUye;
				}
			}
			else if (flagExternal && islemTipiBuyer) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					sql += " and foe.accExtIdOid = :gonderenUye ";
					gonderenUye = FopUtil.getFopExtAccForExtMember(gonderenUye).getObjid();
				}
				if (StringUtils.isNotEmpty(gonderenHesap)) {
					sql += " and foe.accExtIdOid = :gonderenHesap";
					gonderenHesap = gonderenUye;
				}
				if (StringUtils.isNotEmpty(alanUye))
					sql += " and  foe.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				if (StringUtils.isNotEmpty(alanHesap))
					sql += " and foe.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
			}
			else {

				if (StringUtils.isNotEmpty(gonderenUye))
					sql += " and foe.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				if (StringUtils.isNotEmpty(alanUye))
					sql += " and  foe.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				if (StringUtils.isNotEmpty(alanHesap))
					sql += " and foe.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				if (StringUtils.isNotEmpty(gonderenHesap))
					sql += " and foe.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
			}

			if (StringUtils.isNotEmpty(msjID))
				sql += " and foe.msgIdOid = mes.objid and mes.messageId = :msjID ";
			if (StringUtils.isNotEmpty(islemRef))
				sql += " and foe.fopMsgRef = :islemRef ";
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				sql += " and foe.placeOfSettlExt = :takasYeri ";

			query = session.createQuery(sql);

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
			if (StringUtils.isNotEmpty(takasYeri) && flagExternal)
				query.setParameter("takasYeri", takasYeri);
			if (!it.hasNext())
				query.setParameter("sdrUsercodeOid", userOid);
			query.setParameter("islemTipi", islemTipi);
			query.setParameter("gonderimAlim", gonderimAlim);
			query.setParameter("intExtFlag", intExtFlag);

			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				FopOrderEntry foe = (FopOrderEntry) list.get(i);

				String senderMember = (flagExternal && islemTipiBuyer)
						? ((FopExtAcc) session.get(FopExtAcc.class, foe.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", foe.getSdrMbrIdOid()).getAsString("MBR_ID");

				String senderAcc = (flagExternal && islemTipiBuyer) ? ((FopExtAcc) session.get(FopExtAcc.class, foe.getAccExtIdOid())).getFopExtAcc()
				        : foe.getSdrInvAccOid() != null ? FopUtil.call_ACCOUNT_GET_MBR_ACCNO(senderMember, foe.getSdrInvAccOid()) : "";

				SP isinSp = new SP();
				isinSp.put("ISIN_MIC_OID", foe.getIsinMicOid());
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSp = ServiceExecuter.execute(isinSp);

				SP addDefSp = new SP();
				addDefSp.put("ADD_DEF_OID", foe.getAddDefCodeOid());
				addDefSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefSp = ServiceExecuter.execute(addDefSp);
				outBag.put("FOE_LIST", i, "ISLEM_TARIHI", null != foe.getTradeDate() ? MKKDateTimeUtil.formatAsMKKDate(foe.getTradeDate()) : "");
				outBag.put("FOE_LIST", i, "ISLEM_REF", foe.getFopMsgRef());
				outBag.put("FOE_LIST", i, "GONDEREN_REF", null != foe.getSdrInvRef() ? foe.getSdrInvRef() : "");
				outBag.put("FOE_LIST", i, "GONDEREN_UYE", senderMember);
				outBag.put("FOE_LIST", i, "GONDEREN_HESAP", senderAcc);
				outBag.put("FOE_LIST", i, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("FOE_LIST", i, "EK_TANIM", addDefSp.getAsString("ADD_DEF_CODE"));
				outBag.put("FOE_LIST", i, "ADET", foe.getTransferAmount().toString());

				String rcvMember = (flagExternal && islemTipiSeller) ? ((FopExtAcc) session.get(FopExtAcc.class, foe.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", foe.getRcvMbrIdOid()).getAsString("MBR_ID");

				String rcvAcc = (flagExternal && islemTipiSeller) ? ((FopExtAcc) session.get(FopExtAcc.class, foe.getAccExtIdOid())).getFopExtAcc()
				        : FopUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMember, foe.getRcvInvAccOid());

				SP instSp = new SP();
				if (null != foe.getFopOrder())
					instSp = FopUtil.getExecutedAmountOfInst(foe.getFopOrder().getObjid());

				outBag.put("FOE_LIST", i, "ALAN_UYE", rcvMember);
				outBag.put("FOE_LIST", i, "ALAN_HESAP", rcvAcc);
				outBag.put("FOE_LIST", i, "TRANSFER_NEDENI", null != foe.getTransferReason() ? foe.getTransferReason() : "");
				outBag.put("FOE_LIST", i, "VALOR_TARIHI", null != foe.getValorDate() ? MKKDateTimeUtil.formatAsMKKDate(foe.getValorDate()) : "");
				outBag.put("FOE_LIST", i, "VERGI_NO", null != foe.getSdrInvTaxNo() ? foe.getSdrInvTaxNo() : "");
				outBag.put("FOE_LIST", i, "ALIS_MALIYETI", null != foe.getPurchasingCost() ? foe.getPurchasingCost().toString() : "");
				if (foe.getPurchasingDate() != null) {
					outBag.put("FOE_LIST", i, "ALIS_TARIHI", MKKDateTimeUtil.formatAsMKKDate(foe.getPurchasingDate()));
				}
				outBag.put("FOE_LIST", i, "VERGI_ORANI", null != foe.getTaxRate() ? foe.getTaxRate().toString() : "");
				outBag.put("FOE_LIST", i, "PARCALI", StringUtils.equals(KSPConstants.FOP_CONSTANT_YES, foe.getPieceTransfer()) ? "1" : "0");
				outBag.put("FOE_LIST", i, "ONCELIK", null != foe.getMemberPriority() ? foe.getMemberPriority() : "");
				outBag.put("FOE_LIST", i, "GERCEKLESEN_ADET", !instSp.isEmpty() ? instSp.getAsString("EXECUTED_AMOUNT") : "");
				outBag.put("FOE_LIST", i, "OBJID", foe.getObjid().toString());
				outBag.put("FOE_LIST", i, "TAKAS_YERI", foe.getPlaceOfSettlExt());
				outBag.put("FOE_LIST", i, "FOP_95P", foe.getFop95P());
				outBag.put("FOE_LIST", i, "FOP_97A", foe.getFop97A());

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE12_PROCESS)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String message = "";
		SP spout;
		try {
			// Mesaj kayıt işlemi..
			String islem = inBag.get("ISLEM").toString();
			if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_APPROVE))
				spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_APPROVE_FOP_TRANSFER);
			else
				spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_CANCEL_FOP_TRANSFER);
			SP privilage = new SP();
			privilage.put("USER_CODE", spout.getAsString("SENDER"));
			privilage.put("MSG_TYPE", spout.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", spout.getAsString("PURPOSE"));
			privilage.put("MBR_ID", spout.getAsString("SENDER_MEMBER"));
			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			spout.put("ISLEM_TIPI", inBag.get("ISLEM_TIPI").toString());
			spout.put("GONDERIM_ALIM", inBag.get("GONDERIM_ALIM").toString());
			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("FOE_LIST"); i++) {
				if (inBag.get("FOE_LIST", i, "CHECK").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("FOE_LIST", i, "OBJID").toString())) {
					recordSelected = true;
					spout.put("ORDER_INDEX", index);
					spout.put("OBJID", inBag.get("FOE_LIST", i, "OBJID").toString());
					spout.put("EK_TANIM", inBag.get("FOE_LIST", i, "EK_TANIM").toString());
					spout.put("ISIN", inBag.get("FOE_LIST", i, "ISIN").toString());
					spout.put("ADET", inBag.get("FOE_LIST", i, "ADET").toString());
					spout.put("GONDEREN_UYE", inBag.get("FOE_LIST", i, "GONDEREN_UYE").toString());
					spout.put("GONDEREN_HESAP", inBag.get("FOE_LIST", i, "GONDEREN_HESAP").toString());
					spout.put("ALAN_UYE", inBag.get("FOE_LIST", i, "ALAN_UYE").toString());
					spout.put("ALAN_HESAP", inBag.get("FOE_LIST", i, "ALAN_HESAP").toString());
					spout.put("VERGI_NO", inBag.get("FOE_LIST", i, "VERGI_NO").toString());
					spout.put("ALIS_MALIYETI", inBag.get("FOE_LIST", i, "ALIS_MALIYETI").toString());
					spout.put("TRANSFER_NEDENI", inBag.get("FOE_LIST", i, "TRANSFER_NEDENI").toString());
					spout.put("VERGI_ORANI", inBag.get("FOE_LIST", i, "VERGI_ORANI").toString());
					spout.put("TAKAS_TARIHI", inBag.get("FOE_LIST", i, "VALOR_TARIHI").toString());
					spout.put("ALIS_TARIHI", inBag.get("FOE_LIST", i, "ALIS_TARIHI").toString());
					spout.put("ISLEM_TARIHI", inBag.get("FOE_LIST", i, "ISLEM_TARIHI").toString());
					spout.put("ONCELIK", inBag.get("FOE_LIST", i, "ONCELIK").toString());
					spout.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
					spout.put("ISLEM_REF", inBag.get("FOE_LIST", i, "ISLEM_REF").toString());
					spout.put("INTEXT_FLAG", inBag.get("INTEXT_FLAG").toString());
					spout.put("TAKAS_YERI", inBag.get("FOE_LIST", i, "TAKAS_YERI").toString());
					spout.put("FOP_95P", inBag.get("FOE_LIST", i, "FOP_95P").toString());
					spout.put("FOP_97A", inBag.get("FOE_LIST", i, "FOP_97A").toString());

					index++;
					if (StringUtils.equals(islem, KSPConstants.FOP_PROCESS_TYPE_APPROVE))
						spout.setServiceName(MksServiceEnum.FOP_APPROVE_TRANS);
					else
						spout.setServiceName(MksServiceEnum.FOP_CANCEL_TRANS);
					ServiceExecuter.executeInNewTx(spout);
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
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız  hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}
}
