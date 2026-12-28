<popupdata type="sql">
    <sql dataSource="MKKDS">
    /**DIBS_DESC tablosundaki STRIP_ISIN_OID sahasÄ± dolu olan kÄ±ymetler OSTDESC_OID alanlarÄ±yla OST_DESC tablosuna baÄŸlanÄ±r. buradaki, kÄ±ymet nevi = tÃ¼m kÄ±ymet olan kayÄ±tlarÄ±n STRIP_ISIN_OID sahalarÄ± listelenir.*/
SELECT   I.ISIN AS ISIN_KODU, I.ISIN_DESC AS ISIN_ADI
    FROM ISINS I, DIBS_DESC DD, OST_DESC OST
   WHERE I.RECORD_STATUS = 'A'
     AND DD.RECORD_STATUS = 'A'
     AND OST.RECORD_STATUS = 'A'
     AND DD.ISIN_OID = I.OBJID
     AND DD.STRIP_ISIN_OID IS NOT NULL
     AND OST.STRIP_UST_ISIN_OID = DD.STRIP_ISIN_OID
     AND OST.OBJID = DD.OSTDESC_OID
     AND OST.KIYMET_NEVI = 'TUM'
     AND I.ISIN LIKE ?
     AND I.RECORD_STATUS = 'A'
ORDER BY I.ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
    </parameters>
</popupdata>
