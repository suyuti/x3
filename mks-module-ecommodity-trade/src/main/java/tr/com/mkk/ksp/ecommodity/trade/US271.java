package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AGREEMENT_DATE;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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

@Component(name = MksComponent.EcommodityTrade)
public class US271 implements KSPConstants {

	/**
	 * Turib Birebir Gerçekleşmeyen Borç Alacak Sorgulama
	 * 
	 * @author skilic
	 * @since 29-01-2024
	 * @return spOut
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TURIB_GET_PTP_UNREALIZED_DEBT_RECEIVABLE_INQUIRY)
	public SP getUnrealizedDebtReceivableInquiry(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String senderMember = spIn.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode("MBR_CODES_FOR_PTPUNREALDEBTRECVINQSERVICE", "").getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			if (!memberList.contains(senderMember)) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}

			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" SELECT EIGPO.CONTRACT_NO , ");
			queryBuilder.append("        TO_CHAR( EIGPO.SETTLEMENT_DATE , 'YYYYMMDD') ");
			queryBuilder.append("   FROM EC_INV_GROSS_PRE_ORDERS EIGPO ");
			queryBuilder.append(" WHERE  EIGPO.CONTRACT_TYPE = 'B' ");
			queryBuilder.append("    AND EIGPO.OP_STAT = 'ON' ");
			queryBuilder.append("    AND TRUNC(EIGPO.SETTLEMENT_DATE) = TRUNC(SYSDATE) ");
			queryBuilder.append("    AND EIGPO.RECORD_STATUS = 'A' ");

			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			List<Object[]> objectList = query.list();

			if (objectList.isEmpty())
				throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");

			Object[] object;
			for (int i = 0; i < objectList.size(); i++) {
				object = objectList.get(i);
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_CONTRACT_NO, Tools.defaultEmptyIfNull(object[0]));
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_AGREEMENT_DATE, Tools.defaultEmptyIfNull(object[1]));
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}