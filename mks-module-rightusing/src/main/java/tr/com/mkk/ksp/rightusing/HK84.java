package tr.com.mkk.ksp.rightusing;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOutExcList;

@Component(name = MksComponent.RightUsing)
public class HK84 implements KSPConstants {

	public static SP listSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = new SP();

		try {

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select squOutExc from SecRuSqueezeOutExcList squOutExc where squOutExc.opStat=:opStat");
			query.setParameter("opStat", spIn.getAsString("OP_STAT"));
			List<?> lstSquOutExc = query.list();

			for (int i = 0; i < lstSquOutExc.size(); i++) {

				SecRuSqueezeOutExcList squOutExcLst = (SecRuSqueezeOutExcList) lstSquOutExc.get(i);
				outSp.put("LIST", i, "OBJID", squOutExcLst.getObjid());
				outSp.put("LIST", i, "RU_REFNO", ((RightUsingInfo) session.get(RightUsingInfo.class, squOutExcLst.getRuRefOid())).getRefNo());
				outSp.put("LIST", i, "REGISTRY_NO", ((Investor) session.get(Investor.class, squOutExcLst.getRegNoOid())).getRegistryNo());
				outSp.put("LIST", i, "OP_STAT", squOutExcLst.getOpStat());
			}

		}
		catch (Exception kspe) {
			ExceptionHandler.throwException(kspe);
		}

		return outSp;
	}

	public static SP approveSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = null;
		boolean islemGirisOnay = false;

		try {

			session = HibernateUtil.getSession();

			islemGirisOnay = spIn.getAsString("OP_STAT").equals(KSPConstants.OP_STAT_GIRIS);

			outSp = RightUsingUtil.accessControlProcessMessage(new SP(), spIn.getAsString("PURPOSE"), "", spIn.getAsString("SENDER"),
					spIn.getAsString("SENDER_MEMBER"), KSPConstants.HAK_KULLANIM, false, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			Query<?> query = session.createQuery("select squOutExc from SecRuSqueezeOutExcList squOutExc where squOutExc.objid=:objid ");
			query.setParameter("objid", spIn.getAsString("SQUOUTEXCLIST_OBJID"));

			List<?> lstSquOutExc = query.list();

			if (lstSquOutExc.size() > 0) {

				SecRuSqueezeOutExcList squOutExcLst = (SecRuSqueezeOutExcList) lstSquOutExc.get(0);

				squOutExcLst.setOpStat(islemGirisOnay ? KSPConstants.OP_STAT_ONAY : KSPConstants.OP_STAT_SILME_ONAY);
				squOutExcLst.setAppMsgIdOid(outSp.getAsString("MESSAGE_OID"));
				session.update(squOutExcLst);
				session.flush();

				if (islemGirisOnay)
					makeMemberNotif(spIn, squOutExcLst);

				session.evict(squOutExcLst);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	public static SP cancelSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = null;
		boolean islemGirisIptal = false;

		try {

			session = HibernateUtil.getSession();

			islemGirisIptal = spIn.getAsString("OP_STAT").equals(KSPConstants.OP_STAT_GIRIS);

			outSp = RightUsingUtil.accessControlProcessMessage(new SP(), spIn.getAsString("PURPOSE"), "", spIn.getAsString("SENDER"),
					spIn.getAsString("SENDER_MEMBER"), KSPConstants.HAK_KULLANIM, false, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			Query<?> query = session.createQuery("select squOutExc from SecRuSqueezeOutExcList squOutExc where squOutExc.objid=:objid ");
			query.setParameter("objid", spIn.getAsString("SQUOUTEXCLIST_OBJID"));

			List<?> lstSquOutExc = query.list();

			if (lstSquOutExc.size() > 0) {

				SecRuSqueezeOutExcList squOutExcLst = (SecRuSqueezeOutExcList) lstSquOutExc.get(0);

				squOutExcLst.setOpStat(islemGirisIptal ? KSPConstants.OP_STAT_IPTAL : KSPConstants.OP_STAT_SILME_IPTAL);
				squOutExcLst.setCanMsgIdOid(outSp.getAsString("MESSAGE_OID"));
				session.update(squOutExcLst);
				session.flush();
				session.evict(squOutExcLst);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	private static void makeMemberNotif(SP spIn, SecRuSqueezeOutExcList squOutExcLst) throws KSPException, DaoException {

		Session session = null;

		try {

			session = HibernateUtil.getSession();
			Investor inv = session.get(Investor.class, squOutExcLst.getRegNoOid());
			RightUsingInfo ruInfo = session.get(RightUsingInfo.class, squOutExcLst.getRuRefOid());

			if (inv.getAccountIdentities() != null) {

				HashMap<String, String> mbrMap = new HashMap<String, String>();
				Set<?> accIdentities = inv.getAccountIdentities();
				for (Iterator<?> iterator = accIdentities.iterator(); iterator.hasNext();) {
					AccountIdentity ai = (AccountIdentity) iterator.next();

					if (!mbrMap.containsKey(ai.getMember().getMbrId())) {

						mbrMap.put(ai.getMember().getMbrId(), ai.getMember().getMbrId());

						spIn.remove("MSG_FUNCTION_OID");
						spIn.put("MBR_ID", ai.getMember().getMbrId());
						spIn.put("ACC_NO", ai.getAccount().getAccsInMbrs().getMbrAccNo());
						spIn.put("RU_MBR_ID", CacheHelper.getCacheByOid(ruInfo.getMbrIdOid(), Member.class).getMbrId());
						spIn.put("RU_REFNO", ruInfo.getRefNo());
						spIn.put("REGISTRY_NO", inv.getRegistryNo());

						SP spAccIn = new SP();
						spAccIn.put("REG_NO", inv.getRegistryNo());
						spAccIn.put("MBR_ID", ai.getMember().getMbrId());
						spAccIn.setServiceName(MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_REGNO_AND_MBRID);
						SP spAccOut = ServiceExecuter.execute(spAccIn);

						StringBuffer accNoList = new StringBuffer();
						for (int i = 0; i < spAccOut.getSize("TABLE"); i++) {
							accNoList.append(spAccOut.getAsString("TABLE", i, "ACC_NO"));
							accNoList.append(",");
						}

						spIn.put("ACCOUNT_LIST", accNoList.substring(0, (accNoList.length() > 0 ? accNoList.length() - 1 : accNoList.length())));

						RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
								spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_SQU_OUT_EXC_MBR_NOTIF, KSPConstants.HAK_KULLANIM, "",
								false);

					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}