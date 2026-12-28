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
public class HK78 implements KSPConstants {
	@MksService(serviceName = MksServiceEnum.HK78_APP_CAN_DEL_JOINT_INFO)
	public SP process(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			String userCode = spIn.getAsString("SENDER");
			String userType = RightUsingUtil.getDefinedUser(userCode).getAsString("USER_TYPE");
			String objid = spIn.getAsString("OBJID");
			String opType = spIn.getAsString("OP_TYPE");
			String accNo = spIn.getAsString("ACC_NO");
			String addDefCode = spIn.getAsString("ADD_DEF_CODE");
			String mbrId = spIn.getAsString("MBR_ID");
			String refNo = spIn.getAsString("REF_NO");
			session = HibernateUtil.getSession();

			StringBuilder queryRunInfo = new StringBuilder(
					"select rightUsingInfo from RightUsingInfo rightUsingInfo where rightUsingInfo.refNo=:refNo ");
			Query result = session.createQuery(queryRunInfo.toString());
			result.setParameter("refNo", refNo);
			RightUsingInfo ruInfo = (RightUsingInfo) result.list().get(0);

			if (StringUtils.equals(RightUsingConstants.OP_TYPE_APPROVE, opType)) {
				/**
				 * Yetki kontrolü yapılır. Hata Kodu : MY04
				 */
				RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spIn.getAsString("SENDER_MEMBER"), HAK_KULLANIM,
						RightUsingConstants.PURPOSE_HK78_APPROVE_JOINT_INFO);

				/**
				 * Hesap Geçerlilik kontrolü yapılır.
				 */
				String accOid = null;
				if (StringUtils.isNotBlank(accNo))
					accOid = RightUsingUtil.validateAccount(userType, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK78_APPROVE_JOINT_INFO, mbrId, accNo,
							SENDER);

				/**
				 * Üye Geçerlilik kontrolü yapılır.
				 */
				String mbrIdOid = RightUsingUtil.validateMember(userType, mbrId, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK78_APPROVE_JOINT_INFO,
						MICS_XIST, SENDER);
				/**
				 * Ek tanım geçerlilik kontrolü yapılır.
				 */
				if (StringUtils.isNotBlank(addDefCode))
					RightUsingUtil.validateAddDefCode(userType, HAK_KULLANIM, RightUsingConstants.PURPOSE_HK78_APPROVE_JOINT_INFO, addDefCode, SENDER,
							mbrIdOid);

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
				 * Aynı hak kullanım referansı için onay durumunda kayıt
				 * olmamalıdır. Hata Kodu : HK146
				 */
				Query<?> query = session.createQuery("select jointInfo from RuJointInfo jointInfo " +
						"where jointInfo.ruInfo.refNo =:refNo and jointInfo.opStat=:opStat");

				query.setParameter("refNo", refNo);
				query.setParameter("opStat", RightUsingConstants.ONAY);

				if (query.list().size() > 0)
					throw new KSPException(ErrorConstants.HK146_errorCode, "Aynı hak kullanım referansı için onay durumunda kayıt olmamalıdır.");

				/**
				 * Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu GR
				 * olmalıdır. Hata Kodu : HK147
				 */
				RuJointInfo jointInfo = session.get(RuJointInfo.class, objid);
				if (!StringUtils.equals(RightUsingConstants.GIRIS, jointInfo.getOpStat()))
					throw new KSPException(ErrorConstants.HK147_errorCode, "Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu GR olmalıdır.");

				/**
				 * Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih,
				 * T+2 gününden(hak kullanım işlem tarihi) küçük olmalı ve OK,
				 * IP durumunda olmamalıdır. Hata Kodu : HK145
				 */
				query = session.createQuery("select ruInfo from RightUsingInfo ruInfo, RuInfoCapDecrease capDec " +
						"where ruInfo.objid = capDec.ruRefOid " +
						"and ruInfo.opStat not in (:opStat1, :opStat2) " +
						"and ruInfo.transDate>to_date(:today, 'YYYYMMDD') " +
						"and ruInfo.refNo=:refNo");
				query.setParameter("opStat1", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				query.setParameter("opStat2", RightUsingConstants.IPTAL);
				query.setParameter("today", new MKKDateTime(true).toDateString());
				query.setParameter("refNo", refNo);

				if (!(query.list().size() > 0))
					throw new KSPException(ErrorConstants.HK145_errorCode,
							"Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih, T+2 gününden(hak kullanım işlem tarihi) küçük olmalı ve OK, IP durumunda olmamalıdır.");

				/**
				 * Ekrana bağlanan üye ihraççı olmalıdır. Hata Kodu : U027
				 */
				SP mbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
				if (!StringUtils.equals(KSPConstants.IHRACCI, mbrSP.getAsString("MBR_CLASS_CODE")))
					throw new KSPException(ErrorConstants.U027_errorCode, "Ekrana bağlanan üye ihraççı olmalıdır.");

				jointInfo.setOpStat(RightUsingConstants.ONAY);
				jointInfo.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(jointInfo);
			}
			else if (StringUtils.equals(RightUsingConstants.OP_TYPE_CANCEL, opType)) {
				/**
				 * Yetki kontrolü yapılır. Hata Kodu : MY04
				 */
				RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spIn.getAsString("SENDER_MEMBER"), HAK_KULLANIM,
						RightUsingConstants.PURPOSE_HK78_CANCEL_JOINT_INFO);

				/**
				 * Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu GR
				 * olmalıdır. Hata Kodu : HK147
				 */
				RuJointInfo jointInfo = session.get(RuJointInfo.class, objid);
				if (!StringUtils.equals(RightUsingConstants.GIRIS, jointInfo.getOpStat()))
					throw new KSPException(ErrorConstants.HK147_errorCode, "Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu GR olmalıdır.");

				/**
				 * Ekrana bağlanan üye ihraççı olmalıdır. Hata Kodu : U027
				 */
				SP mbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
				if (!StringUtils.equals(KSPConstants.IHRACCI, mbrSP.getAsString("MBR_CLASS_CODE")))
					throw new KSPException(ErrorConstants.U027_errorCode, "Ekrana bağlanan üye ihraççı olmalıdır.");

				jointInfo.setOpStat(RightUsingConstants.IPTAL);
				jointInfo.setAppCanMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(jointInfo);
			}
			else if (StringUtils.equals(RightUsingConstants.OP_TYPE_DELETE, opType)) {
				/**
				 * Yetki kontrolü yapılır. Hata Kodu : MY04
				 */
				RightUsingUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spIn.getAsString("SENDER_MEMBER"), HAK_KULLANIM,
						RightUsingConstants.PURPOSE_HK78_DELETE_JOINT_INFO);

