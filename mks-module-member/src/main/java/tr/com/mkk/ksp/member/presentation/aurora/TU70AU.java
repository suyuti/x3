package tr.com.mkk.ksp.member.presentation.aurora;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.orm.MbrTypesClass;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;

public class TU70AU extends AuroraScreenUI implements ErrorConstants {
	private static boolean IsClassAndTypeExistsInBag(CSBag inBag, String classOid, String typeOid) throws CSException {
		SP spin = new SP();

		try {
			spin.put("OID", classOid);
			spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

			String classCode = ServiceExecuter.execute(spin).get("MBR_CLASS_CODE").toString();

			spin.put("OID", typeOid);
			spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
			String typeCode = ServiceExecuter.execute(spin).get("MEMBER_TYPES", 0, "MBR_TYPE_CODE").toString();

			int count = inBag.getSize("RELATIONS");
			for (int i = 0; i < count; i++) {
				if (inBag.get("RELATIONS", i, "CLASS_CODE").toString().equals(classCode)
						&& inBag.get("RELATIONS", i, "TYPE_CODE").toString().equals(typeCode)) {
					return true;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return false;
	}

	private static boolean IsClassExistsInBag(CSBag inBag, String classCode) throws CSException {
		int count = inBag.getSize("CLASSES");
		for (int i = 0; i < count; i++) {
			if (inBag.get("CLASSES", i, "CLASS_CODE").toString().equals(classCode))
				return true;
		}
		return false;
	}

	private static boolean IsTypeExistsInBag(CSBag inBag, String typeCode) throws CSException {
		int count = inBag.getSize("TYPES");
		for (int i = 0; i < count; i++) {
			if (inBag.get("TYPES", i, "TYPE_CODE").toString().equals(typeCode))
				return true;
		}
		return false;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_CLASSANDTYPEUSEDINMEMBERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_CLASSANDTYPEUSEDINMEMBERS)
 public static CSBag isClassTypeUsedInMembers(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		String typeCodeOid;
		String classCodeOid;
		try {
			spin.put("MEMBER_TYPE_CODE", inBag.get("TYPE_CODE").toString());
			spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);

			typeCodeOid = ServiceExecuter.execute(spin).get("MEMBER_TYPES", 0, "MBR_TYPE_OID").toString();

			spin.put("MEMBER_CLASS_CODE", inBag.get("CLASS_CODE").toString());
			spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

			classCodeOid = ServiceExecuter.execute(spin).get("MEMBER_TYPES", 0, "MBR_CLASS_OID").toString();

			spin.put("MEMBER_CLASS_OID", classCodeOid);
			spin.put("MEMBER_TYPE_OID", typeCodeOid);
			spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);

			if (ServiceExecuter.execute(spin).get("EXIST").toBoolean())
				ExceptionHandler.throwCSException("Silmek istediğiniz ilişki bazı üye tanımlarında kullanıldığı için bu ilişkiyi silemezsiniz.");
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	private String processElements(CSBag inBag, SP spAccesControl) throws CSException {
		int classCount = inBag.getSize("CLASSES");
		int typeCount = inBag.getSize("TYPES");
		String msgId = "";
		SP spin = new SP();
		int orderindex = 0;
		CSBag tmpBag = new CSBag();
		SP tmpSP;

		try {
			for (int i = 0; i < classCount; i++) {
				String classCode = inBag.get("CLASSES", i, "CLASS_CODE").toString();
				String classDesc = inBag.get("CLASSES", i, "CLASS_DESC").toString();
				SP mClass = null;

				spin.put("MEMBER_CLASS_CODE", classCode);
				spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

				mClass = ServiceExecuter.execute(spin);

				if (mClass.isEmpty() || !mClass.get("MBR_CLASS_DESC").toString().equals(classDesc)) {
					tmpBag.put("MBR_USER_TYPE_OID", inBag.get("RELATIONS", i, "MBR_USER_TYPE_OID").toString());
					tmpBag.put("CLASS_CODE", classCode);
					tmpBag.put("CLASS_DESC", classDesc);
					tmpBag.put("TYPE_CODE", "");
					tmpBag.put("TYPE_DESC", "");
					if (StringUtils.isNotBlank(inBag.get("CLASSES", i, "CLASS_OID").toString()))
						tmpBag.put("PROCESS_TYPE", "D"); // update
					else
						tmpBag.put("PROCESS_TYPE", "G");

					tmpSP = createSP(tmpBag);
					tmpSP.put("ORDER_INDEX", orderindex);
					tmpSP.putAll(spAccesControl);
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_TYPE);
					ServiceExecuter.execute(tmpSP);
					orderindex++;
				}
			}

			for (int i = 0; i < typeCount; i++) {
				orderindex = 0;

				String typeCode = inBag.get("TYPES", i, "TYPE_CODE").toString();
				String typeDesc = inBag.get("TYPES", i, "TYPE_DESC").toString();

				spin.put("MEMBER_TYPE_CODE", typeCode);
				spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
				SP mType = ServiceExecuter.execute(spin);

				if (mType.isEmpty() || !mType.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_DESC").equals(typeDesc)) {
					tmpBag.put("MBR_USER_TYPE_OID", inBag.get("RELATIONS", i, "MBR_USER_TYPE_OID").toString());
					tmpBag.put("CLASS_CODE", "");
					tmpBag.put("CLASS_DESC", "");
					tmpBag.put("TYPE_CODE", typeCode);
					tmpBag.put("TYPE_DESC", typeDesc);

					if (StringUtils.isNotBlank(inBag.get("TYPES", i, "TYPE_OID").toString()))
						tmpBag.put("PROCESS_TYPE", "D"); // update
					else
						tmpBag.put("PROCESS_TYPE", "G");

					tmpSP = createSP(tmpBag);
					tmpSP.put("ORDER_INDEX", orderindex);
					tmpSP.putAll(spAccesControl);
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_TYPE);
					ServiceExecuter.execute(tmpSP);
					orderindex++;
				}
			}

			// deleteAllClassTypeRelations();
			int relCount = inBag.getSize("RELATIONS");
			for (int i = 0; i < relCount; i++) {
				String classCode = inBag.get("RELATIONS", i, "CLASS_CODE").toString();
				String typeCode = inBag.get("RELATIONS", i, "TYPE_CODE").toString();
				String mbrUserTypeOid = inBag.get("RELATIONS", i, "MBR_USER_TYPE_OID").toString();
				try {
					orderindex = 0;
					spin.put("CLASS_CODE", classCode);
					spin.put("TYPE_CODE", typeCode);
					spin.put("MBR_USER_TYPE_OID", mbrUserTypeOid);
					spin.setServiceName(MksServiceEnum.ACCOUNT_MBR_CLASS_TYPE_EXIST);

					if (!ServiceExecuter.execute(spin).get("EXIST").toBoolean()) {
						tmpBag.put("CLASS_CODE", classCode);
						tmpBag.put("CLASS_DESC", inBag.get("RELATIONS", i, "CLASS_DESC").toString());
						tmpBag.put("TYPE_CODE", typeCode);
						tmpBag.put("TYPE_DESC", inBag.get("RELATIONS", i, "TYPE_DESC").toString());
						tmpBag.put("MBR_USER_TYPE_OID", mbrUserTypeOid);
						tmpBag.put("PROCESS_TYPE", "G");

						tmpSP = createSP(tmpBag);
						tmpSP.put("ORDER_INDEX", orderindex);
						tmpSP.putAll(spAccesControl);
						tmpSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_TYPE);
						ServiceExecuter.execute(tmpSP);
						orderindex++;
					}
				}
				catch (Exception e) {
					handleException(e);
				}
			}
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}
		return msgId;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_GETMEMBERCLASSES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_GETMEMBERCLASSES)
 public static CSBag getMemberClasses(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mc from MemberClass as mc order by mc.mbrClassCode");
			int index = 0;
			for (Iterator it = query.iterate(); it.hasNext();) {
				MemberClass memberClass = (MemberClass) it.next();
				outBag.put("CLASSES", index, "CLASS_CODE", memberClass.getMbrClassCode());
				outBag.put("CLASSES", index, "CLASS_DESC", memberClass.getMbrClassDesc());
				outBag.put("CLASSES", index, "CLASS_OID", memberClass.getObjid());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_GETMEMBERCLASSESANDTYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_GETMEMBERCLASSESANDTYPES)

 public static CSBag getMemberClassesAndTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mtc from MbrTypesClass as mtc");
			Iterator it = query.iterate();
			int index = 0;
			while (it.hasNext()) {
				MbrTypesClass mtc = (MbrTypesClass) it.next();
				spin.put("OID", mtc.getMbrClassCodeOid());
				spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

				SP mbrClass = ServiceExecuter.execute(spin);

				spin.put("OID", mtc.getMbrTypeCodeOid());
				spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);

				SP mbrType = ServiceExecuter.execute(spin);

				outBag.put("RELATIONS", index, "CLASS_CODE", mbrClass.get("MBR_CLASS_CODE").toString());
				outBag.put("RELATIONS", index, "CLASS_DESC", mbrClass.get("MBR_CLASS_DESC").toString());
				outBag.put("RELATIONS", index, "TYPE_CODE", mbrType.get("MEMBER_TYPES", 0, "MBR_TYPE_CODE").toString());
				outBag.put("RELATIONS", index, "TYPE_DESC", mbrType.get("MEMBER_TYPES", 0, "MBR_TYPE_DESC").toString());
				if (StringUtils.isNotEmpty(mtc.getMbrUserTypeOid())) {
					MbrUserType mbrUserType = CacheHelper.getCacheByOid(mtc.getMbrUserTypeOid(), MbrUserType.class);
					
					outBag.put("RELATIONS", index, "MBR_USER_TYPE", null != mbrUserType.getUserMbrType() ? mbrUserType.getUserMbrType() : "");
					outBag.put("RELATIONS", index, "MBR_USER_TYPE_DESC", null != mbrUserType.getDescription() ? mbrUserType.getDescription() : "");
					outBag.put("RELATIONS", index, "MBR_USER_TYPE_OID", null != mbrUserType.getObjid() ? mbrUserType.getObjid() : "");

				}
				else {
					outBag.put("RELATIONS", index, "MBR_USER_TYPE", "");
					outBag.put("RELATIONS", index, "MBR_USER_TYPE_DESC", "");
					outBag.put("RELATIONS", index, "MBR_USER_TYPE_OID", "");
				}
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_GETMEMBERTYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_GETMEMBERTYPES)
 public static CSBag getMemberTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mt from MemberType as mt order by mt.mbrTypeCode");
			int index = 0;
			for (Iterator it = query.iterate(); it.hasNext();) {
				MemberType memberType = (MemberType) it.next();
				outBag.put("TYPES", index, "TYPE_CODE", memberType.getMbrTypeCode());
				outBag.put("TYPES", index, "TYPE_DESC", memberType.getMbrTypeDesc());
				outBag.put("TYPES", index, "TYPE_OID", memberType.getObjid());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	// MKK_TU70_GET_MBR_USER_TYPE
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TU70_GET_MBR_USER_TYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TU70_GET_MBR_USER_TYPE)
 public static CSBag getMbrUserType(CSBag inBag) throws CSException {
		CSBag spOut = new CSBag();
		Iterator<MbrUserType> iterator;
		Query<MbrUserType> query = null;
		try {

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mut from MbrUserType mut ");
			query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			iterator = query.iterate();
			int i = 0;

			while (iterator.hasNext()) {
				MbrUserType mut = iterator.next();
				spOut.put("MBR_USER_TYPE_LIST", i, "MBR_USER_TYPE", mut.getUserMbrType());
				spOut.put("MBR_USER_TYPE_LIST", i, "MBR_USER_TYPE_DESC", mut.getDescription());
				spOut.put("MBR_USER_TYPE_LIST", i, "MBR_USER_TYPE_OID", mut.getObjid());
				i++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return spOut;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_CLASSHASRELATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_CLASSHASRELATION)
 public static CSBag classHasRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String classCode = inBag.get("CLASS_CODE").toString();
		int count = inBag.getSize("RELATION");
		for (int i = 0; i < count; i++) {
			if (inBag.get("RELATION", i, "CLASS_CODE").toString().equals(classCode))
				ExceptionHandler.throwCSException(
						"Silmek istediğiniz üye türünün kodu bazı üye tipleriyle ilişkilendirilmiş. Bu ilişkileri kaldırmadan silme işlemini gerçekleştiremezsiniz.");
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_TYPEHASRELATION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_TYPEHASRELATION)
 public static CSBag typeHasRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String typeCode = inBag.get("TYPE_CODE").toString();
		int count = inBag.getSize("RELATION");
		for (int i = 0; i < count; i++) {
			if (inBag.get("RELATION", i, "TYPE_CODE").toString().equals(typeCode))
				ExceptionHandler.throwCSException(
						"Silmek istediğiniz üye tipinin kodu bazı üye türleriyle ilişkilendirilmiş. Bu ilişkiyi kaldırmadan silme işlemini gerçekleştiremezsiniz.");
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_ADDMEMBERCLASSANDTYPE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_PR22_ADDMEMBERCLASSANDTYPE)
 public static CSBag addMemberClassAndType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String classCode = inBag.get("CLASS_CODE").toString();
		String typeCode = inBag.get("TYPE_CODE").toString();
		String mbrUserType = inBag.get("MBR_USER_TYPE").toString();

		int count = inBag.getSize("CLASSANDTYPETABLE");
		for (int i = 0; i < count; i++) {
			if (inBag.get("CLASSANDTYPETABLE", i, "CLASS_CODE").toString().equals(classCode)
			        && inBag.get("CLASSANDTYPETABLE", i, "TYPE_CODE").toString().equals(typeCode) && inBag.get("CLASSANDTYPETABLE", i, "MBR_USER_TYPE").toString().equals(mbrUserType))
				ExceptionHandler.throwCSException("Eklemek istediğiniz ilişki daha önceden tanımlanmış");
		}

		for (int i = 0; i < count; i++) {
			outBag.put("CLASSANDTYPETABLE", i, "CLASS_CODE", inBag.get("CLASSANDTYPETABLE", i, "CLASS_CODE").toString());
			outBag.put("CLASSANDTYPETABLE", i, "CLASS_DESC", inBag.get("CLASSANDTYPETABLE", i, "CLASS_DESC").toString());
			outBag.put("CLASSANDTYPETABLE", i, "TYPE_CODE", inBag.get("CLASSANDTYPETABLE", i, "TYPE_CODE").toString());
			outBag.put("CLASSANDTYPETABLE", i, "TYPE_DESC", inBag.get("CLASSANDTYPETABLE", i, "TYPE_DESC").toString());
			outBag.put("CLASSANDTYPETABLE", i, "MBR_USER_TYPE", inBag.get("CLASSANDTYPETABLE", i, "MBR_USER_TYPE").toString());
			outBag.put("CLASSANDTYPETABLE", i, "MBR_USER_TYPE_DESC", inBag.get("CLASSANDTYPETABLE", i, "MBR_USER_TYPE_DESC").toString());
			outBag.put("CLASSANDTYPETABLE", i, "MBR_USER_TYPE_OID", inBag.get("CLASSANDTYPETABLE", i, "MBR_USER_TYPE_OID").toString());
		}
		outBag.put("CLASSANDTYPETABLE", count, "CLASS_CODE", inBag.get("CLASS_CODE").toString());
		outBag.put("CLASSANDTYPETABLE", count, "CLASS_DESC", inBag.get("CLASS_DESC").toString());
		outBag.put("CLASSANDTYPETABLE", count, "TYPE_CODE", inBag.get("TYPE_CODE").toString());
		outBag.put("CLASSANDTYPETABLE", count, "TYPE_DESC", inBag.get("TYPE_DESC").toString());
		outBag.put("CLASSANDTYPETABLE", count, "MBR_USER_TYPE", inBag.get("MBR_USER_TYPE").toString());
		outBag.put("CLASSANDTYPETABLE", count, "MBR_USER_TYPE_DESC", inBag.get("MBR_USER_TYPE_DESC").toString());
		outBag.put("CLASSANDTYPETABLE", count, "MBR_USER_TYPE_OID", inBag.get("MBR_USER_TYPE_OID").toString());
		return outBag;
	}

	private String checkForDeleteds(CSBag inBag, SP spAccesControl) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			CSBag bagList = new CSBag();
			CSBag tmpBag = new CSBag();
			SP spin = new SP();
			int bagIndex = 0;

			Query<?> query = session.createQuery("select mtc from MbrTypesClass as mtc");
			Iterator it = query.iterate();
			String msgId = "";
			MbrTypesClass mtc = (MbrTypesClass) it.next();
			for (; it != null;) {
				if (!IsClassAndTypeExistsInBag(inBag, mtc.getMbrClassCodeOid(), mtc.getMbrTypeCodeOid())) {
					try {
						spin.put("OID", mtc.getMbrClassCodeOid());
						spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
						SP mbrClass = ServiceExecuter.execute(spin);

						spin.put("OID", mtc.getMbrTypeCodeOid());
						spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
						SP mbrType = ServiceExecuter.execute(spin);

						tmpBag.put("CLASS_CODE", mbrClass.get("MBR_CLASS_CODE").toString());
						tmpBag.put("CLASS_DESC", mbrClass.get("MBR_CLASS_DESC").toString());
						tmpBag.put("TYPE_CODE", mbrType.get("MEMBER_TYPES", 0, "MBR_TYPE_CODE").toString());
						tmpBag.put("TYPE_DESC", mbrType.get("MEMBER_TYPES", 0, "MBR_TYPE_DESC").toString());
						tmpBag.put("PROCESS_TYPE", "I");
					}
					catch (KSPException e) {
						handleException(e);
					}
					if (it.hasNext())
						mtc = (MbrTypesClass) it.next();
					else
						it = null;
					bagList.put("BAG", 0, bagIndex, tmpBag);
					bagIndex++;
				}
				else if (it.hasNext())
					mtc = (MbrTypesClass) it.next();
				else
					it = null;
			}

			query = session.createQuery("select mc from MemberClass as mc");
			it = query.iterate();
			MemberClass memberClass = (MemberClass) it.next();
			for (; it != null;) {
				if (!IsClassExistsInBag(inBag, memberClass.getMbrClassCode())) {
					tmpBag.put("CLASS_CODE", memberClass.getMbrClassCode());
					tmpBag.put("CLASS_DESC", memberClass.getMbrClassDesc());
					tmpBag.put("TYPE_CODE", "");
					tmpBag.put("TYPE_DESC", "");
					tmpBag.put("PROCESS_TYPE", "I");

					if (it.hasNext())
						memberClass = (MemberClass) it.next();
					else
						it = null;
					bagList.put("BAG", 0, bagIndex, tmpBag);
					bagIndex++;
				}
				else if (it.hasNext())
					memberClass = (MemberClass) it.next();
				else
					it = null;

			}

			query = session.createQuery("select mt from MemberType as mt");
			it = query.iterate();
			MemberType memberType = (MemberType) it.next();
			for (; it != null;) {
				if (!IsTypeExistsInBag(inBag, memberType.getMbrTypeCode())) {
					tmpBag.put("CLASS_CODE", "");
					tmpBag.put("CLASS_DESC", "");
					tmpBag.put("TYPE_CODE", memberType.getMbrTypeCode());
					tmpBag.put("TYPE_DESC", memberType.getMbrTypeDesc());
					tmpBag.put("PROCESS_TYPE", "I");

					if (it.hasNext())
						memberType = (MemberType) it.next();
					else
						it = null;
					bagList.put("BAG", 0, bagIndex, tmpBag);
					bagIndex++;
				}
				else if (it.hasNext())
					memberType = (MemberType) it.next();
				else
					it = null;
			}

			for (int i = 0; i < bagIndex; i++) {
				tmpBag = bagList.get("BAG", 0, i).toCSBag();
				tmpBag.put("MBR_USER_TYPE_OID", inBag.get("RELATIONS", i, "MBR_USER_TYPE_OID").toString());
				SP tmpSP = createSP(tmpBag);
				tmpSP.putAll(spAccesControl);
				tmpSP.put("ORDER_INDEX", i);
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MEMBER_TYPE);
				ServiceExecuter.execute(tmpSP);

			}
			return msgId;
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}

		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_PR22_SAVE)
 public static CSBag create(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		String msgId = "";
		TU70AU theService = new TU70AU();
		try {
			// mesajın ms10 a gönderilmesi
			SP spAccesControl = createMessage(inBag, KSPConstants.UYE, MemberConstants.PURPOSE_UPDATE_MEMBER_TYPE);

			msgId = theService.processElements(inBag, spAccesControl);
			String tmpStr = theService.checkForDeleteds(inBag, spAccesControl);
			if (msgId.equals(""))
				msgId = tmpStr;
			else {
				if (!tmpStr.equals(""))
					msgId += "," + tmpStr;
			}
		}
		catch (Exception e) {
			msgId = e.getMessage();
		}

		if (!msgId.equals("")) {
			createScreenMessage(outBag, String.valueOf(msgId));
		}

		return outBag;
	}

	protected SP createSP(CSBag inBag) throws CSException {
		SP spOut = new SP();

		spOut.put("MBR_USER_TYPE_OID", inBag.get("MBR_USER_TYPE_OID").toString());
		spOut.put("PROCESS_TYPE", inBag.get("PROCESS_TYPE").toString());
		spOut.put("ClassCode", inBag.get("CLASS_CODE").toString());

		if (!inBag.get("PROCESS_TYPE").toString().equals("I")) {
			spOut.put("ClassDescription", inBag.get("CLASS_DESC").toString());
		}

		spOut.put("TypeCode", inBag.get("TYPE_CODE").toString());

		if (!inBag.get("PROCESS_TYPE").toString().equals("I")) {
			spOut.put("TypeDescription", inBag.get("TYPE_DESC").toString());
		}

		return spOut;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see tr.com.mkk.ksp.iface.KSPAuroraService#validate(tr.com.mkk.aurora. auroracore.utility.CSBag)
	 */
	protected void validate(CSBag inbag) throws CSException {
	}
}
