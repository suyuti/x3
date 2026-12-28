<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   ECB.BRANCH_CODE AS BRANCH_CODE, ECB.BRANCH_NAME AS BRANCH_NAME, MEM.MBR_ID AS MBR_ID
    FROM EC_BRANCHES ECB, MEMBERS MEM, MEMBERS MEMAUTH
   WHERE ECB.RECORD_STATUS = 'A'
     AND MEM.RECORD_STATUS = 'A'
     AND MEMAUTH.RECORD_STATUS = 'A'
     AND ECB.MBR_ID_OID = MEM.OBJID
     AND MEM.MBR_ID LIKE ?
     AND ECB.BRANCH_CODE LIKE ?
     AND ECB.BRANCH_NAME LIKE ?
     AND MEMAUTH.OBJID = ECB.AUTH_MBR_ID_OID
     AND (MEMAUTH.MBR_ID = ? OR 'MKK' = ?)
ORDER BY ECB.BRANCH_CODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppLDUye</parameter>
        <parameter prefix="" suffix="%">Page.txtBranchCode</parameter>
        <parameter prefix="" suffix="%">Page.txtBranchName</parameter>
        <parameter prefix="" suffix="">Page.txtAuthMember</parameter>
        <parameter prefix="" suffix="">Page.txtAuthMember</parameter>
    </parameters>
</popupdata>
