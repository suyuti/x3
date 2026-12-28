package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.EarlyDivPayment;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;

/**
 * HK66 HALKA AÇIK PAY TEMETTÜSÜ ERKEN TAHSİLİ BAKİYE GERİ DÖNÜŞÜM BATCH
 * 
 * @author cparlak
 */
@Component(name = MksComponent.RightUsing)
public class HK66 implements ErrorConstants {

	private static final String PERIYODIK_IPTAL = "PI";

	/**
	 * <b>Servis adi: </b>HK_66_PROCESS_BATCH <br>
	 * <b>Amac: </b> T+2 tarihinde AK ile başlayan ektanımların tekrar eski
	 * haline dönmesi için çalıştırılacak bir periyodik işlemdir. <br>
	 * <b>Spect: </b>Hak Kullanımları HK66 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.HK_66_PROCESS_BATCH)
	public SP reTransformAddDefCode(SP spIn) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		Iterator it = null;
		BigDecimal balance = null;
		MKKDateTime today = new MKKDateTime(true);
		Query balQuery, plQuery, hcQuery, ruQuery = null;
		String mbrIdOid, accIdOid, subAccIdOid, addDefCode, addDefCodeOid, objid, transformedAddDefCode, transformedAddDefOid, newAddDefCode,
				ruRefOid = null;

		try {
			session = HibernateUtil.getSession();
			SP msgSP = RightUsingUtil.accessControlProcessMessage(spIn, RightUsingConstants.PURPOSE_HK66_BATCH, "", KSPConstants.MKK_BATCH_USER,
					KSPConstants.MKK_CODE, KSPConstants.BATCH_MSG_TYPE, true, String.valueOf(BaseConstants.CHANNEL_INTERNAL));
			String msgIdOid = msgSP.getAsString("MESSAGE_OID");

			/**
			 * SEC_RIGHT_USERS ve SEC_RU_INFOS tablolarından işlem tarihi güncel
			 * tarih olan kayıtların ISIN_MIC_OIDleri ve Toplam Bakiyeleri
			 * bulunur
			 */

			Query<?> query = session.createQuery("select ru.isinMicOid, sum(ru.ruBalance), ru.ruRefOid " +
					"from RightUsers ru, RightUsingInfo rui " +
					"where ru.ruRefOid = rui.objid " +
					"and rui.transDate = to_date(:today,'yyyymmdd') " +
					"group by ru.isinMicOid, ru.ruRefOid");

			query.setParameter("today", today.toString());

