<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT MEM.MBR_ID AS UYEKODU, 
 &#x09;&#x09;MEM.TITLE AS UYEADI, 
 &#x09;&#x09;MEM.OBJID AS OID
 FROM MEMBERS MEM, MEMBER_CLASSES CLA
 WHERE &#x09;MEM.MBR_ID LIKE  ?  and 
 &#x09;&#x09;MEM.TITLE LIKE  ?  and 
 &#x09;&#x09;MEM.MBR_CLASS_CODE_OID=CLA.OBJID and 
 &#x09;&#x09;CLA.MBR_CLASS_CODE in ('IH','EK') and
&#x09;&#x09;MEM.RECORD_STATUS = 'A' and &#x09;&#x09;
&#x09;&#x09;CLA.RECORD_STATUS = 'A'
 ORDER BY MEM.MBR_ID, MEM.TITLE&#x09;&#x09;
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtihracciuyeadi</parameter>
        <parameter prefix="" suffix="%">Page.txtuyeadi</parameter>
    </parameters>
</popupdata>
