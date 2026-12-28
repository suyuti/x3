package tr.com.mkk.ksp.trade;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.trade.internal.TradeUtil;
import tr.com.mkk.ksp.trade.orm.MbrSettlementConfirm;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class AS30 implements KSPConstants {
	/**
	 * SAVE OR UPDATE AS30_NEW_SETTLEMENT_CONFIRM Gelen kayit varsa gunlernir yoksa yaratilir
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS30_NEW_SETTLEMENT_CONFIRM)
	public SP process_newMbrSettlementConfirm(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			MbrSettlementConfirm mbrSettlementConfirm = null;

			if (spin.existsKey("OBJID"))
				mbrSettlementConfirm = session.get(MbrSettlementConfirm.class, spin.getAsString("OBJID"));
			else
				mbrSettlementConfirm = new MbrSettlementConfirm();
			if (spin.existsKey("SETTLEMENT_DATE"))
				if (spin.getAsString("SETTLEMENT_DATE").length() > 0)
					mbrSettlementConfirm.setSettlementDate(spin.getAsString("SETTLEMENT_DATE"));
			if (spin.existsKey("CI_MBR_ID_OID"))
				mbrSettlementConfirm.setCiMbrIdOid(spin.getAsString("CI_MBR_ID_OID"));
			if (spin.existsKey("OP_STAT"))
				mbrSettlementConfirm.setOpStat(spin.getAsString("OP_STAT"));
			if (spin.existsKey("NEW_DATE"))
				if (spin.getAsString("NEW_DATE").length() > 0)
					mbrSettlementConfirm.setNewDate(spin.getAsString("NEW_DATE"));
			if (spin.existsKey("APPROVE_MBR_USER_ID_OID"))
				mbrSettlementConfirm.setApproveMbrUserCodeOid(spin.getAsString("APPROVE_MBR_USER_ID_OID"));
			if (spin.existsKey("APPROVE_DATE"))
				if (spin.getAsString("APPROVE_DATE").length() > 0)
					mbrSettlementConfirm.setApproveDate(spin.getAsString("APPROVE_DATE"));
			if (spin.existsKey("MSG_ID_OID"))
				mbrSettlementConfirm.setCancelMsgIdOid(spin.getAsString("MSG_ID_OID"));
			if (spin.existsKey("XMARKET_CODE_OID"))
				mbrSettlementConfirm.setXmarketCodeOid(spin.getAsString("XMARKET_CODE_OID"));
			
			session.saveOrUpdate(mbrSettlementConfirm);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Ilgili üye"nin takas tarihi için YBALC, YBSAC,IHTHA,IHTHB,BTALC,BTSAC,IHTBA,IHTBB,TBRCK ve TBBRK olan talimatlari güncellenir. AS30_UPDATE_INSTRUCTIONS_STATUS
	 * 
	 * @param ciMbrIdOid
	 * @param settlementDate
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS30_UPDATE_INSTRUCTIONS_STATUS)
	public SP process_updateInstructions(SP spin) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		String ybalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ybsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ihthaOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.AK_ISLEMCI_SAKLAMACI_ALACAKLI).getAsString("MKK_INST_CODE_OID");
		String ihthbOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getAsString("MKK_INST_CODE_OID");

		String btalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String btsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ihtbaOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_AK_ISLEMCI_SAKLAMACI_ALACAKLI).getAsString("MKK_INST_CODE_OID");
		String ihtbbOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getAsString("MKK_INST_CODE_OID");

		String tbrckOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.ARACI_KURUM_TAKAS_BANKA_BORCLU).getAsString("MKK_INST_CODE_OID");
		String tbbrkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.BRUT_ARACI_KURUM_TAKASBANK_BORCLU).getAsString("MKK_INST_CODE_OID");

		String rpalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.REPO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String rpsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String trbrkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.REPO_ARACI_KURUM_TAKASBANK_BORCLU).getAsString("MKK_INST_CODE_OID");
		
		String mrsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.MKTR_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String mralcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.MKTR_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String osbbkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String osbtkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI_OTHNC).getAsString("MKK_INST_CODE_OID");
		
		//SKP
		String tpsacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String tpalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SKP_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ttpbkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SUKUK_BORC_KAPAMA_TALIMATI).getAsString("MKK_INST_CODE_OID");
		
		//SKO
		String tksacOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String tkalcOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SKO_YATIRIMCI_ALACAK_AKTARIM_TALIMATI).getAsString("MKK_INST_CODE_OID");
		String ttobkOid = TradeUtil.call_MKK_INST_FIND_INST_CODE(KSPConstants.SUKUK_OZEL_SEKTOR_BORC_KAPAMA_TALIMATI).getAsString("MKK_INST_CODE_OID");

		try {
			session = HibernateUtil.getSession();

			String sSql = " update Instruction instruction set instruction.instStat = :instStat, instruction.relatedMessageIdOid = :relatedMessageIdOid, instruction.processPackageOid = null where "
					+ " instruction.vlEndDate = TO_DATE(:SettlementDate,'YYYYMMDD') ";
			if (spin.get("XMARKET_CODE").toString().equals(KSPConstants.HISSE_SENEDI_PIYASASI)) {
				sSql += " and ((instruction.instCodeOid  in (:ybalcOid, :ybsacOid, :ihthaOid, :ihthbOid, "
						+ " :btalcOid, :btsacOid,  :ihtbaOid, :ihtbbOid )"
						+ " and instruction.instStat =:Go ) "
						+ " OR (instruction.instCodeOid in (:tbrckOid, :tbbrkOid) "
						+ " and instruction.instStat =:Bb ))";
			}
			else {
				sSql += " and ((instruction.instCodeOid  in ( :rpalcOid, :rpsacOid, :mrsacOid, :mralcOid, :tpsacOid, :tpalcOid, :tksacOid, :tkalcOid)"
						+ " and instruction.instStat =:Go ) "
						+ " OR (instruction.instCodeOid in (:trbrkOid, :osbbkOid, :osbtkOid, :ttpbkOid, :ttobkOid) "
						+ " and instruction.instStat =:Bb ))";
			}

			sSql += " and (instruction.memberByFromMbrIdOid in ( "

					+ " SELECT distinct ciPool.ciMember.objid from MbrSettlementConfirm mbrSettlementComfirm, Member mbr, CiPool ciPool "
					+ " WHERE mbrSettlementComfirm.settlementDate = TO_DATE(:SettlementDate,'YYYYMMDD')"
					+ " and mbr.objid = mbrSettlementComfirm.ciMbrIdOid "
					+ " and mbrSettlementComfirm.opStat='O'"
					+ " and mbr.mbrOpStat= :pNormal"
					+ " and ciPool.iiMember.objid = mbr.objid )  or instruction.memberByFromMbrIdOid = :ciMbrIdOid )";

			Query<?> query = session.createQuery(sSql);

			query.setParameter("instStat", KSPConstants.BEKLEYEN);
			query.setParameter("relatedMessageIdOid", spin.getAsString("MSG_ID_OID"));
			query.setParameter("pNormal", KSPConstants.mbrProcessStatus_Normal);
			query.setParameter("SettlementDate", spin.getAsString("SETTLEMENT_DATE"));
			query.setParameter("Go", KSPConstants.ON_GIRIS);
			query.setParameter("Bb", KSPConstants.BAKIYE_BEKLEYEN);
			query.setParameter("ciMbrIdOid", spin.get("CI_MBR_ID_OID").toString());
			if (spin.get("XMARKET_CODE").toString().equals(KSPConstants.HISSE_SENEDI_PIYASASI)) {
				query.setParameter("ybalcOid", ybalcOid);
				query.setParameter("ybsacOid", ybsacOid);
				query.setParameter("ihthaOid", ihthaOid);
				query.setParameter("ihthbOid", ihthbOid);
				query.setParameter("btalcOid", btalcOid);
				query.setParameter("btsacOid", btsacOid);
				query.setParameter("ihtbaOid", ihtbaOid);
				query.setParameter("ihtbbOid", ihtbbOid);
				query.setParameter("tbrckOid", tbrckOid);
				query.setParameter("tbbrkOid", tbbrkOid);
			}
			else {
				query.setParameter("rpalcOid", rpalcOid);
				query.setParameter("rpsacOid", rpsacOid);
				query.setParameter("trbrkOid", trbrkOid);
				query.setParameter("mrsacOid", mrsacOid);
				query.setParameter("mralcOid", mralcOid);
				query.setParameter("osbbkOid", osbbkOid);
				query.setParameter("osbtkOid", osbtkOid);
				query.setParameter("tpsacOid", tpsacOid);
				query.setParameter("tpalcOid", tpalcOid);
				query.setParameter("ttpbkOid", ttpbkOid);
				query.setParameter("tksacOid", tksacOid);
				query.setParameter("tkalcOid", tkalcOid);
				query.setParameter("ttobkOid", ttobkOid);
			}

			int result = 0;
			result = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "AS30 update success. Total: " + result + " message_oid: " + spin.getAsString("MSG_ID_OID"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/*
	 * AS_AS30_ADD_MBR_SETT_CONFIRM_FROM_CALENDER İlgili takas tarihlerinde kayıtlar yoksa bunlar Mbr_settelemetn_Confirm tablosuna eklenir. Giriş yapılmamış kayıtlar Settlement_Calender tablsounda
	 * alınır. Durumu Giriş olan takas tarihindeki mbr_settlement_confirm kayıtlarını getirir.
	 * 
	 * @param spin
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_AS30_ADD_MBR_SETT_CONFIRM_FROM_CALENDER)
	public SP addFromSettlementCalenders(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sSql = "";
			String xmarketCodeOid = "";
			BigDecimal load = new BigDecimal(spin.getAsString("LOAD"));
			String islemTipi = spin.get("ISLEM_TIPI").toString();

			sSql = " SELECT mbrSettlementComfirm.settlementDate from MbrSettlementConfirm mbrSettlementComfirm, Xmarket xmarket " +
					" WHERE xmarket.objid = mbrSettlementComfirm.xmarketCodeOid " +
					" and TO_CHAR(mbrSettlementComfirm.settlementDate,'YYYYMMDD') >= :ilkTarih" +
					" and TO_CHAR(mbrSettlementComfirm.settlementDate,'YYYYMMDD') <= :sonTarih " +
					" and mbrSettlementComfirm.ciMbrIdOid like :ciMbrIdOid " +
					" and xmarket.xmarketCode=:xmarketCode";

			Query<?> query = session.createQuery(sSql);
			query.setParameter("ilkTarih", spin.get("ILK_TARIH").toString());
			query.setParameter("sonTarih", spin.get("SON_TARIH").toString());
			query.setParameter("ciMbrIdOid", spin.get("MBR_OID").toString() + "%");
			query.setParameter("xmarketCode", islemTipi);
			List lstMbrSettlementConfirmDates = query.list();

			sSql = " Select calendar.settlementDate from SettlementCalender calendar "
					+ " where TO_CHAR(calendar.settlementDate,'YYYYMMDD') >= :ilkTarih "
					+ " AND TO_CHAR(calendar.settlementDate,'YYYYMMDD') <= :sonTarih "
					+ " AND calendar.marketOid =:marketOid ";
			query = session.createQuery(sSql);
			xmarketCodeOid = TradeUtil.getXMarketOid(islemTipi);
			query.setParameter("marketOid", xmarketCodeOid);
			query.setParameter("ilkTarih", spin.get("ILK_TARIH").toString());
			query.setParameter("sonTarih", spin.get("SON_TARIH").toString());

			List lstSettlementCalenderDates = query.list();
			
			String settlementDate;
			String today = new MKKDateTime(true).toDateString();
			for (int nCalendarCounter = 0; nCalendarCounter < lstSettlementCalenderDates.size(); nCalendarCounter++) {
				if (!lstMbrSettlementConfirmDates.contains(lstSettlementCalenderDates.toArray()[nCalendarCounter])) {
					// Eger MbrSettlementConfirm, Calendar"daki kaydi
					// icermiyorsa eklenir.
					settlementDate = lstSettlementCalenderDates.toArray()[nCalendarCounter].toString();
					if(load.compareTo(new BigDecimal(0)) == 1 && StringUtils.equals(settlementDate, today) && islemTipi.equals(KSPConstants.HISSE_SENEDI_PIYASASI))
						throw new KSPException(ErrorConstants.AS040_errorCode, "Pay Senedi İşlemleri seçildiyse Takas Tarihi Güncel Tarih olamaz.");
					SP spNewMbrSettlementConfirm = new SP();
					spNewMbrSettlementConfirm.setServiceName(MksServiceEnum.AS30_NEW_SETTLEMENT_CONFIRM);
					spNewMbrSettlementConfirm.put("SETTLEMENT_DATE", settlementDate);
					spNewMbrSettlementConfirm.put("CI_MBR_ID_OID", spin.get("MBR_OID").toString());
					spNewMbrSettlementConfirm.put("OP_STAT", "G");
					spNewMbrSettlementConfirm.put("NEW_DATE", new MKKDateTime(true).toDateString());
					spNewMbrSettlementConfirm.put("XMARKET_CODE_OID", xmarketCodeOid);
					ServiceExecuter.execute(spNewMbrSettlementConfirm);
				}
				else {
					if (load.compareTo(new BigDecimal(0)) == 1) {
						throw new KSPException(ErrorConstants.AS013_errorCode,
								"İlgili takas tarihlerine göre kayıt olmadığı için veya daha önceden oluşturulduğu için eklenememiştir.");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}