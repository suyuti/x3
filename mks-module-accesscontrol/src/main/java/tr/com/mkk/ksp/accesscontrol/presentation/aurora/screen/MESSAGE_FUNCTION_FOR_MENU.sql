<popupdata type="sql">
    <sql dataSource="MKKDS">
select MF.OBJID as OID, MT.MSG_TYPE as &quot;TYPE&quot;, MF.MSG_FUNCTION as &quot;CODE&quot;, MF.FUNC_DESC as &quot;DESC&quot;
from MSG_TYPES MT, MSG_FUNCTIONS MF 
where (MT.MSG_TYPE =  'PG' or MT.MSG_TYPE =  ?) 
and MF.MSG_FUNCTION LIKE  ? 
and MF.FUNC_DESC LIKE  ?  
and MF.RECORD_STATUS = 'A' 
and not exists (select 1 from MKK_MENU_PAGES MP where MP.MSG_TYPE = MT.MSG_TYPE and MP.MSG_PURPOSE = MF.MSG_FUNCTION and MP.RECORD_STATUS = 'A' )  
and MF.MSG_TYPE_OID = MT.OBJID
ORDER BY MSG_TYPE, MSG_TYPE_DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMesajType</parameter>
        <parameter prefix="" suffix="%">Page.txtMesajIslevi</parameter>
        <parameter prefix="" suffix="%">Page.txtAciklama</parameter>
    </parameters>
</popupdata>
