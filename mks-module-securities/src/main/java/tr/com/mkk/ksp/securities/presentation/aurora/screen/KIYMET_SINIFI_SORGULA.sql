<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT OBJID AS OBJID, SEC_CLASS_CODE AS SEC_CLASS_CODE,SEC_CLASS_DESC AS SEC_CLASS_DESC
 FROM SEC_CLASSES
 WHERE SEC_CLASS_CODE LIKE  ?  and SEC_CLASS_DESC LIKE  ?  and RECORD_STATUS = 'A'  
 ORDER BY SEC_CLASS_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtKıymetSınıfKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtKıymetSınıfAcıklaması</parameter>
    </parameters>
</popupdata>
