/*
 * Created on 11.May.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.ksp.invblockage.internal.YBUtil;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YB12 {
	/**
	 * validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void createOrCancelInvBlockage_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>YB_CREATE_OR_CANCEL_BLOCKAGE <br>
	 * <b>Amac: </b>YB12 YATIRIMCI BLOKAJ KOYMA/ÇÖZME SERVİSİ <br>
	 * <b>Spect: </b>YB12 YATIRIMCI BLOKAJ KOYMA/ÇÖZME SERVİSİ
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YB_CREATE_OR_CANCEL_BLOCKAGE, validatorMethod = "createOrCancelInvBlockage_validate")
	public SP createOrCancelInvBlockage(SP spIn) throws KSPException {
		try {
			String message_oid = spIn.getAsString("MESSAGE_OID");
			String orderIndex = spIn.getAsString("ORDER_INDEX");
			MKKDateTime today = new MKKDateTime(true);

			String blockageType = spIn.getAsString("BLOCKAGE_TYPE");
			String isinMicOid = spIn.getAsString("ISIN_MIC_OID");
			String mbrOid = spIn.getAsString("MBR_OID");
			String accOid = spIn.getAsString("ACC_OID");
			String addDefOid = spIn.getAsString("ADD_DEF_OID");
			String amount = spIn.getAsString("AMOUNT");

			SP spIns = new SP();
			spIns.put("MKK_INST_ID", YBUtil.getNewID("SEQ_INSTRUCTION_ID"));
			spIns.put("MKK_INST_SEQ_NO", "1");

			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE) || blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))
				spIns.put("MKK_INST_CODE_OID", YBUtil.findInstructionCodeOid(KSPConstants.YATIRIMCI_BLOKAJ_GIRIS_TALIMATI));
			else
				spIns.put("MKK_INST_CODE_OID", YBUtil.findInstructionCodeOid(KSPConstants.YATIRIMCI_BLOKAJ_CIKIS_TALIMATI));

			spIns.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			spIns.put("MKK_INST_DATE", today.toString());
			spIns.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			spIns.put("MKK_INST_START_DATE", today.toString());
			spIns.put("MKK_INST_END_DATE", today.toString());
			spIns.put("MKK_INST_START_TIME", new MKKDateTime(00, 00, 00, 0).toTimeString());
			spIns.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 00, 0).toTimeString());
			spIns.put("MKK_INST_ISINMIC_OID", isinMicOid);
			spIns.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
			spIns.put("MKK_INST_AMOUNT", amount);
			spIns.put("MKK_INST_REMAINDER", amount);
			spIns.put("MKK_INST_PIECED", "N");
			spIns.put("MKK_INST_PRIORITY", new BigDecimal("50"));
			spIns.put("MKK_INST_FROM_MEMBER_OID", mbrOid);
			spIns.put("MKK_INST_TO_MEMBER_OID", mbrOid);
			spIns.put("MKK_INST_FROM_ACC_OID", accOid);
			spIns.put("MKK_INST_TO_ACC_OID", accOid);

			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE) || blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))
				spIns.put("MKK_INST_FROM_SUB_OID", YBUtil.getSubAccFromCode(KSPConstants.SERBEST));
			else
				spIns.put("MKK_INST_FROM_SUB_OID", YBUtil.getSubAccFromCode(KSPConstants.YATIRIMCI_BLOKAJ));

			if (blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_CREATE) || blockageType.equals(YBConstants.INVESTOR_BLOCKAGE_AUTO_CREATE))
				spIns.put("MKK_INST_TO_SUB_OID", YBUtil.getSubAccFromCode(KSPConstants.YATIRIMCI_BLOKAJ));
			else
				spIns.put("MKK_INST_TO_SUB_OID", YBUtil.getSubAccFromCode(KSPConstants.SERBEST));

			spIns.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
			spIns.put("MKK_INST_MSG_SEQ_NO", new BigDecimal(orderIndex));
			spIns.put("MKK_INST_MSG_ID_OID", message_oid);

			spIns.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

			ServiceExecuter.execute(spIns);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}