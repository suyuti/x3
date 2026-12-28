<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 	BRANCH.BRANCH_CODE, 
		BRANCH.BRANCH_NAME,
		'' AS BLANK
FROM 	BANK_BRANCHES BRANCH, 
		BANKS BANK 
WHERE 	BRANCH.BANK_CODE_OID = BANK.OBJID
		AND BRANCH.BRANCH_CODE LIKE ? 
		AND BRANCH.BRANCH_NAME LIKE ? 
		AND BANK.BANK_CODE LIKE ? 
		AND BRANCH.RECORD_STATUS = 'A' 
		AND BANK.RECORD_STATUS = 'A' 
ORDER BY BRANCH.BRANCH_NAME 
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.BRANCH_CODE</parameter>
        <parameter prefix="" suffix="%">Page.BRANCH_NAME</parameter>
        <parameter prefix="" suffix="%">Page.PP_EFT_CODE</parameter>
    </parameters>
</popupdata>
