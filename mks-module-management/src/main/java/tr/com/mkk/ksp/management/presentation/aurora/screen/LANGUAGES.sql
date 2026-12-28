<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT LANGUAGE_CODE AS LANGUAGE_CODE, 
 		LANGUAGE_DESC AS LANGUAGE_DESC,
        OBJID AS OBJID
 FROM LANGUAGES 
 WHERE RECORD_STATUS = 'A'
   AND LANGUAGE_CODE LIKE ? 
   AND LANGUAGE_DESC LIKE ? 
 ORDER BY LANGUAGE_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtLanguageCode</parameter>
        <parameter prefix="" suffix="%">Page.txtLanguageDesc</parameter>
    </parameters>
</popupdata>
