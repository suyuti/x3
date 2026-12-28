<popupdata type="sql" useBind="true">
    <sql dataSource="MKKDS">
/* USER_CODE_QUERY */
    SELECT
DISTINCT
A.USERCODE, 
A.ADI, 
A.SOYADI, 
A.MEMBERID,
ADI_SOYADI, 
A.MEM_TITLE
FROM
(
 SELECT 
 a.MBR_USERCODE as USERCODE, 
 a.FIRST_NAME as ADI, 
 a.LAST_NAME as SOYADI, 
 mem.MBR_ID as MEMBERID,
 a.FIRST_NAME||' '|| a.LAST_NAME as ADI_SOYADI,
 mem.TITLE as MEM_TITLE
 FROM 
 MBR_USERS a , MEMBERS mem  
 WHERE  
	 a.RECORD_STATUS = 'A' and
	 mem.RECORD_STATUS = 'A' and
	 a.OP_STAT != 'X' and
	 a.MBR_ID_OID = mem.OBJID and
	 a.MBR_USERCODE LIKE ? and
	 mem.MBR_ID LIKE ? and	
  	 nvl(a.FIRST_NAME, ' ') LIKE  ?  and
  	 nvl(a.LAST_NAME, ' ') LIKE  ?    
UNION ALL
SELECT
 a.MBR_USERCODE as USERCODE, 
 a.FIRST_NAME as ADI, 
 a.LAST_NAME as SOYADI,
 mem2.MBR_ID as MEMBERID,
 a.FIRST_NAME||' '|| a.LAST_NAME as ADI_SOYADI, 
 mem2.TITLE as MEM_TITLE
  FROM 
 MBR_USERS a,MBR_USER_AUTH MUA,MEMBERS mem1, MEMBERS mem2
 WHERE
	 a.RECORD_STATUS = 'A' and
	 a.OP_STAT != 'X' and
	 mem1.RECORD_STATUS = 'A' and
	 mem2.RECORD_STATUS = 'A' and
     MUA.RECORD_STATUS='A' AND
     a.MBR_ID_OID = mem2.OBJID and
	 MUA.MBR_USERCODE_OID=a.OBJID and
	 mua.AUTH_FOR_MBR_ID_OID=mem1.objid and
	 a.MBR_USERCODE LIKE ? and
	 mem1.MBR_ID LIKE ? and
  	 nvl(a.FIRST_NAME, ' ') LIKE  ?  and
  	 nvl(a.LAST_NAME, ' ') LIKE  ?  and 	  
	 (? != '6' and ? != '8' and ? != '5' and ? != '7')	
) A
order by
 A.USERCODE
</sql>
<parameters>    
	<parameter prefix=""  suffix="%">Page.txtusercode</parameter> 
	<parameter prefix=""  suffix="" >Page.txtKurumKoduHidden</parameter>    
    <parameter prefix="%" suffix="%">Page.txtAdi</parameter>
    <parameter prefix=""  suffix="%">Page.txtSoyadi</parameter>
	<parameter prefix=""  suffix="%">Page.txtusercode</parameter>    
	<parameter prefix=""  suffix="" >Page.txtKurumKoduHidden</parameter>
    <parameter prefix=""  suffix="%">Page.txtAdi</parameter>
    <parameter prefix=""  suffix="%">Page.txtSoyadi</parameter>	
	<parameter prefix=""  suffix="" >Page.lbluserType</parameter>
	<parameter prefix=""  suffix="" >Page.lbluserType</parameter>
	<parameter prefix=""  suffix="" >Page.lbluserType</parameter>
	<parameter prefix=""  suffix="" >Page.lbluserType</parameter>
</parameters>
</popupdata>      