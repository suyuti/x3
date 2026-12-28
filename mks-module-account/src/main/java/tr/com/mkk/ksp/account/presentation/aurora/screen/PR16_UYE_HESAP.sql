<popupdata type="sql">
    <sql dataSource="MKKDS"> 
	(SELECT AM.MBR_ACC_NO AS ACC_NO, 
			A.JOINT_ACC, 
			A.ACC_PARTNERSHIP_TYPE, 
			AC.ACC_CLASS_DESC AS ACC_CLASS, 
			A.OBJID AS ACC_OBJID
		FROM  ACCOUNTS A, ACCS_IN_MBRS AM, MEMBERS M1, 
			MEMBERS M2,ACCOUNT_CLASSES AC
		WHERE 
			AM.CSD_ACC_ID_OID = A.OBJID AND
			A.ACC_CLASS_OID = AC.OBJID AND
			AM.MBR_ID_OID = M2.OBJID AND 
			M2.MBR_ID = ? AND
			M1.MBR_ID = ? AND
			( (AC.ACC_CLASS = '7' AND (M1.OBJID,M2.OBJID,A.OBJID) IN (SELECT CI_MBR_ID_OID, II_MBR_ID_OID, II_CI_ACC_ID_OID FROM CI_POOLS WHERE CI_POOLS.RECORD_STATUS = 'A'))
			) AND 
			A.RECORD_STATUS = 'A' AND
		    AM.RECORD_STATUS = 'A' AND
		    M1.RECORD_STATUS = 'A' AND
		    M2.RECORD_STATUS = 'A' AND
		    AC.RECORD_STATUS = 'A'
	)		
	UNION  (
	SELECT AM.MBR_ACC_NO AS ACC_NO, 
			A.JOINT_ACC, 
			A.ACC_PARTNERSHIP_TYPE, 
			AC.ACC_CLASS_DESC AS ACC_CLASS, 
			A.OBJID AS ACC_OBJID
		FROM  ACCOUNTS A, ACCS_IN_MBRS AM, MEMBERS M1, 
			MEMBERS M2,ACCOUNT_CLASSES AC
		WHERE 
			AM.CSD_ACC_ID_OID = A.OBJID AND
			A.ACC_CLASS_OID = AC.OBJID AND
			AM.MBR_ID_OID = M1.OBJID AND 
			M1.MBR_ID = ? AND
			M2.MBR_ID = ? AND
			( (AC.ACC_CLASS = '16' AND (M1.OBJID,M2.OBJID,A.OBJID) IN (SELECT CI_MBR_ID_OID, II_MBR_ID_OID, CI_POOL_ACC_ID_OID FROM CI_POOLS WHERE CI_POOLS.RECORD_STATUS = 'A'))
			) AND 
			A.RECORD_STATUS = 'A' AND
		    AM.RECORD_STATUS = 'A' AND
		    M1.RECORD_STATUS = 'A' AND
		    M2.RECORD_STATUS = 'A' AND
		    AC.RECORD_STATUS = 'A'
)
	</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.SAKLAMACI</parameter>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.SAKLAMACI</parameter>
    </parameters>
</popupdata>
