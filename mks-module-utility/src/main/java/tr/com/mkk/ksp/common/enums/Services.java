package tr.com.mkk.ksp.common.enums;

import java.util.ArrayList;
import java.util.List;

public enum Services {

	GET_BALANCE_DETAILS         			(ServiceGroup.TURIB_INFORMATIONAL , "GetBalanceDetails"       			, "B", "Bakiye Servisi"                    , "BalanceDetailInfoList"				 ),
	GET_ELUS_ISIN_DETAIL_CHANGES			(ServiceGroup.TURIB_INFORMATIONAL , "GetElusIsinDetailChanges"			, "C", "Kıymet Değişim Servisi"            , "IsinDetailChangeList"					 ),
	GET_ELUS_ISIN_DETAILS       			(ServiceGroup.TURIB_INFORMATIONAL , "GetElusIsinDetails"      			, "I", "Kıymet Bilgileri Servisi"          , "IsinDetailList"						 ),
	GET_TRANSACTION_DETAILS     			(ServiceGroup.TURIB_INFORMATIONAL , "GetTransactionDetails"   			, "T", "Hareket Servisi"                   , "TransactionDetailList"				 ),
	GET_WARE_HOUSE_DETAILS      			(ServiceGroup.TURIB_INFORMATIONAL , "GetMemberDetails"        			, "M", "Üye ve Şube Bilgileri Servisi" 	   , "WarehouseInfoList"					 ),
	GET_EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE (ServiceGroup.TURIB_INFORMATIONAL , "NotifyFirstDateOfIssueReturn"      , "K", "İlk İhraç Tarihi Bildirim Servisi" , "EcTuribNotifyFirstDateOfIssueInfoList" ),

	CANCEL_CONTRACT             			(ServiceGroup.TURIB_OPERATIONAL   , "CancelContract"    				, "" , 	""                                 , ""                       				 ),
	CREATE_CONTRACT             			(ServiceGroup.TURIB_OPERATIONAL   , "CreateContract"                    , "" ,  ""                                 , ""                         			 ),
	TEV_CANCEL_BLOCKAGE         			(ServiceGroup.TURIB_OPERATIONAL   , "TevCancelBlockage"                 , "" ,  ""                                 , ""                         			 ),
	TEV_NEW_BLOCKAGE            			(ServiceGroup.TURIB_OPERATIONAL   , "TevNewBlockage"                    , "" ,  ""                                 , ""                         			 ),
	VALIDATE_ACCOUNT_AND_GET_BALANCE		(ServiceGroup.TURIB_OPERATIONAL   , "ValidateAccountAndGetBalance"      , "" ,  ""                                 , ""                         			 ),

	CANCEL_SPT_BLOCKAGE        				(ServiceGroup.MEMBER_OPERATIONAL  , "CancelSptBlockage"                 , "" ,  ""                                 , ""										 ),
	NEW_SPT_BLOCAGE             			(ServiceGroup.MEMBER_OPERATIONAL  , "NewSptBlockage"                    , "" ,  ""                                 , "" 									 ),
	
	PYSCL_DEL_REC							(ServiceGroup.EMTIA_OPERATIONAL   , "PysclDelReceived"                  , "" ,  ""							       , ""										 ),
	PYSCL_DEL_REQ							(ServiceGroup.EMTIA_OPERATIONAL   , "GetPysclDelRequest"                , "" ,  ""							       , ""										 );

	Services(ServiceGroup serviceGroup, String serviceName, String comboBoxKey, String comboBoxText, String filePrefix) {
		this.serviceGroup = serviceGroup;
		this.serviceName  = serviceName;
		this.comboBoxKey  = comboBoxKey;
		this.comboBoxText = comboBoxText;
		this.filePrefix   = filePrefix;
	}

	private ServiceGroup serviceGroup;
	private String serviceName;
	private String comboBoxKey;
	private String comboBoxText;
	private String filePrefix;

	public ServiceGroup getServiceGroup() {
		return serviceGroup;
	}

	public String getServiceName() {
		return serviceName;
	}

	public String getComboBoxKey() {
		return comboBoxKey;
	}

	public String getComboBoxText() {
		return comboBoxText;
	}

	public String getFilePrefix() {
		return filePrefix;
	}

	public static String getServiceGroupNameFromServiceName(String serviceName) {
		String groupServiceName = "";
		for (Services serviceNameEnum : Services.values()) {
			if (serviceNameEnum.getServiceName().equals(serviceName))
				groupServiceName = serviceNameEnum.getServiceGroup().getServiceGroupName();
		}
		return groupServiceName;
	}

	public static Services getByComboBoxKey(String comboBoxKey) {
		for (Services service : Services.values()) {
			if (service.getComboBoxKey().equals(comboBoxKey))
				return service;
		}

		return null;
	}

	public static String getServiceNameByFilePrefix(String filePrefix) {
		for (Services service : Services.values()) {
			if (service.getFilePrefix().equals(filePrefix))
				return service.getComboBoxText();
		}

		return "";
	}

	public static Services getByGroupServiceName(String comboBoxKey) {
		for (Services service : Services.values()) {
			if (service.getComboBoxKey().equals(comboBoxKey))
				return service;
		}

		return null;
	}

	public static List<Services> getByGroupServiceGroupName(ServiceGroup serviceGroup) {
		List<Services> serviceList = new ArrayList<>();
		for (Services service : Services.values()) {
			if (service.getServiceGroup().equals(serviceGroup))
				serviceList.add(service);
		}

		return serviceList;
	}
}