<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT GK_INFOS.GK_REFNO AS GK_REF_NUM,
        TO_CHAR(GK_INFOS.GK_START_DATE,'YYYYMMDD') AS START_DATE, 
        MEMBERS.MBR_ID AS ISSUER_MBR_OID,
        ISINS.ISIN AS ISIN_KODU,ISINS.ISIN_DESC AS ISIN_DESC
 FROM ISINS,MEMBERS,GK_INFOS
 WHERE ISINS.OBJID = GK_INFOS.ISIN_OID and
 MEMBERS.OBJID = GK_INFOS.ISSUER_MBR_ID_OID and
 ISINS.ISIN LIKE  ?  and ISINS.ISIN_DESC LIKE  ?  and
 MEMBERS.MBR_ID LIKE  ?  and MEMBERS.TITLE LIKE  ?  and
 trunc(GK_INFOS.GK_START_DATE) >= trunc(SYSDATE) and
 GK_INFOS.OP_STAT NOT IN ('I','IP') and ISINS.RECORD_STATUS = 'A' and
 MEMBERS.RECORD_STATUS = 'A' and GK_INFOS.RECORD_STATUS = 'A'    
 ORDER BY GK_INFOS.GK_REFNO DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="%">Page.txtIssuerMbrName</parameter>
    </parameters>
</popupdata>
