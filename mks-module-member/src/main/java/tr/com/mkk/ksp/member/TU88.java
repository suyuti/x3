package tr.com.mkk.ksp.member;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Member)
public class TU88 {

	/**
	 * <b>Servis adi: </b>CANCEL_MBR_EMG_CONTACTS_ENTRIES_TU88 <br>
	 * <b>Amac: </b> "TU84 Üye Acil Durum İrtibat Bilgileri" ekranından girilen giriş, güncelleme giriş ve silme giriş kayıtlarının "TU86 Üye Bilgi Tanımlama Onay İptal" ekranından 3 iş günü
	 * içerisinde onaylanmaması ya da reddedilmemesi durumunda ilgili kayıtları ekrandan siler. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=33783816 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CANCEL_MBR_EMG_CONTACTS_ENTRIES_TU88)
	public SP cancelMbrEmgContactEntries(SP spIn) throws KSPException {
		SP spOut = null;
		int orderSum = 0;
		try {
			spOut = MemberUtil.createMessage(
					"CANCEL_MBR_EMG_CONTACTS_ENTRIES_TU88",
					KSPConstants.MKK_BATCH_USER,
					KSPConstants.MKK_CODE,
					KSPConstants.BATCH_MSG_TYPE,
					BaseConstants.CHANNEL_SCREEN + "");

			spIn.putAll(spOut);

			Session session = HibernateUtil.getSession();
			
			StringBuilder updateQueryBuilder = new StringBuilder();
			updateQueryBuilder.append("update MbrEmgContactEntry mbrEmg        ");
			updateQueryBuilder.append("   set mbrEmg.opStat = 'IP'             ");
			updateQueryBuilder.append(" where mbrEmg.opStat = 'GR'             ");
			updateQueryBuilder.append("   and trunc(mbrEmg.entryDate) <= :date ");
			
			Query<?> query = session.createQuery(updateQueryBuilder.toString());
			query.setParameter(QUERY_PARAM_DATE, MKKDateTimeUtil.addDays(new MKKDateTime(true), -3).getTime());
			
			orderSum = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, String.format("cancelMbrEmgContactEntries >> %d [ MbrEmgContactEntry ] records updated", orderSum));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return spOut;
	}
}