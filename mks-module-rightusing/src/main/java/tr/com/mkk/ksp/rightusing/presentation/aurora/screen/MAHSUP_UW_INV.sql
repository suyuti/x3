<popupdata type="sql">
    <sql dataSource="MKKDS">
select MUWI.MAHSUP_REF_NO as REF_NO, MEM.MBR_ID as UYE_KODU, ACC_MBR.MBR_ACC_NO as ACC_NO
from 
MAHSUP_UW_INVS MUWI,
ACCS_IN_MBRS ACC_MBR,
ISINS I,
SEC_ADDITIONAL_DEFS ADD_DEFS,
MEMBERS MEM,
MICS M
where
MUWI.INV_ACC_ID_OID = ACC_MBR.CSD_ACC_ID_OID(+) AND
MUWI.ISIN_OID = I.OBJID(+) AND
MUWI.ADD_DEF_CODE_OID = ADD_DEFS.OBJID(+) AND
MEM.OBJID=MUWI.MBR_ID_OID AND
M.OBJID = MUWI.MIC_OID AND
MUWI.RECORD_STATUS='A' AND
MUWI.MAHSUP_REF_NO LIKE  ? AND
MEM.MBR_ID LIKE  ? AND
M.MIC LIKE ? AND
(ACC_MBR.MBR_ACC_NO IS NULL OR ACC_MBR.MBR_ACC_NO LIKE ?) AND
(I.ISIN LIKE ? OR MUWI.ISIN_OID IS NULL) AND
(MUWI.ADD_DEF_CODE_OID IS NULL OR ADD_DEFS.ADD_DEF_CODE LIKE ?)
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="%">Page.txtMbrId</parameter>
        <parameter prefix="" suffix="%">Page.txtAccId</parameter>
        <parameter prefix="" suffix="%">Page.txtMic</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="%">Page.txtAddDef</parameter>
    </parameters>
</popupdata>
