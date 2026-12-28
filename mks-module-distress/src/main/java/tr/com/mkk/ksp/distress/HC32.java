package tr.com.mkk.ksp.distress;

import java.util.Iterator;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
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
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;

@Component(name = MksComponent.Distress)
public class HC32 {

	// DISTRESS_ONLINE_CONFORMITY_YES_HC32
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_YES_HC32)
	public SP onlineConformity_YES_HC32(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		String opStat = inSP.existsKey("OP_STAT") ? inSP.getAsString("OP_STAT") : "";
		String msg = inSP.existsKey("MESSAGE_OID") ? inSP.getAsString("MESSAGE_OID") : "";
		
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			DistressOnlineConformity doc = null;
			if (inSP.existsKey("FROM_OI")) {

				String refNo = inSP.getAsString("REFNO");
				String islemTarihi = inSP.getAsString("ISLEM_TARIHI");
				String hesapNo = inSP.getAsString("HESAP_NO");
				String uyeKodu = inSP.getAsString("UYE_KODU");

				String mbrIdOid = "";
				if (!uyeKodu.equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", uyeKodu);
					temp = ServiceExecuter.execute(temp);
					if (temp.existsKey("MBR_OID"))
						mbrIdOid = temp.getAsString("MBR_OID");
					else
						throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { uyeKodu });
				}

				Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc, AccsInMbr aim  " +
				        "where doc.recStat = 'A' " +
				        "and aim.account.objid = doc.csdAccIdOid " +
				        "and doc.oiRefNo = :refNo " +
				        "and trunc(doc.recDate) = to_date(:islemTarihi, 'YYYYMMDD') " +
				        "and aim.mbrAccNo like :mbrAccNo " +
				        "and doc.mbrIdOid = :mbrIdOid ");
				query.setParameter("refNo", refNo);
				query.setParameter("islemTarihi", islemTarihi);
				query.setParameter("mbrAccNo", hesapNo + "%");
				query.setParameter("mbrIdOid", mbrIdOid);

				it = query.iterate();
			}
			else {
				Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc " +
				        "where doc.recStat = 'A' " +
				        "and doc.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
			}
			
			
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HC012_errorCode, "İlgili online mutabakat kaydı tanımlı olmalıdır.");
			else {
				doc = (DistressOnlineConformity) it.next();
				if (opStat.equals(DistressConstants.STAT_HC_ONLINE_CONFORM)) {
					if (!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM))
						throw new KSPException(ErrorConstants.HC013_errorCode, "İlgili online mutabakat kaydının durumu 'MT' olmalıdır.");
				}
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(doc);
					session.refresh(doc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				if (doc.getRecStat().equals(KSPConstants.PASSIVE))
					return new SP();
				doc.setRecStat(KSPConstants.PASSIVE);
				session.update(doc);
			}

			DistressOnlineConformity docMG = new DistressOnlineConformity();
			docMG.setInvRegNoOid(doc.getInvRegNoOid());
			docMG.setMbrIdOid(doc.getMbrIdOid());
			docMG.setCsdAccIdOid(doc.getCsdAccIdOid());
			docMG.setDorAccOid(doc.getDorAccOid());
			docMG.setExecutiveOffice(doc.getExecutiveOffice());
			docMG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());
			docMG.setFileNo(doc.getFileNo());
			docMG.setReason(doc.getReason());
			docMG.setCreditAmount(doc.getCreditAmount());

			docMG.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			docMG.setRecStat(KSPConstants.ACTIVE);
			docMG.setRecDate(new MKKDateTime().getDateTime());
			docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_ENTER);
			docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			docMG.setDistType(doc.getDistType());
			session.save(docMG);
			session.flush();

			HibernateUtil.evict(docMG);

			SP tempSP = new SP();
			if (inSP.existsKey("FROM_OI")) {
				tempSP.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_APPROVE_HC34);
				tempSP.put("PURPOSE", DistressConstants.HC34_CSV_APP_PURPOSE);
				tempSP.put("SENDER", inSP.getAsString("SENDER"));
				tempSP.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));
				tempSP.put("SENDER_REFERENCE", inSP.getAsString("SENDER_REFERENCE"));
				tempSP.put("TYPE", inSP.getAsString("TYPE"));
				tempSP.put("OBJID", docMG.getObjid());
				tempSP.put("MESSAGE_OID", msg);
				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.OI_DISTRESS_ONLINE_CONFORMITY_LIST)
	public SP onlineEntegrasyonLoadConformitList(SP inSP) throws KSPException, CSException {
		Session session = null;
		SP resultSet = new SP();
		String sicilNo = inSP.getAsString("SICIL_NO");
		String uyeKodu = inSP.getAsString("UYE_KODU");
		String hesapNo = inSP.getAsString("HESAP_NO");
		String islTarihi = inSP.getAsString("ISLEM_TARIHI");
		String refNo = inSP.getAsString("REFERENCE_NO");
		String opStat = inSP.getAsString("OP_STAT");

		try {


			SP refCheckSP = new SP();
			refCheckSP.put("REFERENCE_NO", refNo);
			refCheckSP.put("OP_STAT", opStat);
			refCheckSP.put("ISLEM_TARIHI", islTarihi);
			refCheckSP.put("HESAP_NO", hesapNo);
			refCheckSP.put("SICIL_NO", sicilNo);

			SP refCheckResult = refCheckOI(refCheckSP);
			if (refCheckResult.getSize("TABLE") > 0) {
				resultSet = refCheckResult;
			}
			else {

				session = HibernateUtil.getSession();
				String sqlStr = "";
				sqlStr += "select doc from DistressOnlineConformity doc, AccsInMbr aim " +
				        "where doc.recStat = 'A' " +
				        "and aim.account.objid = doc.csdAccIdOid and doc.oiRefNo is null ";

				String mbrIdOid = "", registryNoOid = "";
				if (!uyeKodu.equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", uyeKodu);
					temp = ServiceExecuter.execute(temp);
					if (temp.existsKey("MBR_OID"))
						mbrIdOid = temp.getAsString("MBR_OID");
					else
						throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { uyeKodu });
				}

				if (!hesapNo.equals(""))
					sqlStr += "and aim.mbrAccNo like :mbrAccNo ";
				if (!sicilNo.equals("")) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
					tmp.put("CRI_REG_NO", sicilNo);
					tmp.put("INV_STAT", "ALL");
					tmp = ServiceExecuter.execute(tmp);
					if (tmp.existsKey("INV_OID"))
						registryNoOid = tmp.getAsString("INV_OID");
					else
						throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
				}
				if (!mbrIdOid.equals(""))
					sqlStr += "and doc.mbrIdOid = :mbrIdOid ";
				if (!registryNoOid.equals(""))
					sqlStr += "and doc.invRegNoOid = :registryNoOid ";
				if (!islTarihi.equals(""))
					sqlStr += "and trunc(doc.recDate) = to_date(:recDate, 'YYYYMMDD') ";
				if (!opStat.equals(""))
					sqlStr += "and doc.opStat = :opStat ";

				Query<?> query = session.createQuery(sqlStr);

				if (!mbrIdOid.equals(""))
					query.setParameter("mbrIdOid", mbrIdOid);
				if (!hesapNo.equals(""))
					query.setParameter("mbrAccNo", hesapNo + "%");
				if (!registryNoOid.equals(""))
					query.setParameter("registryNoOid", registryNoOid);
				if (!islTarihi.equals(""))
					query.setParameter("recDate", islTarihi);
				if (!opStat.equals(""))
					query.setParameter("opStat", opStat);
				query.setMaxResults(50);
				List list = query.list();

				for (int i = 0; i < list.size(); i++) {
					DistressOnlineConformity doc = (DistressOnlineConformity) list.get(i);

					if (doc.getMbrIdOid() != null) {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
						temp.put("OID", doc.getMbrIdOid());
						temp = ServiceExecuter.execute(temp);
						resultSet.put("TABLE", i, "UYE_KODU", temp.getAsString("MBR_ID"));
					}
					if (doc.getCsdAccIdOid() != null) {
						SP tmp = new SP();
						tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						tmp.put("OID", doc.getCsdAccIdOid());
						tmp = ServiceExecuter.execute(tmp);
						if (tmp.existsKey("ACC_NO"))
							resultSet.put("TABLE", i, "HESAP_NO", tmp.getAsString("ACC_NO"));
						else
							resultSet.put("TABLE", i, "HESAP_NO", "");
					}
					if (doc.getInvRegNoOid() != null) {
						SP temp = new SP();
						temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
						temp.put("OID", doc.getInvRegNoOid());
						temp.put("INV_STAT", "ALL");
						temp = ServiceExecuter.execute(temp);

						String yatirimci = "";
						if (temp.existsAndNotBlank("FIRST_NAME"))
							yatirimci = temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME");
						else
							yatirimci = temp.getAsString("TITLE");
						
						resultSet.put("TABLE", i, "YATIRIMCI", yatirimci);
					}
					resultSet.put("TABLE", i, "BILDIREN_KURUM", doc.getExecutiveOffice());
					resultSet.put("TABLE", i, "DOSYA_NO", doc.getFileNo());
					resultSet.put("TABLE", i, "ISLEM_TARIHI", doc.getRecDate().toString());

					resultSet.put("TABLE", i, "ALACAK_TUTARI", doc.getCreditAmount().toString());
					resultSet.put("TABLE", i, "HACIZ_NEDENI", doc.getReason());
					if (doc.getOiRefNo() == null) {
						doc.setOiRefNo(refNo);
						session.update(doc);
					}

				}
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return resultSet;
	}

	private SP refCheckOI(SP SpIn) throws KSPException, CSException {
		Session session = null;
		try {
			String hesapNo = SpIn.getAsString("HESAP_NO");
			String islemTarihi = SpIn.getAsString("ISLEM_TARIHI");
			String refNo = SpIn.getAsString("REFERENCE_NO");
			String opStat = SpIn.getAsString("OP_STAT");

			String sqlStr = "";
			session = HibernateUtil.getSession();
			sqlStr += "select doc from DistressOnlineConformity doc, AccsInMbr aim " +
			        "where doc.recStat = 'A' " +
			        "and aim.account.objid = doc.csdAccIdOid  ";
			if (!hesapNo.equals(""))
				sqlStr += "and aim.mbrAccNo like :mbrAccNo ";
			if (!islemTarihi.equals(""))
				sqlStr += "and trunc(doc.recDate) = to_date(:recDate, 'YYYYMMDD') ";
			if (!refNo.equals(""))
				sqlStr += "and doc.oiRefNo = :refNo ";
			if (!opStat.equals(""))
				sqlStr += "and doc.opStat = :opStat ";

			Query<?> query = session.createQuery(sqlStr);

			if (!hesapNo.equals(""))
				query.setParameter("mbrAccNo", hesapNo + "%");
			if (!islemTarihi.equals(""))
				query.setParameter("recDate", islemTarihi);
			if (!refNo.equals(""))
				query.setParameter("refNo", refNo);
			if (!opStat.equals(""))
				query.setParameter("opStat", opStat);

			query.setMaxResults(50);
			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				DistressOnlineConformity doc = (DistressOnlineConformity) list.get(i);

				if (doc.getMbrIdOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("OID", doc.getMbrIdOid());
					temp = ServiceExecuter.execute(temp);
					SpIn.put("TABLE", i, "UYE_KODU", temp.getAsString("MBR_ID"));
				}
				if (doc.getCsdAccIdOid() != null) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tmp.put("OID", doc.getCsdAccIdOid());
					tmp = ServiceExecuter.execute(tmp);
					if (tmp.existsKey("ACC_NO"))
						SpIn.put("TABLE", i, "HESAP_NO", tmp.getAsString("ACC_NO"));
					else
						SpIn.put("TABLE", i, "HESAP_NO", "");
				}
				if (doc.getInvRegNoOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					temp.put("OID", doc.getInvRegNoOid());
					temp.put("INV_STAT", "ALL");
					temp = ServiceExecuter.execute(temp);

					String yatirimci = "";
					if (temp.existsAndNotBlank("FIRST_NAME"))
						yatirimci = temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME");
					else
						yatirimci = temp.getAsString("TITLE");
					
					SpIn.put("TABLE", i, "YATIRIMCI", yatirimci);
				}
				SpIn.put("TABLE", i, "BILDIREN_KURUM", doc.getExecutiveOffice());
				SpIn.put("TABLE", i, "DOSYA_NO", doc.getFileNo());
				SpIn.put("TABLE", i, "ISLEM_TARIHI", doc.getRecDate().toString());

				SpIn.put("TABLE", i, "ALACAK_TUTARI", doc.getCreditAmount().toString());
				SpIn.put("TABLE", i, "HACIZ_NEDENI", doc.getReason());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return SpIn;

	}



	// DISTRESS_ONLINE_CONFORMITY_NO_HC32
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_NO_HC32)
	public SP onlineConformity_NO_HC32(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		String msg = inSP.existsKey("MESSAGE_OID") ? inSP.getAsString("MESSAGE_OID") : "";
		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			DistressOnlineConformity doc = null;
			if (inSP.existsKey("FROM_OI")) {

				String refNo = inSP.getAsString("REFNO");
				String islemTarihi = inSP.getAsString("ISLEM_TARIHI");
				String hesapNo = inSP.getAsString("HESAP_NO");
				String uyeKodu = inSP.getAsString("UYE_KODU");

				String mbrIdOid = "";
				if (!uyeKodu.equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("MEMBER_ID", uyeKodu);
					temp = ServiceExecuter.execute(temp);
					if (temp.existsKey("MBR_OID"))
						mbrIdOid = temp.getAsString("MBR_OID");
					else
						throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { uyeKodu });
				}


				Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc, AccsInMbr aim  " +
				        "where doc.recStat = 'A' " +
				        "and aim.account.objid = doc.csdAccIdOid " +
				        "and doc.oiRefNo = :refNo " +
				        "and trunc(doc.recDate) = to_date(:islemTarihi, 'YYYYMMDD') " +
				        "and aim.mbrAccNo like :mbrAccNo " +
				        "and doc.mbrIdOid = :mbrIdOid ");
				query.setParameter("refNo", refNo);
				query.setParameter("islemTarihi", islemTarihi);
				query.setParameter("mbrAccNo", hesapNo + "%");
				query.setParameter("mbrIdOid", mbrIdOid);


				it = query.iterate();
			}
			else {
				Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc " +
				        "where doc.recStat = 'A' " +
				        "and doc.objid = :objid ");
				query.setParameter("objid", objid);
				it = query.iterate();
			}

			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HC012_errorCode, "İlgili online mutabakat kaydı tanımlı olmalıdır.");
			else {
				doc = (DistressOnlineConformity) it.next();
				
				if (DistressUtil.isInvestorHasInjunction(doc))
					throw new KSPException(ErrorConstants.HC066_errorCode, "Mutabakat bildirimi yapılmak istenen sicil için hesaba tedbir bulunmamalıdır.");

				if (!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM))
					throw new KSPException(ErrorConstants.HC013_errorCode, "İlgili online mutabakat kaydının durumu 'MT' olmalıdır.");
				
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(doc);
					session.refresh(doc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				
				if (doc.getRecStat().equals(KSPConstants.PASSIVE))
					return new SP();
				
				doc.setRecStat(KSPConstants.PASSIVE);
				session.update(doc);
			}

			DistressOnlineConformity docMG = new DistressOnlineConformity();
			docMG.setInvRegNoOid(doc.getInvRegNoOid());
			docMG.setMbrIdOid(doc.getMbrIdOid());
			docMG.setCsdAccIdOid(doc.getCsdAccIdOid());
			docMG.setDorAccOid(doc.getDorAccOid());
			docMG.setExecutiveOffice(doc.getExecutiveOffice());
			docMG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());
			docMG.setFileNo(doc.getFileNo());
			docMG.setReason(doc.getReason());
			docMG.setCreditAmount(doc.getCreditAmount());
			docMG.setMsgIdOid(msg);
			docMG.setRecStat(KSPConstants.ACTIVE);
			docMG.setRecDate(new MKKDateTime().getDateTime());
			docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_ENTER);
			docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			docMG.setDistType(doc.getDistType());
			session.save(docMG);
			session.flush();

			SP tempSP = new SP();

			if (inSP.existsAndNotBlank("FROM_OI")) {
				tempSP.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_APPROVE_HC34);
				tempSP.put("PURPOSE", DistressConstants.HC34_CSV_CAN_PURPOSE);
				tempSP.put("SENDER", inSP.getAsString("SENDER"));
				tempSP.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));
				tempSP.put("SENDER_REFERENCE", inSP.getAsString("SENDER_REFERENCE"));
				tempSP.put("TYPE", inSP.getAsString("TYPE"));
				tempSP.put("OBJID", docMG.getObjid());
				tempSP.put("MESSAGE_OID", msg);
				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return new SP();
	}
	
}