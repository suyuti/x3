<popupdata type="sql">
    <sql dataSource="MKKDS">
/* OR16POPUP */
 SELECT
 TO_CHAR(ins.INST_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_TARIHI,
 ins.INST_ID AS MKK_OR_TALIMAT_ID,
 ins.INST_SEQ_NO AS MKK_OR_TALIMAT_SEQ_NO,
 insCode.INST_CODE AS MKK_OR_TALIMAT_KODU,
 ins.INST_STAT AS MKK_OR_TALIMAT_STATUS,
 mem1.MBR_ID AS MKK_OR_TALIMAT_FROM_MEMBER,
 acc1.MBR_ACC_NO AS MKK_OT_TALIMAT_FROM_ACCOUNT,
 sub1.SUB_ACC_CODE AS MKK_OT_TALIMAT_FROM_SUBACCOUNT,
 mem2.MBR_ID AS MKK_OR_TALIMAT_TO_MEMBER,
 acc2.MBR_ACC_NO AS MKK_OT_TALIMAT_TO_ACCOUNT,
 sub2.SUB_ACC_CODE AS MKK_OT_TALIMAT_TO_SUBACCOUNT,
 mic.MIC AS MKK_OR_TALIMAT_MIC,
 isin.ISIN AS MKK_OR_TALIMAT_ISIN,
 secAddDef.ADD_DEF_CODE AS MKK_OR_TALIMAT_EK,
 ins.AMOUNT AS MKK_OR_TALIMAT_TOPLAM, 
 ins.REMAINDER AS MKK_OR_TALIMAT_KALAN, 
 TO_CHAR(ins.VL_START_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_BASLANGIC,
 ins.VL_START_TIME AS MKK_OR_TALIMAT_START_TIME,
 TO_CHAR(ins.VL_END_DATE,'YYYYMMDD') AS MKK_OR_TALIMAT_BITIS,
 ins.VL_END_TIME AS MKK_OR_TALIMAT_END_TIME,
 insCode.INST_CODE_DESC AS MKK_OR_TALIMAT_ACIKLAMA,
 ins.priority AS MKK_OR_TALIMAT_ONCELIK,
 ins.OBJID AS MKK_OR_TALIMAT_OID,
 msg.MESSAGE_ID AS MKK_OR_TALIMAT_MESSAGE_ID,
 ins.MSG_SEQ_NO AS MKK_OR_TALIMAT_MESSAGE_SEQ_NO
 FROM INSTRUCTIONS ins,INST_CODES insCode,MEMBERS mem1,MEMBERS mem2,ACCS_IN_MBRS acc1,ACCS_IN_MBRS acc2
 &#x09;&#x09;,ISINS_MICS isinMics,ISINS isin,MICS mic,SUB_ACCOUNTS sub1,SUB_ACCOUNTS sub2,SEC_ADDITIONAL_DEFS secAddDef,MESSAGES msg
 WHERE 
	msg.record_status = 'A' 
AND	ins.MSG_ID_OID = msg.OBJID 
AND ins.INST_ID LIKE  ?   
AND ins.INST_SEQ_NO LIKE  ? 
AND ins.INST_STAT LIKE  ?
AND ins.INST_STAT <> 'OK'
AND ins.ADD_DEF_CODE_OID =  secAddDef.OBJID
AND ins.FROM_MBR_ID_OID = mem1.OBJID(+) 
AND ins.TO_MBR_ID_OID = mem2.OBJID(+)
AND ins.FROM_MBR_ID_OID = acc1.MBR_ID_OID(+) 
AND ins.FROM_CSD_ACC_ID_OID = acc1.CSD_ACC_ID_OID(+)
AND NVL(acc1.MBR_ACC_NO,' ') LIKE  ?
AND ins.TO_MBR_ID_OID = acc2.MBR_ID_OID(+) 
AND ins.TO_CSD_ACC_ID_OID = acc2.CSD_ACC_ID_OID(+)
AND NVL(acc2.MBR_ACC_NO,' ') LIKE  ?
AND ins.FROM_SUB_ACC_CODE_OID = sub1.OBJID
AND ins.TO_SUB_ACC_CODE_OID = sub2.OBJID
AND msg.RECEIVED_DATE = TO_DATE( ? ,'YYYYMMDD')
AND ins.INST_CODE_OID = insCode.OBJID
AND ins.ISIN_MIC_OID = isinMics.OBJID
AND isinMics.ISIN_OID = isin.OBJID
AND isinMics.MIC_OID = mic.OBJID
AND insCode.INST_CODE LIKE  ?
AND NVL(mem1.MBR_ID, ' ') LIKE  ?
AND NVL(mem2.MBR_ID, ' ') LIKE  ?
AND sub1.SUB_ACC_CODE LIKE  ?
AND sub2.SUB_ACC_CODE LIKE  ?
AND mic.MIC LIKE  ?
AND isin.ISIN LIKE  ?
AND ins.record_status = 'A'
AND msg.message_id=decode(?,null,msg.message_id,to_number(?))
AND ins.msg_seq_no=decode(?,null,ins.msg_seq_no,to_number(?))
ORDER BY ins.INST_DATE ASC,ins.INST_ID ASC,ins.INST_SEQ_NO ASC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_ID</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_SEQ</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_STAT</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_FROM_ACCOUNT</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_TO_ACCOUNT</parameter>
        <parameter prefix="" suffix="">Page.MKK_OR_TALIMAT_DATE</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_KODU</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_FROM_MEMBER</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_TO_MEMBER</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_FROM_SUB</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_TO_SUB</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_MIC</parameter>
        <parameter prefix="" suffix="%">Page.MKK_OR_TALIMAT_ISIN</parameter>
        <parameter prefix="" suffix="">Page.MKK_OR_TALIMAT_MSG_ID</parameter>        
        <parameter prefix="" suffix="">Page.MKK_OR_TALIMAT_MSG_ID</parameter>        
        <parameter prefix="" suffix="">Page.MKK_OR_TALIMAT_MSG_SEQ_NO</parameter>        
        <parameter prefix="" suffix="">Page.MKK_OR_TALIMAT_MSG_SEQ_NO</parameter>        
    </parameters>
</popupdata>
