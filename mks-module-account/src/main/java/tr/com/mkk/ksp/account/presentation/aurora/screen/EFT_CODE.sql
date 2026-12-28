<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 	BANK_CODE, 
		BANK_NAME,
		'' AS BLANK
FROM 	BANKS 
WHERE 	BANK_CODE LIKE ?  AND
		BANK_NAME LIKE ? AND
		RECORD_STATUS = 'A' 
ORDER BY BANK_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.EFT_KODU</parameter>
        <parameter prefix="" suffix="%">Page.EFT_ADI</parameter>
    </parameters>
</popupdata>
