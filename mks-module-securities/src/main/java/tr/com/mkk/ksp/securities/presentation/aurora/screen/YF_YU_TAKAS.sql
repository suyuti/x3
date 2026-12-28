<popupdata type="sql">
    <sql dataSource="MKKDS">
    SELECT isMic.CH_SEC_CODE as TAKAS_KODU,isin.isin_desc as ISIN
    FROM ISINS_MICS  ISMIC,ISINS  ISIN 
	WHERE ISMIC.ISIN_OID=ISIN.OBJID 
	AND SUBSTR(ISIN.DET_CLASS_CODE,1,1) = ? 
	AND ISIN.DET_CLASS_CODE <> 'OP'
	AND ISMIC.CH_SEC_CODE like ?
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="%">Page.txtTakas</parameter>
    </parameters>
</popupdata>
