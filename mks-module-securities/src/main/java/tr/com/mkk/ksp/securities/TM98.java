package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPConstants.EMPTY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUE_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KALAN_IHRAC_TAVANI_IPTAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIMIT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALE_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_LMT_SEC_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_CANCEL_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_NEW_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.OP_TYPE_UPDATE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_FUND_USER;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_GREEN_SUST;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI1;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI2;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI3;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI4;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SATIS_SEKLI5;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PARAM_KEY_SOURCE_ORG;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_APPROVE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_CANCEL_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_CREATE_NEW_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_REFUSE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.PURPOSE_TM98_UPDATE_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SEC_GROUP_CODE_PREFIX;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_GIRIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_GUNCELLEME;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_GUNCELLEME_IPTAL;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_IPTAL;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_ONAY;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_SILME_GIRIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_SILME_IPTAL;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.STAT_SILME_ONAY;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_OBJID;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_PARENT_LIMIT;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_REFERENCE;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_SUB_LIMIT_PCS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TM98_TABLE_LIMIT_SUB_LISTS;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.exception.MksException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimitsIsinRel;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.LmtOperation;
import tr.com.mkk.ksp.securities.orm.LmtSecGroup;
import tr.com.mkk.ksp.securities.orm.LmtSecGroupItem;

