/*
 * Created on 11.Şub.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Temp tablolarda bekleyen ve durumu mernis sorulacak olan kayıtlar için mernis
 * tablosuna "tckimlik no,adı, soyadı, doğum tarihi + diğer nümerik sahalara
 * '1'; nümerik olmayan sahalara 'test' bilgisi" yazan minik bir script
 * yazabilirsen menüye tanımlayıp KSM'nin geçici kullanımına açabiliriz.
 */
public class MernisTmp {

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_MERNIS_TMP_AKTAR, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_MERNIS_TMP_AKTAR)
 public static CSBag mernisAktar(CSBag inBag) throws CSException {
		try {
			List list = getTempInvestors();
			for (int i = 0; i < list.size(); i++) {
				insertTempInvestorToMernis((TempInvestor) list.get(i));
			}
		}
		catch (Exception he) {
			ExceptionHandler.throwCSException(he);
		}
		finally {

		}
		return new CSBag();
	}

	private static List getTempInvestors() throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ti from TempInvestor ti" +
					" where " +
					"ti.invStat = :invStat");
			query.setParameter("invStat", KSPConstants.MERNIS_SORULACAK);
			List list = query.list();
			if (list.size() > 0) {
				return list;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return null;
	}

	private static void insertTempInvestorToMernis(TempInvestor ti) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			boolean bExists = false;
			Mernis mernis = null;

			mernis = MernisUtil.getMernis(ti.getMernis());

			if (mernis == null)
				mernis = new Mernis();
			else
				bExists = true;
			mernis.setBirthDate(ti.getBirthDate());
			mernis.setBirthPlace("test");
			mernis.setBloodType("test");
			mernis.setFamilyRowNo("1");
			mernis.setFatherName("test");
			mernis.setFirstName(ti.getFirstName());
			mernis.setGender(ti.getGender());
			mernis.setIdSerial("1");
			mernis.setIdSerialNo("1");
			mernis.setLastName(ti.getLastName());
			mernis.setMernis(ti.getMernis());
			mernis.setMotherName("test");
			mernis.setNufKayitIl(1);
			mernis.setNufKayitIlce("test");
			mernis.setNufKayitMahKoy("1");
			mernis.setVolumeNo("1");
			if (bExists) {
				session.update(mernis);
			}
			else
				session.save(mernis);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}
