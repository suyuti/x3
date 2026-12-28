package tr.com.mkk.ksp.dvp;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.instruction.orm.Instruction;

public class SV128 {

	/**
	 * <b>Servis adi: </b>SV_WS_CLRD_DVP_CANCEL <br>
	 * <b>Amac: </b>Takasa tanımlılık iptal işlemleri. Bu mesaj takas tanımlılık talep(SV26) yada takas tanımlılık gerçekleştirme(SV27) mesajından sonra gönderilebilir. Sözleşme no ile ilgili
	 * oluşturulmuş tüm SB ve ST kodlu talimatlar bulunarak durumları BK olarak güncellenir. <br>
	 * <b>Spect: </b> SV128 SV TAKASA TANIMLILIK İPTALİ YAP
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	public static SP processOrder_CLRD_DVP_CANCEL(SP spIn) throws KSPException {
		String blokageTxId = spIn.getAsString("BLOCKAGE_TX_ID");
		String msgIdOid = spIn.getAsString("TEMP_MESSAGE_OID");

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			DVPContract dvpc = DVPUtil.getDVPContractByBlokageTxId(blokageTxId, spIn.getAsString("EXRC_EXSC"));
			if (dvpc == null)
				throw new KSPException(ErrorConstants.SV37_errorCode, "Sözleşme numarası kayıtlı olmalıdır");

			DVPClearingDefinedContracts dvpcc = DVPUtil.getDVPClearingDefinedContractByObjId(spIn.getAsString("DVPCC_OBJID"));
			if (dvpcc == null)
				throw new KSPException(ErrorConstants.SV23_errorCode,
						"Gönderilen sözleşme numarası takasa tanımlanmış bir sözleşme numarası olmalıdır");

			/**
			 * Takasa tanımlılık talep ve gerçekleştirme mesajlarında oluşturulmuş olan SB ve ST kodlu talimatlar bulunarak durumlarını BK olarak güncelliyoruz.
			 */
			SP spInstList = DVPUtil.findInstructionByMsgOid(dvpcc.getMsgIdOid(), dvpc.getMsgSeqNo());
			String svblkInstCodeOid = DVPUtil.findInstructionCodeOid(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
			for (int i = 0; i < spInstList.getSize("INST_TABLE"); i++) {
				String instStat = spInstList.getAsString("INST_TABLE", i, "INST_STAT");
				String instCodeOID = spInstList.getAsString("INST_TABLE", i, "INST_CODE_OID");
				if ((instStat.equals(KSPConstants.SARTLI_BLOKE) || instStat.equals(KSPConstants.SARTLI_TAKAS))
						&& !StringUtils.equals(instCodeOID, svblkInstCodeOid)) {
					DVPUtil.updateInstStat(msgIdOid, spInstList.getAsString("INST_TABLE", i, "INST_OID"), KSPConstants.BEKLEYEN, null);
				}
			}

			/**
			 * Valör + Şartlı virman sözleşme numarası bazında Talimat Durum kodu BB=Bakiye Bekleyen, ST=Şartlı TAKAS veya SB=Şartlı Bloke olan SVBLK talimatları bulunur...
			 */
			List svblkList = DVPUtil.findInstructionByMsgOidAndInstCode(dvpc.getMsgIdOid(), svblkInstCodeOid);
			int k = 0;
			SP svblkCancelSp = new SP();
			for (int i = 0; i < svblkList.size(); i++) {
				Instruction instSVBLK = session.get(Instruction.class, svblkList.get(i).toString());
				// svblk talimatının locklanması
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instSVBLK);
					session.refresh(instSVBLK);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				SP svblkSP = DVPUtil.findInstructionByOid((String) svblkList.get(i));

				String instStat = svblkSP.getAsString("INST_STAT");
				if (instStat.equals(KSPConstants.SARTLI_BLOKE) || instStat.equals(KSPConstants.SARTLI_TAKAS)) {
					svblkCancelSp.put("TABLE", k, "OBJID", (String) svblkList.get(i));
					k++;
				}
			}

			for (int i = 0; i < svblkCancelSp.getSize("TABLE"); i++) {
				DVPUtil.cancelInstruction(svblkCancelSp.getAsString("TABLE", i, "OBJID"), KSPConstants.KALAN_IPTAL, msgIdOid);
			}

			/**
			 * Sözleşme takas tanımlı sözleşmeler listesinden silinir.
			 */
			dvpcc.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(dvpcc);

			// TTŞV gönderen tanımlı ise, Clrd Amount SVBIP adet hesaplamasında
			// kullanılacaktır.
			if (dvpcc.getClrdMbrIdOid().equals(dvpc.getSdrMbrIdOid()))
				spIn.put("SV128_AMOUNT", dvpcc.getClrdAmount());

			spIn.put("FROM_SV128", true);
			spIn.put("MESSAGE_OID", msgIdOid);
			spIn.setServiceName(MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH);
			ServiceExecuter.execute(spIn);

			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spIn;
	}
}
