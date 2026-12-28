package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM50 {

	/**
	 * <b>Servis adi: </b>SECURITIES_MAKE_INSTRUCTION_TM50 <br>
	 * <b>Amac: </b>Kıymet dönüşümleri ile ilgili talimatları oluşturan
	 * servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->Kıymet Ek Tanım Bakiye
	 * Dönüşümleri <br>
	 * <b>Input: </b>OLD_ADD_DEF_CODE_OID, AMOUNT, MBR_OID, ACC_OID,
	 * OLD_ISIN_MIC_OID, ISIN_MIC_OID, SUB_ACCOUNT_OID, MESSAGE_OID,
	 * NEW_ADD_DEF_CODE_OID, NEW_ISIN_MIC_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50)
	public SP makeInstruction(SP spin) throws KSPException {

		SP returnSP = null;
		SP tempSp = null;
		BigDecimal totalAmount = new BigDecimal(0);
		BigDecimal usedAmount = new BigDecimal(0);

		try {
			String oldInstCode = spin.existsKey("MKK_TM50_OLD_INST_CODE") ? spin.getAsString("MKK_TM50_OLD_INST_CODE") : "";
			String instCode = spin.existsKey("MKK_TM50_INST_CODE") ? spin.getAsString("MKK_TM50_INST_CODE") : "";
			String serbestSubAccOid = UsufructUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String reason = spin.existsKey("MKK_TM50_REASON") ? spin.getAsString("MKK_TM50_REASON") : "";
			String plListOid = spin.existsKey("PL_LIST_OID") ? spin.getAsString("PL_LIST_OID") : "";

			String instId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID")).toString();

			SP talimatSp = new SP();
			talimatSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			talimatSp.put("MKK_INST_ID", instId);
			talimatSp.put("MKK_INST_SEQ_NO", new BigDecimal(1));
			if (oldInstCode.equals(""))
				talimatSp.put("MKK_INST_CODE_OID",
						(UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_BAKIYESININ_CIKIS_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			else
				talimatSp.put("MKK_INST_CODE_OID",
						(UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(oldInstCode)).getAsString("MKK_INST_CODE_OID"));
			talimatSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			talimatSp.put("MKK_INST_ADD_DEF_CODE_OID", spin.getAsString("OLD_ADD_DEF_CODE_OID"));
			talimatSp.put("MKK_INST_STATUS", KSPConstants.ANLIK);
			talimatSp.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			talimatSp.put("MKK_INST_AMOUNT", spin.getAsString("AMOUNT"));
			talimatSp.put("MKK_INST_REMAINDER", spin.getAsString("AMOUNT"));
			talimatSp.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			talimatSp.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			talimatSp.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			talimatSp.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 0, 0).toTimeString());
			talimatSp.put("MKK_INST_PIECED", KSPConstants.HAYIR);
			talimatSp.put("MKK_INST_PRIORITY", new BigDecimal(50));
			talimatSp.put("MKK_INST_FROM_MEMBER_OID", spin.getAsString("MBR_OID"));
			talimatSp.put("MKK_INST_TO_MEMBER_OID", spin.getAsString("MBR_OID"));
			talimatSp.put("MKK_INST_FROM_ACC_OID", spin.getAsString("ACC_OID"));
			talimatSp.put("MKK_INST_TO_ACC_OID", "");
			if (spin.existsKey("OLD_ISIN_MIC_OID"))
				talimatSp.put("MKK_INST_ISINMIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));
			else
				talimatSp.put("MKK_INST_ISINMIC_OID", spin.getAsString("ISIN_MIC_OID"));

			if (spin.existsKey("SUB_ACCOUNT_OID"))
				talimatSp.put("MKK_INST_FROM_SUB_OID", spin.getAsString("SUB_ACCOUNT_OID"));
			else
				talimatSp.put("MKK_INST_FROM_SUB_OID", serbestSubAccOid);
			talimatSp.put("MKK_INST_TO_SUB_OID", serbestSubAccOid);
			talimatSp.put("MKK_INST_CSD_PRIORITY", "1");
			talimatSp.put("MKK_INST_MSG_SEQ_NO", "1");
			talimatSp.put("MKK_INST_MSG_ID_OID", spin.getAsString("MESSAGE_OID"));

			returnSP = ServiceExecuter.execute(talimatSp);

			String exitInstructionOid = returnSP.existsKey("MKK_INST_OID") ? returnSP.getAsString("MKK_INST_OID") : "";
			returnSP = new SP();

			talimatSp.put("MKK_INST_ADD_DEF_CODE_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
			if (spin.existsKey("NEW_ISIN_MIC_OID"))
				talimatSp.put("MKK_INST_ISINMIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
			else
				talimatSp.put("MKK_INST_ISINMIC_OID", spin.getAsString("ISIN_MIC_OID"));
			if (instCode.equals(""))
				talimatSp.put("MKK_INST_CODE_OID",
						(UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(KSPConstants.KIYMET_BAKIYESININ_GIRIS_TALIMATI))
								.getAsString("MKK_INST_CODE_OID"));
			else
				talimatSp.put("MKK_INST_CODE_OID",
						(UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(instCode)).getAsString("MKK_INST_CODE_OID"));

			talimatSp.put("MKK_INST_SEQ_NO", new BigDecimal(2));
			talimatSp.put("MKK_INST_FROM_ACC_OID", "");
			talimatSp.put("MKK_INST_TO_ACC_OID", spin.getAsString("ACC_OID"));
			talimatSp.put("MKK_INST_FROM_SUB_OID", serbestSubAccOid);

			if (spin.existsKey("SUB_ACCOUNT_OID"))
				talimatSp.put("MKK_INST_TO_SUB_OID", spin.getAsString("SUB_ACCOUNT_OID"));
			else
				talimatSp.put("MKK_INST_TO_SUB_OID", serbestSubAccOid);

			returnSP = ServiceExecuter.execute(talimatSp);

			String entryInstructionOid = returnSP.existsKey("MKK_INST_OID") ? returnSP.getAsString("MKK_INST_OID") : "";

			SP distSp = null;
			SP rtSp = null;

			SP subAcc = new SP();
			if (spin.existsKey("SUB_ACCOUNT_OID")) {
				subAcc.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
				subAcc.put("subAccOid", spin.getAsString("SUB_ACCOUNT_OID"));
				subAcc = ServiceExecuter.execute(subAcc);
			}

			// yasakda özel bir durum sözkonusu, yasak işlemi için bu kısım
			// çalışmayacak.
			if (!(spin.getAsString("MSG_TYPE").equals(KSPConstants.YASAK_ISLEMLERI)) && (spin.existsKey("SUB_ACCOUNT_OID"))) {
				/**
				 * Rehin işlemleri giriş çıkış hareketlerini oluşturacağız
				 * Bilinmeyen paylar için özel bir durum var, bilinmeyen paylar
				 * haricindeki durumlarda bulduğumuz bakiyeden çıkış yapıp,
				 * bulduğumuz bakiyeye giriş yapıyoruz bilinmeyen paylarda
				 * dışarıdan pl_list bilgisi gelebiliyor, bu durumda o pl_list e
				 * giriş yapıyoruz
				 */
				if ((subAcc.getAsString("subAccCode").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
						|| subAcc.getAsString("subAccCode").equals(KSPConstants.REHIN_VERILEN_KIYMETLER))) {

					boolean rtExist = false;
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
					tempSp.put("ACCOUNT_OID", spin.getAsString("ACC_OID"));

					if (spin.existsKey("OLD_ISIN_MIC_OID"))
						tempSp.put("ISIN_MIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));
					else
						tempSp.put("ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));

					tempSp.put("ADD_DEF_OID", spin.getAsString("OLD_ADD_DEF_CODE_OID"));
					tempSp.put("SUB_ACCOUNT_OID", spin.getAsString("SUB_ACCOUNT_OID"));
					tempSp.put("TYPE", "TM50");
					rtSp = ServiceExecuter.execute(tempSp);

					MkkLogger
							.log(MkkLevel.WARN,
									"TM50 Rehin kismi Hesap: " + spin.getAsString("ACC_OID") + " Isin: "
											+ (spin.existsKey("OLD_ISIN_MIC_OID") ? spin.getAsString("OLD_ISIN_MIC_OID")
													: spin.getAsString("ISIN_MIC_OID"))
											+ " Ektanim : " + spin.getAsString("OLD_ADD_DEF_CODE_OID") + " Althesap "
											+ spin.getAsString("SUB_ACCOUNT_OID") + " bakiyeler cekildi!");

					/**
					 * Eğer bilinmeyen paylardan pl_list_oid gelir ise
					 * (add_def_code_trans) bu durumda belirtilen rehin
					 * kaydından giriş çıkış işlemi gerçekleşecektir tüm rehin
					 * kayıtlarını tarayıp ilgili kaydı bulmaya çalışıyoruz,
					 * bulduğumuz kayıttan belirtilen miktar kadar çıkış
					 * yapıyoruz
					 */
					if (StringUtils.isNotEmpty(plListOid)) {

						for (int i = 0; i < rtSp.getSize("TABLE"); i++) {

							if (plListOid.equals(rtSp.getAsString("TABLE", i, "PL_LIST_OID"))) {

								rtExist = true;

								if (new BigDecimal(spin.getAsString("AMOUNT")).compareTo(new BigDecimal(rtSp.getAsString("TABLE", i, "AMOUNT"))) > 0)
									throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");

								tempSp = new SP();
								tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
								tempSp.put("PL_OID", rtSp.get("TABLE", i, "PL_LIST_OID"));
								tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
								tempSp.put("SENDER", KSPConstants.MKK_CODE);
								tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
								tempSp.put("ADD_DEF_OID", rtSp.get("TABLE", i, "ADD_DEF_OID"));
								tempSp.put("AMOUNT", spin.getAsString("AMOUNT"));
								tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);
								ServiceExecuter.execute(tempSp);

								tempSp = new SP();
								tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
								tempSp.put("PL_LIST_OID", plListOid);
								tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
								tempSp.put("SENDER", KSPConstants.MKK_CODE);
								if (spin.existsKey("NEW_ISIN_MIC_OID"))
									tempSp.put("ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
								else
									tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
								tempSp.put("ADD_DEF_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
								tempSp.put("AMOUNT", spin.getAsString("AMOUNT"));
								tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);
								ServiceExecuter.execute(tempSp);
							}
						}

					}
					else {
						totalAmount = BigDecimal.valueOf(0);

						if (spin.getAsString("MSG_TYPE").equals("BP")) {
							for (int k = 0; k < rtSp.getSize("TABLE"); k++) {
								totalAmount = totalAmount.add(new BigDecimal(rtSp.getAsString("TABLE", k, "AMOUNT")));
							}
							if (totalAmount.compareTo(new BigDecimal(spin.getAsString("AMOUNT"))) != 0)
								throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
						}

						totalAmount = new BigDecimal(spin.getAsString("AMOUNT"));
						usedAmount = BigDecimal.valueOf(0);

						for (int i = 0; i < rtSp.getSize("TABLE"); i++) {

							rtExist = true;

							if (totalAmount.compareTo(new BigDecimal(rtSp.getAsString("TABLE", i, "AMOUNT"))) > 0) {
								totalAmount = totalAmount.subtract(new BigDecimal(rtSp.getAsString("TABLE", i, "AMOUNT")));
								usedAmount = new BigDecimal(rtSp.getAsString("TABLE", i, "AMOUNT"));
							}
							else {
								usedAmount = totalAmount;
								totalAmount = BigDecimal.valueOf(0);
							}

							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
							tempSp.put("PL_OID", rtSp.get("TABLE", i, "PL_LIST_OID"));
							tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
							tempSp.put("SENDER", "");
							tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
							tempSp.put("ADD_DEF_OID", rtSp.get("TABLE", i, "ADD_DEF_OID"));
							tempSp.put("AMOUNT", usedAmount);
							tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);

							ServiceExecuter.execute(tempSp);

							tempSp = new SP();
							tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
							tempSp.put("PL_LIST_OID", rtSp.getAsString("TABLE", i, "PL_LIST_OID"));
							tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
							tempSp.put("SENDER", "");
							if (spin.existsKey("NEW_ISIN_MIC_OID"))
								tempSp.put("ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
							else
								tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
							tempSp.put("ADD_DEF_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
							tempSp.put("AMOUNT", usedAmount);
							tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);

							ServiceExecuter.execute(tempSp);

							if (totalAmount.compareTo(BigDecimal.valueOf(0)) <= 0)
								break;
						}

					}

					if (!rtExist)
						throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
				}
				/**
				 * Haciz işlemleri
				 */
				else if (subAcc.getAsString("subAccCode").equals(KSPConstants.HACZ)) {

					boolean hcExist = false;
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
					tempSp.put("MKK_HC_ACC_OID", spin.getAsString("ACC_OID"));
					if (spin.existsKey("OLD_ISIN_MIC_OID") && spin.getAsString("MSG_TYPE").equals("BP"))
						tempSp.put("ISIN_MIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));
					else
						tempSp.put("ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));
					tempSp.put("ADD_DEF_CODE_OID", spin.getAsString("OLD_ADD_DEF_CODE_OID"));
					distSp = ServiceExecuter.execute(tempSp);

					MkkLogger
							.log(MkkLevel.WARN,
									"TM50 Haciz kismi Hesap: " + spin.getAsString("ACC_OID") + " Isin: "
											+ (spin.existsKey("OLD_ISIN_MIC_OID") ? spin.getAsString("OLD_ISIN_MIC_OID")
													: spin.getAsString("ISIN_MIC_OID"))
											+ " Ektanim : " + spin.getAsString("OLD_ADD_DEF_CODE_OID") + " bakiyeler cekildi!");

					totalAmount = new BigDecimal(0);
					if (spin.getAsString("MSG_TYPE").equals("BP")) {
						for (int k = 0; k < distSp.getSize("TABLE"); k++) {
							totalAmount = totalAmount.add(new BigDecimal(distSp.getAsString("TABLE", k, "MKK_HC_AMOUNT")));
						}
						if (totalAmount.compareTo(new BigDecimal(spin.getAsString("AMOUNT"))) != 0)
							throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
					}

					totalAmount = new BigDecimal(spin.getAsString("AMOUNT"));

					for (int i = 0; i < distSp.getSize("TABLE"); i++) {

						hcExist = true;

						if (totalAmount.compareTo(new BigDecimal(distSp.getAsString("TABLE", i, "MKK_HC_AMOUNT"))) > 0) {
							totalAmount = totalAmount.subtract(new BigDecimal(distSp.getAsString("TABLE", i, "MKK_HC_AMOUNT")));
							usedAmount = new BigDecimal(distSp.getAsString("TABLE", i, "MKK_HC_AMOUNT"));
						}
						else {
							usedAmount = totalAmount;
							totalAmount = BigDecimal.valueOf(0);
						}

						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);
						tempSp.put("MKK_HC_LIST_OID", distSp.get("TABLE", i, "MKK_HC_LIST_OID"));
						tempSp.put("MKK_HC_ISIN_MIC_OID", distSp.get("TABLE", i, "MKK_HC_ISIN_MIC_OID"));
						tempSp.put("MKK_HC_ADD_DEF_CODE_OID", distSp.get("TABLE", i, "MKK_HC_ADD_DEF_OID"));
						tempSp.put("MKK_HC_REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);
						tempSp.put("MKK_HC_AMOUNT", usedAmount);
						if (!exitInstructionOid.equals(""))
							tempSp.put("MKK_INST_OID", exitInstructionOid);
						ServiceExecuter.execute(tempSp);

						tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION);
						tempSp.put("MKK_HC_LIST_OID", distSp.get("TABLE", i, "MKK_HC_LIST_OID"));
						tempSp.put("MKK_HC_AMOUNT", usedAmount);

						if (spin.existsKey("NEW_ISIN_MIC_OID"))
							tempSp.put("MKK_HC_ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
						else
							tempSp.put("MKK_HC_ISIN_MIC_OID", distSp.get("TABLE", i, "MKK_HC_ISIN_MIC_OID"));

						if (spin.existsKey("OLD_ISIN_MIC_OID") && spin.getAsString("MSG_TYPE").equals("BP"))
							tempSp.put("MKK_HC_OLD_ISIN_MIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));

						tempSp.put("MKK_HC_ADD_DEF_CODE_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
						tempSp.put("MKK_HC_OLD_ADD_DEF_CODE_OID", spin.getAsString("OLD_ADD_DEF_CODE_OID"));
						tempSp.put("MKK_HC_REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);
						tempSp.put("TYPE", "BALANCE UPDATE ETMEK");
						if (!entryInstructionOid.equals(""))
							tempSp.put("MKK_INST_OID", entryInstructionOid);
						ServiceExecuter.execute(tempSp);

						if (totalAmount.compareTo(BigDecimal.valueOf(0)) <= 0)
							break;
					}

					if (!hcExist)
						throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
				}
			}

			if (!exitInstructionOid.equals(""))
				returnSP.put("MKK_EXIT_INST_OID", exitInstructionOid);
			if (!entryInstructionOid.equals(""))
				returnSP.put("MKK_ENTRY_INST_OID", entryInstructionOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return returnSP;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50_INSTANT)
	public SP makeInstructionForInstant(SP spin) throws KSPException {
		SP returnSP = null;
		try {
			SP tempSp = null;
			String messageOid = spin.getAsString("MESSAGE_OID");
			String oldInstCode = spin.existsKey("MKK_TM50_OLD_INST_CODE") ? spin.getAsString("MKK_TM50_OLD_INST_CODE") : KSPConstants.ELUS_KIYMET_BAKIYESININ_CIKIS_TALIMATI;
			String newInstCode = spin.existsKey("MKK_TM50_INST_CODE") ? spin.getAsString("MKK_TM50_INST_CODE") : KSPConstants.ELUS_KIYMET_BAKIYESININ_GIRIS_TALIMATI;
			String serbestSubAccOid = UsufructUtil.call_GET_SUBACCOUNT_SERVICE_BY_CODE(KSPConstants.SERBEST).getAsString("subAccOid");
			String subAccountOid = spin.existsKey("SUB_ACCOUNT_OID") ? spin.getAsString("SUB_ACCOUNT_OID") : serbestSubAccOid;

			String accOid = spin.getAsString("ACC_OID");
			String memberOid = spin.getAsString("MBR_OID");
			String isinMicOid = spin.getAsString("ISIN_MIC_OID");
			BigDecimal amount = spin.get("AMOUNT").toBigDecimal();
			String oldAddDefOid = spin.getAsString("OLD_ADD_DEF_CODE_OID");
			String newAddDefOid = spin.getAsString("NEW_ADD_DEF_CODE_OID");

			String oldInstCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(oldInstCode).getAsString("MKK_INST_CODE_OID");
			String newInstCodeOid = UsufructUtil.call_FIND_INSTRUCTION_CODE_OID_FROM_CODE(newInstCode).getAsString("MKK_INST_CODE_OID");

			// For exit
			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put("MKK_INST_ID", Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID")).toString());
			instructionSP.put("MKK_INST_SEQ_NO", BigDecimal.ONE);
			instructionSP.put("MKK_INST_CODE_OID", oldInstCodeOid);
			instructionSP.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			instructionSP.put("MKK_INST_ADD_DEF_CODE_OID", oldAddDefOid);
			instructionSP.put("MKK_INST_STATUS", KSPConstants.GERCEKLESTI);
			instructionSP.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
			instructionSP.put("MKK_INST_AMOUNT", amount);
			instructionSP.put("MKK_INST_REMAINDER", amount);
			instructionSP.put("MKK_INST_START_DATE", new MKKDateTime(true).toDateString());
			instructionSP.put("MKK_INST_START_TIME", new MKKDateTime(false).toTimeString());
			instructionSP.put("MKK_INST_END_DATE", new MKKDateTime(true).toDateString());
			instructionSP.put("MKK_INST_END_TIME", new MKKDateTime(23, 59, 0, 0).toTimeString());
			instructionSP.put("MKK_INST_PIECED", KSPConstants.HAYIR);
			instructionSP.put("MKK_INST_PRIORITY", new BigDecimal(50));
			instructionSP.put("MKK_INST_FROM_MEMBER_OID", memberOid);
			instructionSP.put("MKK_INST_TO_MEMBER_OID", memberOid);
			instructionSP.put("MKK_INST_FROM_ACC_OID", accOid);
			instructionSP.put("MKK_INST_TO_ACC_OID", "");
			instructionSP.put("MKK_INST_ISINMIC_OID", isinMicOid);
			instructionSP.put("MKK_INST_FROM_SUB_OID", subAccountOid);
			instructionSP.put("MKK_INST_TO_SUB_OID", serbestSubAccOid);
			instructionSP.put("MKK_INST_CSD_PRIORITY", "1");
			instructionSP.put("MKK_INST_MSG_SEQ_NO", "1");
			instructionSP.put("MKK_INST_MSG_ID_OID", messageOid);
			returnSP = ServiceExecuter.execute(instructionSP);

			String exitInstructionOid = returnSP.getAsStringNotFound("MKK_INST_OID");
			
			// For entry with same INST_ID
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
			instructionSP.put("MKK_INST_SEQ_NO", new BigDecimal(2));
			instructionSP.put("MKK_INST_CODE_OID", newInstCodeOid);
			instructionSP.put("MKK_INST_ADD_DEF_CODE_OID", newAddDefOid);
			instructionSP.put("MKK_INST_FROM_ACC_OID", "");
			instructionSP.put("MKK_INST_TO_ACC_OID", accOid);
			instructionSP.put("MKK_INST_FROM_SUB_OID", serbestSubAccOid);
			instructionSP.put("MKK_INST_TO_SUB_OID", subAccountOid);
			returnSP = ServiceExecuter.execute(instructionSP);

			String entryInstructionOid = returnSP.getAsStringNotFound("MKK_INST_OID");

			// Add multiple BalanceLog
			SP multipleBalanceLogSP = new SP();
			multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
			
			// Decrease for oldAddDefOid
			SP balanceSP = updateBalance(entryInstructionOid, accOid, memberOid, subAccountOid, oldAddDefOid, isinMicOid, amount, oldInstCodeOid, false);
			multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, 0, KSPConstants.BALANCE_LOG_SP_KEY, balanceSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
			
			// Increase for newAddDefOid
			balanceSP = updateBalance(entryInstructionOid, accOid, memberOid, subAccountOid, newAddDefOid, isinMicOid, amount, newInstCodeOid, true);
			multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, 1, KSPConstants.BALANCE_LOG_SP_KEY, balanceSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

			// yasakda özel bir durum sözkonusu, yasak işlemi için bu kısım çalışmayacak.
			if (!(spin.getAsString("MSG_TYPE").equals(KSPConstants.YASAK_ISLEMLERI)) && (spin.existsKey("SUB_ACCOUNT_OID"))) {
				SP distSp = null;
				SP rtSp = null;
				String reason = spin.getAsStringNotFound("MKK_TM50_REASON");
				String plListOid = spin.getAsStringNotFound("PL_LIST_OID");
				BigDecimal totalAmount;
				BigDecimal usedAmount;

				SP subAcc = new SP();
				if (spin.existsKey("SUB_ACCOUNT_OID")) {
					subAcc.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
					subAcc.put("subAccOid", spin.getAsString("SUB_ACCOUNT_OID"));
					subAcc = ServiceExecuter.execute(subAcc);
				}

				/**
				 * Rehin işlemleri giriş çıkış hareketlerini oluşturacağız Bilinmeyen paylar için özel bir durum var, bilinmeyen paylar haricindeki durumlarda
				 * bulduğumuz bakiyeden çıkış yapıp, bulduğumuz bakiyeye giriş yapıyoruz bilinmeyen paylarda dışarıdan pl_list bilgisi gelebiliyor, bu durumda o
				 * pl_list e giriş yapıyoruz
				 */
				if ((subAcc.getAsString("subAccCode").equals(KSPConstants.REHIN_ALINAN_KIYMETLER)
				        || subAcc.getAsString("subAccCode").equals(KSPConstants.REHIN_VERILEN_KIYMETLER))) {

					boolean rtExist = false;
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST);
					tempSp.put("ACCOUNT_OID", spin.getAsString("ACC_OID"));

					if (spin.existsKey("OLD_ISIN_MIC_OID"))
						tempSp.put("ISIN_MIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));
					else
						tempSp.put("ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));

					tempSp.put("ADD_DEF_OID", oldAddDefOid);
					tempSp.put("SUB_ACCOUNT_OID", spin.getAsString("SUB_ACCOUNT_OID"));
					tempSp.put("TYPE", "TM50");
					rtSp = ServiceExecuter.execute(tempSp);

					MkkLogger
					        .log(MkkLevel.WARN,
					                "TM50 Rehin kismi Hesap: " + spin.getAsString("ACC_OID") + " Isin: "
					                        + (spin.existsKey("OLD_ISIN_MIC_OID") ? spin.getAsString("OLD_ISIN_MIC_OID")
					                                : spin.getAsString("ISIN_MIC_OID"))
					                        + " Ektanim : " + oldAddDefOid + " Althesap "
					                        + spin.getAsString("SUB_ACCOUNT_OID") + " bakiyeler cekildi!");

					/**
					 * Eğer bilinmeyen paylardan pl_list_oid gelir ise (add_def_code_trans) bu durumda belirtilen rehin kaydından giriş çıkış işlemi gerçekleşecektir tüm
					 * rehin kayıtlarını tarayıp ilgili kaydı bulmaya çalışıyoruz, bulduğumuz kayıttan belirtilen miktar kadar çıkış yapıyoruz
					 */
					if (StringUtils.isNotEmpty(plListOid)) {
						
						for (int i = 0; i < rtSp.getSize("TABLE"); i++) {

							if (plListOid.equals(rtSp.getAsString("TABLE", i, "PL_LIST_OID"))) {

								rtExist = true;

								if (spin.get("AMOUNT").toBigDecimal().compareTo(rtSp.get("TABLE", i, "AMOUNT").toBigDecimal()) > 0)
									throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");

								tempSp.clear();
								tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
								tempSp.put("PL_OID", rtSp.get("TABLE", i, "PL_LIST_OID"));
								tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
								tempSp.put("SENDER", KSPConstants.MKK_CODE);
								tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
								tempSp.put("ADD_DEF_OID", rtSp.get("TABLE", i, "ADD_DEF_OID"));
								tempSp.put("AMOUNT", spin.getAsString("AMOUNT"));
								tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);
								tempSp.put("HCZKO_INST_OID", entryInstructionOid);
								ServiceExecuter.execute(tempSp);

								tempSp.clear();
								tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
								tempSp.put("PL_LIST_OID", plListOid);
								tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
								tempSp.put("SENDER", KSPConstants.MKK_CODE);
								if (spin.existsKey("NEW_ISIN_MIC_OID"))
									tempSp.put("ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
								else
									tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
								
								tempSp.put("ADD_DEF_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
								tempSp.put("AMOUNT", spin.getAsString("AMOUNT"));
								tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);
								tempSp.put("HCKAL_INST_OID", entryInstructionOid);
								
								ServiceExecuter.execute(tempSp);
							}
						}

					}
					else {
						totalAmount = BigDecimal.valueOf(0);

						if (spin.getAsString("MSG_TYPE").equals("BP")) {
							for (int k = 0; k < rtSp.getSize("TABLE"); k++) {
								totalAmount = totalAmount.add(rtSp.get("TABLE", k, "AMOUNT").toBigDecimal());
							}
							if (totalAmount.compareTo(spin.get("AMOUNT").toBigDecimal()) != 0)
								throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
						}

						totalAmount = spin.get("AMOUNT").toBigDecimal();
						for (int i = 0; i < rtSp.getSize("TABLE"); i++) {

							rtExist = true;

							if (totalAmount.compareTo(rtSp.get("TABLE", i, "AMOUNT").toBigDecimal()) > 0) {
								totalAmount = totalAmount.subtract(rtSp.get("TABLE", i, "AMOUNT").toBigDecimal());
								usedAmount  = rtSp.get("TABLE", i, "AMOUNT").toBigDecimal();
							}
							else {
								usedAmount = totalAmount;
								totalAmount = BigDecimal.valueOf(0);
							}

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_EXIT_ENTRY_WITH_PLOID);
							tempSp.put("PL_OID", rtSp.get("TABLE", i, "PL_LIST_OID"));
							tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
							tempSp.put("SENDER", "");
							tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
							tempSp.put("ADD_DEF_OID", rtSp.get("TABLE", i, "ADD_DEF_OID"));
							tempSp.put("AMOUNT", usedAmount);
							tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);

							ServiceExecuter.execute(tempSp);

							tempSp.clear();
							tempSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
							tempSp.put("PL_LIST_OID", rtSp.getAsString("TABLE", i, "PL_LIST_OID"));
							tempSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
							tempSp.put("SENDER", "");
							if (spin.existsKey("NEW_ISIN_MIC_OID"))
								tempSp.put("ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
							else
								tempSp.put("ISIN_MIC_OID", rtSp.get("TABLE", i, "ISIN_MIC"));
							tempSp.put("ADD_DEF_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
							tempSp.put("AMOUNT", usedAmount);
							tempSp.put("REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);

							ServiceExecuter.execute(tempSp);

							if (totalAmount.compareTo(BigDecimal.valueOf(0)) <= 0)
								break;
						}

					}

					if (!rtExist)
						throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
				}
				/**
				 * Haciz işlemleri
				 */
				else if (subAcc.getAsString("subAccCode").equals(KSPConstants.HACZ)) {
					List<String> distListOidList = new ArrayList<>();
					boolean hcExist = false;
					String tempIsinMicOid = "";
					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_HC_FIND_ACC_RELATED_DISTRESS);
					tempSp.put("MKK_HC_ACC_OID", spin.getAsString("ACC_OID"));
					if (spin.existsKey("OLD_ISIN_MIC_OID") && spin.getAsString("MSG_TYPE").equals("BP"))
						tempIsinMicOid = spin.getAsString("OLD_ISIN_MIC_OID");
					else
						tempIsinMicOid = spin.getAsString("ISIN_MIC_OID");
					
					tempSp.put("ISIN_MIC_OID", tempIsinMicOid);
					tempSp.put("ADD_DEF_CODE_OID", oldAddDefOid);
					distSp = ServiceExecuter.execute(tempSp);

					MkkLogger
					        .log(MkkLevel.WARN,
					                "TM50 Haciz kismi Hesap: " + spin.getAsString("ACC_OID") + " Isin: "
					                        + (spin.existsKey("OLD_ISIN_MIC_OID") ? spin.getAsString("OLD_ISIN_MIC_OID")
					                                : spin.getAsString("ISIN_MIC_OID"))
					                        + " Ektanim : " + oldAddDefOid + " bakiyeler cekildi!");

					totalAmount = new BigDecimal(0);
					if (spin.getAsString("MSG_TYPE").equals("BP")) {
						for (int k = 0; k < distSp.getSize("TABLE"); k++) {
							totalAmount = totalAmount.add(new BigDecimal(distSp.getAsString("TABLE", k, "MKK_HC_AMOUNT")));
						}
						if (totalAmount.compareTo(new BigDecimal(spin.getAsString("AMOUNT"))) != 0)
							throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
					}

					totalAmount = new BigDecimal(spin.getAsString("AMOUNT"));

					for (int i = 0; i < distSp.getSize("TABLE"); i++) {

						hcExist = true;
						distListOidList.add(distSp.getAsString("TABLE", i, "MKK_HC_LIST_OID"));

						if (totalAmount.compareTo(distSp.get("TABLE", i, "MKK_HC_AMOUNT").toBigDecimal()) > 0) {
							totalAmount = totalAmount.subtract(distSp.get("TABLE", i, "MKK_HC_AMOUNT").toBigDecimal());
							usedAmount = distSp.get("TABLE", i, "MKK_HC_AMOUNT").toBigDecimal();
						}
						else {
							usedAmount = totalAmount;
							totalAmount = BigDecimal.valueOf(0);
						}

						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.MKK_HC_EXIT_HC_TRANSACTION);
						tempSp.put("MKK_HC_LIST_OID", distSp.get("TABLE", i, "MKK_HC_LIST_OID"));
						tempSp.put("MKK_HC_ISIN_MIC_OID", distSp.get("TABLE", i, "MKK_HC_ISIN_MIC_OID"));
						tempSp.put("MKK_HC_ADD_DEF_CODE_OID", distSp.get("TABLE", i, "MKK_HC_ADD_DEF_OID"));
						tempSp.put("MKK_HC_REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Çıkış" : reason);
						tempSp.put("MKK_HC_AMOUNT", usedAmount);
						if (!exitInstructionOid.equals(""))
							tempSp.put("MKK_INST_OID", exitInstructionOid);
						ServiceExecuter.execute(tempSp);

						tempSp.clear();
						tempSp.setServiceName(MksServiceEnum.MKK_HC_INSERT_HC_TRANSACTION);
						tempSp.put("MKK_HC_LIST_OID", distSp.get("TABLE", i, "MKK_HC_LIST_OID"));
						tempSp.put("MKK_HC_AMOUNT", usedAmount);

						if (spin.existsKey("NEW_ISIN_MIC_OID"))
							tempSp.put("MKK_HC_ISIN_MIC_OID", spin.getAsString("NEW_ISIN_MIC_OID"));
						else
							tempSp.put("MKK_HC_ISIN_MIC_OID", distSp.get("TABLE", i, "MKK_HC_ISIN_MIC_OID"));

						if (spin.existsKey("OLD_ISIN_MIC_OID") && spin.getAsString("MSG_TYPE").equals("BP"))
							tempSp.put("MKK_HC_OLD_ISIN_MIC_OID", spin.getAsString("OLD_ISIN_MIC_OID"));

						tempSp.put("MKK_HC_ADD_DEF_CODE_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
						tempSp.put("MKK_HC_OLD_ADD_DEF_CODE_OID", oldAddDefOid);
						tempSp.put("MKK_HC_REASON", StringUtils.isEmpty(reason) ? "Kıymet Dönüşümü Giriş" : reason);
						tempSp.put("TYPE", "BALANCE UPDATE ETMEK");
						if (!entryInstructionOid.equals(""))
							tempSp.put("MKK_INST_OID", entryInstructionOid);
						ServiceExecuter.execute(tempSp);

						if (totalAmount.compareTo(BigDecimal.valueOf(0)) <= 0)
							break;
					}

					if (!distListOidList.isEmpty())
						updateElusEntryRecordByDistTransaction(distListOidList, tempIsinMicOid, entryInstructionOid);

					if (!hcExist)
						throw new KSPException(ErrorConstants.B064_errorCode, "Bakiye büyük");
				}
			}

			// Execute multiple elus balance operations 
			ServiceExecuter.execute(multipleBalanceLogSP);
			
			SP processStockSP = new SP();
			processStockSP.put(PARAM_KEY_ISIN, SecuritiesUtil.getIsinByIsinMicOid(isinMicOid).getIsin());
			String secClassCode = SecuritiesUtil.getSecClass(processStockSP).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			
			if(secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_EUS)) {				
				processStockSP.clear();
				processStockSP.setServiceName(MksServiceEnum.ELUS_UPDATE_BRANCH_STOCK_FOR_ADD_DEF_CODE_TRANSFORM);
				processStockSP.put("ISIN_MIC_OID", spin.getAsString("ISIN_MIC_OID"));
				processStockSP.put("OLD_ADD_DEF_CODE_OID", oldAddDefOid);
				processStockSP.put("NEW_ADD_DEF_CODE_OID", spin.getAsString("NEW_ADD_DEF_CODE_OID"));
				processStockSP.put("AMOUNT", spin.getAsString("AMOUNT"));
				ServiceExecuter.execute(processStockSP);
			}

			if (!exitInstructionOid.equals(""))
				returnSP.put("MKK_EXIT_INST_OID", exitInstructionOid);
			if (!entryInstructionOid.equals(""))
				returnSP.put("MKK_ENTRY_INST_OID", entryInstructionOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return returnSP;
	}

	private static SP updateBalance(String instOid, String accOid, String memberOid, String subAccOid, String addDefOid,
	        String isinMicOid, BigDecimal balance, String instCodeOid, boolean isIncrease) throws KSPException {
		SP updateBalanceSp = new SP();
		updateBalanceSp.put("MKK_INST_OID", instOid);
		updateBalanceSp.put("MKK_INST_ACC_OID", accOid);
		updateBalanceSp.put("MKK_INST_SUB_ACC_OID", subAccOid);
		updateBalanceSp.put("MKK_INST_ADD_DEF_CODE_OID", addDefOid);
		updateBalanceSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
		updateBalanceSp.put("MKK_INST_BALANCE", balance);
		updateBalanceSp.put("MKK_INST_CODE_OID", instCodeOid);
		updateBalanceSp.put("MKK_INST_MBR_ID_OID", memberOid);

		if (isIncrease) {
			updateBalanceSp.put("MKK_INST_DATE", new MKKDateTime(true).toDateString());
			updateBalanceSp.put("MKK_INST_FROM_ACC_OID", accOid);
			updateBalanceSp.put("MKK_INST_INCREASE", true);
		}
		else
			updateBalanceSp.put("MKK_INST_DECREASE", true);

		updateBalanceSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
		return ServiceExecuter.execute(updateBalanceSp);
	}

	@SuppressWarnings("unchecked")
	private static void updateElusEntryRecordByDistTransaction(List<String> distListOidList, String isinMicOid, String newInstOid) throws KSPException {
		try {
			// Update only ELUS Isin (MIC = ELUS)
			if (!isElusIsin(isinMicOid) || StringUtils.isBlank(newInstOid))
				return;

			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select disTrans.instOid from DistressTransactions disTrans, DistressList distList");
			queryBuilder.append(" where distList.objid  = disTrans.distListOid");
			queryBuilder.append("   and disTrans.opStat = :opStat");
			queryBuilder.append("   and disTrans.opType = :opType");
			queryBuilder.append("   and disTrans.instOid is not null");
			queryBuilder.append("   and distList.objid  in (:distListOidList)");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameterList("distListOidList", distListOidList);
			query.setParameter("opStat", KSPConstants.OP_STAT_ONAY);
			query.setParameter("opType", KSPConstants.GIRIS);

			// Entry update service
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			serviceSP.put(PARAM_KEY_NEW_INST_OID, newInstOid);
			serviceSP.put(PARAM_KEY_TYPE        , KSPConstants.INST_CODE_TYPE_REALIZE);

			List<String> hczkoInstOidList = query.list();
			if (hczkoInstOidList != null && !hczkoInstOidList.isEmpty()) {
				for (String hczkoInstOid : hczkoInstOidList) {
					serviceSP.put(PARAM_KEY_INST_OID, hczkoInstOid);
					ServiceExecuter.execute(serviceSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static boolean isElusIsin(String isinMicOid) throws KSPException {
		SP isinSp = new SP();
		isinSp.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		String micCode = ServiceExecuter.execute(isinSp).getAsStringNotFound(PARAM_KEY_MIC);

		return micCode.equals(KSPConstants.MICS_ELUS);
	}
}