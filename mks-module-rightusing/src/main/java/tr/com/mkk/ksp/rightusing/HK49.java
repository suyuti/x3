/*
 * Created on 14.Şub.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.rightusing;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_BRANCH_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CASH_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORRBANK_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTOM_COMMENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZ_A_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZ_K_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HIDDEN_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_EFT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPEN_CLOSE_FLAG_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORTAKLIKTAN_CIKARMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORT_A_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORT_K_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAYMENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RU_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEM_A_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEM_K_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MKK_DIST_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OPEN_CLOSE_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RU_REF_OID;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.ACIK;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.QUERY_PARAM_TRANS_OID;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DividendApprove;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author hpekgoz
 * 
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.RightUsing)
public class HK49 implements ErrorConstants, KSPConstants {

	/**
	 * <b>Servis adi: </bSERVICE_HK_HK49_GET_DIVIDEND_APPROVE_LIST <br>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK49_GET_DIVIDEND_APPROVE_LIST)
	public SP getDividendApproveList(SP spIn) throws KSPException {
		SP resultSp = new SP();

		try {
			String ruRefNo        = spIn.getAsString(PARAM_KEY_REF_NO);
			String isin           = spIn.getAsString(PARAM_KEY_ISIN);
			String openCloseFlag  = getOpenCloseFlagValue(spIn.getAsString(PARAM_KEY_OPEN_CLOSE_FLAG));
			RightUsingInfo ruInfo = getRUInfo(isin, ruRefNo);
			
			List<DividendApprove> list = getDividendApproveList(openCloseFlag, RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString(PARAM_KEY_ISIN_OID), ruInfo.getObjid());
			
			for (int i = 0; i < list.size(); i++) {
				DividendApprove dividendApprove = list.get(i);
				resultSp.put(PARAM_KEY_HIDDEN_TABLE, i, PARAM_KEY_REF_NO,               ruRefNo);
				resultSp.put(PARAM_KEY_HIDDEN_TABLE, i, PARAM_KEY_ISIN,                 isin);
				resultSp.put(PARAM_KEY_HIDDEN_TABLE, i, PARAM_KEY_TOTAL_AMOUNT,         dividendApprove.getTotalAmount());
				resultSp.put(PARAM_KEY_HIDDEN_TABLE, i, PARAM_KEY_OPEN_CLOSE_FLAG,      dividendApprove.getOpenCloseFlag());
				resultSp.put(PARAM_KEY_HIDDEN_TABLE, i, PARAM_KEY_OPEN_CLOSE_FLAG_DESC, dividendApprove.getOpenCloseFlag().equals(KSPConstants.EVET) ? RightUsingConstants.SEC_TYPE_DESC_OPEN : RightUsingConstants.SEC_TYPE_DESC_CLOSE);
			}
			
			String currCodeOid = getCurrencyCodeOid(ruInfo.getObjid());

			resultSp.put(PARAM_KEY_CASH_AMOUNT,
			        RightUsingUtil.getCashAmount(RightUsingUtil.getCorrBankBranchOid(currCodeOid),
			                RightUsingUtil.getCorrBankDivAccNo(RightUsingUtil.getCorrBankBranchOid(currCodeOid), currCodeOid),
			                ruInfo.getMbrIdOid(), currCodeOid).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return resultSp;
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK49_DIVIDEND_APPROVE_CONFIRM <br>
	 * <b>Amac: </b> Temettü dağıtım işlemini yapar. Girilen bir Temettü Dağıtım
	 * kaydına ait Hak Kullanım sahipleri listesinde bulunan ve durum kodu GR
	 * olan kayıtları bulup nakit ödeme mesajı oluşturur. <br>
	 * <b>Spect: </b>Hak Kullanım HK48 Giriş <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK49_DIVIDEND_APPROVE_CONFIRM)
	public SP dividendApproveConfirm(SP spIn) throws KSPException {

		String ruInfoOid = "";
		boolean controlAdded = false;
		boolean ort = false;
		try {
			Session session = HibernateUtil.getSession();
			
			String ruRefNo       = spIn.getAsString(PARAM_KEY_REF_NO);
			String valorDate     = spIn.getAsString(PARAM_KEY_VALOR_DATE);
			String isin          = spIn.getAsString(PARAM_KEY_ISIN);
			String openCloseFlag = spIn.getAsString(PARAM_KEY_OPEN_CLOSE_FLAG);
			String totalAmount   = spIn.getAsString(PARAM_KEY_TOTAL_AMOUNT);
			
			String todayStr = new MKKDateTime(true).toDateString();
			
			RightUsingInfo ruInfo          = getRUInfo(isin, ruRefNo);
			Isin ruInfoIsin                = session.get(IsinsMic.class, ruInfo.getIsinMicOid()).getIsin();
			String currCodeOid             = getCurrencyCodeOid(ruInfo.getObjid());
			String corrBankBranchOid       = RightUsingUtil.getCorrBankBranchOid(currCodeOid);
			String corrBankAccNo           = RightUsingUtil.getCorrBankDivAccNo(corrBankBranchOid, currCodeOid);
			String transferDistDivBalances = CacheUtil.getGeneralParamByKeyCode("HACIZLI_TEMETTU_KARSILIGINI_AKTAR", "").getKeyValue();
			
			boolean isOpenCloseFlagNotEmpty         = StringUtils.isNotEmpty(openCloseFlag);
			boolean isTransferDistDivBalancesActive = RightUsingConstants.EVET.equals(transferDistDivBalances);
		
			Query<Integer> entQuery = session.createQuery("select 1 from DividentUpdateEntry as divEnt, RightUsers as ru where divEnt.secRuOid = ru.objid and divEnt.state=:opStat and ru.ruRefOid = :ruRefOid ");
			entQuery.setParameter(QUERY_PARAM_RU_REF_OID, ruInfo.getObjid());
			entQuery.setParameter(QUERY_PARAM_OP_STAT,    RightUsingConstants.STATE_GIRIS);
			
			if (!entQuery.list().isEmpty())
				throw new KSPException(ErrorConstants.HK95_errorCode, "Hak Kullanım sahipleri kayıt güncelleme listesinde GİRİŞ durumunda bekleyen kayıt olmamalıdır.");

			ruInfoOid = ruInfo.getObjid();
			
			//DIV_PAYMENT_PROGRESS_CONTROL tablosuna ayrı bir transaction'da kayıt atılır
			SP controlSP = new SP();
			controlSP.put(PARAM_KEY_OP_TYPE,    RightUsingConstants.STARTED);
			controlSP.put(PARAM_KEY_REF_NO_OID, ruInfoOid);
			controlSP.setServiceName(MksServiceEnum.HK49_PROCESS_DIV_PAYMENT_CONTROL);
			ServiceExecuter.executeInNewTx(controlSP);
			
			controlAdded = true;

			List<DividendApprove> dividendApproveList = getDividendApproveList(openCloseFlag, ruInfoIsin.getObjid(), ruInfoOid);

			if (dividendApproveList.isEmpty())
				throw new KSPException(HK55_errorCode, "Refno ve Isin icin Durum kodu GR olan kayit olmali");

			if (!valorDate.equals(todayStr))
				throw new KSPException(MB002_errorCode, "ValorTarihi guncel tarihe esit olmalidir");

			DividendApprove dividendApprove = null;
			
			for (int i = 0; i < dividendApproveList.size(); i++) {
				dividendApprove = dividendApproveList.get(i);
				
				BigDecimal totalPayment = HK48.getTotalPayment(ruInfo, dividendApprove.getOpenCloseFlag());
				
				if (totalPayment.compareTo(dividendApprove.getTotalAmount()) != 0) 
					throw new KSPException(ErrorConstants.HK56_errorCode,
							"ttdo listesinde Hak kullandırım ref no + ISIN kodu bazında yaratılan GR durumundaki kayda ait Toplam Miktar, MKK Haciz İştirak Flag=FALSE olan ve MKK ödeme referans numarası boş olan  temettü tutarlarının toplamına eşit olmalıdır");
			}

			StringBuilder mainQueryBuilder = new StringBuilder();
			mainQueryBuilder.append("  select rUser.objid, rUser.mkkDistFlag, rUser.mbrIdOid, rUser.ruBalance, rUser.opType, sad.openCloseFlag, sad.addDefCode ");
			mainQueryBuilder.append("    from RightUsers rUser, RightUsingInfo ruInfo, SecAdditionalDef sad                                                    ");
			mainQueryBuilder.append("   where rUser.ruRefOid  = ruInfo.objid                                                                                   ");
			mainQueryBuilder.append("     and rUser.addDefOid = sad.objid                                                                                      ");
			mainQueryBuilder.append("     and ruInfo.refNo    = :refNo                                                                                         ");
			mainQueryBuilder.append("     and rUser.opStat    = :opStat                                                                                        ");
			mainQueryBuilder.append("     and rUser.mbrIdOid != :mbrIdOid                                                                                      ");
			mainQueryBuilder.append("     and rUser.opType in (:opTypeList)                                                                                    ");
			mainQueryBuilder.append("     and rUser.corrBankTransOid is null                                                                                   ");
			
			if(isOpenCloseFlagNotEmpty)
				mainQueryBuilder.append(" and sad.openCloseFlag = :openCloseFlag                                                                               ");
			
			if (!isTransferDistDivBalancesActive)
				mainQueryBuilder.append(" and rUser.mkkDistFlag = :mkkDistFlag                                                                                 ");
			
			Query<Object[]> mainQuery = session.createQuery(mainQueryBuilder.toString());
			mainQuery.setParameter(QUERY_PARAM_REF_NO,           ruRefNo);
			mainQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			mainQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			mainQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);
			
			if(isOpenCloseFlagNotEmpty)
				mainQuery.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);
			
			if (!isTransferDistDivBalancesActive)
				mainQuery.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);
			
			List<Object[]> list = mainQuery.list();
			
			if (list.isEmpty())
				throw new KSPException(H066_errorCode, "ISIN + Hak Kullanim RefNo'ya ait HAK KULLANIM SAHİPLERİ listesinde durum kodu 'GR' olan kayıt olmalıdır");
			
			BigDecimal totalPayment = HK48.getTotalPayment(ruInfo, openCloseFlag);
			BigDecimal amount       = RightUsingUtil.getCashAmount(corrBankBranchOid, corrBankAccNo, ruInfo.getMbrIdOid(), currCodeOid);

			if (totalPayment.compareTo(amount) > 0)
				throw new KSPException(ErrorConstants.B042_errorCode, "Muhabir bankahesap bakiye listesinde ihracci uye bazinda odeme icin yeterli bakiye olmalidir.");

			try {
				session.refresh(dividendApprove, LockOptions.UPGRADE.setTimeOut(LockOptions.NO_WAIT));
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String mkkMbrIdOid = new MemberModel().findByMbrId(KSPConstants.MKK_CODE).getObjid();
			SP mbrSp  = new SP();
			SP userSp = new SP();
			
			boolean willProcess;
			String secAddDef;
			String openCloseFlagForAmount;

			String ruObjid;
			String ruMkkDistFlag;
			String ruMbrIdOid;
			BigDecimal ruBalance;
			String ruOpType;
			String mbrIdOid;
			String amountKey;
			
			for (Object[] row : list) {

				willProcess = row[5].toString().equals(openCloseFlag);
				secAddDef = row[6].toString();
				openCloseFlagForAmount = row[5].toString();

				ruObjid = row[0].toString();
				ruMkkDistFlag = row[1].toString();
				ruMbrIdOid = row[2].toString();
				ruBalance = (BigDecimal) row[3];
				ruOpType = row[4].toString();

				if (openCloseFlag.equals("") || willProcess) {
					// Hacizli kıymetler MKK'ya ödenecek şekilde toplanır
					if (RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag)) {
						if (mbrSp.existsKey(mkkMbrIdOid, 0, PARAM_KEY_AMOUNT)) {
							mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_AMOUNT, mbrSp.get(mkkMbrIdOid, 0, PARAM_KEY_AMOUNT).toBigDecimal().add(ruBalance));
						}
						else {
							mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_AMOUNT, ruBalance);
						}
					}
					else {
						if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_AMOUNT)) {
							mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_AMOUNT).toBigDecimal().add(ruBalance));
						}
						else {
							mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_AMOUNT, ruBalance);
						}
					}
					if ((ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
							&& openCloseFlagForAmount.equals(KSPConstants.EVET) && !secAddDef.startsWith(RightUsingConstants.AK_ADD_DEF_CODE)) {
						if (RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag)) {
							if (mbrSp.existsKey(mkkMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT))
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT, mbrSp.get(mkkMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT, ruBalance);
						}
						else {
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_TEM_A_AMOUNT, ruBalance);
						}
					}

					else if ((ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_BRUT) || ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_NET))
							&& (openCloseFlagForAmount.equals(KSPConstants.HAYIR) || secAddDef.startsWith(RightUsingConstants.AK_ADD_DEF_CODE))) {
						if (RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag)) {
							if (mbrSp.existsKey(mkkMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT))
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT, mbrSp.get(mkkMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT, ruBalance);
						}
						else {
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_TEM_K_AMOUNT, ruBalance);
						}
					}
					else if (ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlagForAmount.equals(KSPConstants.EVET)) {
						if (RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag)) {
							if (mbrSp.existsKey(mkkMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT))
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT, mbrSp.get(mkkMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT, ruBalance);
						}
						else {
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_DUZ_A_AMOUNT, ruBalance);
						}
					}
					else if (ruOpType.equals(KSPConstants.RU_OPCODE_TEMETTU_FARK) && openCloseFlagForAmount.equals(KSPConstants.HAYIR)) {
						if (RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag)) {
							if (mbrSp.existsKey(mkkMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT))
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT, mbrSp.get(mkkMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(mkkMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT, ruBalance);
						}
						else {
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_DUZ_K_AMOUNT, ruBalance);
						}
					}
					else if (ruOpType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET) && openCloseFlagForAmount.equals(KSPConstants.EVET)) {
						if (RightUsingConstants.DIST_FLAG_F.equals(ruMkkDistFlag)) {
							ort = true;
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_ORT_A_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_ORT_A_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_ORT_A_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_ORT_A_AMOUNT, ruBalance);
						}
					}
					else if (ruOpType.equals(KSPConstants.RU_OPCODE_ORTAKLIKTAN_CIKARMA_NET) && openCloseFlagForAmount.equals(KSPConstants.HAYIR)) {
						if (RightUsingConstants.DIST_FLAG_F.equals(ruMkkDistFlag)) {
							ort = true;
							if (mbrSp.existsKey(ruMbrIdOid, 0, PARAM_KEY_ORT_K_AMOUNT))
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_ORT_K_AMOUNT, mbrSp.get(ruMbrIdOid, 0, PARAM_KEY_ORT_K_AMOUNT).toBigDecimal().add(ruBalance));
							else
								mbrSp.put(ruMbrIdOid, 0, PARAM_KEY_ORT_K_AMOUNT, ruBalance);
						}
					}
					if (!RightUsingConstants.DIST_FLAG_T.equals(ruMkkDistFlag))
						userSp.put(ruMbrIdOid, userSp.getSize(ruMbrIdOid), PARAM_KEY_OBJID, ruObjid);
				}
			}
			
			StringBuilder rUsersQueryBuilder = new StringBuilder();
			rUsersQueryBuilder.append("  select distinct rUsers.mbrIdOid,  rUsers.mkkDistFlag ");
			rUsersQueryBuilder.append("    from RightUsers rUsers                             ");
			rUsersQueryBuilder.append("   where rUsers.ruRefOid  = :ruRefOid                  ");
			rUsersQueryBuilder.append("     and rUsers.mbrIdOid != :mbrIdOid                  ");
			rUsersQueryBuilder.append("     and rUsers.opStat    = :opStat                    ");     
			rUsersQueryBuilder.append("     and rUsers.corrBankTransOid is null               ");
			rUsersQueryBuilder.append("     and rUsers.opType in (:opTypeList)                ");
			
			if (!isTransferDistDivBalancesActive)
				rUsersQueryBuilder.append(" and rUsers.mkkDistFlag = :mkkDistFlag             ");

			Query<Object[]> rUsersQuery = session.createQuery(rUsersQueryBuilder.toString());
			rUsersQuery.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);
			rUsersQuery.setParameter(QUERY_PARAM_RU_REF_OID,       ruInfo.getObjid());
			rUsersQuery.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			rUsersQuery.setParameter(QUERY_PARAM_MBR_ID_OID,       ruInfo.getMbrIdOid());
			
			if (!isTransferDistDivBalancesActive)
				rUsersQuery.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);
			
			List<Object[]> rUsersList = rUsersQuery.list();
			
			// Service SP for MB_DIVIDENT_PAYMENT_ENTRY
			SP spSendParams = new SP();
			spSendParams.putAll(spIn);
			spSendParams.put(PARAM_KEY_MSG_ID_OID,           spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			spSendParams.put(PARAM_KEY_INST_EFT_CODE,        "");
			spSendParams.put(PARAM_KEY_INST_BRANCH_CODE,     "");
			spSendParams.put(PARAM_KEY_BANK_ACC_NO,          "");
			spSendParams.put(PARAM_KEY_CUSTOM_COMMENT,       "");
			spSendParams.put(PARAM_KEY_VALOR_DATE,           valorDate);
			spSendParams.put(PARAM_KEY_ISIN,                 isin);
			spSendParams.put(PARAM_KEY_ISIN_OID,             ruInfoIsin.getObjid());
			spSendParams.put(PARAM_KEY_ISSUER_MBR_ID_OID,    ruInfo.getMbrIdOid());
			spSendParams.put(PARAM_KEY_RU_OID,               ruInfo.getObjid());
			spSendParams.put(PARAM_KEY_RU_REFNO,             ruInfo.getRefNo());
			spSendParams.put(PARAM_KEY_CURR_CODE,            RightUsingUtil.getCurrencyCode(currCodeOid));
			spSendParams.put(PARAM_KEY_CURR_CODE_OID,        currCodeOid);
			spSendParams.put(PARAM_KEY_BANK_BRANCH_CODE_OID, corrBankBranchOid);
			spSendParams.put(PARAM_KEY_CORRBANK_ACCOUNT_NO,  corrBankAccNo);
			spSendParams.put(PARAM_KEY_ORTAKLIKTAN_CIKARMA,  ort);
			
			Map<String, String> rightUsersMap = new HashMap<>();
			
			for (Object[] row : rUsersList) {
				String akMbrOid = row[0].toString();
				String distFlag = row[1].toString();
				
				if (RightUsingConstants.DIST_FLAG_T.equals(distFlag))
					akMbrOid = mkkMbrIdOid;
				
				if (!mbrSp.existsKey(akMbrOid, 0, PARAM_KEY_AMOUNT) || mbrSp.get(akMbrOid, 0, PARAM_KEY_AMOUNT).toBigDecimal().compareTo(BigDecimal.ZERO) <= 0)
					continue;

				spSendParams.put(PARAM_KEY_MBR_ID_OID,   akMbrOid);
				spSendParams.put(PARAM_KEY_AMOUNT,       mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_AMOUNT));
				spSendParams.put(PARAM_KEY_TEM_A_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_TEM_A_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_TEM_A_AMOUNT) : "0");
				spSendParams.put(PARAM_KEY_TEM_K_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_TEM_K_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_TEM_K_AMOUNT) : "0");
				spSendParams.put(PARAM_KEY_DUZ_A_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_DUZ_A_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_DUZ_A_AMOUNT) : "0");
				spSendParams.put(PARAM_KEY_DUZ_K_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_DUZ_K_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_DUZ_K_AMOUNT) : "0");
				spSendParams.put(PARAM_KEY_ORT_A_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_ORT_A_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_ORT_A_AMOUNT) : "0");
				spSendParams.put(PARAM_KEY_ORT_K_AMOUNT, mbrSp.existsKey(akMbrOid,   0, PARAM_KEY_ORT_K_AMOUNT) ? mbrSp.getAsString(akMbrOid, 0, PARAM_KEY_ORT_K_AMOUNT) : "0");
				
				spSendParams.setServiceName(MksServiceEnum.MB_DIVIDENT_PAYMENT_ENTRY);
				SP spGetParams = ServiceExecuter.execute(spSendParams);
				
				for (int l = 0; l < userSp.getSize(akMbrOid); l++) 
					rightUsersMap.put(akMbrOid, spGetParams.getAsString(PARAM_KEY_TRANS_OID));
			}
			
			for (Entry<String, String> rightUserRecords : rightUsersMap.entrySet()) 
				updateRightUsers(rightUserRecords.getValue(), openCloseFlag, isTransferDistDivBalancesActive, ruInfo.getObjid(),rightUserRecords.getKey());
			
			String mbrUserOid = new MbrUserModel().findMbrUserByMbrUsercode(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER)).getObjid();
			
			for (DividendApprove dividendApproveObject : dividendApproveList) 
				updateDividendApprove(dividendApproveObject.getObjid(), mbrUserOid);
			
			/**
			 * DIV_PAYMENT_PROGRESS_CONTROL tablosundaki kaydın durumu "F" olarak güncelleniyor.
			 */
			controlSP = new SP();
			controlSP.put(PARAM_KEY_OP_TYPE, RightUsingConstants.FINISHED);
			controlSP.put(PARAM_KEY_REF_NO_OID, ruInfo.getObjid());
			controlSP.setServiceName(MksServiceEnum.HK49_PROCESS_DIV_PAYMENT_CONTROL);
			ServiceExecuter.executeInNewTx(controlSP);
			
			Member ihracMember = CacheHelper.getCacheByOid(ruInfoIsin.getMbrIdOid(), Member.class);
			Currency currency  = CacheHelper.getCacheByOid(currCodeOid, Currency.class);
			
			SP paymentNofifSP = new SP();
			paymentNofifSP.put(PARAM_KEY_MBR_ID,       ihracMember.getMbrId());
			paymentNofifSP.put(PARAM_KEY_MBR_TITLE,    ihracMember.getTitle());
			paymentNofifSP.put(PARAM_KEY_PAYMENT_DATE, todayStr);
			paymentNofifSP.put(PARAM_KEY_PAYMENT_TYPE, RightUsingConstants.PROCESS_TYPE_DESC_TEMETTU);
			paymentNofifSP.put(PARAM_KEY_ISIN,         isin);
			paymentNofifSP.put(PARAM_KEY_CURRENCY,     currency != null ? currency.getCurrencyCode() : "");
			paymentNofifSP.put(PARAM_KEY_AMOUNT,       totalAmount);
			
			RightUsingUtil.makeNotification(paymentNofifSP, ErrorConstants._0000_errorCode, spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX),
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			        KSPConstants.PURPOSE_ISSUER_PAYMENT_NOTIF, KSPConstants.ITFA, "İhraççı Bilgilendirme", false);

			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX),
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			        RightUsingConstants.PURPOSE_CONFIRM_DIVIDENT_PAYMENT, KSPConstants.HAK_KULLANIM, "HK49Confirm", false);
		}
		catch (Exception e) {
			if (controlAdded) {
				SP controlSP = new SP();
				controlSP.put(PARAM_KEY_OP_TYPE, RightUsingConstants.ERROR);
				controlSP.put(PARAM_KEY_REF_NO_OID, ruInfoOid);
				controlSP.setServiceName(MksServiceEnum.HK49_PROCESS_DIV_PAYMENT_CONTROL);
				ServiceExecuter.executeInNewTx(controlSP);
			}
			
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SERVICE_HK_HK49_DIVIDEND_APPROVE_CANCEL <br>
	 * <b>Amac: </b> Temettü dağıtım işlemini yapar. Girilen bir Temettü Dağıtım
	 * kaydına ait Hak Kullanım sahipleri listesinde bulunan ve durum kodu GR
	 * olan kayıtları bulup nakit ödeme mesajı oluşturur. <br>
	 * <b>Spect: </b>Hak Kullanım HK48 Giriş <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_HK_HK49_DIVIDEND_APPROVE_CANCEL)
	public SP dividendApproveCancel(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String openCloseFlag  = spIn.getAsString(PARAM_KEY_OPEN_CLOSE_FLAG);
			RightUsingInfo ruInfo = getRUInfo(spIn.getAsString(PARAM_KEY_ISIN), spIn.getAsString(PARAM_KEY_REF_NO));
			
			List<DividendApprove> dividendApproveList = getDividendApproveList(openCloseFlag, session.get(IsinsMic.class, ruInfo.getIsinMicOid()).getIsin().getObjid(), ruInfo.getObjid());

			if (dividendApproveList.isEmpty())
				throw new KSPException(HK55_errorCode, "Refno ve Isin icin Durum kodu GR olan kayit olmali");
			
			String mbrUserOid = new MbrUserModel().findMbrUserByMbrUsercode(spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER)).getObjid();
			
			DividendApprove dividendApprove = dividendApproveList.get(0);	
			dividendApprove.setCancelledMbrUserOid(mbrUserOid);
			dividendApprove.setOpStat(RightUsingConstants.IPTAL);
			dividendApprove.setDateUpdated(new MKKDateTime().getDateTime());
			session.saveOrUpdate(dividendApprove);
			session.flush();
			
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString(PARAM_KEY_ORDER_INDEX), spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE), RightUsingConstants.PURPOSE_CANCEL_DIVIDENT_PAYMENT, KSPConstants.HAK_KULLANIM, "HK49Cancel", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static void updateRightUsers(String transOid, String openCloseFlag, boolean isTransferDistDivBalancesActive, String ruRefOid, String mbrIdOid)
	        throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String todayStr = new MKKDateTime(true).toDateString();
			
			StringBuilder sb = new StringBuilder();
			sb.append(" update RightUsers ru                                                                                          ");
			sb.append("    set ru.opStat = :opStat1, ru.corrBankTransOid = :transOid, ru.ruProcessDate = :date                        ");
			sb.append("         where ru.ruRefOid  = :ruRefOid                                                                        ");
			sb.append("           and ru.opStat    = :opStat                                                                          ");
			sb.append("           and ru.mbrIdOid  = :mbrIdOid                                                                        ");
			sb.append("           and ru.opType in (:opTypeList)                                                                      ");
			sb.append("           and ru.corrBankTransOid is null                                                                     ");
			sb.append("           and ru.divComState ='E'                                                                             ");

			if (StringUtils.isNotEmpty(openCloseFlag))
				sb.append("       and ru.addDefOid in (select a.objid from SecAdditionalDef a where a.openCloseFlag = :openCloseFlag) ");

			if (!isTransferDistDivBalancesActive)
				sb.append("       and ru.mkkDistFlag = :mkkDistFlag                                                                   ");
			

			Query<Object[]> updateRUQueryForDivComStateE = session.createQuery(sb.toString());
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_OP_STAT1,         RightUsingConstants.R_USER_IS_OK);
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_TRANS_OID,        transOid);
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_DATE,             todayStr);
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_RU_REF_OID,       ruRefOid);
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_MBR_ID_OID,       mbrIdOid);
			updateRUQueryForDivComStateE.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);

			if (StringUtils.isNotEmpty(openCloseFlag))
				updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);

			if (!isTransferDistDivBalancesActive)
				updateRUQueryForDivComStateE.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);                            
			
			updateRUQueryForDivComStateE.executeUpdate();
			
			StringBuilder sb1 = new StringBuilder();
			sb1.append(" update RightUsers ru                                                                                          ");
			sb1.append("    set ru.opStat = :opStat1, ru.corrBankTransOid = :transOid, ru.ruProcessDate = :date,                       ");
			sb1.append("        ru.divComState = 'E', ru.comissionDate = :date1                                                        ");
			sb1.append("         where ru.ruRefOid  = :ruRefOid                                                                        ");
			sb1.append("           and ru.opStat    = :opStat                                                                          ");
			sb1.append("           and ru.mbrIdOid  = :mbrIdOid                                                                        ");
			sb1.append("           and ru.opType in (:opTypeList)                                                                      ");
			sb1.append("           and ru.corrBankTransOid is null                                                                     ");
			sb1.append("           and ru.divComState ='H'                                                                             ");

			if (StringUtils.isNotEmpty(openCloseFlag))
				sb1.append("       and ru.addDefOid in (select a.objid from SecAdditionalDef a where a.openCloseFlag = :openCloseFlag) ");

			if (!isTransferDistDivBalancesActive)
				sb1.append("       and ru.mkkDistFlag = :mkkDistFlag                                                                   ");
			

			Query<Object[]> updateRUQueryForDivComStateH = session.createQuery(sb1.toString());
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_OP_STAT1,         RightUsingConstants.R_USER_IS_OK);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_TRANS_OID,        transOid);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_DATE,             todayStr);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_DATE_1,           todayStr);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_RU_REF_OID,       ruRefOid);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_OP_STAT,          RightUsingConstants.GIRIS);
			updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_MBR_ID_OID,       mbrIdOid);
			updateRUQueryForDivComStateH.setParameterList(QUERY_PARAM_OP_TYPE_LIST, HK48.QUERY_OP_TYPES);
			
			if (StringUtils.isNotEmpty(openCloseFlag))
				updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);

			if (!isTransferDistDivBalancesActive)
				updateRUQueryForDivComStateH.setParameter(QUERY_PARAM_MKK_DIST_FLAG, RightUsingConstants.DIST_FLAG_F);

			updateRUQueryForDivComStateH.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	public void updateDividendApprove(String dividendApproveOid, String approvedMbrUserOid) throws KSPException {
		try {
			Session session  = HibernateUtil.getSession();

			DividendApprove dividendApprove = session.get(DividendApprove.class, dividendApproveOid);
			dividendApprove.setApprovedMbrUserOid(approvedMbrUserOid);
			dividendApprove.setOpStat(RightUsingConstants.ONAY);
			dividendApprove.setDateUpdated(new MKKDateTime().getDateTime());
			
			EntityUtil.saveOrUpdateEntity(dividendApprove);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	@SuppressWarnings("unchecked")
	public static String getCurrencyCodeOid(String ruInfoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<String> query = session.createQuery("select ruInfoDivident.currCodeOid from RuInfoDivident ruInfoDivident where ruInfoDivident.ruRefOid = :ruRefOid ");
			query.setParameter(QUERY_PARAM_RU_REF_OID, ruInfoOid);

			List<String> resultList = query.list();

			if (!resultList.isEmpty())
				return resultList.get(0);
			else {
				query = session.createQuery("select squeeze.currCodeOid from SecRuSqueezeOut squeeze where squeeze.ruRefOid = :ruRefOid ");
				query.setParameter(QUERY_PARAM_RU_REF_OID, ruInfoOid);

				resultList = query.list();

				if (!resultList.isEmpty())
					return resultList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	// Ek tanimlar Acik/Kapali/Tumu seklinde iletilebilir
	public static String getOpenCloseFlagValue(String openCloseFlag) {
		if (openCloseFlag.equals(ACIK))
			openCloseFlag = KSPConstants.EVET;
		else if (openCloseFlag.equals(KAPALI))
			openCloseFlag = KSPConstants.HAYIR;
		else
			openCloseFlag = "";

		return openCloseFlag;
	}
	
	@SuppressWarnings("unchecked")
	public static List<DividendApprove> getDividendApproveList(String openCloseFlag, String isinOid, String ruInfoOid) throws DaoException {
		Session session = HibernateUtil.getSession();

		StringBuilder dividendApproveQueryBuilder = new StringBuilder();
		dividendApproveQueryBuilder.append("  select dividendApprove                                ");
		dividendApproveQueryBuilder.append("    from DividendApprove dividendApprove                ");
		dividendApproveQueryBuilder.append("   where dividendApprove.ruRefOid = :ruRefOid           ");
		dividendApproveQueryBuilder.append("     and dividendApprove.opStat   = :opStat             ");
		dividendApproveQueryBuilder.append("     and dividendApprove.isinOid  = :isinOid            ");

		if (StringUtils.isNotEmpty(openCloseFlag))
			dividendApproveQueryBuilder.append(" and dividendApprove.openCloseFlag = :openCloseFlag ");

		Query<DividendApprove> dividendApproveQuery = session.createQuery(dividendApproveQueryBuilder.toString());
		dividendApproveQuery.setParameter(QUERY_PARAM_RU_REF_OID, ruInfoOid);
		dividendApproveQuery.setParameter(QUERY_PARAM_OP_STAT,    RightUsingConstants.GIRIS);
		dividendApproveQuery.setParameter(QUERY_PARAM_ISIN_OID,   isinOid);

		if (StringUtils.isNotEmpty(openCloseFlag))
			dividendApproveQuery.setParameter(QUERY_PARAM_OPEN_CLOSE_FLAG, openCloseFlag);

		return dividendApproveQuery.list();
	}

	public static RightUsingInfo getRUInfo(String isin, String ruRefNo) throws KSPException {
		RightUsingInfo ruInfo = RightUsingUtil.getRUInfoByRefNo(ruRefNo);

		if (null == ruInfo || !RightUsingUtil.getIsinMicFromOid(ruInfo.getIsinMicOid()).getAsString(PARAM_KEY_ISIN).equals(isin))
			throw new KSPException(HK23_errorCode, "Hak Kullandirim Refno + ISIN Kodu + Ihtacci Uye icin Hak Kullanim Sahipleri listesinde temettu odemesi tanimli olmalidir");
		
		return ruInfo;
	}
}