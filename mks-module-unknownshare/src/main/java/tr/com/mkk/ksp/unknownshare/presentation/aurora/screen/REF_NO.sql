<popupdata type="sql">
    <sql dataSource="MKKDS">
select TRANSFORM_REF_NO as REF_NO, 
(select ISIN from ISINS where OBJID=(select ISIN_OID from ISINS_MICS where ISINS_MICS.OBJID=ISIN_MIC_OID)) as ISIN, 
(select ISIN from ISINS where OBJID=(select ISIN_OID from ISINS_MICS where ISINS_MICS.OBJID=OLD_ISIN_MIC_OID)) as OLD_ISIN, 
(select ADD_DEF_CODE from SEC_ADDITIONAL_DEFS where SEC_ADDITIONAL_DEFS.OBJID=ADD_DEF_CODE_OID) as NEW_ADD_DEF, 
(select ADD_DEF_CODE from SEC_ADDITIONAL_DEFS where SEC_ADDITIONAL_DEFS.OBJID=OLD_ADD_DEF_CODE_OID) as OLD_ADD_DEF, 
AMOUNT as AMOUNT 
from ADD_DEF_CODE_TRANS 
where OP_STAT = 'GR' 
and RECORD_STATUS = 'A' 
order by TRANSFORM_REF_NO
</sql>
    <parameters/>
</popupdata>
