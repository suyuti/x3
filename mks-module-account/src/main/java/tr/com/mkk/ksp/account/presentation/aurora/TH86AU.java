/*
 * Created on 15.Eyl.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Iterator;
import java.util.List;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.TH86;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author abaser Creation Date: 15.Eyl.2005 / 17:21:37
 */
public class TH86AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.SERVICE_ACCOUNT_INVESTOR_PASSWORD_UPDATE)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spin = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_SICIL_SIFRE_GONDERI_LISTE_GUNCELLEME);

			boolean selected = false;

			if (inBag.get("OP_STAT").toString().trim().equals("UPDATE")) {
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					boolean sec = inBag.get("TABLE", i, 0).toBoolean();

					if (sec) {
						// ekrana secilmedi ise hata dönmek içindir.
						selected = true;

						spin.put("OBJID", inBag.get("TABLE", i, 14).toString());
						spin.put("INV_REG_NO", inBag.get("INV_REG_NO").toString());
						spin.put("REQ_DATE", inBag.get("TABLE", i, 1).toString());
						spin.put("PRINT_STAT", inBag.get("TABLE", i, 2).toString());
						spin.put("SEND_STAT", inBag.get("TABLE", i, 4).toString());
						spin.put("ARRIVAL_STAT", inBag.get("TABLE", i, 6).toString());
						spin.put("PRINT_DATE", inBag.get("TABLE", i, 3).toString());
						spin.put("SEND_DATE", inBag.get("TABLE", i, 5).toString());
						spin.put("ARRIVAL_DATE", inBag.get("TABLE", i, 7).toString());
						spin.put("COMM_STAT", inBag.get("TABLE", i, 8).toString());
						spin.put("COMM_DATE", inBag.get("TABLE", i, 9).toString());
						spin.put("POSTAL_BARCODE", inBag.get("TABLE", i, 10).toString());
						spin.put("MBR_CODE", inBag.get("TABLE", i, 11).toString());
						spin.put("CLASS_CODE", inBag.get("TABLE", i, 13).toString());
						spin.put("USER_CODE", inBag.get("TABLE", i, 12).toString());

						TH86.save(spin);
					}
				}

				if (!selected)
					ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

				String msg = " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";
				createScreenMessage(outBag, msg);
			}
			else if (inBag.get("OP_STAT").toString().trim().equals("DETAIL")) {
				List list = TH86.getInvRegPasswdReq(inBag.get("INV_REG_NO").toString());

				int count = 0;
				for (Iterator iter = list.iterator(); iter.hasNext();) {
					InvRegPasswdReq invRegPasswdReq = (InvRegPasswdReq) iter.next();

					outBag.put("TABLE", count, "OBJID", invRegPasswdReq.getObjid());
					outBag.put("TABLE", count, "REQ_DATE", invRegPasswdReq.getReqDate());
					outBag.put("TABLE", count, "PRINT_STAT", invRegPasswdReq.getPassPrintStat());
					outBag.put("TABLE", count, "SEND_STAT", invRegPasswdReq.getPassSendStat());
					outBag.put("TABLE", count, "ARRIVAL_STAT", invRegPasswdReq.getPassArrivalStat());
					outBag.put("TABLE", count, "PRINT_DATE", invRegPasswdReq.getPassPrintDate());
					outBag.put("TABLE", count, "SEND_DATE", invRegPasswdReq.getPassSendDate());
					outBag.put("TABLE", count, "ARRIVAL_DATE", invRegPasswdReq.getPassArrivalDate());
					outBag.put("TABLE", count, "COMM_STAT", invRegPasswdReq.getCommCollectStat());
					outBag.put("TABLE", count, "COMM_DATE", invRegPasswdReq.getCommCollectDate());
					outBag.put("TABLE", count, "POSTAL_BARCODE", invRegPasswdReq.getPostalBarcode());

					outBag.put("TABLE", count, "MBR_CODE", invRegPasswdReq.getMbrIdOid().getMbrId());
					outBag.put("TABLE", count, "CLASS_CODE", invRegPasswdReq.getClassCode());

					SP userSP = new SP();
					userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					userSP.put("USER_OID", invRegPasswdReq.getMbrUsercodeOid());
					userSP = ServiceExecuter.execute(userSP);

					outBag.put("TABLE", count, "USER_CODE", userSP.getAsString("USERCODE"));

					outBag.put("TABLE", count, "PORTFOLIO_VALUE",
							invRegPasswdReq.getPortfolioValue() == null ? "" : invRegPasswdReq.getPortfolioValue().toString());
					outBag.put("TABLE", count, "PWD_STAT", invRegPasswdReq.getPwdStat());

					if (invRegPasswdReq.getCsdAccIdOid() != null) {
						SP accountSP = new SP();
						accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						accountSP.put("OID", invRegPasswdReq.getCsdAccIdOid());
						accountSP = ServiceExecuter.execute(accountSP);
						outBag.put("TABLE", count, "ACC_NO", accountSP.getAsString("ACC_NO"));

					}
					else
						outBag.put("TABLE", count, "ACC_NO", "");

					count++;
				}
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}