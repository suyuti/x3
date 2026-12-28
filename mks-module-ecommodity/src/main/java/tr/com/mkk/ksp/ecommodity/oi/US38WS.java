package tr.com.mkk.ksp.ecommodity.oi;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.ecommodity.presentation.aurora.US38AU;

@Component(name = MksComponent.Ecommodity)
public class US38WS {

	/**
	 * <b>Servis adi: </b>OI_ELUS_CANCELLATION_APPROVE <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile iptal onayı için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX, <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_CANCELLATION_APPROVE)
	public SP cancellationApprove(SP spIn) throws KSPException {
		try {
			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(spIn.getAsString("REF_NO"), spIn.getAsString("OP_TYPE"));

			// US72
			if (opEntry == null)
				throw new KSPException(ErrorConstants.US72_errorCode, "Gönderilen bilgilere ait işlem yapılacak kayıt bulunamamıştır.");

			String branchCode = opEntry.getEcBranch().getBranchCode();
			String isin = opEntry.getIsinMic().getIsin().getIsin();

			spIn.setServiceName(MksServiceEnum.ELUS_US38_FIRST_ACCEPT);
			spIn.put("BRANCH_CODE", branchCode);
			spIn.put("ISIN", isin);
			SP spMbr = USUtil.call_ACCOUNT_GET_MEMBER("", opEntry.getEcBranch().getMbrIdOid(), "");
			spIn.put("LD_MBR_ID", spMbr.getAsString("MBR_ID"));

			SP spAccount = USUtil.getAccount(opEntry.getCsdAccIdOid());
			spIn.put("AK_MBR_ID", spAccount.getAsString("MEMBER_ID"));
			spIn.put("ACC_NO", spAccount.getAsString("ACC_NO"));
			spIn.put("FROM_OI", true);
			ServiceExecuter.execute(spIn);

			spIn.put("OP_STAT", USConstants.KABUL_GIRIS);
			spIn.remove("MSG_FUNCTION_OID");
			spIn.put("PURPOSE", USConstants.PURPOSE_ELUS_US40_ACCEPT_LD);
			spIn.put("TYPE", KSPConstants.ELUS);
			spIn.setServiceName(MksServiceEnum.ELUS_US40_ACCEPT);
			SP returnSP = ServiceExecuter.execute(spIn);

			CSBag inBag = new CSBag();
			inBag.put("OID", opEntry.getObjid());
			CSBag outBag = US38AU.createScreenCancelForm(inBag);
			transformCSBag(outBag, false);
			outBag.put("OID", opEntry.getObjid());
			outBag.put("MIKTAR", returnSP.existsAndNotBlank("MIKTAR") ? returnSP.getAsString("MIKTAR") : "");
			outBag.put("GUN", returnSP.existsAndNotBlank("GUN") ? returnSP.getAsString("GUN") : "");
			US38AU.createElusCancelForm(outBag);

			return returnSP;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	public static void transformCSBag(CSBag inBag, boolean include) throws Exception {

		inBag.put("LD_MBR_ID_TITLE", inBag.get("CORE_DATA", 0, "LD_MBR_ID_TITLE").toString());
		inBag.put("BRANCH_CODE_NAME", inBag.get("CORE_DATA", 0, "BRANCH_CODE_NAME").toString());
		inBag.put("BRANCH_ADDRESS", inBag.get("CORE_DATA", 0, "BRANCH_ADDRESS").toString());
		inBag.put("AK_MBR_ID_TITLE", inBag.get("CORE_DATA", 0, "AK_MBR_ID_TITLE").toString());
		inBag.put("ACC_NO", inBag.get("CORE_DATA", 0, "ACC_NO").toString());
		inBag.put("MERNIS_TAXNO", inBag.get("CORE_DATA", 0, "MERNIS_TAXNO").toString());
		inBag.put("NAME_TITLE", inBag.get("CORE_DATA", 0, "NAME_TITLE").toString());
		inBag.put("ELUS_REF_NO", inBag.get("CORE_DATA", 0, "ELUS_REF_NO").toString());
		inBag.put("ADDRESS", inBag.get("CORE_DATA", 0, "ADDRESS").toString());
		inBag.put("TEL", inBag.get("CORE_DATA", 0, "TEL").toString());
		inBag.put("EMAIL", inBag.get("CORE_DATA", 0, "EMAIL").toString());
		inBag.put("ISIN_DEF", inBag.get("CORE_DATA", 0, "ISIN_DEF").toString());
		inBag.put("COMM_TYPE_GROUP", inBag.get("CORE_DATA", 0, "COMM_TYPE_GROUP").toString());
		inBag.put("COMM_SUBGROUP_CLASS", inBag.get("CORE_DATA", 0, "COMM_SUBGROUP_CLASS").toString());
		inBag.put("LAST_DEPOSIT_DATE", inBag.get("CORE_DATA", 0, "LAST_DEPOSIT_DATE").toString());
		inBag.put("CUSTODY_TYPE", inBag.get("CORE_DATA", 0, "CUSTODY_TYPE").toString());
		inBag.put("COMM_UNIT", inBag.get("CORE_DATA", 0, "COMM_UNIT").toString());
		inBag.put("AMOUNT", inBag.get("CORE_DATA", 0, "AMOUNT").toString());
		if (include) {
			inBag.put("AUTH_MBR_ID", inBag.get("CORE_DATA", 0, "AUTH_MBR_ID").toString());
			inBag.put("DEPOSIT_DATE", inBag.get("CORE_DATA", 0, "DEPOSIT_DATE").toString());
			inBag.put("EXPORT_DATE", inBag.get("CORE_DATA", 0, "EXPORT_DATE").toString());
		}
		inBag.put("OP_DATE", inBag.get("CORE_DATA", 0, "OP_DATE").toString());
		inBag.put("ENTRY_USERCODE", inBag.get("CORE_DATA", 0, "ENTRY_USERCODE").toString());
		inBag.put("APP_USERCODE", inBag.get("CORE_DATA", 0, "APP_USERCODE").toString());
		inBag.put("MIKTAR", inBag.existsBagKey("CORE_DATA", 0, "MIKTAR") ? inBag.get("CORE_DATA", 0, "MIKTAR").toString() : "");
		inBag.put("GUN", inBag.existsBagKey("CORE_DATA", 0, "GUN") ? inBag.get("CORE_DATA", 0, "GUN").toString() : "");
		inBag.put("FROM_ONLINE_INTEGRATION", true);

	}
}