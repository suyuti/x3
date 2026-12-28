<popupdata type="sql">
    <sql dataSource="MKKDS">
	SELECT DISTINCT BB.BRANCH_CODE AS BRANCH_CODE,
		   BB.BRANCH_NAME BRANCH_NAME,
			'' AS BLANK
	FROM CORRBANK_ACCOUNTS CA,BANK_BRANCHES BB,BANKS B
	WHERE CA.BANK_BRANCH_OID = BB.OBJID
	  AND B.OBJID = BB.BANK_CODE_OID
	  AND BB.BRANCH_CODE LIKE ? 
	  AND BB.BRANCH_NAME LIKE ? 
	  AND B.BANK_CODE LIKE ?
	  AND CA.RECORD_STATUS = 'A'
	  AND B.RECORD_STATUS = 'A'
	  AND BB.RECORD_STATUS = 'A'
	ORDER BY BB.BRANCH_NAME 
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.BRANCH_CODE</parameter>
        <parameter prefix="" suffix="%">Page.BRANCH_NAME</parameter>
        <parameter prefix="" suffix="%">Page.BANK_CODE</parameter>
    </parameters>
</popupdata>
