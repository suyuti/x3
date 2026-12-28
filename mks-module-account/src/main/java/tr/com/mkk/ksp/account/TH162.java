package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.Proxy;
import tr.com.mkk.ksp.account.orm.ProxyEntry;
import tr.com.mkk.ksp.account.orm.ProxyLogs;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH162 {
	/**
	 * <b>Servis adi: </b>CONFIRM_CANCEL_TH162 <br>
	 * <b>Amac: </b>proxy onay iptal işlemi <br>
	 * <b>Spec: </b>TH162
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24907660 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CONFIRM_CANCEL_TH162)
	public SP processOrder_CONFIRM_CANCEL_PROXY_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			String senderUserType = orderSP.getAsString("SENDER_TYPE");
			String messageType = orderSP.getAsString("TYPE");
			String messagePurpose = orderSP.getAsString("PURPOSE");
			String reqMbrId = orderSP.getAsString("SENDER_MEMBER");

			// ---------------------------------
			// OR44 Üye geçerlilik kontrolleri
			// ---------------------------------

			// Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", reqMbrId);
			memberSP.put("USER_TYPE", senderUserType);
			memberSP.put("MSG_TYPE", messageType);
			memberSP.put("MSG_FUNCTION", messagePurpose);
			memberSP.put("SEND_OR_RECEIVE", "S");
			ServiceExecuter.execute(memberSP);

			session = HibernateUtil.getSession();

			ProxyEntry pEntry = session.get(ProxyEntry.class, orderSP.getAsString("PROXY_REQ_OID"));

			if (orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_PROXY_CONFIRM_NEW) ||
					orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_PROXY_CONFIRM_UPDATE) ||
					orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_PROXY_CONFIRM_DELETE)) {
				// VK14 hata kontrolü
				Query<?> query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
						" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " + " and p.proxy.recordStatus = :active " +
						(pEntry.getEndDate() != null ? " and p.endDate = :pEndDate " : " and p.endDate is null ") +
						" and p.opStat = :opStat and p.approveMsgIdOid is not null "
						+ (pEntry.getRelEntryOid() != null ? " and  p.objid <> :objid" : ""));
				query.setParameter("csdAccIdOid", pEntry.getCsdAccIdOid());
				query.setParameter("mbrId", pEntry.getMember().getMbrId());
				query.setParameter("fRegNo", pEntry.getRegistryNo());
				query.setParameter("active", KSPConstants.STATUS_ACTIVE);
				query.setParameter("pStartDate", pEntry.getStartDate());
				if (pEntry.getEndDate() != null)
					query.setParameter("pEndDate", pEntry.getEndDate());
				query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
				if (pEntry.getRelEntryOid() != null)
					query.setParameter("objid", pEntry.getRelEntryOid());
				List list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.VK14_errorCode,
							"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan onay durumunda kayıt olmamalıdır.");

				if (pEntry.getApproveMsgIdOid() != null || pEntry.getCancelMsgIdOid() != null)
					throw new KSPException(ErrorConstants.VK08_errorCode, "Kaydın durumu giriş olmalıdır.");

				Investor investor = session.get(Investor.class, pEntry.getRegistryNoOid());

				// YB02 hata kontrolü
				if (investor == null || StringUtils.equals(investor.getRecordStatus(), KSPConstants.STATUS_DELETED)) {
					throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
				}

				// VK02 hata kontrolü
				query = session.createQuery(
						"select ai.investor.objid from AccountIdentity ai " +
								"where ai.account.objid = :account ");
				query.setParameter("account", pEntry.getCsdAccIdOid());
				list = query.list();
				if (list.size() == 0) {
					throw new KSPException(ErrorConstants.VK02_errorCode, "Hesap eşleşmiş olmalıdır.");
				}

				// Y137 hata kontrolü
				SP accSP = new SP();
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accSP.put("OID", pEntry.getCsdAccIdOid());
				accSP = ServiceExecuter.execute(accSP);
				if (!StringUtils.equals(accSP.getAsString("MEMBER_ID"), pEntry.getMember().getMbrId())) {
					throw new KSPException(ErrorConstants.Y137_errorCode, "Hesap No Üyede açılmış olmalıdır.");
				}

				// TM984 hata kontrolü
				if (!StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK)) {
					throw new KSPException(ErrorConstants.TM984_errorCode, "Yatırımcının kimlik tipi gerçek olmalıdır. ");
				}

				if (orderSP.getAsString("OP_TYPE").equals(AccountConstants.PROXY_OPTYPE_GIRIS)) {
					pEntry.setApproveMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					Proxy proxy = new Proxy();
					proxy.setAcc(pEntry.getAcc());
					proxy.setCsdAccIdOid(pEntry.getCsdAccIdOid());
					proxy.setDescription(pEntry.getDescription());
					proxy.setEndDate(pEntry.getEndDate());
					proxy.setMember(pEntry.getMember());
					proxy.setName(pEntry.getName());
					proxy.setOther(pEntry.getOther());
					proxy.setRegistryNo(pEntry.getRegistryNo());
					proxy.setRegistryNoOid(pEntry.getRegistryNoOid());
					proxy.setStartDate(pEntry.getStartDate());
					proxy.setDefinationDate(pEntry.getDefinationDate());
					proxy.setSurname(pEntry.getSurname());
					proxy.setTrade(pEntry.getTrade());
					session.save(proxy);
					session.flush();
					pEntry.setProxy(proxy);
					session.update(pEntry);
					session.flush();

					createProxyLog("", "", "", AccountConstants.PROXY_OPTYPE_VEKALET_TANIMLAMA, orderSP.getAsString("MESSAGE_OID"),
							pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), true);

				}
				else if (orderSP.getAsString("OP_TYPE").equals(AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS)) {

					ProxyEntry pOldEntry = session.get(ProxyEntry.class, pEntry.getRelEntryOid());
					pOldEntry.setOpStat(AccountConstants.PROXY_OPSTAT_PASSIVE);
					session.update(pOldEntry);
					session.flush();

					pEntry.setApproveMsgIdOid(orderSP.getAsString("MESSAGE_OID"));

					Proxy proxy = pEntry.getProxy();

					createProxyLog(AccountConstants.PROXY_LOG_C_ACC, proxy.getAcc(), pEntry.getAcc(), "VG", orderSP.getAsString("MESSAGE_OID"),
							pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_C_OTHER, proxy.getOther(), pEntry.getOther(), "VG", orderSP.getAsString("MESSAGE_OID"),
							pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_C_TRADE, proxy.getTrade(), pEntry.getTrade(), "VG", orderSP.getAsString("MESSAGE_OID"),
							pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_F_NAME, proxy.getName(), pEntry.getName(), "VG", orderSP.getAsString("MESSAGE_OID"),
							pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_F_REGISTRY_NO, String.valueOf(proxy.getRegistryNo()),
							String.valueOf(pEntry.getRegistryNo()), "VG", orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(),
							pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_F_SURNAME, proxy.getSurname(), pEntry.getSurname(), "VG",
							orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
							proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_P_DESC, proxy.getDescription(), pEntry.getDescription(), "VG",
							orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
							proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_P_END_DATE,
							proxy.getEndDate() != null ? MKKDateTimeUtil.formatAsDateSlash(proxy.getEndDate()) : "",
							pEntry.getEndDate() != null ? MKKDateTimeUtil.formatAsDateSlash(pEntry.getEndDate()) : "", "VG",
							orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
							proxy.getObjid(), false);
					createProxyLog(AccountConstants.PROXY_LOG_P_START_DATE,
							proxy.getStartDate() != null ? MKKDateTimeUtil.formatAsDateSlash(proxy.getStartDate()) : "",
							pEntry.getStartDate() != null ? MKKDateTimeUtil.formatAsDateSlash(pEntry.getStartDate()) : "", "VG",
							orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
							proxy.getObjid(), false);

					proxy.setAcc(pEntry.getAcc());
					proxy.setCsdAccIdOid(pEntry.getCsdAccIdOid());
					proxy.setDescription(pEntry.getDescription());
					proxy.setEndDate(pEntry.getEndDate());
					proxy.setMember(pEntry.getMember());
					proxy.setName(pEntry.getName());
					proxy.setOther(pEntry.getOther());
					proxy.setRegistryNo(pEntry.getRegistryNo());
					proxy.setRegistryNoOid(pEntry.getRegistryNoOid());
					proxy.setStartDate(pEntry.getStartDate());
					proxy.setDefinationDate(pEntry.getDefinationDate());
					proxy.setSurname(pEntry.getSurname());
					proxy.setTrade(pEntry.getTrade());
					session.update(proxy);
					session.flush();
					session.update(pEntry);
					session.flush();
				}
				else if (orderSP.getAsString("OP_TYPE").equals(AccountConstants.PROXY_OPTYPE_SILME_GIRIS)) {
					ProxyEntry pOldEntry = session.get(ProxyEntry.class, pEntry.getRelEntryOid());
					pOldEntry.setOpStat(AccountConstants.PROXY_OPSTAT_PASSIVE);
					session.update(pOldEntry);
					session.flush();

					pEntry.setApproveMsgIdOid(orderSP.getAsString("MESSAGE_OID"));

					Proxy proxy = pEntry.getProxy();
					if (proxy != null) {
						createProxyLog(AccountConstants.PROXY_LOG_IPTAL_KAYDI, null, null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_P_DESC, proxy.getDescription(), pEntry.getDescription(), "VI",
								orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
								proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_C_ACC, proxy.getAcc(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_C_OTHER, proxy.getOther(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_C_TRADE, proxy.getTrade(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_F_NAME, proxy.getName(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_F_REGISTRY_NO, String.valueOf(proxy.getRegistryNo()), null, "VI",
								orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
								proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_F_SURNAME, proxy.getSurname(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_P_DESC, proxy.getDescription(), null, "VI", orderSP.getAsString("MESSAGE_OID"),
								pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(), proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_P_END_DATE,
								proxy.getEndDate() != null ? MKKDateTimeUtil.formatAsDateSlash(proxy.getEndDate()) : "", null, "VI",
								orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
								proxy.getObjid(), false);
						createProxyLog(AccountConstants.PROXY_LOG_P_START_DATE,
								proxy.getStartDate() != null ? MKKDateTimeUtil.formatAsDateSlash(proxy.getStartDate()) : "", null, "VI",
								orderSP.getAsString("MESSAGE_OID"), pEntry.getCsdAccIdOid(), pEntry.getMember().getObjid(), pEntry.getRegistryNoOid(),
								proxy.getObjid(), false);

					}

					if (proxy != null) {
						proxy.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(proxy);
						session.flush();
					}
					session.update(pEntry);
					session.flush();
				}
			}
			else if (orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_PROXY_CANCEL)) {
				if (pEntry.getApproveMsgIdOid() != null || pEntry.getCancelMsgIdOid() != null)
					throw new KSPException(ErrorConstants.VK08_errorCode, "Kaydın durumu giriş olmalıdır.");

				pEntry.setCancelMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				session.update(pEntry);
				session.flush();
			}

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					orderSP.getAsString("ORDER_INDEX"),
					orderSP.getAsString("MESSAGE_OID"),
					orderSP.getAsString("PURPOSE"),
					orderSP.getAsString("SENDER_REFERENCE"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * proxy log kaydı oluşturan metod.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static void createProxyLog(String keyCode, Object oldValue, Object newValue, String logOpType, String appMsgOid, String csdAccIdOid,
			String mbrOid, String registryNoOid, String proxyOid, boolean firstEnter) throws KSPException {

		String fieldOid = "";
		try {
			Session session = HibernateUtil.getSession();

			if (StringUtils.isNotEmpty(keyCode)) {
				Query<?> query = session.createQuery("select m.objid from ProxyMapping m where m.keyCode = :keyCode");
				query.setParameter("keyCode", keyCode);
				fieldOid = (String) query.list().get(0);
			}
			if (oldValue == null)
				oldValue = "";
			if (newValue == null)
				newValue = "";
			if (oldValue.equals(newValue) && !keyCode.equals(AccountConstants.PROXY_LOG_IPTAL_KAYDI) && !firstEnter)
				return;

			ProxyLogs pLog = new ProxyLogs();

			Message message = session.get(Message.class, appMsgOid);
			Member member = session.get(Member.class, mbrOid);

			pLog.setAppMbrUserCodeOid(message.getSdrUsercodeOid());
			pLog.setCsdAccIdOid(csdAccIdOid);
			pLog.setMember(member);
			pLog.setMsgIdOid(message.getObjid());
			pLog.setNewValue(String.valueOf(newValue));
			pLog.setOldValue(String.valueOf(oldValue));
			pLog.setPrxLogOpType(logOpType);
			pLog.setRegistryNoOid(registryNoOid);
			pLog.setUpdateDate(new MKKDateTime().getDateTime());
			pLog.setUpdatedFieldOid(fieldOid);
			pLog.setUpdateTime(new MKKDateTime(false).toTimeString());
			pLog.setProxyOid(proxyOid);
			session.save(pLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}