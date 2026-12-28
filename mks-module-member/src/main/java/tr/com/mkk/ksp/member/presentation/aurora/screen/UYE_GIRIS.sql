<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
		ME.MBR_ID AS MEMBER_ID,
		ME.TITLE AS MEMBER_TITLE, 
		CLASS.MBR_CLASS_CODE AS MBR_CLASS_CODE,
		MT.MBR_TYPE_CODE as MBR_TYPE_CODE,
		CLASS.MBR_CLASS_DESC AS MBR_CLASS_DESC,
		MT.MBR_TYPE_DESC as MBR_TYPE_DESC,
		ME.OBJID  AS OID,
		ME.ALO_MKK_CODE AS ALO_MKK_KODU,
		B.BANK_CODE BANK_CODE,
		BB.BRANCH_CODE BANK_BRANCH_CODE
FROM MEMBER_ENTRIES ME, MEMBER_CLASSES CLASS,BANK_BRANCHES BB,BANKS B,
MEMBER_TYPES MT
WHERE   ME.MBR_CLASS_CODE_OID=CLASS.OBJID AND
		ME.MBR_TYPE_CODE_OID=MT.OBJID AND
		BB.OBJID(+) = ME.BANK_BRANCH_OID AND 
		B.OBJID(+) = BB.BANK_CODE_OID AND 
		CLASS.MBR_CLASS_CODE LIKE  ?  AND
		( (? <> 'MKK' AND ME.MBR_ID = ?)
		 OR (? = 'MKK' AND ME.MBR_ID LIKE  CONCAT(? , '%'))
		) AND
		ME.TITLE LIKE  ?  AND
		ME.RECORD_STATUS = 'A' AND
		CLASS.RECORD_STATUS = 'A' AND
		MT.RECORD_STATUS='A' AND
		ME.OP_STAT = 'GR'
ORDER BY ME.MBR_ID, ME.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.cmbMbrClasses</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtMemberId</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtMemberId</parameter>
        <parameter prefix="" suffix="%">Page.txtMemberTitle</parameter>
    </parameters>
</popupdata>