				/**
				 * Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu ON
				 * olmalıdır. Hata Kodu : HK148
				 */
				RuJointInfo jointInfo = session.get(RuJointInfo.class, objid);
				if (!StringUtils.equals(RightUsingConstants.ONAY, jointInfo.getOpStat()))
					throw new KSPException(ErrorConstants.HK148_errorCode, "Sermaye Azaltım Ortak Bilgisi tablosunda kaydın durumu ON olmalıdır.");

				/**
				 * Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih,
				 * T+2 gününden(hak kullanım işlem tarihi) küçük olmalı ve OK,
				 * IP durumunda olmamalıdır. Hata Kodu : HK145
				 */
				Query<?> query = session.createQuery("select ruInfo from RightUsingInfo ruInfo, RuInfoCapDecrease capDec " +
						"where ruInfo.objid = capDec.ruRefOid " +
						"and ruInfo.opStat !=:opStat " +
						"and ruInfo.transDate>to_date(:today, 'YYYYMMDD') " +
						"and ruInfo.refNo=:refNo");
				query.setParameter("opStat", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
				query.setParameter("today", new MKKDateTime(true).toDateString());
				query.setParameter("refNo", refNo);

				if (!(query.list().size() > 0))
					throw new KSPException(ErrorConstants.HK149_errorCode,
							"Hak Kullanım kaydı sermaye azaltım tipinde ve güncel tarih, T+2 gününden(hak kullanım işlem tarihi) küçük olmalı ve OK durumunda olmamalıdır.");

				/**
				 * Ekrana bağlanan üye ihraççı olmalıdır. Hata Kodu : U027
				 */
				SP mbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spIn.getAsString("SENDER_MEMBER"), "", "");
				if (!StringUtils.equals(KSPConstants.IHRACCI, mbrSP.getAsString("MBR_CLASS_CODE")))
					throw new KSPException(ErrorConstants.U027_errorCode, "Ekrana bağlanan üye ihraççı olmalıdır.");

				jointInfo.setOpStat(RightUsingConstants.SILME_ONAY);
				jointInfo.setDelMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				session.update(jointInfo);
			}

			SP akMbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(mbrId, "", "");
			spIn.put("AK_MBR_TITLE", akMbrSP.getAsString("MBR_TITLE"));

			SP issuerMbrSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", ruInfo.getMbrIdOid(), "");
			spIn.put("ISSUER_MBR_ID", issuerMbrSP.getAsString("MBR_ID"));
			spIn.put("ISSUER_MBR_TITLE", issuerMbrSP.getAsString("MBR_TITLE"));

			spIn.put("ISIN", RightUsingUtil.getIsinFromIsinMicOid(ruInfo.getIsinMicOid()));

			session.flush();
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