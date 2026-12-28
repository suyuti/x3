package tr.com.mkk.ksp.dvpe;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.DVPE)
public class SVE28 {

	/**
	 * serviceName : SVE28_PROCESS_EMKT_RETURN_MESSAGE_FOR_SVE_CANCEL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.SVE28_PROCESS_EMKT_RETURN_MESSAGE_FOR_SVE_CANCEL)
	public SP processEmktReturnMessageForSVECancel(SP spin) throws Exception {
		Session session = null;
		FopMatchedOrder fopMOrd = null;
		EMKTGiden emktGidenD02 = null;
		EMKTGiden emktGidenD05 = null;
		DVPContract dvpContract = null;
		FopOrder fopOrdMatchFopOrder1 = null;
		FopOrder fopOrdMatchFopOrder2 = null;

		try {
			session = HibernateUtil.getSession();

			String cancelType = spin.getAsString("IPTAL_TURU");
			int prcsNoLength = spin.getAsString("ISLEM_NUMARASI").length();

			Query<?> queryD02 = session.createQuery("select gdn from EMKTGiden gdn where gdn.sorguNumarasi =:sorguNumarasi ");
			queryD02.setParameter("sorguNumarasi", spin.getAsString("ISLEM_NUMARASI").substring(prcsNoLength - 7, prcsNoLength));
			List listD02 = queryD02.list();

			if (listD02.size() > 0) {
				emktGidenD02 = (EMKTGiden) listD02.get(0);
				emktGidenD02.setDurum(KSPConstants.OP_STAT_IPTAL);

				Query<?> queryD05 = session
						.createQuery("select gdn from EMKTGiden gdn where gdn.svSozlesmeNo =:svSozlesmeNo and gdn.mesajKodu= :mesajKodu ");
				queryD05.setParameter("svSozlesmeNo", emktGidenD02.getSvSozlesmeNo().toString());
				queryD05.setParameter("mesajKodu", KSPConstants.MesajKodu_EmktKiymetSatisİptalİslemi);

				List listD05 = queryD05.list();
				if (listD05.size() > 0) {
					emktGidenD05 = (EMKTGiden) listD05.get(0);
					emktGidenD05.setDurum(KSPConstants.OP_STAT_TAMAM);
				}

				Query<?> queryFMO = session.createQuery(
						"select fmo from DVPContract dvp, FopMatchedOrder fmo where dvp.objid = fmo.dvpContractOid and dvp.dvpContractNo=:dvpContractNo ");
				queryFMO.setParameter("dvpContractNo", emktGidenD02.getSvSozlesmeNo());

				if (queryFMO.list().size() > 0) {
					fopMOrd = (FopMatchedOrder) queryFMO.list().get(0);
					dvpContract = session.get(DVPContract.class, fopMOrd.getDvpContractOid());

					fopOrdMatchFopOrder1 = session.get(FopOrder.class, fopMOrd.getFopOrderOid());
					fopOrdMatchFopOrder2 = session.get(FopOrder.class, fopMOrd.getFopMatchedOrderOid());

					fopMOrd.setOpType(KSPConstants.PASSIVE);
					fopMOrd.setReasonCode(KSPConstants.IPTAL);
					dvpContract.setDvpOpStat(KSPConstants.OP_STAT_IPTAL);
					dvpContract.setUpdateMsgIdOid(spin.getAsString("MESSAGE_OID"));

					if (!cancelType.equals("G")) {
						if (fopOrdMatchFopOrder1.getFopType().equals(KSPConstants.FOP_TYPE_X)) {
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_UNMATCH);
							DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1, KSPConstants.OP_STAT_IPTAL_ONAY);
							DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.OP_STAT_IPTAL_ONAY);
						}
						else {
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_UNMATCH);
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.OP_STAT_IPTAL_ONAY);
							DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1, KSPConstants.OP_STAT_IPTAL_ONAY);
						}
					}
					else {
						fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_CANCEL);
						fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_CANCEL);
						DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1, KSPConstants.OP_STAT_IPTAL_ONAY);
						DVPEUtil.insertLog(spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.OP_STAT_IPTAL_ONAY);
					}

					fopOrdMatchFopOrder1.setCancMsgIdOid(spin.getAsString("MESSAGE_OID"));
					fopOrdMatchFopOrder2.setCancMsgIdOid(spin.getAsString("MESSAGE_OID"));

					DVPEUtil.createInstruction(KSPConstants.EMKT_SARTLI_VIRMAN_BLOKAJ_IPTAL, spin.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1,
							KSPConstants.ESBL_SUBACCOUNT, KSPConstants.SERBEST, spin);

					session.saveOrUpdate(dvpContract);
					session.saveOrUpdate(fopOrdMatchFopOrder1);
					session.saveOrUpdate(fopOrdMatchFopOrder2);
					session.saveOrUpdate(fopMOrd);
					session.update(emktGidenD02);
					if (emktGidenD05 != null)
						session.update(emktGidenD05);

					SP spMT548 = new SP();
					spMT548.putAll(spin);
					spMT548.put("PURPOSE", (!cancelType.equals("G") && fopOrdMatchFopOrder1.getFopType().equals(KSPConstants.FOP_TYPE_CANCEL))
							? DVPEConstants.FOP_PURPOSE_MT548CANCEL_SVE
							: DVPEConstants.FOP_PURPOSE_MT548UNMATCH_SVE);
					spMT548.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548.put("FOP_ORDER_OID", fopOrdMatchFopOrder1.getObjid());
					spMT548.put("FOP_TYPE_FOR_REASON_CODE", KSPConstants.FOP_TYPE_MATCH);
					spMT548.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(fopOrdMatchFopOrder1.getRcvMbrIdOid(), Member.class).getMbrId());
					spMT548.put("FOP_MT548_MEMBER_ID",
							DVPEUtil.getMbrBicCode(fopOrdMatchFopOrder1.getRcvMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
					if (spMT548.existsKey("MSG_FUNCTION_OID"))
						spMT548.remove("MSG_FUNCTION_OID");
					spMT548.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					ServiceExecuter.execute(spMT548);

					if (spMT548.getAsString("PURPOSE").equals(DVPEConstants.FOP_PURPOSE_MT548UNMATCH_SVE)
							&& fopOrdMatchFopOrder1.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
						fopOrdMatchFopOrder1.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_01);
					}

					spMT548.putAll(spin);
					spMT548.put("PURPOSE", (!cancelType.equals("G") && fopOrdMatchFopOrder2.getFopType().equals(KSPConstants.FOP_TYPE_CANCEL))
							? DVPEConstants.FOP_PURPOSE_MT548CANCEL_SVE
							: DVPEConstants.FOP_PURPOSE_MT548UNMATCH_SVE);
					spMT548.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
					spMT548.put("FOP_ORDER_OID", fopOrdMatchFopOrder2.getObjid());
					spMT548.put("FOP_TYPE_FOR_REASON_CODE", KSPConstants.FOP_TYPE_MATCH);
					spMT548.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(fopOrdMatchFopOrder1.getSdrMbrIdOid(), Member.class).getMbrId());
					spMT548.put("FOP_MT548_MEMBER_ID",
							DVPEUtil.getMbrBicCode(fopOrdMatchFopOrder1.getSdrMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
					if (spMT548.existsKey("MSG_FUNCTION_OID"))
						spMT548.remove("MSG_FUNCTION_OID");
					spMT548.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
					ServiceExecuter.execute(spMT548);

					if (spMT548.getAsString("PURPOSE").equals(DVPEConstants.FOP_PURPOSE_MT548UNMATCH_SVE)
							&& fopOrdMatchFopOrder2.getUnmatchedNotif().equals(KSPConstants.FOP_UNMATCHED_NOTIF_00)) {
						fopOrdMatchFopOrder2.setUnmatchedNotif(KSPConstants.FOP_UNMATCHED_NOTIF_01);
					}
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}