<popupdata type="sql">
<sql dataSource="MKKDS">
    
 SELECT 
 portf.PORTFOLIO_CODE PORTFOLIO_CODE,
 portf.PORTFOLIO_DESC PORTFOLIO_DESC
 FROM 
 MBR_PORTFOLIOS portf, 
 MEMBERS mem
 WHERE 
 mem.MBR_ID LIKE ?  
 and 
 UPPER(portf.PORTFOLIO_CODE) LIKE UPPER(?)
 and 
 portf.RECORD_STATUS = 'A' and mem.RECORD_STATUS = 'A'
 and portf.MBR_ID_OID = mem.OBJID 
</sql>
    <parameters>
     	<parameter prefix="" suffix="">Page.hblUyeKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtPortfoyKodu</parameter>
    </parameters>
</popupdata>
