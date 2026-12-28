package tr.com.mkk.mks.rest.api.util;

public enum ApiType {
	
	/******************************************* Dummy *****************************************************************************************************************/
	
	DUMMY_API									("DummyApi",										"",	"", 									    "Dummy Example"															),
	
	/******************************************* YT ********************************************************************************************************************/
	
	AUTH_API									("AuthApi",											"YT", "ONLINE_AUTHENTICATE_USER", 				"Rest Token için Kullanıcı Doğrulaması"									),

	/******************************************* YF *********************************************************************************************************************/
	
	MUTUALFUND_TRADE_API						("MutualFundTradeApi",								"YF", "YF48WS_PROCESS_MESSAGE", 				"YF (Yatırım Fonu ) A/S Giriş"											),
	BULK_ASYNC_SERVICE_API						("BulkAsyncServiceApi",								"YT", "OI_CSV_QUERY", 							"YF (Yatırım Fonu) Sonuç Sorgulama"										),
	GET_MFUND_TRADE_DETAILS_API					("GetMfundTradeDetailsApi",							"YF", "OI_GET_MFUND_TRADE_DETAILS", 			"Yatırım Fonu İhraççı AK Onayı Yapılmış Kayıtları Listeleme"			),
	APPROVE_MFUND_TRADE_API						("ApproveMfundTradeApi",							"YF", "OI_APPROVE_MFUND_TRADE", 				"Yatırım Fonu Alım Satım İhraççı Kabul Giriş"							),
	REFUSE_MFUND_TRADE_API						("RefuseMfundTradeApi",								"YF", "OI_REFUSE_MFUND_TRADE", 					"Yatırım Fonu Alım Satım İhraççı Red Servisi"							),

	/******************************************* TEST *********************************************************************************************************************/
	
	GET_BALANCES_API							("GetBalanceServiceApi",							"OR", "OI_TEST_GET_BALANCES", 					"Test amaçlı bakiye sorgulama"											),
	CREATE_BALANCE_API							("CreateBalanceServiceApi",							"OR", "OI_TEST_CREATE_BALANCE",  	        	"Test amaçlı bakiye oluşturma"											),

	
	/******************************************* KT *********************************************************************************************************************/
	
	SECURITY_TRANSFER_API						("SecurityTransferApi",								"KT", "NEW_TRANS", 	                        	"Kıymet Transfer İşlemi"									    		),
	APP_OR_REF_SECURITY_TRANSFER_API			("AppOrRefSecurityTransferApi",						"KT", "OI_APP_OR_REF_SEC_TRANS", 	            "Karşı Üye Kıymet Transferi Onay"							    		),
	SECURITY_TRANSFER_STATUSES_API						("SecurityTransferStatusesApi",								"KT", "OI_GET_SEC_TRANS_STATUS", 	                        	"Kıymet Transfer İşlemi Durum Sorgulama"									    		),
	
	SECURITY_TRANSFER_DETAIL_API						("SecurityTransferDetailApi",								"KT", "OI_GET_SEC_TRANS_DETAILS", 	                        	"Kıymet Transfer İşlemi Detay Durum Sorgulama"									    		),

	/******************************************* ASYNC *********************************************************************************************************************/

	INST_ASYNC_SERVICE_RESULT_API				("InstAsyncServiceResultApi",						"OE", "QUERY_ASYNC_RESPONSE_INSTRUCTION", 		"Talimat Asenkron Cevap Sorgulama"		 				),	
	INST_NEXT_ASYNC_SERVICE_RESULT_API			("InstNextAsyncServiceResultApi",					"OE", "QUERY_ASYNC_RESPONSE_INSTRUCTION", 		"Sıradaki Mesajı Sorgulama "		 					),
	INST_PENDING_ASYNC_SERVICE_RESULT_CNT_API	("InstPendingAsyncServiceResultCntApi",				"OE", "QUERY_ASYNC_RESPONSE_INSTRUCTION", 		"Asenkron Bekleyen Mesaj Sayısı Sorgulama"		 		),
	INST_MAX_ASYNC_SERVICE_ORDER_ID_API			("InstMaxAsyncServiceOrderIdApi",					"OE", "QUERY_ASYNC_RESPONSE_INSTRUCTION", 		"senkron Maksimum Sıra Numarası Sorgulama"		 		),
	
