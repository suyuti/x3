package tr.com.mkk.ksp.securities;

import org.hibernate.Session;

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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DistMbrsForVarantIsin;

/**
 * @author aaytar
 */
@Component(name = MksComponent.Securities)
public class TM116 {

	public static SP validate(String araciUye, String hesapNo, String isin, String ihracciUye, String sender) throws KSPException {
		SP tempSp = new SP();
		SP outSP = new SP();
		String araciUyeOid = "", hesapNoOid = "", isinOid = "", ihracciUyeOid = "";
		try {

			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", araciUye);
			tempSp = ServiceExecuter.execute(tempSp);
			araciUyeOid = tempSp.getAsString("MBR_OID");
			outSP.put("ARACI_UYE_OID", araciUyeOid);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			tempSp.put("MEMBER_ID", ihracciUye);
			tempSp = ServiceExecuter.execute(tempSp);
			ihracciUyeOid = tempSp.getAsString("MBR_OID");
			outSP.put("IHRACCI_UYE_OID", ihracciUyeOid);

			tempSp.clear();
			tempSp.put("USER_CODE", sender);
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			String userType = ServiceExecuter.execute(tempSp).getAsString("USER_TYPE");

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			tempSp.put("USER_TYPE", userType);
			tempSp.put("MSG_TYPE", KSPConstants.KIYMET_TANIMLAMA);
			tempSp.put("MSG_FUNCTION", SecuritiesConstants.PURPOSE_TM116_NEW_ENTRY);
			tempSp.put("SEND_OR_RECEIVE", KSPConstants.RECEIVER);
			tempSp.put("MEMBER_ID", araciUye);
			tempSp.put("ACC_NO", hesapNo);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty())
				hesapNoOid = tempSp.get("ACC_OID").toString();
			outSP.put("HESAP_NO_OID", hesapNoOid);

			tempSp.clear();
			tempSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			tempSp.put("ISIN", isin);
			tempSp = ServiceExecuter.execute(tempSp);
			isinOid = tempSp.getAsString("ISIN_OID");
			outSP.put("ISIN_OID", isinOid);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	// SECURITIES_TM116_NEW_ENTRY
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM116_NEW_ENTRY)
	public SP newEntry(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		SP tempSp = null;
		String araciUye = "", hesapNo = "", isin = "", ihracciUye = "", isinOid = "", ihracciUyeOid = "";
		try {
			session = HibernateUtil.getSession();
			araciUye = inSp.getAsString("ARACI_UYE_KODU");
			hesapNo = inSp.getAsString("HESAP_NO");
			isin = inSp.getAsString("ISIN");
			ihracciUye = inSp.getAsString("IHRACCI_UYE_KODU");
			tempSp = validate(araciUye, hesapNo, isin, ihracciUye, inSp.getAsString("SENDER"));
			isinOid = tempSp.getAsString("ISIN_OID");
			ihracciUyeOid = tempSp.getAsString("IHRACCI_UYE_OID");
			if (null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_APPROVE) ||
					null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_KABUL_GIRIS) ||
					null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_KABUL_ONAY) ||
					null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_RED_GIRIS) ||
					null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_ENTRY) ||
					null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
				throw new KSPException(ErrorConstants.TM593_errorCode, "");

			DistMbrsForVarantIsin distMbr = new DistMbrsForVarantIsin();
			distMbr.setDistMbrIdOid(tempSp.getAsString("ARACI_UYE_OID"));
			distMbr.setIsinOid(isinOid);
			distMbr.setIssuerMbrIdOid(ihracciUyeOid);
			distMbr.setMsgIdOid(inSp.getAsString("MESSAGE_OID"));
			distMbr.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
			distMbr.setProcessDate(new MKKDateTime().getDateTime());
			distMbr.setProcessTime(new MKKDateTime(false).toTimeString(":"));
			distMbr.setDistCsdAccIdOid(tempSp.getAsString("HESAP_NO_OID"));
			distMbr.setApFlag(KSPConstants.ACTIVE);
			session.save(distMbr);
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	// SECURITIES_TM116_UPDATE_ENTRY
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM116_UPDATE_ENTRY)
	public SP updateEntry(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		SP tempSp = null;
		String araciUye = "", araciUyeEski = "", hesapNoEski = "", hesapNo = "", isin = "", ihracciUye = "", isinOid = "", ihracciUyeOid = "";
		try {
			session = HibernateUtil.getSession();
			araciUye = inSp.getAsString("ARACI_UYE_KODU");
			hesapNo = inSp.getAsString("HESAP_NO");
			araciUyeEski = inSp.getAsString("ARACI_UYE_ESKI");
			hesapNoEski = inSp.getAsString("ARACI_HESAP_ESKI");
			isin = inSp.getAsString("ISIN");
			ihracciUye = inSp.getAsString("IHRACCI_UYE_KODU");
			tempSp = validate(araciUye, hesapNo, isin, ihracciUye, inSp.getAsString("SENDER"));
			isinOid = tempSp.getAsString("ISIN_OID");
			ihracciUyeOid = tempSp.getAsString("IHRACCI_UYE_OID");
			if (null != SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.STAT_GUNCELLEME))
				throw new KSPException(ErrorConstants.TM591_errorCode, "");

			if (null == SecuritiesUtil.anyDistMbrsForVarantIsin(isinOid, ihracciUyeOid, SecuritiesConstants.STAT_KABUL_ONAY))
				throw new KSPException(ErrorConstants.TM592_errorCode, "");

			SP vddSP = SecuritiesUtil.getVarantDescDetail(new SP().put("DAGITIMA_ARACI_UYE_KODU", araciUyeEski).put("DAGITIM_HESAP_NO", hesapNoEski));
			if (vddSP.getSize("VARANT_ITFA_KIYMET_DETAY_LIST") == 0) {
				throw new KSPException(ErrorConstants.H194_errorCode,
						"İtfa Detay Bilgilerinden (Dağıtıma Aracı Üye Kodu, Dağıtım Hesap No, Dayanak Varlık ISIN/Dayanak Varlık Endeks, Kıymet Değişim Oranı) sadece Dağıtıma Aracı Üye Kodu ve/veya Dağıtım Hesap No  bilgileri güncellenmek isteniyorsa,) ilgili ISINa ait aktif İtfa Detay kaydı olmalıdır");
			}

			DistMbrsForVarantIsin distMbr = new DistMbrsForVarantIsin();
			distMbr.setDistMbrIdOid(tempSp.getAsString("ARACI_UYE_OID"));
			distMbr.setIsinOid(isinOid);
			distMbr.setIssuerMbrIdOid(ihracciUyeOid);
			distMbr.setMsgIdOid(inSp.getAsString("MESSAGE_OID"));
			distMbr.setOpStat(SecuritiesConstants.STAT_GUNCELLEME);
			distMbr.setProcessDate(new MKKDateTime().getDateTime());
			distMbr.setApFlag(KSPConstants.ACTIVE);
			distMbr.setProcessTime(new MKKDateTime(false).toTimeString(":"));
			distMbr.setDistCsdAccIdOid(tempSp.getAsString("HESAP_NO_OID"));
			distMbr.setApFlag(KSPConstants.ACTIVE);
			session.save(distMbr);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(inSp, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

}