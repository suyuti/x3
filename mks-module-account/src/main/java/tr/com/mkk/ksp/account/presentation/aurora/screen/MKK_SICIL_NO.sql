<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 
   INV.REGISTRY_NO 	AS REGISTRY_NO, 
   INV.MERNIS 		AS MERNIS,
   INV.TAX_NO 		AS TAX_NO,
   INV.FIRST_NAME 	AS FIRST_NAME, 
   INV.LAST_NAME 	AS LAST_NAME,
   INV.TITLE 		AS TITLE, 
   INV.FOREIGN_FLG 	AS FOREIGN_FLAG,
   INV.GERCEK_TUZEL AS GERCEK_TUZEL,
   INV.TAXPAYER_TYPE AS TAXPAYER_TYPE,
   INV.ID_SERIAL_NO AS ID_SERINO,
   INV.GENDER 		AS GENDER, 
   INV.FATHER_NAME 	AS FATHER_NAME,
   INV.MOTHER_NAME 	AS MOTHER_NAME, 
   to_char(INV.BIRTH_DATE,'YYYYMMDD') 	AS BIRTH_DATE, 
   INV.BIRTH_PLACE 	AS BIRTH_PLACE,
   INV.LEI 		AS SWIFT, 
   INV.TAX_DEPT		AS TAX_DEPT,
   (SELECT SECTOR_CODE FROM SECTORS WHERE SECTORS.OBJID=INV.SECTOR_CODE_OID) AS SECTOR_CODE,
   (SELECT SUB_SECTOR_CODE FROM SUB_SECTORS WHERE SUB_SECTORS.OBJID=INV.SUB_SECTOR_CODE_OID) AS SUB_SECTOR_CODE,
   (SELECT COUNTRY_CODE FROM COUNTRIES WHERE COUNTRIES.OBJID=INV.COUNTRY_CODE_OID) AS COUNTRY_CODE,
   INV.OBJID   AS REG_NO_OID,
   TRIM(INV.FIRST_NAME || ' ' ||INV.LAST_NAME || ' ' ||INV.TITLE) AS AD_SOYAD_UNVAN
FROM   INVESTORS INV 
WHERE 
	    INV.RECORD_STATUS = 'A'
    AND INV.INV_STAT != 'N'
	AND 
	(
	    (INV.REGISTRY_NO = ? AND INV.FIRST_NAME = TRIM( ? ) AND INV.LAST_NAME =  TRIM( ? ) ) 
		OR
		 (INV.REGISTRY_NO =  ?  AND INV.TITLE =  TRIM( ? ) )
		OR
		(INV.MERNIS =  ?  AND INV.FIRST_NAME =  TRIM( ? ) AND INV.LAST_NAME =  TRIM( ? ) ) 
		OR
		(INV.TAX_NO =  ?  AND INV.FIRST_NAME =  TRIM( ? ) AND INV.LAST_NAME =  TRIM( ? ) ) 
		OR
		(INV.TAX_NO =  ?  AND INV.TITLE =  TRIM( ? ) ) 
	)        
ORDER BY  INV.FIRST_NAME, INV.LAST_NAME, INV.TITLE 
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.MKK_SICIL_NO</parameter>
        <parameter prefix="" suffix="">Page.AD</parameter>
        <parameter prefix="" suffix="">Page.SOYAD</parameter>
        <parameter prefix="" suffix="">Page.MKK_SICIL_NO</parameter>
        <parameter prefix="" suffix="">Page.UNVAN</parameter>
        <parameter prefix="" suffix="">Page.MERNIS_NO</parameter>
        <parameter prefix="" suffix="">Page.AD</parameter>
        <parameter prefix="" suffix="">Page.SOYAD</parameter>
        <parameter prefix="" suffix="">Page.VERGI_KIMLIK_NO</parameter>
        <parameter prefix="" suffix="">Page.AD</parameter>
        <parameter prefix="" suffix="">Page.SOYAD</parameter>
        <parameter prefix="" suffix="">Page.VERGI_KIMLIK_NO</parameter>
        <parameter prefix="" suffix="">Page.UNVAN</parameter>
    </parameters>
</popupdata>
