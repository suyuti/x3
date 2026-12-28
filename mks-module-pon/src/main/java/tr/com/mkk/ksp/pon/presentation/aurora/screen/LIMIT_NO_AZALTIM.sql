<popupdata type="sql">
    <sql dataSource="MKKDS">
select L.ISSUE_LIMIT_NO, to_char(L.START_DATE, 'DD.MM.YYYY') as START_DATE, to_char(L.END_DATE, 'DD.MM.YYYY')   as END_DATE , C.CURR_CODE, L.AMOUNT from LMT_ISSUE_LIMITS l , MEMBERS m , ISINS isin , SEC_TYPES st , SEC_CLASSES sc , CURRENCIES c
where L.MBR_ID_OID = M.OBJID
and L.CURR_CODE_OID = C.OBJID
and M.MBR_ID = ?
and L.SEC_CLASS_OID = SC.OBJID
and ST.SEC_CLASS_CODE_OID = SC.OBJID
and ISIN.DET_CLASS_CODE = ST.SEC_TYPE_CODE
and ISIN.ISIN = ? 
and L.REMAINDER <> L.AMOUNT
and L.SALE_PLACE = 'YD'
and L.SALE_TYPE like '%Y%'
and L.RECORD_STATUS = 'A'
and L.ISSUE_LIMIT_NO  LIKE NVL(?,'%') 
and L.START_DATE <= trunc (sysdate)
and L.END_DATE >= trunc (sysdate)
and L.OP_STAT = 'ON'
ORDER BY L.ISSUE_LIMIT_NO 
  </sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtISIN</parameter>
        <parameter prefix="" suffix="%">Page.txtLimitNo</parameter> 
    </parameters>
</popupdata>