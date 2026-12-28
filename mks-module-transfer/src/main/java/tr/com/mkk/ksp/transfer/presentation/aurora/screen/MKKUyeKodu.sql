<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT MBR_ID AS UYE_KODU,TITLE AS UYE_ADI
 FROM KSPDEV.MEMBERS 
 WHERE MBR_ID LIKE  ?  
 AND TITLE LIKE  ? 
 ORDER BY MBR_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="%">Page.UYE_ADI</parameter>
    </parameters>
</popupdata>
