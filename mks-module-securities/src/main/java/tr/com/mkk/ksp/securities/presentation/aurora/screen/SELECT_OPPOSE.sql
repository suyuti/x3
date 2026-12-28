<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
 	OPS.OPPOSE_REFNO REF_NO,
 	ISNS.ISIN ISIN,
 	OPS.FILE_NO FILE_NO,
 	OPS.DEN_START_SERIALNO, 
 	OPS.DEN_END_SERIALNO
 FROM 
 	OPPOSES OPS, ISINS ISNS
 WHERE 
 	    OPS.ISIN_OID = ISNS.OBJID
 	AND OPS.RECORD_STATUS = 'A'  
 	AND ISNS.RECORD_STATUS='A'
 	AND OPS.OPPOSE_STAT != 'IP'
 	AND OPS.OPPOSE_REFNO LIKE ? 
 	AND ISNS.ISIN LIKE ? 
 	ORDER BY OPS.OPPOSE_REFNO
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtOpposeRefNo</parameter>
        <parameter prefix="" suffix="%">Page.puIsin</parameter>
    </parameters>
</popupdata>
