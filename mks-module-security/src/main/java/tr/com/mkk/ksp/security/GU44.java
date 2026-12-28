package tr.com.mkk.ksp.security;

import java.math.BigDecimal;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.security.internal.SecurityUtil;
import tr.com.mkk.ksp.unknownshare.orm.PhysicVirtueEntrance;

/**
 * @author vdogan
 * @ex-author abaser
 */

@Component(name = MksComponent.Security)
public class GU44 {

	public GU44() {
	}

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UNKNOWNSHARE_SEC_DEMATERIAL_CONTROL)
	public SP process(SP spIn) throws KSPException {

		SP spOut = new SP();
		SP spProcessInst = new SP();
		SP spInstProcess = new SP();
		SP spUisProcessInst = new SP();
		SP spUisInstProcess = new SP();
		Session session = null;
		SP instComp = new SP();
		boolean success = true;

		MKKDateTime startTime = new MKKDateTime(false);
		MKKDateTime endTime;

		int orderSum = 0;
		try {

			session = HibernateUtil.getSession();
			spInstProcess.setServiceName(MksServiceEnum.MKK_UNKNOWNSHARE_GU44_DISTANCE_INST_PROCESS);
			spInstProcess = ServiceExecuter.executeInNewTx(spInstProcess);

			for (int i = 0; i < spInstProcess.getSize("INST_TABLE"); i++) {
				orderSum++;
				success = false;

				SP spInstCode = new SP();
				spInstCode.put("MSG_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				spInstCode.put("MSG_SEQ_NO", spInstProcess.getAsString("INST_TABLE", i, "MSG_SEQ_NO"));
				spInstCode.setServiceName(MksServiceEnum.FIND_INSTRUCTION_CODE_BY_MSG_OID);
				spInstCode = ServiceExecuter.executeInNewTx(spInstCode);

				String instCode = spInstCode.getAsString("INST_CODE");

				instComp.put("OP_DATE", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
				instComp.put("MODULE_NAME", "BP");
				instComp.put("OP_DETAIL", "Fizikiden Kaydiye Dönüşüm Talimat");
				instComp.put("MSG_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				instComp.put("MSG_SEQ_NO", spInstProcess.getAsString("INST_TABLE", i, "MSG_SEQ_NO"));

				if (instCode.equals(KSPConstants.FIZIKSELDEN_KAYDIYE_GECIS_IPTAL_TALIMATI)) {
					instComp.put("SDR_MBR_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
					instComp.put("SDR_ACC_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
					instComp.put("SDR_SUBACC_CODE_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
					instComp.put("RCV_MBR_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
					instComp.put("RCV_ACC_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					instComp.put("RCV_SUBACC_CODE_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
				}
				else {
					instComp.put("SDR_MBR_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
					instComp.put("SDR_ACC_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					instComp.put("SDR_SUBACC_CODE_OID", spInstProcess.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
					instComp.put("RCV_MBR_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
					instComp.put("RCV_ACC_ID_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
					instComp.put("RCV_SUBACC_CODE_OID", spInstProcess.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
				}

				instComp.put("ISIN_MIC_OID", spInstProcess.getAsString("INST_TABLE", i, "ISIN_MIC_OID"));
				instComp.put("ADD_DEF_CODE_OID", spInstProcess.getAsString("INST_TABLE", i, "ADD_DEF_CODE_OID"));
				instComp.put("AMOUNT", spInstProcess.getAsString("INST_TABLE", i, "AMOUNT"));
				instComp.put("BATCH_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				instComp.put("EXPLANATION", "Hata");
				instComp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				ServiceExecuter.execute(instComp);
			}

			spProcessInst.setServiceName(MksServiceEnum.MKK_UNKNOWNSHARE_GU44_DISTANCE_PROCESS_INST);
			spProcessInst = ServiceExecuter.executeInNewTx(spProcessInst);

			@SuppressWarnings("unchecked")
			Query<PhysicVirtueEntrance> query = session.createQuery("select re from PhysicVirtueEntrance as re where re.msgIdOid=:msgIdOid and re.msgSeqNo=:msgSeqNo ");
			
			for (int i = 0; i < spProcessInst.getSize("INST_TABLE"); i++) {
				orderSum++;
				success = false;

				String instCode = "";

				query.setParameter("msgIdOid", spProcessInst.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				query.setParameter("msgSeqNo", new BigDecimal(spProcessInst.getAsString("INST_TABLE", i, "MSG_SEQ_NO")));
				PhysicVirtueEntrance transferDetail =  query.list().get(0);

				if (transferDetail.getOpStat().equals(KSPConstants.ORDER_STATUE_REFUSE))
					instCode = KSPConstants.FIZIKSELDEN_KAYDIYE_GECIS_IPTAL_TALIMATI;

				instComp.put("OP_DATE", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
				instComp.put("OP_DETAIL", "Fizikiden Kaydiye Dönüşüm İşlem");
				instComp.put("MODULE_NAME", "BP");
				instComp.put("MSG_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				instComp.put("MSG_SEQ_NO", spProcessInst.getAsString("INST_TABLE", i, "MSG_SEQ_NO"));

				if (instCode.equals(KSPConstants.FIZIKSELDEN_KAYDIYE_GECIS_IPTAL_TALIMATI)) {
					instComp.put("SDR_MBR_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
					instComp.put("SDR_ACC_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
					instComp.put("SDR_SUBACC_CODE_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
					instComp.put("RCV_MBR_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
					instComp.put("RCV_ACC_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					instComp.put("RCV_SUBACC_CODE_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
				}
				else {
					instComp.put("SDR_MBR_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
					instComp.put("SDR_ACC_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					instComp.put("SDR_SUBACC_CODE_OID", spProcessInst.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
					instComp.put("RCV_MBR_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
					instComp.put("RCV_ACC_ID_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
					instComp.put("RCV_SUBACC_CODE_OID", spProcessInst.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
				}

				instComp.put("ISIN_MIC_OID", spProcessInst.getAsString("INST_TABLE", i, "ISIN_MIC_OID"));
				instComp.put("ADD_DEF_CODE_OID", spProcessInst.getAsString("INST_TABLE", i, "ADD_DEF_CODE_OID"));
				instComp.put("AMOUNT", spProcessInst.getAsString("INST_TABLE", i, "AMOUNT"));
				instComp.put("BATCH_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				instComp.put("EXPLANATION", "Hata");

				instComp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				ServiceExecuter.execute(instComp);
			}

			spUisInstProcess.setServiceName(MksServiceEnum.MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_INST_PROCESS);
			spUisInstProcess = ServiceExecuter.executeInNewTx(spUisInstProcess);

			for (int i = 0; i < spUisInstProcess.getSize("INST_TABLE"); i++) {
				orderSum++;
				success = false;

				instComp.put("OP_DATE", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
				instComp.put("MODULE_NAME", KSPConstants.BILINMEYEN_PAYLAR);
				if (spUisInstProcess.getAsString("INST_TABLE", i, "INST_CODE").equals(KSPConstants.DONUSECEK_PAY_ONAY_TALIMATI))
					instComp.put("OP_DETAIL", "BP Dönüşüm Bildirim Talimat");
				else
					instComp.put("OP_DETAIL", "BP Onaylanmış Dönüşüm İptal Talimat");

				instComp.put("MSG_ID_OID", spUisInstProcess.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				instComp.put("MSG_SEQ_NO", spUisInstProcess.getAsString("INST_TABLE", i, "MSG_SEQ_NO"));
				instComp.put("SDR_MBR_ID_OID", spUisInstProcess.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
				instComp.put("SDR_ACC_ID_OID", spUisInstProcess.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
				instComp.put("SDR_SUBACC_CODE_OID", spUisInstProcess.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
				instComp.put("RCV_MBR_ID_OID", spUisInstProcess.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
				instComp.put("RCV_ACC_ID_OID", spUisInstProcess.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
				instComp.put("RCV_SUBACC_CODE_OID", spUisInstProcess.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
				instComp.put("ISIN_MIC_OID", spUisInstProcess.getAsString("INST_TABLE", i, "ISIN_MIC_OID"));
				instComp.put("ADD_DEF_CODE_OID", spUisInstProcess.getAsString("INST_TABLE", i, "ADD_DEF_CODE_OID"));
				instComp.put("AMOUNT", spUisInstProcess.getAsString("INST_TABLE", i, "AMOUNT"));
				instComp.put("BATCH_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				instComp.put("EXPLANATION", "Hata");
				instComp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				ServiceExecuter.execute(instComp);
			}

			spUisProcessInst.setServiceName(MksServiceEnum.MKK_UNKNOWNSHARE_GU44_UIS_DISTANCE_PROCESS_INST);
			spUisProcessInst = ServiceExecuter.executeInNewTx(spUisProcessInst);

			for (int i = 0; i < spUisProcessInst.getSize("INST_TABLE"); i++) {
				orderSum++;
				success = false;

				instComp.put("OP_DATE", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
				instComp.put("MODULE_NAME", KSPConstants.BILINMEYEN_PAYLAR);
				if (spUisProcessInst.getAsString("INST_TABLE", i, "INST_CODE").equals(KSPConstants.DONUSECEK_PAY_ONAY_TALIMATI))
					instComp.put("OP_DETAIL", "BP Dönüşüm Bildirim İşlem");
				else
					instComp.put("OP_DETAIL", "BP Onaylanmış Dönüşüm İptal İşlem");
				instComp.put("MSG_ID_OID", spUisProcessInst.getAsString("INST_TABLE", i, "MSG_ID_OID"));
				instComp.put("MSG_SEQ_NO", spUisProcessInst.getAsString("INST_TABLE", i, "MSG_SEQ_NO"));
				instComp.put("SDR_MBR_ID_OID", spUisProcessInst.getAsString("INST_TABLE", i, "FROM_MBR_ID_OID"));
				instComp.put("SDR_ACC_ID_OID", spUisProcessInst.getAsString("INST_TABLE", i, "FROM_CSD_ACC_ID_OID"));
				instComp.put("SDR_SUBACC_CODE_OID", spUisProcessInst.getAsString("INST_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
				instComp.put("RCV_MBR_ID_OID", spUisProcessInst.getAsString("INST_TABLE", i, "TO_MBR_ID_OID"));
				instComp.put("RCV_ACC_ID_OID", spUisProcessInst.getAsString("INST_TABLE", i, "TO_CSD_ACC_ID_OID"));
				instComp.put("RCV_SUBACC_CODE_OID", spUisProcessInst.getAsString("INST_TABLE", i, "TO_SUB_ACC_CODE_OID"));
				instComp.put("ISIN_MIC_OID", spUisProcessInst.getAsString("INST_TABLE", i, "ISIN_MIC_OID"));
				instComp.put("ADD_DEF_CODE_OID", spUisProcessInst.getAsString("INST_TABLE", i, "ADD_DEF_CODE_OID"));
				instComp.put("AMOUNT", spUisProcessInst.getAsString("INST_TABLE", i, "AMOUNT"));
				instComp.put("BATCH_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				instComp.put("EXPLANATION", "Hata");
				instComp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				ServiceExecuter.execute(instComp);
			}

			if (success) {
				endTime = new MKKDateTime(false);
				instComp.put("OP_DATE", new MKKDateTime(true).toDateString() + new MKKDateTime(false).toTimeString());
				instComp.put("MODULE_NAME", KSPConstants.BILINMEYEN_PAYLAR);
				instComp.put("EXPLANATION",
						"Fark Yoktur. Prosedür başlangıç zamanı: " + startTime.toString() + " - Prosedür bitiş zamanı: " + endTime.toString());
				instComp.put("BATCH_MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				instComp.setServiceName(MksServiceEnum.MKK_GU_INSERT_INST_COMP);
				ServiceExecuter.execute(instComp);
			}

			spOut.put("RETURN", "OK");
			SecurityUtil.call_NOTIFICATION(spIn, 1, ErrorConstants._0000_errorCode, "Başarılı.", true);
		}
		catch (Exception e) {
			SecurityUtil.call_NOTIFICATION(spIn, 0, new KSPException(e).getCode(), new KSPException(e).getMessage(), true);
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

}