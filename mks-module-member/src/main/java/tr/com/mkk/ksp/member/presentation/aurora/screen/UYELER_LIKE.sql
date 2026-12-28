<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
		MEM.MBR_ID AS MEMBER_ID,
		MEM.TITLE AS MEMBER_TITLE, 
		CLASS.MBR_CLASS_CODE AS MBR_CLASS_CODE,
		MEM.OBJID  AS OID,
		MEM.ALO_MKK_CODE AS ALO_MKK_KODU
FROM MEMBERS MEM, MEMBER_CLASSES CLASS
WHERE   MEM.MBR_CLASS_CODE_OID=CLASS.OBJID AND
		CLASS.MBR_CLASS_CODE LIKE  ?  
		AND (MEM.MBR_ID LIKE ?)
		AND MEM.TITLE LIKE  ?  
		AND MEM.RECORD_STATUS = 'A' 
		AND CLASS.RECORD_STATUS = 'A'
ORDER BY MEM.MBR_ID, MEM.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.cmbMbrClasses</parameter>
        <parameter prefix="" suffix="%">Page.txtMemberId</parameter>
        <parameter prefix="" suffix="%">Page.txtMemberTitle</parameter>
    </parameters>
</popupdata>
