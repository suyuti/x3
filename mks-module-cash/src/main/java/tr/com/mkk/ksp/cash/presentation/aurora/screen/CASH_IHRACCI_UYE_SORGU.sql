<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT DISTINCT(MEM.MBR_ID) AS UYEKODU, 
 MEM.TITLE AS UYEADI, 
 MEM.OBJID AS OID 
 FROM MEMBERS MEM, MEMBER_CLASSES CLA, MEMBER_TYPES MBRTYPE
 WHERE MEM.MBR_ID LIKE  ?  and 
 MEM.TITLE LIKE  ?  and 
 ((MEM.MBR_CLASS_CODE_OID=CLA.OBJID and 
 CLA.MBR_CLASS_CODE='IH' )or (MBRTYPE.OBJID=MEM.MBR_TYPE_CODE_OID AND MBRTYPE.MBR_TYPE_CODE='8'))and 
MEM.RECORD_STATUS = 'A' and 
CLA.RECORD_STATUS = 'A'
 ORDER BY MEM.MBR_ID, MEM.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtihracciuyeadi</parameter>
        <parameter prefix="" suffix="%">Page.txtuyeadi</parameter>
    </parameters>
</popupdata>
