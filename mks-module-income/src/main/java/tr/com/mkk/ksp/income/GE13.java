package tr.com.mkk.ksp.income;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeExemptAcc;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccClass;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccClassEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptAccEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptInv;
import tr.com.mkk.ksp.income.orm.IncomeExemptInvEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMic;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMicEntry;
import tr.com.mkk.ksp.income.orm.IncomeExemptMember;
import tr.com.mkk.ksp.income.orm.IncomeExemptMemberEntry;

public class GE13 {

	public static SP processExemptMemberApprove(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptMemberEntry entry = session.get(IncomeExemptMemberEntry.class, spIn.getAsString("OID"));

			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (IncomeUtil.isIncomeDefExist(entry.getIncomeDef().getObjid()) == false)
					throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

				if (IncomeUtil.isMbrExist(entry.getMbrIdOid()) == false)
					throw new KSPException(ErrorConstants.U014_errorCode, "Üye kodu tanımlı olmalıdır");

				if (IncomeUtil.isMbrExemptExist(entry.getMbrIdOid(), entry.getIncomeDef().getObjid(), null, null) == true)
					throw new KSPException(ErrorConstants.GE007_errorCode,
							"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmamalıdır");

				if (!(entry.getIncomeDef().getObjid().equals("0"))) {
					if (IncomeUtil.isIncomeExemptMbrMbrClassTypeEqualsIncomeDefMbrClassType(entry.getMbrIdOid(),
							entry.getIncomeDef().getObjid()) == false)
						throw new KSPException(ErrorConstants.GE009_errorCode,
								"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmamalıdır");
				}

				IncomeExemptMember iem = new IncomeExemptMember();
				iem.setMbrIdOid(entry.getMbrIdOid());
				iem.setIncomeDefOid(entry.getIncomeDef().getObjid());
				iem.setCancelDate(entry.getCancelDate());
				iem.setEntryDate(entry.getEntryDate());
				EntityUtil.saveOrUpdateEntity(iem);

				entry.setIncExemptMemberOid(iem.getObjid());
				entry.setOpStat(IncomeConstants.OP_STAT_ON);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (IncomeUtil.isMbrExemptExist(entry.getMbrIdOid(), entry.getIncomeDef().getObjid(), null, null) == false)
					throw new KSPException(ErrorConstants.GE008_errorCode,
							"Gelir Kodu+ÜYE Koduna ait sistemde GELİRDEN BAĞIŞIK KURUM listesinde tanımlı olmalıdır");

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				IncomeExemptMember iem = session.get(IncomeExemptMember.class, entry.getIncExemptMemberOid());
				iem.setRecordStatus(IncomeConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(iem);

				entry.setOpStat(IncomeConstants.OP_STAT_SO);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			if (spIn.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("MSG_ID_OID"), spIn.getAsString("MSQ_SEQ_NO"),
						spIn.getAsString("CSV_ROW"), null);

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptAccClassCancel(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptAccClassEntry entry = session.get(IncomeExemptAccClassEntry.class, spIn.getAsString("OID"));

			String opStat = spIn.getAsString("OP_TYPE");

			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_IG);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_SI);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptIsinMicCancel(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptIsinMicEntry entry = session.get(IncomeExemptIsinMicEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_IG);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_SI);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptAccountCancel(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			IncomeExemptAccEntry entry = session.get(IncomeExemptAccEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_IG);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_SI);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptMemberCancel(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptMemberEntry entry = session.get(IncomeExemptMemberEntry.class, spIn.getAsString("OID"));

			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_IG);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				entry.setOpStat(IncomeConstants.OP_STAT_SI);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			if (spIn.existsKey("CSV_ROW"))
				MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString("MSG_ID_OID"), spIn.getAsString("MSQ_SEQ_NO"),
						spIn.getAsString("CSV_ROW"), null);

			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptAccClassApprove(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptAccClassEntry entry = session.get(IncomeExemptAccClassEntry.class, spIn.getAsString("OID"));

			String opStat = spIn.getAsString("OP_TYPE");

			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (IncomeUtil.isIncomeDefExist(entry.getIncomeDef().getObjid()) == false)
					throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

				if (IncomeUtil.isAccClassExist(entry.getAccClassOid()) == false)
					throw new KSPException(ErrorConstants.TM100_errorCode,
							"Gelirden bağışık hesap sınıfı HESAP SINIFLARI listesinde tanımlı olmalıdır");

				if (IncomeUtil.isAccClassExemptExist(entry.getAccClassOid(), entry.getIncomeDef().getObjid()) == true)
					throw new KSPException(ErrorConstants.GE010_errorCode,
							"Gelir Türü Kodu+Gelirden Bağışık Hesap Sınıfı  sistemde GELİRDEN BAĞIŞIK HESAP SINIFLARI listesinde tanımlı olmamalıdır");

				IncomeExemptAccClass ieac = new IncomeExemptAccClass();
				ieac.setAccClassOid(entry.getAccClassOid());
				ieac.setIncomeDefOid(entry.getIncomeDef().getObjid());
				EntityUtil.saveOrUpdateEntity(ieac);

				entry.setIncExemptAccClassOid(ieac.getObjid());
				entry.setOpStat(IncomeConstants.OP_STAT_ON);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (IncomeUtil.isAccClassExemptExist(entry.getAccClassOid(), entry.getIncomeDef().getObjid()) == false)
					throw new KSPException(ErrorConstants.GE011_errorCode,
							"Gelir Türü Kodu+Gelirden Bağışık Hesap Sınıfı  sistemde GELİRDEN BAĞIŞIK HESAP SINIFLARI listesinde tanımlı olmalıdır"); // By
																																						// Bekir
																																						// Ziya
																																						// Karaçöl

				IncomeExemptAccClass ieac = session.get(IncomeExemptAccClass.class, entry.getIncExemptAccClassOid());
				ieac.setRecordStatus(IncomeConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(ieac);

				entry.setOpStat(IncomeConstants.OP_STAT_SO);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static SP processExemptIsinMicApprove(SP spIn) throws KSPException {
		SP spOut = new SP();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeExemptIsinMicEntry entry = session.get(IncomeExemptIsinMicEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (!IncomeUtil.isIncomeDefExist(entry.getIncomeDef().getObjid()))
					throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır");

				String micCode = IncomeUtil.getMicFromIsinMicOid(entry.getIsinMicOid());
				if (!IncomeUtil.isMicExist(micCode))
					throw new KSPException(ErrorConstants.H048_errorCode, "Gelirden Bağışık Kıymetin MIC Kodu MICS listesinde tanımlı olmalıdır", new String[] { micCode });

				String isinCode = IncomeUtil.getIsinFromIsinMicOid(entry.getIsinMicOid());
				if (!IncomeUtil.isIsinExist(isinCode))
					throw new KSPException(ErrorConstants.H049_errorCode, "Gelirden Bağışık Kıymetin ISIN Kodu ISIN listesinde tanımlı olmalıdır", new String[] { isinCode });

				if (IncomeUtil.isIsinMicExemptExist(entry.getIsinMicOid(), entry.getIncomeDef().getObjid(), entry.getOpenCloseFlag()))
					throw new KSPException(ErrorConstants.GE012_errorCode,
							"Gelir Kodu+Gelirden Bağışık Kıymetin MIC Kodu+ Gelirden Bağışık Kıymetin ISIN Kodu  GELİRDEN BAĞIŞIK KIYMETLER listesinde tanımlı olmamalıdır");

				IncomeExemptIsinMic ieim = new IncomeExemptIsinMic();
				ieim.setIsinMicOid(entry.getIsinMicOid());
				ieim.setIncomeDefOid(entry.getIncomeDef().getObjid());
				ieim.setOpenCloseFlag(entry.getOpenCloseFlag());
				EntityUtil.saveOrUpdateEntity(ieim);

				entry.setIncExemptIsinMicOid(ieim.getObjid());
				entry.setOpStat(IncomeConstants.OP_STAT_ON);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (IncomeUtil.isIsinMicExemptExist(entry.getIsinMicOid(), entry.getIncomeDef().getObjid(), entry.getOpenCloseFlag()) == false)
					throw new KSPException(ErrorConstants.GE013_errorCode,
							"Gelir Kodu+Gelirden Bağışık Kıymetin MIC Kodu+ Gelirden Bağışık Kıymetin ISIN Kodu  GELİRDEN BAĞIŞIK KIYMETLER listesinde tanımlı olmalıdır");

				IncomeExemptIsinMic ieim = session.get(IncomeExemptIsinMic.class, entry.getIncExemptIsinMicOid());
				ieim.setRecordStatus(IncomeConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(ieim);

				entry.setOpStat(IncomeConstants.OP_STAT_SO);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	public static SP processExemptAccountApprove(SP spIn) throws KSPException {

		SP spOut = new SP();
		Session session = null;
		Iterator it = null;

		try {
			session = HibernateUtil.getSession();
			IncomeExemptAccEntry entry = session.get(IncomeExemptAccEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				if (IncomeUtil.isIncomeCodeExist(entry.getIncomeDef().getObjid()) == false)
					throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu tanımlı olmalıdır");

				if (entry.getCsdAccIdOid() == null || entry.getCsdAccIdOid().equals(""))
					throw new KSPException(ErrorConstants.GE041_errorCode, "Gelirden Bağışık Üye kodu + Hesap No” tanımlı olmalıdır.");

				String sql = "";
				if (entry.getIncomeDef().getObjid().equals("0")) {
					sql = "select iea " +
							"from IncomeExemptAcc as iea " +
							"where iea.csdAccIdOid=:csdAccIdOid " +
							"and iea.incCodeOid is null ";
				}
				else {
					sql = "select iea " +
							"from IncomeExemptAcc as iea " +
							"where iea.incCodeOid=:incCodeOid " +
							"and iea.csdAccIdOid=:csdAccIdOid ";
				}
				Query<?> query = session.createQuery(sql);

				if (entry.getIncomeDef().getObjid().equals("0")) {
					query.setParameter("csdAccIdOid", entry.getCsdAccIdOid());
				}
				else {
					query.setParameter("incCodeOid", entry.getIncomeDef().getObjid());
					query.setParameter("csdAccIdOid", entry.getCsdAccIdOid());
				}

				it = query.iterate();
				if (it.hasNext()) {
					throw new KSPException(ErrorConstants.GE042_errorCode,
							"Üye kodu + Muhasebe masraf merkezi kodu na ait sistemde kayıt olmamalıdır");
				}

				IncomeExemptAcc iea = new IncomeExemptAcc();
				iea.setCsdAccIdOid(entry.getCsdAccIdOid());
				if (!entry.getIncomeDef().getObjid().equals("0"))
					iea.setIncCodeOid(entry.getIncomeDef().getObjid());
				EntityUtil.saveOrUpdateEntity(iea);

				entry.setIncExemptAccOid(iea.getObjid());
				entry.setOpStat(IncomeConstants.OP_STAT_ON);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);

				session.flush();
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				Query<?> query = session.createQuery("select iea from IncomeExemptAcc iea " +
						"where iea.objid = :objid ");
				query.setParameter("objid", entry.getIncExemptAccOid());

				if (!query.iterate().hasNext()) {
					throw new KSPException(ErrorConstants.GE043_errorCode, "Üye kodu + Muhasebe masraf merkezi kodu na ait sistemde kayıt olmalıdır");
				}

				IncomeExemptAcc iea = session.get(IncomeExemptAcc.class, entry.getIncExemptAccOid());
				iea.setRecordStatus(IncomeConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(iea);

				entry.setOpStat(IncomeConstants.OP_STAT_SO);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	public static SP processExemptRegistryApprove(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			IncomeExemptInvEntry entry = session.get(IncomeExemptInvEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				StringBuilder strIdef = new StringBuilder();
				strIdef.append("select idef.objid " +
						" from IncomeDef idef" +
						" where idef.objid = :gelirKoduOid ");
				Query<?> queryIdef = session.createQuery(strIdef.toString());
				queryIdef.setParameter("gelirKoduOid", entry.getIncomeDef().getObjid());
				List listIdef = queryIdef.list();
				Iterator iterIdef = listIdef.iterator();
				if (!iterIdef.hasNext()) {
					throw new KSPException(ErrorConstants.GE006_errorCode, "Gelir kodu daha önceden tanımlanmış olmalıdır.");
				}

				StringBuilder strBuf = new StringBuilder();
				strBuf.append("select inexinv " +
						" from IncomeDef idef, IncomeExemptInv inexinv " +
						" where inexinv.incCodeOid = idef.objid " +
						" and inexinv.registryNoOid = :sicilNo " +
						" and idef.objid = :gelirKodu");

				Query<?> query = session.createQuery(strBuf.toString());
				query.setParameter("sicilNo", entry.getRegistryNoOid());
				query.setParameter("gelirKodu", entry.getIncomeDef().getObjid());

				List resultList = query.list();

				if (resultList.size() == 0) {
					IncomeExemptInv inExInv = new IncomeExemptInv();
					inExInv.setRegistryNoOid(entry.getRegistryNoOid());
					inExInv.setIncCodeOid(entry.getIncomeDef().getObjid());
					if (null != entry.getCancelDate())
						inExInv.setCancelDate(entry.getCancelDate());
					inExInv.setEntryDate(entry.getEntryDate());
					EntityUtil.saveOrUpdateEntity(inExInv);
					session.flush();

					entry.setIncExemptInvOid(inExInv.getObjid());
					entry.setOpStat(IncomeConstants.OP_STAT_ON);
					entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					EntityUtil.saveOrUpdateEntity(entry);

					session.flush();
				}
				else {
					IncomeExemptInv inExInv = (IncomeExemptInv) resultList.get(0);
					entry.setIncExemptInvOid(inExInv.getObjid());
					entry.setOpStat(IncomeConstants.OP_STAT_ON);
					entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					EntityUtil.saveOrUpdateEntity(entry);
				}

				StringBuilder strBufHesap = new StringBuilder();
				strBufHesap.append(" select entry " +
						" from AccsInMbr aim, AccountIdentity aid, IncomeExemptAccEntry entry " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and entry.csdAccIdOid = aim.account.objid " +
						" and aid.investor.objid =:sicilNoOid " +
						" and entry.incomeDef.objid =:gelirKodu " +
						" and entry.opStat=:opStat ");

				Query<?> queryHesap = session.createQuery(strBufHesap.toString());
				queryHesap.setParameter("sicilNoOid", entry.getRegistryNoOid());
				queryHesap.setParameter("gelirKodu", entry.getIncomeDef().getObjid());
				queryHesap.setParameter("opStat", IncomeConstants.OP_STAT_GR);

				List resultListHes = queryHesap.list();

				IncomeExemptAccEntry accEntry = null;
				for (int i = 0; i < resultListHes.size(); i++) {
					accEntry = (IncomeExemptAccEntry) resultListHes.get(i);
					
					IncomeExemptAcc iea = new IncomeExemptAcc();
					iea.setCsdAccIdOid(accEntry.getCsdAccIdOid());
					iea.setIncCodeOid(accEntry.getIncomeDef().getObjid());
					
					EntityUtil.saveOrUpdateEntity(iea);

					accEntry.setIncExemptAccOid(iea.getObjid());
					accEntry.setOpStat(IncomeConstants.OP_STAT_ON);
					accEntry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					
					EntityUtil.saveOrUpdateEntity(accEntry);
					
					session.flush();
				}
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {
				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");
				StringBuilder strBuf = new StringBuilder();
				strBuf.append("select inexinv " +
						" from IncomeDef idef, IncomeExemptInv inexinv " +
						" where inexinv.incCodeOid = idef.objid " +
						" and inexinv.registryNoOid = :sicilNo " +
						" and idef.objid = :gelirKodu");

				Query<?> query = session.createQuery(strBuf.toString());
				query.setParameter("sicilNo", entry.getRegistryNoOid());
				query.setParameter("gelirKodu", entry.getIncomeDef().getObjid());

				List resultList = query.list();

				if (resultList.size() > 0) {
					IncomeExemptInv inExInv = (IncomeExemptInv) resultList.get(0);
					inExInv.setDeleteMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					inExInv.setRecordStatus(IncomeConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(inExInv);
					session.flush();
				}
				entry.setOpStat(IncomeConstants.OP_STAT_SO);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);

				session.flush();

				StringBuilder strBufHesap = new StringBuilder();
				strBufHesap.append(" select entry " +
						" from AccsInMbr aim, AccountIdentity aid, IncomeExemptAccEntry entry " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and entry.csdAccIdOid = aim.account.objid " +
						" and aid.investor.objid =:sicilNoOid " +
						" and entry.incomeDef.objid =:gelirKodu " +
						" and entry.opStat=:opStat ");

				Query<?> queryHesap = session.createQuery(strBufHesap.toString());
				queryHesap.setParameter("sicilNoOid", entry.getRegistryNoOid());
				queryHesap.setParameter("gelirKodu", entry.getIncomeDef().getObjid());
				queryHesap.setParameter("opStat", IncomeConstants.OP_STAT_SG);

				List resultListHes = queryHesap.list();

				IncomeExemptAccEntry accEntry = null;
				
				for (int i = 0; i < resultListHes.size(); i++) {
					accEntry = (IncomeExemptAccEntry) resultListHes.get(i);
					
					IncomeExemptAcc iea = session.get(IncomeExemptAcc.class, accEntry.getIncExemptAccOid());
					
					iea.setRecordStatus(IncomeConstants.STATUS_DELETED);
					
					EntityUtil.saveOrUpdateEntity(iea);

					accEntry.setOpStat(IncomeConstants.OP_STAT_SO);
					accEntry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					
					EntityUtil.saveOrUpdateEntity(accEntry);
					
					session.flush();
				}
			}
			
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	public static SP processExemptRegistryCancel(SP spIn) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			session = HibernateUtil.getSession();
			IncomeExemptInvEntry entry = session.get(IncomeExemptInvEntry.class, spIn.getAsString("OID"));
			String opStat = spIn.getAsString("OP_TYPE");
			if (opStat.equals(IncomeConstants.OP_STAT_GR)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_GR) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				entry.setOpStat(IncomeConstants.OP_STAT_IG);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();

				StringBuilder strBufHesap = new StringBuilder();
				strBufHesap.append(" select entry " +
						" from AccsInMbr aim, AccountIdentity aid, IncomeExemptAccEntry entry " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and entry.csdAccIdOid = aim.account.objid " +
						" and aid.investor.objid =:sicilNoOid " +
						" and entry.incomeDef.objid =:gelirKodu " +
						" and entry.opStat=:opStat ");

				Query<?> queryHesap = session.createQuery(strBufHesap.toString());
				queryHesap.setParameter("sicilNoOid", entry.getRegistryNoOid());
				queryHesap.setParameter("gelirKodu", entry.getIncomeDef().getObjid());
				queryHesap.setParameter("opStat", IncomeConstants.OP_STAT_GR);

				IncomeExemptAccEntry accEntry = null;
				List resultListHes = queryHesap.list();

				for (int i = 0; i < resultListHes.size(); i++) {
					accEntry = (IncomeExemptAccEntry) resultListHes.get(i);
					accEntry.setOpStat(IncomeConstants.OP_STAT_IG);
					accEntry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					
					EntityUtil.saveOrUpdateEntity(accEntry);
					
					session.flush();
				}
			}
			else if (opStat.equals(IncomeConstants.OP_STAT_SG)) {

				if (!(entry.getOpStat().equals(IncomeConstants.OP_STAT_SG) && entry.getApproveMsgIdOid() == null))
					throw new KSPException(ErrorConstants.GE071_errorCode, "GE71");

				entry.setOpStat(IncomeConstants.OP_STAT_SI);
				entry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
				EntityUtil.saveOrUpdateEntity(entry);
				session.flush();

				StringBuilder strBufHesap = new StringBuilder();
				strBufHesap.append(" select entry " +
						" from AccsInMbr aim, AccountIdentity aid, IncomeExemptAccEntry entry " +
						" where aid.account.objid = aim.account.objid " +
						" and aid.member = aim.memberByMbrIdOid " +
						" and entry.csdAccIdOid = aim.account.objid " +
						" and aid.investor.objid =:sicilNoOid " +
						" and entry.incomeDef.objid =:gelirKodu " +
						" and entry.opStat=:opStat ");

				Query<?> queryHesap = session.createQuery(strBufHesap.toString());
				queryHesap.setParameter("sicilNoOid", entry.getRegistryNoOid());
				queryHesap.setParameter("gelirKodu", entry.getIncomeDef().getObjid());
				queryHesap.setParameter("opStat", IncomeConstants.OP_STAT_SG);

				IncomeExemptAccEntry accEntry = null;
				List resultListHes = queryHesap.list();

				for (int i = 0; i < resultListHes.size(); i++) {
					accEntry = (IncomeExemptAccEntry) resultListHes.get(i);
					accEntry.setOpStat(IncomeConstants.OP_STAT_SI);
					accEntry.setApproveMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					
					EntityUtil.saveOrUpdateEntity(accEntry);
					
					session.flush();
				}
			}
			IncomeUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");

		}
		catch (KSPException kspe) {
			ExceptionHandler.throwException(kspe);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}