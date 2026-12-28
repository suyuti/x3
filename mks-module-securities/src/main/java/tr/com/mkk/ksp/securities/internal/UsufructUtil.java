/*
 * Created on 02.Haz.2004
 *
 */
package tr.com.mkk.ksp.securities.internal;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.orm.Usufruct;

/**
 * Dışardan diğer modüllerin kullanacağı servislerin tanımlandığı sınıf
 */
@Component(name = MksComponent.Securities)
public class UsufructUtil {

	/**
	 * <b>Servis adi: </b>USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID <br>
	 * <b>Amac: </b>Girilen hesaba ait intifa bilgilerini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>USUFRUCT_ACC_NO_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.USUFRUCT_GET_USUFRUCT_BY_USUFRCUT_ACC_NO_OID)
	public SP getUsufructByUsufructAccNoOid(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			spout.put("EXIST", false);
			if (spin.existsKey("USUFRUCT_ACC_NO_OID")) {
				String usufructAccNoOid = spin.getAsString("USUFRUCT_ACC_NO_OID");
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select usufruct from Usufruct as usufruct where usufruct.usufructAccNoOid =:usufructAccNoOid");
				query.setParameter("usufructAccNoOid", usufructAccNoOid);
				List list = query.list();
				if (list.size() > 0) {
					spout.put("EXIST", true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>USUFRUCT_GET_USUFRUCTS <br>
	 * <b>Amac: </b>İntifa bilgilerini dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>BAN_REF_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>USUFRCUCT</b>: USUFRUCT_MBR_ID_OID, USUFRUCT_ACC_ID_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.USUFRUCT_GET_USUFRUCTS)
	public SP getUsufructs(SP spin) throws KSPException {

		Session session = null;
		Usufruct my = null;
		SP spout = new SP();

		try {
			String banRefNo = spin.getAsString("BAN_REF_NO");
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select usufruct from Usufruct as usufruct where usufruct.banRefNo =:benRefNo");
			query.setParameter("benRefNo", banRefNo);
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				my = (Usufruct) list.get(i);
				spout.put("USUFRCUCT", i, "USUFRUCT_MBR_ID_OID", my.getUsufructMbrIdOid());
				spout.put("USUFRCUCT", i, "USUFRUCT_ACC_ID_OID", my.getUsufructAccNoOid());
				spout.put("USUFRCUCT", i, "USUFRUCT_OWNER_ACC_ID_OID", my.getOwnerAccNoOid());
				HibernateUtil.evict(my);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(String instCode) throws KSPException {
		SP instructionCodeSP = new SP();
		SP instructionCodeOutSP = null;
		instructionCodeSP.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instructionCodeSP.put("MKK_INST_CODE", instCode);
		try {
			instructionCodeOutSP = ServiceExecuter.execute(instructionCodeSP);
			if (instructionCodeOutSP.isEmpty()) {
				throw new KSPException(ErrorConstants.TM455_errorCode, instCode + " ile tanımlı talimat tipi tanımlı değil.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return instructionCodeOutSP;
	}

	/**
	 * Member bilgilerini almak için kullanılacak service için kullanılacak..
	 * 
	 * @param subAccountCode
	 * @return
	 * @throws KSPException
	 */
	public static SP call_GET_SUBACCOUNT_SERVICE_BY_CODE(String subAccountCode) throws KSPException {
		SP subAccountSP = new SP();
		SP subAccountOutSP = null;
		subAccountSP.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		subAccountSP.put("subAccCode", subAccountCode);
		try {
			subAccountOutSP = ServiceExecuter.execute(subAccountSP);
			if (subAccountOutSP.isEmpty()) {
				throw new KSPException(ErrorConstants.Y001_errorCode, subAccountCode + " kodu ile tanımlı alt hesap türü bulunamadı.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return subAccountOutSP;
	}



	/**
	 * Notification'a bildirim yapılacak...
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATION(SP spin,
			String orderIndex,
			String errorCode,
			String errorDescription) throws Exception {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.execute(spNotification);

	}

	/**
	 * Notification'a bildirim yapılacak...
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void call_NOTIFICATIONInNewTx(SP spin,
			String orderIndex,
			String errorCode,
			String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.executeInNewTx(spNotification);

	}

	/**
	 * İntifa bilgileri intifa kapsamı ve refno parametreleri ile bulunur
	 * 
	 * @param banRefNo
	 * @param usufructContent
	 * @return
	 */
	public static Usufruct getUsufructbyContentAndRefNo(String banRefNo, String usufructContent) throws KSPException {
		Session session = null;
		Usufruct my = null;
		Iterator iter = null;
		try {

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select usufruct from Usufruct as usufruct where usufruct.banRefNo =:banRefNo and usufruct.usufructContent =:usufructContent");
			query.setParameter("banRefNo", banRefNo);
			query.setParameter("usufructContent", usufructContent);
			iter = query.iterate();

			if (iter.hasNext()) {
				my = (Usufruct) iter.next();
				return my;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}

		return my;
	}

	/**
	 * Yasak referansı ve contente ilişkin intifa listesini iletir.
	 * 
	 * @param banRefNo
	 * @param usufructContent
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<Usufruct> getUsufructsByRefNoContent(String banRefNo, String usufructContent) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Usufruct> query = session.createQuery("select usufruct from Usufruct as usufruct where usufruct.banRefNo =:benRefNo and usufruct.usufructContent =:usufructContent");
			query.setParameter("benRefNo", banRefNo);
			query.setParameter("usufructContent", usufructContent);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * Usufruct objesini aşağıdaki kriterlere göre bularak geri döndürür.. İlgili objeyi bulamazsa null döner.
	 * 
	 * @param ownerMbrIdOid
	 * @param ownerAccIdOid
	 * @param usufructMbrIdOid
	 * @param usufructAccIdOid
	 * @param dueDate
	 * @param usufructContent
	 * @return
	 * @throws KSPException
	 */
	public static Usufruct getUsufruct(String ownerMbrIdOid, String ownerAccIdOid, String usufructMbrIdOid, String usufructAccIdOid, String dueDate,
			String usufructContent) throws KSPException {
		Session session = null;
		List list = null;

		try {

			String condition = "select usufruct from Usufruct as usufruct where " +
					" usufruct.usufructMbrIdOid =:usufructMbrIdOid and " +
					" usufruct.usufructAccNoOid =:usufructAccNoOid and " +
					" usufruct.ownerMbrIdOid =:ownerMbrIdOid and " +
					" usufruct.usufructContent =:usufructContent and " +
					" usufruct.ownerAccNoOid =:ownerAccNoOid ";

			if (!dueDate.equals(""))
				condition = condition + " and usufruct.dueDate=to_date(:dueDate,'YYYYMMDD')";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(condition);

			query.setParameter("usufructMbrIdOid", usufructMbrIdOid);
			query.setParameter("usufructAccNoOid", usufructAccIdOid);
			query.setParameter("usufructContent", usufructContent);
			query.setParameter("ownerAccNoOid", ownerAccIdOid);
			query.setParameter("ownerMbrIdOid", ownerMbrIdOid);

			if (!dueDate.equals(""))
				query.setParameter("dueDate", dueDate);

			query.setMaxResults(1);
			list = query.list();

			if (list.size() == 1) {
				return (Usufruct) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	public static SP getInvestorByAccOid(String accOid) throws KSPException {
		SP invSp = new SP();
		invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
		invSp.put("ACC_OID", accOid);

		return ServiceExecuter.execute(invSp);
	}
	
	public static boolean isAmountEqualsZero(String amount) {
		return StringUtils.isNotEmpty(amount) && new BigDecimal(amount).compareTo(BigDecimal.ZERO) == 0;
	}
	
}