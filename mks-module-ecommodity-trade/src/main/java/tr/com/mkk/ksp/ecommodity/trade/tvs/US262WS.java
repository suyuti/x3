package tr.com.mkk.ksp.ecommodity.trade.tvs;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MEMBER;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;


@Component(name = MksComponent.EcommodityTrade)
public class US262WS implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TTD_TVS_EC_COMFORMITY_QUERY)
	public SP ttdECComformityQuery(SP spIn) throws KSPException {

		SP spOut = new SP();

		try {

			String accountNo = spIn.getAsStringNotFound(PARAM_KEY_ACCOUNT_NO);
			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);

			if (!CacheUtil.getGeneralParamValue(USConstants.TVS_TTD_POOL_ACCOUNT_NUMBER, "TTTAH").equals(accountNo)) {
				throw new KSPException(US150_errorCode, "Hesap numarası olarak yalnızca Takas Bank'ın havuz hesap numarası gönderilebilir.");
			}

			
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode("MBR_CODES_FOR_TVS_SERVICES", "TVS").getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}
			

			Session session = HibernateUtil.getSession();
			
			StringBuilder stringQuery = new StringBuilder();		
			
		     stringQuery.append(" SELECT I.ISIN, ");
             stringQuery.append("        S.ADD_DEF_CODE, ");
             stringQuery.append("        AIM.MBR_ACC_NO, ");
             stringQuery.append("        B.BALANCE ");
             stringQuery.append("  FROM  BALANCES B, ");
             stringQuery.append("        ISINS I, ");
             stringQuery.append("        ISINS_MICS IM, ");
             stringQuery.append("        SEC_ADDITIONAL_DEFS S, ");
             stringQuery.append("        ACCS_IN_MBRS AIM, ");
             stringQuery.append("        ACCOUNTS A ");
             stringQuery.append("  WHERE B.IS_LAST = 'E' ");
             stringQuery.append("    AND TRUNC(B.CREATION_DATE)= TRUNC(SYSDATE)");
             stringQuery.append("    AND I.RECORD_STATUS = 'A' ");
             stringQuery.append("    AND S.RECORD_STATUS = 'A' ");
             stringQuery.append("    AND AIM.RECORD_STATUS = 'A' ");
             stringQuery.append("    AND A.RECORD_STATUS = 'A' ");
             stringQuery.append("    AND IM.RECORD_STATUS = 'A' ");
             stringQuery.append("    AND AIM.MBR_ACC_NO = :accountNo ");
             stringQuery.append("    AND AIM.MBR_ID_OID = ( SELECT objid FROM MEMBERS M WHERE M.MBR_ID = :senderMember AND M.RECORD_STATUS = 'A') ");
             stringQuery.append("    AND B.ISIN_MIC_OID = IM.OBJID ");
             stringQuery.append("    AND IM.ISIN_OID = I.OBJID ");
             stringQuery.append("    AND A.OBJID = AIM.CSD_ACC_ID_OID ");
             stringQuery.append("    AND B.CSD_ACC_ID_OID = A.OBJID ");
             stringQuery.append("    AND B.ADD_DEF_CODE_OID = S.OBJID ");
		
			Query<Object[]> query = session.createSQLQuery(stringQuery.toString());

			query.setParameter(QUERY_PARAM_ACCOUNT_NO, accountNo);
			query.setParameter(QUERY_PARAM_SENDER_MEMBER, senderMember);
			
			query.setMaxResults(Integer.parseInt(CacheUtil.getGeneralParamValue("TVS_TTD_CONFORMITY_QUERY_LIST_SIZE", "1000")));

			List<Object[]> list = query.list();
			if(!list.isEmpty()) {
				for(int i=0; i < list.size();i++) {
					Object[] row = list.get(i);
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(row[0]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(row[1]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_ACCOUNT_NO, Tools.defaultEmptyIfNull(row[2]));
					spOut.put(PARAM_KEY_LIST, i,PARAM_KEY_BALANCE, Tools.defaultEmptyIfNull(row[3]));
				}
			} 
			else {
				throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
			} 

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}

}