	ELUS_ASYNC_SERVICE_RESULT_API				("ElusAsyncServiceResultApi",						"OE", "QUERY_ASYNC_RESPONSE_ELUS", 		        "ELUS Asenkron Mesaj Sorgulama"		 					),	
	ELUS_NEXT_ASYNC_SERVICE_RESULT_API			("ElusNextAsyncServiceResultApi",					"OE", "QUERY_ASYNC_RESPONSE_ELUS", 		        "ELUS Asenkron Sıradaki Mesajı Sorgulama "		 		),
	ELUS_PENDING_ASYNC_SERVICE_RESULT_CNT_API	("ElusPendingAsyncServiceResultCntApi",				"OE", "QUERY_ASYNC_RESPONSE_ELUS", 		        "ELUS Asenkron Bekleyen Mesaj Sayısı Sorgulama"		 	),
	ELUS_MAX_ASYNC_SERVICE_ORDER_ID_API			("ElusMaxAsyncServiceOrderIdApi",					"OE", "QUERY_ASYNC_RESPONSE_ELUS", 		        "ELUS Asenkron Maksimum Sıra Numarası Sorgulama"		),
	
	ACCOUNT_ASYNC_SERVICE_RESULT_API			  ("AccountAsyncServiceResultApi",					"OE", "QUERY_ASYNC_RESPONSE_ACCOUNT", 		    "ACCOUNT Asenkron Mesaj Sorgulama"		 				),	
	ACCOUNT_NEXT_ASYNC_SERVICE_RESULT_API		  ("AccountNextAsyncServiceResultApi",				"OE", "QUERY_ASYNC_RESPONSE_ACCOUNT", 		    "ACCOUNT Asenkron Sıradaki Mesajı Sorgulama "		 	),
	ACCOUNT_PENDING_ASYNC_SERVICE_RESULT_CNT_API  ("AccountPendingAsyncServiceResultCntApi",		"OE", "QUERY_ASYNC_RESPONSE_ACCOUNT", 		    "ACCOUNT Asenkron Bekleyen Mesaj Sayısı Sorgulama"		),
	ACCOUNT_MAX_ASYNC_SERVICE_ORDER_ID_API		  ("AccountMaxAsyncServiceOrderIdApi",				"OE", "QUERY_ASYNC_RESPONSE_ACCOUNT", 		    "ACCOUNT Asenkron Maksimum Sıra Numarası Sorgulama"		),
	
	OTH_ASYNC_SERVICE_RESULT_API					("OthAsyncServiceResultApi",					"OE", "QUERY_ASYNC_RESPONSE_OTHER",				"DİĞER İŞLEMLER Asenkron Mesaj Sorgulama"),
	OTH_NEXT_ASYNC_SERVICE_RESULT_API				("OthNextAsyncServiceResultApi",				"OE", "QUERY_ASYNC_RESPONSE_OTHER",				"DİĞER İŞLEMLER Sıradaki Mesajı Sorgulama"				),
	
	OTH_PENDING_ASYNC_SERVICE_RESULT_COUNT_API (
					                           "OthPendingAsyncServiceResultCountApi ",			
					                           "OE", "QUERY_ASYNC_RESPONSE_OTHER",				
					                           "DİĞER İŞLEMLER Bekleyen Mesaj Sayısı Sorgulama"),
	
	OTH_MAX_ASYNC_SERVICE_ORDER_ID_API				("OthMaxAsyncServiceOrderIdApi",				"OE", "QUERY_ASYNC_RESPONSE_OTHER",				"DİĞER İŞLEMLER Asenkron Maksimum Sıra Numarası Sorgulama"),
	VALIDATE_SIGNATURE_API(
					"ValidateSignatureApi",
					"OE",
					"OI_VALIDATE_SIGNATURE",
					"OI İmza Kontrol Servisi"
					),
	
