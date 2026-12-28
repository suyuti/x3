<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct isin.ISIN as ISIN,isin.ISIN_DESC as ISIN_DESC 
FROM ISINS isin , MEMBERS member, MEMBER_CLASSES mc 
WHERE 
isin.record_status = 'A'
and member.record_status = 'A'
and mc.record_status = 'A'
and  isin.DET_CLASS_CODE LIKE 'F%' 
AND member.OBJID = isin.MBR_ID_OID
and MEMBER.MBR_CLASS_CODE_OID = MC.OBJID
and MC.MBR_CLASS_CODE = 'IH'
AND member.MBR_ID LIKE NVL(?, '%')
AND isin.ISIN LIKE ?
ORDER BY isin.ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.ppUyeKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtISIN</parameter>
    </parameters>
</popupdata>
