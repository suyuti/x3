<popupdata type="sql">
    <sql dataSource="MKKDS" useBind="true">
/* Formatted on 2008/02/28 11:36 (Formatter Plus v4.8.7) */
SELECT a.isin AS isin_kodu, a.mic AS mic_kodu, a.tanim AS isin_adi,
       a.inst AS mic_name, a.mbr AS mbr_id, a.mbrtitle AS mbr_title
  FROM (SELECT   i.isin AS isin, mic.mic AS mic,
                 i.isin_desc AS tanim, mic.institution AS inst,
                 m.mbr_id AS mbr, m.title AS mbrtitle
            FROM isins i,
                 mics mic,
                 isins_mics im,
                 members m,
                 sec_types st,
                 sec_classes sc
           WHERE im.isin_oid = i.objid
             AND im.mic_oid = mic.objid
             AND i.isin LIKE ?
             AND i.isin_desc LIKE ?
             AND im.sec_stat LIKE NVL (?, '%')
             AND mic.mic LIKE ?
             AND mic.institution LIKE ?
             AND i.record_status = 'A'
             AND mic.record_status = 'A'
             AND im.record_status = 'A'
             AND st.record_status = 'A'
             AND sc.record_status = 'A'
             AND m.objid = i.mbr_id_oid
             AND i.det_class_code = st.sec_type_code
             AND st.sec_class_code_oid = sc.objid
             AND sc.sec_class_code IN (?)
        ORDER BY isin, group_code) a
 WHERE a.mbr LIKE NVL (?, '%')
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="">Page.cmbSecStat</parameter>
        <parameter prefix="" suffix="%">Page.txtmickod</parameter>
        <parameter prefix="" suffix="%">Page.txtmicname</parameter>
        <parameter prefix="" suffix="" type="inClause">Page.txtSecClassList</parameter>
        <parameter prefix="" suffix="">Page.txtMbrId</parameter>
    </parameters>
</popupdata>
