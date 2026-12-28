/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.member;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RELATION_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.internal.MemberUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberRelation;
import tr.com.mkk.ksp.member.orm.MemberRelationType;

public class TU80 {

	private TU80() {}
	
	/**
	 * Yeni Üye ilişki ekler.
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP addMbrRelation(SP inSP) throws KSPException {
		return addOrUpdateMbrRelation(inSP.getAsString("MAIN_MBR_ID"), inSP.getAsString("REL_MBR_ID"), inSP.getAsString("REL_TYPE_ID"), "");
	}
	
	/**
	 * Mevcut ilişkiyi günceller
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP updateMbrRelation(SP inSP) throws KSPException {
		return addOrUpdateMbrRelation(inSP.getAsString("MAIN_MBR_ID"), inSP.getAsString("REL_MBR_ID"), inSP.getAsString("REL_TYPE_ID"), inSP.getAsString("OBJID"));
	}
	
	@SuppressWarnings("unchecked")
	private static SP addOrUpdateMbrRelation(String mainMbrId, String relMbrId, String relationTypeCode, String objid) throws KSPException {
		try {
			Member mainMember = MemberUtil.getMember(mainMbrId);
			if (mainMember == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu 1 tanımlı olmalıdır");
			
			Member relMember = MemberUtil.getMember(relMbrId);
			if (relMember == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu 2 tanımlı olmalıdır");
			
			String mbrIdOid1 = mainMember.getObjid();
			String mbrIdOid2 = relMember.getObjid();

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select imr from MemberRelation imr");
			queryBuilder.append(" where ((imr.mainMbrIdOid = :mbrIdOid1 and imr.relMbrIdOid = :mbrIdOid2)");
			queryBuilder.append("          or (imr.mainMbrIdOid = :mbrIdOid2 and imr.relMbrIdOid = :mbrIdOid1))");
			if (!"".equals(relationTypeCode))
				queryBuilder.append(" and imr.memberRelationType.relationCode =:relationTypeCode");
		
			Query<MemberRelation> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mbrIdOid1", mbrIdOid1);
			query.setParameter("mbrIdOid2", mbrIdOid2);
			if (!"".equals(relationTypeCode))
				query.setParameter("relationTypeCode", relationTypeCode);
			
			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.GE047_errorCode, "Güncellenmek istenen üye ilişkisi daha önce tanımlanmamış olmalıdır.");

			MemberRelation memberRelation;
			if (StringUtils.isNotEmpty(objid)) {
				memberRelation = session.get(MemberRelation.class, objid);
				if (memberRelation == null)
					throw new KSPException(ErrorConstants.GE048_errorCode, "Güncellenmek istenen üye ilişkisi tanımlı olmalıdır.");
			}
			else
				memberRelation = new MemberRelation();

			memberRelation.setMemberRelationType(getRelationTypeByCode(relationTypeCode));
			memberRelation.setMainMbrIdOid(mbrIdOid1);
			memberRelation.setRelMbrIdOid(mbrIdOid2);
			
			session.saveOrUpdate(memberRelation);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * Gelir Üye İlişkisi siler.
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	public static SP deleteMbrRelation(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MemberRelation deleteImr = session.get(MemberRelation.class, inSP.getAsString("OBJID"));
			if (deleteImr == null) {
				throw new KSPException(ErrorConstants.GE048_errorCode, "Güncellenmek istenen üye ilişkisi tanımlı olmalıdır.");
			}
			else {
				deleteImr.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(deleteImr);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * getRelationTypeByCode
	 * 
	 * @param relationTypeCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MemberRelationType getRelationTypeByCode(String relationTypeCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			if (!"".equals(relationTypeCode)) {
				Query<MemberRelationType> q = session.createQuery("select distinct mrt from MemberRelationType mrt where mrt.relationCode= :relationCode ");
				q.setParameter(QUERY_PARAM_RELATION_CODE, relationTypeCode);
				List<MemberRelationType> list = q.list();
				if (!list.isEmpty())
					return list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}