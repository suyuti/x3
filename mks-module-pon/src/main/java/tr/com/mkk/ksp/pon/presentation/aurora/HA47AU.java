package tr.com.mkk.ksp.pon.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hazelcast.internal.util.StringUtil;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.pon.internal.PonConstants;

public class HA47AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA47AU_GET_LMT_OPERATION)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String isin         = inBag.get(KSPParameterConstants.PARAM_KEY_ISIN).toString();
		String issueLimitNo = inBag.get(KSPParameterConstants.PARAM_KEY_ISSUE_LIMIT_NO).toString();
		String mbrId        = inBag.get(KSPParameterConstants.PARAM_KEY_MBR_ID).toString();

		if (StringUtil.isNullOrEmpty(isin))
			ExceptionHandler.throwCSException("ISIN bilgisi dolu olmalıdır!");

		if (StringUtil.isNullOrEmpty(issueLimitNo))
			ExceptionHandler.throwCSException("İhraç Limit No bilgisi dolu olmalıdır!");

		if (StringUtil.isNullOrEmpty(mbrId))
			ExceptionHandler.throwCSException("İhraççı Üye bilgisi dolu olmalıdır!");

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select issueLimit.issueLimitNo,                         ");
			queryBuilder.append("       isinMic.isin.isin,                               ");
			queryBuilder.append("       lmtOperation.amount,                             ");
			queryBuilder.append("       isinMic.objid,                                   ");
			queryBuilder.append("       issueLimit.objid                                 ");
			queryBuilder.append("  from LmtIssueLimit issueLimit,                        ");
			queryBuilder.append("       LmtOperation lmtOperation,                       ");
			queryBuilder.append("       IsinsMic isinMic,                                ");
			queryBuilder.append("       Member mbr                                       ");
			queryBuilder.append(" where lmtOperation.issueLimit.objid = issueLimit.objid ");
			queryBuilder.append("   and lmtOperation.isinMicOid       = isinMic.objid    ");
			queryBuilder.append("   and issueLimit.issuerMbrOid       = mbr.objid        ");
			queryBuilder.append("   and issueLimit.issueLimitNo       = :issueLimitNo    ");
			queryBuilder.append("   and issueLimit.opStat             = :opStat          ");
			queryBuilder.append("   and isinMic.isin.isin             = :isin            ");
			queryBuilder.append("   and mbr.mbrId                     = :mbrId           ");

			Query<Object[]> amountQuery = session.createQuery(queryBuilder.toString());
			amountQuery.setParameter(QUERY_PARAM_ISSUE_LIMIT_NO, issueLimitNo);
			amountQuery.setParameter(QUERY_PARAM_OP_STAT,        KSPConstants.OP_STAT_ONAY);
			amountQuery.setParameter(QUERY_PARAM_ISIN,           isin);
			amountQuery.setParameter(QUERY_PARAM_MBR_ID,         mbrId);

			List<Object[]> lmtOperationList = amountQuery.list();

			int counter = 0;
			for (Object[] rowData : lmtOperationList) {
				outBag.put(PARAM_KEY_LIST, counter, PARAM_KEY_ISSUE_LIMIT_NO,            String.valueOf(rowData[0]));
				outBag.put(PARAM_KEY_LIST, counter, PARAM_KEY_ISIN,                      String.valueOf(rowData[1]));
				outBag.put(PARAM_KEY_LIST, counter, PARAM_KEY_AMOUNT,                    String.valueOf(rowData[2]));
				outBag.put(PARAM_KEY_LIST, counter, PARAM_KEY_ISIN_MIC_OID,              String.valueOf(rowData[3]));
				outBag.put(PARAM_KEY_LIST, counter, PonConstants.OLD_ISSUE_LIMIT_NO_OID, String.valueOf(rowData[4]));
				counter++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA47AU_CREATE_LMT_OPERATION_UPDATE)
	public static CSBag createLmtOperationUpdate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		BigDecimal amount = StringUtils.isNotEmpty(inBag.get(PARAM_KEY_AMOUNT).toString()) ? inBag.get(PARAM_KEY_AMOUNT).toBigDecimal() : BigDecimal.ZERO;
		
		try {
			SP spIn = new SP();

			SP spMessage = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, PonConstants.PURPOSE_HA47_LMT_ISSUE_UPDATE);
			SPUtil.copyCSBagIntoSP(inBag, spMessage);
			spIn.putAll(spMessage);

			if (!inBag.existsBagKey(PARAM_KEY_TABLE, 0, PonConstants.OLD_ISSUE_LIMIT_NO_OID))
				ExceptionHandler.throwCSException("Güncellenecek operasyon bulunmamaktadır!");

			if (inBag.getSize(PARAM_KEY_TABLE) > 1)
				ExceptionHandler.throwCSException("Güncellenecek birden fazla operasyon olmamalıdır. HA47AU >> createLmtOperationUpdate() ");

			if (StringUtil.isNullOrEmpty(inBag.get(PonConstants.NEW_ISSUE_LIMIT_NO).toString()))
				ExceptionHandler.throwCSException("Yeni Limit No bilgisi dolu olmalıdır!");

			if (amount.compareTo(BigDecimal.ZERO) <= 0)
				ExceptionHandler.throwCSException("Kullanılacak Nominal bilgisi sıfırdan büyük bir değer olmalıdır.");
			
			spIn.setServiceName(MksServiceEnum.HA47_CREATE_LMT_OPERATION_UPDATE);
			spIn.put(PARAM_KEY_AMOUNT,                    amount);
			spIn.put(PonConstants.OLD_ISSUE_LIMIT_NO_OID, inBag.get(PARAM_KEY_TABLE, 0, PonConstants.OLD_ISSUE_LIMIT_NO_OID).toString());
			spIn.put(PARAM_KEY_ISIN_MIC_OID,              inBag.get(PARAM_KEY_TABLE, 0, PARAM_KEY_ISIN_MIC_OID).toString());
			spIn.put(PonConstants.NEW_ISSUE_LIMIT_NO,     inBag.get(PonConstants.NEW_ISSUE_LIMIT_NO).toString());

			ServiceExecuter.execute(spIn);
			
			createScreenMessage(outBag, "Mesajınız " + spMessage.getAsString("MESSAGE_ID") + " referans numarası ile kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
