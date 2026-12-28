package tr.com.mkk.ksp.securities;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDefLog;

/**
 * Ektanım kod tanımlama işlemlerinin bulunduğu sınıf
 */
@Component(name = MksComponent.Securities)
public class TM14 {

	/**
	 * 
	 * silme işlemi için kontrol yapılır
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void deleteAddDefValidator(SP spin) throws KSPException {

		if (spin.get("EKTANIMKODU") == null) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Tanımsız Ektanım kodu");
		}
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_DELETE_SEC_ADDDEFF <br>
	 * <b>Amac: </b>Kıymet ektanım silme işlemi için yazılmış bir servistir.
	 * <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM14 Ek Tanım Kodunun
	 * Tanımlaması <br>
	 * <b>Input: </b>EKTANIMKODU, SENDER_TYPE, TYPE, PURPOSE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_DELETE_SEC_ADDDEFF, validatorMethod = "deleteAddDefValidator")
	public SP deleteAddDef(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			/**
			 * Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
			 * input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			 * output:ADD_DEF_CODE_OID,IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,
			 * TESCIL,BAN_REF_NO,ACIKLAMA
			 */

			SP addDefCodeSP = new SP();
			SP addDefCodeSPout = null;
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", spin.getAsString("EKTANIMKODU"));
			addDefCodeSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			addDefCodeSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			addDefCodeSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", KSPConstants.MKK_CODE);

