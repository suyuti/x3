package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.dibs.orm.DIBSDepoDevirListesi;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;
import tr.com.mkk.ksp.dvpe.orm.SVEDetail;
import tr.com.mkk.ksp.emkt.orm.EMKTGiden;
import tr.com.mkk.ksp.fop.orm.FopMatchedOrder;
import tr.com.mkk.ksp.fop.orm.FopOrder;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.BankBranch;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVPE)
public class SVE30 {

	/**
	 * serviceName : SVE30_PROCESS_EMKT_RETURN_MESSAGE_FOR_SVE_ENTERY
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.SVE30_PROCESS_EMKT_RETURN_MESSAGE_FOR_SVE_ENTERY)
	public SP processEmktReturnMessageForSVEEntery(SP spIn) throws Exception {

		Session session = null;
		DVPContract dvpContract = null;
		EMKTGiden emktGiden = null;
		int prcsNoLength = 0;
		String dvpContractNo = null;
		boolean hasNotif = false;
		SP emktGidenSp = new SP();
		FopOrder fopOrderSeller = null;
		FopOrder fopOrderBuyer = null;
		FopOrder fopOrdMatchFopOrderTemp1 = null;
		FopOrder fopOrdMatchFopOrderTemp2 = null;

		try {

			session = HibernateUtil.getSession();

			prcsNoLength = spIn.getAsString("ISLEM_NUMARASI").length();

			Query<?> query = session.createQuery("select gdn from EMKTGiden gdn where gdn.sorguNumarasi =:sorguNumarasi ");
			query.setParameter("sorguNumarasi", spIn.getAsString("ISLEM_NUMARASI").substring(prcsNoLength - 7, prcsNoLength));
			List list = query.list();

			if (list.size() > 0) {
				emktGiden = (EMKTGiden) list.get(0);
				emktGiden.setDurum(KSPConstants.OK);
				dvpContractNo = emktGiden.getSvSozlesmeNo().toString();
			}

			Query<?> queryFmo = session.createQuery(
					"select fmo from FopMatchedOrder fmo, DVPContract dvp where fmo.dvpContractOid = dvp.objid and dvp.dvpContractNo = :dvpContractNo ");
			queryFmo.setParameter("dvpContractNo", dvpContractNo);

			List listFmo = queryFmo.list();

			for (int i = 0; i < listFmo.size(); i++) {

				spIn.put("ORDER_INDEX", i + 1);
				FopMatchedOrder fopMOrd = (FopMatchedOrder) listFmo.get(i);

				query = session.createQuery("select fp from FopOrder fp where fp.objid = :objid ");
				query.setParameter("objid", fopMOrd.getFopOrderOid());
				fopOrdMatchFopOrderTemp2 = (FopOrder) query.list().get(0);

				query = session.createQuery("select fp from FopOrder fp where fp.objid = :objid ");
				query.setParameter("objid", fopMOrd.getFopMatchedOrderOid());
				fopOrdMatchFopOrderTemp1 = (FopOrder) query.list().get(0);

				if (fopOrdMatchFopOrderTemp1.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
					fopOrderSeller = fopOrdMatchFopOrderTemp1;
					fopOrderBuyer = fopOrdMatchFopOrderTemp2;
				}
				else {
					fopOrderSeller = fopOrdMatchFopOrderTemp2;
					fopOrderBuyer = fopOrdMatchFopOrderTemp1;
				}

				fopOrderBuyer.setFopType(KSPConstants.FOP_TYPE_COMPLATED);
				fopOrderSeller.setFopType(KSPConstants.FOP_TYPE_COMPLATED);
				dvpContract = (DVPContract) session.get(DVPContract.class, fopMOrd.getDvpContractOid());
				dvpContract.setDvpOpStat(KSPConstants.DVP_OPSTAT_GERCEKLESTI);
				String sozlesmeNumarasi = dvpContract.getDvpContractNo().toString();

				String intOid = DVPEUtil.createInstruction(KSPConstants.EMKT_SARTLI_VIRMAN, dvpContract.getMsgIdOid(), fopOrderSeller,
						KSPConstants.ESBL_SUBACCOUNT, KSPConstants.SERBEST, spIn);
				fopMOrd.setInstructionOid(intOid);

				query = session.createQuery("select mb from Member mb where mb.objid = :objid ");
				query.setParameter("objid", fopOrderBuyer.getRcvMbrIdOid());
				Member buyerRcvMember = (Member) query.list().get(0);

				SVEDetail sveDtl = null;
				if (fopOrderBuyer.getSveDtlOid() != null) {
					query = session.createQuery("select sd from SVEDetail sd where sd.objid = :objid ");
					query.setParameter("objid", fopOrderBuyer.getSveDtlOid());
					sveDtl = (SVEDetail) query.list().get(0);
				}

				if (sveDtl != null && StringUtils.isNotEmpty(sveDtl.getEmktMbrOid()) && StringUtils.isNotEmpty(sveDtl.getEmktBrncOid())
						&& StringUtils.isNotEmpty(sveDtl.getEmktDepoId())) {

					emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
					emktGidenSp.put("GONDEREN_SUBE_KODU", buyerRcvMember.getMkkBankBrach().getBranchCode());
					emktGidenSp.put("ALAN_KATILIMCI_KODU", ((Bank) session.get(Bank.class, sveDtl.getEmktMbrOid())).getBankCode());
					emktGidenSp.put("ALAN_SUBE_KODU", ((BankBranch) session.get(BankBranch.class, sveDtl.getEmktBrncOid())).getBranchCode());
					emktGidenSp.put("ONCELIK", "2");
					emktGidenSp.put("MESAJ_KODU", "D06");
					emktGidenSp.put("MESAJ_OID", spIn.getAsString("MESSAGE_OID"));
					emktGidenSp.put("SV_SOZLESME_NO", sozlesmeNumarasi);
					SP servisParametreSp = new SP();
					servisParametreSp.put("ISLEM_TURU", "D06");
					servisParametreSp.put("KIYMET_KODU", ServiceExecuter.execute(
							new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put("ISIN_MIC_OID", fopOrderSeller.getIsinMicOid()))
							.getAsString("ISIN"));
					servisParametreSp.put("MIKTAR", fopOrderSeller.getTransferAmount().toString());
					servisParametreSp.put("CIKIS_YAPILACAK_DEPO_KODU",
							CacheUtil.getGeneralParamByKeyCode(KSPConstants.DIBS_MKK_DEPO_KODU).getKeyValue());
					servisParametreSp.put("GIRIS_YAPILACAK_DEPO_KODU", sveDtl.getEmktDepoId());
					servisParametreSp.put("ACIKLAMA", "Sözleşme numarası :" + sozlesmeNumarasi);
					emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
					SP emktGidenSpOut = ServiceExecuter.execute(emktGidenSp);
					emktGidenSp.putAll(emktGidenSpOut);

					DVPEUtil.createInstruction(KSPConstants.DIBS_TRANSFER_GIDEN_DEPO_DEVIR_TALIMATI, dvpContract.getMsgIdOid(), fopOrderSeller,
							KSPConstants.SERBEST, KSPConstants.SERBEST, spIn);

					String userCodeOid = DVPEUtil.call_GET_DEFINED_USER(KSPConstants.EMKT_USER);

					DIBSDepoDevirListesi dibsDDList = new DIBSDepoDevirListesi();
					dibsDDList.setEmktMasterOid(emktGidenSp.existsAndNotBlank("EMKT_GIDEN_OID") ? emktGidenSp.getAsString("EMKT_GIDEN_OID") : "");
					dibsDDList.setAddDefCode(fopOrderSeller.getAddDefCodeOid());
					dibsDDList.setIsinMicOid(fopOrderSeller.getIsinMicOid());
					dibsDDList.setAmount(fopOrderSeller.getTransferAmount());
					dibsDDList.setEntryDepoCode(sveDtl.getEmktDepoId());
					dibsDDList.setExitDepoCode(CacheUtil.getGeneralParamByKeyCode(KSPConstants.DIBS_MKK_DEPO_KODU).getKeyValue());
					dibsDDList.setEntryExitCode("C"); // public static String
														// DB_DEPO_EXIT = "C";
					dibsDDList.setEntryUserCodeOid(userCodeOid);
					dibsDDList.setErrorCodeOid(ErrorConstants._0000_errorCode);
					dibsDDList.setMsgIdOid(spIn.getAsString("MESSAGE_OID").trim());
					dibsDDList.setMsgSeqNo(new BigDecimal("1"));
					dibsDDList.setPurchasingCost(new BigDecimal("0"));
					dibsDDList.setPurchasingDate(null);
					dibsDDList.setRcvBankBranchCodeOid(
							sveDtl.getEmktBrncOid() != null ? ((BankBranch) session.get(BankBranch.class, sveDtl.getEmktBrncOid())).getObjid() : "");
					dibsDDList.setRcvBankCodeOid(
							sveDtl.getEmktMbrOid() != null ? ((Bank) session.get(Bank.class, sveDtl.getEmktMbrOid())).getObjid() : "");
					dibsDDList.setRcvMbrIdOid(fopOrderSeller.getRcvMbrIdOid());
					dibsDDList.setRcvInvName("");
					dibsDDList.setRcvAccNo("");
					dibsDDList.setSdrAccIdOid(fopOrderSeller.getRcvInvAccOid());
					dibsDDList.setSdrMbrIdOid(fopOrderSeller.getRcvMbrIdOid());
					dibsDDList.setRcvAccIdOid("");
					dibsDDList.setRcvSubAccIdOid("");
					dibsDDList.setSdrBankBranchCodeOid(buyerRcvMember.getMkkBankBrach().getObjid());
					dibsDDList.setSdrBankCodeOid(DVPEUtil.call_GET_BANK(KSPConstants.MKK_BANK_CODE, "").getAsString("BANK_OID"));
					dibsDDList.setSdrSubAccIdOid(fopOrderSeller.getRcvInvSubAccOid());
					dibsDDList.setDescription("");
					dibsDDList.setConfirmMsgIdOid(spIn.getAsString("MESSAGE_OID").trim());
					dibsDDList.setConfirmUserCodeOid(userCodeOid);
					dibsDDList.setMsgDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
					dibsDDList.setState(KSPConstants.OP_STAT_ONAY);
					session.save(dibsDDList);
				}

				SP spMt545 = new SP();
				spMt545.putAll(spIn);
				spMt545.put("SVE_NOTIF", true);
				spMt545.put("TRANS_DATE", new MKKDateTime(true).toDateString());
				spMt545.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT545SETTLE_SVE);
				spMt545.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spMt545.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spMt545.put("GOND_AD_SOYAD_UNVAN", fopOrderSeller.getGondAdSoyadUnvan());
				spMt545.put("GOND_TCKN_VKN_ADRES", fopOrderSeller.getGondTcknVknAdres());
				spMt545.put("FOP_ORDER_OID", fopOrderBuyer.getObjid());
				spMt545.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(fopOrderBuyer.getRcvMbrIdOid(), Member.class).getMbrId());
				spMt545.put("FOP_MT545_MEMBER_ID", DVPEUtil.getMbrBicCode(fopOrderBuyer.getRcvMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
				if (spMt545.existsKey("MSG_FUNCTION_OID"))
					spMt545.remove("MSG_FUNCTION_OID");
				spMt545.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
				spMt545 = ServiceExecuter.execute(spMt545);
				MkkLogger.log(MkkLevel.INFO, "SVE30, FOP_ORDER_OID: " + fopOrderSeller.getObjid() + " CREATED_NOTIF_OID_MT545: "
						+ spMt545.getAsString("NOTIFICATION_OID"));
				hasNotif = true;

				SP spMt547 = new SP();
				spMt547.putAll(spIn);
				spMt547.put("SVE_NOTIF", true);
				spMt547.put("TRANS_DATE", new MKKDateTime(true).toDateString());
				spMt547.put("PURPOSE", DVPEConstants.FOP_PURPOSE_MT547SETTLE_SVE);
				spMt547.put("TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spMt547.put("MSG_TYPE", KSPConstants.SARTLI_VIRMAN_ESLESTIRME);
				spMt547.put("GOND_AD_SOYAD_UNVAN", fopOrderSeller.getGondAdSoyadUnvan());
				spMt547.put("GOND_TCKN_VKN_ADRES", fopOrderSeller.getGondTcknVknAdres());
				spMt547.put("FOP_ORDER_OID", fopOrderSeller.getObjid());
				spMt547.put("FOP_NOTIF_MEMBER_ID", CacheHelper.getCacheByOid(fopOrderSeller.getSdrMbrIdOid(), Member.class).getMbrId());
				spMt547.put("FOP_MT547_MEMBER_ID", DVPEUtil.getMbrBicCode(fopOrderSeller.getSdrMbrIdOid(), KSPConstants.BIC_CODE_CENTER));
				if (spMt547.existsKey("MSG_FUNCTION_OID"))
					spMt547.remove("MSG_FUNCTION_OID");
				spMt547.setServiceName(MksServiceEnum.MAKE_FOP_ORDER_NOTIFICATION);
				spMt547 = ServiceExecuter.execute(spMt547);
				MkkLogger.log(MkkLevel.INFO, "SVE30, FOP_ORDER_OID: " + fopOrderSeller.getObjid() + " CREATED_NOTIF_OID_MT547: "
						+ spMt547.getAsString("NOTIFICATION_OID"));
				hasNotif = true;

				if (hasNotif) {
					fopMOrd.setSettledNotif(KSPConstants.FOP_SETTLED_NOTIF_01);
				}
				else {
					fopMOrd.setSettledNotif(KSPConstants.FOP_SETTLED_NOTIF_02);
				}

				session.update(emktGiden);
				session.update(dvpContract);
				session.update(fopMOrd);
				session.update(fopOrderSeller);
				session.update(fopOrderBuyer);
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