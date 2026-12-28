<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT ISN.ISIN, ISN.ISIN_DESC
  FROM FAZ1ADM2.CROSS_LISTING_ISINS cisn,
       FAZ1ADM2.ISINS_MICS isnm,
       faz1adm2.isins isn
 WHERE CISN.RECORD_STATUS = 'A'
       AND ISN.RECORD_STATUS = 'A'
       AND ISNM.RECORD_STATUS = 'A'
       AND CISN.ISIN_MIC_OID = ISNM.OBJID 
       AND ISNM.ISIN_OID = ISN.OBJID
       AND ISN.ISIN like ?
  ORDER BY ISN.ISIN, ISN.ISIN_DESC
</sql>
    <parameters>
        <parameter prefix="%" suffix="%">Page.txtIsin</parameter>
    </parameters>
</popupdata>
