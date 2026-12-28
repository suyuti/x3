
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserType;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author yyilmaz
 * @see RP322 Mesaj Fonksiyon Tanımı Raporu
 */
public class RP322 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		SP spOut = new SP();

		String msgCode = bagIn.get("MESAJ_KODU").toString();
		String msgFunc = bagIn.get("MESAJ_ISLEVI").toString();
		String userType = bagIn.get("KULLANICI_TIPI").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/*RP322 Mesaj Fonksiyon Tanımı Raporu */ ");

		if (StringUtils.isEmpty(userType)) {

			strSql.append("SELECT  tb.mesaj_kodu, tb.mesaj_adi, tb.mesaj_islevi, tb.islev_adi, ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '1', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '1', 'VAR'))) MKK,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '2', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '2', 'VAR'))) TCMB, ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '3', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '3', 'VAR'))) DDK,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '4', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '4', 'VAR'))) TVS,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '5', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '5', 'VAR'))) AKA,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '6', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '6', 'VAR'))) AK,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '7', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '7', 'VAR'))) IHRA, ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, '8', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, '8', 'VAR'))) IHR,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'O', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'O', 'VAR'))) OI,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'X', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'X', 'VAR'))) SYS,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'I', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'I', 'VAR'))) IVR,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'S', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'S', 'VAR'))) SMS,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'W', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'W', 'VAR'))) WEB,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'E', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'E', 'VAR'))) EKKLD_A,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'F', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'F', 'VAR'))) EKKYS_A,  ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'G', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'G', 'VAR'))) EKKD_A,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'Y', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'Y', 'VAR'))) EKKYS,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'D', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'D', 'VAR'))) EKKD,   ");
			strSql.append("DECODE (MAX (DECODE (tb.user_mbr_type, 'L', 'VAR')),NULL, 'YOK',MAX (DECODE (tb.user_mbr_type, 'L', 'VAR'))) EKKLD   ");
			strSql.append("FROM ( ");
			strSql.append("SELECT DISTINCT mt.msg_type mesaj_kodu, mt.msg_type_desc mesaj_adi, ");
			strSql.append("mf.msg_function mesaj_islevi,mf.func_desc islev_adi, mut.user_mbr_type ");
			strSql.append("FROM msg_functions mf,msg_types mt,msg_usertype_auth mua,mbr_user_types mut ");
			strSql.append("WHERE mf.record_status = 'A' ");
			strSql.append("AND mt.record_status = 'A' ");
			strSql.append("AND mua.record_status = 'A' ");
			strSql.append("AND mut.record_status = 'A' ");
			strSql.append("AND mf.msg_type_oid = mt.objid ");
			strSql.append("AND mua.msg_func_oid = mf.objid ");
			strSql.append("AND mua.user_type = mut.user_mbr_type ");

			if (!StringUtils.isEmpty(msgCode)) {
				strSql.append(" AND MT.MSG_TYPE= ? ");
				spOut.put("PARAMS", index++, "-1", msgCode);
			}

			if (!StringUtils.isEmpty(msgFunc)) {
				strSql.append(" AND MF.MSG_FUNCTION = ? ");
				spOut.put("PARAMS", index++, "-1", msgFunc);
			}

			strSql.append(") tb ");
			strSql.append("GROUP BY tb.mesaj_kodu, tb.mesaj_adi, tb.mesaj_islevi, tb.islev_adi ");
			strSql.append("ORDER BY 1,3  ");
		}

		else {

			strSql.append("select MESAJ_KODU, MESAJ_ADI, MESAJ_ISLEVI,ISLEV_ADI, MKK,TCMB,DDK,TVS,AKA,AK,IHRA,IHR,OI,IVR,SMS,SYS,EKKLD,EKKYS,EKKD,EKKLD_A,EKKYS_A,EKKD_A,WEB from( ");
			strSql.append("select distinct MT.MSG_TYPE  MESAJ_KODU, MT.MSG_TYPE_DESC  MESAJ_ADI, ");
			strSql.append("MF.MSG_FUNCTION MESAJ_ISLEVI ,MF.FUNC_DESC ISLEV_ADI , ");
			strSql.append("case when MUA.USER_TYPE='1' then 'VAR'  else  ''  end MKK,  ");
			strSql.append("case when MUA.USER_TYPE='2' then 'VAR'  else  ''  end TCMB, ");
			strSql.append("case when MUA.USER_TYPE='3' then 'VAR'  else  ''  end DDK,  ");
			strSql.append("case when MUA.USER_TYPE='4' then 'VAR'  else  ''  end TVS,  ");
			strSql.append("case when MUA.USER_TYPE='5' then 'VAR'  else  ''  end AKA,  ");
			strSql.append("case when MUA.USER_TYPE='6' then 'VAR'  else  ''  end AK,   ");
			strSql.append("case when MUA.USER_TYPE='7' then 'VAR'  else  ''  end IHRA, ");
			strSql.append("case when MUA.USER_TYPE='8' then 'VAR'  else  ''  end IHR,  ");
			strSql.append("case when MUA.USER_TYPE='O' then 'VAR'  else  ''  end OI,   ");
			strSql.append("case when MUA.USER_TYPE='X' then 'VAR'  else  ''  end SYS,   ");
			strSql.append("case when MUA.USER_TYPE='I' then 'VAR'  else  ''  end IVR,  ");
			strSql.append("case when MUA.USER_TYPE='S' then 'VAR'  else  ''  end SMS,  ");
			strSql.append("case when MUA.USER_TYPE='L' then 'VAR'  else  ''  end EKKLD,  ");
			strSql.append("case when MUA.USER_TYPE='Y' then 'VAR'  else  ''  end EKKYS,  ");
			strSql.append("case when MUA.USER_TYPE='D' then 'VAR'  else  ''  end EKKD,  ");
			strSql.append("case when MUA.USER_TYPE='E' then 'VAR'  else  ''  end EKKLD_A,  ");
			strSql.append("case when MUA.USER_TYPE='F' then 'VAR'  else  ''  end EKKYS_A,  ");
			strSql.append("case when MUA.USER_TYPE='G' then 'VAR'  else  ''  end EKKD_A,  ");
			strSql.append("case when MUA.USER_TYPE='W' then 'VAR'  else  ''  end WEB   ");
			strSql.append("from MSG_FUNCTIONS mf,MSG_TYPES mt,MSG_USERTYPE_AUTH mua,MBR_USER_TYPES mut ");
			strSql.append("where MF.RECORD_STATUS='A' and MT.RECORD_STATUS='A' and mua.record_status='A' and mut.record_status='A' ");
			strSql.append("and MF.MSG_TYPE_OID=MT.OBJID ");
			strSql.append("and MUA.MSG_FUNC_OID=MF.OBJID ");

			if (!StringUtils.isEmpty(msgCode)) {
				strSql.append(" AND MT.MSG_TYPE= ? ");
				spOut.put("PARAMS", index++, "-1", msgCode);
			}

			if (!StringUtils.isEmpty(msgFunc)) {
				strSql.append(" AND MF.MSG_FUNCTION = ? ");
				spOut.put("PARAMS", index++, "-1", msgFunc);
			}

			strSql.append(" AND mua.user_type = ? ");
			spOut.put("PARAMS", index++, "-1", userType);

			strSql.append(") order by 1,3 ");

		}

		spOut.put("SQL_STR", strSql.toString());
		return spOut;

	}

	// GET_USER_TYPES_SEPARATE_FOR_RP322
	@AuroraService(serviceName = AuroraServiceEnum.GET_USER_TYPES_SEPARATE_FOR_RP322, messagePurpose = AuroraPurposeEnum.PURPOSE_GET_USER_TYPES_SEPARATE_FOR_RP322)
 public static CSBag getUserTypesForRp322(CSBag bagIn) throws CSException {

		CSBag bagOut = new CSBag();
		Session session = null;
		List<?> list;
		try {
			session = HibernateUtil.getSession();
			String userCode = bagIn.get("USER_CODE").toString();

			SP sp = new SP();
			sp.put("USER_CODE", userCode);
			sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			SP userSP = ServiceExecuter.execute(sp);

			String userType = userSP.getAsString("USER_TYPE");
			String userMbrIdOid = userSP.getAsString("MBR_ID_OID");

			sp = new SP();
			sp.put("OID", userMbrIdOid);
			sp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			ServiceExecuter.execute(sp);
			StringBuilder sb = new StringBuilder();
			ArrayList<String> userTypes = new ArrayList<String>();

			sb.append(" select type from MbrUserType type ");
			if (!KSPConstants.MKK_KULLANICISI.equals(userType)) {
				sb.append("where type.userMbrType in (:mbrUserType)");
			}
			Query<?> queryUser = session.createQuery(sb.toString());
			if (!KSPConstants.MKK_KULLANICISI.equals(userType)) {
				if (KSPConstants.ARACI_KURULUS_ANA_YETKILISI.equals(userType)) {
					userTypes.add("5");
					userTypes.add("6");
					queryUser.setParameterList("mbrUserType", userTypes);
				}
				else if (KSPConstants.IHRACCI_ANA_YETKILISI.equals(userType)) {
					userTypes.add("7");
					userTypes.add("8");
					queryUser.setParameterList("mbrUserType", userTypes);
				}

				else {
					userTypes.add(userType);
					queryUser.setParameterList("mbrUserType", userTypes);
				}

				bagOut.put("USER_TYPE_LOAD", userType);
			}

			list = queryUser.list();

			for (int i = 0; i < list.size(); i++) {

				MbrUserType mbrUserType = (MbrUserType) list.get(i);
				bagOut.put("USER_TYPE", i, 0, mbrUserType.getUserMbrType());
				bagOut.put("USER_TYPE", i, 1, mbrUserType.getDescription());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e.toString());
		}
		finally {

		}
		return bagOut;

	}
}