	OPEN_ACCOUNT_API(
					"OpenAccountApi", 
					"TH", 
					"NEW_ACCOUNT", 
					"Hesap Açma (OpenAccount) Servisi"),

	MATCH_IDENTITIES_API(
					"MatchIdentitiesApi", 
					"TH", 
					"NEW_IDENTITY", 
					"MatchIdentities Kimlik Eşleştirme Servisi"),
	UPDATE_ADDRESS_API(
					"UpdateAddressApi", 
					"TH", 
					"UPDATE_ADDRESS", 
					"Yatırımcı Adres Güncelleme (UpdateAddress) Servisi"),
	UPDATE_ACCOUNT_API(
					"UpdateAccountApi", 
					"TH", 
					"UPDATE_ACCOUNT", 
					"Hesap Güncelleme (UpdateAccount) Servisi"),
	
	VALIDATE_ACCOUNT_API(
					"ValidateAccountApi",
					"TH",
					"VALIDATE_ACCOUNT",
					"Hesap Doğrulama Servisi"),
	
	
	MESSAGE_QUERY_API(
					"MessageQueryApi",
					"BS",
					"SERVICE_OI_MESSAGE_BY_SENDER_REF",
					"Mesaj Sorgulama Servisi"),
	
	MESSAGE_STATUS_QUERY_API(
			"MessageStatusQueryApi",
			"BS",
			"SERVICE_OI_MESSAGE_BY_SENDER_REF",
			"Mesaj Durum Sorgulama Servisi"),
	/******************************************* TTD **********************************************************************************************************************/
	
