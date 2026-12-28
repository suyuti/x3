<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   doyk.referans_no ref_no, i.isin isin, to_char(doyk.vade_tarihi,'yyyymmdd') as vade_tarihi
    FROM dibs_odeme_yapilacak_kiymet doyk, isins i, isins_mics im
   WHERE doyk.isin_mic_oid = im.objid
     AND im.isin_oid = i.objid
     AND doyk.record_status = 'A'
     AND i.record_status = 'A'
	 AND doyk.REFERANS_NO like ?
	 AND i.ISIN like ?
ORDER BY TO_NUMBER (doyk.referans_no) DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
    </parameters>
</popupdata>
