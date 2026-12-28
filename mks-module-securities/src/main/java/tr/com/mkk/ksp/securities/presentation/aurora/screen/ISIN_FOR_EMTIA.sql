<popupdata type="sql">
    <sql dataSource="MKKDS">
	 SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI
	   FROM ISINS , MEMBERS
	  WHERE MEMBERS.OBJID = ISINS.MBR_ID_OID
	    AND ISINS.RECORD_STATUS       = 'A'
	    AND MEMBERS.RECORD_STATUS     = 'A'	    
	    AND ISIN LIKE  ?
	    AND ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL))
	    AND MEMBERS.MBR_ID LIKE ?
	    AND DET_CLASS_CODE LIKE ?	    	    
	    AND DET_CLASS_CODE IN (?)
	 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtIsinCode</parameter>
        <parameter prefix="" suffix="%">Page.txtIsinDesc</parameter>
        <parameter prefix="" suffix="%">Page.txtMbrId</parameter>
        <parameter prefix="" suffix="%">Page.cmbSecType</parameter>
        <parameter prefix="" suffix="" type="inClause">Page.txtSecTypes</parameter>        
    </parameters>
</popupdata>