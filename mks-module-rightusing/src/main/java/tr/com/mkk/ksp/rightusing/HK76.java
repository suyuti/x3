package tr.com.mkk.ksp.rightusing;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuJointInfo;

@Component(name = MksComponent.RightUsing)
public class HK76 implements KSPConstants {
	@MksService(serviceName = MksServiceEnum.HK76_NEW_JOINT_INFO)
	public SP newJointInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;

		try {
			String userCode = spIn.getAsString("SENDER");
			String userType = RightUsingUtil.getDefinedUser(userCode).getAsString("USER_TYPE");
			String mbrId = spIn.getAsString("MBR_ID");
			String accNo = spIn.getAsString("ACC_NO");
			String addDefCode = spIn.getAsString("ADD_DEF_CODE");
			String refNo = spIn.getAsString("REF_NO");
			String subAccCode = spIn.getAsString("SUB_ACC_CODE");

			/**
			 * Yetki kontrolü yapılır. Hata Kodu : MY04
			 */
			RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spIn.getAsString("SENDER_MEMBER"), HAK_KULLANIM,
					RightUsingConstants.PURPOSE_HK76_NEW_JOINT_INFO);

			/**
			 * Hesap Geçerlilik kontrolü yapılır.
			 */
			String accOid = null;
			if (StringUtils.isNotBlank(accNo))
				accOid = RightUsingUtil.validateAccount(userType, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK76_NEW_JOINT_INFO, mbrId, accNo,
						SENDER);

			/**
			 * Üye Geçerlilik kontrolü yapılır.
			 */
			String mbrIdOid = RightUsingUtil.validateMember(userType, mbrId, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK76_NEW_JOINT_INFO, MICS_XIST,
					SENDER);

			/**
			 * Ek tanım geçerlilik kontrolü yapılır.
			 */
			String addDefOid = null;
			if (StringUtils.isNotBlank(addDefCode))
				addDefOid = RightUsingUtil.validateAddDefCode(userType, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK76_NEW_JOINT_INFO, addDefCode,
						SENDER, mbrIdOid);

			/**
			 * Hesap sınıfı 1,2 ya da 6 olmalıdır. Hata Kodu : HK143
			 */
			if (StringUtils.isNotBlank(accNo)) {
				SP accSP = RightUsingUtil.getAccount(accOid);
				if (!(StringUtils.equals(YTRMC_SKLM_HSB, accSP.getAsString("ACC_CLASS"))
						|| StringUtils.equals(PRTFY_YTRMC_SKLM_HSB, accSP.getAsString("ACC_CLASS"))
						|| StringUtils.equals(IHRACCI_ORTAK_HESABI, accSP.getAsString("ACC_CLASS"))))
					throw new KSPException(ErrorConstants.HK143_errorCode, "Hesap sınıfı 1,2 ya da 6 olmalıdır.");
			}

			/**
			 * Sermaye Azaltım Ortak Bilgisi tablosunda aynı hak kullanım
			 * referansı için giriş veya onay durumunda kaydı olmamalıdır.
			 * HataKodu : HK144
			 */
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select jointInfo from RuJointInfo jointInfo " +
					"where jointInfo.ruInfo.refNo =:refNo and jointInfo.opStat in (:opStat1,:opStat2)");

			query.setParameter("refNo", refNo);
			query.setParameter("opStat1", RightUsingConstants.GIRIS);
			query.setParameter("opStat2", RightUsingConstants.ONAY);

			if (query.list().size() > 0)
				throw new KSPException(ErrorConstants.HK144_errorCode,
						"Sermaye Azaltım Ortak Bilgisi tablosunda aynı hak kullanım referansı için giriş veya onay durumunda kayıt olmamalıdır.");

			/**
			 * Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih, T+2
			 * gününden(hak kullanım işlem tarihi) küçük olmalı ve OK, IP
			 * durumunda olmamalıdır. Hata Kodu : HK145
			 */
			query = session.createQuery("select ruInfo from RightUsingInfo ruInfo, RuInfoCapDecrease capDec " +
					"where ruInfo.objid = capDec.ruRefOid " +
					"and ruInfo.opStat not in (:opStat1, :opStat2) " +
					"and ruInfo.transDate>to_date(:today, 'YYYYMMDD')" +
					"and ruInfo.refNo=:refNo");
			query.setParameter("opStat1", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			query.setParameter("opStat2", RightUsingConstants.IPTAL);
			query.setParameter("today", new MKKDateTime(true).toDateString());
			query.setParameter("refNo", refNo);

			if (!(query.list().size() > 0))
				throw new KSPException(ErrorConstants.HK145_errorCode,
						"Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih, T+2 gününden(hak kullanım işlem tarihi) küçük olmalı ve OK, IP durumunda olmamalıdır.");

			StringBuilder queryRunInfo = new StringBuilder(
					"select rightUsingInfo from RightUsingInfo rightUsingInfo where rightUsingInfo.refNo=:refNo ");
			Query result = session.createQuery(queryRunInfo.toString());
			result.setParameter("refNo", refNo);
			RightUsingInfo ruInfo = (RightUsingInfo) result.list().get(0);

			RuJointInfo jointInfo = new RuJointInfo();
			jointInfo.setAccIdOid(accOid);
			jointInfo.setAddDefCodeOid(addDefOid);
			jointInfo.setEntryMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			jointInfo.setMbrIdOid(mbrIdOid);
			jointInfo.setOpStat(RightUsingConstants.GIRIS);
			jointInfo.setRuInfo(ruInfo);
			jointInfo.setSubAccOid(RightUsingUtil.getSubAccountFromCode(subAccCode));
			session.save(jointInfo);
			session.flush();

			SP akMbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			spIn.put("AK_MBR_TITLE", akMbrSP.getAsString("MBR_TITLE"));

			SP issuerMbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			spIn.put("ISSUER_MBR_ID", issuerMbrSP.getAsString("MBR_ID"));
			spIn.put("ISSUER_MBR_TITLE", issuerMbrSP.getAsString("MBR_TITLE"));

			spIn.put("ISIN", RightUsingUtil.getIsinFromIsinMicOid(ruInfo.getIsinMicOid()));

			RightUsingUtil.makeNotification(
					spIn, ErrorConstants._0000_errorCode,
					spIn.getAsString("ORDER_INDEX"),
					spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"),
					spIn.getAsString("PURPOSE"),
					KSPConstants.HAK_KULLANIM, "", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}