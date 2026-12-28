<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT  DISTINCT MEM.MBR_ID AS MBR_ID, 
		 MEM.TITLE AS TITLE, 
		 AIM.MBR_ACC_NO AS ACC_NO
 FROM INVESTORS_UPDATE UPD, ACCS_IN_MBRS AIM, MEMBERS MEM, ACCOUNT_IDENTITIES AID, MESSAGES MES, MSG_FUNCTIONS MF
 WHERE  
	  UPD.UPDATING_MBR_ID_OID = MEM.OBJID AND
	  UPD.REG_NO_OID = AID.REGISTRY_NO_OID AND
	  AID.CSD_ACC_ID_OID = AIM.CSD_ACC_ID_OID AND
	  AIM.MBR_ID_OID = MEM.OBJID AND  
	  UPD.STATUS_CODE = ? AND
	  MEM.MBR_ID =  ?  AND
	  AIM.MBR_ACC_NO LIKE  ?  AND
      UPD.MSG_ID_OID = MES.OBJID AND
      MES.MSG_FUNCTION_OID = MF.OBJID AND
      (MF.MSG_FUNCTION=? OR MF.MSG_FUNCTION=?) AND      
	  UPD.RECORD_STATUS = 'A' AND
	  AIM.RECORD_STATUS = 'A' AND
	  MEM.RECORD_STATUS = 'A' AND
	  AID.RECORD_STATUS = 'A' AND 
	  MES.RECORD_STATUS = 'A' AND
	  MF.RECORD_STATUS = 'A' 
ORDER BY MEM.MBR_ID, AIM.MBR_ACC_NO 
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.STATUS</parameter>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="%">Page.HESAP_NO</parameter>
        <parameter prefix="" suffix="">Page.MSG_FUNC_1</parameter> 
        <parameter prefix="" suffix="">Page.MSG_FUNC_2</parameter>                 
    </parameters>
</popupdata>
