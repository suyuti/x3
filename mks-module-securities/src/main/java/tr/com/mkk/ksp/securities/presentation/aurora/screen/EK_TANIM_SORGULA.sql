<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ADD_DEF_CODE AS EK_TANIM_KODU,ADD_DEF_DESC AS EKTANIMDESC
 FROM SEC_ADDITIONAL_DEFS
 WHERE ADD_DEF_CODE like  ?  and RECORD_STATUS = 'A'
 order by ADD_DEF_CODE asc  
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtektanimkodu</parameter>
    </parameters>
</popupdata>
