<popupdata type="sql">
    <sql dataSource="MKKDS">
select OBJID as OID, MSG_TYPE as CODE, MSG_TYPE_DESC as &quot;DESC&quot;
from MSG_TYPES
where MSG_TYPE LIKE  ?  and
MSG_TYPE_DESC LIKE  ?  
and RECORD_STATUS = 'A'  
ORDER BY MSG_TYPE, MSG_TYPE_DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMesajTipi</parameter>
        <parameter prefix="" suffix="%">Page.txtAciklama</parameter>
    </parameters>
</popupdata>
