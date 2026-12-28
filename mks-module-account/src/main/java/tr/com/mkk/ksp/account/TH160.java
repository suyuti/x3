package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.ProxyEntry;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH160 {
	/**
	 * <b>Servis adi: </b>NEW_UPDATE_TH160 <br>
	 * <b>Amac: </b>proxy giriş/güncelleme işlemi <br>
	 * <b>Spec: </b>TH160 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24907655 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.NEW_UPDATE_TH160)
	public SP processOrder_NEW_UPDATE_PROXY_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			String process = orderSP.get("PROCESS").toString();

			AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));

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

			String proxyRegNo = orderSP.getAsString("PROXY_SICIL_NO").trim();

			Investor investor = AccountUtil.getInvestorByRegNo(proxyRegNo, null);

			// YB02 hata kontrolü
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			// TM984 hata kontrolü
			if (!StringUtils.equals(investor.getGercekTuzel(), KSPConstants.KIMLIK_GERCEK)) {
				throw new KSPException(ErrorConstants.TM984_errorCode, "Yatırımcının kimlik tipi gerçek olmalıdır. ");
			}

			// Y137 hata kontrolü
			SP accSP = new SP();
			String proxyAccIdOid = "";
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP.put("MEMBER_ID", orderSP.getAsString("PROXY_UYE").trim());
			accSP.put("ACC_NO", orderSP.getAsString("PROXY_HESAP_NO").trim());
			accSP = ServiceExecuter.execute(accSP);
			if (accSP.existsKey("ACC_OID")) {
				proxyAccIdOid = accSP.getAsString("ACC_OID");
			}
			else {
				throw new KSPException(ErrorConstants.Y137_errorCode, "Hesap No Üyede açılmış olmalıdır.");
			}

			// VK02 hata kontrolü
			Query<ProxyEntry> query = session.createQuery(
					"select ai.investor.objid from AccountIdentity ai " +
							"where ai.account.objid = :account ");
			query.setParameter("account", proxyAccIdOid);
			List<ProxyEntry> list = query.list();
			String reportInvOid = "";
			if (list.size() == 0) {
				throw new KSPException(ErrorConstants.VK02_errorCode, "Hesap eşleşmiş olmalıdır.");
			}

			reportInvOid = investor.getObjid();

			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_NEW)) {
				// VK03 hata kontrolü
				query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
						" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " +
						(StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH")) ? " and p.endDate = :pEndDate " : " and p.endDate is null ") +
						" and p.opStat = :opStat and ((p.opType in (:opTypeGR, :opTypeGN) and p.cancelMsgIdOid is null ) or (p.approveMsgIdOid  is not null and p.opType <> :opTypeIP  ) ) ");
				query.setParameter("csdAccIdOid", proxyAccIdOid);
				query.setParameter("mbrId", orderSP.getAsString("PROXY_UYE").trim());
				query.setParameter("csdAccIdOid", proxyAccIdOid);
				query.setParameter("fRegNo", Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()));
				query.setParameter("pStartDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH")));
				if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH")))
					query.setParameter("pEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH")));
				query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
				query.setParameter("opTypeGR", AccountConstants.PROXY_OPTYPE_GIRIS);
				query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
				query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
				list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.VK03_errorCode,
							"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan giriş, güncelleme giriş veya onay durumunda kayıt olmamalıdır.");
			}

			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_UPDATE)) {
				ProxyEntry pEntry = null;
				if (orderSP.existsAndNotBlank("PROXY_UP_REQ_OID"))
					pEntry = session.get(ProxyEntry.class, orderSP.getAsString("PROXY_UP_REQ_OID"));
				else {
					query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
							" and p.registryNo = :fRegNo and p.startDate = :pStartDate  "
							+ (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")) ? " and p.endDate = :pEndDate " : " and p.endDate is null ")
							+ " and p.opStat = :opStat and ((p.opType in (:opTypeGR, :opTypeGN) and p.cancelMsgIdOid is null ) or (p.approveMsgIdOid  is not null and p.opType <> :opTypeIP )) ");

					query.setParameter("csdAccIdOid", proxyAccIdOid);
					query.setParameter("mbrId", orderSP.getAsString("PROXY_UYE").trim());
					query.setParameter("csdAccIdOid", proxyAccIdOid);
					query.setParameter("fRegNo", Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()));
					query.setParameter("pStartDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH_ORIGINAL")));
					if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")))
						query.setParameter("pEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")));
					query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
					query.setParameter("opTypeGR", AccountConstants.PROXY_OPTYPE_GIRIS);
					query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
					query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
					list = query.list();
					if (list.size() > 0) {
						pEntry = list.get(0);
						orderSP.put("PROXY_AD", pEntry.getName());
						orderSP.put("PROXY_SOYAD", pEntry.getSurname());
						if (StringUtils.isBlank(orderSP.getAsString("PROXY_KONU_H")))
							orderSP.put("PROXY_KONU_H", AccountConstants.PROXY_YES.equals(pEntry.getAcc()) ? "1" : "0");
						if (StringUtils.isBlank(orderSP.getAsString("PROXY_KONU_A")))
							orderSP.put("PROXY_KONU_A", AccountConstants.PROXY_YES.equals(pEntry.getTrade()) ? "1" : "0");
						if (StringUtils.isBlank(orderSP.getAsString("PROXY_KONU_D")))
							orderSP.put("PROXY_KONU_D", AccountConstants.PROXY_YES.equals(pEntry.getOther()) ? "1" : "0");
						if (StringUtils.isBlank(orderSP.getAsString("PROXY_BAS_TARIH")))
							orderSP.put("PROXY_BAS_TARIH", MKKDateTimeUtil.formatAsMKKDate(pEntry.getStartDate()));
						if (StringUtils.isBlank(orderSP.getAsString("PROXY_BIT_TARIH")))
							orderSP.put("PROXY_BIT_TARIH",
									null != pEntry.getEndDate() ? MKKDateTimeUtil.formatAsMKKDate(pEntry.getEndDate()) : "");
						orderSP.put("PROXY_UP_REQ_OID", pEntry.getObjid());
					}
					else {
						throw new KSPException(ErrorConstants.VK18_errorCode, "Güncellenecek / iptal Edilecek kayıt bulunamamıştır.");
					}
				}
				// VK04 hata kontrolü
				query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
						" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " +
						(StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH"))
								&& !StringUtils.equals(AccountConstants.PROXY_BIT_TAR_NULL_VALUE, orderSP.getAsString("PROXY_BIT_TARIH"))
										? " and p.endDate = :pEndDate " : " and p.endDate is null ")
						+ " and p.opStat = :opStat "
						+ " and ((p.opType in (:opTypeGR, :opTypeGN) and p.cancelMsgIdOid is null ) or (p.approveMsgIdOid is not null and p.opType <> :opTypeIP )) "
						+ " and p.objid <> :objid "
						+ (pEntry.getRelEntryOid() != null ? " and  p.objid <> :relObjid" : ""));

				query.setParameter("csdAccIdOid", proxyAccIdOid);
				query.setParameter("mbrId", orderSP.getAsString("PROXY_UYE").trim());
				query.setParameter("fRegNo", Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()));
				query.setParameter("pStartDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH")));
				if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH"))
						&& !StringUtils.equals(AccountConstants.PROXY_BIT_TAR_NULL_VALUE, orderSP.getAsString("PROXY_BIT_TARIH")))
					query.setParameter("pEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH")));
				query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
				query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
				query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
				query.setParameter("opTypeGR", AccountConstants.PROXY_OPTYPE_GIRIS);
				query.setParameter("objid", orderSP.getAsString("PROXY_UP_REQ_OID"));
				if (pEntry.getRelEntryOid() != null)
					query.setParameter("relObjid", pEntry.getRelEntryOid());
				list = query.list();
				if (list.size() > 0)
					throw new KSPException(ErrorConstants.VK04_errorCode,
							"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan güncelleme giriş veya onay durumunda kayıt olmamalıdır.");
			}

			// VK01 hata kontrolü
			if (!StringUtils.equals(investor.getFirstName(), orderSP.getAsString("PROXY_AD").trim()) ||
					!StringUtils.equals(investor.getLastName(), orderSP.getAsString("PROXY_SOYAD").trim())) {
				throw new KSPException(ErrorConstants.VK01_errorCode, "Vekil bilgilerindeki sicil, ad, soyad uyumlu olmalıdır. ");
			}

			// VK06 hata kontrolü
			if (orderSP.existsAndNotBlank("PROXY_BIT_TARIH")
					&& !StringUtils.equals(AccountConstants.PROXY_BIT_TAR_NULL_VALUE, orderSP.getAsString("PROXY_BIT_TARIH"))) {
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(orderSP.getAsString("PROXY_BIT_TARIH")), new MKKDateTime("20080429")))
					throw new KSPException(ErrorConstants.VK06_errorCode,
							"29.04.2008 tarihi itibari ile aktif olan vekaletler girileceğinden bitiş tarihi 29.04.2008 öncesi olamaz.");
			}

			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_UPDATE) && StringUtils.isBlank(orderSP.getAsString("PROXY_ACIKLAMA"))) {
				throw new KSPException(ErrorConstants.TM985_errorCode, "Güncelleme ve silme girişleri için açıklama bilgisi zorunludur. ");
			}

			ProxyEntry pEntry = null;

			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_NEW)) {
				pEntry = new ProxyEntry();

				Member mbrObj = AccountUtil.getMember(orderSP.getAsString("PROXY_UYE").trim());

				pEntry.setCsdAccIdOid(proxyAccIdOid);
				pEntry.setRegistryNo(Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()));
				pEntry.setName(orderSP.getAsString("PROXY_AD").trim());
				pEntry.setSurname(orderSP.getAsString("PROXY_SOYAD").trim());
				pEntry.setMember(mbrObj);
				pEntry.setDescription(orderSP.getAsString("PROXY_ACIKLAMA").trim());
				pEntry.setRegistryNoOid(reportInvOid);
				pEntry.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH")));
				pEntry.setDefinationDate(new MKKDateTime().getDateTime());
				if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH")))
					pEntry.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH")));
				pEntry.setAcc(!"0".equals(orderSP.getAsString("PROXY_KONU_H")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setTrade(!"0".equals(orderSP.getAsString("PROXY_KONU_A")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setOther(!"0".equals(orderSP.getAsString("PROXY_KONU_D")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setEntryMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				pEntry.setOpStat(AccountConstants.PROXY_OPSTAT_ACTIVE);

				pEntry.setOpType(AccountConstants.PROXY_OPTYPE_GIRIS);

				session.save(pEntry);
				session.flush();
			}

			if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_UPDATE)) {
				ProxyEntry pOldEntry = session.get(ProxyEntry.class, orderSP.getAsString("PROXY_UP_REQ_OID"));
				if (!(pOldEntry.getApproveMsgIdOid() != null && pOldEntry.getOpStat().equals(AccountConstants.PROXY_OPSTAT_ACTIVE)
						&& !pOldEntry.getOpType().equals(AccountConstants.PROXY_OPTYPE_SILME_GIRIS)))
					throw new KSPException(ErrorConstants.VK15_errorCode, "Kaydın durumu onay olmalıdır.");

				pEntry = new ProxyEntry();
				Member mbrObj = AccountUtil.getMember(orderSP.getAsString("PROXY_UYE").trim());

				pEntry.setCsdAccIdOid(pOldEntry.getCsdAccIdOid());

				Investor oldInvestor = session.get(Investor.class, pOldEntry.getRegistryNoOid());

				if (Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()) != oldInvestor.getRegistryNo() ||
						!StringUtils.equals(oldInvestor.getFirstName(), orderSP.getAsString("PROXY_AD").trim()) ||
						!StringUtils.equals(oldInvestor.getLastName(), orderSP.getAsString("PROXY_SOYAD").trim()) ||
						!StringUtils.equals(pOldEntry.getMember().getObjid(), mbrObj.getObjid()) ||
						!StringUtils.equals(pOldEntry.getCsdAccIdOid(), accSP.getAsString("ACC_OID"))

				) {
					throw new KSPException(ErrorConstants.VK07_errorCode,
							"	Yalnızca vekalet konusu, başlangıç tarihi, bitiş tarihi ve açıklama alanları güncellenebilmektedir. ");
				}

				if (orderSP.existsKey("FROM_CSV")) {
					if (orderSP.existsKey("PROXY_BAS_TARIH") && StringUtils.isEmpty(orderSP.getAsString("PROXY_BAS_TARIH"))) {
						if (pOldEntry.getStartDate() == null)
							throw new KSPException(ErrorConstants.VK20_errorCode, "Başlangıç tarihini giriniz.");
					}
				}

				pEntry.setRegistryNo(pOldEntry.getRegistryNo());
				pEntry.setName(pOldEntry.getName());
				pEntry.setSurname(pOldEntry.getSurname());
				pEntry.setMember(mbrObj);
				pEntry.setDescription(orderSP.getAsString("PROXY_ACIKLAMA").trim());
				pEntry.setRegistryNoOid(pOldEntry.getRegistryNoOid());
				if (orderSP.existsKey("PROXY_BAS_TARIH"))
					pEntry.setStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH")));
				if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH"))) {
					if (StringUtils.equals(AccountConstants.PROXY_BIT_TAR_NULL_VALUE, orderSP.getAsString("PROXY_BIT_TARIH")))
						pEntry.setEndDate(null);
					else
						pEntry.setEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH")));
				}
				pEntry.setDefinationDate(pOldEntry.getDefinationDate());
				pEntry.setAcc(!"0".equals(orderSP.getAsString("PROXY_KONU_H")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setTrade(!"0".equals(orderSP.getAsString("PROXY_KONU_A")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setOther(!"0".equals(orderSP.getAsString("PROXY_KONU_D")) ? AccountConstants.PROXY_YES : AccountConstants.PROXY_NO);
				pEntry.setEntryMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
				pEntry.setOpStat(AccountConstants.PROXY_OPSTAT_ACTIVE);
				pEntry.setOpType(AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
				pEntry.setProxy(pOldEntry.getProxy());
				pEntry.setRelEntryOid(pOldEntry.getObjid());
				session.save(pEntry);
				session.flush();
			}

			spOut.put("PROXY_REQ_OID", pEntry.getObjid());

			if (orderSP.existsKey("FROM_CSV")) {
				// Auto confirm
				if ("1".equals(orderSP.getAsString("IS_AUTO_CONFIRM"))) {
					SP confirmSP = new SP().putAll(orderSP);

					try {
						if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_NEW)) {
							confirmSP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_NEW);
							confirmSP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GIRIS);
						}
						else if (StringUtils.equals(process, AccountConstants.PROCESS_PROXY_UPDATE)) {
							confirmSP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_UPDATE);
							confirmSP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
						}
						confirmSP.put("PROXY_UYE", orderSP.getAsString("SENDER_MEMBER"));
						confirmSP.put("PROXY_REQ_OID", pEntry.getObjid());
						confirmSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH162);
						ServiceExecuter.execute(confirmSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH162_REQUEST: Otomatik onay isleminde hata olustu.");
					}
				}

				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), null);
			}
			else
				AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("PURPOSE"),
						orderSP.getAsString("SENDER_REFERENCE"),
						orderSP.getAsString("SENDER_MEMBER"),
						orderSP, true);
		}
		catch (Exception e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"),
						new KSPException(e));
			}
			ExceptionHandler.throwException(e);
		}
		
		return spOut;

	}

	/**
	 * <b>Servis adi: </b>DELETE_TH160 <br>
	 * <b>Amac: </b>proxy silme işlemi <br>
	 * <b>Spec: </b>TH160 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24907655 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.DELETE_TH160)
	public SP processOrder_DELETE_PROXY_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));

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

			ProxyEntry pOldEntry = null;

			if (orderSP.existsAndNotBlank("PROXY_REQ_OID"))
				pOldEntry = session.get(ProxyEntry.class, orderSP.getAsString("PROXY_REQ_OID"));
			else {
				SP accSP = new SP();
				String proxyAccIdOid = "";
				accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				accSP.put("MEMBER_ID", orderSP.getAsString("PROXY_UYE").trim());
				accSP.put("ACC_NO", orderSP.getAsString("PROXY_HESAP_NO").trim());
				accSP = ServiceExecuter.execute(accSP);
				if (accSP.existsKey("ACC_OID")) {
					proxyAccIdOid = accSP.getAsString("ACC_OID");
				}

				Query<?> query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
						" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " +
						(StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")) ? " and p.endDate = :pEndDate "
								: " and p.endDate is null ")
						+
						" and p.opStat = :opStat and ((p.opType in (:opTypeGR, :opTypeGN) and p.cancelMsgIdOid is null ) or (p.approveMsgIdOid  is not null and p.opType <> :opTypeIP  ) ) ");
				query.setParameter("csdAccIdOid", proxyAccIdOid);
				query.setParameter("mbrId", orderSP.getAsString("PROXY_UYE").trim());
				query.setParameter("csdAccIdOid", proxyAccIdOid);
				query.setParameter("fRegNo", Integer.parseInt(orderSP.getAsString("PROXY_SICIL_NO").trim()));
				query.setParameter("pStartDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BAS_TARIH_ORIGINAL")));
				if (StringUtils.isNotBlank(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")))
					query.setParameter("pEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString("PROXY_BIT_TARIH_ORIGINAL")));
				query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
				query.setParameter("opTypeGR", AccountConstants.PROXY_OPTYPE_GIRIS);
				query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
				query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
				List list = query.list();
				if (list.size() > 0) {
					pOldEntry = (ProxyEntry) list.get(0);
					orderSP.put("PROXY_REQ_OID", pOldEntry.getObjid());
				}
				else {
					throw new KSPException(ErrorConstants.VK18_errorCode, "Güncellenecek / iptal Edilecek kayıt bulunamamıştır.");
				}
			}

			if (StringUtils.isBlank(orderSP.getAsString("PROXY_ACIKLAMA"))) {
				throw new KSPException(ErrorConstants.TM985_errorCode, "Güncelleme ve silme girişleri için açıklama bilgisi zorunludur. ");
			}

			// VK05 hata kontrolü
			Query<?> query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
					" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " +
					(pOldEntry.getEndDate() != null ? " and p.endDate = :pEndDate " : " and p.endDate is null ") +
					" and p.opStat = :opStat and (p.opType = :opTypeIP or p.opType = :opTypeGN) and p.approveMsgIdOid is null and p.cancelMsgIdOid is null  ");
			query.setParameter("csdAccIdOid", pOldEntry.getCsdAccIdOid());
			query.setParameter("mbrId", pOldEntry.getMember().getMbrId());
			query.setParameter("fRegNo", pOldEntry.getRegistryNo());
			query.setParameter("pStartDate", pOldEntry.getStartDate());

			if (pOldEntry.getEndDate() != null) {
				query.setParameter("pEndDate", pOldEntry.getEndDate());
			}

			query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
			query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
			query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);

			List list = query.list();
			if (list.size() > 0)
				throw new KSPException(ErrorConstants.VK05_errorCode,
						"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan silme giriş durumunda kayıt olmamalıdır.");

			if (!(pOldEntry.getApproveMsgIdOid() != null && pOldEntry.getOpStat().equals(AccountConstants.PROXY_OPSTAT_ACTIVE)
					&& !pOldEntry.getOpType().equals(AccountConstants.PROXY_OPTYPE_SILME_GIRIS)))
				throw new KSPException(ErrorConstants.VK15_errorCode, "Kaydın durumu onay olmalıdır.");
			
			// Check by Proxy
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from ProxyEntry p ");
			queryBuilder.append(" where p.proxy.objid = :proxyOid ");
			queryBuilder.append("   and p.opStat = :opStat");
			queryBuilder.append("   and p.opType in (:opTypes)");
			queryBuilder.append("   and p.approveMsgIdOid is null ");
			queryBuilder.append("   and p.cancelMsgIdOid is null");
			
			Query<?> queryCheckByProxy = session.createQuery(queryBuilder.toString());
			queryCheckByProxy.setParameter("proxyOid", pOldEntry.getProxy().getObjid());
			queryCheckByProxy.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
			queryCheckByProxy.setParameterList("opTypes", new String[] {AccountConstants.PROXY_OPTYPE_SILME_GIRIS, AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS});
			
			if (queryCheckByProxy.iterate().hasNext())
				throw new KSPException(ErrorConstants.VK05_errorCode,
						"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan silme giriş durumunda kayıt olmamalıdır.");

			ProxyEntry pEntry = new ProxyEntry();
			pEntry.setRegistryNo(pOldEntry.getRegistryNo());
			pEntry.setCsdAccIdOid(pOldEntry.getCsdAccIdOid());
			pEntry.setName(pOldEntry.getName());
			pEntry.setSurname(pOldEntry.getSurname());
			pEntry.setMember(pOldEntry.getMember());
			pEntry.setDescription(orderSP.getAsString("PROXY_ACIKLAMA").trim());
			pEntry.setRegistryNoOid(pOldEntry.getRegistryNoOid());
			pEntry.setStartDate(pOldEntry.getStartDate());
			pEntry.setEndDate(pOldEntry.getEndDate());
			pEntry.setAcc(pOldEntry.getAcc());
			pEntry.setTrade(pOldEntry.getTrade());
			pEntry.setOther(pOldEntry.getOther());
			pEntry.setEntryMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
			pEntry.setOpStat(AccountConstants.PROXY_OPSTAT_ACTIVE);
			pEntry.setOpType(AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
			pEntry.setProxy(pOldEntry.getProxy());
			pEntry.setRelEntryOid(pOldEntry.getObjid());
			session.save(pEntry);
			session.flush();

			spOut.put("PROXY_REQ_OID", pEntry.getObjid());
			if (orderSP.existsKey("FROM_CSV")) {
				// Auto confirm
				if ("1".equals(orderSP.getAsString("IS_AUTO_CONFIRM"))) {
					SP confirmSP = new SP().putAll(orderSP);

					try {
						confirmSP.put("PROCESS", AccountConstants.PROCESS_PROXY_CONFIRM_DELETE);
						confirmSP.put("OP_TYPE", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
						confirmSP.put("PROXY_UYE", orderSP.getAsString("SENDER_MEMBER"));
						confirmSP.put("PROXY_REQ_OID", pEntry.getObjid());
						confirmSP.setServiceName(MksServiceEnum.CONFIRM_CANCEL_TH162);
						ServiceExecuter.execute(confirmSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, "CONFIRM_TH162_REQUEST: Otomatik onay isleminde hata olustu.");
					}
				}

				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), null);
			}
			else
				AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("PURPOSE"),
						orderSP.getAsString("SENDER_REFERENCE"),
						orderSP.getAsString("SENDER_MEMBER"),
						orderSP, true);
		}
		catch (Exception e) {
			if (orderSP.existsKey("FROM_CSV")) {
				MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"),
						orderSP.getAsString("ORDER_INDEX"),
						orderSP.getAsString("CSV_ROW"), e);
			}
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * Repo borç kapama csv
	 * 
	 * @servicename TH160_NEW_PROXY_REQUEST_CSV
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH160_NEW_PROXY_REQUEST_CSV)
	public SP proxyRequestCsv(SP spIn) throws KSPException {

		SP spout = new SP();

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String sender = spIn.getAsString("SENDER");
		String csvString = spIn.getAsString("CSV");
		CsvReader csv = null;
		String csvRow = "";
		SP bag = new SP();

		try {

			csv = CsvReader.parse(csvString);
			HashSet set = new HashSet();
			while (csv.readRecord()) {

				try {
					bag = generateSP(csv);

					csvRow = csv.getRawRecord();
					if (!set.add(csv.get(1) + csv.get(2) + csv.get(3) + csv.get(9) + csv.get(10))) {
						throw new KSPException(ErrorConstants.VK03_errorCode,
								"Üye,hesap,vekil sicil no,başlangıç ve bitiş tarihi aynı olan kayıt olmamalıdır.");
					}
					
					if (!csv.get(10).equals("")
							&& (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(csv.get(9)), MKKDateTimeUtil.addDays(new MKKDateTime(csv.get(10)), 1)))) {
						throw new KSPException(ErrorConstants.OI22_errorCode, "Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
					}

					if (StringUtils.equals(AccountConstants.PROXY_NO, csv.get(6)) && StringUtils.equals(AccountConstants.PROXY_NO, csv.get(7))
							&& StringUtils.equals(AccountConstants.PROXY_NO, csv.get(8))) {
						throw new KSPException(ErrorConstants.VK21_errorCode, "Tüm vekalet konuları hayır olamaz. ");
					}

					SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, sendMember, KSPConstants.HESAP,
							AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);

					bag.put("IS_AUTO_CONFIRM", authBag.existsKey("AUTH_ID_OID") ? "1" : "0");

					bag.put("PROCESS", AccountConstants.PROCESS_PROXY_NEW);
					bag.put("MESSAGE_OID", msgOID);
					bag.put("MESSAGE_ID", messageId);
					bag.put("SENDER_REFERENCE", sendRef);
					bag.put("SENDER_MEMBER", sendMember);
					bag.put("PURPOSE", spIn.getAsString("PURPOSE"));
					bag.put("SENDER", sender);
					bag.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
					bag.put("TYPE", KSPConstants.HESAP);
					bag.put("FROM_CSV", "true");
					bag.put("CSV_ROW", csvRow);
					bag.setServiceName(MksServiceEnum.NEW_UPDATE_TH160);
					ServiceExecuter.executeInQueue(bag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);

				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, bag.getAsString("ORDER_INDEX"), csvRow, e);
				}

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return spout;
	}

	/**
	 * @servicename TH160_UPDATE_DELETE_PROXY_REQUEST_CSV
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TH160_UPDATE_DELETE_PROXY_REQUEST_CSV)
	public SP processUpdateDeleteCsvOrder(SP spIn) throws KSPException {

		SP spout = new SP();
		Session session = null;

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String sender = spIn.getAsString("SENDER");
		String csvString = spIn.getAsString("CSV");
		CsvReader csv = null;
		String csvRow = "";
		SP bag = new SP();

		try {
			session = HibernateUtil.getSession();
			csv = CsvReader.parse(csvString);
			while (csv.readRecord()) {
				try {
					csvRow = csv.getRawRecord();
					bag = generateUpdateDeleteSP(csv);
					SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, sendMember, KSPConstants.HESAP,
							AccountConstants.PURPOSE_CONFIRM_TH162_REQUEST);
					bag.put("IS_AUTO_CONFIRM", authBag.existsKey("AUTH_ID_OID") ? "1" : "0");

					if (StringUtils.equals(AccountConstants.OP_TYPE_UPDATE, csv.get(1)) && StringUtils.isBlank(csv.get(7))
							&& StringUtils.isBlank(csv.get(8)) && StringUtils.isBlank(csv.get(9))
							&& StringUtils.isBlank(csv.get(10)) && StringUtils.isBlank(csv.get(11)))
						throw new KSPException(ErrorConstants.VK19_errorCode,
								"Yeni Hesap Açım, Yeni Alım Satım, Yeni Diğer, Yeni Başlangıç Tarihi, Yeni Bitiş Tarihi alanlarından en az biri güncellenmelidir.");

					if (!csv.get(11).equals("")
							&& (!MKKDateTimeUtil.isBeforeDate(new MKKDateTime(csv.get(10)), MKKDateTimeUtil.addDays(new MKKDateTime(csv.get(11)), 1)))) {
						throw new KSPException(ErrorConstants.OI22_errorCode, "Yeni Başlangıç Tarihi Yeni Bitiş Tarihinden Küçük Olmalıdır.");
					}

					if (StringUtils.equals(AccountConstants.OP_TYPE_UPDATE, csv.get(1)) && StringUtils.equals(AccountConstants.PROXY_NO, csv.get(7))
							&& StringUtils.equals(AccountConstants.PROXY_NO, csv.get(8))
							&& StringUtils.equals(AccountConstants.PROXY_NO, csv.get(9))) {
						throw new KSPException(ErrorConstants.VK21_errorCode, "Tüm vekalet konuları hayır olamaz. ");
					}

					if (StringUtils.equals(AccountConstants.OP_TYPE_UPDATE, csv.get(1))) {
						if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spIn.getAsString("SENDER"),
								spIn.getAsString("SENDER_MEMBER"),
								spIn.getAsString("TYPE"),
								AccountConstants.PURPOSE_UPDATE_TH160_REQUEST).existsKey("AUTH_ID_OID"))
							throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti onay yetkisi olmalıdır.");
						bag.put("PROCESS", AccountConstants.PROCESS_PROXY_UPDATE);
						bag.setServiceName(MksServiceEnum.NEW_UPDATE_TH160);
					}
					else if (StringUtils.equals(AccountConstants.OP_TYPE_CANCEL, csv.get(1))) {
						if (!AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spIn.getAsString("SENDER"),
								spIn.getAsString("SENDER_MEMBER"),
								spIn.getAsString("TYPE"),
								AccountConstants.PURPOSE_DELETE_TH160_REQUEST).existsKey("AUTH_ID_OID"))
							throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti onay yetkisi olmalıdır.");
						bag.put("PROCESS", AccountConstants.PROCESS_PROXY_CANCEL);
						bag.setServiceName(MksServiceEnum.DELETE_TH160);
					}
					SP accSP = new SP();
					String proxyAccIdOid = "";
					accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					accSP.put("MEMBER_ID", bag.getAsString("PROXY_UYE").trim());
					accSP.put("ACC_NO", bag.getAsString("PROXY_HESAP_NO").trim());
					accSP = ServiceExecuter.execute(accSP);
					if (accSP.existsKey("ACC_OID")) {
						proxyAccIdOid = accSP.getAsString("ACC_OID");
					}

					Query<?> query = session.createQuery("select p from ProxyEntry p where p.csdAccIdOid = :csdAccIdOid and p.member.mbrId = :mbrId" +
							" and p.registryNo = :fRegNo and p.startDate = :pStartDate  " +
							(StringUtils.isNotBlank(bag.getAsString("PROXY_BIT_TARIH_ORIGINAL")) ? " and p.endDate = :pEndDate "
									: " and p.endDate is null ") +
							" and p.opStat = :opStat and ((p.opType in (:opTypeGR, :opTypeGN) and p.cancelMsgIdOid is null ) or (p.approveMsgIdOid  is not null and p.opType <> :opTypeIP  ) ) ");
					query.setParameter("csdAccIdOid", proxyAccIdOid);
					query.setParameter("mbrId", bag.getAsString("PROXY_UYE").trim());
					query.setParameter("csdAccIdOid", proxyAccIdOid);
					query.setParameter("fRegNo", bag.get("PROXY_SICIL_NO").toInteger());
					query.setParameter("pStartDate", MKKDateTimeUtil.parseMKKDateFormattedString(bag.getAsString("PROXY_BAS_TARIH_ORIGINAL")));
					if (StringUtils.isNotBlank(bag.getAsString("PROXY_BIT_TARIH_ORIGINAL")))
						query.setParameter("pEndDate", MKKDateTimeUtil.parseMKKDateFormattedString(bag.getAsString("PROXY_BIT_TARIH_ORIGINAL")));
					query.setParameter("opStat", AccountConstants.PROXY_OPSTAT_ACTIVE);
					query.setParameter("opTypeGR", AccountConstants.PROXY_OPTYPE_GIRIS);
					query.setParameter("opTypeGN", AccountConstants.PROXY_OPTYPE_GUNCELLEME_GIRIS);
					query.setParameter("opTypeIP", AccountConstants.PROXY_OPTYPE_SILME_GIRIS);
					List list = query.list();
					if (list.size() > 0) {
						ProxyEntry proxyEntry = (ProxyEntry) list.get(0);
						bag.put("PROXY_AD", proxyEntry.getName());
						bag.put("PROXY_SOYAD", proxyEntry.getSurname());
						if (bag.existsKey("PROXY_KONU_"))
							if (StringUtils.equals(AccountConstants.OP_TYPE_UPDATE, csv.get(1)))
								bag.put("PROXY_UP_REQ_OID", proxyEntry.getObjid());
							else if (StringUtils.equals(AccountConstants.OP_TYPE_CANCEL, csv.get(1)))
								bag.put("PROXY_REQ_OID", proxyEntry.getObjid());
					}
					else {
						throw new KSPException(ErrorConstants.VK18_errorCode, "Güncellenecek / iptal Edilecek kayıt bulunamamıştır.");
					}

					bag.put("MESSAGE_OID", msgOID);
					bag.put("MESSAGE_ID", messageId);
					bag.put("SENDER_REFERENCE", sendRef);
					bag.put("SENDER_MEMBER", sendMember);
					bag.put("PURPOSE", spIn.getAsString("PURPOSE"));
					bag.put("SENDER", sender);
					bag.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));
					bag.put("TYPE", KSPConstants.HESAP);
					bag.put("FROM_CSV", "true");
					bag.put("CSV_ROW", csvRow);
					ServiceExecuter.executeInQueue(bag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);

				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, bag.getAsString("ORDER_INDEX"), csvRow, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}
		return spout;
	}

	private static SP generateSP(CsvReader csv) throws IOException {

		SP bag = new SP();

		bag.put("ORDER_INDEX", csv.get(0));
		bag.put("PROXY_UYE", csv.get(1).toUpperCase());
		bag.put("PROXY_HESAP_NO", csv.get(2).toUpperCase());
		bag.put("PROXY_SICIL_NO", csv.get(3));
		bag.put("PROXY_AD", csv.get(4).toUpperCase());
		bag.put("PROXY_SOYAD", csv.get(5).toUpperCase());
		bag.put("PROXY_KONU_H", AccountConstants.PROXY_YES.equals(csv.get(6)) ? "1" : "0");
		bag.put("PROXY_KONU_A", AccountConstants.PROXY_YES.equals(csv.get(7)) ? "1" : "0");
		bag.put("PROXY_KONU_D", AccountConstants.PROXY_YES.equals(csv.get(8)) ? "1" : "0");
		bag.put("PROXY_BAS_TARIH", csv.get(9));
		bag.put("PROXY_BIT_TARIH", csv.get(10));
		bag.put("PROXY_ACIKLAMA", csv.get(11).toUpperCase());

		return bag;
	}

	private static SP generateUpdateDeleteSP(CsvReader csv) throws KSPException, IOException {
		SP bag = new SP();

		bag.put("ORDER_INDEX", csv.get(0));
		bag.put("PROXY_UYE", csv.get(2).toUpperCase());
		bag.put("PROXY_HESAP_NO", csv.get(3).toUpperCase());
		bag.put("PROXY_SICIL_NO", csv.get(4));
		bag.put("PROXY_BAS_TARIH_ORIGINAL", csv.get(5));
		bag.put("PROXY_BIT_TARIH_ORIGINAL", csv.get(6));
		if (StringUtils.isNotBlank(csv.get(7)))
			bag.put("PROXY_KONU_H", AccountConstants.PROXY_YES.equals(csv.get(7)) ? "1" : "0");
		else
			bag.put("PROXY_KONU_H", "");
		if (StringUtils.isNotBlank(csv.get(8)))
			bag.put("PROXY_KONU_A", AccountConstants.PROXY_YES.equals(csv.get(8)) ? "1" : "0");
		else
			bag.put("PROXY_KONU_A", "");
		if (StringUtils.isNotBlank(csv.get(9)))
			bag.put("PROXY_KONU_D", AccountConstants.PROXY_YES.equals(csv.get(9)) ? "1" : "0");
		else
			bag.put("PROXY_KONU_D", "");
		if (StringUtils.isNotBlank(csv.get(10)))
			bag.put("PROXY_BAS_TARIH", csv.get(10));
		else
			bag.put("PROXY_BAS_TARIH", "");
		if (StringUtils.isNotBlank(csv.get(11)))
			bag.put("PROXY_BIT_TARIH", csv.get(11));
		else
			bag.put("PROXY_BIT_TARIH", "");

		bag.put("PROXY_ACIKLAMA", csv.get(12).toUpperCase());

		return bag;
	}

}