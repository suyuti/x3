<popupdata type="sql" useBind="true">
    <sql dataSource="MKKDS">
      select a.* from
      (select distinct pd.PROMOTION_REFERENCE as REFERENCE,  isin.isin as ISIN, isin.isin_desc as isin_desc,
         to_char(pd.REQUEST_START_DATE, 'DD.MM.YYYY HH24:MI:SS') as REQUEST_START_DATE,
         to_char(pd.REQUEST_END_DATE, 'DD.MM.YYYY HH24:MI:SS') as REQUEST_END_DATE,
         promotion_type promo_type, decode(pd.promotion_type,'I','IADE','B','BONUS') as promo_desc
         from PROMOTION_DEFS pd, ISINS isin, ISINS_MICS im, MEMBERS mbr
      where pd.record_status = 'A'
      and isin.record_status = 'A'
      and im.record_status = 'A'
      and ISIN.OBJID = IM.ISIN_OID
      and IM.OBJID = pd.isin_mic_oid
      and ISIN.ISIN LIKE nvl(?, '%')
      and ((trunc(pd.REQUEST_START_DATE) <= trunc(SYSDATE)) or 0=?)
      and ((trunc(pd.REQUEST_END_DATE) >= trunc(SYSDATE)) or 0=?)
      and ( mbr.MBR_ID = ? or 0=?)
      and mbr.OBJID(+) = pd.ISSUER_MBR_ID_OID
      and pd.PROMOTION_REFERENCE LIKE nvl(?,'%')
      and pd.OP_STAT not in('IP','SG','GG','IG','SO')) a
      order by a.isin, a.REQUEST_END_DATE, a.REQUEST_START_DATE    
  </sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppISIN</parameter>
        <parameter prefix="" suffix="">Page.txtRegStartDateControl</parameter>
        <parameter prefix="" suffix="">Page.txtRegEndDateControl</parameter>
        <parameter prefix="" suffix="">Page.txtMbrId</parameter>
        <parameter prefix="0" suffix="">Page.txtMbrIdControl</parameter>
        <parameter prefix="" suffix="%">Page.txtPromoRef</parameter>    
    </parameters>
</popupdata>