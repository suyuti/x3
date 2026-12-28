<popupdata type="sql" useBind="false">
    <sql dataSource="MKKDS"> 
select 
ACMBRS.MBR_ACC_NO AS HESAP_NO,INV.FIRST_NAME AS AD,INV.LAST_NAME AS SOYAD,
INV.GERCEK_TUZEL AS GERCEK,INV.TITLE AS TITLE,MBR.MBR_ID AS MEMBER_ID, INV.REGISTRY_NO SICIL, 
INV.FIRST_NAME || ' ' || INV.LAST_NAME || ' ' || INV.TITLE AS AD_SOYAD_UNVAN,
INV.TAX_NO VERGI_KIMLIK_NO, INV.MERNIS TC_KIMLIK_NO, ACMBRS.TITLE AIM_TITLE,
DECODE(INV.TAXPAYER_TYPE,'U',INV.TAX_NO,'L','','') AS TAX_NO,
DECODE(INV.TAXPAYER_TYPE,'U',INV.TAX_DEPT,'L','','') AS TAX_DEPT,
INV.TAXPAYER_TYPE AS TAXPAYER_TYPE,
INV.TAX_DEPT AS VERGI_DAIRESI
from 
ACCS_IN_MBRS ACMBRS,
MEMBERS MBR,
ACCOUNT_IDENTITIES ACID,
INVESTORS INV
WHERE 
    ACMBRS.MBR_ID_OID=MBR.OBJID 
    AND ACMBRS.CSD_ACC_ID_OID=ACID.CSD_ACC_ID_OID (+) 
    AND ACID.REGISTRY_NO_OID=INV.OBJID(+) 
    AND (MBR.MBR_ID = ? OR MBR.MBR_ID = ? )
    AND MBR_ACC_STAT='A' 
    AND 
    (
     (ACMBRS.MBR_ACC_NO =  ?)  
	 OR	(NVL(INV.FIRST_NAME,' ') =  TRIM(?)  AND NVL(INV.LAST_NAME,' ') =  TRIM(?)  )
	 OR	(NVL(INV.TITLE,' ') =  TRIM(?) )
	)
	AND NVL(INV.REGISTRY_NO,0) LIKE  ? 
	AND ACMBRS.RECORD_STATUS = 'A' 
	AND MBR.RECORD_STATUS = 'A' 
	AND INV.RECORD_STATUS (+)= 'A' 
	AND ACID.RECORD_STATUS (+)= 'A'
ORDER BY MBR.MBR_ID,ACMBRS.MBR_ACC_NO
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.PP_MKK_UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.MEMBER</parameter>
        <parameter prefix="" suffix="">Page.HESAP_NO</parameter>
        <parameter prefix="" suffix="">Page.AD</parameter>
        <parameter prefix="" suffix="">Page.SOYAD</parameter>
        <parameter prefix="" suffix="">Page.UNVAN</parameter>
        <parameter prefix="" suffix="%">Page.txtsicilno</parameter>
    </parameters>
</popupdata>
