package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOutExcList;

@Component(name = MksComponent.RightUsing)
public class HK82 implements KSPConstants {

	public static SP listSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = new SP();

		try {

			session = HibernateUtil.getSession();
			int k = 0;

			Query<?> query = session.createQuery("select squOutExc from SecRuSqueezeOutExcList squOutExc where squOutExc.opStat=:opStat");
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			List<?> lstSquOutExc = query.list();

			for (int i = 0; i < lstSquOutExc.size(); i++) {

				SecRuSqueezeOutExcList squOutExcLst = (SecRuSqueezeOutExcList) lstSquOutExc.get(i);

				RightUsingInfo ruInfo = session.get(RightUsingInfo.class, squOutExcLst.getRuRefOid());

				if (!(ruInfo.getOpStat().equals(KSPConstants.OP_STAT_TAMAM) || ruInfo.getOpStat().equals(KSPConstants.OP_STAT_IPTAL))) {

					outSp.put("LIST", k, "OBJID", squOutExcLst.getObjid());
					outSp.put("LIST", k, "RU_REFNO", ruInfo.getRefNo());
					outSp.put("LIST", k, "REGISTRY_NO", ((Investor) session.get(Investor.class, squOutExcLst.getRegNoOid())).getRegistryNo());
					outSp.put("LIST", k, "OP_STAT", squOutExcLst.getOpStat());
					k++;
				}
			}

		}
		catch (Exception kspe) {
			ExceptionHandler.throwException(kspe);
		}

		return outSp;
	}

	public static SP addSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = null;

		try {

			session = HibernateUtil.getSession();

			outSp = RightUsingUtil.accessControlProcessMessage(spIn, spIn.getAsString("PURPOSE"), "", spIn.getAsString("SENDER"),
					spIn.getAsString("SENDER_MEMBER"), KSPConstants.HAK_KULLANIM, false, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			SecRuSqueezeOutExcList squOutExc = RightUsingUtil.getSquOutExceptionList(spIn.getAsString("REF_NO"), spIn.getAsString("REGISTRY_NO"));

			if (squOutExc != null && squOutExc.getOpStat().equals(KSPConstants.OP_STAT_GIRIS))
				throw new KSPException(ErrorConstants.HK174_errorCode,
						"Aynı Hak Kullanım Ref No ve Yatırımcı Sicil No ile Giriş durumunda kayıt vardır.");

			if (squOutExc != null && squOutExc.getOpStat().equals(KSPConstants.OP_STAT_ONAY))
				throw new KSPException(ErrorConstants.HK175_errorCode,
						"Aynı Hak Kullanım Ref No ve Yatırımcı Sicil No ile Onay durumunda kayıt vardır.");

			SecRuSqueezeOutExcList squOutExcNew = new SecRuSqueezeOutExcList();
			squOutExcNew.setOpStat(KSPConstants.OP_STAT_GIRIS);
			squOutExcNew.setRegNoOid(RightUsingUtil.getInvestorByRegistryNo(spIn.getAsString("REGISTRY_NO")).getObjid());
			squOutExcNew.setRuRefOid(RightUsingUtil.getRUInfoByRefNo(spIn.getAsString("REF_NO")).getObjid());

			session.save(squOutExcNew);
			session.flush();

			outSp.put("SQUOUTEXCLIST_OBJID", squOutExcNew.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	public static SP deleteSquOutException(SP spIn) throws KSPException {

		Session session = null;
		SP outSp = null;

		try {

			session = HibernateUtil.getSession();

			outSp = RightUsingUtil.accessControlProcessMessage(new SP(), spIn.getAsString("PURPOSE"), "", spIn.getAsString("SENDER"),
					spIn.getAsString("SENDER_MEMBER"), KSPConstants.HAK_KULLANIM, false, String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			Query<?> query = session.createQuery("select squOutExc from SecRuSqueezeOutExcList squOutExc where squOutExc.objid=:objid ");
			query.setParameter("objid", spIn.getAsString("SQUOUTEXCLIST_OBJID"));

			List<?> lstSquOutExc = query.list();

			if (lstSquOutExc.size() > 0) {

				SecRuSqueezeOutExcList squOutExcLst = (SecRuSqueezeOutExcList) lstSquOutExc.get(0);

				if (squOutExcLst.getOpStat().equals(KSPConstants.OP_STAT_SILME_GIRIS)) {
					throw new KSPException(ErrorConstants.HK176_errorCode,
							"Aynı Hak Kullanım Ref No ve Yatırımcı Sicil No ile Silmek Giriş durumunda kayıt vardır.");
				}

				squOutExcLst.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);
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

}