package tr.com.mkk.ksp.distress;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistInfoUpdateLog;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.DistressRemoveInformation;

@Component(name = MksComponent.Distress)
public class HC38 {

	// DISTRESS_HC38_UPDATE_INFOS
	@MksService(serviceName = MksServiceEnum.DISTRESS_HC38_UPDATE_INFOS)
	public SP updateInfos_HC38(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String processType = inSP.existsKey("PROCESS_TYPE") ? inSP.getAsString("PROCESS_TYPE") : "";
		String fileNo = inSP.existsKey("MKK_HC_DOSYA_NUMARASI") ? inSP.getAsString("MKK_HC_DOSYA_NUMARASI") : "";
		String execOffice = inSP.existsKey("MKK_HC_ICRA_DAIRESI") ? inSP.getAsString("MKK_HC_ICRA_DAIRESI") : "";
		String reason = inSP.existsKey("MKK_HC_KARAR") ? inSP.getAsString("MKK_HC_KARAR") : "";
		String description = inSP.existsKey("MKK_HC_ACIKLAMA") ? inSP.getAsString("MKK_HC_ACIKLAMA") : "";
		String distRmvFlag = inSP.existsKey("DIST_REMOVAL_FLAG") ? inSP.getAsString("DIST_REMOVAL_FLAG") : "";
		String creditAmount = inSP.existsKey("MKK_HC_ALACAK_MIKTARI") ? inSP.getAsString("MKK_HC_ALACAK_MIKTARI") : "";
		String relatedRef = inSP.existsKey("RELATED_REF_OID") ? inSP.getAsString("RELATED_REF_OID") : "";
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
			String senderOid = "";
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			temp.put("USER_CODE", inSP.getAsString("SENDER"));
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("USER_OID"))
				senderOid = temp.getAsString("USER_OID");

			if (processType.equals("DI")) {
				Query<?> query = session.createQuery("select dis from DistressInformation dis " +
						"where dis.objid = :objid ");
				query.setParameter("objid", relatedRef);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException(ErrorConstants.HC016_errorCode, "Haciz Info Kaydı tanımlı olmalıdır.");
				else {
					DistressInformation dis = (DistressInformation) it.next();
					String disCredit = dis.getCreditAmount() != null ? dis.getCreditAmount().toString() : "";
					String disRmvFlg = dis.getDistRemovalFlag() != null ? dis.getDistRemovalFlag() : "";
					String explntion = dis.getExplanation() != null ? dis.getExplanation() : "";
					if (dis.getFileNo().equals(fileNo) && dis.getExecutiveOffice().equals(execOffice) &&
							dis.getReason().equals(reason) && explntion.equals(description) &&
							disRmvFlg.equals(distRmvFlag) && new BigDecimal(disCredit).compareTo(new BigDecimal(creditAmount)) == 0)
						throw new KSPException(ErrorConstants.HC017_errorCode, "Güncelleme işlemi için en az bir alan değiştirilmelidir.");

					DistInfoUpdateLog diul = new DistInfoUpdateLog();
					diul.setOpType(DistressConstants.OP_TYPE_G);
					diul.setRelatedRefOid(dis.getObjid());

					if (!dis.getFileNo().equals(fileNo)) {
						dis.setFileNo(fileNo);
						diul.setFileNo(fileNo);
					}
					if (!dis.getExecutiveOffice().equals(execOffice)) {
						dis.setExecutiveOffice(execOffice);
						diul.setExecutiveOffice(execOffice);
					}
					if (!dis.getReason().equals(reason)) {
						dis.setReason(reason);
						diul.setReason(reason);
					}
					if (!explntion.equals(description)) {
						dis.setExplanation(description);
						diul.setExplanation(description);
					}
					if (!disRmvFlg.equals(distRmvFlag)) {
						dis.setDistRemovalFlag(distRmvFlag);
						diul.setDistRemovalFlag(distRmvFlag);
					}
					if (new BigDecimal(disCredit).compareTo(new BigDecimal(creditAmount)) != 0) {
						dis.setCreditAmount(new BigDecimal(creditAmount));
						diul.setCreditAmount(new BigDecimal(creditAmount));
					}

					diul.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					diul.setSdrMbrUserOid(senderOid);
					diul.setRecDate(new MKKDateTime().getDateTime());
					diul.setRecordStatus(KSPConstants.STATUS_ACTIVE);

					session.update(dis);
					session.save(diul);
					session.flush();
				}
			}
			else if (processType.equals("DRI")) {
				Query<?> query = session.createQuery("select dis from DistressRemoveInformation dis " +
						"where dis.objid = :objid ");
				query.setParameter("objid", relatedRef);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException(ErrorConstants.HC018_errorCode, "Haciz Kaldırma Info Kaydı tanımlı olmalıdır.");
				else {
					DistressRemoveInformation dis = (DistressRemoveInformation) it.next();
					String disRmvFlg = dis.getDistRemovalFlag() != null ? dis.getDistRemovalFlag() : "";
					String explntion = dis.getExplanation() != null ? dis.getExplanation() : "";
					if (dis.getFileNo().equals(fileNo) && dis.getExecutiveOffice().equals(execOffice) &&
							dis.getReason().equals(reason) && explntion.equals(description) &&
							disRmvFlg.equals(distRmvFlag))
						throw new KSPException(ErrorConstants.HC017_errorCode, "Güncelleme işlemi için en az bir alan değiştirilmelidir.");

					DistInfoUpdateLog diul = new DistInfoUpdateLog();
					diul.setOpType(DistressConstants.OP_TYPE_C);
					diul.setRelatedRefOid(dis.getObjid());

					if (!dis.getFileNo().equals(fileNo)) {
						dis.setFileNo(fileNo);
						diul.setFileNo(fileNo);
					}
					if (!dis.getExecutiveOffice().equals(execOffice)) {
						dis.setExecutiveOffice(execOffice);
						diul.setExecutiveOffice(execOffice);
					}
					if (!dis.getReason().equals(reason)) {
						dis.setReason(reason);
						diul.setReason(reason);
					}
					if (!explntion.equals(description)) {
						dis.setExplanation(description);
						diul.setExplanation(description);
					}
					if (!disRmvFlg.equals(distRmvFlag)) {
						dis.setDistRemovalFlag(distRmvFlag);
						diul.setDistRemovalFlag(distRmvFlag);
					}

					diul.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
					diul.setSdrMbrUserOid(senderOid);
					diul.setRecDate(new MKKDateTime().getDateTime());
					diul.setRecordStatus(KSPConstants.STATUS_ACTIVE);

					session.update(dis);
					session.save(diul);
					session.flush();
				}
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