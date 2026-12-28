<popupdata type="sql">
    <sql dataSource="MKKDS">
    /**ayristirma*/
    /**DIBS_DESC tablosundaki STRIP_ISIN_OID sahasÄ± BOS olan kÄ±ymetler OSTDESC_OID alanlarÄ±yla OST_DESC tablosuna baÄŸlanÄ±r. buradaki, kÄ±ymet nevi = tÃ¼m kÄ±ymet olan kayÄ±tlar listelenir*/
SELECT   I.ISIN AS ISIN_KODU, I.ISIN_DESC AS ISIN_ADI
    FROM ISINS I, DIBS_DESC DD, OST_DESC OST
   WHERE I.RECORD_STATUS = 'A'
     AND DD.RECORD_STATUS = 'A'
     AND OST.RECORD_STATUS = 'A'
     AND DD.ISIN_OID = I.OBJID
     AND DD.STRIP_ISIN_OID IS NULL
     AND OST.STRIP_UST_ISIN_OID IS NULL
     AND OST.OBJID = DD.OSTDESC_OID
     AND OST.KIYMET_NEVI = 'TUM'
     AND I.ISIN LIKE ?
     AND I.RECORD_STATUS = 'A'
     AND EXISTS (SELECT D2.ISIN_OID FROM DIBS_DESC D2, OST_DESC O2 WHERE O2.OBJID = D2.OSTDESC_OID AND O2.KIYMET_NEVI='TUM' and O2.RECORD_STATUS = 'A' AND D2.record_status = 'A' and D2.STRIP_ISIN_OID  = i.objid )
ORDER BY I.ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
    </parameters>
</popupdata>
