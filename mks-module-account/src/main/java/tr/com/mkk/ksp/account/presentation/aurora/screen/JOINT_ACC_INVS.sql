<popupdata type="sql">
    <sql dataSource="MKKDS">
		select 
		   i.OBJID REG_NO_OID ,
		   i.REGISTRY_NO,		
		   TRIM(i.FIRST_NAME || ' ' ||i.LAST_NAME || ' ' || i.TITLE) AD_SOYAD_UNVAN,
		   i.MERNIS,
		   i.TAX_NO,
		   aim.MBR_ACC_NO,
		   mbr.MBR_ID
		from
			members mbr,
			accs_in_mbrs aim,
			account_identities ai,
			investors i 
		where
			 mbr.OBJID = aim.MBR_ID_OID
			 AND ai.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID
			 AND i.OBJID = ai.REGISTRY_NO_OID
			 AND mbr.RECORD_STATUS='A'
			 AND i.RECORD_STATUS='A'
			 AND aim.RECORD_STATUS='A'
			 AND ai.RECORD_STATUS='A'
			 AND mbr.MBR_ID = ?
			 AND aim.MBR_ACC_NO = ?
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
        <parameter prefix="" suffix="">Page.HESAP_NO</parameter>
    </parameters>
</popupdata>
