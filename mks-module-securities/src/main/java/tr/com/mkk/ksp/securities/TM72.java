/*
 * Created on 28.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecNomBearerEntry;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class TM72 {

	public static SP newNevi(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		String msgFunction = spin.getAsString("PURPOSE");
		String msgType = spin.getAsString("TYPE");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		String sender = spin.getAsString("SENDER");
		String userType = spin.getAsString("SENDER_TYPE");
		String messageIdOid = spin.getAsString("MESSAGE_OID");
		String isinCode = spin.getAsString("ISIN_CODE");
		String micCode = spin.getAsString("MIC_CODE");
		String nomBearer = spin.getAsString("NEVI");
		String mixDate = spin.getAsString("MIX_DATE");

		try {
			session = HibernateUtil.getSession();

			SP privilage = new SP();
			privilage.put("USER_CODE", sender);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			SP isinMicSp = new SP();
			isinMicSp.put("ISIN", isinCode);
			isinMicSp.put("MIC", micCode);
			isinMicSp.put("USER_TYPE", userType);
			isinMicSp.put("MSG_TYPE", msgType);
			isinMicSp.put("MSG_FUNCTION", msgFunction);
			isinMicSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			isinMicSp = ServiceExecuter.execute(isinMicSp);

			String isinMicOid = isinMicSp.getAsString("ISIN_MIC_OID");

			// TM619
			SP isinSecClassSp = new SP();
			isinSecClassSp.put("ISIN", isinCode);
			isinSecClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			isinSecClassSp = ServiceExecuter.execute(isinSecClassSp);

			if (!isinSecClassSp.existsKey("SEC_CLASS_CODE")
					|| !isinSecClassSp.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_HS))
				throw new KSPException(ErrorConstants.TM619_errorCode, "Kıymet sınıfı HS(Hisse Senedi) olmalıdır.");

			// TM620 GROUP_CODE
			SP isinMicGroupSp = new SP();
			isinMicGroupSp.put("ISIN_MIC_OID", isinMicOid);
			isinMicGroupSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicGroupSp = ServiceExecuter.execute(isinMicGroupSp);

			if (isinMicGroupSp.existsKey("GROUP_CODE")
					&& (isinMicGroupSp.getAsString("GROUP_CODE").equals(SecuritiesConstants.TAKAS_GRUP_CODE_RUCHAN)
							|| isinMicGroupSp.getAsString("GROUP_CODE").equals(SecuritiesConstants.TAKAS_GRUP_CODE_IMTIYAZ)))
				throw new KSPException(ErrorConstants.TM620_errorCode, "Kıymete ait grup kodu R(Rüçhan) veya I(İmtiyazlı) olmamalıdır.");

			// TM617
			Query<?> query = session.createQuery("select snbe from SecNomBearerEntry as snbe " +
					"where snbe.isinMicOid = :isinMicOid " +
					"and snbe.opStat = :opStat ");
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("opStat", SecuritiesConstants.NEVI_OP_STAT_ENTRY);

			List list = query.list();

			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM617_errorCode,
						"Kıymet Nev\'i Giriş İşlemleri tablosunda isin-mic için giriş durumunda kayıt olmamalıdır.");

			SecNomBearerEntry SNBE = new SecNomBearerEntry();

			SNBE.setIsinMicOid(isinMicOid);
			SNBE.setNomBearer(nomBearer);
			SNBE.setOpStat(SecuritiesConstants.NEVI_OP_STAT_ENTRY);
			SNBE.setEntMsgIdOid(messageIdOid);
			if (!mixDate.equals(""))
				SNBE.setMixDate(MKKDateTimeUtil.parseMKKDateFormattedString(mixDate));

			session.save(SNBE);
			session.flush();

			// Mesaj BILDIRIM sistemine iletilir.
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}
