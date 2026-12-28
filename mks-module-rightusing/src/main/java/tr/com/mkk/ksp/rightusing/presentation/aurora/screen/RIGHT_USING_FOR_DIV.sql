<popupdata type="sql">
    <sql dataSource="MKKDS"> 
		select
		SRI.RU_REFNO as REF_NO,
		I.ISIN as ISIN,
		I.ISIN_DESC as ISIN_DESC,
		TO_CHAR(SRI.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE,
		TO_CHAR(SRI.TRANS_DATE,'YYYYMMDD') as TRANS_DATE,
		RUDIV.DIVIDENT_BRUT_RATIO as BRUT_ORAN ,
		RUDIV.DIVIDENT_RATIO as NET_ORAN,
		M.MBR_ID as MBR_ID
		from SEC_RU_INFOS sri,ISINS i,ISINS_MICS im,MEMBERS m,SEC_RU_INFO_DIVIDENT rudiv
		where SRI.RECORD_STATUS='A'
		and I.RECORD_STATUS='A'
		and IM.RECORD_STATUS='A'
		and M.RECORD_STATUS='A'
		and rudiv.RECORD_STATUS='A'
		and I.OBJID=IM.ISIN_OID
		and SRI.ISIN_MIC_OID=IM.OBJID
		and i.mbr_id_oid=m.objid
		and I.DET_CLASS_CODE='HS'
		and RUDIV.RU_INFOS_OID=SRI.OBJID
		and sri.op_stat in('OL','ON')
		and m.mbr_id LIKE ?
		and (sri.ru_refno= ?  OR ? IS NULL)
		and i.isin LIKE ?
		and (SRI.CAP_INC_DATE=TO_DATE(?, 'YYYYMMDD') OR ? IS NULL)
		order by TO_NUMBER(sri.ru_refno) desc
	</sql>
<parameters>
        <parameter prefix="" suffix="%">Page.ppMember</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
		<parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
		<parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
    </parameters>
</popupdata>