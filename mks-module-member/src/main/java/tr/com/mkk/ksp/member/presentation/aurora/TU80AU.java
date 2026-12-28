/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.member.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_REL_LIST;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.TU80;
import tr.com.mkk.ksp.member.internal.MemberConstants;
import tr.com.mkk.ksp.member.orm.MemberRelationType;

/**
 *
 * To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TU80AU extends AuroraScreenUI {

	/**
	 * 
	 * @param inBag input: - serviceName: MKK_ACCOUNT_PROCESS_MBR_RELATION
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ACCOUNT_PROCESS_MBR_RELATION)
	public static CSBag processMbrRelation(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String type = inBag.get("PROCESS_TYPE").toString();
			
			if (type.equals("LOAD")) {
				Session session = HibernateUtil.getSession();
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select imr.objid, imr.memberRelationType.relationCode, mainMbr.mbrId, mainMbr.title, relMbr.mbrId, relMbr.title ");
				queryBuilder.append("  from MemberRelation imr, Member mainMbr, Member relMbr ");
				queryBuilder.append(" where imr.mainMbrIdOid = mainMbr.objid ");
				queryBuilder.append("   and imr.relMbrIdOid  = relMbr.objid  ");
				
				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				List<Object[]> list   = query.list();
				
				int index = 0;
				for (Object[] resultSet : list) {
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "OBJID"      , String.valueOf(resultSet[0]));
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "REL_TYPE"   , String.valueOf(resultSet[1]));
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "MAIN_MBR_ID", String.valueOf(resultSet[2]));
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "TITLE1"     , String.valueOf(resultSet[3]));
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "REL_MBR_ID" , String.valueOf(resultSet[4]));
					outBag.put(PARAM_KEY_MBR_REL_LIST, index, "TITLE2"     , String.valueOf(resultSet[5]));
					
					index++;
				}
			}
			else {
				SP spIn = new SP();
				spIn.impose(inBag.expose());

				SP messageSP = createMessage(inBag, KSPConstants.UYE, MemberConstants.ACCOUNT_MR_PURPOSE);
				spIn.putAll(messageSP);

				if (type.equals("SAVE")) {
					if (spIn.getAsString("MAIN_MBR_ID").equals("") || spIn.getAsString("REL_MBR_ID").equals(""))
						ExceptionHandler.throwCSException("Her iki üyenin tanımlanması da zorunludur.");
					
					if ("".equals(spIn.getAsString("REL_TYPE_ID")))
						ExceptionHandler.throwCSException("Üye ilişki tipi seçilmesi zorunludur.");
					
					TU80.addMbrRelation(spIn);
				}
				else if (type.equals("DELETE")) {
					TU80.deleteMbrRelation(spIn);
				}
				else if (type.equals("UPDATE")) {
					if ("".equals(spIn.getAsString("REL_TYPE_ID")))
						ExceptionHandler.throwCSException("Üye ilişki tipi seçilmesi zorunludur.");
					
					TU80.updateMbrRelation(spIn);
				}

				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ACCOUNT_GET_MBR_RELATION_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ACCOUNT_GET_MBR_RELATION_TYPES)
	public static CSBag getMemberRelationTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			Query<MemberRelationType> query = session.createQuery("select mrt from MemberRelationType mrt");
			List<MemberRelationType> mbrRelTypeList = query.list();
			
			for (int i = 0; i < mbrRelTypeList.size(); i++) {
				MemberRelationType relationType = mbrRelTypeList.get(i);
				outBag.put("MBR_REL_TYPES", i, "0", relationType.getRelationCode());
				outBag.put("MBR_REL_TYPES", i, "1", relationType.getRelationDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}