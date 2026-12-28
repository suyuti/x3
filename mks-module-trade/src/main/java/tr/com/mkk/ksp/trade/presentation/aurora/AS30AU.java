/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.trade.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.MbrSettlementConfirm;

/**
 * @author kgungor
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class AS30AU extends AuroraScreenUI implements KSPConstants {

	/**
	 * SERVICE : MKK_AS30_MKK_GET_MBR_SETTLEMENT_CONFIRMS Veritabanındaki MbrSettlementConfirm tablosundaki verileri dondurur.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS30_MKK_GET_MBR_SETTLEMENT_CONFIRMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS30_MKK_GET_MBR_SETTLEMENT_CONFIRMS)
 public static CSBag getMbrSettlementComfirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		List<?> lstMbrSettlementConfirm = null;
		String ciQueryMbrCode = "";
		String ciQueryMbridOid = "";

		try {
			session = HibernateUtil.getSession();
			ciQueryMbrCode = inBag.get("CI_MBR_CODE").toString();
			SP spQueryTemp = TradeUtil.call_ACCOUNT_GET_MEMBER(ciQueryMbrCode, "");
			if (spQueryTemp.existsKey("MBR_OID"))
				ciQueryMbridOid = spQueryTemp.getAsString("MBR_OID");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("SON_TARIH").toString()), MKKDateTimeUtil.addDays(366))) {
				ExceptionHandler.throwCSException("Son tarih güncel tarihten en fazla bir yıl fazla girilebilir.");
			}

			String sSql = "   SELECT mbrSettlementComfirm from MbrSettlementConfirm mbrSettlementComfirm, Xmarket xmarket " +
					" where xmarket.objid = mbrSettlementComfirm.xmarketCodeOid " +
					"   and TO_CHAR(mbrSettlementComfirm.settlementDate,'YYYYMMDD') >= :firstDate" +
					"   and TO_CHAR(mbrSettlementComfirm.settlementDate,'YYYYMMDD') <= :lastDate" +
					"   and mbrSettlementComfirm.ciMbrIdOid like :ciQueryMbridOid" +
					"   and mbrSettlementComfirm.opStat = '" + inBag.get("DURUM").toString() + "'" +
					"   and xmarket.xmarketCode= :xmarketCode";

			Query<?> query = session.createQuery(sSql);
			query.setParameter("firstDate", inBag.get("ILK_TARIH").toString());
			query.setParameter("lastDate", inBag.get("SON_TARIH").toString());
			query.setParameter("ciQueryMbridOid", ciQueryMbridOid + "%");
			query.setParameter("xmarketCode", inBag.get("ISLEM_TIPI").toString());

			lstMbrSettlementConfirm = query.list();

			for (int i = 0; i < lstMbrSettlementConfirm.size(); i++) {

				MbrSettlementConfirm mbrSettlementComfirm = (MbrSettlementConfirm) lstMbrSettlementConfirm.get(i);

				String ciMbrCode = "";
				String ciMbrIdOid = "";
				String approveMbrUserCode = "";
				String approveMbrUserIdOid = "";
				String settlement_Date = "";
				String opStat = "";
				String newDate = "";
				String approveDate = "";
				String xmarketCode = "";
				String xmarketCodeOid = "";

				if (mbrSettlementComfirm.getCiMbrIdOid() != null) {
					ciMbrIdOid = mbrSettlementComfirm.getCiMbrIdOid();
					SP spTemp = TradeUtil.call_ACCOUNT_GET_MEMBER_ByOid(ciMbrIdOid);
					if (spTemp.existsKey("MBR_ID"))
						ciMbrCode = spTemp.getAsString("MBR_ID");
				}

				if (mbrSettlementComfirm.getApproveMbrUserCodeOid() != null) {
					approveMbrUserIdOid = mbrSettlementComfirm.getApproveMbrUserCodeOid();
					approveMbrUserCode = TradeUtil.getDefinedUser("", approveMbrUserIdOid).getAsStringNotFound("USERCODE");
				}

				if (mbrSettlementComfirm.getXmarketCodeOid() != null) {
					xmarketCodeOid = mbrSettlementComfirm.getXmarketCodeOid();
					Xmarket xmarket = session.get(Xmarket.class, xmarketCodeOid);
					xmarketCode = xmarket.getXmarketCode();
				}

				if (mbrSettlementComfirm.getSettlementDate() != null)
					settlement_Date = mbrSettlementComfirm.getSettlementDate();
				if (mbrSettlementComfirm.getOpStat() != null)
					opStat = mbrSettlementComfirm.getOpStat();
				if (mbrSettlementComfirm.getNewDate() != null)
					newDate = mbrSettlementComfirm.getNewDate();
				if (mbrSettlementComfirm.getApproveDate() != null)
					approveDate = mbrSettlementComfirm.getApproveDate();

				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "OBJID", mbrSettlementComfirm.getObjid());
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "SELECT", "0");
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "SETTLEMENT_DATE", settlement_Date);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "CI_MBRCODE", ciMbrCode);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "OP_STAT", opStat);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "NEW_DATE", newDate);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "APPROVE_MBR_USERCODE", approveMbrUserCode);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "APPROVE_MBR_USER_ID_OID", approveMbrUserIdOid);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "APPROVE_DATE", approveDate);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "XMARKET_CODE", xmarketCode);
				outBag.put("MBR_SETTLEMENT_CONFIRM_TABLE", i, "XMARKET_CODE_OID", xmarketCodeOid);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_AS30_MKK_APPROVE_MBR_SETTLEMENT_CONFIRMS Butun secili Mbr_Settlement_Confirm Kayıtları icin "process_newMbrSettlementConfirm" servisi cagrilarak sistemde OP_STAT durumu onay
	 * seklinde kaydedilir. Kaydi gonderen kullanici referansi baglanir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS30_MKK_APPROVE_MBR_SETTLEMENT_CONFIRMS)
 public static CSBag approveMbrSettlementComfirms(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spMs10 = createMessage(inBag, KSPConstants.ALIM_SATIM, TradeConstants.PURPOSE_APPROVE_SETTL_INFO);
			for (int i = 0; i < inBag.getSize("MBR_SETTLEMENT_CONFIRM_TABLE"); i++) {
				if (inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "SELECT").toString().equals("1")) {
					SP spNewMbrSettlementConfirm = new SP();
					String ciMbrCode = inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "CI_MBRCODE").toString();
					if (StringUtils.isBlank(ciMbrCode))
						ExceptionHandler.throwCSException("Aracı Kurum kodu alanı boş olamaz. Lütfen seçiminizi kontrol ediniz.");
					String ciMbrIdOid = TradeUtil.call_ACCOUNT_GET_MEMBER(ciMbrCode, "").getAsString("MBR_OID");

					spNewMbrSettlementConfirm.setServiceName(MksServiceEnum.AS30_NEW_SETTLEMENT_CONFIRM);
					spNewMbrSettlementConfirm.put("OBJID", inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "OBJID").toString());
					spNewMbrSettlementConfirm.put("OP_STAT", "O");
					spNewMbrSettlementConfirm.put("APPROVE_MBR_USER_ID_OID", inBag.get("APPROVE_MBR_USER_ID_OID").toString());
					spNewMbrSettlementConfirm.put("APPROVE_DATE", inBag.get("APPROVE_DATE").toString());
					spNewMbrSettlementConfirm.put("MSG_ID_OID", spMs10.getAsString("MESSAGE_OID"));
					spNewMbrSettlementConfirm.put("SETTLEMENT_DATE", inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "SETTLEMENT_DATE").toString());
					spNewMbrSettlementConfirm.put("CI_MBR_ID_OID", ciMbrIdOid);
					spNewMbrSettlementConfirm.put("NEW_DATE", inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "NEW_DATE").toString());
					spNewMbrSettlementConfirm.put("XMARKET_CODE_OID", inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "XMARKET_CODE_OID").toString());
					spNewMbrSettlementConfirm.put("XMARKET_CODE", inBag.get("MBR_SETTLEMENT_CONFIRM_TABLE", i, "XMARKET_CODE").toString());

					ServiceExecuter.execute(spNewMbrSettlementConfirm);// update
																		// selected
																		// row

					spNewMbrSettlementConfirm.setServiceName(MksServiceEnum.AS30_UPDATE_INSTRUCTIONS_STATUS);
					ServiceExecuter.execute(spNewMbrSettlementConfirm);

					spMs10.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					spMs10.put("ERROR_CODE", ErrorConstants._0000_errorCode);
					ServiceExecuter.execute(spMs10);

					createScreenMessage(outBag, "Mesajınız " + spMs10.get("MESSAGE_ID").toString() + " Referans Numarası ile Onaylanmıştır.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : MKK_AS30_MKK_NEW_MBR_SETTLEMENT_CONFIRMS Settlement_Calender tablosundaki kayıtlar yoksa bunlar Mbr_settelemetn_Confirm tablosuna eklenir.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS30_MKK_NEW_MBR_SETTLEMENT_CONFIRMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_AS30_MKK_NEW_MBR_SETTLEMENT_CONFIRMS)
 public static CSBag newMbrSettlementComfirms(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String ciQueryMbrCode = "";
		String ciQueryMbridOid = "";

		try {
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inBag.get("SON_TARIH").toString()), MKKDateTimeUtil.addDays(366))) {
				ExceptionHandler.throwCSException("Son tarih güncel tarihten en fazla bir yıl fazla girilebilir.");
			}

			ciQueryMbrCode = inBag.get("CI_MBR_CODE").toString();
			SP spQueryTemp = TradeUtil.call_ACCOUNT_GET_MEMBER(ciQueryMbrCode, "");
			if (spQueryTemp.existsKey("MBR_OID"))
				ciQueryMbridOid = spQueryTemp.getAsString("MBR_OID");

			if (inBag.get("DURUM").toString().equals("G")) {
				SP spAddFromCalender = new SP();
				spAddFromCalender.setServiceName(MksServiceEnum.AS_AS30_ADD_MBR_SETT_CONFIRM_FROM_CALENDER);
				spAddFromCalender.put("ILK_TARIH", inBag.get("ILK_TARIH").toString());
				spAddFromCalender.put("SON_TARIH", inBag.get("SON_TARIH").toString());
				spAddFromCalender.put("ISLEM_TIPI", inBag.get("ISLEM_TIPI").toString());
				spAddFromCalender.put("LOAD", inBag.get("LOAD").toString());
				spAddFromCalender.put("MBR_OID", ciQueryMbridOid);
				ServiceExecuter.execute(spAddFromCalender);
				// Ilk Giris durumunda eklenmemis kayıtlar
				// Settlement_calendarDanEklenir
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_AS30_GET_RB_REPO_TEXT)
	 public static CSBag getRpRepoText(CSBag inBag) throws CSException {
		
		inBag.put("RB_REPO_TEXT", CacheUtil.getGeneralParamByKeyCode("AS30_RB_REPO_TEXT", "Pay ve Menkul Kıymet Tercihli Repo").getKeyValue());
		
		return inBag;
	}
}
