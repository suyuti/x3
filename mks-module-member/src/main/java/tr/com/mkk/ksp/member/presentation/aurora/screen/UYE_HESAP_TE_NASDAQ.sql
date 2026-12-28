<popupdata type="sql">
    <sql dataSource="MKKDS"> 
SELECT /*+ index(aim I_ACCSINMBR_CSDACCID) */ 
	  M.MBR_ID as MBR_ID,
      AIM.MBR_ACC_NO as ACC_NO
  FROM ACCS_IN_MBRS AIM,
       ACCOUNT_CLASSES ACC,
       ACCOUNTS A,
       MEMBERS M
 WHERE     M.OBJID = AIM.MBR_ID_OID
       AND AIM.CSD_ACC_ID_OID = A.OBJID
       AND A.ACC_CLASS_OID = ACC.OBJID
       AND ( ACC.ACC_CLASS = ? AND '4' <>?  OR (ACC.ACC_CLASS = ? AND AIM.MBR_ACC_NO = 'DEFS' ) )
       AND M.MBR_ID = ?
       AND AIM.RECORD_STATUS = 'A'
       AND M.RECORD_STATUS = 'A'
       AND ACC.RECORD_STATUS = 'A'
       AND A.RECORD_STATUS = 'A'

</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.HESAP_SINIFI</parameter>
        <parameter prefix="" suffix="">Page.HESAP_SINIFI</parameter>
        <parameter prefix="" suffix="">Page.HESAP_SINIFI</parameter>
        <parameter prefix="" suffix="">Page.UYE_KODU</parameter>
    </parameters>
</popupdata>
