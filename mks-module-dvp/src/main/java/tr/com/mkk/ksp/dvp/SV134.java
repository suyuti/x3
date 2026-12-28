package tr.com.mkk.ksp.dvp;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bistech.orm.BistechMsgDetails;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;

public class SV134 {

	public static SP saveBistechMessageDetails(SP spIn) throws KSPException {

		Session session;

		try {
			session = HibernateUtil.getSession();

			BistechMsgDetails nsdMsgDetail = DVPUtil.getBistechMsgDetailsByTxId(spIn.getAsString("REL_TX_ID"));

			if (nsdMsgDetail.getChainStatus().equals(KSPConstants.OP_STAT_ONAY)) {

				BistechMsgDetails newNsdMsgDetail = new BistechMsgDetails();
				newNsdMsgDetail.setSdrMbr(nsdMsgDetail.getSdrMbr());
				newNsdMsgDetail.setRcvMbr(nsdMsgDetail.getRcvMbr());
				newNsdMsgDetail.setDefMemberId(nsdMsgDetail.getDefMemberId());
				newNsdMsgDetail.setTxId(spIn.getAsString("TX_ID"));
				newNsdMsgDetail.setRelTxId(spIn.getAsString("REL_TX_ID"));
				newNsdMsgDetail.setMsgFunctionOid(new MsgFunctionModel().findByMsgFunction(DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH).getObjid());
				newNsdMsgDetail.setChainStatus("GR");
				newNsdMsgDetail.setPoolId(spIn.getAsString("POOL_ID"));
				newNsdMsgDetail.setPoolTotalNo(nsdMsgDetail.getPoolTotalNo());
				newNsdMsgDetail.setSenderRef(spIn.getAsString("SENDER_REFERENCE"));
				newNsdMsgDetail.setCreditTotalNo(nsdMsgDetail.getCreditTotalNo());
				newNsdMsgDetail.setDebitTotalNo(nsdMsgDetail.getDebitTotalNo());

				session.save(newNsdMsgDetail);
			}
			else if (nsdMsgDetail.getChainStatus().equals(KSPConstants.OP_STAT_GIRIS)) {

				nsdMsgDetail.setChainStatus(KSPConstants.OP_STAT_IPTAL);
				session.update(nsdMsgDetail);

				spIn.remove("MSG_FUNCTION_OID");
				spIn.put("TYPE", KSPConstants.SARTLI_VIRMAN);
				spIn.put("PURPOSE", DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH);
				spIn.put("MSG_FUNCTION", DVPConstants.PURPOSE_CANCEL_CHAIN_BISTECH);
				spIn.put("NOTIF_NSD_TIME", new MKKDateTime(false).toTimeString());
				spIn.put("NOTIF_NSD_DATE", new MKKDateTime(true).toDateString());
				spIn.put("CREATION_TIME", new MKKDateTime(false).toTimeString());
				spIn.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
				spIn.put("MKK_BIC_CODE", spIn.getAsString("MKK_BIC_CODE"));
				spIn.put("BLOCKAGE_TX_ID", nsdMsgDetail.getTxId());
				spIn.put("CANCEL_TX_ID", spIn.getAsString("CANCEL_TX_ID"));
				spIn.put("MKK_INST_SENDER_REF", nsdMsgDetail.getSenderRef());
				spIn.put("MKK_INST_ADD_DEF_CODE", nsdMsgDetail.getAddDefCode());
				DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}