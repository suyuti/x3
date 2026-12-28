package tr.com.mkk.ksp.emkt;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.dibs.orm.DIBSHabrGenlDetail;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;

@Component(name = MksComponent.MksEmktIntegration)
public class EM10 implements EmktConstants {

	/**
	 * <b>Servis adi: </b>DIBS_NEW_HABR_GENL_DETAIL <br>
	 * <b>Amac: </b>EM10 HABR-GENL MESAJLARININ İŞLENMESİ <br>
	 * <b>Spec: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9438160 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin ...
	 * @return spOut
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DIBS_NEW_HABR_GENL_DETAIL)
	public SP processOrder_HABR_GENL_DETAILS(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select db from Emktmaster em, DIBSDepoDevirListesi db where db.emktMasterOid = em.objid and em.mesajtrh = to_date(:mesajtrh, 'DDMMYY' ) and em.gonbanka = :gonbanka and em.gonbankasube = :gonbankasube and em.sorgulamano = :sorgulamano  ");

			query.setParameter("mesajtrh", spin.getAsString("HG_IRN_MESAJTRH"));
			query.setParameter("gonbanka", spin.getAsString("HG_IRN_GONBANKA"));
			query.setParameter("gonbankasube", spin.getAsString("HG_IRN_GONBANKASUBE"));
			query.setParameter("sorgulamano", spin.getAsString("HG_IRN_SORGULAMANO"));

			if (query.list().size() > 0) {
				DIBSDepoDevirListesi depoDevirListesi = (DIBSDepoDevirListesi) query.list().get(0);

				DIBSHabrGenlDetail dbDetail = new DIBSHabrGenlDetail();

				String address = spin.getAsString("HG_ADDRESS");
				String sdrAccNo = spin.getAsString("HG_SDR_ACC_NO");
				String sdrInvName = spin.getAsString("HG_SDR_INV_NAME");
				String sdrTcknVkn = spin.getAsString("HG_SDR_TCKN_VKN");

				address = StringUtils.substring(address, 0, 200);
				sdrAccNo = StringUtils.substring(sdrAccNo, 0, 200);
				sdrInvName = StringUtils.substring(sdrInvName, 0, 200);
				sdrTcknVkn = StringUtils.substring(sdrTcknVkn, 0, 100);

				dbDetail.setAddress(address);
				dbDetail.setDepoDevirOid(depoDevirListesi.getObjid());
				dbDetail.setEmktMasterOid(spin.getAsString("HG_EMKT_MASTER_OBJID"));
				dbDetail.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				dbDetail.setSdrAccNo(sdrAccNo);
				dbDetail.setSdrInvName(sdrInvName);
				dbDetail.setSdrTcknVkn(sdrTcknVkn);

				session.save(dbDetail);
				session.flush();
			}
			else {
				throw new KSPException(ErrorConstants.EM010_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}