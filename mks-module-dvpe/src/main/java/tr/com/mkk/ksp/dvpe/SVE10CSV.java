package tr.com.mkk.ksp.dvpe;

import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.dvpe.internal.DVPEUtil;

@Component(name = MksComponent.DVPE)
public class SVE10CSV {

	/**
	 * PROCESS_SVE10_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PROCESS_SVE10_CSV)
	public SP newSVECsv(SP spin) throws KSPException {
		SP spOut = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String islemTipi = "", islemRef = "", valorTarihi = "", ekTanim = "", isin = "", adet = "", gonderenUye = "", gonderenHesap = "",
					gonderenAltHesap = "", yatirimciRef = "", alanUye = "",
					alanHesap = "", alanAltHesap = "", oncelik = "", alisTarihi = "", vergiNo = "", alisMaliyeti = "", tutar = "", vergiOrani = "",
					paraBirimi = "", kusuratKabul = "", aciklama = "", emktUye = "", emktHesap = "", emktSube = "", emktDepo = "";
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();
			HashMap islemRefMap = new HashMap();

			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				String orderIdx = csv.get(0);
				islemRef = csv.get(2);

				if (islemRefMap.containsKey(islemRef)) {
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), orderIdx, csvRow,
							new KSPException(ErrorConstants.KTE03_errorCode));
					continue;
				}
				else
					islemRefMap.put(islemRef, "");

				islemTipi = csv.get(1);
				islemRef = csv.get(2);
				valorTarihi = csv.get(3);
				gonderenUye = csv.get(4);
				gonderenHesap = csv.get(5);
				gonderenAltHesap = csv.get(6);
				yatirimciRef = csv.get(7);
				alanUye = csv.get(8);
				alanHesap = csv.get(9);
				alanAltHesap = csv.get(10);
				isin = csv.get(11);
				ekTanim = csv.get(12);
				adet = csv.get(13);
				tutar = csv.get(14);
				paraBirimi = csv.get(15);
				kusuratKabul = csv.get(16);
				oncelik = csv.get(17);
				vergiNo = csv.get(18);
				alisTarihi = csv.get(19);
				alisMaliyeti = csv.get(20);
				vergiOrani = csv.get(21);
				aciklama = csv.get(22);
				emktUye = csv.get(23);
				emktHesap = csv.get(24);
				emktSube = csv.get(25);
				emktDepo = csv.get(26);

				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("FROM_CSV", true);
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);
				if (StringUtils.equals(KSPConstants.ISLEM_TIPI_ALIM, islemTipi))
					orderSP.put("GONDERIM_ALIM", KSPConstants.FOP_MSG_TYPE_BUYER);
				else if (StringUtils.equals(KSPConstants.ISLEM_TIPI_GONDERIM, islemTipi))
					orderSP.put("GONDERIM_ALIM", KSPConstants.FOP_MSG_TYPE_SELLER);
				orderSP.put("VALOR_TARIHI", valorTarihi);
				orderSP.put("EK_TANIM", ekTanim);
				orderSP.put("ISIN", isin);
				orderSP.put("ADET", adet);
				orderSP.put("GONDEREN_UYE", gonderenUye);
				orderSP.put("GONDEREN_HESAP", gonderenHesap);
				orderSP.put("GONDEREN_ALT_HESAP", gonderenAltHesap);
				orderSP.put("YATIRIMCI_REF", yatirimciRef);
				orderSP.put("ALAN_UYE", alanUye);
				orderSP.put("ALAN_HESAP", alanHesap);
				orderSP.put("ALAN_ALT_HESAP", alanAltHesap);
				orderSP.put("ONCELIK", oncelik);
				if (StringUtils.equals(KSPConstants.ISLEM_TIPI_GONDERIM, islemTipi)) {
					if (StringUtils.isBlank(oncelik))
						orderSP.put("ONCELIK", KSPConstants.TALIMAT_ONCELIK_BES);
				}
				orderSP.put("ISLEM_REF", islemRef);
				orderSP.put("ALIS_TARIHI", alisTarihi);
				orderSP.put("VERGI_NO", vergiNo);
				orderSP.put("ALIS_MALIYETI", alisMaliyeti);
				orderSP.put("VERGI_ORANI", vergiOrani);
				orderSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_SCREEN);
				orderSP.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
				orderSP.put("TUTAR", tutar);
				orderSP.put("PARA_BIRIMI", paraBirimi);
				orderSP.put("KUSURAT_KABUL", kusuratKabul);
				orderSP.put("ACIKLAMA", aciklama);
				orderSP.put("EMKT_UYE", emktUye);
				orderSP.put("EMKT_HESAP", emktHesap);
				orderSP.put("EMKT_SUBE", emktSube);
				orderSP.put("EMKT_DEPO", emktDepo);
				orderSP.setServiceName(MksServiceEnum.SVE10_NEW_ENTRY);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
				orderSP.clear();
			}
		}
		catch (Exception e) {
			if (e instanceof KSPException)
				DVPEUtil.call_NOTIFICATION(spin,
						spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0",
						((KSPException) e).getCode(),
						e.getMessage());
			else
				DVPEUtil.call_NOTIFICATION(spin,
						spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0",
						e.getMessage(),
						e.getMessage());
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spOut;
	}
}