
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Date;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.DormantAccount;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */

public class TH104_C_AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH104_C_GET_DOR_ACC Girilen sicil numarasına veya üye adı ve hesap numarasına göre hesap hareketsizleştirme tablolarındaki aktif kayıtları çeker.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_GET_DOR_ACC, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_C_GET_DOR_ACC)
 public static CSBag getDormantAccounts(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			String regNo = inBag.get("REG_NO").toString();
			String mbrId = inBag.get("MBR_ID").toString();
			String mbrAccNo = inBag.get("MBR_ACC_NO").toString();
			String csdAccIdOid = "";
			String regNoOid = "";

			if (!"".equals(regNo)) {
				Investor inv = AccountUtil.getInvestorByRegNo(regNo);
				if (null == inv)
					throw new KSPException(YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");
				else
					regNoOid = inv.getObjid();
			}

			if (!"".equals(mbrId) && !"".equals(mbrAccNo)) {
				SP spTemp = new SP();
				SP spAim = null;
				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spTemp.put("MEMBER_ID", mbrId);
				spTemp.put("ACC_NO", mbrAccNo);
				spAim = ServiceExecuter.execute(spTemp);
				if (!spAim.existsKey("ACC_OID"))
					throw new KSPException(TM114_errorCode, "Hesap No üyede açılmış olmalıdır.");
				else
					csdAccIdOid = spAim.getAsString("ACC_OID");
			}

			String sqlStr = "select da from DormantAccount da where ";

			if ("".equals(csdAccIdOid) && !"".equals(regNoOid))
				sqlStr += "da.investor.objid = :regNoOid ";
			else if ("".equals(regNoOid) && !"".equals(csdAccIdOid))
				sqlStr += "da.account.objid = :csdAccIdOid ";
			else {
				sqlStr += "da.investor.objid = :regNoOid ";
				sqlStr += "and da.account.objid = :csdAccIdOid ";
			}

			sqlStr += "and da.controlFlag > 0 ";
			sqlStr += "order by da.opDate desc,da.opTime desc ";

			Query<?> query = session.createQuery(sqlStr);

			if (!"".equals(regNoOid))
				query.setParameter("regNoOid", regNoOid);

			if (!"".equals(csdAccIdOid))
				query.setParameter("csdAccIdOid", csdAccIdOid);

			Iterator it = query.iterate();
			DormantAccount dorAcc = null;
			int index = 0;
			String firstName = null;
			String lastName = null;
			String title = null;

			while (it.hasNext()) {

				dorAcc = (DormantAccount) it.next();
				if (dorAcc.getControlFlag().intValue() > 0) {
					outBag.put("DOR_ACC_TABLE", index, "DOR_ACC_OID", dorAcc.getObjid());
					outBag.put("DOR_ACC_TABLE", index, "ACC_OID", dorAcc.getAccount().getObjid());
					outBag.put("DOR_ACC_TABLE", index, "REG_NO_OID", dorAcc.getInvestor().getObjid());
					outBag.put("DOR_ACC_TABLE", index, "REG_NO", dorAcc.getInvestor().getRegistryNo());
					firstName = null != dorAcc.getInvestor().getFirstName() ? dorAcc.getInvestor().getFirstName() + " " : "";
					lastName = null != dorAcc.getInvestor().getLastName() ? dorAcc.getInvestor().getLastName() + " " : "";
					title = null != dorAcc.getInvestor().getTitle() ? dorAcc.getInvestor().getTitle() : "";
					outBag.put("DOR_ACC_TABLE", index, "NAME_TITLE", firstName + lastName + title);

					SP spTemp = new SP();
					SP spMbr = null;
					spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					spTemp.put("ACC_OID", dorAcc.getAccount().getObjid());
					spMbr = ServiceExecuter.execute(spTemp);
					outBag.put("DOR_ACC_TABLE", index, "MBR_ID", spMbr.getAsString("MBR_ID"));
					spTemp.clear();

					SP spAcc = null;
					spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					spTemp.put("OID", dorAcc.getAccount().getObjid());
					spAcc = ServiceExecuter.execute(spTemp);
					outBag.put("DOR_ACC_TABLE", index, "MBR_ACC_NO", spAcc.getAsString("ACC_NO"));
					spTemp.clear();

					outBag.put("DOR_ACC_TABLE", index, "SENDER", dorAcc.getSender());
					outBag.put("DOR_ACC_TABLE", index, "FILE_NO", dorAcc.getFileNo());
					outBag.put("DOR_ACC_TABLE", index, "OP_TYPE", dorAcc.getOpType());
					outBag.put("DOR_ACC_TABLE", index, "AMOUNT", dorAcc.getAmount().toString());
					outBag.put("DOR_ACC_TABLE", index, "OP_DATE", MKKDateTimeUtil.formatAsDateDot(dorAcc.getOpDate()));
					outBag.put("DOR_ACC_TABLE", index, "OP_TIME", new MKKDateTime(dorAcc.getOpTime()).toTimeString(":"));

					boolean hasDorAcc;
					if ((AccountConstants.ACC_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.ACC_DOR_ACC_FLAG)
						hasDorAcc = true;
					else
						hasDorAcc = false;

					String hasDorAccStr = hasDorAcc ? "Var" : "Yok";
					outBag.put("DOR_ACC_TABLE", index, "HAS_HRKTSZ", hasDorAccStr);

					boolean hasDorAccPlBal;
					if ((AccountConstants.PL_BLK_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.PL_BLK_DOR_ACC_FLAG)
						hasDorAccPlBal = true;
					else
						hasDorAccPlBal = false;

					String hasDorAccPlBalStr = hasDorAccPlBal ? "Var" : "Yok";
					outBag.put("DOR_ACC_TABLE", index, "HAS_DOR_ACC_PL_BAL", hasDorAccPlBalStr);

					boolean hasDorAccInst;
					if ((AccountConstants.INST_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.INST_DOR_ACC_FLAG)
						hasDorAccInst = true;
					else
						hasDorAccInst = false;

					String hasDorAccInstStr = hasDorAccInst ? "Var" : "Yok";
					outBag.put("DOR_ACC_TABLE", index, "HAS_DOR_ACC_INST", hasDorAccInstStr);

					outBag.put("DOR_ACC_TABLE", index, "ACC_BANNED_STAT", dorAcc.getAccount().getAccBannedStat());
					index++;
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_GET_DOR_ACC_PL_BALANCES <br>
	 * <b>Amac: </b> Seçilen Hesap için Rehin bakiyesi bloke (dor_acc_pl_balance) kayıtlarını döndürür <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_GET_DOR_ACC_PL_BALANCES, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_C_GET_DOR_ACC_PL_BALANCES)
 public static CSBag getDorAccPlBalances(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spPlBal = null;
		try {

			String dorAccOid = inBag.get("DOR_ACC_OID").toString();
			String fltrRcvMbrId = inBag.existsBagKey("RCV_MBR_ID") ? inBag.get("RCV_MBR_ID").toString() : ""; // filtrelenecek
																												// üye
			String fltrRcvMbrAccNo = inBag.existsBagKey("RCV_MBR_ACC_NO") ? inBag.get("RCV_MBR_ACC_NO").toString() : ""; // filtrelenecek
																															// üye
																															// hesap
																															// no

			SP spTemp = new SP();
			spTemp.setServiceName(MksServiceEnum.MKK_RT_LIST_DOR_ACC_PL_BALANCE);
			spTemp.put("ACC_OID", dorAccOid);
			spPlBal = ServiceExecuter.execute(spTemp);
			spTemp.clear();

			SP spTempOut = null;
			String sdrMbrId = null;
			String sdrMbrAccNo = null;
			String sdrSubAccCode = null;
			String rcvMbrId = null;
			String rcvMbrAccNo = null;
			String rcvSubAccCode = null;
			String isin = null;
			String mic = null;
			String addDefCode = null;
			String balance = null;
			int fltrIndex = 0;

			for (int i = 0; i < spPlBal.getSize("TABLE"); i++) {

				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				spTemp.put("OID", spPlBal.getAsString("TABLE", i, "SDR_MBR_ID_OID"));
				spTempOut = ServiceExecuter.execute(spTemp);
				sdrMbrId = spTempOut.getAsString("MBR_ID");
				spTemp.clear();
				spTempOut.clear();

				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spTemp.put("OID", spPlBal.getAsString("TABLE", i, "SDR_ACC_ID_OID"));
				spTempOut = ServiceExecuter.execute(spTemp);
				sdrMbrAccNo = spTempOut.getAsString("ACC_NO");
				spTemp.clear();
				spTempOut.clear();

				SubAccount subAcc = CacheHelper.getCacheByOid(spPlBal.getAsString("TABLE", i, "SDR_SUB_ACC_CODE_OID"), SubAccount.class);
				sdrSubAccCode = subAcc.getSubAccCode();

				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				spTemp.put("OID", spPlBal.getAsString("TABLE", i, "RCV_MBR_ID_OID"));
				spTempOut = ServiceExecuter.execute(spTemp);
				rcvMbrId = spTempOut.getAsString("MBR_ID");
				spTemp.clear();
				spTempOut.clear();

				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spTemp.put("OID", spPlBal.getAsString("TABLE", i, "RCV_ACC_ID_OID"));
				spTempOut = ServiceExecuter.execute(spTemp);
				rcvMbrAccNo = spTempOut.getAsString("ACC_NO");
				spTemp.clear();
				spTempOut.clear();

				subAcc = CacheHelper.getCacheByOid(spPlBal.getAsString("TABLE", i, "RCV_SUB_ACC_CODE_OID"), SubAccount.class);
				rcvSubAccCode = subAcc.getSubAccCode();

				SP spIsinMic = AccountUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC(spPlBal.getAsString("TABLE", i, "ISIN_MIC_OID"));
				isin = spIsinMic.getAsString("ISIN");
				mic = spIsinMic.getAsString("MIC");

				SP spAddDef = AccountUtil.call_SECURITIES_GET_DEFINED_ADD_DEF(spPlBal.getAsString("TABLE", i, "ADD_DEF_CODE_OID"));
				addDefCode = spAddDef.getAsString("ADD_DEF_CODE");

				balance = spPlBal.getAsString("TABLE", i, "PL_BALANCE");

				if (!"".equals(fltrRcvMbrId) && !"".equals(fltrRcvMbrAccNo)) {
					if (fltrRcvMbrId.equals(rcvMbrId) && fltrRcvMbrAccNo.equals(rcvMbrAccNo)) {
						outBag.put("PL_BAL_TABLE", fltrIndex, "PL_BALANCE_OID", spPlBal.getAsString("TABLE", i, "PL_BALANCE_OID"));
						outBag.put("PL_BAL_TABLE", fltrIndex, "SDR_MBR_ID", sdrMbrId);
						outBag.put("PL_BAL_TABLE", fltrIndex, "SDR_MBR_ACC_NO", sdrMbrAccNo);
						outBag.put("PL_BAL_TABLE", fltrIndex, "SDR_CSD_ACC_ID_OID", spPlBal.getAsString("TABLE", i, "SDR_ACC_ID_OID"));
						outBag.put("PL_BAL_TABLE", fltrIndex, "SDR_SUB_ACC_CODE", sdrSubAccCode);
						outBag.put("PL_BAL_TABLE", fltrIndex, "RCV_MBR_ID", rcvMbrId);
						outBag.put("PL_BAL_TABLE", fltrIndex, "RCV_MBR_ACC_NO", rcvMbrAccNo);
						outBag.put("PL_BAL_TABLE", fltrIndex, "RCV_SUB_ACC_CODE", rcvSubAccCode);
						outBag.put("PL_BAL_TABLE", fltrIndex, "MIC", mic);
						outBag.put("PL_BAL_TABLE", fltrIndex, "ISIN", isin);
						outBag.put("PL_BAL_TABLE", fltrIndex, "ADD_DEF_CODE", addDefCode);
						outBag.put("PL_BAL_TABLE", fltrIndex, "PL_BALANCE", balance);
						fltrIndex++;
					}
				}
				else {
					outBag.put("PL_BAL_TABLE", i, "PL_BALANCE_OID", spPlBal.getAsString("TABLE", i, "PL_BALANCE_OID"));
					outBag.put("PL_BAL_TABLE", i, "SDR_MBR_ID", sdrMbrId);
					outBag.put("PL_BAL_TABLE", i, "SDR_MBR_ACC_NO", sdrMbrAccNo);
					outBag.put("PL_BAL_TABLE", i, "SDR_CSD_ACC_ID_OID", spPlBal.getAsString("TABLE", i, "SDR_ACC_ID_OID"));
					outBag.put("PL_BAL_TABLE", i, "SDR_SUB_ACC_CODE", sdrSubAccCode);
					outBag.put("PL_BAL_TABLE", i, "RCV_MBR_ID", rcvMbrId);
					outBag.put("PL_BAL_TABLE", i, "RCV_MBR_ACC_NO", rcvMbrAccNo);
					outBag.put("PL_BAL_TABLE", i, "RCV_SUB_ACC_CODE", rcvSubAccCode);
					outBag.put("PL_BAL_TABLE", i, "MIC", mic);
					outBag.put("PL_BAL_TABLE", i, "ISIN", isin);
					outBag.put("PL_BAL_TABLE", i, "ADD_DEF_CODE", addDefCode);
					outBag.put("PL_BAL_TABLE", i, "PL_BALANCE", balance);
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_GET_DOR_ACC_INSTRUCTIONS <br>
	 * <b>Amac: </b> Seçilen Hesap için Talimat bloke (dor_acc_instructions) kayıtlarını döndürür <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_GET_DOR_ACC_INSTRUCTIONS, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_C_GET_DOR_ACC_INSTRUCTIONS)
 public static CSBag getDorAccInstructions(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spInst = null;
		try {

			String dorAccOid = inBag.get("DOR_ACC_OID").toString();
			String fltrRcvMbrId = inBag.existsBagKey("RCV_MBR_ID") ? inBag.get("RCV_MBR_ID").toString() : ""; // filtrelenecek
																												// üye
			String fltrRcvMbrAccNo = inBag.existsBagKey("RCV_MBR_ACC_NO") ? inBag.get("RCV_MBR_ACC_NO").toString() : ""; // filtrelenecek
																															// üye
																															// hesap
																															// no

			SP spTemp = new SP();
			spTemp.setServiceName(MksServiceEnum.INSTRUCTION_GET_DOR_ACC_INSTRUCTION_LIST);
			spTemp.put("DOR_ACC_OID", dorAccOid);
			spInst = ServiceExecuter.executeInNewTx(spTemp);
			spTemp.clear();

			String dorAccInstOid = null;
			String instId = null;
			String instCode = null;
			String sdrMbrId = null;
			String sdrMbrAccNo = null;
			String sdrSubAccCode = null;
			String rcvMbrId = null;
			String rcvMbrAccNo = null;
			String rcvSubAccCode = null;
			String instStat = null;
			String isin = null;
			String mic = null;
			String addDefCode = null;
			String amount = null;
			String remainder = null;
			Date vlStartDate = null;
			String vlStartTime = null;
			Date vlEndDate = null;
			String vlEndTime = null;
			String priority = null;
			int fltrIndex = 0;

			for (int i = 0; i < spInst.getSize("TABLE"); i++) {

				dorAccInstOid = spInst.getAsString("TABLE", i, "DOR_ACC_INST_OID");
				instId = spInst.getAsString("TABLE", i, "INST_ID");
				instCode = spInst.getAsString("TABLE", i, "INST_CODE");
				sdrMbrId = spInst.getAsString("TABLE", i, "SDR_MBR_ID");
				sdrMbrAccNo = spInst.getAsString("TABLE", i, "SDR_MBR_ACC_NO");
				sdrSubAccCode = spInst.getAsString("TABLE", i, "SDR_SUB_ACC_CODE");
				rcvMbrId = spInst.getAsString("TABLE", i, "RCV_MBR_ID");
				rcvMbrAccNo = spInst.getAsString("TABLE", i, "RCV_MBR_ACC_NO");
				rcvSubAccCode = spInst.getAsString("TABLE", i, "RCV_SUB_ACC_CODE");
				instStat = spInst.getAsString("TABLE", i, "INST_STAT");
				mic = spInst.getAsString("TABLE", i, "MIC");
				isin = spInst.getAsString("TABLE", i, "ISIN");
				addDefCode = spInst.getAsString("TABLE", i, "ADD_DEF_CODE");
				amount = spInst.getAsString("TABLE", i, "AMOUNT");
				remainder = spInst.getAsString("TABLE", i, "REMAINDER");
				vlStartDate = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(spInst.getAsString("TABLE", i, "VL_START_DATE"));
				vlStartTime = spInst.getAsString("TABLE", i, "VL_START_TIME");
				vlEndDate = MKKDateTimeUtil.parseMKKDateTimeDashFormattedString(spInst.getAsString("TABLE", i, "VL_END_DATE"));
				vlEndTime = spInst.getAsString("TABLE", i, "VL_END_TIME");
				priority = spInst.getAsString("TABLE", i, "PRIORITY");

				SP spAcc = null;
				spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spTemp.put("MEMBER_ID", sdrMbrId);
				spTemp.put("ACC_NO", sdrMbrAccNo);
				spAcc = ServiceExecuter.execute(spTemp);
				String sdrCsdAccIdOid = spAcc.getAsString("ACC_OID");

				if (!"".equals(fltrRcvMbrId) && !"".equals(fltrRcvMbrAccNo)) {
					if (fltrRcvMbrId.equals(rcvMbrId) && fltrRcvMbrAccNo.equals(rcvMbrAccNo)) {
						outBag.put("INST_TABLE", fltrIndex, "DOR_ACC_INST_OID", dorAccInstOid);
						outBag.put("INST_TABLE", fltrIndex, "INST_ID", instId);
						outBag.put("INST_TABLE", fltrIndex, "INST_CODE", instCode);
						outBag.put("INST_TABLE", fltrIndex, "SDR_MBR_ID", sdrMbrId);
						outBag.put("INST_TABLE", fltrIndex, "SDR_MBR_ACC_NO", sdrMbrAccNo);
						outBag.put("INST_TABLE", fltrIndex, "SDR_CSD_ACC_ID_OID", sdrCsdAccIdOid);
						outBag.put("INST_TABLE", fltrIndex, "SDR_SUB_ACC_CODE", sdrSubAccCode);
						outBag.put("INST_TABLE", fltrIndex, "RCV_MBR_ID", rcvMbrId);
						outBag.put("INST_TABLE", fltrIndex, "RCV_MBR_ACC_NO", rcvMbrAccNo);
						outBag.put("INST_TABLE", fltrIndex, "RCV_SUB_ACC_CODE", rcvSubAccCode);
						outBag.put("INST_TABLE", fltrIndex, "INST_STAT", instStat);
						outBag.put("INST_TABLE", fltrIndex, "MIC", mic);
						outBag.put("INST_TABLE", fltrIndex, "ISIN", isin);
						outBag.put("INST_TABLE", fltrIndex, "ADD_DEF_CODE", addDefCode);
						outBag.put("INST_TABLE", fltrIndex, "AMOUNT", amount);
						outBag.put("INST_TABLE", fltrIndex, "REMAINDER", remainder);
						outBag.put("INST_TABLE", fltrIndex, "VL_START_DATE", MKKDateTimeUtil.formatAsDateDot(vlStartDate));
						outBag.put("INST_TABLE", fltrIndex, "VL_START_TIME", new MKKDateTime(vlStartTime).toTimeString(":"));
						outBag.put("INST_TABLE", fltrIndex, "VL_END_DATE", MKKDateTimeUtil.formatAsDateDot(vlEndDate));
						outBag.put("INST_TABLE", fltrIndex, "VL_END_TIME", new MKKDateTime(vlEndTime).toTimeString(":"));
						outBag.put("INST_TABLE", fltrIndex, "PRIORITY", priority);
						fltrIndex++;
					}
				}
				else {
					outBag.put("INST_TABLE", i, "DOR_ACC_INST_OID", dorAccInstOid);
					outBag.put("INST_TABLE", i, "INST_ID", instId);
					outBag.put("INST_TABLE", i, "INST_CODE", instCode);
					outBag.put("INST_TABLE", i, "SDR_MBR_ID", sdrMbrId);
					outBag.put("INST_TABLE", i, "SDR_MBR_ACC_NO", sdrMbrAccNo);
					outBag.put("INST_TABLE", i, "SDR_CSD_ACC_ID_OID", sdrCsdAccIdOid);
					outBag.put("INST_TABLE", i, "SDR_SUB_ACC_CODE", sdrSubAccCode);
					outBag.put("INST_TABLE", i, "RCV_MBR_ID", rcvMbrId);
					outBag.put("INST_TABLE", i, "RCV_MBR_ACC_NO", rcvMbrAccNo);
					outBag.put("INST_TABLE", i, "RCV_SUB_ACC_CODE", rcvSubAccCode);
					outBag.put("INST_TABLE", i, "INST_STAT", instStat);
					outBag.put("INST_TABLE", i, "MIC", mic);
					outBag.put("INST_TABLE", i, "ISIN", isin);
					outBag.put("INST_TABLE", i, "ADD_DEF_CODE", addDefCode);
					outBag.put("INST_TABLE", i, "AMOUNT", amount);
					outBag.put("INST_TABLE", i, "REMAINDER", remainder);
					outBag.put("INST_TABLE", i, "VL_START_DATE", MKKDateTimeUtil.formatAsDateDot(vlStartDate));
					outBag.put("INST_TABLE", i, "VL_START_TIME", new MKKDateTime(vlStartTime).toTimeString(":"));
					outBag.put("INST_TABLE", i, "VL_END_DATE", MKKDateTimeUtil.formatAsDateDot(vlEndDate));
					outBag.put("INST_TABLE", i, "VL_END_TIME", new MKKDateTime(vlEndTime).toTimeString(":"));
					outBag.put("INST_TABLE", i, "PRIORITY", priority);
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_ACC_CANCEL_DOR_ACC <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali işleminin gerçekleştirilmesi <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_ACC_CANCEL_DOR_ACC)
 public static CSBag cancelAccDormAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_ACC_DORMANT_ACCOUNT);
			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_ACC_DORMANT_ACCOUNT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isCheckedAny = false;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
			spIn.put("SOURCE", AccountConstants.SOURCE_TH104_C);

			int index = 0;
			for (int i = 0; i < inBag.getSize("DOR_ACC_TABLE"); i++) {
				if (inBag.get("DOR_ACC_TABLE", i, "CHK").toBoolean()) {
					isCheckedAny = true;
					spIn.put("DOR_ACC_TABLE", index, "DOR_ACC_OID", inBag.get("DOR_ACC_TABLE", i, "DOR_ACC_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "ACC_OID", inBag.get("DOR_ACC_TABLE", i, "ACC_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "REG_NO_OID", inBag.get("DOR_ACC_TABLE", i, "REG_NO_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "REG_NO", inBag.get("DOR_ACC_TABLE", i, "REG_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "MBR_ID", inBag.get("DOR_ACC_TABLE", i, "MBR_ID").toString());
					spIn.put("DOR_ACC_TABLE", index, "MBR_ACC_NO", inBag.get("DOR_ACC_TABLE", i, "MBR_ACC_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "SENDER", inBag.get("DOR_ACC_TABLE", i, "SENDER").toString());
					spIn.put("DOR_ACC_TABLE", index, "FILE_NO", inBag.get("DOR_ACC_TABLE", i, "FILE_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "OP_TYPE", inBag.get("DOR_ACC_TABLE", i, "OP_TYPE").toString());
					spIn.put("DOR_ACC_TABLE", index, "AMOUNT", inBag.get("DOR_ACC_TABLE", i, "AMOUNT").toString());
					spIn.put("DOR_ACC_TABLE", index, "ACC_BANNED_STAT", inBag.get("DOR_ACC_TABLE", i, "ACC_BANNED_STAT").toString());
					index++;
				}
			}

			if (isCheckedAny) {
				ServiceExecuter.execute(spIn);
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_ACC_PL_BLK_CANCEL_DOR_ACC <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali işleminin gerçekleştirilmesi ve Rehin blokelerinin kaldırılması <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_ACC_PL_BLK_CANCEL_DOR_ACC)
 public static CSBag cancelAccPlBlkDormAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isCheckedAny = false;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACC_PL_BLK_DORMANT_ACCOUNT);

			int index = 0;
			for (int i = 0; i < inBag.getSize("DOR_ACC_TABLE"); i++) {
				if (inBag.get("DOR_ACC_TABLE", i, "CHK").toBoolean()) {
					isCheckedAny = true;
					spIn.put("DOR_ACC_TABLE", index, "DOR_ACC_OID", inBag.get("DOR_ACC_TABLE", i, "DOR_ACC_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "ACC_OID", inBag.get("DOR_ACC_TABLE", i, "ACC_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "REG_NO_OID", inBag.get("DOR_ACC_TABLE", i, "REG_NO_OID").toString());
					spIn.put("DOR_ACC_TABLE", index, "REG_NO", inBag.get("DOR_ACC_TABLE", i, "REG_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "MBR_ID", inBag.get("DOR_ACC_TABLE", i, "MBR_ID").toString());
					spIn.put("DOR_ACC_TABLE", index, "MBR_ACC_NO", inBag.get("DOR_ACC_TABLE", i, "MBR_ACC_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "SENDER", inBag.get("DOR_ACC_TABLE", i, "SENDER").toString());
					spIn.put("DOR_ACC_TABLE", index, "FILE_NO", inBag.get("DOR_ACC_TABLE", i, "FILE_NO").toString());
					spIn.put("DOR_ACC_TABLE", index, "OP_TYPE", inBag.get("DOR_ACC_TABLE", i, "OP_TYPE").toString());
					spIn.put("DOR_ACC_TABLE", index, "AMOUNT", inBag.get("DOR_ACC_TABLE", i, "AMOUNT").toString());
					spIn.put("DOR_ACC_TABLE", index, "ACC_BANNED_STAT", inBag.get("DOR_ACC_TABLE", i, "ACC_BANNED_STAT").toString());
					index++;
				}
			}

			if (isCheckedAny) {
				ServiceExecuter.execute(spIn);
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_PL_BLK_CANCEL_DOR_ACC <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali işlemindeki Rehin blokelerinin kaldırılması <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_PL_BLK_CANCEL_DOR_ACC)
 public static CSBag cancelPlBlkDormAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_PL_BLK_DORMANT_ACCOUNT);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_PL_BLK_DORMANT_ACCOUNT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isCheckedAny = false;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_PL_BLK_DORMANT_ACCOUNT);

			spIn.put("DOR_ACC_OID", inBag.get("DOR_ACC_OID").toString());

			int index = 0;
			for (int i = 0; i < inBag.getSize("PL_BAL_TABLE"); i++) {
				if (inBag.get("PL_BAL_TABLE", i, "CHK").toBoolean()) {
					isCheckedAny = true;
					spIn.put("PL_BAL_TABLE", index, "PL_BALANCE_OID", inBag.get("PL_BAL_TABLE", i, "PL_BALANCE_OID").toString());
					spIn.put("PL_BAL_TABLE", index, "SDR_MBR_ID", inBag.get("PL_BAL_TABLE", i, "SDR_MBR_ID").toString());
					spIn.put("PL_BAL_TABLE", index, "SDR_MBR_ACC_NO", inBag.get("PL_BAL_TABLE", i, "SDR_MBR_ACC_NO").toString());
					spIn.put("PL_BAL_TABLE", index, "SDR_CSD_ACC_ID_OID", inBag.get("PL_BAL_TABLE", i, "SDR_CSD_ACC_ID_OID").toString());
					spIn.put("PL_BAL_TABLE", index, "SDR_SUB_ACC_CODE", inBag.get("PL_BAL_TABLE", i, "SDR_SUB_ACC_CODE").toString());
					spIn.put("PL_BAL_TABLE", index, "RCV_MBR_ID", inBag.get("PL_BAL_TABLE", i, "RCV_MBR_ID").toString());
					spIn.put("PL_BAL_TABLE", index, "RCV_MBR_ACC_NO", inBag.get("PL_BAL_TABLE", i, "RCV_MBR_ACC_NO").toString());
					spIn.put("PL_BAL_TABLE", index, "RCV_SUB_ACC_CODE", inBag.get("PL_BAL_TABLE", i, "RCV_SUB_ACC_CODE").toString());
					spIn.put("PL_BAL_TABLE", index, "MIC", inBag.get("PL_BAL_TABLE", i, "MIC").toString());
					spIn.put("PL_BAL_TABLE", index, "ISIN", inBag.get("PL_BAL_TABLE", i, "ISIN").toString());
					spIn.put("PL_BAL_TABLE", index, "ADD_DEF_CODE", inBag.get("PL_BAL_TABLE", i, "ADD_DEF_CODE").toString());
					spIn.put("PL_BAL_TABLE", index, "PL_BALANCE", inBag.get("PL_BAL_TABLE", i, "PL_BALANCE").toString());
					index++;
				}
			}

			if (isCheckedAny) {
				ServiceExecuter.execute(spIn);
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH104_C_INST_CANCEL_DOR_ACC <br>
	 * <b>Amac: </b> Hesap hareketsizleştirme iptali işlemindeki Talimat blokelerinin kaldırılması <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_INST_CANCEL_DOR_ACC)
 public static CSBag cancelInstDormAcc(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_INST_DORMANT_ACCOUNT);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_INST_DORMANT_ACCOUNT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isCheckedAny = false;
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT);

			spIn.put("DOR_ACC_OID", inBag.get("DOR_ACC_OID").toString());

			int index = 0;
			for (int i = 0; i < inBag.getSize("INST_TABLE"); i++) {
				if (inBag.get("INST_TABLE", i, "CHK").toBoolean()) {
					isCheckedAny = true;
					spIn.put("INST_TABLE", index, "DOR_ACC_INST_OID", inBag.get("INST_TABLE", i, "DOR_ACC_INST_OID").toString());
					spIn.put("INST_TABLE", index, "INST_ID", inBag.get("INST_TABLE", i, "INST_ID").toString());
					spIn.put("INST_TABLE", index, "INST_CODE", inBag.get("INST_TABLE", i, "INST_CODE").toString());
					spIn.put("INST_TABLE", index, "SDR_MBR_ID", inBag.get("INST_TABLE", i, "SDR_MBR_ID").toString());
					spIn.put("INST_TABLE", index, "SDR_MBR_ACC_NO", inBag.get("INST_TABLE", i, "SDR_MBR_ACC_NO").toString());
					spIn.put("INST_TABLE", index, "SDR_CSD_ACC_ID_OID", inBag.get("INST_TABLE", i, "SDR_CSD_ACC_ID_OID").toString());
					spIn.put("INST_TABLE", index, "SDR_SUB_ACC_CODE", inBag.get("INST_TABLE", i, "SDR_SUB_ACC_CODE").toString());
					spIn.put("INST_TABLE", index, "RCV_MBR_ID", inBag.get("INST_TABLE", i, "RCV_MBR_ID").toString());
					spIn.put("INST_TABLE", index, "RCV_MBR_ACC_NO", inBag.get("INST_TABLE", i, "RCV_MBR_ACC_NO").toString());
					spIn.put("INST_TABLE", index, "RCV_SUB_ACC_CODE", inBag.get("INST_TABLE", i, "RCV_SUB_ACC_CODE").toString());
					spIn.put("INST_TABLE", index, "INST_STAT", inBag.get("INST_TABLE", i, "INST_STAT").toString());
					spIn.put("INST_TABLE", index, "MIC", inBag.get("INST_TABLE", i, "MIC").toString());
					spIn.put("INST_TABLE", index, "ISIN", inBag.get("INST_TABLE", i, "ISIN").toString());
					spIn.put("INST_TABLE", index, "ADD_DEF_CODE", inBag.get("INST_TABLE", i, "ADD_DEF_CODE").toString());
					spIn.put("INST_TABLE", index, "AMOUNT", inBag.get("INST_TABLE", i, "AMOUNT").toString());
					spIn.put("INST_TABLE", index, "REMAINDER", inBag.get("INST_TABLE", i, "REMAINDER").toString());
					spIn.put("INST_TABLE", index, "VL_START_DATE", inBag.get("INST_TABLE", i, "VL_START_DATE").toString());
					spIn.put("INST_TABLE", index, "VL_START_TIME", inBag.get("INST_TABLE", i, "VL_START_TIME").toString());
					spIn.put("INST_TABLE", index, "VL_END_DATE", inBag.get("INST_TABLE", i, "VL_END_DATE").toString());
					spIn.put("INST_TABLE", index, "VL_END_TIME", inBag.get("INST_TABLE", i, "VL_END_TIME").toString());
					spIn.put("INST_TABLE", index, "PRIORITY", inBag.get("INST_TABLE", i, "PRIORITY").toString());
					index++;
				}
			}

			if (isCheckedAny) {
				ServiceExecuter.execute(spIn);
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH104_C_HAS_DORM_ACC_PL_BLK Girilen dormant_account objidli kaydın rehin blokesi var mı
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_HAS_DORM_ACC_PL_BLK, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_C_HAS_DORM_ACC_PL_BLK)
 public static CSBag hasDormAccPlBlk(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			String dorAccOid = inBag.get("DOR_ACC_OID").toString();

			String sqlStr = "select da from DormantAccount da where " +
					"da.objid = :dorAccOid ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("dorAccOid", dorAccOid);

			Iterator it = query.iterate();
			DormantAccount dorAcc = null;

			outBag.put("HAS_DOR_ACC_PL_BLK", false);

			if (it.hasNext()) {

				dorAcc = (DormantAccount) it.next();

				if ((AccountConstants.PL_BLK_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.PL_BLK_DOR_ACC_FLAG)
					outBag.put("HAS_DOR_ACC_PL_BLK", true);
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH104_C_HAS_DORM_ACC_INST Girilen dormant_account objidli kaydın talimat blokesi var mı
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH104_C_HAS_DORM_ACC_INST, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH104_C_HAS_DORM_ACC_INST)
 public static CSBag hasDormAccInst(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			String dorAccOid = inBag.get("DOR_ACC_OID").toString();

			String sqlStr = "select da from DormantAccount da where " +
					"da.objid = :dorAccOid ";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("dorAccOid", dorAccOid);

			Iterator it = query.iterate();
			DormantAccount dorAcc = null;

			outBag.put("HAS_DOR_ACC_INST", false);

			if (it.hasNext()) {

				dorAcc = (DormantAccount) it.next();

				if ((AccountConstants.INST_DOR_ACC_FLAG & dorAcc.getControlFlag().intValue()) == AccountConstants.INST_DOR_ACC_FLAG)
					outBag.put("HAS_DOR_ACC_INST", true);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
