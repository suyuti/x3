package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.member.internal.MemberConstants;

public class TU74AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * MBR_ID ile gelen uyenin YTL Havuz Hesabina Aktarim Parametresini dondurur. ACCOUNT_GET_MEMBER_YTL_TRANSFER_STAT input : MBR_ID output : TRANSFER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_GET_MEMBER_YTL_TRANSFER_STAT, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_GET_MEMBER_YTL_TRANSFER_STAT)
 public static CSBag getTransferStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {

			String mbrId = inBag.get("MBR_ID").toString();
			session = HibernateUtil.getSession();

			String strSql = "select mbr.mbrId, sc.secClassCode, sc.secClassDesc, mtp.addDefCodeParam, mtp.objid " +
					"from MemberTransferParam as mtp, SecClasses as sc , Member as mbr " +
					"where mtp.mbrIdOid = mbr.objid " +
					"and mtp.secClassCodeOid = sc.objid ";

			if (!"".equals(mbrId))
				strSql += "and mbr.mbrId=:mbrId ";

			Query<?> query = session.createQuery(strSql);

			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				outBag.put("LIST", i, "UYE_KODU", row[0].toString());
				outBag.put("LIST", i, "KIYMET_SINIFI", row[1].toString() + "-" + row[2].toString());
				outBag.put("LIST", i, "KAPALI_EKTANIM", row[3].toString());
				outBag.put("LIST", i, "OBJID", row[4].toString());
			}

			if (list.size() == 0) {

				strSql = "select mbr.mbrId, mtp.addDefCodeParam,mtp.objid " +
						"from MemberTransferParam as mtp, Member as mbr " +
						"where mtp.mbrIdOid = mbr.objid ";

				if (!"".equals(mbrId))
					strSql += "and mbr.mbrId=:mbrId ";

				query = session.createQuery(strSql);

				if (!"".equals(mbrId))
					query.setParameter("mbrId", mbrId);

				list = query.list();

				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);

					outBag.put("LIST", i, "UYE_KODU", row[0].toString());
					outBag.put("LIST", i, "KIYMET_SINIFI", "HEPSİ");
					outBag.put("LIST", i, "KAPALI_EKTANIM", row[1].toString());
					outBag.put("LIST", i, "OBJID", row[2].toString());
				}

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
	 * Parametre ile gelen uyenin TRANSFER alanini gunceller. ACCOUNT_CREATE_TRANSFER_STAT input : MBR_ID, TRANSFER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_CREATE_TRANSFER_STAT)
 public static CSBag createTransferStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.UYE, MemberConstants.PURPOSE_CREATE_TRANSFER_YTL);

			// MESAJIN İŞLENMESİ
			spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
			spIn.put("SEC_CLASS_CODE", inBag.get("SEC_CLASS_CODE").toString());
			spIn.put("ADD_DEF_CODE_PARAM", inBag.get("ADD_DEF_CODE_PARAM").toString());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_CREATE_TRANSFER_YTL);

			ServiceExecuter.executeInNewTx(spIn);

			outBag = getTransferStat(inBag);

			createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
		}

		return outBag;
	}

	/**
	 * Parametre ile gelen uyenin TRANSFER alanini gunceller. ACCOUNT_DELETE_TRANSFER_STAT input : MBR_ID, TRANSFER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_DELETE_TRANSFER_STAT)
 public static CSBag deleteTransferStat(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.UYE, MemberConstants.PURPOSE_DELETE_TRANSFER_YTL);

			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				// MESAJIN İŞLENMESİ
				if ("1".equals(inBag.get("LIST", i, "SECILI").toString()) && !"".equals(inBag.get("LIST", i, "OBJID").toString())) {
					spIn.put("OBJID", inBag.get("LIST", i, "OBJID").toString());

					spIn.setServiceName(MksServiceEnum.ACCOUNT_DELETE_TRANSFER_YTL);

					ServiceExecuter.executeInNewTx(spIn);
				}
			}

			outBag = getTransferStat(inBag);

			createScreenMessage(outBag, "İşleminiz başarıyla gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
		}

		return outBag;
	}

}
