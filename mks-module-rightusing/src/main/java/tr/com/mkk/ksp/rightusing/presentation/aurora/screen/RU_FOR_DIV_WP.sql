<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT DISTINCT * FROM (SELECT   ru_refno AS ref_no, isin,
         TO_CHAR (ru_info.cap_inc_date, 'YYYYMMDD') AS cap_inc_date,
         TO_CHAR (ru_info.trans_date, 'YYYYMMDD') AS trans_date,
         members.mbr_id AS mbr_id
    FROM sec_ru_infos ru_info,
         isins_mics im,
         isins isn,
         sec_ru_info_divident,
         members
   WHERE ru_info.isin_mic_oid = im.objid
     AND members.objid = ru_info.mbr_id_oid
     AND im.isin_oid = isn.objid
     AND ru_info.objid = sec_ru_info_divident.ru_infos_oid
     AND ru_info.op_stat IN ('OL', 'OK')
     AND isn.isin LIKE ?
     AND (ru_refno = ? OR ? IS NULL)
     AND (members.mbr_id = ? OR ? IS NULL)
     AND (ru_info.cap_inc_date = TO_DATE (?, 'YYYYMMDD') OR ? IS NULL)
UNION ALL
SELECT   ru_refno AS ref_no, isin,
         TO_CHAR (ru_info.cap_inc_date, 'YYYYMMDD') AS cap_inc_date,
         TO_CHAR (ru_info.trans_date, 'YYYYMMDD') AS trans_date,
         members.mbr_id AS mbr_id
    FROM sec_ru_infos ru_info,
         isins_mics im,
         isins isn,
         sec_ru_info_wp,
         members
   WHERE ru_info.isin_mic_oid = im.objid
     AND members.objid = ru_info.mbr_id_oid
     AND im.isin_oid = isn.objid
     AND ru_info.objid = sec_ru_info_wp.ru_infos_oid
     AND ru_info.op_stat IN ('OL', 'OK')
     AND isn.isin LIKE ?
     AND (ru_refno = ? OR ? IS NULL)
     AND (members.mbr_id = ? OR ? IS NULL)
     AND (ru_info.cap_inc_date = TO_DATE (?, 'YYYYMMDD') OR ? IS NULL)) A    
ORDER BY TO_NUMBER (ref_no) DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
    </parameters>
</popupdata>
