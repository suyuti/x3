package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.EarlyRedemptionRequest;
import tr.com.mkk.ksp.securities.orm.Isin;

@Component(name = MksComponent.Redemption)
public class IK42 {

	/**
	 * Service Type : MKS service Service Name: DIBS_ITFA_IK42_GET_DATA
	 * 
	 * @throws KSPException
	 * @input SP {ISIN, ISLEM_TIPI, ISLEM_TURU}
	 * @outPut SP {TABLE(UYEKODU,HESAP,ISIN...)}
	 * @throws CSException Desc :
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK42_GET_DATA)
	public SP getData(SP spin) throws KSPException {
		int rowCount = 0;
		try {
			String islemTipi = RedemptionConstants.ISLEM_TIPI_TALEP_GIRIS;
			String isin = spin.get("ISIN").toString();
			String opStat = spin.get("OP_STAT").toString();
			String isinMicOid = RedemptionUtil.getIsinMicOid(isin, "XIST");
			if (spin.existsKey("ITBK_BALANCE")) {
				spin.put("ITBK_BALANCE", RedemptionUtil.getSumSubAccountBalance("ITBK", isinMicOid));
				return spin;
			}

			Session session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select early from EarlyRedemptionRequest as early");
			sqlStr.append(" where early.isinMicOid=:isinMicOid and early.apFlag='A'");
			sqlStr.append("   and early.opType=:islemTipi and early.opStat=:opStat");

			Query<EarlyRedemptionRequest> query = session.createQuery(sqlStr.toString());
			query.setParameter("opStat", opStat);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("islemTipi", islemTipi);
			List<EarlyRedemptionRequest> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				EarlyRedemptionRequest err = list.get(i);
				Member member = session.get(Member.class, err.getMbrIdOid());
				Account account = session.get(Account.class, err.getAccIdOid());
				spin.put("TABLE", i, "UYEKODU", member.getMbrId());
				spin.put("TABLE", i, "HESAP", RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(account.getObjid()).get("ACC_NO").toString());
				spin.put("TABLE", i, "HESAP_OBJID", account.getObjid());
				spin.put("TABLE", i, "ISIN_MIC_OID", isinMicOid);
				spin.put("TABLE", i, "ISIN", isin);
				spin.put("TABLE", i, "EKTANIM", RedemptionUtil.getAddDefCode(err.getAddDefCodeOid()));
				spin.put("TABLE", i, "AMOUNT", err.getAmount());
				spin.put("TABLE", i, "ACIKLAMA", err.getExplanation());// ?
				spin.put("TABLE", i, "ERR_OBJID", err.getObjid());// ?
				spin.put("TABLE", i, "REF_KEY", err.getRefKey());
				rowCount = i + 1;
			}

			spin.put("ROW_COUNT", rowCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Service Type : MKS service Service Name: DIBS_ITFA_IK42_PROCESS
	 * 
	 * @throws KSPException
	 * @input SP {ISIN, ISLEM_TIPI, ISLEM_TURU}
	 * @outPut SP {TABLE(UYEKODU,HESAP,ISIN)}
	 * @throws CSException Desc :
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK42_PROCESS)
	public SP process(SP spin) throws KSPException {
		Session session = null;
		String isinMicOid = spin.get("ISIN_MIC_OID").toString();
		BigDecimal talepAdedi = "".equals(spin.get("TALEP_ADEDI").toString()) ? new BigDecimal(0) : new BigDecimal(spin.get("TALEP_ADEDI").toString());
		String errObjid = spin.get("ERR_OBJID").toString();
		String refKey = spin.getAsString("REF_KEY");
		String senderUser = spin.get("SENDER_USER").toString();
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String senderUserOid = RedemptionUtil.getDefinedUser(senderUser).getAsString("USER_OID");
		String erkenOdemeTarihiS = spin.get("ERKEN_ODEME_TARIHI").toString();
		String pageType = spin.get("PAGE_TYPE").toString();
		if (talepAdedi.compareTo(new BigDecimal(0)) == 0)
			throw new KSPException(ErrorConstants.IK44_errorCode, "İşlem adedi girilmiş olmalıdır.");

		try {
			/** Hibernate session'ı açılır. */
			session = HibernateUtil.getSession();

			MKKDateTime erkenOdemeTarihi = new MKKDateTime(erkenOdemeTarihiS);
			MKKDateTime today = new MKKDateTime(true);
			if (!MKKDateTimeUtil.isBeforeDate(today, erkenOdemeTarihi))
				throw new KSPException(ErrorConstants.IK39_errorCode, "Guncel tarih kucuk erkenodeme tarihi olmalidir.");

			String subAcc = KSPConstants.SERBEST;
			if (RedemptionUtil.getSumSubAccountBalance(subAcc, isinMicOid).compareTo(talepAdedi) < 0)
				throw new KSPException(ErrorConstants.IK32_errorCode, "islem adedi bakiyeden buyuk olmamalidir.");

			EarlyRedemptionRequest err = session.get(EarlyRedemptionRequest.class, errObjid);

