<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT  DISTINCT MEM.MBR_ID AS UYEKODU, 
		MEM.TITLE AS UYEADI, 
		MEM.OBJID AS OID
FROM MEMBERS MEM 
WHERE   MEM.MBR_ID LIKE  ?  AND
		MEM.TITLE LIKE  ?  AND
		MEM.RECORD_STATUS = 'A'
ORDER BY MEM.MBR_ID, MEM.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtsaklamaciuyekodu</parameter>
        <parameter prefix="" suffix="%">Page.txtsaklamaciuyeadi</parameter>
    </parameters>
</popupdata>
