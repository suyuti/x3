package tr.com.mkk.ksp.swiftintegration.util;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;

public class SwiftUtil {

	public static String getMbrBicCode(String mbrId, String cbFlag) throws KSPException {
		
		String bicCode = "";
		
		try {
			
			Session session = HibernateUtil.getSession();
			
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic where bic.mbrIdOid = :mbrIdOid ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrIdOid", new MemberModel().findByMbrId(mbrId).getObjid());
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			
			List<?> list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
			
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return bicCode;
	}
	
}
