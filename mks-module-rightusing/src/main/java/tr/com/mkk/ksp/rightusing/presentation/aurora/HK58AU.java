package tr.com.mkk.ksp.rightusing.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.Mic;

public class HK58AU extends AuroraScreenUI implements ErrorConstants, KSPConstants {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK58_GET_DISTINCTION_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK58_GET_DISTINCTION_LIST)
 public static CSBag getNetGrossDividendDistinctionRequestList(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			String refNo, isin, mbrId, accNo, requestReason, regNo = "";

			refNo = inBag.get("REF_NO").toString();
			accNo = inBag.get("ACCOUNT_NO").toString();
			mbrId = inBag.get("MBR_ID").toString();
			isin = inBag.get("ISIN").toString();
			regNo = inBag.get("REG_NO").toString();
			requestReason = inBag.get("REQUEST_REASON").toString();

			/**
			 * Hesap ile ilgili bilgilere ulaşılır
			 */
			SP spAcc = new SP();
			spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spAcc.put("MEMBER_ID", mbrId);
			spAcc.put("ACC_NO", accNo);
			spAcc = ServiceExecuter.execute(spAcc);

			/**
			 * Yatırımcı ile ilgili bilgilere ulaşılır
			 */
			SP spInv = new SP();
			spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			spInv.put("CRI_REG_NO", regNo);
			spInv = ServiceExecuter.execute(spInv);

			if (spInv.isEmpty()) {
				throw new KSPException("Yatırımcı bilgileri mevcut değil");
			}

			outBag.put("TAX_NO", spInv.existsKey("TAX_NO") ? spInv.getAsString("TAX_NO") : "");
			outBag.put("TAX_DEPT", spInv.existsKey("TAX_DEPT") ? spInv.getAsString("TAX_DEPT") : "");

			/**
			 * Hesabın ait olduğu yatırımcının kimlik tipi TÜZEL/FON/Yatirim Ortaklığı ve Mükellef Türü TAM olmalıdır.
			 */
			if (RightUsingConstants.BRUT_TEMETTU_TALEBININ_ILETILMEMIS_OLMASI.equals(requestReason)) {
				if (!((KIMLIK_TUZEL.equals(spInv.getAsString("GERCEK_TUZEL")) ||
						KIMLIK_FON.equals(spInv.getAsString("GERCEK_TUZEL")) ||
						KIMLIK_YATORTK.equals(spInv.getAsString("GERCEK_TUZEL")))
						&& TAM_MUKELLEF.equals(spInv.getAsString("TAX_PAYER_TYPE"))))
					throw new KSPException(ErrorConstants.HK71_errorCode, "HK71");
			}

			/**
			 * Hesabın ait olduğu yatırımcının kimlik tipi diğer ve Mükellef Türü= Tam olmalıdır.
			 */
			if (RightUsingConstants.YATIRIMCIYA_AIT_KIMLIK_TIPININ_TUZEL_OLMAMASI.equals(requestReason)) {
				if (!(KIMLIK_DIGER.equals(spInv.getAsString("GERCEK_TUZEL"))
						&& TAM_MUKELLEF.equals(spInv.getAsString("TAX_PAYER_TYPE"))))
					throw new KSPException(ErrorConstants.HK72_errorCode, "HK72");
			}

			/**
			 * i) Hesap müşterek olmalıdır. ii) Hesabın ait olduğu yatırımcılardan en az biri için aşağıdaki koşullardan en az biri sağlanmalıdır. (1) Kimlik tipi= TÜZEL/FON/Yatırım Ortaklığı ve
			 * Mükellef türü= Tam olmalıdır. (2) Kimlik tipi diğer ve Mükellef Türü= Tam olmalıdır. (3) Uyruğu = Yabancı, mükellef türü = Dar olmalıdır. (4) Uyruğu = Yabancı olmalıdır. Hata Kodu = “”
			 */
			if (RightUsingConstants.HESABIN_MUSTEREK_OLMASI.equals(requestReason)) {
				boolean conditionProvided = false;
				if (!MUSTEREK_HESAP.equals(spAcc.getAsString("ACC_JOINT")))
					throw new KSPException(ErrorConstants.TM291_errorCode, "TM291");
				/**
				 * Hesaba ait siciller bulunur.
				 */
				SP spJointAccInvs = new SP();
				spJointAccInvs.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO);
				spJointAccInvs.put("MEMBER_ID", mbrId);
				spJointAccInvs.put("ACC_NO", accNo);
				spJointAccInvs = ServiceExecuter.execute(spJointAccInvs);

				for (int i = 0; i < spJointAccInvs.getSize("LIST"); i++) {
					if ((KIMLIK_TUZEL.equals(spJointAccInvs.getAsString("LIST", i, "GERCEK_TUZEL")) ||
							KIMLIK_FON.equals(spJointAccInvs.getAsString("LIST", i, "GERCEK_TUZEL")) ||
							KIMLIK_YATORTK.equals(spJointAccInvs.getAsString("LIST", i, "GERCEK_TUZEL")))
							&& TAM_MUKELLEF.equals(spJointAccInvs.getAsString("LIST", i, "TAX_PAYER_TYPE"))) {
						conditionProvided = true;
						break;
					}
					if (KIMLIK_DIGER.equals(spJointAccInvs.getAsString("LIST", i, "GERCEK_TUZEL"))
							&& TAM_MUKELLEF.equals(spJointAccInvs.getAsString("LIST", i, "TAX_PAYER_TYPE"))) {
						conditionProvided = true;
						break;
					}
					if (UYRUK_YABANCI.equals(spJointAccInvs.getAsString("LIST", i, "FOREIGN_FLAG"))
							&& DAR_MUKELLEF.equals(spJointAccInvs.getAsString("LIST", i, "TAX_PAYER_TYPE"))) {
						conditionProvided = true;
						break;
					}
				}
				if (!conditionProvided)
					throw new KSPException(ErrorConstants.HK73_errorCode, "HK73");
			}

			/**
			 * Hesabın ait olduğu yatırımcının uyruğu = yabancı ve mükellef türü = dar olmalıdır.
			 */
			if (RightUsingConstants.YABANCI_DAR_MUKELLEF_FONA_IKTISAP_EDILMIS_KIYMETLER.equals(requestReason)) {
				if (!(UYRUK_YABANCI.equals(spInv.getAsString("FOREIGN_FLAG"))
						&& DAR_MUKELLEF.equals(spInv.getAsString("TAX_PAYER_TYPE"))))
					throw new KSPException(ErrorConstants.HK74_errorCode, "HK74");
			}

			/**
			 * Hesabın ait olduğu yatırımcının uyruğu = yabancı olmalıdır.
			 */
			if (RightUsingConstants.CIFTE_VERGIYI_ONLEME_ANLASMASI.equals(requestReason)) {
				if (!UYRUK_YABANCI.equals(spInv.getAsString("FOREIGN_FLAG")))
					throw new KSPException(ErrorConstants.HK75_errorCode, "HK75");
			}

			RightUsingInfo ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);
			if (null == ruInfo) {
				throw new KSPException(ErrorConstants.HK19_errorCode, "HK19");
			}

			int index = 0;
			session = HibernateUtil.getSession();

			String sql = " select rUser.objid, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, mic.mic, isn.isin, sad.addDefCode, rUser.ruBalance, dividend.dividentRatio, dividend.dividentBrutRatio,rUser.balSubjectToRu "
					+ " from RightUsers rUser, RightUsingInfo ruInfo, RuInfoDivident dividend, AccsInMbr aim, Member mbr, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad "
					+ " where"
					+ " rUser.ruRefOid = ruInfo.objid "
					+ " and ruInfo.objid =:ruObjId "
					+ " and rUser.opStat =:opStat"
					+ " and rUser.opType =:ruType "
					+ " and dividend.ruRefOid = rUser.ruRefOid "
					+ " and rUser.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUser.isinMicOid = mic.objid "
					+ " and rUser.mbrIdOid = mbr.objid "
					+ " and mbr.mbrId =:mbrId "
					+ " and rUser.accIdOid = aim.account.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and aim.mbrAccNo =:accNo "
					+ " and rUser.addDefOid = sad.objid "
					+ " and sacc.subAccCode !=:subAccRhna ";
			if (!"".equals(isin))
				sql += " and isn.isin =:isin ";

			Query<?> query = session.createQuery(sql);
			query.setParameter("ruObjId", ruInfo.getObjid());
			query.setParameter("opStat", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			query.setParameter("ruType", KSPConstants.RU_OPCODE_TEMETTU_NET);
			query.setParameter("subAccRhna", KSPConstants.REHIN_ALINAN_KIYMETLER);
			if (!"".equals(isin))
				query.setParameter("isin", isin);
			query.setParameter("mbrId", mbrId);
			query.setParameter("accNo", accNo);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);
				outBag.put("TABLE", i, "RUSER_OBJID", row[0].toString());
				outBag.put("TABLE", i, "MBR_ID", row[1].toString());
				outBag.put("TABLE", i, "ACCOUNT", row[2].toString());
				outBag.put("TABLE", i, "SUB_ACC_CODE", row[3].toString());
				outBag.put("TABLE", i, "MIC", ((Mic) row[4]).getMic());
				outBag.put("TABLE", i, "ISIN", row[5].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[6].toString());
				outBag.put("TABLE", i, "BALANCE", row[10].toString());

				BigDecimal balance = new BigDecimal(row[10].toString());
				BigDecimal dividendRatio = new BigDecimal(row[8].toString());
				BigDecimal burut = new BigDecimal(row[9].toString());
				outBag.put("TABLE", i, "DIVIDEND", row[7].toString());

				BigDecimal distinction = balance.multiply(burut.subtract(dividendRatio)).divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN)
						.setScale(2, BigDecimal.ROUND_HALF_UP);
				outBag.put("TABLE", i, "DIV_DIST_AMOUNT", String.valueOf(distinction));
				outBag.put("TABLE", i, "PL_LIST_OID", "");
				index++;
			}

			sql = " select rUser.objid, mbr.mbrId, aim.mbrAccNo, sacc.subAccCode, mic.mic, isn.isin, sad.addDefCode, rUser.ruBalance, dividend.dividentRatio, dividend.dividentBrutRatio,rUser.balSubjectToRu, rUser.plListOid "
					+ " from RightUsers rUser, RightUsingInfo ruInfo, RuInfoDivident dividend, AccsInMbr aim, AccsInMbr aim2, Member mbr, Member mbr2, Isin isn, IsinsMic mic, SubAccount sacc, SecAdditionalDef sad, PlList pl "
					+ " where"
					+ " rUser.ruRefOid = ruInfo.objid "
					+ " and ruInfo.objid =:ruObjId "
					+ " and rUser.opStat =:opStat"
					+ " and rUser.opType =:ruType "
					+ " and dividend.ruRefOid = rUser.ruRefOid "
					+ " and rUser.subAccIdOid = sacc.objid"
					+ " and mic.isin = isn.objid "
					+ " and rUser.isinMicOid = mic.objid "
					+ " and rUser.mbrIdOid = mbr.objid "
					+ " and pl.memberBySdrMbrIdOid = mbr2.objid "
					+ " and mbr2.mbrId =:mbrId "
					+ " and rUser.accIdOid = aim.account.objid "
					+ " and pl.accountBySdrAccIdOid = aim2.account.objid "
					+ " and aim.memberByMbrIdOid.objid = mbr.objid "
					+ " and pl.memberBySdrMbrIdOid = aim2.memberByMbrIdOid.objid "
					+ " and aim2.mbrAccNo =:accNo "
					+ " and rUser.addDefOid = sad.objid "
					+ " and rUser.plListOid = pl.objid "
					+ " and sacc.subAccCode=:subAccCode ";

			if (!"".equals(isin))
				sql += " and isn.isin =:isin ";

			query = session.createQuery(sql);
			query.setParameter("ruObjId", ruInfo.getObjid());
			query.setParameter("opStat", RightUsingConstants.ISLEM_TARIHI_ISLEMLERI_YAPILDI);
			query.setParameter("ruType", RU_OPCODE_TEMETTU_NET);
			query.setParameter("subAccCode", REHIN_ALINAN_KIYMETLER);

			if (!"".equals(isin))
				query.setParameter("isin", isin);
			query.setParameter("mbrId", mbrId);
			query.setParameter("accNo", accNo);

			List list2 = query.list();

			for (int j = 0; j < list2.size(); j++) {
				Object[] row = (Object[]) list2.get(j);
				outBag.put("TABLE", index + j, "RUSER_OBJID", row[0].toString());
				outBag.put("TABLE", index + j, "MBR_ID", row[1].toString());
				outBag.put("TABLE", index + j, "ACCOUNT", row[2].toString());
				outBag.put("TABLE", index + j, "SUB_ACC_CODE", row[3].toString());
				outBag.put("TABLE", index + j, "MIC", ((Mic) row[4]).getMic());
				outBag.put("TABLE", index + j, "ISIN", row[5].toString());
				outBag.put("TABLE", index + j, "ADD_DEF_CODE", row[6].toString());
				outBag.put("TABLE", index + j, "BALANCE", row[10].toString());

				BigDecimal balance = new BigDecimal(row[10].toString());
				BigDecimal dividendRatio = new BigDecimal(row[8].toString());
				BigDecimal burut = new BigDecimal(row[9].toString());
				outBag.put("TABLE", index + j, "DIVIDEND", row[7].toString());

				BigDecimal distinction = balance.multiply(burut.subtract(dividendRatio)).divide(new BigDecimal(100), 12, BigDecimal.ROUND_DOWN)
						.setScale(2, BigDecimal.ROUND_HALF_UP);
				outBag.put("TABLE", index + j, "DIV_DIST_AMOUNT", String.valueOf(distinction));
				outBag.put("TABLE", index + j, "PL_LIST_OID", row[11].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK58_CREATE)
 public static CSBag createNetGrossDividendDistinctionRequest(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			StringBuilder errMsg = new StringBuilder();
			SP spin = new SP();

			// Mesajı gönderen üye tarafından verilen referans bilgisi
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_NEW_DISTINCTION_REQUEST);

			spin.putAll(spOut);

			boolean islemVarmi = false;

			String requestReason = inBag.get("REQUEST_REASON").toString();
			String address = inBag.get("ADDRESS").toString();
			String taxDept = inBag.get("TAX_DEPT").toString();
			String regNo = inBag.get("REG_NO").toString();
			String taxNo = inBag.get("TAX_NO").toString();
			String country = inBag.get("COUNTRY").toString();
			String permAgentTitle = inBag.get("PERM_AGENT_TITLE").toString();
			String stopageRatio = inBag.get("STOPAGE_RATIO").toString();
			String title = inBag.get("TITLE").toString();
			String refNo = inBag.get("REF_NO").toString();
			String reasonExplanation = inBag.get("REASON_EXPLANATION").toString();

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "SELECT").toInteger() == 1) {
					if (inBag.get("TABLE", i, "ACCOUNT") == null || inBag.get("TABLE", i, "ACCOUNT").toString().equals("")) {
						ExceptionHandler.throwCSException("En az bir geçerli kaydı işaretleyiniz.");
					}

					islemVarmi = true;
					spin.setServiceName(MksServiceEnum.HK58_NEW_DISTINCTION_REQUEST);
					spin.put("SUB_ACCOUNT", inBag.get("TABLE", i, "SUB_ACC_CODE").toString());
					spin.put("ACCOUNT", inBag.get("TABLE", i, "ACCOUNT").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("DIV_DIST_AMOUNT", inBag.get("TABLE", i, "DIV_DIST_AMOUNT").toString());
					spin.put("BALANCE", inBag.get("TABLE", i, "BALANCE").toString());
					spin.put("RIGHT_USERS_OBJID", inBag.get("TABLE", i, "RUSER_OBJID").toString());

					spin.put("REQUEST_REASON", requestReason);
					spin.put("ADDRESS", address);
					spin.put("TAX_DEPT", taxDept);
					spin.put("REG_NO", regNo);
					spin.put("TAX_NO", taxNo);
					spin.put("COUNTRY", country);
					spin.put("PERM_AGENT_TITLE", permAgentTitle);
					spin.put("STOPAGE_RATIO", stopageRatio);
					spin.put("TITLE", title);
					spin.put("REF_NO", refNo);
					spin.put("REASON_EXPLANATION", reasonExplanation);
					spin.put("ORDER_INDEX", i + 1);
					try {
						ServiceExecuter.executeInNewTx(spin);
					}
					catch (KSPException e) {
						errMsg.append((i + 1) + ". emrin sonucu " + e.getMessage() + "\n");
					}
				}
			}
			if (!islemVarmi) {
				ExceptionHandler.throwCSException("En az bir mesaj kaydı işaretleyiniz.");
			}
			if (errMsg.length() > 0) {
				ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
			}
			if (islemVarmi) {
				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}
}