package tr.com.mkk.ksp.mevitas;

import java.math.BigDecimal;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.ksp.mevitas.orm.MevitasVeraReport;

/**
 * @author mcopur
 * 
 */
@Component(name = MksComponent.Mevitas)
public class MV32 {

	@MksService(serviceName = MksServiceEnum.SERVICE_MEVITAS_VERA_DEMAND_REPORTS)
	public SP process(SP inSp) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String raporTuru = inSp.getAsString("RAPOR_TURU");
		String kullanıcıKodu = inSp.getAsString("SENDER");
		try {
			session = HibernateUtil.getSession();

			// request id üretilmekte
			String requestId = Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST")).toString();
			spout.put("TALEP_ID", requestId);

			SP user = MevitasUtil.getDefinedUserByUserCode(kullanıcıKodu);
			SP tmpMbr = new SP();
			tmpMbr.put("USER_TYPE", user.getAsString("USER_TYPE"));
			tmpMbr.put("MSG_TYPE", KSPConstants.MEVITAS);
			tmpMbr.put("MSG_FUNCTION", MevitasConstants.MV32_EKLE_PURPOSE);
			tmpMbr.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			if (inSp.existsAndNotBlank("RAPOR_OTOMATIK") && inSp.getAsString("RAPOR_OTOMATIK").equals("E")) {
				tmpMbr.put("MBR_OID", inSp.getAsString("MBR_OID"));
			}

			tmpMbr.put("MEMBER_ID", inSp.getAsString("UYE_KODU"));
			SP mbrSp = MevitasUtil.validateMember(tmpMbr);
			String reportTitle = "";
			String reportId = "";

			if (raporTuru.equals("FON_IHRAC_RAPOR")) {
				reportTitle = "FON IHRACCI RAPORU";
				reportId = MevitasConstants.FON_IHRACCI_BAKIYE_RAPOR;
			}
			else if (raporTuru.equals("UYE_KIYMET_BAKIYE_RAPOR")) {
				reportTitle = "ÜYE BAZINDA KIYMET BAKİYE RAPORU";
				reportId = MevitasConstants.UYE_BAZINDA_KIYMET_BAKIYE_RAPOR;
			}
			else if (raporTuru.equals("UYE_HESAP_BAKIYE_RAPOR")) {
				reportTitle = "ÜYE BAZINDA HESAP BAKİYE RAPORU";
				reportId = MevitasConstants.UYE_BAZINDA_HESAP_BAKİYE_RAPOR;
			}
			else if (raporTuru.equals("YYF_RAPOR")) {
				reportTitle = "YABANCI YATIRIMCI RAPORU";
				reportId = MevitasConstants.YABANCI_YATIRIMCI_RAPORU;
			}
			else if (raporTuru.equals("YATIRIMCI_LISTE")) {
				reportTitle = "%5 VE ÜZERİ PAYI BULUNAN YATIRIMCILARIN LİSTESİ";
				reportId = MevitasConstants.YATIRIMCILARIN_LİSTESİ;
			}
			else if (raporTuru.equals("OSBA_SATIS_RAPOR")) {
				reportTitle = "ÖSBA SATIŞ SONUCU RAPORU";
				reportId = MevitasConstants.OSBA_SATIS_SONUCU_RAPORU;
			}
			else if (raporTuru.equals("BORSA_SATIS_RAPOR")) {
				reportTitle = "BORSA SATIŞ RAPORU";
				reportId = MevitasConstants.BORSA_SATIS_RAPORU;
			}
			else if (raporTuru.equals("UYE_ITFA_RAPOR")) {
				reportTitle = "ÜYE İTFA RAPORU";
				reportId = MevitasConstants.UYE_ITFA_RAPORU;
			}
			else if (raporTuru.equals("TEMETTU_DETAY_RAPOR")) {
				reportTitle = "TEMETTÜ DETAY RAPORU";
				reportId = MevitasConstants.TEMETTU_DETAY_RAPORU;
			}
			else if (raporTuru.equals("HALKA_ACIK_RAPOR")) {
				reportTitle = "HALKA ACIK PAYLAR RAPORU";
				reportId = MevitasConstants.HALKA_ACIK_PAYLAR_RAPORU;
			}
			else if (raporTuru.equals("UYRUK_YATIRIMCI_RAPOR")) {
				reportTitle = "UYRUK KIMLIK TIPI BAZINDA NOMINAL DEGER VE PORTFOY DEGERI RAPORU";
				reportId = MevitasConstants.UYRUK_YATIRIMCI_RAPOR;
			}
			else if (raporTuru.equals("IL_YATIRIMCI_RAPOR")) {
				reportTitle = "IL BAZINDA YATIRIMCI SAYISI RAPORU";
				reportId = MevitasConstants.IL_YATIRIMCI_RAPOR;
			}
			else if (raporTuru.equals("YD_YATIRIMCI_RAPOR")) {
				reportTitle = "YURT DIŞI YATIRIMCI SAYISI NOMINAL DEGER VE PORTFOY DEGERI RAPORU";
				reportId = MevitasConstants.YD_YATIRIMCI_RAPOR;
			}
			else if (raporTuru.equals("PORTFOY_YATIRIMCI_RAPOR")) {
				reportTitle = "PORTFOY DILIM BAZINDA YATIRIMCI SAYISI RAPORU";
				reportId = MevitasConstants.PORTFOY_YATIRIMCI_RAPOR;
			}

			MevitasReportRequest mrr = new MevitasReportRequest();
			mrr.setRequestId(new BigDecimal(requestId));
			mrr.setRequestTitle(reportTitle);
			mrr.setRequestContent(reportTitle);
			mrr.setSdrMbrIdOid(mbrSp.getAsString("MBR_OID"));
			mrr.setSdrUsercodeOid(user.getAsString("USER_OID"));
			mrr.setMemberFolder(MevitasUtil.getMemberFolderByMbrIdOid(mbrSp.getAsString("MBR_OID")));
			mrr.setPriority("1");
			mrr.setRequestType(MevitasConstants.VERA_REQUEST);
			
			if (inSp.existsAndNotBlank("RAPOR_OTOMATIK") && inSp.getAsString("RAPOR_OTOMATIK").equals("E")) 
				mrr.setRequestStat(MevitasConstants.STATUS_ONAY);
			else 
				mrr.setRequestStat(MevitasConstants.STATUS_GIRIS);
			

			mrr.setReqSentTime(new MKKDateTime().getDateTime());
			if (inSp.existsAndNotBlank("RAPOR_OTOMATIK") && inSp.getAsString("RAPOR_OTOMATIK").equals("E")) 
				mrr.setReqApprovalTime(new MKKDateTime().getDateTime());
			
			session.save(mrr);
			session.flush();

			MevitasVeraReport mvr = new MevitasVeraReport();
			mvr.setRequestIdOid(mrr.getObjid());
			mvr.setReportId(new BigDecimal(reportId));
			mvr.setReportName(reportTitle);
			mvr.setCriterias(HibernateUtil.stringToClob(new String(inSp.expose())));
			mvr.setRequestId(mrr.getRequestId());
			mvr.setReportDate((new MKKDateTime(true).toDateString()));

			if (inSp.existsAndNotBlank("RAPOR_OTOMATIK") && inSp.getAsString("RAPOR_OTOMATIK").equals("E")) 
				mvr.setOpStat(MevitasConstants.STATUS_ONAY);
			else 
				mvr.setOpStat(MevitasConstants.STATUS_GIRIS);
			
			session.save(mvr);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
}
