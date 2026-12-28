
package tr.com.mkk.ksp.trade;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeUtil;

/**
 * @author gerdogdu
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public final class AS24 implements KSPConstants {

	/**
	 * Gelen Emirleri İşleyen Process.
	 * 
	 * @author gerdogdu
	 *
	 */
	public static void processOrder_APPROVE_INSTRUCTION_LIST(SP inSp) throws KSPException {
		SP tempSp = new SP();

		try {
			// Get SP Related Information
			String instructionId = inSp.getAsString("MKK_AS_TALIMAT_NO");
			String seqNo = inSp.getAsString("MKK_AS_TALIMAT_SEQ");

			// Service Parameter Related
			String instOid = "";

			tempSp = TradeUtil.call_INSTRUCTION_FIND_INSTRUCTION_BY_IDSEQ(instructionId, seqNo);

			if (tempSp.isEmpty())
				throw new KSPException(ErrorConstants.SYS0_errorCode, "Seçilen Talimat Bulunamadı");
			else {
				if (!tempSp.get("MKK_INST_STAT").toString().equals(KSPConstants.ON_GIRIS))
					throw new KSPException(ErrorConstants.MF12_errorCode, "Seçilen Talimatın Durumu Ön Giriş Olmalıdır");
				instOid = tempSp.get("MKK_INST_OID").toString();
			}

			tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_INST_STAT);
			tempSp.put("MKK_INST_OID", instOid);
			tempSp.put("MKK_INST_STAT", KSPConstants.BEKLEYEN);
			tempSp.put("PROCESS_MESSAGE_OID", inSp.getAsString("MESSAGE_OID"));
			tempSp = ServiceExecuter.execute(tempSp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
	}// end of method
}// end of class
