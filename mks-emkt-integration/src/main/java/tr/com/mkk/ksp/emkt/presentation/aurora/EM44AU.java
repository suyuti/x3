package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;
import tr.com.mkk.ksp.emkt.orm.EMKTMessageQuery;

public class EM44AU extends AuroraScreenUI {

	/**
	 * EMK44_EMKT_MESSAGE_QUERY
	 * 
	 * @param spin
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.EMK44_EMKT_MESSAGE_QUERY)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session;
		String message;
		EMKTMessageQuery eq;

		try {
			session = HibernateUtil.getSession();

			SP spIn = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			String processType = inBag.get("PROCESS_TYPE").toString();

			if (StringUtils.equals(processType, "SORGU")) {

				SP messageSP = createMessage(inBag, KSPConstants.EMKT, EmktConstants.PURPOSE_EMK44_EMKT_MESSAGE_QUERY);

				spIn.putAll(messageSP);
				spIn.setServiceName(MksServiceEnum.KAS_EMKT_GONDERILEN_KIYMET_ISLEMLERI_BILGI_SORGU);
				SP spout = ServiceExecuter.execute(spIn);
				String grupNo = EmktUtil.getNewSequence(EmktConstants.SEQ_EMKT_MESSAGE_QUERY);

				for (int i = 0; i < spout.getSize("GONDERILEN_KIYMET_ISLEM_BILGI_LIST"); i++) {
					eq = new EMKTMessageQuery();
					eq.setAlanKatilimci(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "ALAN_KATILIMCI_KODU"));
					eq.setAlanSube(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "ALAN_SUBE_KODU"));
					eq.setGerceklesmisMiktar(spout.get("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "GERCEKLESMIS_MIKTAR").toBigDecimal());
					eq.setGonderenSube(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "GONDEREN_SUBE_KODU"));
					eq.setGrupNumarasi(new BigDecimal(grupNo));
					eq.setIslemDurumu(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "ISLEM_DURUMU"));
					eq.setIslemTuru(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "ISLEM_TURU"));
					eq.setKiymetKodu(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "KIYMET_KODU"));
					eq.setMiktar(spout.get("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "MIKTAR").toBigDecimal());
					eq.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));
					eq.setSatisTuru(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "SATIS_TURU"));
					eq.setSorguNumarasi(spout.getAsString("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", i, "SORGU_NUMARASI"));
					eq.setTarih(new MKKDateTime().getDateTime());
					session.save(eq);
					session.flush();
				}

				message = "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n" + "Grup Numarası: " + grupNo + "\n";
				createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), message);
			}
			else {
				Query<EMKTMessageQuery> query = session.createQuery("select eq from EMKTMessageQuery eq where eq.grupNumarasi = :grupNumarasi ");
				query.setParameter("grupNumarasi", spIn.get("GRUP_NUMARASI").toBigDecimal());
				List<EMKTMessageQuery> list = query.list();

				for (int i = 0; i < list.size(); i++) {
					eq = list.get(i);
					outBag.put("LIST", i, "GRUP_NUMARASI", eq.getGrupNumarasi().toString());
					outBag.put("LIST", i, "TARIH", MKKDateTimeUtil.formatAsMKKDate(eq.getTarih()));
					outBag.put("LIST", i, "SORGU_NUMARASI", eq.getSorguNumarasi());
					outBag.put("LIST", i, "ISLEM_TURU", eq.getIslemTuru());
					outBag.put("LIST", i, "ISLEM_DURUMU", eq.getIslemDurumu());
					outBag.put("LIST", i, "SATIS_TURU", eq.getSatisTuru());
					outBag.put("LIST", i, "GODEREN_SUBE", eq.getGonderenSube());
					outBag.put("LIST", i, "ALAN_KATILIMCI", eq.getAlanKatilimci());
					outBag.put("LIST", i, "ALAN_SUBE", eq.getAlanSube());
					outBag.put("LIST", i, "KIYMET_KODU", eq.getKiymetKodu());
					outBag.put("LIST", i, "MIKTAR", eq.getMiktar().toString());
					outBag.put("LIST", i, "GERCEKLESMIS_MIKTAR", eq.getGerceklesmisMiktar().toString());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return outBag;
	}
}