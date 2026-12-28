/*
 * Created on 30.May.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TOTAL_PIECE;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Instruction;
/**
 * @author abaser Creation Date: 30.May.2005 / 14:45:28
 */
@Component(name = MksComponent.Instruction)
public class OR26 {

	/**
	 * 
	 */
	public OR26() {
	}

	/**
	 * Her Bir Order İçin Gerekli İşlemlerin Yapılması İçin Yazılmış Bir Servistir.
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CHANGE_PRIORITY)
	public SP processOrderChangePriority(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Order Related Information
			String totalPiece = inSp.getAsString(PARAM_KEY_MKK_INST_TOTAL_PIECE);
			String priority   = inSp.getAsString(PARAM_KEY_MKK_INST_PRIORITY);
			String instOid    = inSp.getAsString(PARAM_KEY_MKK_INST_OID);
			
			Instruction instruction = session.get(Instruction.class, instOid);

			// Instruction Information
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String fromSubOid     = instruction.getSubAccountByFromSubAccCodeOid();
			String secAddDefOid   = instruction.getAddDefCodeOid();
			String isinMicOid     = instruction.getIsinsMicOid();

			// Öncelik değerinin 11-99 arasında girişine izin verilmesi lazım
			if (Integer.parseInt(priority) < 11 || Integer.parseInt(priority) > 99) 
				throw new KSPException(ErrorConstants.TM34_errorCode, "Parçaların Öncelikleri 10 ile 99 Arasında Olmalıdır.");

			if (totalPiece.equals("1")) {
				if (instruction.getInstStat().equals(KSPConstants.BAKIYE_BEKLEYEN)) {
					instruction.setInstStatWithLog(inSp.getAsString(PARAM_KEY_MKK_INST_MSG_ID_OID), KSPConstants.BAKIYE_HAZIR);
					instruction.setProcessPackageOid(null);
				}

				instruction.setPriority(new BigDecimal(priority));
				
				EntityUtil.saveOrUpdateEntity(instruction);
				
				session.flush();
			}

			// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et ve
			// Bakiye Bekleyen talimatları Bakiye Hazıra çevir.
			List<Instruction> controlBalancePendingList = BalanceUtil.controlBalancePending(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, null, null, null);

			if(!controlBalancePendingList.isEmpty())
			{
				for (Instruction pendingInstruction : controlBalancePendingList) {
					if (!pendingInstruction.getObjid().equals(instruction.getObjid())) {
						
						InstructionUtil.createInstructionLog(pendingInstruction.getObjid(), inSp.getAsString(PARAM_KEY_MKK_INST_MSG_ID_OID), pendingInstruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
						
						pendingInstruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
						pendingInstruction.setProcessPackageOid(null);
						
						EntityUtil.saveOrUpdateEntity(pendingInstruction);
						
						session.flush();
					}
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}