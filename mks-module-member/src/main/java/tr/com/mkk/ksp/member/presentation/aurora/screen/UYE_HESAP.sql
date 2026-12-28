<popupdata type="sql" useBind="true">
    <sql dataSource="MKKDS"> 
SELECT 	/*+ FIRST_ROWS */ 
		M1.MBR_ID, 
		M1.TITLE ,
		AM.MBR_ACC_NO AS ACC_NO, 
		AM.IBAN, 
		A.ACC_TYPE, 
		A.JOINT_ACC, 
		A.ACC_PARTNERSHIP_TYPE, 
		A.ACC_OPENING_RSN, 
		A.ACC_BANNED_STAT, 
		A.ACC_OP_STAT, 
		AC.ACC_CLASS, 
		M2.MBR_ID AS CUST_MBR_ID,
		M2.TITLE AS CUST_TITLE, 
		AM.CH_MBR_CODE,
		A.OBJID AS ACC_OBJID,
		A.ALO_MKK_PASSWORD,
		A.VOB,
		AM.TITLE FULL_TITLE,
		A.PORTFOLIO_BLK_PERM AS YATIRIMCI_BLOKAJ
FROM  	ACCOUNTS A, 
		ACCS_IN_MBRS AM, 
		MEMBERS M1, 
		MEMBERS M2,
		ACCOUNT_CLASSES AC 
WHERE 	AM.CSD_ACC_ID_OID 	= A.OBJID 
	AND	A.ACC_CLASS_OID 	= AC.OBJID 
	AND	AM.MBR_ID_OID 		= M1.OBJID 
	AND	AM.CUSTD_MBR_ID_OID = M2.OBJID 
	AND	(AC.IS_POOL IS NULL OR AC.IS_POOL = '0' OR  AC.IS_POOL = NVL(?,'')) 
	AND	M1.MBR_ID LIKE  ?  
	AND	(AM.MBR_ACC_NO =  ?   OR  ?  IS NULL )
	AND AC.ACC_CLASS like  ?  
	AND (A.ACC_TYPE =  ?  OR  ?  IS NULL ) 
	AND (A.JOINT_ACC =  ?  OR  ?  IS NULL ) 
	AND	( ?  IS NULL OR 
		 ( ?  = 'ESLESMIS' AND A.OBJID IN (SELECT CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES)) OR
		 ( ?  = 'ESLESMEMIS' AND A.OBJID NOT IN (SELECT CSD_ACC_ID_OID FROM ACCOUNT_IDENTITIES)) 
		)
	AND A.RECORD_STATUS = 'A'
	AND AM.RECORD_STATUS = 'A'
	AND	M1.RECORD_STATUS = 'A'
	AND M2.RECORD_STATUS = 'A'
	AND AC.RECORD_STATUS = 'A'
	AND ROWNUM < 101
ORDER BY M1.MBR_ID ASC, AM.MBR_ACC_NO ASC
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.IS_POOL</parameter>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.HESAP_NO</parameter>
        <parameter prefix="" suffix="">Page.HESAP_NO</parameter>
        <parameter prefix="" suffix="%">Page.HESAP_SNF</parameter>
        <parameter prefix="" suffix="">Page.HESAP_TIP</parameter>
        <parameter prefix="" suffix="">Page.HESAP_TIP</parameter>
        <parameter prefix="" suffix="">Page.HESAP_TUR</parameter>
        <parameter prefix="" suffix="">Page.HESAP_TUR</parameter>
        <parameter prefix="" suffix="">Page.ESLESME</parameter>
        <parameter prefix="" suffix="">Page.ESLESME</parameter>
        <parameter prefix="" suffix="">Page.ESLESME</parameter>
    </parameters>
</popupdata>
