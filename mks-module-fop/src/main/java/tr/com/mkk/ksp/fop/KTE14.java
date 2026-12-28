package tr.com.mkk.ksp.fop;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.ksp.fop.orm.FopExtAcc;
import tr.com.mkk.ksp.fop.orm.FopOrder;

@Component(name = MksComponent.Fop)
public class KTE14 implements KSPConstants {
	/**
	 * serviceName : FOP_KTE14_GET_FOP_UNMATCH_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.FOP_KTE14_GET_FOP_UNMATCH_LIST)
	public SP getFopUnmatchList(SP spIn) throws KSPException {

		SP outBag = new SP();
		Session session = null;
		try {
			SP isinSp = new SP();
			SP addDefSp = new SP();

			int k = 0;

			String isin = spIn.getAsString("ISIN");
			String gonderenUye = "";
			String gonderenHesap = "";
			String alanUye = "";
			String alanHesap = "";
			String islemRef = spIn.getAsString("ISLEM_REF");
			String gonderimAlim = spIn.getAsString("GONDERIM_ALIM");
			String msgID = spIn.getAsString("MSG_ID");
			String intExtFlag = spIn.getAsString("INTEXT_FLAG");
			boolean flagExternal = intExtFlag.equals(FOP_EXTERNAL_FLAG);
			boolean islemTipiSeller = gonderimAlim.equals(FOP_MSG_TYPE_SELLER);
			boolean islemTipiBuyer = gonderimAlim.equals(FOP_MSG_TYPE_BUYER);
			String takasYeri = flagExternal ? spIn.get("TAKAS_YERI").toString() : "";
			session = HibernateUtil.getSession();

			if (gonderimAlim.equals(FOP_MSG_TYPE_SELLER)) {
				gonderenUye = spIn.getAsString("KARSI_UYE");
				gonderenHesap = spIn.getAsString("KARSI_HESAP");
				alanUye = spIn.getAsString("BAGLANAN_UYE");
				alanHesap = spIn.getAsString("BAGLANAN_HESAP");
			}
			else {
				gonderenUye = spIn.getAsString("BAGLANAN_UYE");
				gonderenHesap = spIn.getAsString("BAGLANAN_HESAP");
				alanUye = spIn.getAsString("KARSI_UYE");
				alanHesap = spIn.getAsString("KARSI_HESAP");
			}

			String sql = "select fo from FopOrder fo ";

			if (StringUtils.isNotEmpty(isin))
				sql += ", IsinsMic im ";
			if ((StringUtils.isNotEmpty(gonderenUye) && !flagExternal) || ((StringUtils.isNotEmpty(gonderenUye) && flagExternal && islemTipiBuyer)))
				sql += ", Member m1 ";
			if ((StringUtils.isNotEmpty(alanUye) && !flagExternal) || ((StringUtils.isNotEmpty(alanUye) && flagExternal && islemTipiSeller)))
				sql += ", Member m2 ";
			if ((StringUtils.isNotEmpty(alanHesap) && !flagExternal) || ((StringUtils.isNotEmpty(alanHesap) && flagExternal && islemTipiSeller)))
				sql += ", AccsInMbr aim2";
			if ((StringUtils.isNotEmpty(gonderenHesap) && !flagExternal)
					|| ((StringUtils.isNotEmpty(gonderenHesap) && flagExternal && islemTipiBuyer)))
				sql += ", AccsInMbr aim1";
			if (StringUtils.isNotEmpty(msgID))
				sql += ", Message mes ";

			sql += " where fo.fopType = :fopType  and fo.fopMsgType = :gonderimAlim and fo.intExtFlag = :intExtFlag  ";

			if (StringUtils.isNotEmpty(isin))
				sql += " and fo.isinMicOid = im.objid and im.isin.isin =:isin  ";

			if (flagExternal && islemTipiSeller) {

				if (StringUtils.isNotEmpty(gonderenUye)) {
					sql += " and fo.accExtIdOid = :gonderenUye ";
					gonderenUye = FopUtil.getFopExtAccForExtMember(gonderenUye).getObjid();
				}
				if (StringUtils.isNotEmpty(gonderenHesap)) {
					sql += " and fo.accExtIdOid = :gonderenHesap ";
					gonderenHesap = gonderenUye;
				}
				if (StringUtils.isNotEmpty(alanUye))
					sql += " and fo.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				if (StringUtils.isNotEmpty(alanHesap))
					sql += " and fo.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
			}
			else if (flagExternal && islemTipiBuyer) {

				if (StringUtils.isNotEmpty(gonderenUye))
					sql += " and fo.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				if (StringUtils.isNotEmpty(gonderenHesap))
					sql += " and fo.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
				if (StringUtils.isNotEmpty(alanUye)) {
					sql += " and fo.accExtIdOid = :alanUye ";
					alanUye = FopUtil.getFopExtAccForExtMember(alanUye).getObjid();
				}
				if (StringUtils.isNotEmpty(alanHesap)) {
					sql += " and fo.accExtIdOid = :alanHesap ";
					alanHesap = alanUye;
				}
			}
			else {

				if (StringUtils.isNotEmpty(gonderenUye))
					sql += " and fo.sdrMbrIdOid = m1.objid and m1.mbrId = :gonderenUye ";
				if (StringUtils.isNotEmpty(alanUye))
					sql += " and fo.rcvMbrIdOid = m2.objid and m2.mbrId = :alanUye ";
				if (StringUtils.isNotEmpty(alanHesap))
					sql += " and fo.rcvInvAccOid = aim2.account.objid and aim2.mbrAccNo = :alanHesap";
				if (StringUtils.isNotEmpty(gonderenHesap))
					sql += " and fo.sdrInvAccOid = aim1.account.objid and aim1.mbrAccNo = :gonderenHesap";
			}
			if (StringUtils.isNotEmpty(msgID))
				sql += " and fo.msgIdOid = mes.objid and mes.messageId = :msjID ";
			if (StringUtils.isNotEmpty(islemRef))
				sql += " and fo.fopMsgRef = :islemRef ";
			if (StringUtils.isNotEmpty(takasYeri))
				sql += " and fo.placeOfSettlExt = :takasYeri ";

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
			if (StringUtils.isNotEmpty(msgID))
				query.setParameter("msjID", msgID);
			if (StringUtils.isNotEmpty(islemRef))
				query.setParameter("islemRef", islemRef);
			if (StringUtils.isNotEmpty(takasYeri))
				query.setParameter("takasYeri", takasYeri);

			query.setParameter("fopType", FOP_TYPE_UNMATCH);
			query.setParameter("gonderimAlim", gonderimAlim);
			query.setParameter("intExtFlag", intExtFlag);

			List list = query.list();
			for (int i = 0; i < list.size(); i++) {

				FopOrder fop = (FopOrder) list.get(i);
				k++;

				String senderMember = (flagExternal && islemTipiSeller)
						? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getSdrMbrIdOid()).getAsString("MBR_ID");

				String senderAcc = "";

				if (flagExternal && islemTipiSeller)
					senderAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getSdrInvAccOid() != null) || (flagExternal && islemTipiBuyer && fop.getSdrInvAccOid() != null))
					senderAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(senderMember, fop.getSdrInvAccOid());

				outBag.put("FOP_LIST", k, "OBJID", fop.getObjid().toString());
				outBag.put("FOP_LIST", k, "VALOR_TARIHI", MKKDateTimeUtil.formatAsMKKDate(fop.getValorDate()));
				outBag.put("FOP_LIST", k, "GONDEREN_REF", fop.getSdrInvRef() == null ? "" : fop.getSdrInvRef());// yatırımcı
																												// referansı
				outBag.put("FOP_LIST", k, "GONDEREN_UYE", senderMember);
				outBag.put("FOP_LIST", k, "GONDEREN_HESAP", senderAcc);
				outBag.put("FOP_LIST", k, "GONDEREN_ALTHESAP",
						FopUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(fop.getSdrInvSubAccOid()).getAsString("subAccCode"));
				outBag.put("FOP_LIST", k, "GONDEREN_VERGI_NO", fop.getSdrInvTaxNo() == null ? "" : fop.getSdrInvTaxNo());

				String rcvMember = (flagExternal && islemTipiBuyer) ? ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getExtMbrId()
				        : FopUtil.call_ACCOUNT_GET_MEMBER("", fop.getRcvMbrIdOid()).getAsString("MBR_ID");
				String rcvAcc = "";

				if (flagExternal && islemTipiBuyer)
					rcvAcc = ((FopExtAcc) session.get(FopExtAcc.class, fop.getAccExtIdOid())).getFopExtAcc();
				else if ((!flagExternal && fop.getRcvInvAccOid() != null) || (flagExternal && islemTipiSeller && fop.getRcvInvAccOid() != null))
					rcvAcc = FopUtil.call_ACCOUNT_GET_MBR_ACCNO(rcvMember, fop.getRcvInvAccOid());

				isinSp.clear();
				isinSp.put("ISIN_MIC_OID", fop.getIsinMicOid());
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSp = ServiceExecuter.execute(isinSp);

				addDefSp.clear();
				addDefSp.put("ADD_DEF_OID", fop.getAddDefCodeOid());
				addDefSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				addDefSp = ServiceExecuter.execute(addDefSp);

				outBag.put("FOP_LIST", k, "ALAN_UYE", rcvMember);
				outBag.put("FOP_LIST", k, "ALAN_HESAP", rcvAcc);
				outBag.put("FOP_LIST", k, "ALAN_ALTHESAP",
						FopUtil.call_GET_SUBACCOUNT_SERVICE_BY_OID(fop.getRcvInvSubAccOid()).getAsString("subAccCode"));
				outBag.put("FOP_LIST", k, "ISIN", isinSp.getAsString("ISIN"));
				outBag.put("FOP_LIST", k, "ISIN_DESC", isinSp.getAsString("ISIN_DESC"));
				outBag.put("FOP_LIST", k, "EK_TANIM", addDefSp.getAsString("ADD_DEF_CODE"));
				outBag.put("FOP_LIST", k, "MIC", isinSp.getAsString("MIC"));
				outBag.put("FOP_LIST", k, "ADET", fop.getTransferAmount().toString());
				outBag.put("FOP_LIST", k, "GERCEKLESEN_ADET", FopUtil.getExecutedAmountOfInst(fop.getObjid()).toString());
				outBag.put("FOP_LIST", k, "TRANSFER_NEDENI", fop.getTransferReason() == null ? "" : fop.getTransferReason());
				outBag.put("FOP_LIST", k, "PARCALI", StringUtils.equals(FOP_CONSTANT_YES, fop.getPieceTransfer()) ? "1" : "0");
				outBag.put("FOP_LIST", k, "ORDER", fop.getOrderSeqNo());
				outBag.put("FOP_LIST", k, "GECERLILIK_TARIHI",
						fop.getLatestExpiryDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(fop.getLatestExpiryDate()));
				outBag.put("FOP_LIST", k, "ALIS_MALIYET", fop.getPurchasingCost() == null ? "" : fop.getPurchasingCost().toString());
				outBag.put("FOP_LIST", k, "ALIS_TARIHI",
						fop.getPurchasingDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(fop.getPurchasingDate()));
				outBag.put("FOP_LIST", k, "VERGI_ORANI", fop.getTaxRate() == null ? "" : fop.getTaxRate().toString());
				outBag.put("FOP_LIST", k, "ISLEM_TARIHI", fop.getTradeDate() == null ? "" : MKKDateTimeUtil.formatAsMKKDate(fop.getTradeDate()));
				outBag.put("FOP_LIST", k, "ISLEM_REF", fop.getFopMsgRef()); // işlemi,n
																			// referansı
				outBag.put("FOP_LIST", k, "ONCELIK", fop.getMemberPriority() == null ? "" : fop.getMemberPriority());
				outBag.put("FOP_LIST", k, "ISLEM_TIPI", fop.getFopMsgType());
				outBag.put("FOP_LIST", k, "MKK_MESSAGE_NO", ((Message) session.get(Message.class, fop.getMsgIdOid())).getMessageId());
				outBag.put("FOP_LIST", k, "TAKAS_YERI", fop.getPlaceOfSettlExt() != null ? fop.getPlaceOfSettlExt() : "");
				outBag.put("FOP_LIST", k, "FOP_95P", fop.getFop95P() != null ? fop.getFop95P() : "");
				outBag.put("FOP_LIST", k, "FOP_97A", fop.getFop97A() != null ? fop.getFop97A() : "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * serviceName : FOP_KTE14_PREPARE_TOCREATE_INSTRUCT
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.FOP_KTE14_PREPARE_TOCREATE_INSTRUCT)
	public SP prepareToCreateInstruct(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			SP privilage = new SP();

			privilage.put("USER_CODE", spIn.getAsString(FopConstants.MESSAGE_SENDER_USER));
			privilage.put("MSG_TYPE", spIn.getAsString(FopConstants.MESSAGE_TYPE_CODE));
			privilage.put("MSG_PURPOSE", spIn.getAsString(FopConstants.MESSAGE_PURPOSE));
			privilage.put("MBR_ID", spIn.getAsString(FopConstants.KT_SECURITY_SENDER_MEMBER));

			FopUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			Query<?> query = session.createQuery("select fop from FopOrder fop where fop.objid =:objid " +
					"and fop.fopType = :fopType");

			query.setParameter("objid", spIn.get("OBJID").toString());
			query.setParameter("fopType", FOP_TYPE_UNMATCH);

			List list = query.list();

			if (list.size() <= 0)
				throw new KSPException(ErrorConstants.KTE16_errorCode,
						"FOP_ORDERS listesinde unmatch durumunda olan kayıtlar için karşı talimat oluşturulabilir.");

			spOut.putAll(spIn);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}