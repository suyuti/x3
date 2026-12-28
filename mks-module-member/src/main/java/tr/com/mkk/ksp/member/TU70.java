package tr.com.mkk.ksp.member;

import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.MbrTypesClass;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Üye türü ve üye tipi tanımlar, bunlar arasındaki ilişkiyi belirler.
 * Tanımlanmış bilgileri günceller veya siler.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Member)
public class TU70 implements KSPConstants, ErrorConstants {
	/**
	 * Üye türü ve tipi tanımlama geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void memberTypeUpdateValidator(SP spin) throws KSPException {
	}

	/**
	 * Üye türü ve üye tipi tanımlama, güncelleme ve silme işlemlerini yapar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MEMBER_TYPE, validatorMethod = "memberTypeUpdateValidator")
	public SP memberTypeUpdate(SP spin) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();
		try {
			session = HibernateUtil.getSession();

			if (spin.get("PROCESS_TYPE").toString().equals("G")) {
				String classCode = spin.get("ClassCode").toString();
				String classDesc = spin.get("ClassDescription").toString();
				String typeCode = spin.get("TypeCode").toString();
				String typeDesc = spin.get("TypeDescription").toString();

				if ((!typeCode.equals("")) && (classCode.equals(""))) {
					tmpSP.put("MEMBER_TYPE_CODE", typeCode);
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);

					if (!ServiceExecuter.execute(tmpSP).existsKey("MEMBER_TYPES", 0, "MBR_TYPE_OID")) {
						if (typeDesc == null || typeDesc.equals("")) {
							throw new KSPException(BUS0_errorCode,
									typeCode + " kodlu üye tipi açıklaması boş girilmiş. Üye tipi açıklaması boş olamaz!");
						}
						MemberType mt = new MemberType();
						mt.setMbrTypeCode(typeCode);
						mt.setMbrTypeDesc(typeDesc);
						mt.setRecordStatus(STATUS_ACTIVE);
						session.save(mt);
					}
					else {
						throw new KSPException(U012_errorCode, typeCode + " kodlu üye tipinden birden fazla girilmiş");
					}
				}
				else if ((!classCode.equals("")) && (typeCode.equals(""))) {
					tmpSP.put("MEMBER_CLASS_CODE", classCode);
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

					if (!ServiceExecuter.execute(tmpSP).existsKey("MBR_CLASS_OID")) {
						if (classDesc == null || classDesc.equals("")) {
							throw new KSPException(BUS0_errorCode,
									classCode + " kodlu üye türü açıklaması boş girilmiş. Üye türü açıklaması boş olamaz!");
						}

						MemberClass memberClass = new MemberClass();
						memberClass.setMbrClassCode(classCode);
						memberClass.setMbrClassDesc(classDesc);
						memberClass.setRecordStatus(STATUS_ACTIVE);
						session.save(memberClass);
					}
					else {
						throw new KSPException(U012_errorCode, classCode + " kodlu üye türünden birden fazla girilmiş");
					}
				}
				else {
					spin.put("CLASS_CODE", classCode);
					spin.put("TYPE_CODE", typeCode);
					spin.put("MBR_USER_TYPE_OID", spin.getAsString("MBR_USER_TYPE_OID"));
					spin.setServiceName(MksServiceEnum.ACCOUNT_MBR_CLASS_TYPE_EXIST);

					if (!ServiceExecuter.execute(spin).get("EXIST").toBoolean()) {
						tmpSP.put("MEMBER_TYPE_CODE", typeCode);
						tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
						SP mbrType = ServiceExecuter.execute(tmpSP);

						tmpSP.put("MEMBER_CLASS_CODE", classCode);
						tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
						SP mbrClass = ServiceExecuter.execute(tmpSP);

						MbrTypesClass mbrTypeClass = new MbrTypesClass();

						if ((mbrClass.isEmpty()) || (mbrType.isEmpty())) {
							throw new KSPException(BUS0_errorCode, "Eklenmek istenen tür-tip ilişkisinde tür ve tip boş olamaz!");
						}
						else {
							mbrTypeClass.setMbrClassCodeOid(mbrClass.get("MEMBER_TYPES", 0, "MBR_CLASS_OID").toString());
							mbrTypeClass.setMbrTypeCodeOid(mbrType.get("MEMBER_TYPES", 0, "MBR_TYPE_OID").toString());
							mbrTypeClass.setMbrUserTypeOid(spin.getAsString("MBR_USER_TYPE_OID"));
							mbrTypeClass.setRecordStatus(STATUS_ACTIVE);

							session.save(mbrTypeClass);
						}
					}
					else {
						throw new KSPException(U012_errorCode,
								classCode + " kodlu üye türü ve " + typeCode + " kodlu üye türü arasındaki ilişki birden fazla kez tanımlanmış!");
					}
				}
			}
			else if (spin.get("PROCESS_TYPE").toString().equals("D")) {
				String classCode = spin.get("ClassCode").toString();
				String classDesc = spin.get("ClassDescription").toString();
				String typeCode = spin.get("TypeCode").toString();
				String typeDesc = spin.get("TypeDescription").toString();

				if ((!typeCode.equals("")) && (classCode.equals(""))) {
					Query<?> query = session.createQuery("select mt from MemberType as mt where mt.mbrTypeCode=:type_code");
					query.setParameter("type_code", typeCode);
					List list = query.list();

					if (list.size() > 0) {
						if (list.size() > 1) {
							MkkLogger.log(MkkLevel.WARN, "MemberType tablosu typeCode:" + typeCode
									+ " için birden fazla kayıt vardır. MemberType güncelleme işlemi yapılamaycaktır");
						}
						else {
							MemberType mt = (MemberType) list.get(0);
							if (typeDesc == null || typeDesc.equals("")) {
								throw new KSPException(BUS0_errorCode,
										typeCode + " kodlu üye tipi açıklaması boş girilmiş. Üye tipi açıklaması boş olamaz!");
							}
							mt.setMbrTypeDesc(typeDesc);
							session.save(mt);
						}
					}
					else {
						throw new KSPException(U014_errorCode, "");
					}
				}
				else if ((!classCode.equals("")) && (typeCode.equals(""))) {
					Query<?> query = session.createQuery("select mc from MemberClass as mc where mc.mbrClassCode=:class_code");
					query.setParameter("class_code", classCode);
					Iterator it = query.iterate();
					if (it.hasNext()) {
						if (classDesc == null || classDesc.equals("")) {
							throw new KSPException(BUS0_errorCode,
									classCode + " kodlu üye türü açıklaması boş girilmiş. Üye türü açıklaması boş olamaz!");
						}

						MemberClass memberClass = (MemberClass) it.next();
						memberClass.setMbrClassDesc(classDesc);
						session.save(memberClass);
					}
					else {
						throw new KSPException(U014_errorCode, "");
					}
				}
			}
			else if (spin.get("PROCESS_TYPE").toString().equals("I")) {
				String classCode = spin.get("ClassCode").toString();
				String typeCode = spin.get("TypeCode").toString();
				if ((!typeCode.equals("")) && (classCode.equals(""))) {
					Query<?> query = session.createQuery("select mt from MemberType as mt where mt.mbrTypeCode=:type_code");
					query.setParameter("type_code", typeCode);
					Iterator it = query.iterate();
					if (it.hasNext()) {
						MemberType mt = (MemberType) it.next();
						tmpSP.put("MEMBER_TYPE_OID", mt.getObjid());
						tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
						if (ServiceExecuter.execute(tmpSP).get("EXIST").toBoolean()) {
							throw new KSPException(BUS0_errorCode,
									"Silmek istediğiniz üye tipi bazı üye tanımlarında kullanıldığı için bu tipi silemezsiniz!");
						}
						mt.setRecordStatus(STATUS_DELETED);
						session.update(mt);
					}
					else {
						throw new KSPException(U014_errorCode, typeCode + " kodlu üye tipi bulunamadı!");
					}
				}
				// Delete a class
				else if ((!classCode.equals("")) && (typeCode.equals(""))) {
					Query<?> query = session.createQuery("select mc from MemberClass as mc where mc.mbrClassCode=:class_code");
					query.setParameter("class_code", classCode);
					Iterator it = query.iterate();
					if (it.hasNext()) {
						MemberClass memberClass = (MemberClass) it.next();
						tmpSP.put("MEMBER_CLASS_OID", memberClass.getObjid());
						tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);
						if (ServiceExecuter.execute(tmpSP).get("EXIST").toBoolean()) {
							throw new KSPException(BUS0_errorCode,
									"Silmek istediğiniz üye türü bazı üye tanımlarında kullanıldığı için bu türü silemezsiniz!");
						}
						memberClass.setRecordStatus(STATUS_DELETED);
						session.update(memberClass);
					}
					else {
						throw new KSPException(U014_errorCode, classCode + " kodlu üye sınıfı bulunamadı.");
					}
				}
				// Delete a class-type relation
				else {
					Query<?> query = session.createQuery(
							"select mtc from MbrTypesClass as mtc where mtc.mbrClassCodeOid=:class_code_oid and mtc.mbrTypeCodeOid=:type_code_oid");
					tmpSP.put("MEMBER_TYPE_CODE", spin.get("TypeCode").toString());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);

					String typeCodeOid = ServiceExecuter.execute(tmpSP).get("MEMBER_TYPES", 0, "MBR_TYPE_OID").toString();

					tmpSP.put("MEMBER_CLASS_CODE", spin.get("ClassCode").toString());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);

					String classCodeOid = ServiceExecuter.execute(tmpSP).get("MBR_CLASS_OID").toString();

					query.setParameter("class_code_oid", classCodeOid);
					query.setParameter("type_code_oid", typeCodeOid);
					Iterator it = query.iterate();
					if (it.hasNext()) {
						MbrTypesClass mtc = (MbrTypesClass) it.next();
						spin.put("MEMBER_CLASS_OID", classCodeOid);
						spin.put("MEMBER_TYPE_OID", typeCodeOid);
						spin.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBERS_BY_TYPE_AND_CLASS);

						if (ServiceExecuter.execute(spin).get("EXIST").toBoolean()) {
							throw new KSPException(BUS0_errorCode,
									"Silmek istediğiniz ilişki bazı üye tanımlarında kullanıldığı için bu ilişkiyi silemezsiniz!");
						}
						mtc.setRecordStatus(STATUS_DELETED);
						session.update(mtc);
					}
					else {
						throw new KSPException(U014_errorCode,
								classCode + " kodlu üye sınıfı ve " + typeCode + " kodlu üye tipi arasında ilişki bulunamadı.");
					}
				}
			}

			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put("ERROR_CODE", _0000_errorCode);
			ServiceExecuter.execute(spin);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}