	ORG_MARKET_NET_ACC_TRADE_API				("OrgMarketNetAccTrade",							"TI", "EC_ORG_MAR_NET_ACC_TRADE",            	"Organize Piyasa Netleştirilmiş Hesap Bazlı Alacak/Borç Emir İletimi"	),	
	ORG_MARKET_NET_MBR_DEBTS_API				("OrgMarketNetMbrDebts",							"TI", "EC_ORG_MAR_MBR_TRADE",                	"Organize Piyasa Üye Bazlı Borç Kapatma"								),
	NEW_SPT_BLOCKAGE_SERVICE_API                ("NewSptBlockageServiceApi",						"TI", "EC_NEW_SPT_BLOCKAGE",                 	"ELÜS Spot Blokaja Alma"						                		),
	ORG_MARKET_CREDIT_DISTRIBUTION_API			("OrgMarketCreditDistribution", 					"TI", "EC_ORG_MAR_CREDIT_DISTRIBUTION",      	"Organize Piyasa Alacak Dağıtım Emri"                          		    ),
	CANCEL_SPT_BLOCKAGE_SERVICE_API				("CancelSptBlockageApi ", 							"TI", "EC_NEW_SPT_CANCEL_BLOCKAGE",      	 	"Turib Spot Blokaj Kaldırma"                   					),
	SALES_RESTRICTION_SERVICE_API    	    	("SalesRestrictionServiceApi ", 	    			"TI", "EC_SALES_REST",      	             	"ELÜS Satış Kısıtı Servisi"                    			    		    ),
	CONFORMITY_QUERY_SERVICE_API    	    	("ConformityQueryServiceApi ", 	    				"TI", "EC_CONFORMITY_QUERY",      	         	"ELÜS Mutabakat Servisi"                    			        		),
	PTP_MAR_CREDIT_DISTRIBUTION_API             ("PtpMarketCreditDistributionServiceApi", 	 		"TI", "EC_PTP_MAR_CREDIT_DISTRIBUTION",      	"Birebir Piyasa Hesap Bazlı Alacak Dağıtım Emir İletimi"       		    ),
	UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API		("UnrealizedDebtReceivableInquiryApi ", 			"TI", "EC_UNREALIZED_DEBT_RECEIVABLE_INQ",   	"Turib Gerçekleşmeyen Borç Alacak Sorgulama Servisi"                    ),
	PTP_UNREALIZED_DEBT_RECEIVABLE_INQUIRY_API  ("PtpUnrealizedDebtReceivableInquiryServiceApi",	"TI", "EC_PTP_UNREALIZED_DEBT_RECEIVABLE_INQ",	"Turib Birebir Gerçekleşmeyen Borç Alacak Sorgulama"                    ),
    INVESTOR_INFOS_SERVICE_API                  ("InvestorInfosServiceApi",	                        "TI", "EC_INVESTOR_INFOS_INQ",	                "Turib Yatırımcı Bilgileri Sorgulama"                                   ),
    TRANSFER_TVS_EC_ISINS_SERVICE_API           ("TransferTvsEcIsinsServiceApi",	                "TI", "EC_TVS_TRANS_ISIN",	                    "ELÜS Aktarım TVS"                                                      ),
    CREATE_CONTRACT_SERVICE_API           		("CreateContractServiceApi",	                	"TI", "EC_TURIB_CREATE_CONTRACT",	            "ELÜS İşlem Defteri Sözleşme Bildirim Servisi"                          ),
    CANCEL_CONTRACT_SERVICE_API           		("CancelContractServiceApi",	                	"TI", "EC_TURIB_CANCEL_CONTRACT",	            "ELÜS İşlem Defteri Sözleşme İptal Servisi"                             ),
    ISIN_DETAIL_CHANGES_API(
    				"IsinDetailChangesApi",
    				"TI",
    				"ELUS_TURIB_GET_ELUS_ISIN_DETAIL_CHANGES",
    				"Turib Kıymet Değişim Servisi"),
    BALANCE_DETAIL_API(
    				"BalanceDetailApi",
    				"TI",
    				"BALANCE_TURIS",
    				"Turib Bakiye Servisi"),
    GET_TRANSACTION_DETAILS_SERVICE_API(
    				"GetTransactionDetailsServiceApi",
    				"TI",
    				"EC_TURIB_TRANSACTION_DETAILS",
    				"Turib Hareket Servisi"),
    VALIDATE_ACCOUNT_AND_GET_BALANCE_SERVICE_API(
    				"ValidateAccountAndGetBalanceServiceApi",
    				"TI",
    				"ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL",
    				"Turib Hesap Bakiye Kontrolü"),
    TEV_CANCEL_BLOCKAGE_SERVICE_API(
    				"TevCancelBlockageServiceApi",
    				"TI",
    				"EC_NEW_TEV_CANCEL_BLOCKAGE",
    				"Turib Teveruk blokaj kaldırma"),
    TEV_NEW_BLOCKAGE_SERVICE_API(
    				"TevNewBlockageServiceApi",
    				"TI",
    				"EC_NEW_TEV_BLOCKAGE",
    				"Turib Teveruk blokaj Koyma"),
	/******************************************* HA **********************************************************************************************************************/
	PUBLIC_OFFERING_ORDER_API    	    	    ("PublicOfferingOrderApi ", 	        			"HA", "OI_REST_HA50_PROCESS_MESSAGE",      	 	"Halka Arz Emir İletim  Rest Servisi"                    	    		),
	PUBLIC_OFFERING_RESULT_API    	    		("PublicOfferingResultApi ", 	    				"HA", "OI_REST_HA50_QUERY_RESULT",      	 	"Halka Arz Emir Sonuç Sorgulama Servisi"                    			),
	
	
    /******************************************* EDEVLET **********************************************************************************************************************/
	BENEFICIARY_OR_ACCOUNT_OWNER_SERVICE_API    
	("BeneficiaryOrAccountOwnerServiceApi ", 	            
	 "TH", "GET_MEMBERS_BALANCE_LIST_FOR_EDEVLET",   "Varis Muris Yatırımcı Hesapları Kurum Listesi Sorgulama Edevlet Servisi"),
	SERVICE_AGREEMENT_API    					("ServiceAgreementApi ", 	            				"TH", "GET_AGREEMENT_TEXT_FOR_EDEVLET",         "Edevlet Servis Kulanım Koşulları"),
	
