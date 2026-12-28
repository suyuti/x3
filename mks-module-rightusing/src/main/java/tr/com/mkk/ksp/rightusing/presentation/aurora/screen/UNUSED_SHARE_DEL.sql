<popupdata type="sql">
    <sql dataSource="MKKDS">
select USD.UNUSED_DEL_REFNO as REF_NO, 
MEM.MBR_ID as MBR_ID, 
I.ISIN as ISIN, 
ADD_DEFS.ADD_DEF_CODE as ADD_DEF, 
USD.AMOUNT as BAKIYE,
MEM.TITLE as MBR_TITLE, 
M.MIC as MIC_ADI, 
M.INSTITUTION as MIC_KODU, 
I.ISIN_DESC as ISIN_ACIKLAMA,
USD.AMOUNT
from 
MEMBERS MEM,
UNUSED_SHARE_DELS USD,
ISINS I,
MICS M,
ISINS_MICS IM,
SEC_ADDITIONAL_DEFS ADD_DEFS
where
IM.ISIN_OID = I.OBJID AND
IM.MIC_OID = M.OBJID AND 
MEM.OBJID=USD.MBR_ID_OID AND 
IM.OBJID=USD.ISIN_MIC_OID AND
ADD_DEFS.OBJID=USD.ADD_DEF_CODE_OID AND
USD.RECORD_STATUS='A' AND
USD.UNUSED_DEL_REFNO LIKE  ?  AND
MEM.MBR_ID LIKE  ?  AND
ADD_DEFS.ADD_DEF_CODE LIKE  ?  AND
I.ISIN LIKE  ? 
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="%">Page.txtMbrId</parameter>
        <parameter prefix="" suffix="%">Page.txtAddDef</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
    </parameters>
</popupdata>