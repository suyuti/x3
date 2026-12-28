package tr.com.mkk.ksp.dvp;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;

public class SV18 {

	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void createInstruction_validate(SP spin) throws KSPException {
	}

	/**
	 * SV18 SV BLOKAJINA ALMA TALİMATININ OLUŞTURULMASI
	 * 
	 * @param inBag
	 * @return
	 * @throws KSPException
	 */
	public static SP createInstruction(SP inBag) throws KSPException {
		Session session = null;
		SP spout = null;
		try {
			session = HibernateUtil.getSession();
			String dvpcOid = inBag.getAsString("DVP_CONTRACT_OID");
			String status = inBag.getAsString("STATUS");
			String mbrTypeCode = inBag.getAsString("MBR_TYPE_CODE");
			String instAmount = inBag.getAsStringNotFound("INST_AMOUNT");

			DVPContract dvpc = session.get(DVPContract.class, dvpcOid);
			String talimatId = DVPUtil.getTalimatID();
			MKKDateTime startDate = new MKKDateTime(true);
			String sysTimeStr = new MKKDateTime(false).toTimeString();
			MKKDateTime valorDate = new MKKDateTime(dvpc.getValorDate());
			if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate)) {
				startDate = valorDate;
				sysTimeStr = "090000";
			}
			String startDateStr = startDate.toDateString();
			String instCode = KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;

			if (mbrTypeCode.equals(KSPConstants.ARACI_KURUM))
				instCode = KSPConstants.AK_SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;
			else if (mbrTypeCode.equals(KSPConstants.TAKAS))
				instCode = KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI;

			String instCodeOid = DVPUtil.findInstructionCodeOid(instCode);

			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			spIn.put("MKK_INST_ID", talimatId);
			spIn.put("MKK_INST_SEQ_NO", Integer.toString(1));
			spIn.put("MKK_INST_CODE_OID", instCodeOid);
			spIn.put("MKK_INST_DATE", valorDate.toString());
			spIn.put("MKK_INST_ADD_DEF_CODE_OID", dvpc.getAddDefCodeOid());
			spIn.put("MKK_INST_STATUS", status);
			spIn.put("MKK_INST_TIME", sysTimeStr);
			spIn.put("MKK_INST_START_DATE", startDateStr);
			spIn.put("MKK_INST_START_TIME", sysTimeStr);
			spIn.put("MKK_INST_END_DATE", startDateStr);
			spIn.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
			spIn.put("MKK_INST_PIECED", StringUtils.equals(inBag.existsAndNotEmpty("IS_PIECE_BLOCKAGE") ? inBag.getAsString("IS_PIECE_BLOCKAGE") : "",
					DVPConstants.NOT_PIECE_BLOCKAGE) ? DVPConstants.PIECE_BLOCKAGE_NO : DVPConstants.PIECE_BLOCKAGE_YES);
			spIn.put("MKK_INST_PRIORITY", new BigDecimal("50"));
			spIn.put("MKK_INST_FROM_MEMBER_OID", dvpc.getSdrMbrIdOid());
			spIn.put("MKK_INST_TO_MEMBER_OID", dvpc.getSdrMbrIdOid());
			spIn.put("MKK_INST_FROM_ACC_OID", dvpc.getSdrAccIdOid());
			spIn.put("MKK_INST_TO_ACC_OID", dvpc.getSdrAccIdOid());
			spIn.put("MKK_INST_ISINMIC_OID", dvpc.getIsinMicOid());
			spIn.put("MKK_INST_FROM_SUB_OID",
					inBag.existsKey("SV20_FROM_SUB_ACC") ? DVPUtil.getSubAccountFromCode(inBag.getAsString("SV20_FROM_SUB_ACC")) : DVPUtil.getSubAccountFromCode(KSPConstants.SERBEST));
			spIn.put("MKK_INST_TO_SUB_OID", DVPUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ));
			spIn.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIn.put("MKK_INST_MSG_SEQ_NO", dvpc.getDvpContractNo());
			spIn.put("MKK_INST_MSG_ID_OID", dvpc.getMsgIdOid());

			// For SV121
			if (StringUtils.isNotBlank(instAmount)) {
				spIn.put("MKK_INST_AMOUNT", instAmount);
				spIn.put("MKK_INST_REMAINDER", instAmount);
			}
			else {
				spIn.put("MKK_INST_AMOUNT", dvpc.getDvpAmount());
				spIn.put("MKK_INST_REMAINDER", dvpc.getDvpAmount());
			}

			spout = ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
}