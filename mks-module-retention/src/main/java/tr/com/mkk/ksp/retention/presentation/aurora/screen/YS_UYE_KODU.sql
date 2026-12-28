<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT DISTINCT(MYS.MBR_ID) FROM EC_BRANCHES E, MEMBERS MLD, MEMBERS MYS
WHERE E.MBR_ID_OID=MLD.OBJID
AND E.AUTH_MBR_ID_OID=MYS.OBJID
AND E.RECORD_STATUS='A'
AND MLD.RECORD_STATUS='A'
AND MYS.RECORD_STATUS='A'
AND MLD.MBR_ID LIKE ?  
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtLdMbrId</parameter>    
    </parameters>
</popupdata>
