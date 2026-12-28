<popupdata type="sql">
    <sql dataSource="MKKDS">
select  
ruInfo.RU_REFNO as REF_NO,
is_mi.EXCH_CODE,
is_mi.GROUP_CODE,
ISN.ISIN ISIN,
BISN.ISIN BEDELLI_ISIN,
RISN.ISIN RUCHAN_ISIN,
ruiwp.RU_RATIO KULLANIM_ORANI,
ruiwp.RU_PRICE KULLANIM_BEDELI,
m.MIC
from 
SEC_RU_INFOS ruInfo,
SEC_RU_INFO_WP ruiwp,
ISINS ISN,
ISINS BISN,
ISINS RISN,
ISINS_MICS IS_MI,
ISINS_MICS BIS_MI,
ISINS_MICS RIS_MI,
MICS m,
MEMBERS mem
where
(ruInfo.OP_STAT = 'OK' OR ruInfo.OP_STAT = 'OL') AND
ruInfo.OBJID = ruiwp.RU_INFOS_OID AND 
ruInfo.RU_REFNO LIKE  ?  AND
ruInfo.RECORD_STATUS = 'A' AND 
ruiwp.RECORD_STATUS = 'A' AND 
ISN.RECORD_STATUS = 'A' AND
BISN.RECORD_STATUS = 'A' AND
RISN.RECORD_STATUS = 'A' AND
IS_MI.RECORD_STATUS = 'A' AND
BIS_MI.RECORD_STATUS = 'A' AND
RIS_MI.RECORD_STATUS = 'A' AND
m.RECORD_STATUS = 'A' AND
IS_MI.objid = ruInfo.ISIN_MIC_OID AND
m.OBJID = IS_MI.MIC_OID AND
RIS_MI.OBJID = ruiwp.RU_RUCHAN_ISIN_MIC_OID AND
BIS_MI.OBJID = ruiwp.RU_ISIN_MIC_OID AND
ISN.objid = is_mi.isin_oid AND
RISN.objid = ris_mi.isin_oid AND
BISN.objid = bis_mi.isin_oid AND
mem.OBJID = ruInfo.MBR_ID_OID AND
(? != 'IH' OR mem.MBR_ID = ?)   AND
(ruiwp.RU_END_DATE &gt; sysdate OR (ruiwp.RU_END_DATE = trunc(sysdate) and (? = 'IH' or to_char(sysdate,'hh24miss') &lt; ruiwp.RU_END_TIME)))
order by TO_NUMBER(ruInfo.RU_REFNO) desc
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.lblMbrClass</parameter>
         <parameter prefix="" suffix="">Page.txtUyeKod</parameter>
        <parameter prefix="" suffix="">Page.lblMbrClass</parameter>
    </parameters>
</popupdata>