			if (!RedemptionConstants.OP_STAT_GIRIS_ONAY.equals(err.getOpStat()))
				throw new KSPException(ErrorConstants.IK42_errorCode, "Kabul islemleri icin kaydin durum kodu GO olmalidir.");

			String opStat = "KABUL".equals(pageType) ? RedemptionConstants.OP_STAT_KABUL_GIRIS : RedemptionConstants.OP_STAT_RED_GIRIS;
			err.setApFlag(RedemptionConstants.PASIF);
			session.update(err);

			EarlyRedemptionRequest errNew = (EarlyRedemptionRequest) err.clone();
			errNew.setOpStat(opStat);
			errNew.setApFlag(RedemptionConstants.AKTIF);
			errNew.setMsgIdOid(msgIdOid);
			errNew.setMbrUserOid(senderUserOid);

			Isin x = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
			errNew.setIhMbrIdOid(x.getMbrIdOid());
			errNew.setRefKey(new BigDecimal(refKey));

			session.save(errNew);
			session.flush();

			/** Notification */
			RedemptionUtil.call_NOTIFICATION(spin, "1", RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Service Type : MKS service Service Name: DIBS_ITFA_IK42_PROCESS_ONAY
	 * 
	 * @throws KSPException
	 * @input SP {ISIN, ISLEM_TIPI, ISLEM_TURU}
	 * @outPut SP {TABLE(UYEKODU,HESAP,ISIN)}
	 * @throws CSException Desc : IK42 Onay Ekranindan gelen istekler
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DIBS_ITFA_IK42_PROCESS_ONAY)
	public SP processOnay(SP spin) throws KSPException {
		String isinMicOid = spin.get("ISIN_MIC_OID").toString();
		String hesapOid = spin.get("HESAP_OBJID").toString();
		BigDecimal talepAdedi = "".equals(spin.get("TALEP_ADEDI").toString()) ? new BigDecimal(0) : new BigDecimal(spin.get("TALEP_ADEDI").toString());
		String errObjid = spin.get("ERR_OBJID").toString();
		String refKey = spin.getAsString("REF_KEY");
		String senderUser = spin.get("SENDER_USER").toString();
		String msgIdOid = spin.getAsString("MESSAGE_OID");
		String opStat = spin.getAsString("OP_STAT");
		String senderUserOid = RedemptionUtil.getDefinedUser(senderUser).getAsString("USER_OID");
		String subAccOid = RedemptionUtil.getSubAccountByCode("ITBK").getAsString("subAccOid");
		String serbSubAccOid = RedemptionUtil.getSubAccountByCode("SERB").getAsString("subAccOid");
		String pageType = spin.get("PAGE_TYPE").toString();// Onay butonu- Red butonu ayrimi icin.
		String addDefCode = spin.get("EKTANIM").toString();
		String addDefCodeOid = RedemptionUtil.getAddDefCodeOid(addDefCode);
		String erkenOdemeTarihiS = spin.get("ERKEN_ODEME_TARIHI").toString();

		String islemTipi = RedemptionConstants.ISLEM_TIPI_TALEP_GIRIS;

		if (talepAdedi.compareTo(new BigDecimal(0)) == 0)
			throw new KSPException(ErrorConstants.IK44_errorCode, "İşlem adedi girilmiş olmalıdır.");

		try {
			/** Hibernate session'ı açılır. */
			Session session = HibernateUtil.getSession();

			EarlyRedemptionRequest err = session.get(EarlyRedemptionRequest.class, errObjid);
			/** kabul giris islemleri secilmisse */

			/** Red giris islemleri secilmisse */

			MKKDateTime erkenOdemeTarihi = new MKKDateTime(erkenOdemeTarihiS);
			MKKDateTime today = new MKKDateTime(true);
			if (!MKKDateTimeUtil.isBeforeDate(today, erkenOdemeTarihi))
				throw new KSPException(ErrorConstants.IK39_errorCode, "Guncel tarih kucuk erkenodeme tarihi olmalidir");

			String subAcc = KSPConstants.SERBEST;
			if (RedemptionUtil.getSumSubAccountBalance(subAcc, isinMicOid).compareTo(talepAdedi) < 0)
				throw new KSPException(ErrorConstants.IK32_errorCode, "islem adedi bakiyeden buyuk olmamalidir.");

			/** Onay butonuna basilmissa */
			if ("ONAY".equals(pageType)) {// kabul onay yapiliyorsa
				/** Kaydin durumu pasif olarak guncellenenir. */
				err.setApFlag(RedemptionConstants.PASIF);
				session.update(err);
				/** Ayni bilgilerle yeni kayit atilir. */
				EarlyRedemptionRequest errNew = (EarlyRedemptionRequest) err.clone();
				errNew.setOpStat(opStat);
				errNew.setApFlag(RedemptionConstants.AKTIF);
				errNew.setMsgIdOid(msgIdOid);
				errNew.setMbrUserOid(senderUserOid);

				Isin x = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
				errNew.setIhMbrIdOid(x.getMbrIdOid());
				errNew.setRefKey(new BigDecimal(refKey));

				if (RedemptionConstants.OP_STAT_KABUL_ONAY.equals(opStat)) {// Talep giris veya iptal giris secilmis ise
					if (!RedemptionConstants.OP_STAT_KABUL_GIRIS.equals(err.getOpStat()))
						throw new KSPException(ErrorConstants.IK37_errorCode, "kabul islemleri icin KG durumunda kayit olmalidir.");

					errNew.setOpType(RedemptionConstants.ISLEM_TIPI_TALEP_GIRIS);
					errNew.setSubAccOid(subAccOid);
					session.save(errNew);

					/**
					 * Anlik Erken itfa Blokaj talimati(EITBL) olusturularak kiymetlerin ITBK alt hesabina gecisi saglanir
					 */
					RedemptionUtil.createInstruction((new MKKDateTime(true)).toString(), err.getMbrIdOid(), err.getMbrIdOid(), hesapOid, hesapOid,
					        serbSubAccOid, subAccOid, isinMicOid,
					        addDefCodeOid, talepAdedi, KSPConstants.ANLIK_ERKEN_ITFA_BLOKAJ_TALIMATI, msgIdOid, "", null);
				}

				if (RedemptionConstants.OP_STAT_RED_ONAY.equals(opStat)) {// Red giris secilmisse
					if (!RedemptionConstants.OP_STAT_RED_GIRIS.equals(err.getOpStat()))
						throw new KSPException(ErrorConstants.IK46_errorCode, "kabul islemleri icin RG durumunda kayit olmalidir.");

					errNew.setOpType(islemTipi);
					session.save(errNew);
				}
			}
			else if ("IPTAL".equals(pageType)) {// Kabul Red butonuna basilmissa
				/** Kaydin durumu pasif olarak guncellenir. */
				err.setApFlag(RedemptionConstants.PASIF);
				session.update(err);

				if (RedemptionConstants.OP_STAT_KABUL_ONAY.equals(opStat)) {// talep girisse
					if (!RedemptionConstants.OP_STAT_KABUL_GIRIS.equals(err.getOpStat()))
						throw new KSPException(ErrorConstants.IK37_errorCode, "kabul islemleri icin KG durumunda kayit olmalidir.");
					
					EarlyRedemptionRequest errNew = (EarlyRedemptionRequest) err.clone();
					errNew.setOpType(islemTipi);
					errNew.setOpStat(RedemptionConstants.OP_STAT_KABUL_RED);
					errNew.setApFlag(RedemptionConstants.AKTIF);
					errNew.setMsgIdOid(msgIdOid);
					errNew.setMbrUserOid(senderUserOid);

					Isin isin = RedemptionUtil.getIsinByIsinMicOid(isinMicOid);
					errNew.setIhMbrIdOid(isin.getMbrIdOid());
					session.save(errNew);
				}

				if (RedemptionConstants.OP_STAT_RED_ONAY.equals(opStat)) {// red islemleri ise
					if (!RedemptionConstants.OP_STAT_RED_GIRIS.equals(err.getOpStat()))
						throw new KSPException(ErrorConstants.IK46_errorCode, "kabul islemleri icin RG durumunda kayit olmalidir.");
					
					StringBuilder sqlStr = new StringBuilder();
					sqlStr.append("select err from EarlyRedemptionRequest err where ");
					sqlStr.append(" err.isinMicOid=:isinMicOid and");
					sqlStr.append(" err.opType=:opType and err.opStat in ('GO') and err.apFlag='P' ");
					sqlStr.append(" and err.accIdOid = :accIdOid ");
					sqlStr.append(" and err.amount = :amount ");
					sqlStr.append(" and err.mbrIdOid = :mbrIdOid ");
					sqlStr.append(" and err.addDefCodeOid = :addDefCodeOid ");
					sqlStr.append(" and err.subAccOid = :subAccOid ");

					Query<EarlyRedemptionRequest> query = session.createQuery(sqlStr.toString());
					query.setParameter("isinMicOid", err.getIsinMicOid());
					query.setParameter("accIdOid", err.getAccIdOid());
					query.setParameter("mbrIdOid", err.getMbrIdOid());
					query.setParameter("addDefCodeOid", err.getAddDefCodeOid());
					query.setParameter("subAccOid", err.getSubAccOid());
					query.setParameter("opType", islemTipi);
					query.setParameter("amount", err.getAmount());
					List<EarlyRedemptionRequest> list = query.list();
					if (list.size() > 0) {
						err = list.get(0);
						err.setApFlag(RedemptionConstants.AKTIF);
						session.update(err);
					}
					else {
						throw new KSPException(ErrorConstants.IK47_errorCode, "Sistemde Pasif durumdaki OP_TYPE= TG, OP_STAT= GO kaydi bulunamadi");
					}
				}
			}

			session.flush();

			/** Notification */
			RedemptionUtil.call_NOTIFICATION(spin, "1", RedemptionUtil._0000_errorCode, "İşlem başarıyla tamamlanmıştır.", true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}