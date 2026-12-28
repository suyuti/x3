package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_UYE_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DURUM_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * TM118
 * 
 * @date 14.07.2009
 * @author yyilmaz
 */
public class TM118AU extends AuroraScreenUI {

	/**
	 * Service:MKK_SECURITIES_TM118_GET_DIST_MEMBER
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM118_GET_DIST_MEMBER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM118_GET_DIST_MEMBER)
	public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String opStat  = inBag.get(PARAM_KEY_OP_STAT).toString();
			String opStat2 = inBag.existsBagKey(PARAM_KEY_OP_STAT2) ? inBag.get(PARAM_KEY_OP_STAT2).toString() : "";
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select m1.mbrId, i.isin, m2.mbrId, aim.mbrAccNo ,mem.opStat, mem.objid , i.isinDesc,m1.title, m2.title ");
			queryBuilder.append("  from DistMbrsForVarantIsin mem,Isin i,Member m1,Member m2,AccsInMbr aim ");
			queryBuilder.append(" where mem.isinOid = i.objid ");
			queryBuilder.append("   and mem.issuerMbrIdOid = m1.objid ");
			queryBuilder.append("   and mem.distMbrIdOid = m2.objid ");
			queryBuilder.append("   and mem.distCsdAccIdOid = aim.account.objid ");
			queryBuilder.append("   and mem.apFlag = :active ");
			
			if (StringUtils.equals(opStat, SecuritiesConstants.OP_STAT_ENTRY) || StringUtils.equals(opStat, SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
				queryBuilder.append("and m1.mbrId = :mbrId ");

			if (!StringUtils.equals(opStat, SecuritiesConstants.OP_STAT_ENTRY) && !StringUtils.equals(opStat, SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS))
				queryBuilder.append("and m2.mbrId = :mbrId ");

			if (!StringUtils.isEmpty(opStat) && !StringUtils.isEmpty(opStat2))
				queryBuilder.append(" and mem.opStat in( :opStat , :opStat2)");
			else
				queryBuilder.append(" and mem.opStat in( :opStat )");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			if (!StringUtils.isEmpty(opStat) && !StringUtils.isEmpty(opStat2)) {
				query.setParameter("opStat", opStat);
				query.setParameter("opStat2", opStat2);
			}
			else
				query.setParameter("opStat", opStat);
			
			query.setParameter("mbrId",  inBag.get(PARAM_KEY_IHRACCI_UYE).toString());
			query.setParameter("active", KSPConstants.ACTIVE);
			
			int i = 0;
			List<Object[]> resultList = query.list();
			
			for (Object[] row : resultList) {
				String ihracciUyeKodu = String.valueOf(row[0]);
				String isin           = String.valueOf(row[1]);
				String araciUyeKodu   = String.valueOf(row[2]);
				String hesapNo        = String.valueOf(row[3]);
				String state          = String.valueOf(row[4]);

				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ARACI_UYE_KODU		, araciUyeKodu);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP_NO			, hesapNo);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN				, isin);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_IHRACCI_UYE_KODU	, ihracciUyeKodu);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DURUM_KODU			, state);
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID				, String.valueOf(row[5]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_DESC			, String.valueOf(row[6]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_IHRACCI_UYE_UNVAN	, String.valueOf(row[7]));
				outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_ARACI_UYE_UNVAN	, String.valueOf(row[8]));
				i++;
			}
		}
		catch (Exception cse) {
			ExceptionHandler.throwCSException(cse);
		}
		
		return outBag;
	}

	/**
	 * @service MKK_SECURITIES_TM118_CREATE
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_TM118_CREATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_TM118_CREATE)
	public static CSBag create(CSBag inBag) throws CSException {
		
		try {
			String purpose = "";
			String processType   = inBag.get(PARAM_KEY_PROCESS_TYPE).toString();
			String opstat = inBag.get(PARAM_KEY_OP_STAT).toString();

			SP serviceSP = new SP();
			if (StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_APPROVE, processType)) {
				if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_APPROVE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_APPROVE_DIST_MBR_ENTRY;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_APPROVE_UPDATE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_APPROVE_DIST_MBR_UPDATE;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_APPROVE, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_ACCEPT_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_ACCEPT_DIST_MBR_ENTRY;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_KABUL_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_APPROVE_ACCEPT_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_APPROVE_DIST_MBR_ACCEPT;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_RED_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_APPROVE_REFUSE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_APPROVE_DIST_MBR_REFUSE;
				}
			}
			else if (StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_CANCEL, processType)) {
				if (StringUtils.equals(SecuritiesConstants.OP_STAT_ENTRY, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_CANCEL_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_CANCEL_DIST_MBR_ENTRY;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_GUNCELLEME_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_CANCEL_UPDATE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_CANCEL_DIST_MBR_UPDATE;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_APPROVE, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_REFUSE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_REFUSE_DIST_MBR_ENTRY;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_KABUL_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_CANCEL_ACCEPT_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_CANCEL_DIST_MBR_ACCEPT;
				}
				else if (StringUtils.equals(SecuritiesConstants.OP_STAT_RED_GIRIS, opstat)) {
					serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM118_CANCEL_REFUSE_ENTRY);
					purpose = SecuritiesConstants.PURPOSE_TM118_CANCEL_DIST_MBR_REFUSE;
				}
			}

			serviceSP = serviceSP.putAll(createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose));

			boolean acceptableRecord = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); ++i) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toBoolean()) {
					acceptableRecord = true;
					
					serviceSP.put(PARAM_KEY_OBJID			 , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
					serviceSP.put(PARAM_KEY_ARACI_UYE_KODU   , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ARACI_UYE_KODU).toString());
					serviceSP.put(PARAM_KEY_HESAP_NO	     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP_NO).toString());
					serviceSP.put(PARAM_KEY_ISIN		     , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString());
					serviceSP.put(PARAM_KEY_IHRACCI_UYE_KODU , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_IHRACCI_UYE_KODU).toString());
					serviceSP.put(PARAM_KEY_DURUM_KODU		 , opstat);
					serviceSP.put(PARAM_KEY_ISIN_DESC		 , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN_DESC).toString());
					serviceSP.put(PARAM_KEY_IHRACCI_UYE_UNVAN, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_IHRACCI_UYE_UNVAN).toString());
					serviceSP.put(PARAM_KEY_ARACI_UYE_UNVAN	 , inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ARACI_UYE_UNVAN).toString());
					ServiceExecuter.execute(serviceSP);
				}
			}
			
			if (!acceptableRecord)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçiniz.");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return new CSBag();
	}
}