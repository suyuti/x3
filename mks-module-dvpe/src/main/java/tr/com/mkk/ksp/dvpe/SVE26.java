package tr.com.mkk.ksp.dvpe;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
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
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVPE)
public class SVE26 {

	/**
	 * serviceName : SVE26_CREATE_EMKT_MESSAGE_FOR_SVE
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.SVE26_CREATE_EMKT_MESSAGE_FOR_SVE)
	public SP createEmktMessageForSVE(SP spIn) throws Exception {
		Session session = null;
		Instruction instruction = null;
		InstructionCode instCode = null;
		DVPContract dvpContract = null;
		FopOrder fopOrdMatchFopOrder1 = null;
		FopOrder fopOrdMatchFopOrder2 = null;
		FopOrder fopOrdMatchFopOrderSeller = null;
		FopMatchedOrder fopMOrd = null;
		SP crMsgSp = null;

		try {
			session = HibernateUtil.getSession();



			Query<?> query = session.createQuery(
					"select fmo from FopMatchedOrder fmo where fmo.dvpNotif in(:dvpNotif1, :dvpNotif2) and fmo.opType =:opType and fmo.dvpContractOid is not null ");
			query.setParameter("dvpNotif1", BigDecimal.ZERO);
			query.setParameter("dvpNotif2", new BigDecimal(2));
			query.setParameter("opType", KSPConstants.FOP_OPTYPE_AKTIF);
			query.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));
			List list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			if (list.size() > 0)
				crMsgSp = DVPEUtil.createMessage(spIn, KSPConstants.BATCH_MSG_TYPE, DVPEConstants.PURPOSE_SVE26_CREATE_EMKT_MESSAGE_FOR_SVE_ENGINE,
				        KSPConstants.MKK_BATCH_USER, String.valueOf(BaseConstants.CHANNEL_INTERNAL), KSPConstants.MKK_CODE);

			for (int i = 0; i < list.size(); i++) {
				try {
					spIn.put("ORDER_INDEX", i + 1);
					fopMOrd = (FopMatchedOrder) list.get(i);

					dvpContract = (DVPContract) session.get(DVPContract.class, fopMOrd.getDvpContractOid());

					Query<?> queryInst = session.createQuery("select inst from Instruction inst where inst.msgIdOid =:msgIdOid ");
					queryInst.setParameter("msgIdOid", dvpContract.getMsgIdOid());

					List listInst = queryInst.list();

					if (listInst.size() > 0) {
						instruction = (Instruction) listInst.get(0);
						instCode = (InstructionCode) session.get(InstructionCode.class, instruction.getInstCodeOid());

						fopOrdMatchFopOrder1 = (FopOrder) session.get(FopOrder.class, fopMOrd.getFopOrderOid());
						fopOrdMatchFopOrder2 = (FopOrder) session.get(FopOrder.class, fopMOrd.getFopMatchedOrderOid());

						if (!fopOrdMatchFopOrder1.getFopType().equals(KSPConstants.FOP_TYPE_X)
								&& !fopOrdMatchFopOrder2.getFopType().equals(KSPConstants.FOP_TYPE_X)
								&& instCode.getInstCode().equals(KSPConstants.SARTLI_VIRMAN_ESLESTIRME_BLOKAJ_TALIMATI)
								&& instruction.getRemainder().compareTo(new BigDecimal(0)) == 0) {

							Member selerSdrMember = null;
							Member buyerRcvMember = null;
							String saticiRef = "";
							String aliciRef = "";

							String sozlesmeNumarasi = ((DVPContract) session.get(DVPContract.class, fopMOrd.getDvpContractOid())).getDvpContractNo()
									.toString();
							String rcvMbrAccNo = ServiceExecuter.execute(
									new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("OID", fopOrdMatchFopOrder2.getRcvInvAccOid()))
									.getAsString("ACC_NO");
							if (fopOrdMatchFopOrder1.getFopMsgType().equals(KSPConstants.FOP_MSG_TYPE_SELLER)) {
								selerSdrMember = ((Member) session.get(Member.class, fopOrdMatchFopOrder1.getSdrMbrIdOid()));
								buyerRcvMember = ((Member) session.get(Member.class, fopOrdMatchFopOrder2.getRcvMbrIdOid()));
								saticiRef = fopOrdMatchFopOrder1.getFopMsgRef();
								aliciRef = fopOrdMatchFopOrder2.getFopMsgRef();
								fopOrdMatchFopOrderSeller = fopOrdMatchFopOrder1;
							}
							else {
								selerSdrMember = ((Member) session.get(Member.class, fopOrdMatchFopOrder2.getSdrMbrIdOid()));
								buyerRcvMember = ((Member) session.get(Member.class, fopOrdMatchFopOrder1.getRcvMbrIdOid()));
								saticiRef = fopOrdMatchFopOrder2.getFopMsgRef();
								aliciRef = fopOrdMatchFopOrder1.getFopMsgRef();
								fopOrdMatchFopOrderSeller = fopOrdMatchFopOrder2;
							}

							SP emktGidenSp = new SP();
							emktGidenSp.setServiceName(MksServiceEnum.EMKT_PUT_SP_TO_EMKTGIDEN);
							emktGidenSp.put("GONDEREN_SUBE_KODU", selerSdrMember.getMkkBankBrach().getBranchCode());
							emktGidenSp.put("ALAN_KATILIMCI_KODU", buyerRcvMember.getCorrBankMbr());
							emktGidenSp.put("ALAN_SUBE_KODU", buyerRcvMember.getCorrBankBranch());
							emktGidenSp.put("ONCELIK", "2");
							emktGidenSp.put("MESAJ_KODU", "D02");
							emktGidenSp.put("MESAJ_OID", crMsgSp.getAsString("MESSAGE_OID"));
							emktGidenSp.put("SV_SOZLESME_NO", sozlesmeNumarasi);
							SP servisParametreSp = new SP();
							servisParametreSp.put("ISLEM_TURU", "D02");
							servisParametreSp.put("TUTAR", fopOrdMatchFopOrderSeller.getCashAmount().toString());
							servisParametreSp.put("KIYMET_KODU",
									ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put("ISIN_MIC_OID",
											fopOrdMatchFopOrderSeller.getIsinMicOid())).getAsString("ISIN"));
							servisParametreSp.put("MIKTAR", fopOrdMatchFopOrderSeller.getTransferAmount());
							servisParametreSp.put("ACIKLAMA",
									"NAHN:" + (selerSdrMember.getCorrBankAcc() != null ? selerSdrMember.getCorrBankAcc() : ""));
							servisParametreSp.put("MKK_KIYMET_SATICISI", selerSdrMember.getCorrBankMbr());
							servisParametreSp.put("ALIS_TARIHI", fopOrdMatchFopOrderSeller.getPurchasingDate() != null
									? MKKDateTimeUtil.formatAsDateSlash(fopOrdMatchFopOrderSeller.getPurchasingDate())
									: null);
							servisParametreSp.put("ALICININ_ADI_SOYADI", "");
							servisParametreSp.put("ALIS_BEDELI",
									(fopOrdMatchFopOrderSeller.getPurchasingCost() != null
											&& !fopOrdMatchFopOrderSeller.getPurchasingCost().toString().equals("0"))
													? fopOrdMatchFopOrderSeller.getPurchasingCost().toString() : "");
							servisParametreSp.put("ALICININ_HESAP_NUMARASI", rcvMbrAccNo);
							servisParametreSp.put("MKK_UYE", selerSdrMember.getCorrBankMbr());
							servisParametreSp.put("MKK_SOZLESME_NUMARASI", sozlesmeNumarasi);
							servisParametreSp.put("MKK_PARCA_NUMARASI", instruction.getMsgSeqNo());
							servisParametreSp.put("MKK_SATICI_REFERANSI", saticiRef);
							servisParametreSp.put("MKK_ALICI_REFERANSI", aliciRef);
							servisParametreSp.putAll(emktGidenSp);

							String sdrMbrAccClass = ServiceExecuter.execute(
									new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT).put("OID", fopOrdMatchFopOrder2.getSdrInvAccOid()))
									.getAsString("ACC_CLASS");

							if (sdrMbrAccClass.equals(KSPConstants.YMSK_GLOBAL_HESAP)) {

								servisParametreSp.put("GONDEREN_LIST", 0, "GONDEREN_AD",
										StringUtils.substring(fopOrdMatchFopOrder1.getGondAdSoyadUnvan(), 0, 49));
								servisParametreSp.put("GONDEREN_LIST", 0, "GONDEREN_KIMLIK_NO", fopOrdMatchFopOrder1.getGondTcknVknAdres());
							}
							else {

								SP spInv = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID).put("ACC_OID",
										fopOrdMatchFopOrder1.getSdrInvAccOid()));

								for (int n = 0; n < spInv.getSize("LIST"); n++) {
									String name = "";
									if (StringUtils.isNotEmpty(spInv.getAsString("LIST", n, "TITLE"))) {
										name = spInv.getAsString("LIST", n, "TITLE");
									}
									else if (StringUtils.isNotEmpty(spInv.getAsString("LIST", n, "FIRST_NAME"))
											|| StringUtils.isNotEmpty(spInv.getAsString("LIST", n, "LAST_NAME"))) {
										name = spInv.getAsString("LIST", n, "FIRST_NAME") + " " + spInv.getAsString("LIST", n, "LAST_NAME");
									}

									servisParametreSp.put("GONDEREN_LIST", n, "GONDEREN_AD", StringUtils.substring(name, 0, 49));
									if (spInv.getAsString("LIST", n, "GERCEK_TUZEL").equals(KSPConstants.KIMLIK_GERCEK)) {
										servisParametreSp.put("GONDEREN_LIST", n, "GONDEREN_KIMLIK_NO", spInv.getAsString("LIST", n, "MERNIS"));
									}
									else {
										servisParametreSp.put("GONDEREN_LIST", n, "GONDEREN_KIMLIK_NO", spInv.getAsString("LIST", n, "TAX_NO"));
									}
								}
							}

							emktGidenSp.put("SERVIS_PARAMETRE", servisParametreSp);
							emktGidenSp.putAll(ServiceExecuter.execute(emktGidenSp));

							DVPEUtil.insertLog("", fopOrdMatchFopOrder1, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);
							DVPEUtil.insertLog("", fopOrdMatchFopOrder2, KSPConstants.FOP_OPSTAT_IPTAL_ONAY);

							fopMOrd.setDvpNotif(new BigDecimal(KSPConstants.FOP_DVP_NOTIF_01));
							fopOrdMatchFopOrder1.setFopType(KSPConstants.FOP_TYPE_TCMB_WAITING);
							fopOrdMatchFopOrder2.setFopType(KSPConstants.FOP_TYPE_TCMB_WAITING);
							session.update(fopMOrd);
							session.update(fopOrdMatchFopOrder1);
							session.update(fopOrdMatchFopOrder2);
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					fopMOrd.setDvpNotif(new BigDecimal(KSPConstants.FOP_DVP_NOTIF_02));
					session.update(fopMOrd);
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