	/******************************************* BFF **********************************************************************************************************************/

	LD_NEW_EXPORT_API(
	        "NewExportApi",
			"US", 
			"ELUS_NEW_EXPORT",
			"LD YENİ İHRAÇ SERVİSİ"),

	UM_ACCOUNT_QUERY_API(
	        "AccountQueryApi", 
	        "TH", 
	        "OI_GET_ACCOUNT_INFO_LIST", 
	        "MASAK HESAP SORGULAMA SERVİSİ"), 
	
	UM_REPORT_QUERY_API(
	        "ReportQueryApi", 
	        "REPORTS", 
	        "OI_REPORT_FOR_MASAK", 
	        "MASAK HESAP EKSTRE RAPORU SERVİSİ"), 

	GET_PYSCL_DEL_REQUEST_API(
			"GetPysclDelRequestApi",
			"DS",
			"PYSCL_DEL_REQUEST",
			"Fiziki Teslim Talepleri Sorgulama"),
	
	PYSCL_DEL_RECEIVED_API(
			"PysclDelReceivedApi",
			"DS",
			"PYSCL_DEL_RECEIVED",
			"Fiziki Teslim Talep Alındı Teyit Servisi"),
	
	/******************************************* IY **********************************************************************************************************************/
	PROHIBITED_INVESTORS_SERVICE_API            ("ProhibitedInvestorsServiceApi ", 	                "OE", "PROHIBITED_INVESTORS_RP260",             "RP260 İşlem Yasaklı Yatırımcı Raporu Online Servis"                    ), 
	
	/******************************************* HC **********************************************************************************************************************/
	HC_DISTRESS_TRANSACTION_QUERY_API(
					"DistressTransactionQueryApi",
					"HC",
					"DISTRESS_TRANSACTION_QUERY",
					"Haciz Hareketleri Sorgulama Servisi"),
	HC_LOAD_CONFORMITY_API(
					"LoadConformityApi",
					"HC",
					"LIST_ONLINE_CONFORMITY",
					"Mutabakat Sorgulama Servisi"),
	HC_PROCESS_CONFORMITY_API(
					"ProcessConformityApi",
					"HC",
					"PROCESS_ONLINE_CONFORMITY",
					"Mutabakat Bildirim Servisi"),
	HC_DISTRESS_PROCESS_API_NEW_DISTRESS(
					"DistressProcessApi",
					"HC",
					"NEW_ATTACHMENT_RELEASE_CSV",
					"Haciz Koyma Servisi"),
	HC_DISTRESS_PROCESS_API_REMOVE_DISTRESS(
			"DistressProcessApi",
			"HC",
			"NEW_ATTACHMENT_RELEASE",
			"Haciz Kaldırma Servisi"),
	SGK_BALANCE_QUERY_API(
					"SgkBalanceQueryApi",
					"HC",
					"SGK_BALANCE_QUERY",
					"SGK Yatırımcı Hesap ve Bakiye Sorgulama Servisi"),
	HC_GUNCEL_SHA_BILGISI_API(
					"GuncelSHABilgisiApi",
					"HC",
					"EHC_SGK_GUNCELSHA",
					"Güncel SHA Bilgisi Sorgulama Servisi"),
	
	/******************************************* RT **********************************************************************************************************************/
	ENTER_PL_API							("EnterPlApi",									"RT","NEW_PL",			"Rehin Teminat Giriş"											),
	EXIT_PL_API								("ExitPlApi",									"RT","NEW_EXIT_PL_ENTRY",			"Rehin Teminat Çıkış"											),	
	
	/******************************************* REPORTS **********************************************************************************************************************/
	
