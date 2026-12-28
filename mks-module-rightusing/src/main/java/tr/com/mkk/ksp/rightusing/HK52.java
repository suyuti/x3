/*
 * Created on 13.Haz.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RuWpInvestor;

/**
 * @author hpekgoz
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.RightUsing)
public class HK52 {

	/**
	 * <b>Servis adi: </b>MKK_HK_52_PROCESS <br>
	 * <b>Amac: </b> Gün içerisinde girilip onayı yapılmayan Bedelli Hak
	 * Kullanım Bedelli karşılıklarını yatıran yatırımcı kayıt işlemlerinin
	 * durum kodunun IP (İptal) olarak değiştirilmesi işlemidir. <br>
	 * Bu periyodik işlemin temel görevi Hak Kullanım RefNo bazında paralelleşme
	 * işlemini yapmaktır. <br>
	 * <b>Spect: </b>Hak Kullanımları HK52 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HK_52_PROCESS)
	public SP cancelAllotmentRight(SP spIn) throws KSPException {
		Session session = null;

		try {
			if (!spIn.existsKey("MESSAGE_OID"))
				RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK52_BATCH, "", KSPConstants.MKK_BATCH_USER,
						KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL));
			session = HibernateUtil.getSession();
			Query<RuWpInvestor> query = session.createQuery(
					"select ruwpinvestor from RuWpInvestor ruwpinvestor where ruwpinvestor.opStat in (:opStat) and ruwpinvestor.instOid is null");
			query.setParameterList("opStat",
					new String[] { RightUsingConstants.GIRIS, RightUsingConstants.INQUEUE, RightUsingConstants.ONAY });

			List<RuWpInvestor> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {
				RuWpInvestor wpInvs = (RuWpInvestor) list.get(i);
				wpInvs.setOpStat(RightUsingConstants.IPTAL);
				wpInvs.setExplanation("Günsonu İptal");
				wpInvs.setProcessDate(new MKKDateTime(true).toDateString());
				wpInvs.setProcessTime(new MKKDateTime(false).toTimeString());
				session.update(wpInvs);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}