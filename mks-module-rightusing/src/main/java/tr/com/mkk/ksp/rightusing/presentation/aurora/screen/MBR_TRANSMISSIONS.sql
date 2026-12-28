<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   MT.REQUEST_NO TALEP_NO, MBR1.MBR_ID UYE1, MBR1.TITLE UYE_UNVAN1,
         AIM1.MBR_ACC_NO HESAP1, MBR2.MBR_ID UYE2, MBR2.TITLE UYE_UNVAN2,
         MT.CUSTOMER_NO KARSI_MUSTERI_NO, ISN.ISIN HISSE_ISIN, MT.OP_STAT DURUM_KODU
  FROM   MBR_TRANSMISSIONS mt, ISINS isn, ISINS_MICS im,
         MEMBERS mbr1, MEMBERS mbr2, ACCS_IN_MBRS aim1
 WHERE       MT.RECORD_STATUS = 'A'
         AND ISN.RECORD_STATUS = 'A'
         AND IM.RECORD_STATUS = 'A'
         AND MBR1.RECORD_STATUS = 'A'
         AND MBR2.RECORD_STATUS = 'A'
         AND AIM1.RECORD_STATUS = 'A'
         AND MT.ISIN_MIC_OID = IM.OBJID
         AND IM.ISIN_OID = ISN.OBJID
         AND AIM1.CSD_ACC_ID_OID = MT.SDR_CSD_ACC_ID_OID
         AND MT.SDR_MBR_ID_OID = MBR1.OBJID
         AND MT.RCV_MBR_ID_OID = MBR2.OBJID
         and MBR1.MBR_ID LIKE NVL(?,'%')
         and MT.REQUEST_NO LIKE NVL(?,'%')
         and AIM1.MBR_ACC_NO LIKE NVL(?,'%')
         and MT.OP_STAT IN ('TMO','IAO')
ORDER BY   MT.CREATION_DATE DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.UYE1</parameter>
        <parameter prefix="" suffix="">Page.TALEP_NO</parameter>
        <parameter prefix="" suffix="">Page.HESAP1</parameter>
    </parameters>
</popupdata>
