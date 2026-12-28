package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_QUEUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MALIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_AUTH;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_TYPE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserAuth;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunctionEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrix;
import tr.com.mkk.ksp.accesscontrol.orm.MsgMbrMatrixEntries;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.accesscontrol.orm.MsgTypeEntries;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MsgFunctionUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgTypeModel;

/**
 * @author cparlak, ebitik
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */

@Component(name = MksComponent.AccessControl)
public class YT21 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_CREATE_MSG_PURPOSE <br>
	 * <b>Amac: </b>Yeni mesaj işlevi tanımlamada kullanılır.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	private static final String MESAJ_ISLEVI_IPTAL_TALEP_KAYDI_BULUNMAKTADIR = "Bu Mesaj işlevi için  iptal talep kaydı bulunmaktadır.";
	
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CREATE_MSG_PURPOSE)
	public SP createMsgAndPurpose(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgTypeCode = spin.get(PARAM_KEY_MSG_TYPE_CODE).toString();
			String msgTypeDesc = spin.get(PARAM_KEY_MSG_TYPE_DESC).toString();
			String msgPurposeCode = spin.get(PARAM_KEY_MSG_PURPOSE).toString().trim();
			String msgPurposeDesc = spin.get(PARAM_KEY_MSG_PURPOSE_DESC).toString();
			String messageOid = spin.get(PARAM_KEY_MESSAGE_OID).toString();
			BigDecimal priority = new BigDecimal(spin.getAsString(PARAM_KEY_PRIORITY));
			String processType = spin.getAsString(PARAM_KEY_PROCESS_TYPE);
			String islemQueue = spin.getAsString(PARAM_KEY_ISLEM_QUEUE);
			String mernisAuthorization = spin.getAsString(PARAM_KEY_MERNIS).equals("1") ? AccessControlConstants.YES_FLAG : AccessControlConstants.NO_FLAG;
			String maliyeAuthorization = spin.getAsString(PARAM_KEY_MALIYE).equals("1") ? AccessControlConstants.YES_FLAG : AccessControlConstants.NO_FLAG;

			MsgType msgType = new MsgTypeModel().findByMsgType(msgTypeCode);
			MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgTypeCode, msgPurposeCode);

			MsgTypeEntries msgTypeEntries = null;

			MsgFunctionEntries msgFuncEntries = null;

			msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(msgTypeCode, "");

			if (null != msgTypeEntries) {
				msgFuncEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgPurposeCode,
						AccessControlConstants.OP_ENTER);

			}
			/**
			 * Eğer aynı ismli daha önceden tanımlanmış bir mesaj fonksiyonu varsa ok
			 */
			if (msgType != null && msgFunc != null) {

				throw new KSPException(ErrorConstants.MF025_errorCode, "mesaj işlevi tanımlı olmamalıdır.");
			}
			/** Giriş durumunda kayıt varsa */
			if (msgFuncEntries != null) {
				throw new KSPException(ErrorConstants.MF35_errorCode, MESAJ_ISLEVI_IPTAL_TALEP_KAYDI_BULUNMAKTADIR);
			}
			/**
			 * Eğer giriş durumunda msgType entries tablosunda bir kayıt varsa buraya yeni kayıt oluşturma.
			 */
			if (priority.compareTo(new BigDecimal(1)) < 0 || priority.compareTo(new BigDecimal(100)) > 0)
				throw new KSPException(ErrorConstants.YT66_errorCode, "Öncelik alanı 1-100 arasında değerler içerebilir.");

			if (processType.equals(AccessControlConstants.PROCESS_TYPE_PARALLEL) && StringUtils.isBlank(islemQueue))
				throw new KSPException(ErrorConstants.YT67_errorCode, "İşlenme tipi paralel olan süreçlerde Özel Kuyruk bilgisi zorunludur.");

			// mesaj tipi yaratılıyor
			if (msgType == null) {

				if (msgTypeEntries == null) {
					msgTypeEntries = new MsgTypeEntries();
					msgTypeEntries.setOpType(AccessControlConstants.OP_ENTER);
					msgTypeEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
					msgTypeEntries.setMsgType(msgTypeCode);
					msgTypeEntries.setMsgTypeDesc(msgTypeDesc);
					msgTypeEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgTypeEntries.setEntranceDate(new MKKDateTime(true).toDateString());
					msgTypeEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
					msgTypeEntries.setEntranceMsg(messageOid);
					session.save(msgTypeEntries);
				}
				else {
					msgTypeEntries.setOpType(AccessControlConstants.OP_ENTER);
					msgTypeEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
					msgTypeEntries.setMsgType(msgTypeCode);
					msgTypeEntries.setMsgTypeDesc(msgTypeDesc);
					msgTypeEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgTypeEntries.setEntranceMsg(messageOid);
					session.update(msgTypeEntries);
				}
				session.flush();

				msgFuncEntries = new MsgFunctionEntries();
				msgFuncEntries.setMsgType(msgTypeEntries.getObjid());
				msgFuncEntries.setMsgFunction(msgPurposeCode);
				msgFuncEntries.setFunctionDesc(msgPurposeDesc);
				msgFuncEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgFuncEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgFuncEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgFuncEntries.setEntranceMsg(messageOid);
				msgFuncEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgFuncEntries.setOpType(AccessControlConstants.OP_ENTER);
				msgFuncEntries.setPriority(priority);
				msgFuncEntries.setProcessType(processType);
				msgFuncEntries.setQueueName(islemQueue);
				msgFuncEntries.setMernisQueryAllowed(mernisAuthorization);
				msgFuncEntries.setMaliyeQueryAllowed(maliyeAuthorization);
				session.save(msgFuncEntries);
				session.flush();
			}
			else {
				/** Msg function işlevi tanımlı olmamalıdır */
				if (msgFunc == null) {
					if (msgTypeEntries == null) {
						msgTypeEntries = new MsgTypeEntries();
						msgTypeEntries.setOpType(AccessControlConstants.OP_ENTER);
						msgTypeEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
						msgTypeEntries.setMsgType(msgTypeCode);
						msgTypeEntries.setMsgTypeDesc(msgTypeDesc);
						msgTypeEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						msgTypeEntries.setEntranceDate(new MKKDateTime(true).toDateString());
						msgTypeEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
						msgTypeEntries.setEntranceMsg(messageOid);
						session.save(msgTypeEntries);
						session.flush();
					}
					msgFuncEntries = new MsgFunctionEntries();
					msgFuncEntries.setMsgType(msgTypeEntries.getObjid());
					msgFuncEntries.setMsgFunction(msgPurposeCode);
					msgFuncEntries.setEntranceMsg(messageOid);
					msgFuncEntries.setFunctionDesc(msgPurposeDesc);
					msgFuncEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgFuncEntries.setEntranceDate(new MKKDateTime(true).toDateString());
					msgFuncEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
					msgFuncEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
					msgFuncEntries.setOpType(AccessControlConstants.OP_ENTER);
					msgFuncEntries.setPriority(priority);
					msgFuncEntries.setProcessType(processType);
					msgFuncEntries.setQueueName(islemQueue);
					msgFuncEntries.setMernisQueryAllowed(mernisAuthorization);
					msgFuncEntries.setMaliyeQueryAllowed(maliyeAuthorization);
					session.save(msgFuncEntries);
					session.flush();
				}
				else {
					throw new KSPException(ErrorConstants.MF025_errorCode, "mesaj işlevi tanımlı olmamalıdır.");
				}
			}
			MsgMbrMatrixEntries msgMbrMatrixEntries = null;

			int count = spin.getSize(PARAM_KEY_USER_AUTH);
			for (int i = 0; i < count; i++) {
				MbrUserType mbrUserType = CacheHelper.getCacheByOid(spin.getAsString(PARAM_KEY_USER_AUTH, i, "VALUE"), MbrUserType.class);

				msgMbrMatrixEntries = new MsgMbrMatrixEntries();
				msgMbrMatrixEntries.setUserType(mbrUserType.getUserMbrType());
				msgMbrMatrixEntries.setMsgFunction(msgFuncEntries);
				msgMbrMatrixEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgMbrMatrixEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgMbrMatrixEntries.setOpType(AccessControlConstants.OP_ENTER);
				msgMbrMatrixEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgMbrMatrixEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgMbrMatrixEntries.setEntranceMsg(messageOid);
				EntityUtil.saveOrUpdateEntity(msgMbrMatrixEntries);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER <br>
	 * <b>Amac: </b>Mesaj işlevini günceller. Cache'i tetikler. Asil yapilan is ACCESS_CONTROL_UPDATE_MSG_PURPOSE servisinin yeni transaction'da cagrilmasi ve guncellenen tablo uzerinde cache'in
	 * tazelenmesidir. Yeni transaction icinde cagrilmayan ACCESS_CONTROL_UPDATE_MSG_PURPOSE servisi sonrasinda cache tazelendiginde, servisin transaction'i tamamlanmamis oldugundan cache'teki veriler
	 * guncel olmayacaktir.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_MSG_PURPOSE_MODIFICATION_DISPATCHER)
	public SP accessControlMsgPurposeModificationDispatcher(SP spin)
			throws KSPException {

		String modificationType = spin.getAsString("MODIFICATION_TYPE");
		if (modificationType.equals("CREATE"))
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_CREATE_MSG_PURPOSE);
		else if (modificationType.equals("UPDATE"))
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MSG_PURPOSE);
		else if (modificationType.equals("DELETE"))
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_MSG_PURPOSE);

		ServiceExecuter.executeInNewTx(spin);

		return null;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_UPDATE_MSG_PURPOSE <br>
	 * <b>Amac: </b>Mesaj işlevini günceller.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_MSG_PURPOSE)
	public SP updateMsgAndPurpose(SP spin) throws KSPException {
		SP spout = new SP();
		String msgTypeCode = spin.getAsString(PARAM_KEY_MSG_CODE);
		String msgDesc = spin.getAsString(PARAM_KEY_MSG_DESC);
		String msgFunctionCode = spin.getAsString(PARAM_KEY_MSG_FUNCTION);
		String funcDesc = spin.getAsString("MSG_FUNCTION_DESC");
		String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		BigDecimal priority = new BigDecimal(spin.getAsString(PARAM_KEY_PRIORITY));
		String processType = spin.getAsString(PARAM_KEY_PROCESS_TYPE);
		String islemQueue = spin.getAsString(PARAM_KEY_ISLEM_QUEUE);
		String mernisAuthorization = spin.getAsString(PARAM_KEY_MERNIS).equals("1") ? AccessControlConstants.YES_FLAG : AccessControlConstants.NO_FLAG;
		String maliyeAuthorization = spin.getAsString(PARAM_KEY_MALIYE).equals("1") ? AccessControlConstants.YES_FLAG : AccessControlConstants.NO_FLAG;
		Session session = null;
		try {
			session= HibernateUtil.getSession();
			
			/** Mesaj kodunun tanımlı olup olmadığı kontrol ediliyor */
			MsgType msgType = new MsgTypeModel().findByMsgType(msgTypeCode);

			if (msgType == null) {
				throw new KSPException(ErrorConstants.MF09_errorCode, "Mesaj kodu  tanımlı olmalıdır.", new String[] { msgTypeCode });
			}

			MsgFunction msgFunction = AccessControlUtil.getDefinedMsgFuncType(msgType.getMsgType(), msgFunctionCode);

			/** Mesaj işlevi tanımlı olmalıdır */
			if (null == msgFunction) {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Mesaj İşlevi tanımlı olmalıdır.");
			}

			MsgFunctionEntries msgFuncEntries = null;

			if (priority.compareTo(new BigDecimal(1)) < 0 || priority.compareTo(new BigDecimal(100)) > 0)
				throw new KSPException(ErrorConstants.YT66_errorCode, "Öncelik alanı 1-100 arasında değerler içerebilir.");

			if (processType.equals(AccessControlConstants.PROCESS_TYPE_PARALLEL) && StringUtils.isBlank(islemQueue))
				throw new KSPException(ErrorConstants.YT67_errorCode, "İşlenme tipi paralel olan süreçlerde Özel Kuyruk bilgisi zorunludur.");

			MsgTypeEntries msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(msgTypeCode, "");

			if (null != msgTypeEntries) {
				msgFuncEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode,
						AccessControlConstants.OP_UPDATE);
				/** Giriş durumunda kayıt kontrolu */
				if (null != msgFuncEntries) {
					throw new KSPException(ErrorConstants.MF36_errorCode, "Bu Mesaj işlevi için  güncelleme talep kaydı bulunmaktadır.");
				}
				msgFuncEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode, AccessControlConstants.OP_CANCEL);
				/** Giriş durumunda kayıt kontrolu */
				if (null != msgFuncEntries) {
					throw new KSPException(ErrorConstants.MF36_errorCode, "Bu Mesaj işlevi için  güncelleme talep kaydı bulunmaktadır.");
				}
			}

			/** Eğer sadece msgType varsa */
			if (msgTypeEntries != null) {
				if (StringUtils.isNotBlank(msgDesc))
					msgTypeEntries.setMsgTypeDesc(msgDesc);
				session.saveOrUpdate(msgTypeEntries);

				msgFuncEntries = new MsgFunctionEntries();
				msgFuncEntries.setFunctionDesc(funcDesc);
				msgFuncEntries.setMsgFunction(msgFunction.getMsgFunction());
				msgFuncEntries.setMsgFunctionOid(msgFunction.getObjid());
				msgFuncEntries.setMsgType(msgTypeEntries.getObjid());
				msgFuncEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgFuncEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgFuncEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgFuncEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgFuncEntries.setOpType(AccessControlConstants.OP_UPDATE);
				msgFuncEntries.setEntranceMsg(messageOid);
				msgFuncEntries.setPriority(priority);
				msgFuncEntries.setProcessType(processType);
				msgFuncEntries.setQueueName(islemQueue);
				msgFuncEntries.setMernisQueryAllowed(mernisAuthorization);
				msgFuncEntries.setMaliyeQueryAllowed(maliyeAuthorization);
				session.save(msgFuncEntries);
				session.flush();
			}
			/**
			 * Eğer her ikiside yoksa iki tabloyada sıfırdan oluştur. yada msgType yoksa(Bu yoksa msgFunc da yoktur zaten)
			 */
			else {

				msgType = new MsgTypeModel().findByMsgType(msgTypeCode);
				msgTypeEntries = new MsgTypeEntries();
				msgTypeEntries.setMsgType(msgType.getMsgType());
				msgTypeEntries.setMsgTypeOid(msgType.getObjid());
				msgTypeEntries.setMsgTypeDesc(msgDesc);
				msgTypeEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgTypeEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgTypeEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgTypeEntries.setOpType(AccessControlConstants.OP_UPDATE);
				msgTypeEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgTypeEntries.setEntranceMsg(messageOid);
				session.save(msgTypeEntries);
				session.flush();

				// işlev adı güncelleniyor
				MsgFunction msgFunc = AccessControlUtil.getDefinedMsgFuncType(msgTypeCode, msgFunctionCode);
				msgFuncEntries = new MsgFunctionEntries();
				msgFuncEntries.setFunctionDesc(funcDesc);
				msgFuncEntries.setMsgFunction(msgFunc.getMsgFunction());
				msgFuncEntries.setMsgFunctionOid(msgFunc.getObjid());
				msgFuncEntries.setMsgType(msgTypeEntries.getObjid());
				msgFuncEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgFuncEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgFuncEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgFuncEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgFuncEntries.setOpType(AccessControlConstants.OP_UPDATE);
				msgFuncEntries.setEntranceMsg(messageOid);
				msgFuncEntries.setPriority(priority);
				msgFuncEntries.setProcessType(processType);
				msgFuncEntries.setQueueName(islemQueue);
				msgFuncEntries.setMernisQueryAllowed(mernisAuthorization);
				msgFuncEntries.setMaliyeQueryAllowed(maliyeAuthorization);
				session.save(msgFuncEntries);
				session.flush();
			}

			// ilk başta msg mbr matrix de bulunanan ilgili msg code ve purpose
			// una ait kayıtlar bulunur
			List<?> list = AccessControlUtil.getMsgMbrMatrixEntries(msgTypeEntries.getObjid(), msgFunctionCode);

			// ilgili mesaja yetkisi olan usertip'leri listeye doldurulur
			ArrayList<String> listUserType = new ArrayList<>();
			for (int k = 0; k < list.size(); k++) {
				MsgMbrMatrixEntries matrix1 = (MsgMbrMatrixEntries) list.get(k);
				listUserType.add(k, String.valueOf(matrix1.getUserType()));
			}
			// mesaj yetkisinin kime verildiği veya kimden alındığı anlaşılır

			// mesaj yetkisi alındıysa ilgili kayıt silinir, mesaj yetkisi
			// verildiyse yeni kayıt oluşturulur.
			ArrayList<String> newlistUserType = new ArrayList<>();
			MsgMbrMatrixEntries msgMbrMatrixEntries = null;
			int count = spin.getSize(PARAM_KEY_USER_AUTH);
			for (int i = 0; i < count; i++) {
				MbrUserType mbrUserType = CacheHelper.getCacheByOid(spin.getAsString(PARAM_KEY_USER_AUTH, i, "VALUE"), MbrUserType.class);
				// kaydı ekle
				if (!listUserType.contains(mbrUserType.getUserMbrType())) {
					msgMbrMatrixEntries = new MsgMbrMatrixEntries();
					msgMbrMatrixEntries.setUserType(mbrUserType.getUserMbrType());
					msgMbrMatrixEntries.setMsgFunction(msgFuncEntries);
					msgMbrMatrixEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					msgMbrMatrixEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
					msgMbrMatrixEntries.setOpType(AccessControlConstants.OP_UPDATE);
					msgMbrMatrixEntries.setEntranceDate(new MKKDateTime(true).toDateString());
					msgMbrMatrixEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
					msgMbrMatrixEntries.setEntranceMsg(messageOid);
					EntityUtil.saveOrUpdateEntity(msgMbrMatrixEntries);

					newlistUserType.add(mbrUserType.getUserMbrType());
				}
			}

			for (String userType : listUserType) { // kaydı sil
				if (!newlistUserType.contains(userType)) {
					deleteAuthorityByUserTypeEntries(userType, msgFunctionCode, msgTypeCode);
					msgMbrMatrixEntries = getUserTypeEntriesMsgFunction(msgFunctionCode, userType, msgTypeCode);
					if (msgMbrMatrixEntries != null) {
						msgMbrMatrixEntries.setRecordStatus(KSPConstants.STATUS_DELETED);
						EntityUtil.saveOrUpdateEntity(msgMbrMatrixEntries);
					}
				}
			}
			
			session.flush();
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DELETE_MSG_PURPOSE <br>
	 * <b>Amac: </b>Mesaj işlevini siler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_MSG_PURPOSE)
	public SP deleteMsgAndPurPose(SP spin) throws KSPException {
		SP spout = new SP();
		String msgTypeCode = spin.getAsString(PARAM_KEY_MSG_CODE);// ekrandan silinmek istenen mesaj kodu ve msgFunction alınıyor.
		String msgFunctionCode = spin.getAsString(PARAM_KEY_MSG_FUNCTION);
		String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		try {
			Session session = HibernateUtil.getSession();
			MsgType msgType = new MsgTypeModel().findByMsgType(msgTypeCode);
			MsgFunction msgFunction = AccessControlUtil.getDefinedMsgFuncType(msgTypeCode, msgFunctionCode);
			if (msgType == null) {// gerekli
				throw new KSPException(ErrorConstants.MF09_errorCode, "Mesaj kodu  tanımlı olmalıdır.", new String[] { msgTypeCode });
			}

			if (null == msgFunction) {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Mesaj İşlevi tanımlı olmalıdır.");
			}

			Query<?> query = session.createSQLQuery("select pgf.msg_purpose from MKK_MENU_PAGES  pgf where pgf.msg_type = :msgType and pgf.msg_purpose = :msgPurpose and record_status = 'A' " +
					" union all select pgmf.msg_purpose from MKK_MENU_PAGE_FUNCS  pgmf where pgmf.msg_type = :msgType and pgmf.msg_purpose = :msgPurpose and record_status = 'A' ");

			query.setParameter("msgType", msgTypeCode);
			query.setParameter("msgPurpose", msgFunction.getMsgFunction());

			/**
			 * Bu işlemi yani menuye bağlılığı silme onayı sırasında da kontrol etmelisin.
			 */
			if (!query.list().isEmpty()) {// gerekli
				throw new KSPException(ErrorConstants.MF30_errorCode, "Menuye baglanmis kaydi silemezsiniz.");
			}
			/** Aktif bildirim kuralı olmamalıdır. */
			SP notSp = new SP();
			notSp.put("MSG_FUNCTION_OID", msgFunction.getObjid());
			notSp.setServiceName(MksServiceEnum.NOTIFICATION_IS_MSG_FUNCTION_HAS_RULE);
			notSp = ServiceExecuter.execute(notSp);

			if (notSp.get("IS_EXIST").toBoolean()) {
				throw new KSPException(ErrorConstants.MF34_errorCode, "Aktif olan bildirim kuralı tanımlı olmamalıdır. Önce Bildirim kuralını siliniz.");
			}

			MsgTypeEntries msgTypeEntries = AccessControlUtil.getDefinedMsgTypeEntries(msgTypeCode, "");

			MsgFunctionEntries msgFunctionEntries = null;
			if (null != msgTypeEntries)
				msgFunctionEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode, AccessControlConstants.OP_CANCEL);
			/** Giriş durumunda kayıt olmamalıdır. */

			if (null != msgFunctionEntries) {
				throw new KSPException(ErrorConstants.MF37_errorCode, MESAJ_ISLEVI_IPTAL_TALEP_KAYDI_BULUNMAKTADIR);
			}
			if (null != msgTypeEntries)
				msgFunctionEntries = new MsgFunctionUtil().getMsgFunctionEntriesByMsgTypeFuncCode(msgTypeEntries.getObjid(), msgFunctionCode, AccessControlConstants.OP_UPDATE);
			/** Giriş durumunda kayıt olmamalıdır. */

			if (null != msgFunctionEntries) {
				throw new KSPException(ErrorConstants.MF37_errorCode, MESAJ_ISLEVI_IPTAL_TALEP_KAYDI_BULUNMAKTADIR);
			}

			/**
			 * Eğer entries tablosunda bu kayda ilişkin bir kayıt yoksa. update durumunda bir kayıt oluşturulur.
			 */
			if (null == msgTypeEntries) {

				msgTypeEntries = new MsgTypeEntries();
				msgTypeEntries.setMsgType(msgType.getMsgType());
				msgTypeEntries.setMsgTypeDesc(msgType.getMsgTypeDesc());
				msgTypeEntries.setMsgTypeOid(msgType.getObjid());
				msgTypeEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgTypeEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgTypeEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgTypeEntries.setOpType(AccessControlConstants.OP_UPDATE);
				msgTypeEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgTypeEntries.setEntranceMsg(messageOid);
				session.save(msgTypeEntries);
				session.flush(); 
			}
			/** FunctionEntries tablosuna silme durumunda bir kayıt atılıyor. */
			msgFunctionEntries = new MsgFunctionEntries();
			msgFunctionEntries.setOpType(AccessControlConstants.OP_CANCEL);
			msgFunctionEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
			msgFunctionEntries.setMsgType(msgTypeEntries.getObjid());
			msgFunctionEntries.setMsgFunctionOid(msgFunction.getObjid());
			msgFunctionEntries.setMsgFunction(msgFunction.getMsgFunction());
			msgFunctionEntries.setFunctionDesc(msgFunction.getFunctionDesc());
			msgFunctionEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			msgFunctionEntries.setEntranceMsg(messageOid);
			msgFunctionEntries.setEntranceDate(new MKKDateTime(true).toDateString());
			msgFunctionEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
			msgFunctionEntries.setPriority(msgFunction.getPriority());
			msgFunctionEntries.setProcessType(msgFunction.getProcessType());
			msgFunctionEntries.setQueueName(msgFunction.getQueueName());
			msgFunctionEntries.setMernisQueryAllowed(msgFunction.getMernisQueryAllowed());
			msgFunctionEntries.setMaliyeQueryAllowed(msgFunction.getMaliyeQueryAllowed());
			session.save(msgFunctionEntries);
			session.flush();

			/**
			 * ilgili msgfunction için önceden tanımlanmış kayıtları msgauth tablosundan alıp entries tablosuna silme durumunda atıyoruz.
			 */
			List<?> msgMbrMatrixList = AccessControlUtil.getMsgMbrMatrix(msgTypeCode, msgFunctionCode);
			MsgMbrMatrixEntries msgMbrMatrixEntries = null;
			MsgMbrMatrix matrix = null;
			for (int i = 0; i < msgMbrMatrixList.size(); i++) {
				matrix = (MsgMbrMatrix) msgMbrMatrixList.get(i);
				msgMbrMatrixEntries = new MsgMbrMatrixEntries();
				msgMbrMatrixEntries.setUserType(matrix.getUserType());
				msgMbrMatrixEntries.setMsgFunction(msgFunctionEntries);
				msgMbrMatrixEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				msgMbrMatrixEntries.setOpStat(AccessControlConstants.STATUS_ENTER);
				msgMbrMatrixEntries.setOpType(AccessControlConstants.OP_CANCEL);
				msgMbrMatrixEntries.setEntranceDate(new MKKDateTime(true).toDateString());
				msgMbrMatrixEntries.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				msgMbrMatrixEntries.setEntranceMsg(messageOid);
				EntityUtil.saveOrUpdateEntity(msgMbrMatrixEntries);
			}
			
			session.flush();
			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,  KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return spout;
	}
	
	/**
	 * Kullanıcı tipi, mesaj işlevi ve mesaj tipine göre ilgili kayıtları MSG_USERTYPE_AUTH_ENTRIES tablosundan siler.
	 * 
	 * @param userType
	 * @param msgFunction
	 * @param msgType
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private static void deleteAuthorityByUserTypeEntries(String userType, String msgFunction, String msgType) throws KSPException {
		List<MbrUserAuth> mbrUserAuthList = null;
		MbrUserAuth mbrUserAuth = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select mbrAuth                                                               ");
			queryBuilder.append("  from MsgMbrMatrixEntries as matrix, MbrUser as mbrUser, MbrUserAuth mbrAuth ");
			queryBuilder.append(" where matrix.userType = mbrUser.mbrUserType.userMbrType                      ");
			queryBuilder.append("   and mbrAuth.mbrUser = mbrUser.objid                                        ");
			queryBuilder.append("   and matrix.msgFunction.msgType = mbrAuth.msgFunction.msgType.msgType       ");
			queryBuilder.append("   and matrix.msgFunction = mbrAuth.msgFunction                               ");
			queryBuilder.append("   and matrix.msgFunction.msgFunction=:msgFunction                            ");
			queryBuilder.append("   and matrix.userType=:userType                                              ");
			queryBuilder.append("   and matrix.msgFunction.msgType=:msgType                                    ");
			
			Query<MbrUserAuth> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFunction);
			query.setParameter(QUERY_PARAM_USER_TYPE, userType);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);

			mbrUserAuthList = query.list();
			for (int i = 0; i < mbrUserAuthList.size(); i++) {
				mbrUserAuth = mbrUserAuthList.get(i);
				mbrUserAuth.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(mbrUserAuth);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Verilen mesaj tipine,mesaj işlevi ve kullanıcı tipine göre MSG_USERTYPE_AUTH_ENTRIES tablosundan ilgili kayıtları getirir.
	 * 
	 * @param 	msgFunction
	 * @param 	userType
	 * @param 	msgType
	 * @return 	MsgMbrMatrixEntries
	 */
	@SuppressWarnings("unchecked")
	private static MsgMbrMatrixEntries getUserTypeEntriesMsgFunction(String msgFunction, String userType, String msgType) throws KSPException {
		MsgMbrMatrixEntries msgMbrMatrixEntries = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select matrix                                       ");
			queryBuilder.append("  from MsgMbrMatrixEntries as matrix                 ");
			queryBuilder.append(" where matrix.msgFunction.msgFunction =:msgFunction  ");
			queryBuilder.append("   and matrix.userType =:userType                    ");
			queryBuilder.append("   and matrix.msgFunction.msgType = :msgType         ");
			
			Query<MsgMbrMatrixEntries> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MSG_FUNCTION, msgFunction);
			query.setParameter(QUERY_PARAM_USER_TYPE, userType);
			query.setParameter(QUERY_PARAM_MSG_TYPE, msgType);
			
			List<MsgMbrMatrixEntries> msgMbrMatrixEntriesList = query.list();
			if (!msgMbrMatrixEntriesList.isEmpty()) {
				msgMbrMatrixEntries = msgMbrMatrixEntriesList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return msgMbrMatrixEntries;
	}

}