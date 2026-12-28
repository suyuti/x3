<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT NT.TEMPLATE_CODE AS TEMPLATE_CODE, 
        NT.TEMPLATE_DESC AS TEMPLATE_DESC, 
        NT.OBJID AS OBJID
 FROM NOTIF_TEMPLATES NT, MSG_TYPES MT, MSG_FUNCTIONS MF
 WHERE NT.MSG_FUNCTION_OID = MF.OBJID(+)
   AND MF.MSG_TYPE_OID = MT.OBJID(+)
   AND NT.RECORD_STATUS = 'A'
   AND TEMPLATE_CODE LIKE  ? 
   AND NVL(TEMPLATE_DESC,' ') LIKE  ? 
   AND NVL(MT.MSG_TYPE,' ') LIKE  ? 
   AND NVL(MF.MSG_FUNCTION,' ') LIKE  ? 
 ORDER BY TEMPLATE_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtTemplateCode</parameter>
        <parameter prefix="" suffix="%">Page.txtTemplateDesc</parameter>
        <parameter prefix="" suffix="%">Page.cmbMsgKod</parameter>
        <parameter prefix="" suffix="%">Page.cmbMsgFunc</parameter>
    </parameters>
</popupdata>
