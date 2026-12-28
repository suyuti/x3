package tr.com.mkk.ksp.dvp.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

public class SV74AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SV74_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SV74_PROCESS)
 public static CSBag processQuery(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session;
		try {

			if (StringUtils.isBlank(inBag.get("SOZLESME_NO").toString())) {
				if (StringUtils.isBlank(inBag.get("GONDEREN_HESAP_NO").toString()) || StringUtils.isBlank(inBag.get("GONDEREN_UYE_NO").toString())) {
					throw new CSException(0, "Sözleşme No girilmediyse, Üye Kodu ve Hesap No bilgileri girilmiş olmalıdır");
				}
			}

			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select m.messageId, d.msgSeqNo, d.dvpContractNo, ");
			queryBuilder.append("d.valorDate, d.dvpOpStat,a.memberByMbrIdOid.mbrId, ");
			queryBuilder.append("a.mbrAccNo, d.rcvMbrIdOid, d.rcvAccIdOid, ");
			queryBuilder.append("i.isin.isin, d.addDefCodeOid, d.dvpAmount, d.objid, m.objid ");
			queryBuilder.append("from DVPContract d, Message m, IsinsMic i, AccsInMbr a ");
			queryBuilder.append("where d.msgIdOid = m.objid and d.isinMicOid = i.objid ");
			queryBuilder.append("and  d.sdrAccIdOid = a.account.objid and a.memberByMbrIdOid.objid = d.sdrMbrIdOid ");
			queryBuilder.append("and  m.msgFunctionOid =:msgFunctionOid ");

			if (!StringUtils.isBlank(inBag.get("SOZLESME_NO").toString())) {
				queryBuilder.append("and  d.dvpContractNo = :dvpContractNo ");
			}
			if (!StringUtils.isBlank(inBag.get("GONDEREN_HESAP_NO").toString())) {
				queryBuilder.append("and  a.mbrAccNo = :mbrAccNo ");
			}
			if (!StringUtils.isBlank(inBag.get("GONDEREN_UYE_NO").toString())) {
				queryBuilder.append("and  a.memberByMbrIdOid.mbrId = :mbrId ");
			}
			if (!StringUtils.isBlank(inBag.get("ISIN").toString())) {
				queryBuilder.append("and  i.isin.isin = :isin ");
			}
			if (!StringUtils.isBlank(inBag.get("SOZLESME_TARIHI").toString())) {
				queryBuilder.append("and  d.valorDate = to_date(:valorDate,'YYYYMMDD')  ");
			}

			queryBuilder.append(" order by d.dvpContractNo desc ");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("msgFunctionOid", new MsgFunctionModel().findByTypeAndMsgFunction(KSPConstants.SARTLI_VIRMAN, DVPConstants.PURPOSE_SEND_DVP_CONTRACTS_BISTECH).getObjid());

			if (!StringUtils.isBlank(inBag.get("SOZLESME_NO").toString())) {
				query.setParameter("dvpContractNo", inBag.get("SOZLESME_NO").toString());
			}
			if (!StringUtils.isBlank(inBag.get("GONDEREN_HESAP_NO").toString())) {
				query.setParameter("mbrAccNo", inBag.get("GONDEREN_HESAP_NO").toString());
			}
			if (!StringUtils.isBlank(inBag.get("GONDEREN_UYE_NO").toString())) {
				query.setParameter("mbrId", inBag.get("GONDEREN_UYE_NO").toString());
			}
			if (!StringUtils.isBlank(inBag.get("ISIN").toString())) {
				query.setParameter("isin", inBag.get("ISIN").toString());
			}
			if (!StringUtils.isBlank(inBag.get("SOZLESME_TARIHI").toString())) {
				query.setParameter("valorDate", inBag.get("SOZLESME_TARIHI").toString());
			}

			List list = query.list();

			Object[] row;
			for (int i = 0; i < list.size(); i++) {
				row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "MESSAGE_ID", (String) row[0]);
				outBag.put("TABLE", i, "SEQ_NO", String.valueOf(row[1]));
				outBag.put("TABLE", i, "SOZLESME_NO", (String) row[2]);
				outBag.put("TABLE", i, "SOZLESME_TARIHI", (String) row[3]);
				outBag.put("TABLE", i, "DURUM_KODU", (String) row[4]);
				outBag.put("TABLE", i, "GONDEREN_UYE", (String) row[5]);
				outBag.put("TABLE", i, "GONDEREN_HESAP", (String) row[6]);
				outBag.put("TABLE", i, "ALAN_UYE", CacheHelper.getCacheByOid((String) row[7], Member.class).getMbrId());
				outBag.put("TABLE", i, "ALAN_HESAP", DVPUtil.getAccountNoFromOid((String) row[8]));
				outBag.put("TABLE", i, "ISIN", (String) row[9]);
				outBag.put("TABLE", i, "EK_TANIM", CacheHelper.getCacheByOid((String) row[10], SecAdditionalDef.class).getAddDefCode());
				outBag.put("TABLE", i, "SOZLESME_ADET",  String.valueOf(row[11]));
				outBag.put("TABLE", i, "OBJID", (String) row[12]);

				BigDecimal instAmount = getInstructionAmount((String) row[13], (BigDecimal)row[1], KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI);
				String toplamAdet = String.valueOf(instAmount);
				outBag.put("TABLE", i, "BLOKE_ADET", toplamAdet);

				instAmount = getInstructionAmount((String) row[13], (BigDecimal)row[1], KSPConstants.SARTLI_VIRMAN_TRANSFER_TALIMATI);
				toplamAdet = String.valueOf(instAmount);
				outBag.put("TABLE", i, "GERCEKLESMIS_ADET", toplamAdet);
				outBag.put("TABLE", i, "BLOKAJ_YAPILACAK_ADET", "0");
				outBag.put("TABLE", i, "GERCEKLESTIRME_YAPILACAK_ADET", "0");

			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	// MKK_SV74_PROCESS
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SV74_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String purpose = "";
		String optype;
		try {

			MksServiceEnum service;

			optype = inBag.get("OP_TYPE").toString();

			if (DVPConstants.SV74_SORGULA.equals(optype)) {
				return processQuery(inBag);
			}

			switch (optype) {
				case DVPConstants.SV74_BLOKAJ_YAP:
					purpose = DVPConstants.SV74_BLOKAJ_YAP_PURPOSE;
					service = MksServiceEnum.SV121_DVP_UPDATE_BLOCAGE;
					break;
				case DVPConstants.SV74_GERCEKLESTIRME_YAP:
					purpose = DVPConstants.SV74_GERCEKLESTIRME_YAP_PURPPOSE;
					service = MksServiceEnum.SV_WS_TAKASBANK_REALIZE_BISTECH;
					break;
				case DVPConstants.SV74_SOZLESME_IPTALI_YAP:
					purpose = DVPConstants.SV74_SOZLESME_IPTALI_YAP_PURPOSE;
					service = MksServiceEnum.SV_SV136_CANCELCONTRACT_APPROVE_BISTECH;
					break;
				default:
					purpose = DVPConstants.SV74_TALIMATLARI_IPTAL_ET_PURPOSE;
					service = MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION;
					break;
			}

			SP spMessage = createMessage(inBag, KSPConstants.SARTLI_VIRMAN, purpose);

			int checkedCount = 0;
			int index = 0;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SECIM").toString().equals("1")) {
					index = i;
					checkedCount++;
				}
				if (checkedCount > 1)
					ExceptionHandler.throwCSException("Tabloda tek kayıt seçili olmalıdır.");
			}

			if (checkedCount < 1)
				ExceptionHandler.throwCSException("Lütfen bir kayıt seçiniz.");

			if (!new MKKDateTime(true).toDateString().equals(inBag.get("TABLE", index, "SOZLESME_TARIHI").toString()))
				ExceptionHandler.throwCSException("Sözleşme Tarihi gün tarihi değil ise işlem yapılamaz");

			String dvpContractNo;
			DVPContract dVPContract = DVPUtil.getDVPContractByOid(inBag.get("TABLE", index, "OBJID").toString());
			dvpContractNo = dVPContract.getDvpContractNo();
			
			SP spService = new SP();
			spService.putAll(spMessage);
			spService.setServiceName(service);

			if (DVPConstants.SV74_BLOKAJ_YAP_PURPOSE.equals(purpose)) {
				spService.put("MESSAGE_OID", "");
				spService.put("CONTRACT_NO", dVPContract.getDvpContractNo());
				spService.put("IS_PIECE_BLOCKAGE", dVPContract.getIsPieceBlockage());
				spService.put("SEC_UNIT", inBag.get("TABLE", index, "BLOKAJ_YAPILACAK_ADET").toString());
				ServiceExecuter.execute(spService);
			}
			else if (DVPConstants.SV74_GERCEKLESTIRME_YAP_PURPPOSE.equals(purpose)) {
				SP isinSP = new SP();
				isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinSP.put("ISIN_MIC_OID", dVPContract.getIsinMicOid());
				isinSP = ServiceExecuter.execute(isinSP);

				spService.put("ORDER_INDEX", inBag.get("TABLE", index, "SEQ_NO").toString());
				spService.put("CONTRACT_NO", dvpContractNo);
				spService.put("ISIN", inBag.get("TABLE", index, "ISIN").toString());
				spService.put("MIC", isinSP.getAsString("MIC"));
				spService.put("RCV_MBR_ID", inBag.get("TABLE", index, "ALAN_UYE").toString());
				spService.put("RCV_ACC_NO", inBag.get("TABLE", index, "ALAN_HESAP").toString());
				spService.put("SEC_UNIT", inBag.get("TABLE", index, "GERCEKLESTIRME_YAPILACAK_ADET").toString());
				spService.put("SDR_MBR_ID", inBag.get("TABLE", index, "GONDEREN_UYE").toString());
				spService.put("SDR_ACC_NO", inBag.get("TABLE", index, "GONDEREN_HESAP").toString());
				spService.put("IS_PIECE_BLOCKAGE", KSPConstants.EVET);
				spService.put("MKK_INST_ADD_DEF_CODE", KSPConstants.EK_TANIM_ACIK);
				spService.put("SENDER_REF", spService.get("SENDER_REFERENCE"));

				spService.put("VALOR_DATE", MKKDateTimeUtil.formatAsMKKDateDash());
				spService.put("TX_ID", "");
				ServiceExecuter.execute(spService);
			}
			else if (DVPConstants.SV74_SOZLESME_IPTALI_YAP_PURPOSE.equals(purpose)) {
				spService.put("ORDER_INDEX", inBag.get("TABLE", index, "SEQ_NO").toString());
				spService.put("BLOCKAGE_TX_ID", dVPContract.getBlockageTxId());
				spService.put("DVP_CONTRACT_OID", dVPContract.getObjid());
				spService.put("FROM_SV74", true);								
				spService.put("BY_CONTRACT_NO", true);
				spService.put("CANCEL_TX_ID", "");
				spService.put("EXRC_EXSC", "");
				ServiceExecuter.execute(spService);
			}
			else if (DVPConstants.SV74_TALIMATLARI_IPTAL_ET_PURPOSE.equals(purpose)) {

				Session session = HibernateUtil.getSession();

				StringBuilder sb = new StringBuilder("");

				sb.append("select i.objid from Instruction i ");
				sb.append("where i.msgIdOid =:msgIdOid and i.msgSeqNo=:msgSeqNo ");
				sb.append("and i.instStat  = :bb ");
				sb.append("and i.instCodeOid = :instCodeOid ");

				Query instQuery = session.createQuery(sb.toString());
				instQuery.setParameter("msgIdOid", dVPContract.getMsgIdOid());
				instQuery.setBigDecimal("msgSeqNo", dVPContract.getMsgSeqNo());
				instQuery.setParameter("bb", KSPConstants.BAKIYE_BEKLEYEN);
				instQuery.setParameter("instCodeOid", new InstructionCodeModel().findByInstCode(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI).getObjid());

				@SuppressWarnings("unchecked")
				List<String> list = instQuery.list();
				if (list.isEmpty())
					ExceptionHandler.throwCSException("Bakiye Bekleyen durumunda kayıt olmalıdır");

				for (int j = 0; j < list.size(); j++) {
					String instOid = list.get(j).toString();
					spService.put("MKK_INST_CANCEL_OID", instOid);
					spService.put("MKK_INST_CANCEL_TYPE", KSPConstants.KALAN_IPTAL);
					spService.put("MKK_INST_MSG_ID_OID", dVPContract.getMsgIdOid());
					ServiceExecuter.execute(spService);
				}
			}
			
			DVPUtil.makeNotification(ErrorConstants._0000_errorCode, spMessage);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;

	}

	public static BigDecimal getInstructionAmount(String msgOid, BigDecimal msgSeq, String instCode) throws KSPException {

		Session session;
		try {
			session = HibernateUtil.getSession();

			StringBuilder sb = new StringBuilder("");

			sb.append("select sum(i.amount-i.remainder) from Instruction i ");
			sb.append("where i.msgIdOid =:msgIdOid and i.msgSeqNo=:msgSeqNo ");
			sb.append("and i.instStat not in (:it,:ik) ");
			sb.append("and i.instCodeOid = :instCodeOid ");

			Query instQuery = session.createQuery(sb.toString());
			instQuery.setParameter("msgIdOid", msgOid);
			instQuery.setBigDecimal("msgSeqNo", msgSeq);
			instQuery.setParameter("it", KSPConstants.TUMU_IPTAL);
			instQuery.setParameter("ik", KSPConstants.KALAN_IPTAL);
			instQuery.setParameter("instCodeOid", new InstructionCodeModel().findByInstCode(instCode).getObjid());

			return (BigDecimal) instQuery.list().get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

}