	 ELUS_ISIN_FEATURE_REPORT_SERVICE_API       ("ElusIsinFeatureReportServiceApi", 	           "US", "RPP388_ELUS_ISIN_REPORT_OE",         "RP388 ELÜS ISIN Özellik Bilgileri Online Servisi"                    ),
	 TURIB_SUSPENDED_INFOS_SERVICE_API          ("TuribSuspendedInfosServiceApi", 	           		"TI", "OE_TURIB_LD_SUSPENDED_INFOS",         "Lisanslı Depo Askıya Alınma Bilgileri Servisi"                    ), 
	 OE_LD_SUSPENDED_INFOS_DETAILED_API(
	    				"OeLdSuspendedInfosDetailedApi",
	    				"TI",
	    				"OE_LD_SUSPENDED_INFOS_DETAILED",
	    				"TURIB Entegrasyon"),
	 
	/******************************************* US **********************************************************************************************************************/

	ELUS_CANCEL_REQ_ENTRY_OE_SERVICE_API (
					"ElusCancelReqEntryOeServiceApi",
					"US",
					"ELUS_LD_EXPORT_CANCEL_ENTRY_OE",
					"US30 LİSANSLI DEPO (LD) ELÜS İPTAL TALEP GİRİŞ SERVİSİ" ) ,
	ELUS_EXPORT_CANCEL_INFO_API (
					"ElusExportCancelInfoApi",
					"US",
					"ELUS_EXPORT_CANCEL_INFO",
					"ELÜS İPTAL BİLGİ SERVİSİ" ) ,
	
	ELUS_LD_EXPORT_LAST_DEP_CANCEL_OE_SERVICE_API (
					"ElusLdExportLastDepCancelReqEntryOeServiceApi",
					"US",
					"ELUS_LD_EXPORT_LAST_DEP_CANCEL_OE",
					"ELUS LD Son Depolama İptal Online Servisi" ) ,
	ELUS_US34_FIRST_REFUSE_AK_OE_SERVICE_API(
					"ApproveOrRefuseCancellationApi",
					"US", "ELUS_US34_FIRST_REFUSE_AK",
					"US34 ELÜS İptal İlk Red (AK)"),
	ELUS_US34_FIRST_ACCEPT_AK_OE_SERVICE_API(
					"ApproveOrRefuseCancellationApi",
					"US", "ELUS_US34_FIRST_ACCEPT_AK",
					"US34 ELÜS İptal İlk Onay(AK)"),
	ELUS_US36_ACCEPT_AK_OE_SERVICE_API(
					"ApproveOrRefuseCancellationApi",
					"US", "ELUS_US36_ACCEPT_AK",
					"US36 ELÜS İptal Kabul/Red Onay (AK)"),
	
	RP420_ELUS_TRADING_REPORT_OE_API(
					"RP420ElusTradingReportOe",
					"US",
					"RP420_ELUS_TRADING_REPORT_OE",
					"RP420 Sözleşme Bazında Elüs Alım Satım Online Servisi" ),
	US_ANALYSIS_AMOUNT_API(
					"AnalysisAmountApi ",
					"US", 
					"ELUS_US16_NEW",
					"Elus Analiz Arttırım Azaltım"),	
	RP421_ELUS_TRADING_ERROR_ORDER_OE_API(
					"RP421ElusTradingErrorOrderOeApi",
					"US",
					"RP421_ELUS_TRADING_ERROR_ORDER_OE",
					"RP421 Net Takas Hatalı Emirler Online Servisi" ),
	ELUS_LD_APP_REF_OE_SERVICE_API("ElusLdAppRefOeServiceApi", 
					"US", 
					"ELUS_LD_APP_REF_OE",
					"ELUS LD Onay/Ret Online Servisi" ),
	
