<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT MIC AS MIC_KODU,INSTITUTION  AS MIC_ADI
 FROM MICS
 WHERE MIC LIKE  ?  and INSTITUTION LIKE  ?  and RECORD_STATUS = 'A'  
 ORDER BY MIC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.MIC_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtmicname</parameter>
    </parameters>
</popupdata>
