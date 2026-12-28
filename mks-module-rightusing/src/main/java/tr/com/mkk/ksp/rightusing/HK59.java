package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DivDistinctionReqInvs;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;

@Component(name = MksComponent.RightUsing)
public class HK59 implements ErrorConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_APPROVE)
	public SP approveDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_APPROVE);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");
			String refNo = spIn.getAsString("REF_NO");
			BigDecimal balance = spIn.get("BALANCE").toBigDecimal();

			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());
			RightUsingInfo ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);
			RuInfoDivident ruInfoDiv = RightUsingUtil.getRUInfoDividentByRuRefOid(ruInfo.getObjid());

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu IG olmalıdır.
			 * "HK54"
			 */
			if (!RightUsingConstants.ILK_GIRIS.equals(rUser.getOpStat()))
				throw new KSPException(HK54_errorCode, "");

			/**
			 * Fark talep edilen temettü kaydı ile aynı Hak Kullanım Ref No,
			 * Hesap, Alt Hesap bilgilerini içeren ve Temettü tipi = Temettü
			 * Fark (RU_TYPE= 17) olan kayıtların toplam tutarı ile yeni talepte
			 * iletilen fark adedi toplamı Bakiye*(Brüt oran-Net Oran)/100 den
			 * büyük olamaz. Hata kodu = “HK61”
			 */

			BigDecimal totalDistinction = new BigDecimal(0);
			Query<?> query = session.createQuery(" select ru.ruBalance from RightUsers ru, DivDistinctionReqInvs divDistReq " +
					"where ru.objid=divDistReq.distSecRightUsersOid " +
					"and divDistReq.netSecRightUsersOid =:ruObjid " +
					"and (divDistReq.opStat !=:opStat1 and divDistReq.opStat !=:opStat2 ) " +
					"and divDistReq.apFlag =:aktif");

			query.setParameter("ruObjid", divDistReq.getNetSecRightUsersOid());
			query.setParameter("opStat1", RightUsingConstants.IPTAL);
			query.setParameter("opStat2", RightUsingConstants.KABUL_IPTAL);
			query.setParameter("aktif", RightUsingConstants.AKTIF);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				totalDistinction = totalDistinction.add(new BigDecimal(list.get(i).toString()));
			}

			// totalDistinction = totalDistinction.add(divDistAmount);
			if (totalDistinction.compareTo(balance.multiply(ruInfoDiv.getDividentBrutRatio().subtract(ruInfoDiv.getDividentRatio()))
					.divide(new BigDecimal(100), 2, BigDecimal.ROUND_HALF_UP)) > 0)
				throw new KSPException(HK61_errorCode, "");

			rUser.setOpStat(RightUsingConstants.GIRIS_ONAY);
			session.update(rUser);

			divDistReq.setApFlag(RightUsingConstants.PASIF);
			session.update(divDistReq);

			DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
			newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
			newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
			newDivDistReq.setRequestReason(divDistReq.getRequestReason());
			newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
			newDivDistReq.setAddress(divDistReq.getAddress());
			newDivDistReq.setCountryCodeOid(divDistReq.getCountryCodeOid());
			newDivDistReq.setPermAgentTitle(divDistReq.getPermAgentTitle());
			newDivDistReq.setTaxDept(divDistReq.getTaxDept());
			newDivDistReq.setTaxNo(divDistReq.getTaxNo());
			newDivDistReq.setTitle(divDistReq.getTitle());
			newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
			newDivDistReq.setStopageRatio(divDistReq.getStopageRatio());
			newDivDistReq.setOpStat(RightUsingConstants.ONAY);
			newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
			session.save(newDivDistReq);

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_APPROVE, KSPConstants.HAK_KULLANIM, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_UPDATE)
	public SP updateDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_UPDATE);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");
			BigDecimal divDistAmount = spIn.get("DIV_DIST_AMOUNT").toBigDecimal();
			BigDecimal balance = spIn.get("BALANCE").toBigDecimal();

			String address = spIn.getAsString("ADDRESS");
			String taxDept = spIn.getAsString("TAX_DEPT");
			String taxNo = spIn.getAsString("TAX_NO");
			String country = spIn.getAsString("COUNTRY");
			String permAgentTitle = spIn.getAsString("PERM_AGENT_TITLE");
			String stopageRatio = spIn.getAsString("STOPAGE_RATIO");

			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());
			RuInfoDivident ruInfoDiv = RightUsingUtil.getRUInfoDividentByRuRefOid(rUser.getRuRefOid());
			String requestReason = divDistReq.getRequestReason();

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu IG olmalıdır.
			 * "HK54"
			 */

			if (!RightUsingConstants.ILK_GIRIS.equals(rUser.getOpStat()))
				throw new KSPException(HK54_errorCode, "");

			/**
			 * Fark talep edilen temettü kaydı ile aynı Hak Kullanım Ref No,
			 * Hesap, Alt Hesap bilgilerini içeren ve Temettü tipi = Temettü
			 * Fark (RU_TYPE= 17) olan kayıtların toplam tutarı ile yeni talepte
			 * iletilen fark adedi toplamı Bakiye*(Brüt oran-Net Oran)/100 den
			 * büyük olamaz. Hata kodu = “HK61”
			 */

			BigDecimal totalDistinction = new BigDecimal(0);
			Query<?> query = session.createQuery(" select ru.ruBalance from RightUsers ru, DivDistinctionReqInvs divDistReq " +
					"where ru.objid=divDistReq.distSecRightUsersOid " +
					"and divDistReq.netSecRightUsersOid =:ruObjid " +
					"and (divDistReq.opStat !=:opStat1 and divDistReq.opStat !=:opStat2 ) " +
					"and divDistReq.apFlag =:aktif");

			query.setParameter("ruObjid", divDistReq.getNetSecRightUsersOid());
			query.setParameter("opStat1", RightUsingConstants.IPTAL);
			query.setParameter("opStat2", RightUsingConstants.KABUL_IPTAL);
			query.setParameter("aktif", RightUsingConstants.AKTIF);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				totalDistinction = totalDistinction.add(new BigDecimal(list.get(i).toString()));
			}
			// Update edilmek istenen kaydın tutarı da toplandığı için onu
			// çıkarıyoruz.
			totalDistinction = totalDistinction.subtract(rUser.getRuBalance());
			// Güncellenen kaydın amount bilgisini ekliyoruz.
			totalDistinction = totalDistinction.add(divDistAmount);
			if (totalDistinction.compareTo(balance.multiply(ruInfoDiv.getDividentBrutRatio().subtract(ruInfoDiv.getDividentRatio()))
					.divide(new BigDecimal(100), 2, BigDecimal.ROUND_HALF_UP)) > 0)
				throw new KSPException(HK61_errorCode, "");

			if ((RightUsingConstants.BRUT_TEMETTU_TALEBININ_ILETILMEMIS_OLMASI.equals(requestReason)
					|| RightUsingConstants.YATIRIMCIYA_AIT_KIMLIK_TIPININ_TUZEL_OLMAMASI.equals(requestReason))
					&& ("".equals(taxDept) || "".equals(address)))
				throw new KSPException(HK64_errorCode, "");

			if (RightUsingConstants.HESABIN_MUSTEREK_OLMASI.equals(requestReason)
					&& ("".equals(taxDept) || "".equals(address)))
				throw new KSPException(HK65_errorCode, "");

			if (RightUsingConstants.YABANCI_DAR_MUKELLEF_FONA_IKTISAP_EDILMIS_KIYMETLER.equals(requestReason)
					&& ("".equals(taxNo) || "".equals(taxDept) || "".equals(permAgentTitle) || "".equals(country) || "".equals(address)))
				throw new KSPException(HK66_errorCode, "");

			if (RightUsingConstants.CIFTE_VERGIYI_ONLEME_ANLASMASI.equals(requestReason)
					&& ("".equals(taxNo) || "".equals(taxDept) || "".equals(country) || "".equals(stopageRatio) || "".equals(address)))
				throw new KSPException(HK67_errorCode, "");

			if (divDistAmount.compareTo(new BigDecimal(0)) == 0)
				throw new KSPException(HK81_errorCode, "HK81");

			if (!"".equals(taxNo) && taxNo.length() != 10 && taxNo.length() != 11)
				throw new KSPException(HK87_errorCode, "HK87");

			if (rUser.getRuBalance().compareTo(divDistAmount) != 0) {
				rUser.setRuBalance(divDistAmount);
				session.update(rUser);
			}
			String countryCodeOid = "";
			if (!"".equals(country)) {
				SP countrySP = new SP();
				countrySP.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_OID);
				countrySP.put("COUNTRY_CODE", country);
				countrySP = ServiceExecuter.execute(countrySP);
				countryCodeOid = countrySP.getAsString("COUNTRY_OID");
			}

			// Yatırımcı bilgilerinde değişiklik yapılıp yapılmadığı kontrol
			// edilir
			if ((null != divDistReq.getCountryCodeOid() && !divDistReq.getCountryCodeOid().equals(countryCodeOid)) ||
					(null != divDistReq.getPermAgentTitle() && !divDistReq.getPermAgentTitle().equals(permAgentTitle)) ||
					(null != divDistReq.getRequestReason() && !divDistReq.getRequestReason().equals(requestReason)) ||
					(null != divDistReq.getStopageRatio() && !divDistReq.getStopageRatio().toString().equals(stopageRatio)) ||
					(null != divDistReq.getTaxDept() && !divDistReq.getTaxDept().equals(taxDept)) ||
					(null != divDistReq.getTaxNo() && !divDistReq.getTaxNo().equals(taxNo))) {

				divDistReq.setApFlag(RightUsingConstants.PASIF);
				session.update(divDistReq);

				DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
				newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
				newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
				newDivDistReq.setRequestReason(divDistReq.getRequestReason());
				newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
				newDivDistReq.setAddress(address);
				newDivDistReq.setCountryCodeOid(country);
				newDivDistReq.setPermAgentTitle(permAgentTitle);
				newDivDistReq.setTaxDept(taxDept);
				newDivDistReq.setTaxNo(taxNo);
				newDivDistReq.setTitle(divDistReq.getTitle());
				newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
				if (!"".equals(stopageRatio))
					newDivDistReq.setStopageRatio(new BigDecimal(stopageRatio));
				if (!"".equals(country))
					newDivDistReq.setCountryCodeOid(countryCodeOid);
				newDivDistReq.setOpStat(RightUsingConstants.GIRIS);
				newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
				session.save(newDivDistReq);

				session.flush();
			}

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_NEW_DISTINCTION_REQUEST, KSPConstants.HAK_KULLANIM, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.HK59_DIV_DISTINCTION_REQUEST_CANCEL)
	public SP cancelDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CANCEL);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		try {
			Session session = HibernateUtil.getSession();
			String divDistReqOid = spIn.getAsString("DIV_DIST_REQ_OBJID");

			DivDistinctionReqInvs divDistReq = session.get(DivDistinctionReqInvs.class, divDistReqOid);
			RightUsers rUser = session.get(RightUsers.class, divDistReq.getDistSecRightUsersOid());

			/**
			 * Hak Kullanım Sahipleri listesinde kaydın durumu IG, GO, KG ya da
			 * GR olmalıdır. "HK68"
			 */
			String opStat = rUser.getOpStat();
			if (!(RightUsingConstants.ILK_GIRIS.equals(opStat) || RightUsingConstants.GIRIS_ONAY.equals(opStat) ||
					RightUsingConstants.KABUL_GIRIS.equals(opStat) || RightUsingConstants.GIRIS.equals(opStat)))
				throw new KSPException(HK68_errorCode, "");

			rUser.setOpStat(RightUsingConstants.IPTAL);
			session.update(rUser);

			divDistReq.setApFlag(RightUsingConstants.PASIF);
			session.update(divDistReq);

			DivDistinctionReqInvs newDivDistReq = new DivDistinctionReqInvs();
			newDivDistReq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			newDivDistReq.setDistSecRightUsersOid(divDistReq.getDistSecRightUsersOid());
			newDivDistReq.setNetSecRightUsersOid(divDistReq.getNetSecRightUsersOid());
			newDivDistReq.setRequestReason(divDistReq.getRequestReason());
			newDivDistReq.setRegistryNo(divDistReq.getRegistryNo());
			newDivDistReq.setAddress(divDistReq.getAddress());
			newDivDistReq.setCountryCodeOid(divDistReq.getCountryCodeOid());
			newDivDistReq.setPermAgentTitle(divDistReq.getPermAgentTitle());
			newDivDistReq.setTaxDept(divDistReq.getTaxDept());
			newDivDistReq.setTaxNo(divDistReq.getTaxNo());
			newDivDistReq.setTitle(divDistReq.getTitle());
			newDivDistReq.setReasonExplanation(divDistReq.getReasonExplanation());
			newDivDistReq.setStopageRatio(divDistReq.getStopageRatio());
			newDivDistReq.setOpStat(RightUsingConstants.IPTAL);
			newDivDistReq.setApFlag(RightUsingConstants.AKTIF);
			session.save(newDivDistReq);

			session.flush();
			SP spnotif = RightUsingUtil.prepareDivDistReqNotification(divDistReqOid, spIn.getAsString("MESSAGE_ID"));
			spIn.putAll(spnotif);
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CANCEL, KSPConstants.HAK_KULLANIM, "", false);
			/**
			 * İptal edilen Kaydın Durumu GR ise ek olarak iptal bildirimi
			 * yapılır.
			 */
			if (opStat.equals(RightUsingConstants.GIRIS)) {
				spIn.remove("MSG_FUNCTION_OID");
				RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
						spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_DISTINCTION_REQUEST_CANCEL_NOTIFICATION,
						KSPConstants.HAK_KULLANIM, "", false);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static void default_validator(SP inSp) throws KSPException {
	}

}