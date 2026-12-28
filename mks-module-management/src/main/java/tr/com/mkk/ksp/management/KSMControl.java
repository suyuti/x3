package tr.com.mkk.ksp.management;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Management)
public class KSMControl {

	@MksService(serviceName = MksServiceEnum.SERVICE_MANAGEMENT_KSM_CONTROL)
	public SP ksmControl(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		SP privilage = new SP();
		privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		privilage.put("USER_CODE", spin.getAsString("SENDER"));
		privilage.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
		privilage.put("MSG_TYPE", spin.getAsString("TYPE"));
		privilage.put("MSG_PURPOSE", spin.getAsString("PURPOSE"));
		privilage = ServiceExecuter.executeInNewTx(privilage);
		if (privilage.isEmpty()) {
			throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti giriş yetkisi olmalıdır.");
		}

		String servType = "", date = "";
		try {
			session = HibernateUtil.getSession();

			servType = spin.getAsString("SERV_TYPE");
			date = spin.getAsString("DATE");

			if (servType.equals("YFAA44")) {
				String count = "";
				Query<?> query = session.createQuery(
						"select count(mbl.objid) from MfundBsList mbl " +
								"where mbl.valorDate = to_date(:date,'yyyymmdd') " +
								"and mbl.opStat = 'KO' " +
								"and mbl.bsFlag = 'B'");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFAT44")) {
				String count = "";
				Query<?> query = session.createQuery(
						"select sum(mbl.Amount) from MfundBsList mbl " +
								"where mbl.valorDate = to_date(:date,'yyyymmdd') " +
								"and mbl.opStat = 'KO' " +
								"and mbl.bsFlag = 'B'");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFSA44")) {
				String count = "";
				Query<?> query = session.createQuery(
						"select count(mbl.objid) from MfundBsList mbl " +
								"where mbl.valorDate = to_date(:date,'yyyymmdd') " +
								"and mbl.opStat = 'KO' " +
								"and mbl.bsFlag = 'S'");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFST44")) {
				String count = "";
				Query<?> query = session.createQuery(
						"select sum(mbl.Amount) from MfundBsList mbl " +
								"where mbl.valorDate = to_date(:date,'yyyymmdd') " +
								"and mbl.opStat = 'KO' " +
								"and mbl.bsFlag = 'S'");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFAA85")) {
				String count = "";
				Query<?> query = session.createQuery("select count(trns.objid) " +
						"from Transaction trns, InstructionCode ic " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'YFALS' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFAT85")) {
				String count = "";
				Query<?> query = session.createQuery("select sum(trns.amount) " +
						"from Transaction trns, InstructionCode ic " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'YFALS' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFSA85")) {
				String count = "";
				Query<?> query = session.createQuery("select count(trns.objid) " +
						"from Transaction trns , InstructionCode ic " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'YFSAT' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("YFST85")) {
				String count = "";
				Query<?> query = session.createQuery("select sum(trns.amount) " +
						"from Transaction trns, InstructionCode ic " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'YFSAT' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("RTAKT")) {
				String count = "";
				Query<?> query = session.createQuery("select count(trns.objid) " +
						"from Transaction trns, Mic mcs, Isin isns, " +
						"InstructionCode ic, IsinsMic im " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.isinsMicOid = im.objid " +
						"and im.isin.objid = isns.objid " +
						"and im.mic.objid = mcs.objid " +
						"and isns.detClassCode LIKE 'F%' " +
						"and mcs.mic = 'XXXX' " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'RTAKT' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("RTCIK")) {
				String count = "";
				Query<?> query = session.createQuery("select count(trns.objid) " +
						"from Transaction trns, Mic mcs, Isin isns, " +
						"InstructionCode ic, IsinsMic im " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.isinsMicOid = im.objid " +
						"and im.isin.objid = isns.objid " +
						"and im.mic.objid = mcs.objid " +
						"and isns.detClassCode LIKE 'F%' " +
						"and mcs.mic = 'XXXX' " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'RTCIK' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
			else if (servType.equals("KTTRN")) {
				String count = "";
				Query<?> query = session.createQuery("select count(trns.objid) " +
						"from Transaction trns, Mic mcs, Isin isns, " +
						"InstructionCode ic, IsinsMic im " +
						"where trns.instCodeOid = ic.objid " +
						"and trns.isinsMicOid = im.objid " +
						"and im.isin.objid = isns.objid " +
						"and im.mic.objid = mcs.objid " +
						"and isns.detClassCode LIKE 'F%' " +
						"and mcs.mic = 'XXXX' " +
						"and trns.transactionDate = to_date(:date,'yyyymmdd') " +
						"and ic.instCode = 'KTTRN' ");
				query.setParameter("date", date);
				List list = query.list();
				if (list.size() > 0) {
					if (list.get(0) != null)
						count = list.get(0).toString();
					else
						count = "0";
					spout.put("COUNT", count);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}
}