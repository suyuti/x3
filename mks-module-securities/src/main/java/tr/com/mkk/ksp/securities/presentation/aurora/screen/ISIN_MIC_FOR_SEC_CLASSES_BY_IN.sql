<popupdata type="sql">
    <sql dataSource="MKKDS">
select a.isin AS ISIN_KODU, a.mic AS MIC_KODU, a.tanim AS ISIN_ADI , a.inst AS MIC_NAME, a.mbr AS MBR_ID, a.mbrtitle AS MBR_TITLE , a.isin_mic_oid , a.CAPITAL , a.VOTING_RIGHT_VALUE from
( SELECT ISINS.ISIN as isin,MICS.MIC as mic , ISINS.ISIN_DESC as tanim, MICS.INSTITUTION as inst , MEMBERS.MBR_ID as mbr, MEMBERS.TITLE as mbrtitle, ISINS_MICS.objid as isin_mic_oid, isins.CAPITAL as CAPITAL, isins.NOMINAL_RATIO as VOTING_RIGHT_VALUE 
 FROM ISINS, MICS, ISINS_MICS, MEMBERS
 WHERE ISINS_MICS.ISIN_OID = ISINS.OBJID and
 ISINS_MICS.MIC_OID = MICS.OBJID and 
 ISINS.ISIN LIKE  ?  and ISINS.ISIN_DESC LIKE  ?  and ISINS_MICS.SEC_STAT LIKE  NVL(?,'%') and 
 MICS.MIC LIKE  ?  and MICS.INSTITUTION LIKE  ?  and ISINS.RECORD_STATUS = 'A'  
 and MICS.RECORD_STATUS = 'A'  
 and ISINS_MICS.RECORD_STATUS = 'A' 
 and MEMBERS.OBJID = ISINS.MBR_ID_OID 
 and (ISINS_MICS.GROUP_CODE like  ?  or ISINS_MICS.GROUP_CODE is null)
 and (ISINS_MICS.GROUP_CODE != nvl(?,'0')  or ISINS_MICS.GROUP_CODE is null)
 and ISINS.DET_CLASS_CODE IN (?)
 and ('0'=? or (ISINS.NOMINAL_RATIO is null))
 and ('0'=? or (ISINS.NOMINAL_RATIO is not null))
 ORDER BY ISIN , GROUP_CODE) a where a.mbr LIKE  NVL(?,'%')
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="">Page.cmbSecStat</parameter>
        <parameter prefix="" suffix="%">Page.txtmickod</parameter>
        <parameter prefix="" suffix="%">Page.txtmicname</parameter>
        <parameter prefix="" suffix="%">Page.txtGroupCode</parameter>
        <parameter prefix="" suffix="">Page.txtNotGroupCode</parameter>
        <parameter prefix="" suffix="" type="inClause">Page.txtDetClassCode</parameter>
        <parameter prefix="" suffix="">Page.txtNominalNullFlag</parameter>
        <parameter prefix="" suffix="">Page.txtNominalNotNullFlag</parameter>
        <parameter prefix="" suffix="">Page.txtMbrId</parameter>
    </parameters>
</popupdata>
