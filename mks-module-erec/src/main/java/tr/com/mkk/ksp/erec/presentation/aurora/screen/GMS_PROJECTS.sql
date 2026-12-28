<popupdata type="sql">
	<sql dataSource="MKKDS">
		  SELECT DISTINCT M.MBR_ID UYE_KODU, M.TITLE UYE_ADI, GPD.OBJID, GPD.PROJE_KODU, GPD.PROJE_ADI
		    FROM FAZ1ADM2.ISINS I,
		         FAZ1ADM2.GMS_PROJECT_DESC GPD,
		         GMS_DESC GD,
		         FAZ1ADM2.ISINS_MICS IM,
		         FAZ1ADM2.MEMBERS M
		   WHERE GPD.OBJID = GD.PROJE_OID
		     AND GD.ISIN_OID = I.OBJID
		     AND IM.ISIN_OID = I.OBJID
		     AND M.OBJID = I.MBR_ID_OID
		     AND I.RECORD_STATUS = 'A'
		     AND GPD.RECORD_STATUS = 'A'
		     AND GD.RECORD_STATUS = 'A'
		     AND IM.RECORD_STATUS = 'A'
		     AND IM.SEC_STAT = 'Y'
		     AND M.MBR_ID LIKE ?
		     AND GPD.PROJE_KODU LIKE ?
		     AND GPD.PROJE_ADI LIKE ?
		ORDER BY M.MBR_ID, M.TITLE, GPD.PROJE_KODU, GPD.PROJE_ADI	
	</sql>

	<parameters>
  		<parameter prefix="" suffix="%">Page.ppIhracciUye</parameter>
        <parameter prefix="" suffix="%">Page.txtProjeKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtUyeAdi</parameter>
    </parameters>
</popupdata>