	ELUS_LD_CANCEL_FORM (
					"ElusLdCancelFormApi",
					"US",
					"ELUS_LD_CANCEL_FORM",
					"Elus İptal Onayı PDF formu servisi" ),
	RP422_ELUS_ORG_MARKET_TRADING_OE_API(
					"Rp422ElusOrgMarketTradingOeApi",
					"US",
					"RP422_ELUS_ORG_MARKET_TRADING_OE",
					"Elektronik Ürün Senedi İşlemleri"
					),
	RP423_ELUS_NET_TRADE_DEBT_CREDIT_OE_API(
					"Rp423ElusNetTradeDebtCreditOeApi",
					"US",
					"RP423_ELUS_NET_TRADE_DEBT_CREDIT_OE",
					"RP423 Üye Bazında ELÜS Net Takas Borç Alacak Online Servisi"
					),
	GET_MEMBER_DETAILS_API(
					"GetMemberDetailsApi",
					"TI",
					"WAREHOUSE_DETAILS",
					"Üye Detay Bilgileri Servisi"
					),
	
	GET_ELUS_ISIN_DETAILS_API(
					"GetElüsIsinDetailsApi",
					"TI",
					"ELUS_TURIB_GET_ELUS_ISIN_DETAILS",
					"Elüs Isin Detay  Bilgileri Servisi"
					),
	TOB_EC_DGS_LIST_API(
					"TobEcDgsListApi",
					"US",
					"TOB_EC_DGS_LIST",
					"TOB DGS Kontrol Servisi"
					),
	TOB_EC_TRANSACTION_LIST_API(
					"TobEcTransactionListApi",
					"US",
					"TOB_EC_TRANSACTION_LIST",
					"TOB İşlem Listesi Servisi"
					),
	
	/******************************************* DB **********************************************************************************************************************/

	DB_OUTGOING_DEPOT_TRANSFER (
			"OutgoingDepotTransferApi",
			"DB",
			"NEW_TRANS_OUTGOING",
			"Dibs Giden Depo Devir Servisi" ),
	
	DB_DIBS_TRANSFER_API (
					"DibsTransferApi", 
					"DB",
					"DIBS_TRADE_AS10",
					"Dibs Alım Satım Servisi" ),

	/******************************************* TH **********************************************************************************************************************/
	RESIDENT_ABROAD_INV_INFO_OE_SERVICE_API (
					"ResidentAbroadInvInfoOeServiceApi",
					"TH",
					"RESIDENT_ABROAD_INV_INFO_OE",
					"Yurt Dışı Yerleşik Yatırımcı Bilgi Online Servisi" ) ,
	
