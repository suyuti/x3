<popupdata type="sql">
	<sql dataSource="MKKDS">
		SELECT DISTINCT GPD.PROJE_ADI PROJE_ADI, I.ISIN ISIN_KODU, I.ISIN_DESC ISIN_ACIKLAMA
		    FROM FAZ1ADM2.ISINS I,
		         FAZ1ADM2.GMS_PROJECT_DESC GPD,
		         GMS_DESC GD,
		         FAZ1ADM2.ISINS_MICS IM
		  WHERE GPD.OBJID = GD.PROJE_OID
		     AND GD.ISIN_OID = I.OBJID
		     AND IM.ISIN_OID = I.OBJID
		     AND I.RECORD_STATUS = 'A'
		     AND GPD.RECORD_STATUS = 'A'
		     AND GD.RECORD_STATUS = 'A'
		     AND IM.RECORD_STATUS = 'A'
		     AND (GD.OP_TYPE ='A'  OR '1'=?)
		     AND (GD.OP_STAT = 'ON' OR '1'=?)
		     AND IM.SEC_STAT = 'Y'
		     AND GPD.PROJE_KODU = ?
		     AND I.ISIN LIKE ?
		     AND I.ISIN_DESC LIKE ?
		ORDER BY GPD.PROJE_ADI, I.ISIN, I.ISIN_DESC    
	</sql>
    <parameters>
    	<parameter prefix="" suffix="">Page.txtGetAll</parameter>
    	<parameter prefix="" suffix="">Page.txtGetAll</parameter>
    	<parameter prefix="" suffix="">Page.lblProjectCode</parameter>
        <parameter prefix="" suffix="%">Page.txtIsinCode</parameter>
        <parameter prefix="" suffix="%">Page.txtIsinDesc</parameter>
    </parameters>
</popupdata>
