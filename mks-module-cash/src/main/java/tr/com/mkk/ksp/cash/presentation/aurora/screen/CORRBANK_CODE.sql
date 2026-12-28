<popupdata type="sql">
    <sql dataSource="MKKDS">
	SELECT DISTINCT B.BANK_CODE AS BANK_CODE,
		   B.BANK_NAME AS BANK_NAME,
		   '' AS BLANK
	FROM CORRBANK_ACCOUNTS CA,BANK_BRANCHES BB,BANKS B
	WHERE CA.BANK_BRANCH_OID = BB.OBJID
	  AND B.OBJID = BB.BANK_CODE_OID
	  AND BANK_CODE LIKE ?  
	  AND BANK_NAME LIKE ? 
	  AND CA.RECORD_STATUS = 'A'
	  AND B.RECORD_STATUS = 'A'
	  AND BB.RECORD_STATUS = 'A'
	ORDER BY BANK_NAME
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.BANK_CODE</parameter>
        <parameter prefix="" suffix="%">Page.BANK_NAME</parameter>
    </parameters>
</popupdata>
