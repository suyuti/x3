package tr.com.mkk.ksp.fop;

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
import tr.com.mkk.ksp.fop.internal.FopUtil;

@Component(name = MksComponent.Fop)
public class KTE10CSV {

	/**
	 * KTE10_FOP_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.KTE10_FOP_CSV)
	public SP newFopCsvOrder(SP spin) throws KSPException {
		SP spOut = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String islemTipi = "", takasTarihi = "", ekTanim = "", isin = "", adet = "", gonderenUye = "", gonderenHesap = "", gonderenAltHesap = "",
					yatirimciRef = "", alanUye = "",
					alanHesap = "", alanAltHesap = "", oncelik = "", islemRef = "", alsatTarih = "", alisTarihi = "", vergiNo = "", alisMaliyeti = "",
					transferNedeni = "", vergiOrani = "",
					parcali = "";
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
				takasTarihi = csv.get(3);
				alsatTarih = csv.get(4);
				gonderenUye = csv.get(5);
				gonderenHesap = csv.get(6);
				gonderenAltHesap = csv.get(7);
				yatirimciRef = csv.get(8);
				alanUye = csv.get(9);
				alanHesap = csv.get(10);
				alanAltHesap = csv.get(11);
				isin = csv.get(12);
				ekTanim = csv.get(13);
				adet = csv.get(14);
				transferNedeni = csv.get(15);
				parcali = csv.get(16);
				oncelik = csv.get(17);
				vergiNo = csv.get(18);
				alisTarihi = csv.get(19);
				alisMaliyeti = csv.get(20);
				vergiOrani = csv.get(21);

				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("FROM_CSV", true);
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);
				if (StringUtils.equals(KSPConstants.ISLEM_TIPI_ALIM, islemTipi))
					orderSP.put("GONDERIM_ALIM", KSPConstants.FOP_MSG_TYPE_BUYER);
				else if (StringUtils.equals(KSPConstants.ISLEM_TIPI_GONDERIM, islemTipi))
					orderSP.put("GONDERIM_ALIM", KSPConstants.FOP_MSG_TYPE_SELLER);
				orderSP.put("TAKAS_TARIHI", takasTarihi);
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
				orderSP.put("ISLEM_TARIHI", alsatTarih);
				orderSP.put("ALIS_TARIHI", alisTarihi);
				orderSP.put("VERGI_NO", vergiNo);
				orderSP.put("ALIS_MALIYETI", alisMaliyeti);
				orderSP.put("TRANSFER_NEDENI", transferNedeni);
				orderSP.put("VERGI_ORANI", vergiOrani);
				orderSP.put("PARCALI", parcali);
				orderSP.put("MSG_CHANNEL", BaseConstants.CHANNEL_SCREEN);
				orderSP.put("FOP_MSG_CHANNEL", KSPConstants.FOP_MSG_CHANNEL_SCREEN);
				orderSP.put("INTEXT_FLAG", KSPConstants.FOP_INTERNAL_FLAG);
				orderSP.setServiceName(MksServiceEnum.FOP_NEW_TRANS);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);
				orderSP.clear();
			}
		}
		catch (Exception e) {
			FopUtil.call_NOTIFICATION(spin,
						spin.existsAndNotBlank("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "0",
					new KSPException(e).getMessage(),
					new KSPException(e).getMessage());
		}
		finally {
			if (csv != null)
				csv.close();
		}
		return spOut;
	}

}