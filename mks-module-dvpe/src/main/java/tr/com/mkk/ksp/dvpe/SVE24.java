package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;

@Component(name = MksComponent.DVPE)
public class SVE24 {

	/**
	 * serviceName : SVE24_MATCHING_FOP_CANCEL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SVE24_MATCHING_FOP_CANCEL)
	public SP matchingFopCancel(SP spIn) throws Exception {

		Session session = null;
		Instruction instruction = null;
		InstructionCode instCode = null;
		DVPContract dvpContract = null;
		FopOrder fopOrdMatchFopOrder1 = null;
		FopOrder fopOrdMatchFopOrder2 = null;
		boolean isInstructionCodeESBLK = false;

		try {
			int sveExpiryDateParam  = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("SVE_EXPIRY_DATE", "-1").getKeyValue());
			
			spIn.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);

			session = HibernateUtil.getSession();
			Query<FopOrder> query = session.createQuery("select fo from FopOrder fo where fo.intExtFlag = :flag ");
			query.setParameter("flag", KSPConstants.FOP_SVE_FLAG);
			List<FopOrder> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			for (int i = 0; i < list.size(); i++) {

				spIn.put("ORDER_INDEX", i + 1);
				FopOrder fopOrd = (FopOrder) list.get(i);

				if (fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_UNMATCH) 
						&& MKKDateTimeUtil.isEqualsDate(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getLatestExpiryDate())), MKKDateTimeUtil.addDays(new MKKDateTime(true), sveExpiryDateParam))) {

					fopOrd.setFopType(KSPConstants.FOP_TYPE_CANCEL);
					fopOrd.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					session.update(fopOrd);
					session.flush();

					DVPEUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrd, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);

				}
				else if ((fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_MATCH) || fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_X)
						|| fopOrd.getFopType().equals(KSPConstants.FOP_TYPE_TCMB_WAITING))
						&& MKKDateTimeUtil.isEqualsDate(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(fopOrd.getLatestExpiryDate())), MKKDateTimeUtil.addDays(new MKKDateTime(true), sveExpiryDateParam))) {

					FopMatchedOrder fopMOrd = DVPEUtil.getFopMatchedOrderWithFopOrderOid(fopOrd.getObjid());

					if (fopMOrd != null) {

						instruction = session.get(Instruction.class, fopMOrd.getInstructionOid());
						instCode = session.get(InstructionCode.class, instruction.getInstCodeOid());
						dvpContract = session.get(DVPContract.class, fopMOrd.getDvpContractOid());
						fopOrdMatchFopOrder1 = session.get(FopOrder.class, fopMOrd.getFopOrderOid());
						fopOrdMatchFopOrder2 = session.get(FopOrder.class, fopMOrd.getFopMatchedOrderOid());

						isInstructionCodeESBLK = KSPConstants.SARTLI_VIRMAN_ESLESTIRME_BLOKAJ_TALIMATI.equals(instCode.getInstCode());

						if (isInstructionCodeESBLK && instruction.getRemainder().compareTo(new BigDecimal(0)) == 1
								&& instruction.getRemainder().compareTo(instruction.getAmount()) == 0) { // hiç
																											// gerçekleşme
																											// olmadı.

							instruction.setInstStatWithLog(spIn.getAsString("MESSAGE_OID"), KSPConstants.TUMU_IPTAL);
							instruction.setRelatedMessageIdOid(spIn.getAsString("MESSAGE_OID"));

							fopMOrd.setOpType(KSPConstants.FOP_OPTYPE_PASIF);
							fopMOrd.setReasonCode(KSPConstants.FOP_MATCH_REASON_GECERLI_ZAMAN_BITTI);
							dvpContract.setDvpOpStat(KSPConstants.ORDER_STATUE_CANCEL);
							dvpContract.setUpdateMsgIdOid(spIn.getAsString("MESSAGE_OID"));
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder1.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_CANCEL);
							fopOrdMatchFopOrder2.setCancMsgIdOid(spIn.getAsString("MESSAGE_OID"));

							spIn.put("PURPOSE", DVPEConstants.PURPOSE_MT548_UNMATCH_SVE);
							spIn.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
							spIn.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
							spIn.put("MSG_REF", fopOrdMatchFopOrder1.getFopMsgRef());
							spIn.put("RELATED_MSG_REF", fopOrdMatchFopOrder2.getFopMsgRef());
							spIn.put("SVE_NOTIF", true);
							spIn.put("FOP_ORDER_OID", fopOrdMatchFopOrder1.getObjid());
							ServiceExecuter.execute(spIn);

							spIn.put("FOP_ORDER_OID", fopOrdMatchFopOrder2.getObjid());
							ServiceExecuter.execute(spIn);

							DVPEUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder1, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);
							DVPEUtil.insertLog(spIn.getAsString("MESSAGE_OID"), fopOrdMatchFopOrder2, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);

							session.update(instruction);
							session.update(fopMOrd);
							session.update(dvpContract);
							session.update(fopOrdMatchFopOrder1);
							session.update(fopOrdMatchFopOrder2);

						}
						else if (isInstructionCodeESBLK && instruction.getInstStat().equals(KSPConstants.GERCEKLESTI)) {
							DVPEUtil.createInstruction(KSPConstants.EMKT_SARTLI_VIRMAN_BLOKAJ_IPTAL, dvpContract.getMsgIdOid(), fopOrdMatchFopOrder1,
									KSPConstants.ESBL_SUBACCOUNT, KSPConstants.SERBEST, spIn);
						}
					}
				}
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}