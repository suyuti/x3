package tr.com.mkk.ksp.mevitas.internal;

public enum MevitasReportDefinitionsEnum {
	
	FON_IHRAC_RAPOR         ( "Fon İhratçısı Bakiye Raporu",                                                        1 ),
	UYE_ITFA_RAPOR          ( "Üye İtfa Raporu",                                                                    0 ),
	BORSA_SATIS_RAPOR       ( "Borsa Satış Raporu",                                                                 1 ),
	HALKA_ACIK_RAPOR        ( "Halka Açık Paylar Raporu",                                                           0 ),
	OSBA_SATIS_RAPOR        ( "ÖSBA Satış Sonucu Raporu",                                                           1 ),
	TEMETTU_DETAY_RAPOR     ( "Temettü Detay Raporu",                                                               0 ),
	YYF_RAPOR               ( "Tapu Kanunu Çerçevesince Valiliklere Verilecek Yabancı Yatırımcı Raporu",            0 ),
	UYE_HESAP_BAKIYE_RAPOR  ( "Üye Bazında Kıymet Hesap Raporu",                                                    1 ),
	YATIRIMCI_LISTE         ( "%5 ve Üzeri Payı Bulunan Yatırımcıların Listesi",                                    0 ),
	UYE_KIYMET_BAKIYE_RAPOR ( "Üye Bazında Kıymet Bakiye Raporu",                                                   1 ),
	UYRUK_YATIRIMCI_RAPOR   ( "Uyruk Kimlik Tipi Bazında Yatırımcı Sayısı Nominal Değer ve Portföy Değeri Raporu",  1 ),
	IL_YATIRIMCI_RAPOR      ( "İl Bazında Yatırımcı Sayısı Raporu",                                                 1 ),
	YD_YATIRIMCI_RAPOR      ( "Yurt Dışı Yatırımcı Sayısı Nominal Değer ve Portföy Değeri Raporu",                  0 ),
	PORTFOY_YATIRIMCI_RAPOR ( "Portföy Dilim Bazında Yatırımcı Sayısı Raporu",                                      1 );

	private String reportName;
	private int issuerFlag;

	private MevitasReportDefinitionsEnum(String reportName, int issuerFlag) {
		this.reportName  = reportName;
		this.issuerFlag  = issuerFlag;
	}
	
	public String getReportName() {
		return reportName;
	}
	
	public int getIssuerFlag() {
		return issuerFlag;
	}
	
}