@Component(name = MksComponent.Securities)
public class TM98 {

	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_NEW_LIMIT)
	public SP createNewLimit(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session     = HibernateUtil.getSession();
			String startDate    = spIn.getAsString(PARAM_KEY_START_DATE);
			String endDate      = spIn.getAsString(PARAM_KEY_END_DATE);
			String secClass     = spIn.getAsString(PARAM_KEY_SEC_CLASS);
			BigDecimal amount   = new BigDecimal(spIn.getAsString(PARAM_KEY_AMOUNT));
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			SP secClassSP         = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_CLASS_CODE, secClass));
			String issuerMbrIdOid = SecuritiesUtil.getMember(EMPTY, spIn.getAsString(PARAM_KEY_ISSUER_MBR)).getAsString(PARAM_KEY_MBR_OID);
			String satisSekli     = getSatisSekli(spIn, false);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_CREATE_NEW_LIMIT);

			if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spIn.getAsString(PARAM_KEY_START_DATE)), new MKKDateTime(spIn.getAsString(PARAM_KEY_END_DATE))))
				throw new KSPException(ErrorConstants.LM001_errorCode, "Üye İhraç Başlangıç tarihi bitiş tarihinden küçük olmalıdır!");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spIn.getAsString(PARAM_KEY_END_DATE)), new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.LM011_errorCode, "Limit bitiş tarihi, güncel tarihten küçük olmamalıdır!");

			int noOfSecTypes                 = spIn.getSize(PARAM_KEY_LIST);
			List<String> secTypesList        = getSecTypesList(spIn);
			String explanation               = String.join("+", secTypesList);
			List<Object[]> existSecGroupList = getExistSecGroup(secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID));
			
			boolean found        = false;
			LmtSecGroup secGroup = new LmtSecGroup();

			if (!existSecGroupList.isEmpty()) {
				for (int i = 0; i < existSecGroupList.size(); ++i) {
					Object[] obj = existSecGroupList.get(i);
					if (noOfSecTypes == Integer.parseInt(obj[0].toString())) {
						List<String> secGroupItems = getSecGroupItems(obj[1].toString());
						if (secGroupItems.containsAll(secTypesList)) {
							found    = true;
							secGroup = session.get(LmtSecGroup.class, obj[1].toString());
							break;
						}
					}
				}
			}

			if (found)
				checkopStatAlreadyStatGiris(issuerMbrIdOid, secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID), secGroup.getObjid(), startDate, endDate, amount);
			else {
				secGroup = updateSecGroup(secGroup, explanation);
				updateLmtSecGroup(secTypesList, secGroup, secClassSP);
			}

			String issueLimitNo    = generateIssueLimitNo(spIn);
			LmtIssueLimit issueLim = new LmtIssueLimit();

			issueLim.setAmount(amount);
			issueLim.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
			issueLim.setIssueLimitNo(issueLimitNo);
			issueLim.setIssuerMbrOid(issuerMbrIdOid);
			issueLim.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			issueLim.setOpStat(STAT_GIRIS);
			issueLim.setRemainder(amount);
			issueLim.setSecClassOid(secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID));
			issueLim.setSecGroup(secGroup);
			issueLim.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
			issueLim.setSaleType(satisSekli);
			issueLim.setSalePlace(spIn.getAsString(PARAM_KEY_SALE_PLACE));
			issueLim.setCurrCodeOid(spIn.getAsString(PARAM_KEY_CURRENCY_CODE_OID));
			issueLim.setCanceledRemainder(new BigDecimal("0"));
			issueLim.setSourceOrganization(spIn.getAsStringNotFound(PARAM_KEY_SOURCE_ORG));
			issueLim.setFundUser(spIn.getAsStringNotFound(PARAM_KEY_FUND_USER));
			issueLim.setGreenAndSustainable(spIn.getAsStringNotFound(PARAM_KEY_GREEN_SUST));
			session.save(issueLim);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			spOut.put(PARAM_KEY_ISSUE_LIMIT_NO, issueLimitNo);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_LIMIT)
	public SP updateLimit(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			Session session          = HibernateUtil.getSession();
			String issueLimNo        = spIn.getAsString(PARAM_KEY_LIMIT_NO);
			String startDate         = spIn.getAsString(PARAM_KEY_START_DATE);
			String endDate           = spIn.getAsString(PARAM_KEY_END_DATE);
			BigDecimal amount        = new BigDecimal(spIn.getAsString(PARAM_KEY_AMOUNT));
			String userCode          = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember      = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);
			boolean cancelChecked    = spIn.get(PARAM_KEY_KALAN_IHRAC_TAVANI_IPTAL).toBoolean();
			BigDecimal partialAmount = spIn.get(PARAM_KEY_PARTIAL_AMOUNT).toBigDecimal();

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_UPDATE_LIMIT);
			LmtIssueLimit issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);
			String satisSekli      = getSatisSekli(spIn, false);

			if (null == issueLim)
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");

			if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(startDate), new MKKDateTime(endDate)))
				throw new KSPException(ErrorConstants.LM001_errorCode, "Üye İhraç Başlangıç tarihi bitiş tarihinden küçük olmalıdır!");

			if (null != SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GUNCELLEME) || null != SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_SILME_GIRIS))
				throw new KSPException(ErrorConstants.LM005_errorCode, "Aynı limit numarasına sahip güncelleme ya da silme giriş kaydı vardır!");

			if (!issueLim.getAmount().equals(issueLim.getRemainder())) {
				BigDecimal usedAmount = issueLim.getAmount().subtract(issueLim.getRemainder());
				if (amount.compareTo(usedAmount) < 0)
					throw new KSPException(ErrorConstants.LM007_errorCode, "Min ihraç edilecek limitten daha az!Min ihraç limiti:", new String[] { usedAmount.toString() });
			}

			if (cancelChecked) {
				if (issueLim.getRemainder().equals(new BigDecimal(0)))
					throw new KSPException(ErrorConstants.LM110_errorCode, "İlgili kaydın kalan ihraç limiti sıfırsa veya ihraç limiti=kalan ihraç limiti ise "
																			+ "veya kalan ihraç limiti iptal işlemi yapıldı ise \"Kalan İhraç Tavanını İptal Et\" seçilemez.");				
				if (partialAmount.compareTo(issueLim.getRemainder()) > 0)
					throw new KSPException(ErrorConstants.LM013_errorCode, "Girilen değer iptal edilebilecek limit değerinden büyük olmamalıdır.");
			}

			SP secClassSP                    = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_CLASS_CODE, spIn.getAsString(PARAM_KEY_SEC_CLASS)));
			int numberOfSecTypes             = spIn.getSize(PARAM_KEY_LIST);
			List<String> secTypesList        = getSecTypesList(spIn);
			String explanation               = String.join("+", secTypesList);
			List<Object[]> existSecGroupList = getExistSecGroup(secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID));
			
			boolean found        = false;
			LmtSecGroup secGroup = new LmtSecGroup();

			if (!existSecGroupList.isEmpty()) {
				for (int i = 0; i < existSecGroupList.size(); ++i) {
					Object[] obj = existSecGroupList.get(i);
					if (numberOfSecTypes == Integer.parseInt(obj[0].toString())) {
						List<String> secGroupItems = getSecGroupItems(obj[1].toString());
						if (secGroupItems.containsAll(secTypesList)) {
							found    = true;
							secGroup = session.get(LmtSecGroup.class, obj[1].toString());
							break;
						}
					}
				}
			}

			if (found)
				checkopStatAlreadyStatGiris(issueLim.getIssuerMbrOid(), secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID), secGroup.getObjid(), startDate, endDate, amount);
			else {
				secGroup = updateSecGroup(secGroup, explanation);
				updateLmtSecGroup(secTypesList, secGroup, secClassSP);
			}

			if (amount.compareTo(issueLim.getAmount()) == 0 && !spIn.get(PARAM_KEY_SEC_TYPE_SELECTED).toBoolean() && startDate.equals(MKKDateTimeUtil.formatAsMKKDate(issueLim.getStartDate())) 
					&& endDate.equals(MKKDateTimeUtil.formatAsMKKDate(issueLim.getEndDate()))) {
				throw new KSPException(ErrorConstants.LM004_errorCode, "Herhangi bir güncelleme yapılmamıştır!");
			}

			LmtIssueLimit newIssueLim = new LmtIssueLimit();
			newIssueLim.setAmount(amount);
			newIssueLim.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(endDate));
			newIssueLim.setIssueLimitNo(issueLim.getIssueLimitNo());
			newIssueLim.setIssuerMbrOid(issueLim.getIssuerMbrOid());
			newIssueLim.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));

			if (cancelChecked) {
				if (partialAmount.compareTo(BigDecimal.ZERO) == 0) {
					newIssueLim.setRemainder(BigDecimal.ZERO);
					newIssueLim.setCanceledRemainder(issueLim.getRemainder());
				}
				else {
					newIssueLim.setRemainder(issueLim.getRemainder().subtract(partialAmount));
					newIssueLim.setCanceledRemainder(partialAmount);
				}
				newIssueLim.setCancelRemainderDate(new MKKDateTime(true).getTime());
			}
			else {
				newIssueLim.setRemainder(amount.subtract(issueLim.getAmount()).add(issueLim.getRemainder()));
				newIssueLim.setCanceledRemainder(new BigDecimal(0));
			}

			newIssueLim.setSecClassOid(issueLim.getSecClassOid());
			newIssueLim.setSecGroup(secGroup);
			newIssueLim.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(startDate));
			newIssueLim.setOpStat(STAT_GUNCELLEME);
			newIssueLim.setSaleType(satisSekli);
			newIssueLim.setSalePlace(spIn.getAsString(PARAM_KEY_SALE_PLACE));
			newIssueLim.setCurrCodeOid(spIn.getAsString(PARAM_KEY_CURRENCY_CODE_OID));
			newIssueLim.setSourceOrganization(spIn.getAsStringNotFound(PARAM_KEY_SOURCE_ORG));
			newIssueLim.setFundUser(spIn.getAsStringNotFound(PARAM_KEY_FUND_USER));
			newIssueLim.setGreenAndSustainable(spIn.getAsStringNotFound(PARAM_KEY_GREEN_SUST));
			session.save(newIssueLim);
	
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, spIn.getAsString(PARAM_KEY_SEC_CLASS))) {

				LmtIssueLimit otherIssueLim;
				LmtIssueLimit newOtherIssueLim;
				LmtIssueLimit tempLmtIssueLimit;
				LmtIssueSubLimit lmtIssueSubLimit;
				LmtIssueSubLimit existedLmtIssueSubLimit;

				MKKDateTime today = new MKKDateTime(true);
				Map<String, BigDecimal> amountMap = new HashMap<>();
				Set<String> spanRefSet = new HashSet<>(); 

				for (int i = 0; i < spIn.getSize(TM98_TABLE_LIMIT_SUB_LISTS); i++) {

					lmtIssueSubLimit = new LmtIssueSubLimit();

					if (StringUtils.isNotBlank(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_OBJID).toString()) && StringUtils.isBlank(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_REFERENCE).toString())) {

						LmtIssueSubLimit oldLmtIssueSubLimit = session.get(LmtIssueSubLimit.class, spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_OBJID).toString());

						lmtIssueSubLimit.setLmtIssueLimit(newIssueLim);
						lmtIssueSubLimit.setOpStat(STAT_SILME_GIRIS);
						lmtIssueSubLimit.setRelatedObjid(oldLmtIssueSubLimit.getObjid());
						lmtIssueSubLimit.setSpanRef(oldLmtIssueSubLimit.getSpanRef());
						lmtIssueSubLimit.setSubLimitPcs(oldLmtIssueSubLimit.getSubLimitPcs());
						lmtIssueSubLimit.setSubLimitRemainder(oldLmtIssueSubLimit.getSubLimitRemainder());

					}
					else {
						if (StringUtils.isNotBlank(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_OBJID).toString()))
							lmtIssueSubLimit.setRelatedObjid(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_OBJID).toString());

						if (!StringUtils.equals(newIssueLim.getIssueLimitNo(), spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_PARENT_LIMIT).toString())) {

							otherIssueLim = SecuritiesUtil.getDefinedLimit(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_PARENT_LIMIT).toString(), STAT_ONAY);

							if (otherIssueLim == null || !MKKDateTimeUtil.isBetweenOrEqualDate(today, new MKKDateTime(otherIssueLim.getStartDate()), new MKKDateTime(otherIssueLim.getEndDate())))
								throw new KSPException(ErrorConstants.LM116_errorCode, "Varantlar için tertip ihraç limiti geçerli olmalıdır.");

							newOtherIssueLim = new LmtIssueLimit(otherIssueLim);
							newOtherIssueLim.setOpStat(newIssueLim.getOpStat());
							EntityUtil.saveOrUpdateEntity(newOtherIssueLim);

							lmtIssueSubLimit.setLmtIssueLimit(newOtherIssueLim);

						}
						else {
							lmtIssueSubLimit.setLmtIssueLimit(newIssueLim);
							if (!MKKDateTimeUtil.isBetweenOrEqualDate(today, new MKKDateTime(newIssueLim.getStartDate()), new MKKDateTime(newIssueLim.getEndDate()))) {
								throw new KSPException(ErrorConstants.LM116_errorCode, "Varantlar için tertip ihraç limiti geçerli olmalıdır.");
							}
						}

						tempLmtIssueLimit = lmtIssueSubLimit.getLmtIssueLimit();

						lmtIssueSubLimit.setOpStat(STAT_GUNCELLEME);
						lmtIssueSubLimit.setSpanRef(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_REFERENCE).toString());

						existedLmtIssueSubLimit = SecuritiesUtil.getLmtIssueSubLimitBySpanReference(lmtIssueSubLimit.getSpanRef());
						
						if (existedLmtIssueSubLimit != null && !spanRefSet.add(existedLmtIssueSubLimit.getSpanRef()))
								throw new KSPException(ErrorConstants.LM120_errorCode, "Tertip ihraç Limiti ihraççı üyeye ait tek bir  üst limite bağlanabilir.");

						if (existedLmtIssueSubLimit != null && !StringUtils.equals(existedLmtIssueSubLimit.getLmtIssueLimit().getObjid(), issueLim.getObjid()) 
							&& (existedLmtIssueSubLimit.getLmtIssueLimit().getIssuerMbrOid().equals(issueLim.getIssuerMbrOid()) && !StringUtils.equals(lmtIssueSubLimit.getLmtIssueLimit().getIssueLimitNo(), existedLmtIssueSubLimit.getLmtIssueLimit().getIssueLimitNo())))
							throw new KSPException(ErrorConstants.LM120_errorCode, "Tertip ihraç Limiti ihraççı üyeye ait tek bir  üst limite bağlanabilir.");

						lmtIssueSubLimit.setSubLimitPcs(spIn.get(TM98_TABLE_LIMIT_SUB_LISTS, i, TM98_SUB_LIMIT_PCS).toBigDecimal());

						if (tempLmtIssueLimit.getAmount().compareTo(lmtIssueSubLimit.getSubLimitPcs()) < 0)
							throw new KSPException(ErrorConstants.LM117_errorCode, "Varantlar için tertip ihraç limiti üst limiti geçemez.");

						if (!amountMap.containsKey(tempLmtIssueLimit.getObjid())) {
							BigDecimal totalSubLimitPcs = BigDecimal.ZERO;
							if (tempLmtIssueLimit.getLmtIssueSubLimits() != null) {
								for (LmtIssueSubLimit subLimit : tempLmtIssueLimit.getLmtIssueSubLimits()) {
									totalSubLimitPcs = totalSubLimitPcs.add(subLimit.getSubLimitPcs());
								}
							}
							amountMap.put(tempLmtIssueLimit.getObjid(), totalSubLimitPcs);
						}

						amountMap.put(tempLmtIssueLimit.getObjid(), amountMap.get(tempLmtIssueLimit.getObjid()).add(lmtIssueSubLimit.getSubLimitPcs()));

						if (amountMap.get(tempLmtIssueLimit.getObjid()).compareTo(tempLmtIssueLimit.getAmount()) > 0)
							throw new KSPException(ErrorConstants.LM118_errorCode, "Varantlar için toplam tertip ihraç limiti adedi üst limiti geçemez.");

						lmtIssueSubLimit.setSubLimitRemainder(lmtIssueSubLimit.getSubLimitPcs());
					}
					EntityUtil.saveOrUpdateEntity(lmtIssueSubLimit);
				}
			}
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			spOut.put(PARAM_KEY_ISSUE_LIMIT_NO, issueLimNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_LIMIT)
	public SP cancelLimit(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session     = HibernateUtil.getSession();
			String issueLimNo   = spIn.getAsString(PARAM_KEY_LIMIT_NO);
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_CANCEL_LIMIT);

			String satisSekli      = getSatisSekli(spIn, true);
			LmtIssueLimit issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);

			if (null == issueLim)
				throw new KSPException(ErrorConstants.LM006_errorCode, "Limit numarası sistemde mevcut değildir!");

			if (null != SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GUNCELLEME) || null != SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_SILME_GIRIS))
				throw new KSPException(ErrorConstants.LM005_errorCode, "Aynı limit numarasına sahip güncelleme ya da silme giriş kaydı vardır!");

			List<LmtOperation> lmtOperationList = getLmtOperations(issueLim.getObjid());

			if (!lmtOperationList.isEmpty())
				throw new KSPException(ErrorConstants.LM010_errorCode, "Bu ihraç limiti kullanılmıştır!");

			LmtIssueLimit newIssueLim = new LmtIssueLimit();
			newIssueLim.setAmount(issueLim.getAmount());
			newIssueLim.setEndDate(issueLim.getEndDate());
			newIssueLim.setIssueLimitNo(issueLim.getIssueLimitNo());
			newIssueLim.setIssuerMbrOid(issueLim.getIssuerMbrOid());
			newIssueLim.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			newIssueLim.setRemainder(issueLim.getRemainder());
			newIssueLim.setSecClassOid(issueLim.getSecClassOid());
			newIssueLim.setSecGroup(issueLim.getSecGroup());
			newIssueLim.setStartDate(issueLim.getStartDate());
			newIssueLim.setOpStat(STAT_SILME_GIRIS);
			newIssueLim.setSaleType(satisSekli);
			newIssueLim.setSalePlace(issueLim.getSalePlace());
			newIssueLim.setCurrCodeOid(issueLim.getCurrCodeOid());
			newIssueLim.setCanceledRemainder(new BigDecimal("0"));
			newIssueLim.setSourceOrganization(issueLim.getSourceOrganization());
			newIssueLim.setFundUser(issueLim.getFundUser());
			newIssueLim.setGreenAndSustainable(issueLim.getGreenAndSustainable());
			
		    session.save(newIssueLim);

			Iterator<LmtIssueSubLimit> lmtIssueSubLimitIterator = issueLim.getLmtIssueSubLimits().iterator();

			LmtIssueSubLimit lmtIssueSubLimit;
			LmtIssueSubLimit newLmtIssueSubLimit;

			while (lmtIssueSubLimitIterator.hasNext()) {
				lmtIssueSubLimit = lmtIssueSubLimitIterator.next();

				newLmtIssueSubLimit = new LmtIssueSubLimit();
				newLmtIssueSubLimit.setLmtIssueLimit(lmtIssueSubLimit.getLmtIssueLimit());
				newLmtIssueSubLimit.setRelatedObjid(lmtIssueSubLimit.getObjid());
				newLmtIssueSubLimit.setOpStat(STAT_SILME_GIRIS);
				newLmtIssueSubLimit.setSpanRef(lmtIssueSubLimit.getSpanRef());
				newLmtIssueSubLimit.setSubLimitPcs(lmtIssueSubLimit.getSubLimitPcs());
				newLmtIssueSubLimit.setSubLimitRemainder(lmtIssueSubLimit.getSubLimitRemainder());
				EntityUtil.saveOrUpdateEntity(newLmtIssueSubLimit);
			}
			
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
			spOut.put(PARAM_KEY_ISSUE_LIMIT_NO, issueLimNo);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_LIMIT)
	public SP approve(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			Session session     = HibernateUtil.getSession();
			String opType       = spIn.getAsString(PARAM_KEY_OP_TYPE);
			String issueLimNo   = spIn.getAsString(PARAM_KEY_ISSUE_LIMIT_NO);
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_APPROVE_LIMIT);

			LmtIssueLimit issueLim = null;
			LmtIssueLimit oldIssueLimit = null;

			if (OP_TYPE_NEW_LIMIT.equals(opType)) {
				issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GIRIS);

				if (null == issueLim)
					throw new KSPException(ErrorConstants.LM003_errorCode, "Kayıt GR durumunda olmalıdır!");

				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(issueLim.getStartDate()), new MKKDateTime(issueLim.getEndDate())))
					throw new KSPException(ErrorConstants.LM001_errorCode, "Üye İhraç Başlangıç tarihi bitiş tarihinden küçük olmalıdır!");

				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(issueLim.getEndDate()), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.LM011_errorCode, "Limit bitiş tarihi, güncel tarihten küçük olmamalıdır!");
			}
			else if (OP_TYPE_UPDATE_LIMIT.equals(opType)) {

				issueLim      = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GUNCELLEME);
				oldIssueLimit = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);

				if (null == issueLim)
					throw new KSPException(ErrorConstants.LM008_errorCode, "Kayıt GN durumunda olmalıdır!");

				if (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(issueLim.getStartDate()), new MKKDateTime(issueLim.getEndDate())))
					throw new KSPException(ErrorConstants.LM001_errorCode, "Üye İhraç Başlangıç tarihi bitiş tarihinden küçük olmalıdır!");

				if (null == oldIssueLimit)
					throw new KSPException(ErrorConstants.LM006_errorCode, "Bu limit numarası sistemde mevcut değildir.");

				if (!oldIssueLimit.getAmount().equals(oldIssueLimit.getRemainder())) {
					BigDecimal usedAmount = oldIssueLimit.getAmount().subtract(oldIssueLimit.getRemainder());
					if (issueLim.getAmount().compareTo(usedAmount) < 0)
						throw new KSPException(ErrorConstants.LM007_errorCode, "Min ihraç edilecek limitten daha az!Min ihraç limiti:", new String[] { usedAmount.toString() });
				}

			}
			else if (OP_TYPE_CANCEL_LIMIT.equals(opType)) {
				issueLim      = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_SILME_GIRIS);
				oldIssueLimit = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_ONAY);

				if (null == issueLim)
					throw new KSPException(ErrorConstants.LM008_errorCode, "Kayıt SG durumunda olmalıdır!");

				if (null == oldIssueLimit)
					throw new KSPException(ErrorConstants.LM006_errorCode, "Bu limit numarası sistemde mevcut değildir!");

				List<LmtOperation> lmtOperationList = getLmtOperations(oldIssueLimit.getObjid());
				if (!lmtOperationList.isEmpty())
					throw new KSPException(ErrorConstants.LM010_errorCode, "Bu ihraç limiti kullanılmıştır!");

			}

			Iterator<LmtIssueSubLimit> lmtIssueSubLimitIterator;

			if (null != oldIssueLimit) {
				oldIssueLimit.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.save(oldIssueLimit);

				lmtIssueSubLimitIterator = oldIssueLimit.getLmtIssueSubLimits().iterator();
				LmtIssueSubLimit oldlmtIssueSubLimit;

				while (lmtIssueSubLimitIterator.hasNext()) {
					oldlmtIssueSubLimit = lmtIssueSubLimitIterator.next();
					oldlmtIssueSubLimit.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(oldlmtIssueSubLimit);
				}
			}

			if (issueLim == null)
				throw new KSPException(ErrorConstants.LM121_errorCode, "GR,GN veya SG durumunda kayıt bulunmamalıdır.");

			issueLim.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.save(issueLim);

			LmtIssueLimit newIssueLim = new LmtIssueLimit();
			newIssueLim.setAmount(issueLim.getAmount());
			newIssueLim.setEndDate(issueLim.getEndDate());
			newIssueLim.setIssueLimitNo(issueLim.getIssueLimitNo());
			newIssueLim.setIssuerMbrOid(issueLim.getIssuerMbrOid());
			newIssueLim.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));

			if (OP_TYPE_NEW_LIMIT.equals(opType) || OP_TYPE_CANCEL_LIMIT.equals(opType))
				newIssueLim.setRemainder(issueLim.getAmount());
			
			else if (OP_TYPE_UPDATE_LIMIT.equals(opType)) {
				if (null == issueLim.getCanceledRemainder() || issueLim.getCanceledRemainder().equals(new BigDecimal(0))
				        || StringUtils.isEmpty(issueLim.getCanceledRemainder().toString()))
					newIssueLim.setRemainder(issueLim.getAmount().subtract(oldIssueLimit.getAmount()).add(oldIssueLimit.getRemainder()));
				else
					newIssueLim.setRemainder(issueLim.getRemainder());
			}
			
			newIssueLim.setSecClassOid(issueLim.getSecClassOid());
			newIssueLim.setSecGroup(issueLim.getSecGroup());
			newIssueLim.setStartDate(issueLim.getStartDate());
			newIssueLim.setSalePlace(issueLim.getSalePlace());
			newIssueLim.setSaleType(issueLim.getSaleType());
			newIssueLim.setCurrCodeOid(issueLim.getCurrCodeOid());
			newIssueLim.setSourceOrganization(issueLim.getSourceOrganization());
			newIssueLim.setFundUser(issueLim.getFundUser());
			newIssueLim.setGreenAndSustainable(issueLim.getGreenAndSustainable());
			

			if (OP_TYPE_NEW_LIMIT.equals(opType) || OP_TYPE_UPDATE_LIMIT.equals(opType)) {
				newIssueLim.setOpStat(STAT_ONAY);
			}
			else if (OP_TYPE_CANCEL_LIMIT.equals(opType)) {
				newIssueLim.setOpStat(STAT_SILME_ONAY);
			}
			newIssueLim.setCanceledRemainder(issueLim.getCanceledRemainder());

			if (opType.equals(OP_TYPE_UPDATE_LIMIT) && issueLim.getCanceledRemainder().compareTo(new BigDecimal(0)) != 0)
				newIssueLim.setCancelRemainderDate(new MKKDateTime().getDateTime());

			session.save(newIssueLim);

			if (OP_TYPE_CANCEL_LIMIT.equals(opType) || OP_TYPE_UPDATE_LIMIT.equals(opType)) {
				lmtIssueSubLimitIterator = issueLim.getLmtIssueSubLimits().iterator();

				LmtIssueSubLimit lmtIssueSubLimit;
				LmtIssueSubLimit existedLmtIssueSubLimit;
				Set<String> spanRefSet = new HashSet<>(); 
				while (lmtIssueSubLimitIterator.hasNext()) {
					lmtIssueSubLimit = lmtIssueSubLimitIterator.next();

					if (OP_TYPE_UPDATE_LIMIT.equals(opType)) {
						if (StringUtils.equals(lmtIssueSubLimit.getOpStat(), STAT_GUNCELLEME)) {

							existedLmtIssueSubLimit = SecuritiesUtil.getLmtIssueSubLimitBySpanReference(lmtIssueSubLimit.getSpanRef());
							
							if (existedLmtIssueSubLimit != null && !spanRefSet.add(existedLmtIssueSubLimit.getSpanRef()))
								throw new KSPException(ErrorConstants.LM120_errorCode, "Tertip ihraç Limiti ihraççı üyeye ait tek bir  üst limite bağlanabilir.");
							
							if (existedLmtIssueSubLimit != null && !StringUtils.equals(existedLmtIssueSubLimit.getLmtIssueLimit().getObjid(), issueLim.getObjid()) 
								&& (existedLmtIssueSubLimit.getLmtIssueLimit().getIssuerMbrOid().equals(issueLim.getIssuerMbrOid()) && !StringUtils.equals(lmtIssueSubLimit.getLmtIssueLimit().getIssueLimitNo(), existedLmtIssueSubLimit.getLmtIssueLimit().getIssueLimitNo())))
								 throw new KSPException(ErrorConstants.LM120_errorCode, "Tertip ihraç Limiti ihraççı üyeye ait tek bir  üst limite bağlanabilir");

							lmtIssueSubLimit.setOpStat(STAT_ONAY);
						}
						if (StringUtils.equals(lmtIssueSubLimit.getOpStat(), STAT_SILME_GIRIS))
							lmtIssueSubLimit.setOpStat(STAT_SILME_ONAY);
					}
					else
						lmtIssueSubLimit.setOpStat(STAT_SILME_ONAY);
					lmtIssueSubLimit.setLmtIssueLimit(newIssueLim);
					EntityUtil.saveOrUpdateEntity(lmtIssueSubLimit);
				}

			}

			if (OP_TYPE_UPDATE_LIMIT.equals(opType)) {
				
				if (null == oldIssueLimit)
					throw new KSPException(ErrorConstants.LM006_errorCode, "Bu limit numarası sistemde mevcut değildir!");
				
				List<LmtOperation> lmtOperationList = getLmtOperations(oldIssueLimit.getObjid());

				for (int i = 0; i < lmtOperationList.size(); i++) {
					LmtOperation lmtOp = lmtOperationList.get(i);
					lmtOp.setIssueLimit(newIssueLim);
					EntityUtil.saveOrUpdateEntity(lmtOp);
				}

				List<LmtIssueLimitsIsinRel> listIsinRel = getLmtIssueLimitsIsinRel(oldIssueLimit.getObjid());

				for (int i = 0; i < listIsinRel.size(); i++) {
					LmtIssueLimitsIsinRel isinRel = listIsinRel.get(i);
					isinRel.setLmtIssueLimitOid(newIssueLim.getObjid());
					EntityUtil.saveOrUpdateEntity(isinRel);
				}
			}
			
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_REFUSE_LIMIT)
	public SP refuse(SP spIn) throws KSPException {

		SP spOut = new SP();
		try {
			Session session     = HibernateUtil.getSession();
			String opType       = spIn.getAsString(PARAM_KEY_OP_TYPE);
			String issueLimNo   = spIn.getAsString(PARAM_KEY_ISSUE_LIMIT_NO);
			String userCode     = spIn.getAsString(PARAM_KEY_SENDER);
			String senderMember = spIn.getAsString(PARAM_KEY_SENDER_MEMBER);

			SecuritiesUtil.checkUserPrivilage(userCode, senderMember, KSPConstants.KIYMET_TANIMLAMA, PURPOSE_TM98_REFUSE_LIMIT);

			LmtIssueLimit issueLim = null;

			if (OP_TYPE_NEW_LIMIT.equals(opType))
				issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GIRIS);
			else if (OP_TYPE_UPDATE_LIMIT.equals(opType))
				issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_GUNCELLEME);
			else if (OP_TYPE_CANCEL_LIMIT.equals(opType))
				issueLim = SecuritiesUtil.getDefinedLimit(issueLimNo, STAT_SILME_GIRIS);
			else
				throw new KSPException(ErrorConstants.LM003_errorCode, "Kayıt GR/GN/SG durumunda olmalıdır!");

			issueLim.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.save(issueLim);

			LmtIssueLimit newIssueLim = new LmtIssueLimit();
			newIssueLim.setAmount(issueLim.getAmount());
			newIssueLim.setEndDate(issueLim.getEndDate());
			newIssueLim.setIssueLimitNo(issueLim.getIssueLimitNo());
			newIssueLim.setIssuerMbrOid(issueLim.getIssuerMbrOid());
			newIssueLim.setMsgIdOid(spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			newIssueLim.setRemainder(issueLim.getRemainder());
			newIssueLim.setSecClassOid(issueLim.getSecClassOid());
			newIssueLim.setSecGroup(issueLim.getSecGroup());
			newIssueLim.setStartDate(issueLim.getStartDate());
			newIssueLim.setSourceOrganization(issueLim.getSourceOrganization());
			newIssueLim.setFundUser(issueLim.getFundUser());
			newIssueLim.setGreenAndSustainable(issueLim.getGreenAndSustainable());

			if (OP_TYPE_NEW_LIMIT.equals(opType))
				newIssueLim.setOpStat(STAT_IPTAL);
			else if (OP_TYPE_UPDATE_LIMIT.equals(opType))
				newIssueLim.setOpStat(STAT_GUNCELLEME_IPTAL);
			else
				newIssueLim.setOpStat(STAT_SILME_IPTAL);
			
			session.save(newIssueLim);

			Iterator<LmtIssueSubLimit> lmtIssueSubLimitIterator = issueLim.getLmtIssueSubLimits().iterator();

			LmtIssueSubLimit lmtIssueSubLimit;
			LmtIssueSubLimit newLmtIssueSubLimit;

			while (lmtIssueSubLimitIterator.hasNext()) {
				lmtIssueSubLimit = lmtIssueSubLimitIterator.next();
				lmtIssueSubLimit.setRecordStatus(KSPConstants.STATUS_DELETED);

				newLmtIssueSubLimit = new LmtIssueSubLimit();
				newLmtIssueSubLimit.setLmtIssueLimit(lmtIssueSubLimit.getLmtIssueLimit());

				if (OP_TYPE_UPDATE_LIMIT.equals(opType))
					newLmtIssueSubLimit.setOpStat(STAT_GUNCELLEME_IPTAL);
				else if (OP_TYPE_CANCEL_LIMIT.equals(opType))
					newLmtIssueSubLimit.setOpStat(STAT_SILME_IPTAL);

				newLmtIssueSubLimit.setSpanRef(lmtIssueSubLimit.getSpanRef());
				newLmtIssueSubLimit.setSubLimitPcs(lmtIssueSubLimit.getSubLimitPcs());
				newLmtIssueSubLimit.setSubLimitRemainder(lmtIssueSubLimit.getSubLimitRemainder());
				newLmtIssueSubLimit.setRelatedObjid(lmtIssueSubLimit.getObjid());

				EntityUtil.saveOrUpdateEntity(lmtIssueSubLimit);
				EntityUtil.saveOrUpdateEntity(newLmtIssueSubLimit);
			}
			
			session.flush();
			SecuritiesUtil.call_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	private String getSatisSekli(SP spIn, boolean isCancelLimit) {
		String satisSekli = EMPTY;

		if (spIn.getAsStringNotFound(PARAM_KEY_SATIS_SEKLI1).equals("1"))
			satisSekli += "E" + ",";
		if (spIn.getAsStringNotFound(PARAM_KEY_SATIS_SEKLI2).equals("1"))
			satisSekli += "H" + ",";
		if (spIn.getAsStringNotFound(PARAM_KEY_SATIS_SEKLI3).equals("1"))
			satisSekli += "N" + ",";
		if (spIn.getAsStringNotFound(PARAM_KEY_SATIS_SEKLI5).equals("1"))
			satisSekli += "K" + ",";
		if (!isCancelLimit && spIn.getAsStringNotFound(PARAM_KEY_SATIS_SEKLI4).equals("1"))
			satisSekli += "Y" + ",";

		return StringUtils.stripEnd(satisSekli, ",");

	}

	private LmtSecGroup updateSecGroup(LmtSecGroup secGroup, String explanation) throws KSPException, DaoException {

		String suffix = HibernateUtil.sequenceGenerator(PARAM_KEY_SEQ_LMT_SEC_GROUP);
		if (1 == suffix.length()) {
			suffix = "00" + suffix;
		}
		else if (2 == suffix.length()) {
			suffix = "0" + suffix;
		}
		secGroup.setSecGroup(SEC_GROUP_CODE_PREFIX + suffix);
		secGroup.setExplanation(explanation);
		EntityUtil.saveOrUpdateEntity(secGroup);
		return secGroup;

	}

	private void updateLmtSecGroup(List<String> secTypesList, LmtSecGroup secGroup, SP secClassSP) throws KSPException {

		for (int i = 0; i < secTypesList.size(); i++) {
			LmtSecGroupItem secGroupItem = new LmtSecGroupItem();
			SP secTypeSP = null;
			secTypeSP = SecuritiesUtil.getSecType(new SP().put(PARAM_KEY_SEC_CODE, secTypesList.get(i)));
			secGroupItem.setSecGroup(secGroup);
			secGroupItem.setSecTypeOid(secTypeSP.getAsString(PARAM_KEY_SEC_TYPE_OID));
			secGroupItem.setSecClassOid(secClassSP.getAsString(PARAM_KEY_SEC_CLASS_OID));
			EntityUtil.saveOrUpdateEntity(secGroupItem);
		}

	}

	private String generateIssueLimitNo(SP spIn) throws KSPException {
		String issueLimitNo = null;

		for (int i = 1; i < 999; ++i) {
			StringBuilder tmpIssueLimitNoBld = new StringBuilder(spIn.getAsString(PARAM_KEY_ISSUER_MBR));

			if (!tmpIssueLimitNoBld.toString().isEmpty()) {
				if (i < 10)
					tmpIssueLimitNoBld.append("0");
				if (i < 100)
					tmpIssueLimitNoBld.append("0");

				tmpIssueLimitNoBld.append(i);
				LmtIssueLimit tmpIssueLim = SecuritiesUtil.getDefinedLimit(tmpIssueLimitNoBld.toString(), EMPTY);
				if (tmpIssueLim == null) {
					issueLimitNo = tmpIssueLimitNoBld.toString();
					break;
				}
			}
		}

		return issueLimitNo;

	}

	@SuppressWarnings("unchecked")
	private void checkopStatAlreadyStatGiris(String issuerMbrIdOid, String secClassOid, String secGroupOid,
	        String startDate, String endDate, BigDecimal amount) throws KSPException, DaoException {
		StringBuilder queryBuilder = new StringBuilder();

		queryBuilder.append("select issueLimit                                          ");
		queryBuilder.append("  from LmtIssueLimit issueLimit                            ");
		queryBuilder.append(" where issueLimit.issuerMbrOid=:issuerMbrIdOid             ");
		queryBuilder.append("  and issueLimit.secClassOid=:secClassOid                  ");
		queryBuilder.append("  and issueLimit.secGroup.objid=:secGroupOid               ");
		queryBuilder.append("  and issueLimit.startDate=to_date(:startDate, 'yyyymmdd') ");
		queryBuilder.append("  and issueLimit.endDate=to_date(:endDate,  'yyyymmdd')    ");
		queryBuilder.append("  and issueLimit.amount=:amount                            ");
		queryBuilder.append("  and issueLimit.opStat=:opStat                            ");

		Query<LmtIssueLimit> limitQuery = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		limitQuery.setParameter("issuerMbrIdOid", issuerMbrIdOid);
		limitQuery.setParameter("secClassOid", secClassOid);
		limitQuery.setParameter("secGroupOid", secGroupOid);
		limitQuery.setParameter("startDate", startDate);
		limitQuery.setParameter("endDate", endDate);
		limitQuery.setParameter("amount", amount);
		limitQuery.setParameter("opStat", STAT_GIRIS);

		if (!limitQuery.list().isEmpty()) {
			throw new KSPException(ErrorConstants.LM002_errorCode, "Aynı kriterlere sahip GR durumunda kayıt mevcuttur!");
		}

	}

	@SuppressWarnings("unchecked")
	private List<Object[]> getExistSecGroup(String secClassOid) throws MksException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select count(*), secGroupItem.secGroup.objid  ");
		queryBuilder.append("  from LmtSecGroupItem secGroupItem           ");
		queryBuilder.append(" where secGroupItem.secClassOid =:secClassOid ");
		queryBuilder.append(" group by secGroupItem.secGroup.objid         ");

		Query<Object[]> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("secClassOid", secClassOid);

		return query.list();

	}

	private List<String> getSecTypesList(SP spIn) throws KSPException {

		int numberOfSecTypes = spIn.getSize(PARAM_KEY_LIST);
		List<String> secTypesList = new ArrayList<>();

		for (int i = 0; i < numberOfSecTypes; i++)
			secTypesList.add(spIn.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE));

		return secTypesList;
	}

	@SuppressWarnings("unchecked")
	private List<String> getSecGroupItems(String secGroupObjectId) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select st.secTypeCode                           ");
		queryBuilder.append("  from LmtSecGroupItem secGroupItem, SecType st ");
		queryBuilder.append(" where secGroupItem.secTypeOid = st.objid       ");
		queryBuilder.append("   and secGroupItem.secGroup.objid=:secGroupOid ");

		Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("secGroupOid", secGroupObjectId);

		return query.list();

	}

	@SuppressWarnings("unchecked")
	private List<LmtOperation> getLmtOperations(String issueLimitObjectId) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select lmtOp                               ");
		queryBuilder.append("  from LmtOperation lmtOp                  ");
		queryBuilder.append(" where lmtOp.issueLimit.objid=:issueLimOid ");

		Query<LmtOperation> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("issueLimOid", issueLimitObjectId);

		return query.list();

	}

	@SuppressWarnings("unchecked")
	private List<LmtIssueLimitsIsinRel> getLmtIssueLimitsIsinRel(String issueLimitObjectId) throws DaoException {

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select isinRel                                   ");
		queryBuilder.append("  from LmtIssueLimitsIsinRel isinRel             ");
		queryBuilder.append(" where isinRel.lmtIssueLimitOid =:issueLimObjid  ");

		Query<LmtIssueLimitsIsinRel> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("issueLimObjid", issueLimitObjectId);

		return query.list();
	}
}