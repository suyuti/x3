package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.logging.log4j.util.Strings;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HK126 {
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HK126_PROCESS_BATCH)
	public SP process(SP spIn) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();

		try {
			int index = 0;

			BigDecimal amount;
			String sdrMbr     = "";
			String sdrAcc     = "";
			String isinMic    = "";
			String date       = CacheUtil.getGeneralParamValue("HK24_BATCH_PROCESS_DATE", "0");
			MKKDateTime today = new MKKDateTime(true);

			StringBuilder sb = new StringBuilder();
			sb.append("  SELECT GONDEREN_UYE, GONDEREN_HESAP, ISIN_MIC_OID, SUM(MIKTAR)  ");
			sb.append("    FROM (                                                        ");
			sb.append("        SELECT I.MBR_ID_OID       GONDEREN_UYE,                   ");
			sb.append("               AIM.CSD_ACC_ID_OID GONDEREN_HESAP,                 ");
			sb.append("               INS.ISIN_MIC_OID,                                  ");
			sb.append("               SUM (INS.AMOUNT) MIKTAR                            ");
			sb.append("          FROM FAZ1ADM2.INSTRUCTIONS INS,                         ");
			sb.append("               FAZ1ADM2.INST_CODES IC,                            ");
			sb.append("               FAZ1ADM2.ISINS_MICS IM,                            ");
			sb.append("               FAZ1ADM2.ACCS_IN_MBRS AIM,                         ");
			sb.append("	              FAZ1ADM2.ISINS I                                   ");
			sb.append("         WHERE INS.INST_CODE_OID  = IC.OBJID                      ");
			sb.append("           AND IC.INST_CODE       = 'HKBDL'                       ");
			sb.append("           AND INS.ISIN_MIC_OID   = IM.OBJID                      ");
			sb.append("           AND IM.ISIN_OID        = I.OBJID                       ");
			sb.append("           AND I.MBR_ID_OID       = AIM.MBR_ID_OID                ");
			sb.append("           AND AIM.MBR_ACC_NO     = 'IHRACH'                      ");
			sb.append("           AND INS.VL_END_DATE    >= TRUNC(SYSDATE -" + date + ") ");
			sb.append("           AND INS.INST_STAT      = 'OK'                          ");
			sb.append("      GROUP BY I.MBR_ID_OID, AIM.CSD_ACC_ID_OID, INS.ISIN_MIC_OID ");
			sb.append("      UNION ALL                                                   ");
			sb.append("        SELECT I.MBR_ID_OID       GONDEREN_UYE,                   ");
			sb.append("               AIM.CSD_ACC_ID_OID GONDEREN_HESAP,                 ");
			sb.append("               INS.ISIN_MIC_OID,                                  ");
			sb.append("               -SUM (INS.AMOUNT) MIKTAR                           ");
			sb.append("          FROM FAZ1ADM2.INSTRUCTIONS INS,                         ");
			sb.append("               FAZ1ADM2.INST_CODES IC,                            ");
			sb.append("               FAZ1ADM2.ISINS_MICS IM,                            ");
			sb.append("               FAZ1ADM2.ACCS_IN_MBRS AIM,                         ");
			sb.append("	              FAZ1ADM2.ISINS I                                   ");
			sb.append("         WHERE INS.INST_CODE_OID  = IC.OBJID                      ");
			sb.append("           AND IC.INST_CODE IN ('HKOBI','HKBDC')                  ");
			sb.append("           AND INS.ISIN_MIC_OID  = IM.OBJID                       ");
			sb.append("           AND IM.ISIN_OID       = I.OBJID                        ");
			sb.append("           AND I.MBR_ID_OID      = AIM.MBR_ID_OID                 ");
			sb.append("           AND AIM.MBR_ACC_NO    = 'IHRACH'                       ");
			sb.append("           AND INS.VL_END_DATE   >= TRUNC(SYSDATE -" + date + ")  ");
			sb.append("           AND INS.INST_STAT     = 'OK'                           ");
			sb.append("      GROUP BY I.MBR_ID_OID, AIM.CSD_ACC_ID_OID, INS.ISIN_MIC_OID ");
			sb.append("    )                                                             ");
			sb.append("    GROUP BY GONDEREN_UYE, GONDEREN_HESAP, ISIN_MIC_OID           ");
			sb.append("    HAVING SUM(MIKTAR) > 0                                        ");

			Query<Object[]> query = session.createNativeQuery(sb.toString());

			List<Object[]> instructionList = query.list();

			for (Object[] val : instructionList) {
				sdrMbr  = val[0].toString();
				sdrAcc  = val[1].toString();
				isinMic = val[2].toString();
				amount  = (BigDecimal) val[3];
				
				RightUsingUtil.createInstruction(today.toString(),
				        sdrMbr,
				        Strings.EMPTY,
				        sdrAcc,
				        Strings.EMPTY,
				        RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
				        RightUsingUtil.getSubAccountFromCode(KSPConstants.SERBEST),
				        isinMic,
				        RightUsingUtil.getAddDefOid(RightUsingConstants.RIGHT_USING_ADD_DEF),
				        amount,
				        KSPConstants.HAK_KULLANIM_BEDELLI_KULLANIM_CIKIS,
				        spIn.getAsString(PARAM_KEY_MESSAGE_OID),
				        String.valueOf(index),
				        RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
				index++;
			}
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "HKBDC talimatı oluşturulurken hata aldı. " + Tools.stackTraceToString(e));

			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}
