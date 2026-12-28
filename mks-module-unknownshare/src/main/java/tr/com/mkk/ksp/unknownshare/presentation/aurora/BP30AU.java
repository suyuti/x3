package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_FEE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REG_NO_OID;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.unknownshare.BP30;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP30AU extends AuroraScreenUI {
	public static final String ADD_DEF_1 = "KH";
	public static final String ADD_DEF_2 = "KN";

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_SHOW_RT_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP30_SHOW_RT_DETAIL)
	public static CSBag showRTDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String rcvMbrOid = null;
			String rcvSubAccOid = null;
			String plRcvAccOid = null;
			String sdrMbrOid = null;
			String sdrAccOid = null;
			String sdrSubAccOid = null;
			String contractNo = null;
			String reason = null;

			SP tempSp = new SP()
			        .setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
			        .put("PL_LIST_OID", inBag.get("PL_LIST_OID").toString());
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				reason = tempSp.getAsString("REASON");
				contractNo = tempSp.getAsString("CONTRACT_NO");
				sdrMbrOid = tempSp.getAsString("SENDER_MEMBER");
				sdrAccOid = tempSp.getAsString("SENDER_ACCOUNT");
				sdrSubAccOid = tempSp.getAsString("SENDER_SUBACCOUNT");
				rcvMbrOid = tempSp.getAsString("RCV_MEMBER");
				rcvSubAccOid = tempSp.getAsString("RCV_SUBACCOUNT");
				plRcvAccOid = tempSp.getAsString("PL_RCV_ACCOUNT");

				outBag.put("CONTRACT_NO", contractNo);
				outBag.put("REASON", reason);
				outBag.put("RCV_MEMBER", UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString("MBR_ID"));
				outBag.put("RCV_MEMBER_DETAY", UnknownShareUtil.getMemberByOid(rcvMbrOid).getAsString("MBR_TITLE"));
				outBag.put("RCV_ACCOUNT", UnknownShareUtil.getAccountByOid(plRcvAccOid).getAsString("ACC_NO"));
				outBag.put("SAKLAMACI_ALT_HESAP", UnknownShareUtil.getSubAccountFromOid(rcvSubAccOid).getAsString("subAccCode"));
				outBag.put("SENDER_MEMBER", UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString("MBR_ID"));
				outBag.put("SENDER_MEMBER_DETAY", UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString("MBR_TITLE"));
				outBag.put("SENDER_ACCOUNT", UnknownShareUtil.getAccountByOid(sdrAccOid).getAsString("ACC_NO"));
				outBag.put("SENDER_SUBACCOUNT", UnknownShareUtil.getSubAccountFromOid(sdrSubAccOid).getAsString("subAccCode"));
			}

			else
				ExceptionHandler.throwCSException("Detayı Görülmek İstenen Kayıt Sistemde Bulunamadı.");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_GET_INDEPTED_INV_DETAIL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP30_GET_INDEPTED_INV_DETAIL)
	public static CSBag getIndeptedInvestorDetail(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String csdAccIdOid = inBag.get("SENDER_ACCOUNT").toString();

			SP investorInfoSP = new SP();
			investorInfoSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID);
			investorInfoSP.put("ACC_OID", csdAccIdOid);
			investorInfoSP = ServiceExecuter.execute(investorInfoSP);

			for (int i = 0; i < investorInfoSP.getSize("LIST"); i++) {
				outBag.put("INV_LIST", i, "OBJID", investorInfoSP.getAsString("LIST", i, "INV_OID"));
				outBag.put("INV_LIST", i, "NAME", investorInfoSP.getAsString("LIST", i, "FIRST_NAME"));
				outBag.put("INV_LIST", i, "SURNAME", investorInfoSP.getAsString("LIST", i, "LAST_NAME"));
				outBag.put("INV_LIST", i, "TITLE", investorInfoSP.getAsString("LIST", i, "TITLE"));
				outBag.put("INV_LIST", i, "REGISTRY_NO", investorInfoSP.getAsString("LIST", i, "REG_NO"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_CHECK_TABLE_SELECTED, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP30_CHECK_TABLE_SELECTED)
	public static CSBag checkTableSelected(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean selected = false;
			int count = 0;
			for (int i = 0; i < inBag.getSize("INV_LIST"); i++) {
				if (inBag.get("INV_LIST", i, "SELECT").toString().equals("1")) {
					selected = true;
					count++;
				}
			}
			outBag.put("SELECTED", selected);
			outBag.put("COUNT", count > 1 ? true : false);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_GET_BALANCE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP30_GET_BALANCE)
	public static CSBag getBalance(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			String subAcc = "";
			String regNo = inBag.get("REG_NO").toString();
			String accountOid = UnknownShareUtil.getAccountById(inBag.get("MBR_ID").toString(), inBag.get("ACC_NO").toString()).getAsString("ACC_OID");

			StringBuilder sb = new StringBuilder();
			sb.append("   select b from Balance b                                                                                                                                    ");
			sb.append("    where b.isLast = 'E'                                                                                                                                      ");
			sb.append("      and b.accountOid = :accOid                                                                                                                              ");
			sb.append("      and b.isinMicOid not in ( select esf.isinMicOid from ExemptSecTransfer esf, IsinsMic im where esf.isinMicOid = im.objid and esf.opStat in ('ON', 'OK') ");
			sb.append("                                                                                                 and trunc(esf.endDate) >= trunc(sysdate))                    ");
			sb.append("      and b.isinMicOid not in (select im.objid from IsinsMic im where groupCode = 'I')                                                                        ");
			sb.append("      and b.addDefCodeOid in (select sad.objid  from SecAdditionalDef sad where sad.addDefCode in ('KH','KN'))                                                ");
			sb.append("      and b.balance > 0                                                                                                                                       ");
			sb.append(" order by b.isinMicOid, b.addDefCodeOid asc                                                                                                                   ");

			Query<Balance> query = session.createQuery(sb.toString());
			query.setParameter("accOid", accountOid);

			List<Balance> balanceList = query.list();

			int index = 0;
			String addDef = "";
			
			for (Balance balance : balanceList) {
				subAcc = UnknownShareUtil.getSubAccountFromOid(balance.getSubAccountOid()).getAsString("subAccCode");
				addDef = UnknownShareUtil.getAddDefCodeFromAddDefOid(balance.getAddDefCodeOid());

				if (subAcc.equals(KSPConstants.SERBEST) || subAcc.equals(KSPConstants.YATIRIMCI_BLOKAJ) || subAcc.equals(KSPConstants.HAPIS_HESABI)) {

					outBag.put("TABLE", index, "MBR_ID", inBag.get("MBR_ID").toString());
					outBag.put("TABLE", index, "ACC_NO", inBag.get("ACC_NO").toString());
					outBag.put("TABLE", index, "REG_NO", regNo);
					outBag.put("TABLE", index, "MIC", UnknownShareUtil.getMicFromIsinMicOid(balance.getIsinMicOid()));
					outBag.put("TABLE", index, "ISIN", UnknownShareUtil.getIsinFromIsinMicOid(balance.getIsinMicOid()));
					outBag.put("TABLE", index, "ADD_DEF", addDef);
					outBag.put("TABLE", index, "BALANCE", balance.getBalance().toString());
					outBag.put("TABLE", index, "UNIT", "H");
					outBag.put("TABLE", index, "SUB_ACC_NO", subAcc);
					index++;
				}
				else if (KSPConstants.REHIN_VERILEN_KIYMETLER.equals(subAcc) || KSPConstants.REHIN_ALINAN_KIYMETLER.equals(subAcc)) {
					SP resultSP = new SP()
					        .setServiceName(MksServiceEnum.MKK_RT_FIND_ACCOUNT_RELATED_PL_LIST)
					        .put("ACCOUNT_OID", UnknownShareUtil.getAccountById(inBag.get("MBR_ID").toString(), inBag.get("ACC_NO").toString()).getAsString("ACC_OID"))
					        .put("TYPE", "TM50")
					        .put("ISIN_MIC_OID", balance.getIsinMicOid())
					        .put("ADD_DEF_OID", balance.getAddDefCodeOid())
					        .put("SUB_ACCOUNT_OID", balance.getSubAccountOid());
					resultSP = ServiceExecuter.execute(resultSP);
					for (int k = 0; k < resultSP.getSize("TABLE"); k++) {
						if (new BigDecimal(resultSP.getAsString("TABLE", k, "PL_BALANCE")).compareTo(new BigDecimal("0")) > 0) {
							SP tempSp = new SP()
							        .setServiceName(MksServiceEnum.MKK_RT_FIND_LIST_INFORMATION_BY_OID)
							        .put("PL_LIST_OID", resultSP.getAsString("TABLE", k, "PL_LIST_OID"));
							tempSp = ServiceExecuter.execute(tempSp);
							String senderMbr = "";
							if (!tempSp.isEmpty()) {
								String sdrMbrOid = tempSp.getAsString("SENDER_MEMBER");
								senderMbr = UnknownShareUtil.getMemberByOid(sdrMbrOid).getAsString("MBR_ID");
								outBag.put("SENDER_MEMBER", senderMbr);
							}
							SP memberSP = UnknownShareUtil.getMemberById(senderMbr, KSPConstants.SENDER);
							String mbrClassCode = memberSP.getAsString("MBR_CLASS_CODE");
							if (!(StringUtils.equals(subAcc, KSPConstants.REHIN_ALINAN_KIYMETLER)
							        && StringUtils.equals(mbrClassCode, KSPConstants.mbrClass_Ihrac))) {
								outBag.put("TABLE", index, "MBR_ID", inBag.get("MBR_ID").toString());
								outBag.put("TABLE", index, "ACC_NO", inBag.get("ACC_NO").toString());
								outBag.put("TABLE", index, "REG_NO", regNo);
								outBag.put("TABLE", index, "MIC", UnknownShareUtil.getMicFromIsinMicOid(resultSP.getAsString("TABLE", k, "ISIN_MIC")));
								outBag.put("TABLE", index, "ISIN", UnknownShareUtil.getIsinFromIsinMicOid(resultSP.getAsString("TABLE", k, "ISIN_MIC")));
								outBag.put("TABLE", index, "ADD_DEF", addDef);
								outBag.put("TABLE", index, "BALANCE", resultSP.getAsString("TABLE", k, "PL_BALANCE"));
								outBag.put("TABLE", index, "UNIT", "H");
								outBag.put("TABLE", index, "SUB_ACC_NO", subAcc);
								outBag.put("TABLE", index, "PL_LIST_OID", resultSP.getAsString("TABLE", k, "PL_LIST_OID"));
								outBag.put("TABLE", index, "RT_STATUS", "1");
								outBag.put("TABLE", index, "SENDER_ACCOUNT", resultSP.getAsString("TABLE", k, "SENDER_ACCOUNT"));
								index++;

							}
						}
					}
				}
			}
			outBag.put("REG_NO", regNo);

			if ((balanceList.isEmpty()))
				ExceptionHandler.throwCSException("Seçilen Hesap ve Alt hesap için bakiye bilgisi bulunamadı...");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Dönüşüm bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		boolean isErrorMessage = false;
		int typeCount = inBag.getSize("ITABLE");
		boolean selected = false;
		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();

		try {
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
					selected = true;

					if (inBag.get("ITABLE", i, "AMOUNT").toBigDecimal().compareTo(BigDecimal.ZERO) <= 0)
						ExceptionHandler.throwCSException("Seçilen kayıtların Kurul Kayıt Ücreti ve 1 Yıllık Dönüşüm T. alanlarının hesaplanması gerekmektedir. Ekle işlevini gerçekleştirmeden önce Hesapla işlevini gerçekleştiriniz. ");
				}
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_BP30_NEW_SEC_TRANSF_REQUEST,
			        CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString()));

			String debitConstr = inBag.get("DEBIT_CONSTR").toString();
			spin.put("DEBIT_CONSTR", debitConstr);

			String salesForm = inBag.existsBagKey("SALES_FORM") ? inBag.get("SALES_FORM").toString() : "0";
			spin.put("SALES_FORM", salesForm.equals("1") ? "Y" : Strings.EMPTY);

			int count = 0;
			for (int i = 0; i < inBag.getSize("INV_LIST"); i++) {
				if (inBag.get("INV_LIST", i, "SELECT").toString().equals("1")) {
					spin.put("RHNA_INV_OID", inBag.get("INV_LIST", i, "OBJID").toString());
					count++;
					if (count > 1)
						ExceptionHandler.throwCSException("Birden fazla borçlu sicil bilgisi girilemez.");
				}
			}
			int orderIndex = 1;
			for (int i = 0; i < typeCount; i++) {
				if (inBag.get("ITABLE", i, "SELECT").toString().equals("1")) {
					spin.put("MBR_ID", inBag.get("ITABLE", i, "MBR_ID").toString());
					spin.put("ACC_NO", inBag.get("ITABLE", i, "ACC_NO").toString());
					spin.put("REG_NO", inBag.get("ITABLE", i, "REG_NO").toString());
					spin.put("SUB_ACC_NO", inBag.get("ITABLE", i, "SUB_ACC_NO").toString());
					spin.put("MIC", inBag.get("ITABLE", i, "MIC").toString());
					spin.put("ISIN", inBag.get("ITABLE", i, "ISIN").toString());
					spin.put("ADD_DEF", inBag.get("ITABLE", i, "ADD_DEF").toString());
					spin.put("AMOUNT", inBag.get("ITABLE", i, "AMOUNT").toString());

					if ((KSPConstants.REHIN_VERILEN_KIYMETLER.equals(inBag.get("ITABLE", i, "SUB_ACC_NO").toString()) ||
					        KSPConstants.REHIN_ALINAN_KIYMETLER.equals(inBag.get("ITABLE", i, "SUB_ACC_NO").toString())))
						spin.put("PL_LIST_OID", inBag.get("ITABLE", i, "PL_LIST_OID").toString());

					spin.put("RTABLE_SIZE", inBag.getSize("RTABLE"));

					for (int j = 0; j < inBag.getSize("RTABLE"); j++) {

						spin.put("RTABLE", j, "RECEIPT_PRICE", inBag.get("RTABLE", j, "RECEIPT_PRICE").toString());
						spin.put("RTABLE", j, "PAYMENT_RECEIPT_DATE", inBag.get("RTABLE", j, "PAYMENT_RECEIPT_DATE").toString());
						spin.put("RTABLE", j, "PAYING_ORGANIZATION", inBag.get("RTABLE", j, "PAYING_ORGANIZATION").toString());
						spin.put("RTABLE", j, "EFT_QUERY_NO", inBag.get("RTABLE", j, "EFT_QUERY_NO").toString());
						spin.put("RTABLE", j, "ADCR_OID", inBag.get("RTABLE", j, "ADCR_OID").toString());
					}

					orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);

					try {
						spin.put("ORDER_INDEX", orderIndex);
						spin.setServiceName(MksServiceEnum.BP30_NEW_SEC_TRANSF_REQUEST);
						ServiceExecuter.executeInNewTx(spin);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "ERROR_DESC", "Emir sisteme başarı ile kaydedilmiştir.");
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", "");
						orderResult.put("LIST", orderIndex, "ORDER_NO", "");

					}
					catch (KSPException e) {
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "ERROR_DESC", e.getMessage());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", "");
						orderResult.put("LIST", orderIndex, "ORDER_NO", "");
						isErrorMessage = true;

						makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
					}
					orderIndex++;
				}
			}

			StringBuilder msg = new StringBuilder(
			        " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n"
			                + "Talebinizin yerine getirilebilmesi için ilgili bakiyenin dönüşüm tarihinde aynı hesap ve alt hesapta bulunması gerekmektedir."
			                + "\n");
			for (int j = 1; j < orderResult.getSize("LIST"); j++) {
				msg.append(j + ". emrin sonucu:  " + orderResult.getAsString("LIST", j, "MESSAGE_ID") + "   "
				        + orderResult.getAsString("LIST", j, "ORDER_NO") + "   " + orderResult.getAsString("LIST", j, "ERROR_CODE") + "   "
				        + orderResult.getAsString("LIST", j, "ERROR_DESC") + "\n");
			}

			if (isErrorMessage)
				ExceptionHandler.throwCSException(msg.toString());

			createSuccessScreenMessage(outBag, spin.getAsString("MESSAGE_ID"), msg.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static void validate(CSBag inBag) throws CSException {
		if (StringUtils.isEmpty(inBag.get("MBR_ID").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP30AU: İhraçcı üye kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("RCV_MBR_ID").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Alıcı üye Kodu bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("ISIN").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: ISIN bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("MIC").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: MIC bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("ADD_DEF").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Ek tanım bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("INV_ACC_NO").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Yatırımcı hesap numarası bilgisi dolu olmalıdır.");
		if (StringUtils.isEmpty(inBag.get("SHARE_AMOUNT").toString()))
			ExceptionHandler.throwCSException("Validation Error in BP10AU: Pay Adeti bilgisi dolu olmalıdır.");
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_WARNING_BP30)
	public static CSBag getWarningBP30(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			String warning = CacheUtil.getGeneralParamByKeyCode("BP30_DISPLAY_INFO").getKeyValue();
			
			outBag.put("WARNING", " ** Kurul ücreti hesaplaması MKK tarafından yapılmıştır, "
			        + "hesaplamanın ilgili başvuru sahibi yatırım kuruluşu tarafından "
			        + "kontrol edilerek ücretin yatırılması önem arzetmektedir. \n ** "
			        + warning);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP30_CAL_REG_FEE_AND_HATDG_HATDC)
	public static CSBag calRegFeeAndHatdgHatdc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();

			inBag.copyTo(outBag);

			BigDecimal regFee = BigDecimal.ZERO;

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append(" select sum(Amount) from AddDefCodeTrans adct      ");
			sqlStr.append("  where opStat = 'OK'                              ");
			sqlStr.append("    and trunc(transformDate) >= trunc(sysdate-365) ");
			sqlStr.append("    and talimatKodu = 'HATDC-HATDG'                ");
			sqlStr.append("    and regNoIdOid = :regNoOid                     ");
			sqlStr.append("    and isinMicOid = :isinMicOid                   ");

			Query<BigDecimal> query = session.createQuery(sqlStr.toString());

			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
				
				if(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1") && inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toBigDecimal().compareTo(BigDecimal.ZERO) <= 0)
					ExceptionHandler.throwCSException("Seçili kayıtlar için Dönüşüm Adet bilgisi dolu olmalıdır.");
				
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1") && inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toBigDecimal().compareTo(BigDecimal.ZERO) > 0) {

					SP isinMic = UnknownShareUtil.getSecurityByIsinMic(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString(), inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_MIC).toString());
				
					String groupCode  = isinMic.getAsString(PARAM_KEY_GROUP_CODE);
					
					if(StringUtils.equals(groupCode, KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ))
						ExceptionHandler.throwCSException("İmtiyazlı kıymetlerde halka açığa dönüşüm başvurusu yapılamaz.");
					
					String regFeeType = UnknownShareUtil.getIsinByisin(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN).toString()).getRegFeeType();
					String isinMicOid = isinMic.getAsString(PARAM_KEY_ISIN_MIC_OID);
					
					if (!(StringUtils.equals(regFeeType, KSPConstants.SERBEST_ISLEM_PLATFORMU) || StringUtils.equals(regFeeType, KSPConstants.HALKA_ARZ_OLUNMUS_ORTAKLIKLAR)))
						regFee = BP30.calculateRegFee(isinMicOid, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT).toString());

					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REG_FEE, regFee.compareTo(BigDecimal.ZERO) < 0 ? "0" : regFee.toString());

					query.setParameter(QUERY_PARAM_REG_NO_OID, UnknownShareUtil.getInvestorByRegNo(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REG_NO).toBigDecimal()).getAsString(PARAM_KEY_INV_OID));
					query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);

					List<BigDecimal> sumAmountList = query.list();

					outBag.put(PARAM_KEY_TABLE, i, UnknownShareConstants.INST_HATDG_HATDC, (sumAmountList.isEmpty() || sumAmountList.get(0) == null) ? "0" : sumAmountList.get(0).toString());
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
