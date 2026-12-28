<popupdata type="sql">
    <sql dataSource="MKKDS">
	SELECT DISTINCT BB.BRANCH_CODE AS BRANCH_CODE,
		   BB.BRANCH_NAME BRANCH_NAME,
		   CA.ACCOUNT_NO AS ACCOUNT_NO,
		   CURR.CURR_CODE AS CURR_CODE
	FROM CORRBANK_ACCOUNTS CA,BANK_BRANCHES BB,BANKS B, CURRENCIES CURR
	WHERE CA.BANK_BRANCH_OID = BB.OBJID
	  AND B.OBJID = BB.BANK_CODE_OID
	  AND BB.BRANCH_CODE LIKE ? 
	  AND BB.BRANCH_NAME LIKE ? 
	  AND B.BANK_CODE LIKE ?
  	  AND B.BANK_NAME LIKE ?
  	  AND CA.ACCOUNT_NO LIKE ?
	  AND CA.RECORD_STATUS = 'A'
	  AND B.RECORD_STATUS = 'A'
	  AND BB.RECORD_STATUS = 'A'
	  AND CURR.RECORD_STATUS = 'A'
    AND CURR.OBJID = CA.CURR_CODE_OID
	  AND (('IH' = ? AND CA.ACCOUNT_NO in ('4084-17-1','4084-16-1','4084-19-1','4084-12-1')) OR ('IH' != ?))
	ORDER BY BB.BRANCH_NAME 
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.BRANCH_CODE</parameter>
        <parameter prefix="" suffix="%">Page.BRANCH_NAME</parameter>
        <parameter prefix="" suffix="%">Page.BANK_CODE</parameter>
        <parameter prefix="" suffix="%">Page.BANK_NAME</parameter>        
        <parameter prefix="" suffix="%">Page.ACCOUNT_NO</parameter> 
        <parameter prefix="" suffix="">Page.ORG_CLASS</parameter>
        <parameter prefix="" suffix="">Page.ORG_CLASS</parameter>
    </parameters>
</popupdata>
