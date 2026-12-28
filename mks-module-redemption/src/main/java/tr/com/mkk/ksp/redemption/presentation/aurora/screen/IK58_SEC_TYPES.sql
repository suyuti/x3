<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ST.OBJID AS OBJID, ST.SEC_TYPE_CODE AS SEC_TYPE_CODE, ST.SEC_TYPE_DESC AS SEC_TYPE_DESC
 FROM SEC_TYPES ST, SEC_CLASSES SC
 WHERE ST.SEC_TYPE_CODE LIKE  ?  and ST.SEC_TYPE_DESC LIKE  ?  and ST.RECORD_STATUS = 'A' 
 and SC.OBJID = ST.SEC_CLASS_CODE_OID and SC.SEC_CLASS_CODE LIKE  ? and SC.RECORD_STATUS = 'A'
 ORDER BY SEC_TYPE_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtKiymetTuruKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtKiymetTuruAcıklaması</parameter>
        <parameter prefix="" suffix="%">Page.txtKiymetSinifiKodu</parameter>
    </parameters>
</popupdata>
