<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT inv.registry_no mkk_sicil_no,
  		 d.cmb_ban_adj_no spk_karar_no,
  		 mics.mic,
  		 bantype.ban_type yasak_tipi,
       	 TO_CHAR (d.ban_start_date, 'YYYYMMDD') yasak_baslangic,
       	 TO_CHAR (d.ban_end_date, 'YYYYMMDD') yasak_bitis,
       	 d.mernis mernis,
       	 d.first_name ad,
       	 d.last_name soyad,
       	 d.mother_name ana_adi,
         d.father_name baba_adi,
         TO_CHAR (d.birth_date, 'YYYYMMDD') dogum_tarihi, 
         d.title unvan,
         isins.isin suca_konu_kiymet,d.objid objid,bantype.ban_type yasak_tipi_aciklama
  FROM isins,
       mics,
       isins_mics isinmic,
       exchange_bans d,
       investors inv,
       exchange_ban_types bantype
 WHERE     isinmic.objid(+) = d.isin_mic_oid
       AND bantype.objid = d.ban_type_oid
       AND isins.objid(+) = isinmic.isin_oid
       AND mics.objid(+) = isinmic.mic_oid
       AND d.registry_no_oid = inv.objid
       AND d.OBJID NOT IN (SELECT DISTINCT ban_no_oid
				           FROM exchange_ban_updates a
				           WHERE a.op_stat  IN ('GR','KR')
						  		 and a.record_status='A')
       AND isins.record_status(+) = 'A'
       AND mics.record_status(+) = 'A'
       AND isinmic.record_status(+) = 'A'
       AND d.record_status = 'A'
       AND inv.record_status = 'A'
       AND d.ban_op_stat = 'Y'
       AND d.op_stat = 'ON'
       AND inv.registry_no like  NVL(?,'%')
       AND ((? IS NULL) OR (d.mernis like NVL(?,'%')))
       AND ((? IS NULL)OR d.first_name like NVL(?,'%'))
       AND ((? IS NULL)OR d.last_name like NVL(?,'%'))
       AND ((? IS NULL)OR (d.title like NVL(?,'%')))
    UNION
    SELECT null mkk_sicil_no,
  		 d.cmb_ban_adj_no spk_karar_no,
  		 mics.mic,
  		 bantype.ban_type yasak_tipi,
       	 TO_CHAR (d.ban_start_date, 'YYYYMMDD') yasak_baslangic,
       	 TO_CHAR (d.ban_end_date, 'YYYYMMDD') yasak_bitis,
       	 d.mernis mernis,
       	 d.first_name ad,
       	 d.last_name soyad,
       	 d.mother_name ana_adi,
         d.father_name baba_adi,
         TO_CHAR (d.birth_date, 'YYYYMMDD') dogum_tarihi, 
         d.title unvan,
         isins.isin suca_konu_kiymet,d.objid objid,bantype.ban_type yasak_tipi_aciklama
  FROM isins,
       mics,
       isins_mics isinmic,
       exchange_bans d,
       exchange_ban_types bantype
 WHERE     isinmic.objid(+) = d.isin_mic_oid
       AND bantype.objid = d.ban_type_oid
       AND isins.objid(+) = isinmic.isin_oid
       AND mics.objid(+) = isinmic.mic_oid
       AND d.OBJID NOT IN (SELECT DISTINCT ban_no_oid
				           FROM exchange_ban_updates a
				           WHERE a.op_stat  IN ('GR','KR')
						  		 and a.record_status='A')
       AND isins.record_status(+) = 'A'
       AND mics.record_status(+) = 'A'
       AND isinmic.record_status(+) = 'A'
       AND d.record_status = 'A'
       AND d.ban_op_stat = 'Y'
       AND d.op_stat = 'ON'
       AND ((? IS NULL) OR (d.mernis like NVL(?,'%')))
       AND ((? IS NULL)OR d.first_name like NVL(?,'%'))
       AND ((? IS NULL)OR d.last_name like NVL(?,'%'))
       AND ((? IS NULL)OR (d.title like NVL(?,'%')))
       AND d.REGISTRY_NO_OID is null
       AND ? is null
	</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtMkkSicilNo</parameter>
        <parameter prefix="" suffix="">Page.txtKimlikNo</parameter>
        <parameter prefix="" suffix="">Page.txtKimlikNo</parameter>
        <parameter prefix="" suffix="">Page.txtAd</parameter>
        <parameter prefix="" suffix="">Page.txtAd</parameter>
        <parameter prefix="" suffix="">Page.txtSoyad</parameter>
        <parameter prefix="" suffix="">Page.txtSoyad</parameter>
        <parameter prefix="" suffix="">Page.txtUnvan</parameter>
        <parameter prefix="" suffix="">Page.txtUnvan</parameter>
        <parameter prefix="" suffix="">Page.txtKimlikNo</parameter>
        <parameter prefix="" suffix="">Page.txtKimlikNo</parameter>
        <parameter prefix="" suffix="">Page.txtAd</parameter>
        <parameter prefix="" suffix="">Page.txtAd</parameter>
        <parameter prefix="" suffix="">Page.txtSoyad</parameter>
        <parameter prefix="" suffix="">Page.txtSoyad</parameter>
        <parameter prefix="" suffix="">Page.txtUnvan</parameter>
        <parameter prefix="" suffix="">Page.txtUnvan</parameter>
        <parameter prefix="" suffix="">Page.txtMkkSicilNo</parameter>
    </parameters>
</popupdata>