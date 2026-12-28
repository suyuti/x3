<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct isin.ISIN as ISIN, isin.ISIN_DESC as ISIN_DESC 
	FROM ISINS isin,ISINS_MICS im, MEMBERS member, MFUND_MBR_PARAMS params
	WHERE
		(params.RECORD_STATUS = 'A') AND
		(params.ISIN_MIC_OID = im.OBJID) AND 
		(params.MBR_ID_OID = member.OBJID) AND
		(isin.OBJID = im.ISIN_OID) AND
		(im.RECORD_STATUS = 'A') AND
		(member.RECORD_STATUS = 'A') AND
		(member.MBR_ID LIKE ?)AND
		(im.SEC_STAT LIKE ?)
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.hdnMbrCode</parameter>
        <parameter prefix="" suffix="%">Page.txtKiymetDurumu</parameter>
    </parameters>
</popupdata>
