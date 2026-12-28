<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 
    EXT_MBR_ID, 
    EXT_MBR_TITLE, 
    FOP_EXT_ACC
FROM FAZ1ADM2.FOP_EXT_ACCS fea
WHERE 
    fea.RECORD_STATUS = 'A'
    AND fea.EXT_MBR_ID LIKE  ?
    AND fea.FOP_EXT_ACC LIKE  ? 
ORDER BY fea.EXT_MBR_ID, fea.EXT_MBR_TITLE
</sql>
    <parameters>
        <parameter prefix="%" suffix="%">Page.txtExtMbrId</parameter>
        <parameter prefix="%" suffix="%">Page.txtFopExtAcc</parameter>
    </parameters>
</popupdata>
