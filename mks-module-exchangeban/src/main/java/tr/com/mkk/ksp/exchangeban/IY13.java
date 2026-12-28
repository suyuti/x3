package tr.com.mkk.ksp.exchangeban;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;
import tr.com.mkk.ksp.exchangeban.orm.ExchBanLogFieldMapping;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBan;
import tr.com.mkk.ksp.exchangeban.orm.ExchangeBanUpdate;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author otortop
 */
@Component(name = MksComponent.ExchangeBan)
public class IY13 implements KSPConstants, ExchangeBanConstants {

	/**
	 * Approves given ExchangeBanUpdate bean by setting it's opstat to <b>ON</b> from <b>GR</b>. Also Updates ExchangeBan entry with the values in ExchangeBanUpdate bean. And logs changes of
	 * ExchangeBan entry with ExchangeBanUtil class's insertExchangeBanLog method. SERVICE NAME : EXCHANGEBAN_UPDATE_EXCHANGE_BAN_APPROVE
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @author otortop
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_APPROVE)
	public SP approveExchangeBanUpdate(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType = spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose = spIn.getAsString(MESSAGE_PURPOSE);
			String mbrId = spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);

			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId);

			String updateMsgIdOid = spIn.existsKey(MESSAGE_MESSAGE_OID) ? spIn.getAsString(MESSAGE_MESSAGE_OID) : "";

			String banUpdateObjid = spIn.getAsString(OBJID);

			Query<?> query = session.createQuery("select e from ExchangeBanUpdate e where e.objid=:objid");
			query.setParameter("objid", banUpdateObjid);
			ExchangeBanUpdate exchangeBanUpdate = (ExchangeBanUpdate) query.list().get(0);

			query = session.createQuery("select e from ExchangeBan e where e.objid=:objid");
			query.setParameter("objid", exchangeBanUpdate.getBanNoOid());
			ExchangeBan exchangeBan = (ExchangeBan) query.list().get(0);

			String regNoOid = "";
			SP spBag = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchangeBanUpdate.getRegNoOid());
			if (spBag.existsKey("REG_NO"))
				regNoOid = spBag.getAsString("REG_NO");
			String mic = "";
			String isin = "";
			if (!StringUtils.isEmpty(exchangeBanUpdate.getIsinMicOid())) {
				mic = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchangeBanUpdate.getIsinMicOid()).getAsString(MIC);
				isin = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchangeBanUpdate.getIsinMicOid()).getAsString(ISIN);
			}

			ExchangeBanUtil.controlExchangeBan(regNoOid, (null == exchangeBanUpdate.getMernis()) ? "" : exchangeBanUpdate.getMernis(),
					(null == exchangeBanUpdate.getTitle()) ? "" : exchangeBanUpdate.getTitle(), exchangeBanUpdate.getCmbBanAdjNo(), mic, isin,
			        exchangeBanUpdate.getBanStartDate(), (null == exchangeBanUpdate.getBanEndDate() ? "" : exchangeBanUpdate.getBanEndDate()), false);

			exchangeBanUpdate.setOpStat(BAN_OP_STAT_YASAK_ONAY);
			exchangeBanUpdate.setApproveCancelMsgIdOid(updateMsgIdOid);
			int fieldSeqNo = 0;

			if (!StringUtils.equals(exchangeBan.getBanEndDate(), exchangeBanUpdate.getBanEndDate())) {
				String oldValue = "";
				String newValue = "";
				if (!"".equals(exchangeBan.getBanEndDate()) && null != exchangeBan.getBanEndDate())
					oldValue = new MKKDateTime(exchangeBan.getBanEndDate()).toDateString("/");
				if (!"".equals(exchangeBanUpdate.getBanEndDate()) && null != exchangeBanUpdate.getBanEndDate())
					newValue = new MKKDateTime(exchangeBanUpdate.getBanEndDate()).toDateString("/");
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + PARAM_KEY_BAN_END_DATE);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), oldValue,
						newValue);
				exchangeBan.setBanEndDate(exchangeBanUpdate.getBanEndDate());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getBanStartDate(), exchangeBanUpdate.getBanStartDate())) {
				String oldValue = "";
				String newValue = "";
				if (!"".equals(exchangeBan.getBanStartDate()) && null != exchangeBan.getBanStartDate())
					oldValue = new MKKDateTime(exchangeBan.getBanStartDate()).toDateString("/");
				if (!"".equals(exchangeBanUpdate.getBanStartDate()) && null != exchangeBanUpdate.getBanStartDate())
					newValue = new MKKDateTime(exchangeBanUpdate.getBanStartDate()).toDateString("/");
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + PARAM_KEY_BAN_START_DATE);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), oldValue,
						newValue);
				exchangeBan.setBanStartDate(exchangeBanUpdate.getBanStartDate());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getBirthDate(), exchangeBanUpdate.getBirthDate())) {
				String oldValue = "";
				String newValue = "";
				if (!"".equals(exchangeBan.getBirthDate()) && null != exchangeBan.getBirthDate())
					oldValue = new MKKDateTime(exchangeBan.getBirthDate()).toDateString("/");
				if (!"".equals(exchangeBanUpdate.getBirthDate()) && null != exchangeBanUpdate.getBirthDate())
					newValue = new MKKDateTime(exchangeBanUpdate.getBirthDate()).toDateString("/");
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + BIRTH_DATE);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), oldValue,
						newValue);
				exchangeBan.setBirthDate(exchangeBanUpdate.getBirthDate());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getCmbBanAdjNo(), exchangeBanUpdate.getCmbBanAdjNo())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + PARAM_KEY_CMB_BAN_ADJ_NO);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getCmbBanAdjNo(), exchangeBanUpdate.getCmbBanAdjNo());
				exchangeBan.setCmbBanAdjNo(exchangeBanUpdate.getCmbBanAdjNo());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getIsinMicOid(), exchangeBanUpdate.getIsinMicOid())) {
				String isinOld = "";
				String isinNew = "";
				if (!"".equals(exchangeBan.getIsinMicOid()) && null != exchangeBan.getIsinMicOid())
					isinOld = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchangeBan.getIsinMicOid()).getAsString(ISIN);
				if (!"".equals(exchangeBanUpdate.getIsinMicOid()) && null != exchangeBanUpdate.getIsinMicOid())
					isinNew = ExchangeBanUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC("", "", exchangeBanUpdate.getIsinMicOid()).getAsString(ISIN);
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + ISIN);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo), isinOld,
						isinNew);
				exchangeBan.setIsinMicOid(exchangeBanUpdate.getIsinMicOid());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getLastName(), exchangeBanUpdate.getLastName())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + LAST_NAME);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getLastName(), exchangeBanUpdate.getLastName());
				exchangeBan.setLastName(exchangeBanUpdate.getLastName());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getFirstName(), exchangeBanUpdate.getFirstName())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + FIRST_NAME);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getFirstName(), exchangeBanUpdate.getFirstName());
				exchangeBan.setFirstName(exchangeBanUpdate.getFirstName());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getMernis(), exchangeBanUpdate.getMernis())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + MERNIS);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getMernis(), exchangeBanUpdate.getMernis());
				exchangeBan.setMernis(exchangeBanUpdate.getMernis());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getMotherName(), exchangeBanUpdate.getMotherName())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + MOTHER_NAME);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getMotherName(), exchangeBanUpdate.getMotherName());
				exchangeBan.setMotherName(exchangeBanUpdate.getMotherName());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getFatherName(), exchangeBanUpdate.getFatherName())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + FATHER_NAME);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getFatherName(), exchangeBanUpdate.getFatherName());
				exchangeBan.setFatherName(exchangeBanUpdate.getFatherName());
				fieldSeqNo++;
			}
			if (!StringUtils.equals(exchangeBan.getTitle(), exchangeBanUpdate.getTitle())) {
				ExchBanLogFieldMapping exchBanLogFieldMapping = ExchangeBanUtil.getUpdatedField(EXCHANGE_BAN_PREFIX + TITLE);
				ExchangeBanUtil.insertExchangeBanLog(exchangeBan, updateMsgIdOid, exchBanLogFieldMapping, new BigDecimal(fieldSeqNo),
						exchangeBan.getTitle(), exchangeBanUpdate.getTitle());
				exchangeBan.setTitle(exchangeBanUpdate.getTitle());
				fieldSeqNo++;
			}

			session.update(exchangeBanUpdate);
			session.update(exchangeBan);
			session.flush();

			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(exchangeBan.getBanType().getBanTypeCode()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchangeBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(exchangeBan.getBanType().getBanTypeCode())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(exchangeBan.getBanType().getBanTypeCode())) {
				if (!StringUtils.equals(exchangeBan.getBanEndDate(), exchangeBanUpdate.getBanEndDate()) || !StringUtils.equals(exchangeBan.getBanStartDate(), exchangeBanUpdate.getBanStartDate())) {

					String regNo = (null != exchangeBan.getRegNoOid())
							? ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNOOID(exchangeBan.getRegNoOid()).getAsString("REG_NO") : "";
					SP spExecute = new SP();
					IsinsMic isinMic = null;
					if (null != exchangeBan.getIsinMicOid()) {
						isinMic = session.get(IsinsMic.class, exchangeBan.getIsinMicOid());

						query = session
								.createQuery("select distinct mbr " +
										"from AccountIdentity ai,Balance bal,Member mbr " +
										"where ai.investor.registryNo = :registryNo  and bal.accountOid = ai.account.objid and bal.isLast='E'  and mbr.objid = bal.mbrIdOid and bal.balance>0 " +
										" and bal.isinMicOid=:isinMicOid ");
						query.setParameter("registryNo", Integer.parseInt(regNo));
						query.setParameter("isinMicOid", isinMic.getObjid());
						List list = query.list();
						for (int i = 0; i < list.size(); i++) {
							Member member = (Member) list.get(i);

							spExecute.put("REG_NO", regNo);
							spExecute.put("BAN_TYPE_CODE", exchangeBan.getBanType().getBanTypeCode());
							spExecute.put("BAN_REF_NO", ExchangeBanUtil.getRegNoByExcBan(exchangeBan.getObjid()));
							spExecute.put("EXCH_BAN_OID", exchangeBan.getObjid());
							spExecute.put("MESSAGE_OID", updateMsgIdOid);
							spExecute.put("VL_END_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchangeBan.getBanEndDate())));
							spExecute.put("ISIN", isinMic.getIsin().getIsin());
							spExecute.put("ISIN_DESC", isinMic.getIsin().getIsinDesc());
							spExecute.put("MEMBER_TITLE", member.getTitle());
							spExecute.put("SPK_KARAR_NO", exchangeBan.getCmbBanAdjNo());
							spExecute.put("MBR_ID", member.getMbrId());
							spExecute.put("BAN_START_DATE", MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(exchangeBan.getBanStartDate())));

							spExecute.put("MSG_FUNCTION_OID", 
									ExchangeBanUtil.call_ACCESS_CONTROL_GET_DEFINED_MSG_FUNC(ExchangeBanConstants.PURPOSE_SALE_BAN_UPDATE_APPROVE).getAsString("MSG_FUNC_OID"));
							ExchangeBanUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spExecute, "", ErrorConstants._0000_errorCode, NOTIFY_SUCCESS_MESSAGE);
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * Cancels given ExchangeBanUpdate bean by setting it's opstat to <b>IP</b> from <b>GR</b>. SERVICE NAME : EXCHANGEBAN_UPDATE_EXCHANGE_BAN_CANCEL
	 * 
	 * @param CSBag
	 * @return CSBag,
	 * @author otortop
	 */
	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_CANCEL)
	public SP cancelExchangeBanUpdate(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String userCode = spIn.getAsString(MESSAGE_SENDER_USER);
			String msgType = spIn.getAsString(MESSAGE_TYPE_CODE);
			String msgPurpose = spIn.getAsString(MESSAGE_PURPOSE);
			String mbrId = spIn.getAsString(MESSAGE_SENDER_MEMBER_CODE);

			ExchangeBanUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, msgType, msgPurpose, mbrId);

			String updateMsgIdOid = spIn.existsKey(MESSAGE_MESSAGE_OID) ? spIn.getAsString(MESSAGE_MESSAGE_OID) : "";

			String banUpdateObjid = spIn.getAsString(OBJID);

			Query<?> query = session.createQuery("select e from ExchangeBanUpdate e where e.objid=:objid");
			query.setParameter("objid", banUpdateObjid);
			ExchangeBanUpdate exchangeBanUpdate = (ExchangeBanUpdate) query.list().get(0);
			exchangeBanUpdate.setOpStat(DEGISIKLIK_IPTAL);
			exchangeBanUpdate.setApproveCancelMsgIdOid(updateMsgIdOid);
			session.update(exchangeBanUpdate);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}