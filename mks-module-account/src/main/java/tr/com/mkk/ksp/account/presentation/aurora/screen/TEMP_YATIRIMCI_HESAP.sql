<popupdata type="sql">
    <sql dataSource="MKKDS"> 
SELECT
TAIM.MBR_ACC_NO AS HESAP_NO,
TI.FIRST_NAME AS AD,
TI.LAST_NAME AS SOYAD,
TI.GERCEK_TUZEL AS GERCEK,
TI.TITLE AS TITLE,
TAIM.MBR_ID AS MEMBER_ID, 
TI.REGISTRY_NO SICIL, 
TI.FIRST_NAME || ' ' || TI.LAST_NAME || ' ' || TI.TITLE AS AD_SOYAD_UNVAN
FROM
TEMP_ACCS_IN_MBRS TAIM,
TEMP_INVESTORS TI
WHERE 
    TAIM.OBJID = TI.TEMP_ACC_ID_OID AND
	TAIM.RECORD_STATUS = 'A' AND
	TI.RECORD_STATUS = 'A' AND 
	( ?  IS NULL OR TAIM.MBR_ID =  ? )  AND
    TAIM.MBR_ACC_NO LIKE  ?  AND
NVL(TI.FIRST_NAME,' ') LIKE  ?  AND
NVL(TI.LAST_NAME,' ') LIKE  ?  AND 
NVL(TAIM.MBR_ID,' ') LIKE  ?  AND
NVL(TI.TITLE,' ') LIKE  ?  AND
NVL(TI.REGISTRY_NO,0) LIKE  ? 
ORDER BY TAIM.MBR_ID, TAIM.MBR_ACC_NO
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.PP_MKK_UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.PP_MKK_UYE_KODU</parameter>
        <parameter prefix="" suffix="%">Page.HESAP_NO</parameter>
        <parameter prefix="" suffix="%">Page.AD</parameter>
        <parameter prefix="" suffix="%">Page.SOYAD</parameter>
        <parameter prefix="" suffix="%">Page.MEMBER</parameter>
        <parameter prefix="" suffix="%">Page.UNVAN</parameter>
        <parameter prefix="" suffix="%">Page.txtsicilno</parameter>
    </parameters>
</popupdata>
