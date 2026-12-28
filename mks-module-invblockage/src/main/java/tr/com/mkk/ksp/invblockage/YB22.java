/*
 * Created on 12.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.invblockage;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.invblockage.internal.YBConstants;
import tr.com.mkk.ksp.invblockage.internal.YBUtil;
import tr.com.mkk.ksp.invblokage.orm.AutoBlockage;

/**
 * @author osenkal
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.InvBlockage)
public class YB22 {
	/**
	 * Validator
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static void processOrder_validate(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>YB_OTO_BLOCKAGE_INSTRUCTION <br>
	 * <b>Amac: </b>AutoBlokaj kaydi olusturur. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b> SP(MESSAGE_OID,REG_NO,BLK_START_DATE,BLK_END_DATE,BLOCKAGE_CLASS, BLOCKAGE_TYPE) <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.YB_OTO_BLOCKAGE_INSTRUCTION, validatorMethod = "processOrder_validate")
	public SP processOrder(SP spIn) throws KSPException {
		Session session = null;
		String accOid = "", mbrOid = "", isinMicOid = "", mbrId = "", addDefOid = "", invOid = "";
		try {
			session = HibernateUtil.getSession();
			String message_oid = spIn.getAsString("MESSAGE_OID");
			String invRegNo = spIn.getAsString("REG_NO");
			Integer blockageClass;
			AutoBlockage autoBlockage = new AutoBlockage();
			String senderMember = spIn.getAsString("SENDER_MEMBER");

			MKKDateTime blkStartDate = new MKKDateTime(spIn.getAsString("BLK_START_DATE"));
			MKKDateTime blkEndDate = new MKKDateTime(spIn.getAsString("BLK_END_DATE"));

			if (spIn.getAsString("BLOCKAGE_TYPE").equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)
					|| spIn.getAsString("BLOCKAGE_TYPE").equals(YBConstants.INVESTOR_BLOCKAGE_CANCEL))
				if (!MKKDateTimeUtil.isAfterDate(blkEndDate, blkStartDate))
					throw new KSPException(ErrorConstants.T070_errorCode, "Bitiş tarihi başlangıçtan büyük olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(blkStartDate, new MKKDateTime(true)))
				throw new KSPException(ErrorConstants.T069_errorCode, "Başlangıç bugüne eşit ve büyük olmalıdır");

			if (spIn.existsKey("BLOCKAGE_CLASS"))
				blockageClass = spIn.get("BLOCKAGE_CLASS").toInteger();
			else
				throw new KSPException(ErrorConstants.YB03_errorCode, "Blokaj Tür Kodu tanımlı olmalıdır.");

			invOid = YBUtil.getInvestorByRegNo(invRegNo);

			if (invOid == null || invOid.equals(""))
				throw new KSPException(ErrorConstants.YB02_errorCode, "Yatırımcı Sicil No Tanımlı Olmalıdır.");

			String senderMemberOid = null;
			SP senderMemberOidSP = YBUtil.call_ACCOUNT_GET_MEMBER(senderMember, "");
			if (senderMemberOidSP.existsKey("MBR_OID"))
				senderMemberOid = senderMemberOidSP.getAsString("MBR_OID");

			// Blokaj türü 1 yada 3 değilse kıymet için likit fon kontrolü
			// yapılır.
			if (spIn.getAsString("BLOCKAGE_TYPE").equals(YBConstants.INVESTOR_BLOCKAGE_CREATE)) {
				if (!(spIn.getAsString("BLOCKAGE_CLASS").equals("1") || spIn.getAsString("BLOCKAGE_CLASS").equals("3"))) {
					SP secClassSP = YBUtil.getSecClassByIsin(spIn.getAsString("ISIN"));
					String secClassCode = secClassSP.getAsString("SEC_CLASS_CODE");
					SP isinSP = YBUtil.getIsin(spIn.getAsString("ISIN"), "");
					String secType = isinSP.getAsString("DET_CLASS_CODE");

					String secTypes = CacheUtil.getGeneralParamByKeyCode("YB10_SEC_TYPES", "").getKeyValue();
					String secTypeCodes[] = secTypes.trim().split(",");
					if (ArrayUtils.contains(secTypeCodes, secType)) {
						throw new KSPException(ErrorConstants.YB16_errorCode, "Likit fon hatası");
					}

					if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
						if (secType.equals("F19")) {
							throw new KSPException(ErrorConstants.YB16_errorCode, "Likit fon hatası");
						}

					}
				}
			}

			if (blockageClass.intValue() == 1) {
				String sqlStr = "from AutoBlockage ab "
						+ " where ab.invOid=:invOid "
						+ " and ab.blockageType = :blockageType "
						+ " and ab.blockageClass = :blockageClass "
						+ " and ab.status != '" + KSPConstants.PASIF + "' "
						+ " and ab.blkStartDate = to_date(:blkStartDate, 'yyyymmdd') "
						+ " and ab.blkEndDate = to_date(:blkEndDate, 'yyyymmdd') ";

				if (!"".equals(spIn.getAsString("DET_CLASS_CODE")))
					sqlStr += " and ab.detClassCode = :detClassCode ";
				else
					sqlStr += " and ab.detClassCode is null ";
				Query<?> query = session.createQuery(sqlStr);

				query.setParameter("invOid", invOid);
				query.setParameter("blockageType", spIn.getAsString("BLOCKAGE_TYPE"));
				query.setParameter("blockageClass", blockageClass);
				query.setParameter("blkStartDate", blkStartDate.toString());
				query.setParameter("blkEndDate", blkEndDate.toString());
				if (!"".equals(spIn.getAsString("DET_CLASS_CODE")))
					query.setParameter("detClassCode", spIn.getAsString("DET_CLASS_CODE"));

				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.YB15_errorCode, "Aynı parametrelere sahip otomatik blokaj konulamaz!");

				autoBlockage.setInvOid(invOid);
				autoBlockage.setBlokageId(new BigDecimal(YBUtil.getNewID("SEQ_AUTOBLK_BLK_INST_ID")));
				autoBlockage.setBlockageClass(blockageClass);
				autoBlockage.setBlockageType(spIn.getAsString("BLOCKAGE_TYPE"));
				autoBlockage.setBlkStartDate(spIn.getAsString("BLK_START_DATE"));
				autoBlockage.setBlkEndDate(spIn.getAsString("BLK_END_DATE"));
				if (spIn.existsKey("DET_CLASS_CODE") && !"".equals(spIn.getAsString("DET_CLASS_CODE")))
					autoBlockage.setDetClassCode(spIn.getAsString("DET_CLASS_CODE"));
				autoBlockage.setMsgOid(message_oid);
				autoBlockage.setStatus(KSPConstants.AKTIF);

				autoBlockage.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(autoBlockage);

				session.flush();

			}
			else if (blockageClass.intValue() == 2) {
				String msgType = spIn.getAsString("TYPE");
				String msgFunction = spIn.getAsString("PURPOSE");

				String userType = YBUtil.getDefinedUser(spIn.getAsString("SENDER"));

				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);

				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);

				Query<?> query = session.createQuery("select ab from AutoBlockage ab "
						+ " where ab.invOid=:invOid "
						+ " and ab.blockageType = :blockageType "
						+ " and ab.blockageClass = :blockageClass "
						+ " and ab.status != '" + KSPConstants.PASIF + "' "
						+ " and ab.blkStartDate = to_date(:blkStartDate, 'yyyymmdd') "
						+ " and ab.blkEndDate = to_date(:blkEndDate, 'yyyymmdd') " +
						"and ab.isinMicOid =:isinMicOid " +
						"and ab.addDefCodeOid =:addDefCodeOid ");

				query.setParameter("invOid", invOid);
				query.setParameter("blockageType", spIn.getAsString("BLOCKAGE_TYPE"));
				query.setParameter("blkStartDate", blkStartDate.toString());
				query.setParameter("blkEndDate", blkEndDate.toString());
				query.setParameter("isinMicOid", isinMicOid);
				query.setParameter("addDefCodeOid", addDefOid);
				query.setParameter("blockageClass", blockageClass);

				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.YB15_errorCode, "Aynı parametrelere sahip otomatik blokaj konulamaz!");

				autoBlockage.setInvOid(invOid);
				autoBlockage.setBlokageId(new BigDecimal(YBUtil.getNewID("SEQ_AUTOBLK_BLK_INST_ID")));
				autoBlockage.setBlockageClass(blockageClass);
				autoBlockage.setBlockageType(spIn.getAsString("BLOCKAGE_TYPE"));
				autoBlockage.setBlkStartDate(spIn.getAsString("BLK_START_DATE"));
				autoBlockage.setBlkEndDate(spIn.getAsString("BLK_END_DATE"));
				if (spIn.existsAndNotEmpty("DET_CLASS_CODE"))
					autoBlockage.setDetClassCode(spIn.getAsString("DET_CLASS_CODE"));
				autoBlockage.setIsinMicOid(isinMicOid);
				autoBlockage.setAddDefCodeOid(addDefOid);
				autoBlockage.setMsgOid(message_oid);
				autoBlockage.setStatus(KSPConstants.AKTIF);
				autoBlockage.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(autoBlockage);

				session.flush();

			}
			else if (blockageClass.equals(Integer.parseInt("3"))) {
				mbrId = spIn.getAsString("MBR_ID");
				mbrOid = null;
				SP mbrOidSP = YBUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, mbrId, "");

				if (spAccsInMbr.getSize("LIST") <= 0)
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");

				String sqlStr = " from AutoBlockage ab "
						+ " where ab.invOid=:invOid "
						+ " and ab.blockageType = :blockageType "
						+ " and ab.blockageClass = :blockageClass "
						+ " and ab.status != '" + KSPConstants.PASIF + "' "
						+ " and ab.blkStartDate = to_date(:blkStartDate, 'yyyymmdd') "
						+ " and ab.blkEndDate = to_date(:blkEndDate, 'yyyymmdd') "
						+ " and ab.mbrOid = :mbrOid ";

				if (!"".equals(spIn.getAsString("DET_CLASS_CODE")))
					sqlStr += " and ab.detClassCode = :detClassCode ";
				else
					sqlStr += " and ab.detClassCode is null ";

				Query<?> query = session.createQuery(sqlStr);

				query.setParameter("invOid", invOid);
				query.setParameter("blockageType", spIn.getAsString("BLOCKAGE_TYPE"));
				query.setParameter("blockageClass", blockageClass);
				query.setParameter("blkStartDate", blkStartDate.toString());
				query.setParameter("blkEndDate", blkEndDate.toString());
				query.setParameter("mbrOid", mbrOid);
				if (!"".equals(spIn.getAsString("DET_CLASS_CODE")))
					query.setParameter("detClassCode", spIn.getAsString("DET_CLASS_CODE"));

				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.YB15_errorCode, "Aynı parametrelere sahip otomatik blokaj konulamaz!");

				autoBlockage.setInvOid(invOid);
				autoBlockage.setBlokageId(new BigDecimal(YBUtil.getNewID("SEQ_AUTOBLK_BLK_INST_ID")));
				autoBlockage.setBlockageClass(blockageClass);
				autoBlockage.setBlockageType(spIn.getAsString("BLOCKAGE_TYPE"));
				autoBlockage.setBlkStartDate(spIn.getAsString("BLK_START_DATE"));
				autoBlockage.setBlkEndDate(spIn.getAsString("BLK_END_DATE"));
				if (!"".equals(spIn.getAsString("DET_CLASS_CODE")))
					autoBlockage.setDetClassCode(spIn.getAsString("DET_CLASS_CODE"));
				autoBlockage.setMsgOid(message_oid);
				autoBlockage.setStatus(KSPConstants.AKTIF);
				autoBlockage.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				autoBlockage.setMbrOid(mbrOid);

				session.save(autoBlockage);

				session.flush();

			}
			else if (blockageClass.equals(Integer.parseInt("4"))) {
				String msgType = spIn.getAsString("TYPE");
				String msgFunction = spIn.getAsString("PURPOSE");
				mbrId = spIn.getAsString("MBR_ID");

				String userType = YBUtil.getDefinedUser(spIn.getAsString("SENDER"));

				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);

				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, mbrId, "");

				if (spAccsInMbr.getSize("LIST") <= 0)
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");

				mbrOid = null;
				SP mbrOidSP = YBUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");

				Query<?> query = session.createQuery(" from AutoBlockage ab "
						+ " where ab.invOid=:invOid "
						+ " and ab.blockageType = :blockageType "
						+ " and ab.blockageClass = :blockageClass "
						+ " and ab.status != '" + KSPConstants.PASIF + "' "
						+ " and ab.blkStartDate = to_date(:blkStartDate, 'yyyymmdd') "
						+ " and ab.blkEndDate = to_date(:blkEndDate, 'yyyymmdd') " +
						"and ab.mbrOid = :mbrOid " +
						"and ab.isinMicOid =:isinMicOid " +
						"and ab.addDefCodeOid =:addDefCodeOid ");

				query.setParameter("invOid", invOid);
				query.setParameter("blockageType", spIn.getAsString("BLOCKAGE_TYPE"));
				query.setParameter("blkStartDate", blkStartDate.toString());
				query.setParameter("blkEndDate", blkEndDate.toString());
				query.setParameter("mbrOid", mbrOid);
				query.setParameter("isinMicOid", isinMicOid);
				query.setParameter("addDefCodeOid", addDefOid);
				query.setParameter("blockageClass", blockageClass);

				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.YB15_errorCode, "Aynı parametrelere sahip otomatik blokaj konulamaz!");

				autoBlockage.setInvOid(invOid);
				autoBlockage.setBlokageId(new BigDecimal(YBUtil.getNewID("SEQ_AUTOBLK_BLK_INST_ID")));
				autoBlockage.setBlockageClass(blockageClass);
				autoBlockage.setBlockageType(spIn.getAsString("BLOCKAGE_TYPE"));
				autoBlockage.setBlkStartDate(spIn.getAsString("BLK_START_DATE"));
				autoBlockage.setBlkEndDate(spIn.getAsString("BLK_END_DATE"));
				if (spIn.existsKey("DET_CLASS_CODE") && !"".equals(spIn.getAsString("DET_CLASS_CODE")))
					autoBlockage.setDetClassCode(spIn.getAsString("DET_CLASS_CODE"));
				autoBlockage.setMsgOid(message_oid);
				autoBlockage.setStatus(KSPConstants.AKTIF);
				autoBlockage.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				autoBlockage.setIsinMicOid(isinMicOid);
				autoBlockage.setAddDefCodeOid(addDefOid);
				autoBlockage.setMbrOid(mbrOid);

				session.save(autoBlockage);

				session.flush();

			}
			else if (blockageClass.equals(Integer.parseInt("5"))) {
				mbrId = spIn.getAsString("MBR_ID");

				SP spAccsInMbr = YBUtil.getAccByInvRegNo(invRegNo, mbrId, "");

				if (spAccsInMbr.getSize("LIST") <= 0)
					throw new KSPException(ErrorConstants.YB05_errorCode, "Yatırımcının Seçilen Üyede Hesabı Olmalıdır");

				String amount = spIn.getAsString("AMOUNT");
				String accNo = spIn.getAsString("ACC_NO");

				if (new BigDecimal(amount).compareTo(new BigDecimal(0)) == -1) {
					throw new KSPException(ErrorConstants.YB06_errorCode, "Adet Sıfırdan Büyük Olmalıdır.");
				}

				String msgType = spIn.getAsString("TYPE");
				String msgFunction = spIn.getAsString("PURPOSE");

				String userType = YBUtil.getDefinedUser(spIn.getAsString("SENDER"));

				isinMicOid = YBUtil.validateIsinMic(spIn.getAsString("MIC"), spIn.getAsString("ISIN"), userType, msgType, msgFunction);

				addDefOid = YBUtil.validateAddDefCode(userType, msgType, msgFunction, spIn.getAsString("ADD_DEF_CODE"), KSPConstants.SENDER,
						senderMemberOid);

				spAccsInMbr = YBUtil.validateAccount(mbrId, accNo, userType, msgType, msgFunction, KSPConstants.SENDER);

				accOid = spAccsInMbr.get("ACC_OID").toString();

				mbrOid = null;
				SP mbrOidSP = YBUtil.call_ACCOUNT_GET_MEMBER(mbrId, "");
				if (mbrOidSP.existsKey("MBR_OID"))
					mbrOid = mbrOidSP.getAsString("MBR_OID");


				Query<?> query = session.createQuery(" from AutoBlockage ab "
						+ " where ab.invOid=:invOid "
						+ " and ab.blockageType = :blockageType "
						+ " and ab.blockageClass = :blockageClass "
						+ " and ab.status != '" + KSPConstants.PASIF + "' "
						+ " and ab.blkStartDate = to_date(:blkStartDate, 'yyyymmdd') "
						+ " and ab.blkEndDate = to_date(:blkEndDate, 'yyyymmdd') "
						+ " and ab.accOid = :accOid " +
						"and ab.mbrOid = :mbrOid " +
						"and ab.isinMicOid =:isinMicOid " +
						"and ab.addDefCodeOid =:addDefCodeOid " +
						"and ab.amount =:amount ");

				query.setParameter("invOid", invOid);
				query.setParameter("blockageType", spIn.getAsString("BLOCKAGE_TYPE"));
				query.setParameter("blkStartDate", blkStartDate.toString());
				query.setParameter("blkEndDate", blkEndDate.toString());
				query.setParameter("accOid", accOid);
				query.setParameter("mbrOid", mbrOid);
				query.setParameter("isinMicOid", isinMicOid);
				query.setParameter("addDefCodeOid", addDefOid);
				query.setParameter("blockageClass", blockageClass);
				query.setParameter("amount", new BigDecimal(amount));

				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.YB15_errorCode, "Aynı parametrelere sahip otomatik blokaj konulamaz!");

				autoBlockage.setInvOid(invOid);
				autoBlockage.setBlokageId(new BigDecimal(YBUtil.getNewID("SEQ_AUTOBLK_BLK_INST_ID")));
				autoBlockage.setBlockageClass(blockageClass);
				autoBlockage.setBlockageType(spIn.getAsString("BLOCKAGE_TYPE"));
				autoBlockage.setBlkStartDate(spIn.getAsString("BLK_START_DATE"));
				autoBlockage.setBlkEndDate(spIn.getAsString("BLK_END_DATE"));
				if (spIn.existsKey("DET_CLASS_CODE") && !"".equals(spIn.getAsString("DET_CLASS_CODE")))
					autoBlockage.setDetClassCode(spIn.getAsString("DET_CLASS_CODE"));
				autoBlockage.setMsgOid(message_oid);
				autoBlockage.setStatus(KSPConstants.AKTIF);
				autoBlockage.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				autoBlockage.setMbrOid(mbrOid);
				autoBlockage.setAccOid(accOid);
				autoBlockage.setIsinMicOid(isinMicOid);
				autoBlockage.setAddDefCodeOid(addDefOid);
				autoBlockage.setAmount(new BigDecimal(amount));

				session.save(autoBlockage);

				session.flush();
			}

			MKKDateTime sysDate = new MKKDateTime(true);
			MKKDateTime sysDate2 = new MKKDateTime(true);
			String today = MKKDateTimeUtil.formatAsMKKDateTime();

			SP invBlockParam = YBUtil.getInvBlockParamTime(new SP());
			MKKDateTime invBlkCreateStartTime = new MKKDateTime(invBlockParam.getAsString("CREATE_START"));
			MKKDateTime invBlkCreateEndTime = new MKKDateTime(invBlockParam.getAsString("CREATE_END"));
			MKKDateTime now = new MKKDateTime(false);

			/*
			 * Eğer blokaj koyma start_time > end_time şuanki zaman < end_time ise bir gün önceki start_time ile bugünkü end_time değilse bugünkü start_time ile yarınki end_time karşılaştırılır.
			 * 
			 */
			if (MKKDateTimeUtil.isAfterTime(invBlkCreateStartTime, invBlkCreateEndTime)) {
				if (MKKDateTimeUtil.isBeforeTime(now, invBlkCreateEndTime)) {
					sysDate = MKKDateTimeUtil.addDays(sysDate, -1);
				}
				else {
					sysDate2 = MKKDateTimeUtil.addDays(sysDate2, 1);
				}
			}

			String dateTime1 = sysDate.toString() + invBlkCreateStartTime.toString();
			String dateTime2 = sysDate2.toString() + invBlkCreateEndTime.toString();

			boolean hataVar = false;

			boolean byPass = spIn.existsKey("AUTO_BLOKAGE_FROM_EYAT") && spIn.get("AUTO_BLOKAGE_FROM_EYAT").toBoolean();
			
			if(!byPass) {
				if (dateTime1.compareTo(today) <= 0 && dateTime2.compareTo(today) >= 0) {
					SP returnSP = YB24.createOrCancelAutoBlkIns(spIn);
					if (returnSP.existsKey("ERROR"))
						hataVar = true;
				}
			}

			spIn.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.executeInNewTx(spIn);

			if (hataVar)
				if (blockageClass.equals(Integer.parseInt("5")))
					throw new KSPException(ErrorConstants.YB13_errorCode,
							"Gönderen hesabın sınıfı 2 = “Portföy Yatırımcı Saklama Hesabı” ve Yatırımcı Blokaj Seçeneği = “Hayır” ise hesaptaki kıymetlere blokaj konulamaz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}