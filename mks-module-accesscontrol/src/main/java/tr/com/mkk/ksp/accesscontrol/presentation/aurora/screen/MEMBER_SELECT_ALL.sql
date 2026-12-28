<popupdata type="sql" >
    <sql dataSource="MKKDS">
select b.MBR_ID AS UYEKODU, b.TITLE AS UYEADI  
from (select MEMBERS.MBR_ID as MBR_ID, MEMBERS.TITLE as TITLE from MEMBERS , 
(select /*+index(mua FK_MBR_USER_AUTH_I4) */ distinct mua.AUTH_FOR_MBR_ID_OID as mbroid from MBR_USER_AUTH mua ,
MBR_USERS where  mua.MBR_USERCODE_OID = MBR_USERS.OBJID 
 and (MBR_USERS.MBR_USERCODE =  ? or 'ALL' = ?)
and MBR_USERS.RECORD_STATUS='A'
and mua.RECORD_STATUS='A') a 
 where MEMBERS.OBJID = a.mbroid
and MEMBERS.RECORD_STATUS='A') b 
 where b.MBR_ID LIKE  ? 
 and b.TITLE LIKE  ? 
 order by b.MBR_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.lblusercode</parameter>
             <parameter prefix="" suffix="">Page.lblSelectionType</parameter>
       <parameter prefix="" suffix="%">Page.txtuyekod</parameter>
        <parameter prefix="" suffix="%">Page.txtuyename</parameter>
    </parameters>
</popupdata>