			addDefCodeSPout = SecuritiesUtil.validateAddDefCode(addDefCodeSP);
			if (addDefCodeSPout.isEmpty()) {
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { spin.getAsString("EKTANIMKODU") });
			}
			addDefCodeSP.putAll(addDefCodeSPout);

			// o ektanım ile ilgili bakiye varsa cekilir
			SP balanceSp = new SP();
			balanceSp.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			balanceSp.put("ADD_DEF_CODE_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			balanceSp = ServiceExecuter.execute(balanceSp);

			if (balanceSp.existsKey("OID")) {
				throw new KSPException(ErrorConstants.TM08_errorCode,
						"Ek tanım kodu ile ilişkili sistemde bakiyeler bulunmaktadır işlem yapılamaz. ");
			}

			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen
			 * talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP instructionControl = new SP();
			instructionControl.put("MKK_INST_SEC_ADD_DEF_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			instructionControl.put("MKK_INST_TYPE", "I");

			instructionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			instructionControl = ServiceExecuter.execute(instructionControl);

			if (!instructionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına bakiye mevcut olmamalıdır.");
			}

			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen
			 * talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP transactionControl = new SP();
			transactionControl.put("MKK_INST_SEC_ADD_DEF_OID", addDefCodeSP.getAsString("ADD_DEF_CODE_OID"));
			transactionControl.put("MKK_INST_TYPE", "T");

			transactionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			transactionControl = ServiceExecuter.execute(transactionControl);

			if (!transactionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, "isin, mic adına hareket mevcut olmamalıdır.");
			}

			SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(addDef);
				session.refresh(addDef);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			addDef.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(addDef);
			session.flush();

			SecAdditionalDefLog defsLog = new SecAdditionalDefLog();
			defsLog.setAddDefCodeOid(addDef.getObjid());
			defsLog.setAddDefCode(addDef.getAddDefCode());
			defsLog.setOpenCloseFlag(addDef.getOpenCloseFlag());
			defsLog.setBearNominee(addDef.getBearNominee());
			defsLog.setUsufruct(addDef.getUsufruct());
			defsLog.setContext(addDef.getContext());
			defsLog.setBanStat(addDef.getBanStat());
			defsLog.setBanRefNo(addDef.getBanRefNo());
			defsLog.setAddDefDesc(addDef.getAddDefDesc());
			defsLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			defsLog.setMsgTypeOid(spin.getAsString("MSG_FUNCTION_OID"));
			defsLog.setMsgPurpose("D");
			defsLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(defsLog);
			session.flush();
			
			// Remove object from cache 
			CacheHelper.removeDBObject(SecAdditionalDef.class.getName(), addDef.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * güncelleme kontrolü
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateAddDefValidator(SP spin) throws KSPException {

		if (spin.get("EKTANIMKODU") == null) {
			throw new KSPException(ErrorConstants.H014_errorCode, "Tanımsız Ektanım kodu");
		}
		else if (spin.get("ACIKLAMA") == null) {
			throw new KSPException(ErrorConstants.TM427_errorCode, "Tanımsız ACIKLAMA");
		}
		else if (spin.get("HALKAACIKLIKDURUMU") == null
				|| !(spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_OPEN)
						|| spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_CLOSE)
						|| spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_X))) {
			throw new KSPException(ErrorConstants.F015_errorCode, "Tanımsız HALKAACIKLIKDURUMU");
		}
		// Halka Açık/Kapalı kısım X (Hak Kullanım işlemleri) ise;
		// diğer bütün alanların boş olmalıdır. Hata kodu = “F068”
		if (spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_X)) {

			if (!(spin.getAsString("BAGLAM").equals("")
					&& spin.getAsString("NAMA_HAMILINE").equals(""))) {
				throw new KSPException(ErrorConstants.F068_errorCode, "HALKAACIKLIKDURUMU  X iken diğer alanlar boş bırakılmalıdır.");
			}
		}

		// halka acıklık durumu kapalı ise baglam zorunlu
		if (spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_CLOSE)) {
			if (spin.existsKey("BAGLAM")
					&& !(spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_VAR)
							|| spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_YOK))) {
				throw new KSPException(ErrorConstants.F010_errorCode, "Tanımsız BAGLAM");
			}
		}
		else if ((spin.get("NAMA_HAMILINE") == null
				|| !(spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_HAMILINE)
						|| spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_NAMA)))
				&& spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_CLOSE)) {
			throw new KSPException(ErrorConstants.TM426_errorCode, "Tanımsız NAMA HAMİLİNE");
		}

		else if (spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_VAR) &&
				!spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_NAMA)) {
			throw new KSPException(ErrorConstants.H082_errorCode, "Bağlam Var ise NAMA Seçilmelidir!");
		}

		else if (spin.get("ORDER_INDEX") == null) {
			throw new KSPException(ErrorConstants.M079_errorCode, "Tanımsız ORDER INDEX");
		}

	}

	/**
	 * <b>Servis adi: </b>SECURITIES_NEW_SEC_ADDDEFF <br>
	 * <b>Amac: </b>Kıymet ektanım güncelleme işlemi için yazılmış bir
	 * servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM14 Ek Tanım Kodunun
	 * Tanımlaması <br>
	 * <b>Input: </b>EKTANIMKODU, HALKAACIKLIKDURUMU, BAGLAM,
	 * NAMA_HAMILINE,INTIFA_KAPSAMI, YASAKLILIKDURUMU, YASAKLILIKREFERANSDURUMU,
	 * ACIKLAMA, SENDER_TYPE, TYPE <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_SEC_ADDDEFF, validatorMethod = "updateAddDefValidator")
	public SP updateAddDef(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			/**
			 * Ek Tanım, tanımlı olmalıdır. Hata kodu= “H014”
			 * input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			 * output:ADD_DEF_CODE_OID,IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,
			 * TESCIL,BAN_REF_NO,ACIKLAMA
			 */

			SP addDefCodeSP = new SP();
			SP addDefCodeSPout = null;
			addDefCodeSP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			addDefCodeSP.put("ADD_DEF_CODE", spin.getAsString("EKTANIMKODU"));
			addDefCodeSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			addDefCodeSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			addDefCodeSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			addDefCodeSP.put("SENDER_RECEIVER", KSPConstants.SENDER);
			addDefCodeSP.put("MBR_ID", KSPConstants.MKK_CODE);

			addDefCodeSPout = SecuritiesUtil.validateAddDefCode(addDefCodeSP);
			addDefCodeSP.putAll(addDefCodeSPout);

			SecAdditionalDef defs = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(defs);
				session.refresh(defs);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			defs.setAddDefCode(spin.getAsString("EKTANIMKODU"));
			defs.setOpenCloseFlag(spin.getAsString("HALKAACIKLIKDURUMU"));
			defs.setBearNominee(spin.getAsString("NAMA_HAMILINE"));
			defs.setUsufruct(spin.getAsString("INTIFA_KAPSAMI"));
			defs.setContext(spin.getAsString("BAGLAM"));

			if (spin.existsKey("YASAKLILIKDURUMU"))
				defs.setBanStat(spin.getAsString("YASAKLILIKDURUMU"));

			if (spin.existsKey("YASAKLILIKREFERANSDURUMU"))
				defs.setBanRefNo(spin.getAsString("YASAKLILIKREFERANSDURUMU"));
			defs.setAddDefDesc(spin.getAsString("ACIKLAMA"));

			session.update(defs);

			SecAdditionalDefLog defsLog = new SecAdditionalDefLog();
			defsLog.setAddDefCodeOid(defs.getObjid());
			defsLog.setAddDefCode(spin.getAsString("EKTANIMKODU"));
			defsLog.setOpenCloseFlag(spin.getAsString("HALKAACIKLIKDURUMU"));
			defsLog.setBearNominee(spin.getAsString("NAMA_HAMILINE"));
			defsLog.setUsufruct(spin.getAsString("INTIFA_KAPSAMI"));
			defsLog.setContext(spin.getAsString("BAGLAM"));

			if (spin.existsKey("YASAKLILIKDURUMU"))
				defsLog.setBanStat(spin.getAsString("YASAKLILIKDURUMU"));

			if (spin.existsKey("YASAKLILIKREFERANSDURUMU"))
				defsLog.setBanRefNo(spin.getAsString("YASAKLILIKREFERANSDURUMU"));
			defsLog.setAddDefDesc(spin.getAsString("ACIKLAMA"));
			defsLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			defsLog.setMsgTypeOid(spin.getAsString("MSG_FUNCTION_OID"));
			defsLog.setMsgPurpose("U");
			defsLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(defsLog);
			session.flush();
			
			// Put new object to cache 
			CacheHelper.putDBObject(SecAdditionalDef.class.getName(), defs, defs.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * ekleme kontrolü
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void newAddDefValidator(SP spin) throws KSPException {

		if (spin.get("ACIKLAMA") == null) {
			throw new KSPException(ErrorConstants.TM427_errorCode, "Tanımsız ACIKLAMA");
		}
		else if (spin.get("HALKAACIKLIKDURUMU") == null
				|| !(spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_OPEN)
						|| spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_CLOSE)
						|| spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_X))) {
			throw new KSPException(ErrorConstants.F015_errorCode, "Tanımsız HALKAACIKLIKDURUMU");
		}
		else if (spin.get("ORDER_INDEX") == null) {
			throw new KSPException(ErrorConstants.M079_errorCode, "Tanımsız ORDER INDEX");
		}
		// halka acıklık durumu hak kullanım degil ise
		if (spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_CLOSE)) {
			if (spin.existsKey("BAGLAM")
					&& !(spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_VAR)
							|| spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_YOK))) {
				throw new KSPException(ErrorConstants.F010_errorCode, "Tanımsız BAGLAM");
			}

			else if (spin.get("NAMA_HAMILINE") == null
					|| !(spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_HAMILINE)
							|| spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_NAMA))) {
				throw new KSPException(ErrorConstants.TM426_errorCode, "Tanımsız NAMA HAMİLİNE");
			}
			else if (spin.getAsString("BAGLAM").equals(SecuritiesConstants.ADD_DEF_CODE_BAGLAM_VAR) &&
					!spin.getAsString("NAMA_HAMILINE").equals(SecuritiesConstants.ADD_DEF_CODE_NAMA)) {
				throw new KSPException(ErrorConstants.H082_errorCode, "Bağlam Var ise NAMA Seçilmelidir!");
			}

		}

	}

	/**
	 * <b>Servis adi: </b>SECURITIES_NEW_SEC_ADDDEFF <br>
	 * <b>Amac: </b>Kıymet ektanım ekleme işlemi için yazılmış bir servistir.
	 * <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM14 Ek Tanım Kodunun
	 * Tanımlaması <br>
	 * <b>Input: </b>EKTANIMKODU, HALKAACIKLIKDURUMU, BAGLAM,
	 * NAMA_HAMILINE,INTIFA_KAPSAMI, YASAKLILIKDURUMU, YASAKLILIKREFERANSDURUMU,
	 * ACIKLAMA <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_SEC_ADDDEFF, validatorMethod = "newAddDefValidator")
	public SP newAddDef(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();

			SecAdditionalDef defs = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

			if (!(defs == null)) {
				throw new KSPException(ErrorConstants.H013_errorCode, "Ek tanım kodu tanımlı olmamalıdır. ");
			}
			else {
				defs = new SecAdditionalDef();
			}

			// Halka Açık/Kapalı kısım X (Hak Kullanım işlemleri) ise;
			// diğer bütün alanların boş olmalıdır. Hata kodu = “F063”
			if (spin.getAsString("HALKAACIKLIKDURUMU").equals(SecuritiesConstants.ADD_DEF_CODE_PUBLICITY_X)) {

				if (!(spin.getAsString("BAGLAM").equals("")
						&& spin.getAsString("NAMA_HAMILINE").equals(""))) {
					throw new KSPException(ErrorConstants.F068_errorCode, "HALKAACIKLIKDURUMU  X iken diğer alanlar boş bırakılmalıdır.");
				}
			}

			defs.setAddDefCode(spin.getAsString("EKTANIMKODU"));
			defs.setOpenCloseFlag(spin.getAsString("HALKAACIKLIKDURUMU"));
			defs.setBearNominee(spin.getAsString("NAMA_HAMILINE"));
			defs.setUsufruct(spin.getAsString("INTIFA_KAPSAMI"));
			if (spin.existsKey("BAGLAM"))
				defs.setContext(spin.getAsString("BAGLAM"));

			if (spin.existsKey("YASAKLILIKDURUMU"))
				defs.setBanStat(spin.getAsString("YASAKLILIKDURUMU"));

			if (spin.existsKey("YASAKLILIKREFERANSDURUMU"))
				defs.setBanRefNo(spin.getAsString("YASAKLILIKREFERANSDURUMU"));
			defs.setAddDefDesc(spin.getAsString("ACIKLAMA"));
			defs.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(defs);

			SecAdditionalDefLog defsLog = new SecAdditionalDefLog();
			defsLog.setAddDefCodeOid(defs.getObjid());
			defsLog.setAddDefCode(spin.getAsString("EKTANIMKODU"));
			defsLog.setOpenCloseFlag(spin.getAsString("HALKAACIKLIKDURUMU"));
			defsLog.setBearNominee(spin.getAsString("NAMA_HAMILINE"));
			defsLog.setUsufruct(spin.getAsString("INTIFA_KAPSAMI"));
			defsLog.setContext(spin.getAsString("BAGLAM"));

			if (spin.existsKey("YASAKLILIKDURUMU"))
				defsLog.setBanStat(spin.getAsString("YASAKLILIKDURUMU"));

			if (spin.existsKey("YASAKLILIKREFERANSDURUMU"))
				defsLog.setBanRefNo(spin.getAsString("YASAKLILIKREFERANSDURUMU"));
			defsLog.setAddDefDesc(spin.getAsString("ACIKLAMA"));
			defsLog.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			defsLog.setMsgTypeOid(spin.getAsString("MSG_FUNCTION_OID"));
			defsLog.setMsgPurpose("G");
			defsLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			session.save(defsLog);

			spout.put("ADD_DEF_CODE_OID", defs.getObjid());
			session.flush();
			
			// Put new object to cache 
			CacheHelper.putDBObject(SecAdditionalDef.class.getName(), defs, defs.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

}