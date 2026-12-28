<popupdata type="sql">
    <sql dataSource="MKKDS">
select MF.OBJID as OID, MT.MSG_TYPE as &quot;TYPE&quot;, MF.MSG_FUNCTION as &quot;CODE&quot;, MF.FUNC_DESC as &quot;DESC&quot;
from MSG_TYPES MT, MSG_FUNCTIONS MF
where MT.MSG_TYPE LIKE  ?  
and MF.MSG_FUNCTION LIKE  ?  
and MF.FUNC_DESC LIKE  ?  
and MF.RECORD_STATUS = 'A'  
and MF.MSG_TYPE_OID = MT.OBJID
and MF.MSG_TYPE_OID != 'RRR'
ORDER BY MSG_TYPE, MSG_TYPE_DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMesajType</parameter>
        <parameter prefix="" suffix="%">Page.txtMesajIslevi</parameter>
        <parameter prefix="" suffix="%">Page.txtAciklama</parameter>
    </parameters>
</popupdata>