			List list = query.list();
			String rhnaOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_ALINAN_KIYMETLER);
			String rhnvOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.REHIN_VERILEN_KIYMETLER);
			String haczOid = RightUsingUtil.getSubAccountFromCode(KSPConstants.HACZ);

			for (int i = 0; i < list.size(); i++) {
				Object[] obj = (Object[]) list.get(i);
				String isinMicOid = obj[0].toString();
				ruRefOid = obj[2].toString();
				balQuery = session.createQuery(
						"select sum(bal.balance) from Balance bal " +
								"where bal.isLast = 'E' and bal.isinMicOid =:isinMicOid ");
				balQuery.setParameter("isinMicOid", obj[0].toString());

				/**
				 * RHNA, RHNV, HACZ ve GKRL dışındaki althesaplar için BALANCE
				 * tablosundan kayıtlar çekilir.
				 */
				balQuery = session.createQuery(
						"select bal " +
								"from Balance bal, SecAdditionalDef sad " +
								"where bal.addDefCodeOid = sad.objid and bal.isinMicOid =:isinMicOid " +
								"and sad.addDefCode like :addDefCode and bal.isLast='E' " +
								"and bal.subAccountOid not in (:rhnaOid, :rhnvOid, :haczOid)");
				balQuery.setParameter("isinMicOid", isinMicOid);
				balQuery.setParameter("addDefCode", RightUsingConstants.AK_ADD_DEF_CODE + "%");
				balQuery.setParameter("rhnaOid", rhnaOid);
				balQuery.setParameter("rhnvOid", rhnvOid);
				balQuery.setParameter("haczOid", haczOid);
				it = balQuery.iterate();

				while (it.hasNext()) {
					Balance bal = (Balance) it.next();
					if (bal.getBalance().compareTo(new BigDecimal(0)) > 0) {
						addDefCode = RightUsingUtil.getAddDefCode(bal.getAddDefCodeOid());
						if (addDefCode.length() == 2)
							transformedAddDefCode = addDefCode.substring(0, 1);
						else
							transformedAddDefCode = addDefCode.substring(0, 1) + "X" + addDefCode.substring(2);
						transformedAddDefOid = RightUsingUtil.getAddDefOid(transformedAddDefCode);
						createInstructions(bal.getMbrIdOid(), bal.getAccountOid(), bal.getSubAccountOid(), bal.getIsinMicOid(),
								bal.getAddDefCodeOid(), transformedAddDefOid, bal.getBalance(), msgIdOid, null, null, ruRefOid);
					}
				}

				/**
				 * RHNA ve RHNV althesapları için detay tablolardaki bakiyeler
				 * bulunur.
				 */
				plQuery = session.createQuery(
						"select pl.memberByRcvMbrIdOid, pl.accountByRcvAccIdOid, pl.rcvSubaccNoOid, pb.secAdditionalDefOid, pb.plBalance, pl.objid " +
								"from PlBalance pb, PlList pl, SecAdditionalDef sad " +
								"where pb.plOid = pl.objid " +
								"and pb.secAdditionalDefOid = sad.objid " +
								"and pb.isinsMicOid=:isinMicOid " +
								"and sad.addDefCode like :addDefCode ");
				plQuery.setParameter("isinMicOid", isinMicOid);
				plQuery.setParameter("addDefCode", RightUsingConstants.AK_ADD_DEF_CODE + "%");

				it = plQuery.iterate();
				while (it.hasNext()) {
					Object[] plObj = (Object[]) it.next();
					mbrIdOid = plObj[0].toString();
					accIdOid = plObj[1].toString();
					subAccIdOid = plObj[2].toString();
					addDefCodeOid = plObj[3].toString();
					balance = new BigDecimal(plObj[4].toString());
					objid = plObj[5].toString();
					if (balance.compareTo(new BigDecimal(0)) > 0) {
						addDefCode = RightUsingUtil.getAddDefCode(addDefCodeOid);
						if (addDefCode.length() == 2)
							transformedAddDefCode = addDefCode.substring(0, 1);
						else
							transformedAddDefCode = addDefCode.substring(0, 1) + "X" + addDefCode.substring(2);
						transformedAddDefOid = RightUsingUtil.getAddDefOid(transformedAddDefCode);
						createInstructions(mbrIdOid, accIdOid, subAccIdOid, isinMicOid, addDefCodeOid, transformedAddDefOid, balance, msgIdOid, objid,
								null, ruRefOid);

						/**
						 * Rehin çıkışı yapılır.
						 */
						RightUsingUtil.insertPlExitEntryWithPlOid(objid, RightUsingConstants.ERKEN_TAHSIL_PERIYODIK_DONUSUM_CIKIS, msgIdOid,
								new BigDecimal(0), KSPConstants.MKK_BATCH_USER, isinMicOid, addDefCodeOid, balance);

						/**
						 * Rehin girişi yapılır.
						 */
						RightUsingUtil.insertNewPlEntry(objid, RightUsingConstants.ERKEN_TAHSIL_PERIYODIK_DONUSUM_GIRIS, msgIdOid,
								new BigDecimal(0), KSPConstants.MKK_BATCH_USER, isinMicOid, transformedAddDefOid, balance);
					}
				}

				/**
				 * HACZ althesabı için detay tablolardaki bakiyeler bulunur.
				 */
				hcQuery = session.createQuery(
						"select dl.fromMbrIdOid, dl.fromCsdAccIdOid, dl.fromSubAccIdOid, db.secAddDefOid, db.amount, dl.objid, dl.plListOid " +
								"from DistressBalance db, DistressList dl, SecAdditionalDef sad " +
								"where db.distListOid = dl.objid " +
								"and db.secAddDefOid = sad.objid " +
								"and db.isinsMicOid=:isinMicOid " +
								"and sad.addDefCode like :addDefCode ");
				hcQuery.setParameter("isinMicOid", isinMicOid);
				hcQuery.setParameter("addDefCode", RightUsingConstants.AK_ADD_DEF_CODE + "%");
				it = hcQuery.iterate();
				while (it.hasNext()) {
					Object[] hcObj = (Object[]) it.next();
					mbrIdOid = hcObj[0].toString();
					accIdOid = hcObj[1].toString();
					if (null != hcObj[6] && !StringUtils.isEmpty(hcObj[6].toString())) {
						PlList plList = session.get(PlList.class, hcObj[6].toString());
						mbrIdOid = plList.getMemberBySdrMbrIdOid();
						accIdOid = plList.getAccountBySdrAccIdOid();
					}
					subAccIdOid = haczOid;
					addDefCodeOid = hcObj[3].toString();
					balance = new BigDecimal(hcObj[4].toString());
					objid = hcObj[5].toString();
					if (balance.compareTo(new BigDecimal(0)) > 0) {
						addDefCode = RightUsingUtil.getAddDefCode(addDefCodeOid);
						if (addDefCode.length() == 2)
							transformedAddDefCode = addDefCode.substring(0, 1);
						else
							transformedAddDefCode = addDefCode.substring(0, 1) + "X" + addDefCode.substring(2);
						transformedAddDefOid = RightUsingUtil.getAddDefOid(transformedAddDefCode);
						SP instSP = createInstructions(mbrIdOid, accIdOid, subAccIdOid, isinMicOid, addDefCodeOid, transformedAddDefOid, balance,
								msgIdOid, null, objid, ruRefOid);

						/**
						 * Haciz çıkışı yapılır.
						 */
						RightUsingUtil.exitHcTransaction(objid, isinMicOid, addDefCodeOid, balance,
								RightUsingConstants.ERKEN_TAHSIL_PERIYODIK_DONUSUM_CIKIS,
								instSP.getAsString("TETPC_INST_OID"));

						/**
						 * Haciz girişi yapılır.
						 */
						RightUsingUtil.insertNewHcTransaction(objid, isinMicOid, transformedAddDefOid,
								RightUsingConstants.ERKEN_TAHSIL_PERIYODIK_DONUSUM_GIRIS,
								balance, KSPConstants.MKK_BATCH_USER, instSP.getAsString("TETPG_INST_OID"));
					}
				}

				/**
				 * Hak Kullanım sahipleri tablosunda ilgili ISIN'a ait durumu GR
				 * olan ve üyesi TVS olmayan AK ile başlayan ektanımlı kayıtlar
				 * bulunarak ektanımları AK ise A'ya AK... ise AX...'ya
				 * dönüştürülür.
				 */
				ruQuery = session.createQuery(
						"select ru,sad.addDefCode from RightUsers ru, SecAdditionalDef sad, Member mem " +
								"where ru.addDefOid = sad.objid and ru.mbrIdOid = mem.objid " +
								"and ru.isinMicOid=:isinMicOid and sad.addDefCode like :addDefCode " +
								"and mem.mbrId!=:tvs and ru.opStat=:opStat ");
				ruQuery.setParameter("isinMicOid", isinMicOid);
				ruQuery.setParameter("addDefCode", RightUsingConstants.AK_ADD_DEF_CODE + "%");
				ruQuery.setParameter("tvs", KSPConstants.TAKASBANK_CODE);
				ruQuery.setParameter("opStat", RightUsingConstants.GIRIS);
				it = ruQuery.iterate();
				while (it.hasNext()) {
					Object[] ruObj = (Object[]) it.next();
					RightUsers ru = (RightUsers) ruObj[0];
					addDefCode = ruObj[1].toString();
					if (RightUsingConstants.AK_ADD_DEF_CODE.equals(addDefCode))
						newAddDefCode = RightUsingConstants.A_ADD_DEF_CODE;
					else {
						newAddDefCode = RightUsingConstants.A_ADD_DEF_CODE + RightUsingConstants.X_CHAR + addDefCode.substring(2);
					}
					addDefCodeOid = RightUsingUtil.getAddDefOid(newAddDefCode);
					ru.setAddDefOid(addDefCodeOid);
					session.update(ru);
					session.flush();
					HibernateUtil.evict(ru);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spOut;
	}

	public static SP createInstructions(String mbrIdOid, String accIdOid, String subAccOid, String isinMicOid, String addDefCodeOid,
			String transformedAddDefOid, BigDecimal balance, String msgIdOid, String plListOid, String hcListOid, String ruInfosOid)
					throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			/**
			 * TETPC TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM PERİYODİK ÇIKIŞ
			 * TALİMATI yaratılır
			 */
			SP instSP = RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					mbrIdOid, "", accIdOid, "", subAccOid,
					subAccOid, isinMicOid, addDefCodeOid, balance,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_PERIYODIK_DONUSUM_CIKIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
			spout.put("TETPC_INST_OID", instSP.getAsString("MKK_INST_OID"));

			/**
			 * TETPG TEMETTÜ ERKEN TAHSİL EKTANIM DÖNÜŞÜM GİRİŞ TALİMATI
			 * yaratılır:
			 */
			instSP = RightUsingUtil.createInstruction(new MKKDateTime(true).toDateString(),
					"", mbrIdOid, "", accIdOid, subAccOid,
					subAccOid, isinMicOid, transformedAddDefOid, balance,
					KSPConstants.TEMETTU_ERKEN_TAHSIL_PERIYODIK_DONUSUM_GIRIS_TALIMATI, msgIdOid,
					"1", KSPConstants.ANLIK, RightUsingConstants.DEFAULT_INSTRUCTION_PRIORITY);
			spout.put("TETPG_INST_OID", instSP.getAsString("MKK_INST_OID"));

			/**
			 * SEC_RU_EARLY_DIVIDENT tablosuna bir kayıt eklenir
			 */
			EarlyDivPayment edp = new EarlyDivPayment();
			RightUsingInfo rui = session.get(RightUsingInfo.class, ruInfosOid);
			edp.setAccIdOid(accIdOid);
			edp.setAmount(balance);
			edp.setAppMsgIdOid(msgIdOid);
			edp.setIsinMicOid(isinMicOid);
			edp.setMbrIdOid(mbrIdOid);
			edp.setNewAddDefOid(transformedAddDefOid);
			edp.setOldAddDefOid(addDefCodeOid);
			edp.setOpDate(new MKKDateTime(true).toDateString());
			edp.setOpStat(RightUsingConstants.ONAY);
			edp.setOpType(PERIYODIK_IPTAL);
			edp.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			edp.setRuInfosOid(rui);
			edp.setSubAccIdOid(subAccOid);
			if (null != hcListOid)
				edp.setDistListOid(hcListOid);
			edp.setEntMsgIdOid(msgIdOid);
			if (null != plListOid)
				edp.setPlListOid(plListOid);
			session.save(edp);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}