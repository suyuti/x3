package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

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
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DivDistinctionReqInvs;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;

@Component(name = MksComponent.RightUsing)
public class HK58 implements ErrorConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.HK58_NEW_DISTINCTION_REQUEST)
	public SP createNetBrutDividendDistinctionRequest(SP spIn) throws KSPException {

		SP privilage = new SP();

		privilage.put("USER_CODE", spIn.getAsString("SENDER"));
		privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", RightUsingConstants.PURPOSE_NEW_DISTINCTION_REQUEST);
		privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
		RightUsingUtil.askForPrivilage(privilage);

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String requestReason = spIn.getAsString("REQUEST_REASON");
			String address = spIn.getAsString("ADDRESS");
			String taxDept = spIn.getAsString("TAX_DEPT");
			String regNo = spIn.getAsString("REG_NO");
			String taxNo = spIn.getAsString("TAX_NO");
			String country = spIn.getAsString("COUNTRY");
			String permAgentTitle = spIn.getAsString("PERM_AGENT_TITLE");
			String stopageRatio = spIn.getAsString("STOPAGE_RATIO");
			String title = spIn.getAsString("TITLE");
			String refNo = spIn.getAsString("REF_NO");
			String reasonExplanation = spIn.getAsString("REASON_EXPLANATION");

			RightUsingInfo ruInfo = RightUsingUtil.getRUInfoByRefNo(refNo);
			RuInfoDivident ruInfoDiv = RightUsingUtil.getRUInfoDividentByRuRefOid(ruInfo.getObjid());

			String objid = spIn.getAsString("RIGHT_USERS_OBJID");
			RightUsers rUser = session.get(RightUsers.class, objid);

			RightUsingUtil.checkRightUseControlHK182(regNo);

			/**
			 * BRÜT-NET Fark Talep Eden Yatırımcı Bilgileri listesinde ilgili
			 * temettü kaydına bağlı GR- Giriş durumunda aktif (A/P flag = A)
			 * kayıt olmamalıdır. Hata kodu = “HK62”
			 */

			Query<?> queryDiv = session.createQuery("select divDistReq from DivDistinctionReqInvs divDistReq " +
					"where divDistReq.netSecRightUsersOid =:ruObjid " +
					"and divDistReq.opStat =:opStat " +
					"and divDistReq.apFlag =:apFlag");
			queryDiv.setParameter("ruObjid", objid);
			queryDiv.setParameter("opStat", RightUsingConstants.GIRIS);
			queryDiv.setParameter("apFlag", RightUsingConstants.AKTIF);

			List listDiv = queryDiv.list();
			if (listDiv.size() > 0) {
				throw new KSPException(HK62_errorCode, "HK62");
			}

			/**
			 * Temettü fark sahasına girilen değer Bakiye*(Brüt oran-Net
			 * Oran)/100 den büyük olamaz. Hata kodu = “HK63”.
			 */
			BigDecimal divDistAmount = spIn.get("DIV_DIST_AMOUNT").toBigDecimal();
			BigDecimal balance = spIn.get("BALANCE").toBigDecimal();
			if (divDistAmount.compareTo(balance.multiply(ruInfoDiv.getDividentBrutRatio().subtract(ruInfoDiv.getDividentRatio()))
					.divide(new BigDecimal(100), 2, BigDecimal.ROUND_HALF_UP)) > 0)
				throw new KSPException(HK63_errorCode, "HK63");

			/**
			 * Fark talep edilen temettü kaydı ile aynı Hak Kullanım Ref No,
			 * Hesap, Alt Hesap bilgilerini içeren ve Temettü tipi = Temettü
			 * Fark (RU_TYPE= 17) olan kayıtların toplam tutarı ile yeni talepte
			 * iletilen fark adedi toplamı Bakiye*(Brüt oran-Net Oran)/100 den
			 * büyük olamaz. Hata kodu = “HK61”
			 */

			BigDecimal totalDistinction = new BigDecimal(0);
			Query<?> query = session.createQuery(" select ru.ruBalance from RightUsers ru, DivDistinctionReqInvs divDistReq " +
					"where ru.objid=divDistReq.distSecRightUsersOid " +
					"and divDistReq.netSecRightUsersOid =:ruObjid " +
					"and (divDistReq.opStat !=:opStat1 and divDistReq.opStat !=:opStat2 ) " +
					"and divDistReq.apFlag =:aktif");

			query.setParameter("ruObjid", objid);
			query.setParameter("opStat1", RightUsingConstants.IPTAL);
			query.setParameter("opStat2", RightUsingConstants.KABUL_IPTAL);
			query.setParameter("aktif", RightUsingConstants.AKTIF);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				totalDistinction = totalDistinction.add(new BigDecimal(list.get(i).toString()));
			}

			totalDistinction = totalDistinction.add(divDistAmount);
			if (totalDistinction.compareTo(balance.multiply(ruInfoDiv.getDividentBrutRatio().subtract(ruInfoDiv.getDividentRatio()))
					.divide(new BigDecimal(100), 2, BigDecimal.ROUND_HALF_UP)) > 0)
				throw new KSPException(HK61_errorCode, "HK61");

			if ((RightUsingConstants.BRUT_TEMETTU_TALEBININ_ILETILMEMIS_OLMASI.equals(requestReason)
					|| RightUsingConstants.YATIRIMCIYA_AIT_KIMLIK_TIPININ_TUZEL_OLMAMASI.equals(requestReason))
					&& ("".equals(taxDept) || "".equals(address)))
				throw new KSPException(HK64_errorCode, "HK64");

			if (RightUsingConstants.HESABIN_MUSTEREK_OLMASI.equals(requestReason)
					&& ("".equals(regNo) || "".equals(taxDept) || "".equals(address)))
				throw new KSPException(HK65_errorCode, "HK65");

			if (RightUsingConstants.YABANCI_DAR_MUKELLEF_FONA_IKTISAP_EDILMIS_KIYMETLER.equals(requestReason)
					&& ("".equals(taxNo) || "".equals(taxDept) || "".equals(permAgentTitle) || "".equals(country) || "".equals(address)))
				throw new KSPException(HK66_errorCode, "HK66");

			if (RightUsingConstants.CIFTE_VERGIYI_ONLEME_ANLASMASI.equals(requestReason)
					&& ("".equals(taxNo) || "".equals(taxDept) || "".equals(country) || "".equals(stopageRatio) || "".equals(address)))
				throw new KSPException(HK67_errorCode, "HK67");

			if (divDistAmount.compareTo(new BigDecimal(0)) == 0)
				throw new KSPException(HK81_errorCode, "HK81");

			if (!"".equals(taxNo) && taxNo.length() != 10 && taxNo.length() != 11)
				throw new KSPException(HK87_errorCode, "HK87");

			RightUsers newRu = new RightUsers();
			newRu.setRuBalance(divDistAmount);
			newRu.setOpType(KSPConstants.RU_OPCODE_TEMETTU_FARK);
			newRu.setOpStat(RightUsingConstants.ILK_GIRIS);
			newRu.setComissionDate(new MKKDateTime(true).toDateString());
			newRu.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));

			newRu.setAccIdOid(rUser.getAccIdOid());
			newRu.setAddDefOid(rUser.getAddDefOid());
			newRu.setBalanceOid(rUser.getBalanceOid());
			newRu.setBalSubjectToRu(rUser.getBalSubjectToRu());
			newRu.setInstIdOid(rUser.getInstIdOid());
			newRu.setIsinMicOid(rUser.getIsinMicOid());
			newRu.setMbrIdOid(rUser.getMbrIdOid());
			if (RightUsingUtil.getSubAccountFromOid(rUser.getSubAccIdOid()).equals(KSPConstants.OPPOSE_ALT_HESABI))
				newRu.setMkkDistFlag(rUser.getMkkDistFlag());
			else
				newRu.setMkkDistFlag(RightUsingConstants.DIST_FLAG_F);
			newRu.setPlListOid(rUser.getPlListOid());
			newRu.setRefNo(rUser.getRefNo());
			newRu.setRuBalanceBeforeDeduction(rUser.getRuBalanceBeforeDeduction());
			newRu.setRuCreatingDate(rUser.getRuCreatingDate());
			newRu.setRuProcessDate(rUser.getRuProcessDate());
			newRu.setRuRefOid(rUser.getRuRefOid());
			newRu.setSubAccIdOid(rUser.getSubAccIdOid());
			newRu.setCorrBankTransOid(null);
			session.save(newRu);

			DivDistinctionReqInvs divDistreq = new DivDistinctionReqInvs();
			divDistreq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
			divDistreq.setDistSecRightUsersOid(newRu.getObjid());
			divDistreq.setNetSecRightUsersOid(rUser.getObjid());
			divDistreq.setRequestReason(requestReason);
			divDistreq.setRegistryNo(regNo);
			divDistreq.setAddress(address);
			divDistreq.setCountryCodeOid(country);
			divDistreq.setPermAgentTitle(permAgentTitle);
			divDistreq.setTaxDept(taxDept);
			divDistreq.setTaxNo(taxNo);
			divDistreq.setTitle(title);
			divDistreq.setReasonExplanation(reasonExplanation);

			divDistreq.setApFlag(RightUsingConstants.AKTIF);
			if (!"".equals(stopageRatio))
				divDistreq.setStopageRatio(new BigDecimal(stopageRatio));
			divDistreq.setOpStat(RightUsingConstants.GIRIS);
			if (!"".equals(country)) {
				SP countrySP = new SP();
				countrySP.setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_OID);
				countrySP.put("COUNTRY_CODE", country);
				countrySP = ServiceExecuter.execute(countrySP);
				divDistreq.setCountryCodeOid(countrySP.getAsString("COUNTRY_OID"));
			}

			session.save(divDistreq);

			session.flush();
			RightUsingUtil.makeNotification(spIn, ErrorConstants._0000_errorCode, spIn.getAsString("ORDER_INDEX"), spIn.getAsString("MESSAGE_OID"),
					spIn.getAsString("SENDER_MEMBER"), RightUsingConstants.PURPOSE_NEW_DISTINCTION_REQUEST, KSPConstants.HAK_KULLANIM, "HK58Create",
					false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	public static void default_validator(SP inSp) throws KSPException {
	}

}