	RESIDENT_ABROAD_INV_BALANCE_OE_SERVICE_API (
					"ResidentAbroadInvBalanceOeServiceApi",
					"TH",
					"RESIDENT_ABROAD_INV_BALANCE_OE",
					"Yurt Dışı Yerleşik Yatırımcı Bakiye Bilgisi Online Servisi" ) ,
	CREATE_INVESTOR_OE_SERVICE_API (
					"CreateInvestorApi",
					"TH",
					"CREATE_INVESTOR_OE",
					"Hesapsız Sicil Oluşturma" ) ,
	UPDATE_INVESTOR_OE_SERVICE_API (
					"UpdateInvestorApi",
					"TH",
					"UPDATE_INVESTOR",
					"Yatırımcı Kimlik Bilgileri Güncelleme Servisi" ) ,
	INV_QUERY_INFO_OE_SERVICE_API (
					"InvQueryInfoOeServiceApi",
					"TH",
					"OI_GET_INVESTORS_INFO",
					"Yatırımcı Bilgileri Sorgulama Servisi" ) ,
	DEFINE_QUALIFIED_INVESTOR_OE_SERVICE_API (
					"DefineOrDeleteQualifiedInvestorApi",
					"TH",
					"NEW_QUALIFY_INVS",
					"Nitelikli Yatırımcı Tanımlama Servisi" ) ,
	DELETE_QUALIFIED_INVESTOR_OE_SERVICE_API (
					"DefineOrDeleteQualifiedInvestorApi",
					"TH",
					"NEW_DELETE_QUALIFY_INVS",
					"Nitelikli Yatırımcı Silme Servisi" ) ,
	CANCEL_GROSS_DIVIDEND_REQUEST_OE_SERVICE_API (
					"CancelGrossDividendApi",
					"HK",
					"CANCEL_GROSS_DIVIDEND_REQUEST",
					"HK56 Brüt Temettü Talebi İptal" ) ,
	DEFINE_GROSS_DIVIDEND_REQUEST_OE_SERVICE_API (
					"DefineGrossDividendRequest",
					"HK",
					"DEFINE_GROSS_DIVIDEND_REQUEST",
					"Brüt Temettü Talebi Tanımlama Servisi" ) ,
	NEW_GROSS_DIVIDEND_REQUEST_OE_SERVICE_API (
					"DefineGrossDividendApi",
					"HK",
					"NEW_GROSS_DIVIDEND_REQUEST",
					"HK56 Brüt Temettü Talebi Giriş" ) ,
	ELUS_NEW_CANCEL_AK_OE_SERVICE_API (
					"NewEcCancellationApi",
					"US",
					"ELUS_NEW_CANCEL_AK",
					"US30 ELÜS İptal Giriş(AK)" ) ,
	DEFINE_PROXY_API (
					"DefineProxyApi",
					"TH",
					"NEW_TH160_REQUEST",
					"Vekil Tanımlama Servisi" ),
	UPDATE_CANCEL_PROXY_API(
					"UpdateCancelProxyApi", 
					"TH", 
					"UPDATE_TH160_REQUEST", 
					"Vekil Güncelleme/İptal Servisi"),
	GET_MEMBERS_FOR_API(
					"GetMembersForApi",
					"OE",
					"GET_MEMBERS_FOR_API_CONNECT",
					"Üye Listesi Servisi"),
	EXPORT_CONTROL_API(
					"ExportControlApi",
					"US",
					"TOB_EC_EXPORT_CONTROL",
					"İhraç Formu Kontrol Servisi"	),
	
	/******************************************* Taşınmaz Teminat **********************************************************************************************************************/
	NEW_REAL_ESTATE_SECURITY_OPERATION_API(
					"NewRealEstateSecurityOperationApi",
					"HA",
					"HA_NEW_ISIN_REAL_ESTATE_SECURITY_OPERATION",
					"Taşınmaz Teminat Sertifikası Servisi"	),	
	
	/******************************************* TVS **********************************************************************************************************************/
	CODE_QUERY_API(
					"CodeQueryApi",
					"TM",
					"MKK_CODE_QUERY",
					"Kod Sorgulama Servisi"	),
	ELUS_NOTIFY_FIRST_DATE_OF_ISSUE(
					"ElüsNotifyFirstDateOfIssue",
					"TI",
					"EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE",
					"ELUS İlk İhraç Tarihi Bildirim Servisi"	),
	/******************************************* YTM **********************************************************************************************************************/
	ACCOUNT_LIST_BY_MERNIS_API(
			"AccountListByMernisApi",
			"TH",
			"YTM_TVS_ACCOUNT_LIST",
			"YTM – TVS Hesap Listesi Servisi"	),
	
	/******************************************* BIST **********************************************************************************************************************/
	BIST_INV_QUALIFICATION_INFO_OE(
					"InvQualificationInfoApi",
					"TH",
					"BIST_INV_QUALIFICATION_INFO_OE",
					"BİST Yatırımcı Niteliklilik Bilgisi Sorgulama Servisi"	);
 
	 
	
	ApiType(String apiName, String messageType, String messageFunction, String definition) {
		this.apiName = apiName;
		this.msgType = messageType;
		this.msgFunction = messageFunction;
		this.definition = definition;
	}
	
	private String apiName;
	private String msgType;
	private String msgFunction;
	private String definition;

	public String getApiName() {
		return apiName;
	}

	public String getMsgType() {
		return msgType;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	public String getDefinition() {
		return definition;
	}
}