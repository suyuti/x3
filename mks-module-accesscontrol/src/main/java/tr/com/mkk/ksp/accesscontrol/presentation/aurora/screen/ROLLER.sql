<popupdata type="sql">
    <sql dataSource="MKKDS">
select rol.rolecode as ROLKODU, 
	   rol.roledesc as ROLADI from 
(select distinct rolDef.ROLE_CODE as ROLECODE, rolDef.ROLE_DESC as ROLEDESC 
 from ROLE_DEFS rolDef , MBR_ROLE_DEFS mbDef, MEMBERS member 
 where member.MBR_ID =  ?  
 and mbDef.MBR_ID_OID = member.OBJID 
  and mbDef.ROLE_CODE_OID = rolDef.OBJID
 and rolDef.RECORD_STATUS = 'A' 
 and mbDef.RECORD_STATUS = 'A' 
 and member.RECORD_STATUS = 'A') rol 
where rol.rolecode LIKE ?  
and rol.roledesc LIKE  ?   
ORDER BY rol.rolecode
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.hblUyeKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtroladi</parameter>
        <parameter prefix="" suffix="%">Page.txtrolname</parameter>
    </parameters>
</popupdata>
