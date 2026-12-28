package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.internal.util.SerializationHelper;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.JointDeclaration;
import tr.com.mkk.ksp.account.orm.JointDeclarationEntry;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH140 implements KSPConstants,
		ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_LIST_JOINT_ENTRIES<br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_LIST_JOINT_ENTRIES)
	public static SP listJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		try {
			session = HibernateUtil.getSession();

			String mbrId = in.existsKey("MEMBER_ID") ? in.getAsString("MEMBER_ID") : "";
			String mbrIdOid = in.existsKey("MBR_ID_OID") ? in.getAsString("MBR_ID_OID") : "";
			String opType = in.existsKey("OP_TYPE") ? in.getAsString("OP_TYPE") : "";
			String opStat = in.existsKey("OP_STAT") ? in.getAsString("OP_STAT") : "";
			String isActive = in.existsKey("IS_ACTIVE") ? in.getAsString("IS_ACTIVE") : "";
			String reasonCodeOid = in.existsKey("REASON_CODE_OID") ? in.getAsString("REASON_CODE_OID") : "";
			String vergiNo = in.existsKey("VKN") ? in.getAsString("VKN") : "";
			String regNo = in.existsKey("SICIL_NO") ? in.getAsString("SICIL_NO") : "";
			String tckn = in.existsKey("TCKN") ? in.getAsString("TCKN") : "";
			String registryNoOid = in.existsKey("REGISTRY_NO_OID") ? in.getAsString("REGISTRY_NO_OID") : "";

			if (StringUtils.isBlank(mbrIdOid)) {
				Member member = AccountUtil.getMember(mbrId);
				mbrIdOid = member.getObjid();
			}

			StringBuilder jointEntry = new StringBuilder();
			jointEntry.append("select jde from JointDeclarationEntry jde where jde.mbrIdOid=:mbrIdOid ");

			if (StringUtils.isNotBlank(regNo) || StringUtils.isNotBlank(registryNoOid)) {
				jointEntry.append(" and jde.registryNoOid =:regNoOid ");
			}
			if (StringUtils.isNotBlank(tckn)) {
				jointEntry.append(" and jde.tckn =:tckn ");
			}
			if (StringUtils.isNotBlank(vergiNo)) {
				jointEntry.append(" and jde.vkn =:vkn ");
			}
			if (StringUtils.isNotBlank(opType)) {
				jointEntry.append(" and jde.opType=:opType ");
			}
			if (StringUtils.isNotBlank(opStat)) {
				jointEntry.append(" and  jde.opStat=:opStat ");
			}
			if (StringUtils.isNotBlank(isActive)) {
				jointEntry.append(" and  jde.isActive=:isActive ");
			}
			if (StringUtils.isNotBlank(reasonCodeOid)) {
				jointEntry.append(" and  jde.reasonCodeOid=:reasonCodeOid ");
			}

			Investor investor = null;
			if (StringUtils.isNotBlank(regNo)) {
				investor = AccountUtil.getInvestorByRegNo(regNo, null);
				if (investor == null)
					throw new KSPException(TM928_errorCode, " Sicil No MKK daki siciller arasinda bulunamamistir. ");
			}

			Query<?> query = session.createQuery(jointEntry.toString());
			if (StringUtils.isNotBlank(regNo))
				query.setParameter("regNoOid", investor.getObjid());
			else if (StringUtils.isNotBlank(registryNoOid))
				query.setParameter("regNoOid", registryNoOid);

			if (StringUtils.isNotBlank(tckn)) {
				query.setParameter("tckn", new BigDecimal(tckn));
			}
			if (StringUtils.isNotBlank(vergiNo)) {
				query.setParameter("vkn", vergiNo);
			}
			if (StringUtils.isNotBlank(opStat)) {
				query.setParameter("opStat", opStat);
			}
			if (StringUtils.isNotBlank(opType)) {
				query.setParameter("opType", opType);
			}
			if (StringUtils.isNotBlank(isActive)) {
				query.setParameter("isActive", isActive);
			}
			if (StringUtils.isNotBlank(reasonCodeOid)) {
				query.setParameter("reasonCodeOid", reasonCodeOid);
			}
			query.setParameter("mbrIdOid", mbrIdOid);

			Iterator aiIterator = query.iterate();
			int i = 0;
			for (Iterator iter = aiIterator; iter.hasNext();) {
				JointDeclarationEntry jde = (JointDeclarationEntry) iter.next();
				investor = getInvestor(jde.getRegistryNoOid(), null, null);

				out.put("TABLE", i, "OBJID", jde.getObjid());
				out.put("TABLE", i, "SICIL_NO", null != investor ? investor.getRegistryNo() + "" : "");
				out.put("TABLE", i, "AD", jde.getFirstName());
				out.put("TABLE", i, "SOYAD", jde.getLastName());
				out.put("TABLE", i, "TCKN", jde.getTckn() == null ? "" : String.valueOf(jde.getTckn()));
				out.put("TABLE", i, "VKN", jde.getVkn());
				out.put("TABLE", i, "UNVAN", jde.getTitle());

				out.put("TABLE", i, "IS_ACTIVE", jde.getIsActive());
				out.put("TABLE", i, "OP_STAT", jde.getOpStat());
				out.put("TABLE", i, "OP_TYPE", jde.getOpType());
				JointReasonCode reasonCode = session.get(JointReasonCode.class, jde.getReasonCodeOid());
				out.put("TABLE", i, "NEDEN", reasonCode != null ? reasonCode.getReason() : "");
				out.put("TABLE", i, "REASON_CODE_OID", reasonCode != null ? reasonCode.getObjid() : "");
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_APPROVE_JOINT_DECLARATION_ENRTRIES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_APPROVE_JOINT_DECLARATION_ENTRIES)
	public SP approveJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		int i = 0;
		try {
			session = HibernateUtil.getSession();

			for (int j = 0; j < in.getSize("TABLE"); j++) {

				if (in.get("TABLE", j, "CHK").toBoolean()) {
					/*
					 * joint_declaration_entries tablosuna OP_TYPE=E, OP_STAT=ON, IS_ACTIVE=A olacak şekilde kayıt eklenir.
					 */
					if (in.existsKey("TH138")) {
						validateTh138JointDeclaration(in.getAsString("SORGU_TIPI"), in.getAsString("MEMBER_ID"),
								in.getAsString("TABLE", j, "SICIL_NO"), in.getAsString("TABLE", j, "VKN"), in.getAsString("TABLE", j, "TCKN"),
								in.getAsString("TABLE", j, "REASON_CODE_OID"));
						SP newEntrySP = new SP().put("OBJID", in.getAsString("TABLE", j, "OBJID")).put("OP_STAT", OP_STAT_GIRIS)
								.put("OP_TYPE", OP_TYPE_KALDIRMA).put("IS_ACTIVE", ACTIVE);
						SP spNew = newJointDeclarationEntry(newEntrySP);
						out.put("TABLE", i, "OBJID", spNew.getAsString("OBJID"));
						out.put("TABLE", i, "REASON_CODE_OID", spNew.getAsString("REASON_CODE_OID"));
						out.put("TABLE", i, "SICIL_NO", in.getAsString("TABLE", j, "SICIL_NO"));
						out.put("TABLE", i, "TCKN", in.getAsString("TABLE", j, "TCKN"));
						out.put("TABLE", i, "VKN", in.getAsString("TABLE", j, "VKN"));
						out.put("TABLE", i, "CHK", "true");
						i++;
					}
					else {
						validateTH140JointDeclarationApprove(in.getAsString("SORGU_TIPI"), in.getAsString("MEMBER_ID"),
								in.getAsString("TABLE", j, "SICIL_NO"), in.getAsString("TABLE", j, "VKN"), in.getAsString("TABLE", j, "TCKN"),
								in.getAsString("TABLE", j, "REASON_CODE_OID"));
						SP newEntrySP = new SP();
						newEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
						newEntrySP.put("OP_STAT", ONAY);
						newEntrySP.put("START_DATE", true);
						SP newJdeSP = newJointDeclarationEntry(newEntrySP);

						/*
						 * joint_declaration_entries tablosunda ki OP_TYPE=E, OP_STAT=GR, IS_ACTIVE=A olan kaydın IS_ACTIVE alanı P olarak güncellenir..
						 */
						SP updateEntrySP = new SP();
						updateEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
						updateEntrySP.put("IS_ACTIVE", PASSIVE);
						updateJointDeclarationEntry(updateEntrySP);

						/*
						 * j# joint_declarations tablosuna, joint_declaration_entries tablosundaki MBR_ID_OID, REGISTERY_NO_OID, FIRST_NAME, LAST_NAME, TITLE, TCKN, VKN, REASON_CODE_OID,
						 * PROCESS_START_DATE, PROCESS_END_DATE bilgileriyle yeni bir kayıt eklenir..
						 */
						SP newJointDeclarationSP = new SP();
						newJointDeclarationSP.put("OBJID", newJdeSP.getAsString("OBJID"));
						newJointDeclaration(newJointDeclarationSP);
					}
				}
			}

			session.flush();

			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_NEW_QUALIFY_INVS);
			if (in.existsKey("TH138"))
				in.put("PURPOSE", AccountConstants.PURPOSE_TH138_ADD_GRCA_JOINT_DECL_ENTRY);

			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_JOINT_DECLARATION_ENTRIES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_JOINT_DECLARATION_ENTRIES)
	public SP cancelJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();

		try {
			session = HibernateUtil.getSession();

			for (int j = 0; j < in.getSize("TABLE"); j++) {
				if (in.get("TABLE", j, "CHK").toBoolean()) {
					validateTH140JointDeclarationApprove(in.getAsString("SORGU_TIPI"), in.getAsString("MEMBER_ID"),
							in.getAsString("TABLE", j, "SICIL_NO"), in.getAsString("TABLE", j, "VKN"), in.getAsString("TABLE", j, "TCKN"),
							in.getAsString("TABLE", j, "REASON_CODE_OID"));

					/*
					 * joint_declaration_entries tablosuna OP_TYPE=E, OP_STAT=IP, IS_ACTIVE=A olacak şekilde kayıt eklenir.
					 */
					SP newEntrySP = new SP();
					newEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					newEntrySP.put("OP_TYPE", OP_TYPE_GIRIS);
					newEntrySP.put("OP_STAT", OP_STAT_IPTAL);
					newEntrySP.put("IS_ACTIVE", IS_ACTIVE_AKTIF);
					newJointDeclarationEntry(newEntrySP);

					/*
					 * joint_declaration_entries tablosunda ki OP_TYPE=E, OP_STAT=GR, IS_ACTIVE=A olan kaydın IS_ACTIVE alanı P olarak güncellenir.
					 */
					SP updateEntrySP = new SP();
					updateEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					updateEntrySP.put("IS_ACTIVE", PASSIVE);
					updateJointDeclarationEntry(updateEntrySP);
				}
			}
			session.flush();

			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_CANCEL_JOINT_DECL_ENTRY);
			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_APPROVE_REMOVE_JOINT_DECLARATION_ENRTRIES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_APPROVE_REMOVE_JOINT_DECLARATION_ENTRIES)
	public SP approveRemoveJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();

		try {
			session = HibernateUtil.getSession();

			for (int j = 0; j < in.getSize("TABLE"); j++) {
				if (in.get("TABLE", j, "CHK").toBoolean()) {
					validateTH140JointDeclarationCancel(in.getAsString("SORGU_TIPI"), in.getAsString("MEMBER_ID"),
							in.getAsString("TABLE", j, "SICIL_NO"), in.getAsString("TABLE", j, "VKN"), in.getAsString("TABLE", j, "TCKN"),
							in.getAsString("TABLE", j, "REASON_CODE_OID"));
					/*
					 * joint_declaration_entries tablosuna OP_TYPE=C, OP_STAT=ON, IS_ACTIVE=A olacak şekilde kayıt eklenir.
					 */
					SP newEntrySP = new SP();
					newEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					newEntrySP.put("OP_TYPE", OP_TYPE_KALDIRMA);
					newEntrySP.put("OP_STAT", OP_STAT_ONAY);
					newEntrySP.put("IS_ACTIVE", IS_ACTIVE_AKTIF);
					newEntrySP.put("END_DATE", true);
					newJointDeclarationEntry(newEntrySP);

					/*
					 * joint_declaration_entries tablosunda ki OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan kayıtların IS_ACTIVE alanı P olarak güncellenir.
					 */
					SP updateEntrySP = new SP();
					updateEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					updateEntrySP.put("IS_ACTIVE", PASSIVE);
					updateJointDeclarationEntry(updateEntrySP);

					/*
					 * joint_declaration_entries tablosunda ki OP_TYPE=E, OP_STAT=ON, IS_ACTIVE=A olan kayıtların IS_ACTIVE alanı P olarak güncellenir.
					 */
					JointDeclarationEntry jde = session.get(JointDeclarationEntry.class, in.getAsString("TABLE", j, "OBJID"));
					String tckn = jde.getTckn() == null ? "" : String.valueOf(jde.getTckn());

					SP cancelRemoveSP = new SP();
					cancelRemoveSP.put("IS_ACTIVE", ACTIVE);
					cancelRemoveSP.put("OP_STAT", OP_STAT_ONAY);
					cancelRemoveSP.put("OP_TYPE", OP_TYPE_GIRIS);
					cancelRemoveSP.put("TCKN", tckn);
					cancelRemoveSP.put("VKN", jde.getVkn());
					cancelRemoveSP.put("REGISTRY_NO_OID", jde.getRegistryNoOid());
					cancelRemoveSP.put("MBR_ID_OID", jde.getMbrIdOid());
					SP spout = listJointDeclarationEntry(cancelRemoveSP);

					if (spout.existsKey("TABLE", 0, "OBJID")) {
						String objid = spout.getAsString("TABLE", 0, "OBJID");
						cancelRemoveSP = new SP();
						cancelRemoveSP.put("OBJID", objid);
						cancelRemoveSP.put("IS_ACTIVE", PASSIVE);
						updateJointDeclarationEntry(cancelRemoveSP);
					}

					/*
					 * joint_declarations tablosundaki ilgili kayıt, RECORD_STATUS=D ve PROCESS_END_DATE bilgileriyle güncellenir.
					 */
					SP deleteJointDeclarationSP = new SP();
					deleteJointDeclarationSP.put("REG_NO_OID", jde.getRegistryNoOid());
					deleteJointDeclarationSP.put("VKN", jde.getVkn());
					deleteJointDeclarationSP.put("TCKN", tckn);
					deleteJointDeclarationSP.put("REASON_CODE_OID", jde.getReasonCodeOid());
					deleteJointDeclarationSP.put("MBR_ID_OID", jde.getMbrIdOid());
					deleteJointDeclaration(deleteJointDeclarationSP);

				}
			}
			session.flush();

			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_APPROVE_REMOVE_JOINT_DECL_ENTRY);
			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_REMOVE_JOINT_DECLARATION_ENRTRIES <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_REMOVE_JOINT_DECLARATION_ENTRIES)
	public SP cancelRemoveJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();

		try {
			session = HibernateUtil.getSession();

			for (int j = 0; j < in.getSize("TABLE"); j++) {
				if (in.get("TABLE", j, "CHK").toBoolean()) {
					validateTH140JointDeclarationCancel(in.getAsString("SORGU_TIPI"), in.getAsString("MEMBER_ID"),
							in.getAsString("TABLE", j, "SICIL_NO"), in.getAsString("TABLE", j, "VKN"), in.getAsString("TABLE", j, "TCKN"),
							in.getAsString("TABLE", j, "REASON_CODE_OID"));
					/*
					 * joint_declaration_entries tablosuna OP_TYPE=C, OP_STAT=IP, IS_ACTIVE=A olacak şekilde kayıt eklenir.
					 */
					SP newEntrySP = new SP();
					newEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					newEntrySP.put("OP_TYPE", OP_TYPE_KALDIRMA);
					newEntrySP.put("OP_STAT", OP_STAT_IPTAL);
					newEntrySP.put("IS_ACTIVE", IS_ACTIVE_AKTIF);
					newJointDeclarationEntry(newEntrySP);

					/*
					 * joint_declaration_entries tablosunda ki OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan kaydın IS_ACTIVE alanı P olarak güncellenir
					 */
					SP updateEntrySP = new SP();
					updateEntrySP.put("OBJID", in.getAsString("TABLE", j, "OBJID"));
					updateEntrySP.put("IS_ACTIVE", PASSIVE);
					updateJointDeclarationEntry(updateEntrySP);
				}
			}
			session.flush();

			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_CANCEL_REMOVE_JOINT_DECL_ENTRY);
			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_NEW_JOINT_DECLARATION_ENTRY <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP newJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();

		try {
			session = HibernateUtil.getSession();
			JointDeclarationEntry jde = session.get(JointDeclarationEntry.class, in.getAsString("OBJID"));
			JointDeclarationEntry newjde = (JointDeclarationEntry) SerializationHelper.clone(jde);

			if (in.existsKey("IS_ACTIVE")) {
				newjde.setIsActive(in.getAsString("IS_ACTIVE"));
			}

			if (in.existsKey("OP_TYPE")) {
				newjde.setOpType(in.getAsString("OP_TYPE"));
			}

			if (in.existsKey("OP_STAT")) {
				newjde.setOpStat(in.getAsString("OP_STAT"));
			}

			if (in.existsKey("START_DATE")) {
				newjde.setProcessStartDate(new MKKDateTime().getDateTime());
			}

			if (in.existsKey("END_DATE")) {
				newjde.setProcessEndDate(new MKKDateTime().getDateTime());
			}

			session.save(newjde);
			session.flush();

			out.put("OBJID", newjde.getObjid());
			out.put("REASON_CODE_OID", jde.getReasonCodeOid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_NEW_JOINT_DECLARATION <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP newJointDeclaration(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();

		try {
			session = HibernateUtil.getSession();

			JointDeclarationEntry jde = session.get(JointDeclarationEntry.class, in.getAsString("OBJID"));
			JointDeclaration jointDeclaration = new JointDeclaration();
			jointDeclaration.setFirstName(jde.getFirstName());
			jointDeclaration.setLastName(jde.getLastName());
			jointDeclaration.setMbrIdOid(jde.getMbrIdOid());
			jointDeclaration.setProcessEndDate(jde.getProcessEndDate());
			jointDeclaration.setProcessStartDate(jde.getProcessStartDate());
			jointDeclaration.setReasonCodeOid(jde.getReasonCodeOid());
			jointDeclaration.setRecordStatus(jde.getRecordStatus());
			jointDeclaration.setVkn(jde.getVkn());
			jointDeclaration.setTckn(jde.getTckn());
			jointDeclaration.setRegistryNoOid(jde.getRegistryNoOid());
			jointDeclaration.setTitle(jde.getTitle());
			jointDeclaration.setTransRegNo(jde.getTransRegNo());
			jointDeclaration.setRegDate(jde.getRegDate());

			session.save(jointDeclaration);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	/**
	 * <b>Servis adi: </b>UPDATE_NEW_JOINT_DECLARATION_ENTRY <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP updateJointDeclarationEntry(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		try {

			session = HibernateUtil.getSession();
			JointDeclarationEntry jde = session.get(JointDeclarationEntry.class, in.getAsString("OBJID"));

			if (in.existsKey("IS_ACTIVE")) {
				jde.setIsActive(in.getAsString("IS_ACTIVE"));
			}

			if (in.existsKey("OP_TYPE")) {
				jde.setOpType(in.getAsString("OP_TYPE"));
			}

			if (in.existsKey("OP_STAT")) {
				jde.setOpStat(in.getAsString("OP_STAT"));
			}

			session.save(jde);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	private static Investor getInvestor(String registryNoOid, String vkn, String tckn) throws KSPException {

		Investor investor = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			if (StringUtils.isNotBlank(registryNoOid)) {
				investor = session.get(Investor.class, registryNoOid);
			}
			else if (StringUtils.isNotBlank(vkn)) {
				investor = AccountUtil.getInvestorByTaxNo(vkn, "");
			}
			else if (StringUtils.isNotBlank(tckn)) {
				investor = AccountUtil.getInvestorByMernis(new BigDecimal(tckn));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return investor;
	}

	/**
	 * <b>Servis adi: </b>UPDATE_NEW_JOINT_DECLARATION_ENTRY <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static SP deleteJointDeclaration(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		try {
			session = HibernateUtil.getSession();

			String mbrIdOid = in.existsKey("MBR_ID_OID") ? in.getAsString("MBR_ID_OID") : "";
			String vergiNo = in.existsKey("VKN") ? in.getAsString("VKN") : "";
			String regNoOid = in.existsKey("REG_NO_OID") ? in.getAsString("REG_NO_OID") : "";
			String tckn = in.existsKey("TCKN") ? in.getAsString("TCKN") : "";
			String reasonCodeOid = in.existsKey("REASON_CODE_OID") ? in.getAsString("REASON_CODE_OID") : "";

			StringBuilder jointEntry = new StringBuilder();
			jointEntry.append("select jde from JointDeclaration jde where jde.mbrIdOid=:mbrIdOid ");

			if (StringUtils.isNotBlank(regNoOid)) {
				jointEntry.append(" and jde.registryNoOid =:regNoOid ");
			}
			if (StringUtils.isNotBlank(tckn)) {
				jointEntry.append(" and jde.tckn =:tckn ");
			}
			if (StringUtils.isNotBlank(vergiNo)) {
				jointEntry.append(" and jde.vkn =:vkn ");
			}
			if (StringUtils.isNotBlank(reasonCodeOid)) {
				jointEntry.append(" and jde.reasonCodeOid =:reasonCodeOid ");
			}

			Query<?> query = session.createQuery(jointEntry.toString());
			if (StringUtils.isNotBlank(regNoOid)) {
				query.setParameter("regNoOid", regNoOid);
			}
			if (StringUtils.isNotBlank(tckn)) {
				query.setParameter("tckn", new BigDecimal(tckn));
			}
			if (StringUtils.isNotBlank(vergiNo)) {
				query.setParameter("vkn", vergiNo);
			}
			if (StringUtils.isNotBlank(reasonCodeOid)) {
				query.setParameter("reasonCodeOid", reasonCodeOid);
			}

			query.setParameter("mbrIdOid", mbrIdOid);

			Iterator aiIterator = query.iterate();

			for (Iterator iter = aiIterator; iter.hasNext();) {
				JointDeclaration jd = (JointDeclaration) iter.next();
				jd.setRecordStatus(STATUS_DELETED);
				jd.setProcessEndDate(new MKKDateTime().getDateTime());

				session.update(jd);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return out;
	}

	public static void validateTh138JointDeclaration(String sorguTipi, String mbrId, String sicilNo, String vkn, String tckn, String reasonCodeOid)
			throws KSPException {
		try {
			SP validateSP = new SP().put("MEMBER_ID", mbrId).put("SICIL_NO", sicilNo).put("REASON_CODE_OID", reasonCodeOid)
					.put("OP_TYPE", OP_TYPE_KALDIRMA).put("OP_STAT", OP_STAT_GIRIS).put("IS_ACTIVE", ACTIVE).put("TCKN", tckn).put("VKN", vkn);
			SP spGrJde = listJointDeclarationEntry(validateSP);
			if (spGrJde.getSize("TABLE") > 0) {
				if (sorguTipi.equals("SICIL_NO"))
					throw new KSPException(TM936_errorCode,
							"Sicil No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
				else if (sorguTipi.equals("TCKN"))
					throw new KSPException(TM937_errorCode,
							"TCKN No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
				else
					throw new KSPException(TM938_errorCode,
							"Sicil No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
			}
			validateSP.put("OP_TYPE", OP_TYPE_GIRIS).put("OP_STAT", OP_STAT_ONAY).put("IS_ACTIVE", ACTIVE);
			SP spOnJde = listJointDeclarationEntry(validateSP);
			if (spOnJde.getSize("TABLE") == 0) {
				if (sorguTipi.equals("SICIL_NO"))
					throw new KSPException(TM939_errorCode,
							"Sicil No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=E, OP_STAT=ON, IS_ACTIVE=A olan bir kayıt olmaması durumunda verilir.");
				else if (sorguTipi.equals("TCKN"))
					throw new KSPException(TM940_errorCode,
							"TCKN ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=E, OP_STAT=ON, IS_ACTIVE=A olan bir kayıt olmaması durumunda verilir.");
				else
					throw new KSPException(TM941_errorCode,
							"VKN ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=E, OP_STAT=ON, IS_ACTIVE=A olan bir kayıt olmaması durumunda verilir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void validateTH140JointDeclarationApprove(String sorguTipi, String mbrId, String sicilNo, String vkn, String tckn,
			String reasonCodeOid) throws KSPException {
		try {
			SP validateSP = new SP().put("MEMBER_ID", mbrId)
					.put("SICIL_NO", sicilNo)
					.put("TCKN", tckn)
					.put("VKN", vkn)
					.put("REASON_CODE_OID", reasonCodeOid)
					.put("OP_TYPE", OP_TYPE_GIRIS)
					.put("OP_STAT", OP_STAT_GIRIS)
					.put("IS_ACTIVE", ACTIVE);

			SP result = listJointDeclarationEntry(validateSP);

			if (result.getSize("TABLE") == 0) {
				if (sorguTipi.equals("SICIL_NO"))
					throw new KSPException(TM942_errorCode,
							"Sicil No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
				else if (sorguTipi.equals("TCKN"))
					throw new KSPException(TM943_errorCode,
							"TCKN No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
				else
					throw new KSPException(TM944_errorCode,
							"Sicil No ile butonu seçilmişse, Aynı ÜYE+Sicil No+NEDEN KODU na ait OP_TYPE=C, OP_STAT=GR, IS_ACTIVE=A olan bir kayıt olması durumunda verilir.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void validateTH140JointDeclarationCancel(String sorguTipi, String mbrId, String sicilNo, String vkn, String tckn,
			String reasonCodeOid) throws KSPException {
		try {
			SP validateSP = new SP().put("MEMBER_ID", mbrId)
					.put("SICIL_NO", sicilNo)
					.put("TCKN", tckn)
					.put("VKN", vkn)
					.put("REASON_CODE_OID", reasonCodeOid)
					.put("OP_TYPE", OP_TYPE_KALDIRMA)
					.put("OP_STAT", OP_STAT_GIRIS)
					.put("IS_ACTIVE", ACTIVE);

			SP result = listJointDeclarationEntry(validateSP);

			if (result.getSize("TABLE") == 0) {
				if (sorguTipi.equals("SICIL_NO"))
					throw new KSPException(TM945_errorCode, "Aynı ÜYE+Sicil No+NEDEN KODU na ait kaydın durumu Kaldırma Giriş olmalıdır.");
				else if (sorguTipi.equals("TCKN"))
					throw new KSPException(TM946_errorCode, "Aynı ÜYE+TCKN+NEDEN KODU na ait kaydın durumu Kaldırma Giriş olmalıdır.");
				else
					throw new KSPException(TM947_errorCode, "Aynı ÜYE+VKN+NEDEN KODU na ait kaydın durumu Kaldırma Giriş olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/* UPDATE_JOINT_DEC_ENT_REG_NO_OID */
	@MksService(serviceName = MksServiceEnum.UPDATE_JOINT_DEC_ENT_REG_NO_OID)
	public SP updateRegistryNoOnJointDec(SP spin) throws KSPException {
		SP spout = new SP();

		if (!spin.existsKey("OLD_REGISTRY_NO_OID")) {
			throw new IllegalArgumentException("OLD_REGISTRY_NO_OID expected");
		}
		if (!spin.existsKey("NEW_REGISTRY_NO_OID")) {
			throw new IllegalArgumentException("NEW_REGISTRY_NO_OID expected");
		}

		String oldId = spin.getAsString("OLD_REGISTRY_NO_OID");
		String newId = spin.getAsString("NEW_REGISTRY_NO_OID");
		boolean isJointDeclaration = spin.existsKey("JOINT_DECLARATION");
		String strQuery = null;
		if (isJointDeclaration) {
			strQuery = "select jde from JointDeclaration jde where jde.registryNoOid = :registryNoOid";
		}
		else {
			strQuery = "select jde from JointDeclarationEntry jde where jde.registryNoOid = :registryNoOid ";
		}
		Session session = null;
		Query<?> query = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			query = session.createQuery(strQuery);
			query.setParameter("registryNoOid", oldId);
			it = query.iterate();
			int i = 0;
			if (isJointDeclaration) {
				while (it.hasNext()) {
					JointDeclaration wa = (JointDeclaration) it.next();
					wa.setRegistryNoOid(newId);
					session.save(wa);
					spout.put("TABLE", i++, "WA_OBJID", wa.getObjid());
				}
			}
			else {
				while (it.hasNext()) {
					JointDeclarationEntry wa = (JointDeclarationEntry) it.next();
					wa.setRegistryNoOid(newId);
					session.save(wa);
					spout.put("TABLE", i++, "WA_OBJID", wa.getObjid());
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return spout;

	}
}