<popupdata type="sql">
    <sql dataSource="MKKDS">

SELECT 
	MEM.MBR_ID AS MBR_ID, 
	MEM.TITLE AS MBR_TITLE,
	AIM.MBR_ACC_NO AS MBR_ACC_NO,		
	I.REGISTRY_NO AS REGISTRY_NO
FROM 
	INVESTORS I, INVESTORS_UPDATE IU,ACCOUNTS A ,ACCS_IN_MBRS AIM, MEMBERS MEM, ACCOUNT_IDENTITIES AI  
WHERE 
	IU.REG_NO_OID = I.OBJID AND 
	IU.UPDATING_MBR_ID_OID = MEM.OBJID AND 
	AIM.CSD_ACC_ID_OID = A.OBJID AND 
	AIM.MBR_ID_OID = MEM.OBJID AND 
	AI.CSD_ACC_ID_OID = A.OBJID AND
	AI.REGISTRY_NO_OID = I.OBJID AND	
	I.REGISTRY_NO= ? AND
	MEM.MBR_ID LIKE ? AND
    IU.STATUS_CODE = ? AND
	I.RECORD_STATUS ='A' AND
	IU.RECORD_STATUS='A' AND
	A.RECORD_STATUS ='A' AND
	AIM.RECORD_STATUS='A' AND
	MEM.RECORD_STATUS='A' AND
	AI.RECORD_STATUS = 'A'          
ORDER BY MBR_ACC_NO
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.REGISTRY_NO</parameter>
        <parameter prefix="" suffix="%">Page.MBR_ID</parameter>
        <parameter prefix="" suffix="">Page.STATUS</parameter>
    </parameters>
</popupdata>
