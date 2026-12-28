<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT MEM.MBR_ID AS UYEKODU, 
&#x09;&#x09;MEM.TITLE AS UYEADI, 
&#x09;&#x09;MEM.OBJID AS OID
 FROM MEMBERS MEM, MEMBER_TYPES TYPE, MEMBER_CLASSES CLA
 WHERE MEM.MBR_ID LIKE  ?  and 
&#x09; MEM.TITLE LIKE  ?  and 
&#x09; MEM.MBR_TYPE_CODE_OID=TYPE.OBJID and 
&#x09; TYPE.MBR_TYPE_CODE='1' and 
&#x09; MEM.MBR_CLASS_CODE_OID=CLA.OBJID and
&#x09; CLA.MBR_CLASS_CODE='AK' and 
&#x09; MEM.RECORD_STATUS = 'A' and
 &#x09; TYPE.RECORD_STATUS = 'A' and
 &#x09; CLA.RECORD_STATUS = 'A'
 ORDER BY MEM.MBR_ID, MEM.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtihracciuyeadi</parameter>
        <parameter prefix="" suffix="%">Page.txtuyeadi</parameter>
    </parameters>
</popupdata>
