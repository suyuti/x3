package tr.com.mkk.ksp.sdd.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.sdd.internal.SddConstants;

public class TE150AU extends AuroraScreenUI {

	/**
	 * MKK_TE150_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TE150_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String processType = "";
		String purpose = "";
		try {
			processType = inBag.get("PROCESS_TYPE").toString();
			if (processType.equals("NEW"))
				purpose = SddConstants.PURPOSE_SEC_DEF_TRANS_ENTRY;
			else if (processType.equals("CONFIRM"))
				purpose = SddConstants.PURPOSE_SEC_DEF_TRANS_CONFIRM;
			else if (processType.equals("CANCEL"))
				purpose = SddConstants.PURPOSE_SEC_DEF_TRANS_CANCEL;

			SP spin = new SP();

			SP messageSP = new SP();
			if (!StringUtils.equals(processType, "LIST") && !StringUtils.equals(processType, "LIST_BALANCE")) {
				messageSP = createMessage(inBag, KSPConstants.TEMERRUT, purpose);
				spin.putAll(messageSP);
				spin.put("PURPOSE", purpose);
			}

			if (processType.equals("LIST_BALANCE")) {
				Session session = HibernateUtil.getSession();
				Query<?> query = session.createQuery(
						"select sdt.objid, im.mic.mic, im.isin.isin, sdf.addDefCode, sdt.balance, mbr.mbrId, aim.account.accountClass.accClass, sc.subAccCode from SubAccount sc, Balance sdt, IsinsMic im, Member mbr, AccsInMbr aim, SecAdditionalDef sdf where sdt.isinMicOid = im.objid "
								+ "and sdt.mbrIdOid = mbr.objid and aim.account.objid = sdt.accountOid and sdt.isLast = 'E' and sdf.objid = sdt.addDefCodeOid and aim.mbrAccNo = :mbrAccNo "
								+ "and im.isin.isin LIKE :isin and mbr.mbrId = :mbrId and sdt.balance > 0 and sc.objid = sdt.subAccountOid ");

				query.setParameter("mbrAccNo", inBag.get("HESAP_NO").toString());
				query.setParameter("isin", "%" + inBag.get("ISIN").toString());
				query.setParameter("mbrId", inBag.get("UYE").toString());

				List<?> list = query.list();
				outBag = new CSBag();
				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					outBag.put("TABLE", i, "OBJID", row[0].toString());
					outBag.put("TABLE", i, "MIC", row[1].toString());
					outBag.put("TABLE", i, "ISIN", row[2].toString());
					outBag.put("TABLE", i, "ADD_DEF_CODE", row[3].toString());
					outBag.put("TABLE", i, "BALANCE", row[4].toString());
					outBag.put("TABLE", i, "KARSI_UYE", row[5].toString());
					outBag.put("TABLE", i, "HESAP_SINIFI", row[6].toString());
					outBag.put("TABLE", i, "ALT_HESAP", row[7].toString());
				}
			}
			else if (processType.equals("LIST")) {
				Session session = HibernateUtil.getSession();
				Query<?> query = session.createQuery(
						"select sdt.objid, im.mic.mic, im.isin.isin, sdf.addDefCode, sdt.amount, mbr.mbrId, aim.account.accountClass.accClass, aim.mbrAccNo, sc.subAccCode from SubAccount sc, SecDefaultTransfer sdt, IsinsMic im, Member mbr, AccsInMbr aim, SecAdditionalDef sdf where sdt.isinMicOid = im.objid "
								+ "and sdt.opMemberOid = mbr.objid and aim.account.objid = sdt.accountOid and sdf.objid = sdt.addDefCodeOid and aim.mbrAccNo LIKE :mbrAccNo "
								+ "and im.isin.isin LIKE :isin and mbr.mbrId LIKE :opMbrId and sdt.opStat = :opStat and sdt.subAccOid =  sc.objid and trunc(sdt.transferDate) =:today  ");

				query.setParameter("mbrAccNo", "%" + inBag.get("HESAP_NO").toString());
				query.setParameter("isin", "%" + inBag.get("ISIN").toString());
				query.setParameter("opMbrId", "%" + inBag.get("KARSI_UYE").toString());
				query.setParameter("opStat", inBag.get("OP_STAT").toString());
				query.setParameter("today", new MKKDateTime(true).getTime());

				List<?> list = query.list();
				outBag = new CSBag();
				for (int i = 0; i < list.size(); i++) {
					Object[] row = (Object[]) list.get(i);
					outBag.put("TABLE", i, "OBJID", row[0].toString());
					outBag.put("TABLE", i, "MIC", row[1].toString());
					outBag.put("TABLE", i, "ISIN", row[2].toString());
					outBag.put("TABLE", i, "ADD_DEF_CODE", row[3].toString());
					outBag.put("TABLE", i, "BALANCE", row[4].toString());
					outBag.put("TABLE", i, "KARSI_UYE", row[5].toString());
					outBag.put("TABLE", i, "HESAP_SINIFI", row[6].toString());
					outBag.put("TABLE", i, "HESAP_NO", row[7].toString());
					outBag.put("TABLE", i, "ALT_HESAP", row[8].toString());
				}

			}
			else if (processType.equals("NEW")) {
				boolean isChecked = false;
				int strLenght = inBag.get("HESAP_NO").toString().length();

				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						if ("0.000".equals(inBag.get("TABLE", i, "ADET").toString()))
							throw new CSException(0, "Adet bilgisi girilmiş olmalıdır!");

						if (!inBag.get("HESAP_NO").toString().equals("DF" + inBag.get("KARSI_UYE").toString())
								&& KSPConstants.TVSONBEHALF_HESABI.equals(inBag.get("TABLE", i, "HESAP_SINIFI").toString()))
							throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ006, "DF XXX hesabından karşı üye olarak sadece XXX üyesi ile işlem yapılabilir.");

						if (!inBag.get("HESAP_NO").toString().substring(strLenght - 3, strLenght).equals(inBag.get("KARSI_UYE").toString())
								&& KSPConstants.TVSONBEHALF_NCCP_HESABI.equals(inBag.get("TABLE", i, "HESAP_SINIFI").toString()))
							throw new KSPException(ErrorConstants.Bistech_ErrorCode_NQ007, "EQ XXX hesabından karşı üye olarak sadece XXX üyesi ile işlem yapılabilir.");

						spin.put("MIC", inBag.get("TABLE", i, "MIC").toString());
						spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
						spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
						spin.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
						spin.put("BALANCE", inBag.get("TABLE", i, "BALANCE").toBigDecimal());
						spin.put("AMOUNT", inBag.get("TABLE", i, "ADET").toBigDecimal());
						spin.put("HESAP_NO", inBag.get("HESAP_NO").toString());
						spin.put("KARSI_UYE", inBag.get("KARSI_UYE").toString());
						spin.put("MSG_SEQ_NO", i + 1);
						spin.setServiceName(MksServiceEnum.BISTECH_TE150_PROCESS);
						spin.put("PROCESS_TYPE", processType);
						ServiceExecuter.execute(spin);
						isChecked = true;
					}
				}

				if (!isChecked)
					throw new CSException(0, "En az bir kayıt seçili olmalıdır!");

			}
			else if (processType.equals("CONFIRM")) {
				boolean isChecked = false;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						if (!inBag.get("TABLE", i, "OBJID").toString().equals("")) {
							spin.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
							spin.put("HESAP_SINIFI", inBag.get("TABLE", i, "HESAP_SINIFI").toString());
							spin.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
							spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
							spin.put("MIC", inBag.get("TABLE", i, "MIC").toString());
							spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
							spin.put("KARSI_UYE", inBag.get("TABLE", i, "KARSI_UYE").toString());
							spin.put("AMOUNT", inBag.get("TABLE", i, "BALANCE").toString());
							spin.put("HESAP_NO", inBag.get("TABLE", i, "HESAP_NO").toString());
							spin.put("MSG_SEQ_NO", i + 1);
							spin.setServiceName(MksServiceEnum.BISTECH_TE150_PROCESS);
							spin.put("PROCESS_TYPE", processType);
							ServiceExecuter.execute(spin);
							isChecked = true;
						}
					}
				}
				if (!isChecked)
					throw new CSException(0, "En az bir kayıt seçili olmalıdır!");
			}
			else if (processType.equals("CANCEL")) {
				boolean isChecked = false;
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "Check").toString().equals("1")) {
						if (!inBag.get("TABLE", i, "OBJID").toString().equals("")) {
							spin.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
							spin.put("HESAP_SINIFI", inBag.get("TABLE", i, "HESAP_SINIFI").toString());
							spin.put("ALT_HESAP", inBag.get("TABLE", i, "ALT_HESAP").toString());
							spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
							spin.put("MIC", inBag.get("TABLE", i, "MIC").toString());
							spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
							spin.put("KARSI_UYE", inBag.get("TABLE", i, "KARSI_UYE").toString());
							spin.put("AMOUNT", inBag.get("TABLE", i, "BALANCE").toString());
							spin.put("HESAP_NO", inBag.get("TABLE", i, "HESAP_NO").toString());
							spin.put("MSG_SEQ_NO", i + 1);
							spin.setServiceName(MksServiceEnum.BISTECH_TE150_PROCESS);
							spin.put("PROCESS_TYPE", processType);
							ServiceExecuter.execute(spin);
							isChecked = true;
						}
					}
				}
				if (!isChecked)
					throw new CSException(0, "En az bir kayıt seçili olmalıdır!");

			}
			else {
				throw new CSException(0,"Süreç bulunamadı!");
			}

			if (!messageSP.isEmpty())
				createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}