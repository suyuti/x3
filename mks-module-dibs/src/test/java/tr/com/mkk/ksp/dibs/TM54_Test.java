package tr.com.mkk.ksp.dibs;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;

public class TM54_Test {

	@Test
	public void testGetDetClassCodeBySecurityName() {
		assertEquals("HB-HAZINE BONOSU", TM54.getDetClassCodeBySecurityName("7B  "), DIBSConstants.DCC_HAZINE_BONOSU);
		assertEquals("DT-DEVLET TAHVILI", TM54.getDetClassCodeBySecurityName("4T "), DIBSConstants.DCC_DEVLET_TAHVILI);
		assertEquals("DT-DEVLET TAHVILI", TM54.getDetClassCodeBySecurityName("45T "), DIBSConstants.DCC_DEVLET_TAHVILI);
		assertEquals("DT-DEVLET TAHVILI", TM54.getDetClassCodeBySecurityName("451T "), DIBSConstants.DCC_DEVLET_TAHVILI);
		assertEquals("DT-DEVLET TAHVILI", TM54.getDetClassCodeBySecurityName("121T2  "), DIBSConstants.DCC_DEVLET_TAHVILI);
		assertEquals("ADT-ALTINA DAYALI TAHVIL", TM54.getDetClassCodeBySecurityName("121TA  "), DIBSConstants.DCC_ALTINA_DAYALI_TAHVIL);
		assertEquals("ADT-ALTINA DAYALI TAHVIL", TM54.getDetClassCodeBySecurityName("24TA2 "), DIBSConstants.DCC_ALTINA_DAYALI_TAHVIL);
		assertEquals("DHS-DOVIZLI HAZINE IBS-1", TM54.getDetClassCodeBySecurityName("12T232    "), DIBSConstants.DCC_DOVIZLI_HAZINE_IC_BORCLANMA_SENEDI);
		assertEquals("DHS-DOVIZLI HAZINE IBS-2", TM54.getDetClassCodeBySecurityName("12T201"), DIBSConstants.DCC_DOVIZLI_HAZINE_IC_BORCLANMA_SENEDI);
		assertEquals("KKT-HAZINE KIRA SERTIFIKASI", TM54.getDetClassCodeBySecurityName("2D"), DIBSConstants.DCC_HAZINE_KIRA_SERTIFIKASI_TRY);
		assertEquals("KKT-HAZINE KIRA SERTIFIKASI", TM54.getDetClassCodeBySecurityName("23D"), DIBSConstants.DCC_HAZINE_KIRA_SERTIFIKASI_TRY);
		assertEquals("KKT-HAZINE KIRA SERTIFIKASI", TM54.getDetClassCodeBySecurityName("241D"), DIBSConstants.DCC_HAZINE_KIRA_SERTIFIKASI_TRY);
		assertEquals("KKT-HAZINE KIRA SERTIFIKASI", TM54.getDetClassCodeBySecurityName("24D2"), DIBSConstants.DCC_HAZINE_KIRA_SERTIFIKASI_TRY);
		assertEquals("ADK-ALTINA DAYALI KIRA SERTIFIKA", TM54.getDetClassCodeBySecurityName("241DA2   "), DIBSConstants.DCC_ALTINA_DAYALI_KIRA_SERTIFIKASI);
		assertEquals("ADK-ALTINA DAYALI KIRA SERTIFIKA", TM54.getDetClassCodeBySecurityName("24DA2   "), DIBSConstants.DCC_ALTINA_DAYALI_KIRA_SERTIFIKASI);
		assertEquals("DHK-DOVIZLI HAZINE KIRA SERTIFIKASI-1", TM54.getDetClassCodeBySecurityName("12D232 "), DIBSConstants.DCC_DOVIZLI_HAZINE_KIRA_SERTIFIKASI);
		assertEquals("DHK-DOVIZLI HAZINE KIRA SERTIFIKASI-2", TM54.getDetClassCodeBySecurityName("12D201    "), DIBSConstants.DCC_DOVIZLI_HAZINE_KIRA_SERTIFIKASI);
	}

	@Test
	public void testGetCurrencyCodeBySecurityName() {
		assertEquals("XAU-ALTINA DAYALI TAHVIL", TM54.getCurrencyCodeBySecurityName("24TA2"), KSPConstants.CURR_CODE_XAU);
		assertEquals("XAU-ALTINA DAYALI KIRA SERTIFIKA", TM54.getCurrencyCodeBySecurityName("24DA2"), KSPConstants.CURR_CODE_XAU);
		assertEquals("XAU-ALTINA DAYALI KIRA SERTIFIKA", TM54.getCurrencyCodeBySecurityName("4T"), KSPConstants.CURR_CODE_TRL);
	}

	@Test
	public void testGetDibsTypeByCurrencyCode() {
		assertEquals("USD", TM54.getDibsTypeByCurrencyCode(KSPConstants.CURR_CODE_USD), DIBSConstants.DIBS_TYPE_USD);
		assertEquals("EUR", TM54.getDibsTypeByCurrencyCode(KSPConstants.CURR_CODE_EUR), DIBSConstants.DIBS_TYPE_EUR);
		assertEquals("TRL", TM54.getDibsTypeByCurrencyCode(KSPConstants.CURR_CODE_TRL), DIBSConstants.DIBS_TYPE_TL);
	}
}
