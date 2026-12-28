<popupdata type="sql">
    <sql dataSource="MKKDS">
 select EMTIA_CODE as EMTIA_CODE ,EMTIA_DESC as EMTIA_DESC
 FROM EMTIA
 WHERE EMTIA_CODE LIKE  ?  
 AND EMTIA_DESC LIKE  ? 
 AND RECORD_STATUS='A'
 ORDER BY EMTIA_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.EMTIA_CODE</parameter>
        <parameter prefix="" suffix="%">Page.EMTIA_DESC</parameter>
    </parameters>
</popupdata>
