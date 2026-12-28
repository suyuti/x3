/*
 * Created on 14.Nis.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf;

import java.math.BigDecimal;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.etf.internal.ETFConstants;

/**
 * @author aguner
 *
 *         Blokaja alınmış Borsa Yatırım Fonlarının iadesi için yazılmış, periyodik olarak çalışacak bir sınıf.
 */
@Component(name = MksComponent.ExchangeTradeFund)
public class BF14 implements ErrorConstants, ETFConstants {

	/**
	 * Validator için yazılmış fonksiyonlar...
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static void return_Blocked_Periodically_validate(SP inSp) throws KSPException {
	}

	/**
	 * SERVICE_BF_BATCH_JOB
	 * 
	 * BF14 blokaja alınmış kıymetlerin iadesi için periyodik olarak çalışacak servis.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_BF_BATCH_JOB, validatorMethod = "return_Blocked_Periodically_validate")
	public SP return_Blocked_Periodically(SP inSp) throws KSPException {

		SP outSp = new SP();

		try {

			String fblkSubAccOid = "";
			String serbSubAccOid = "";

			String msgIdOid = inSp.getAsString("MESSAGE_OID");

			// Serbest Alt Hesabı Oid
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.SERBEST);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				serbSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// FBLK Alt Hesabı Oid
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
			tempSp.put("subAccCode", KSPConstants.BORSA_YATIRIM_FONLARI_ALT_HESABI);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				fblkSubAccOid = tempSp.get("subAccOid").toString();
			}
			else {
				throw new KSPException(TM44_errorCode, "Sistem Hatası. Alan Alt Hesap Sistemde Bulunamadı!.");
			}

			// FBLK alt hesabında blokajda kalmış kıymetleri bulalım ...
			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.BALANCE_GET_SUBACCOUNT_BALANCES);
			tempSp.put("SUBACCOUNT_OID", fblkSubAccOid);
			tempSp.put("VALID_FROM", MKKDateTimeUtil.addDays(-1).toString());
			SP balanceSp = ServiceExecuter.execute(tempSp);

			int totalSize = balanceSp.getSize("BALANCE");
			inSp.put(KSPConstants.JOB_QUERY_SIZE, totalSize);

			// Bütün FBLK da kalmış blokajı kaldıralım ...

			for (int i = 0; i < totalSize; i++) {
				// Member Oid yi alalim
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSp.put("ACC_OID", balanceSp.getAsString("BALANCE", i, "ACCOUNT_OID"));
				tempSp = ServiceExecuter.execute(tempSp);
				String mbrOid = tempSp.getAsString("MBR_OID");

				String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");

				// Talimat Oid sini alalim
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
				tempSp.put("MKK_INST_CODE", ETFConstants.BORSA_YATIRIM_FONLARI_BLOKAJ_COZME_TALIMATI);
				tempSp = ServiceExecuter.execute(tempSp);
				String instCodeOid = tempSp.getAsString("MKK_INST_CODE_OID");

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
				tempSp.put("MKK_INST_ID", talimatId);
				tempSp.put("MKK_INST_SEQ_NO", Integer.toString(1));
				tempSp.put("MKK_INST_CODE_OID", instCodeOid);
				tempSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", balanceSp.getAsString("BALANCE", i, "ADD_DEF_CODE_OID"));
				tempSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
				tempSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
				tempSp.put("MKK_INST_AMOUNT", balanceSp.getAsString("BALANCE", i, "BALANCE"));
				tempSp.put("MKK_INST_REMAINDER", balanceSp.getAsString("BALANCE", i, "BALANCE"));
				tempSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
				tempSp.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
				tempSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
				tempSp.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
				tempSp.put("MKK_INST_PIECED", "N");
				tempSp.put("MKK_INST_PRIORITY", new BigDecimal("50").toString());
				tempSp.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
				tempSp.put("MKK_INST_TO_MEMBER_OID", mbrOid);
				tempSp.put("MKK_INST_FROM_ACC_OID", balanceSp.getAsString("BALANCE", i, "ACCOUNT_OID"));
				tempSp.put("MKK_INST_TO_ACC_OID", balanceSp.getAsString("BALANCE", i, "ACCOUNT_OID"));
				tempSp.put("MKK_INST_ISINMIC_OID", balanceSp.getAsString("BALANCE", i, "ISIN_MIC_OID"));
				tempSp.put("MKK_INST_FROM_SUB_OID", fblkSubAccOid);
				tempSp.put("MKK_INST_TO_SUB_OID", serbSubAccOid);
				tempSp.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0").toString());
				tempSp.put("MKK_INST_MSG_SEQ_NO", "1");
				tempSp.put("MKK_INST_MSG_ID_OID", msgIdOid);

				// Yeni Talimat Oluştur.
				tempSp = ServiceExecuter.execute(tempSp);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}
}