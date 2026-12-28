package tr.com.mkk.ksp.ohsp;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ohsp.internal.OhspConstants;
import tr.com.mkk.ksp.ohsp.internal.OhspUtil;

/**
 * @author oatas
 *
 */
@Component(name = MksComponent.OHSP)
public class OD26 {
	/**
	 * <b>Servis adi: </b>SERVICE_PROCESS_OD26_BATCH <br>
	 * <b>Amac: </b>OPSP de brüt-net temettü bilgilerinin raporlanması <br>
	 * <b>Spec: </b>OD26
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=6520935
	 * 
	 * @param orderSP
	 * @return -
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SERVICE_PROCESS_OD26_BATCH)
	public void processOD26Batch(SP orderSP) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder buff = new StringBuilder();


			// OHSP_CONTRACTS tablosundaki tüm kayıtlar
			Query<?> query = session.createQuery(
					"select  distinct ohspContracts.lendAccountNoOid, ohspContracts.contractStateCode " +
							"from OhspContractMap as ohspContracts " +
							"where ohspContracts.contractStateCode =:open OR ohspContracts.contractStateCode =:partialClosed " +
							"order by ohspContracts.lendAccountNoOid");

			query.setParameter("open", OhspConstants.OHSP_CONTRACT_STATE_OPEN);
			query.setParameter("partialClosed", OhspConstants.OHSP_CONTRACT_STATE_PARTIAL_CLOSE);

			List ohspContractList = query.list();
			orderSP.put(KSPConstants.JOB_QUERY_SIZE, ohspContractList.size());

			SP spIn;
			SP spOut = new SP();
			boolean hasRecord = false;
			Set s = new HashSet();
			for (int i = 0; i < ohspContractList.size(); i++) {
				Object[] ohspContracts = (Object[]) ohspContractList.get(i);

				spIn = new SP();
				spOut = new SP();
				spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
				spIn.put("OID", ohspContracts[0].toString());
				spOut = ServiceExecuter.execute(spIn);

				String mbrId = spOut.getAsString("MEMBER_ID");
				String accNo = spOut.getAsString("ACC_NO");

				spIn = new SP();
				spOut = new SP();
				spIn.setServiceName(MksServiceEnum.SERVICE_HK56_GET_GROSS_DIVIDEND_BY_ACCOUNT);
				spIn.put("CSD_ACC_ID_OID", ohspContracts[0].toString());
				spOut = ServiceExecuter.execute(spIn);

				hasRecord = false;
				if (spOut.getSize("LIST") > 0) {
					if (!s.add(mbrId + accNo + "B")) {
						continue;
					}
					buff.append(mbrId + "," + accNo + "," + "B" + "\r\n");
					hasRecord = true;
				}

				if (ohspContracts[1].toString().equals(OhspConstants.OHSP_CONTRACT_STATE_OPEN) && !hasRecord) {
					if (!s.add(mbrId + accNo + "N")) {
						continue;
					}
					buff.append(mbrId + "," + accNo + "," + "N" + "\r\n");
				}

			}

			String fileName = "OPSPTMT" + new MKKDateTime(true).toDateString() + ".csv";
			String fileText = "" + buff.toString();

			FileUtil.writeTextToFile(fileName, fileText, null);
			FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_TAKASBANK_SITE_OHSP_OD26_PTH, fileName);

			buff.delete(0, buff.length());
			OhspUtil.makeNotification(orderSP, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			OhspUtil.call_NOTIFICATIONInNewTx(orderSP, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
	}

}