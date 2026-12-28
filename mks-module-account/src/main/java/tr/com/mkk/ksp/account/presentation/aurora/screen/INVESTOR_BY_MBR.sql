<popupdata type="sql">
    <sql dataSource="MKKDS">
      SELECT  DISTINCT (i.REGISTRY_NO)
        FROM  MEMBERS m,
              ACCOUNT_IDENTITIES ai, 
              ADD_DEF_CODE_TRANS adct,
              INVESTORS i 
        WHERE  m.OBJID = ai.MBR_ID_OID
          AND  i.OBJID = ai.REGISTRY_NO_OID
          AND  i.OBJID = adct.REGISTRY_NO_OID 
          AND  m.RECORD_STATUS    = 'A'
          AND  i.RECORD_STATUS    = 'A'
          AND  ai.RECORD_STATUS   = 'A'
          AND  adct.RECORD_STATUS = 'A'
          AND  m.MBR_ID = ?
          AND  i.REGISTRY_NO LIKE NVL(?,'%')
     ORDER BY  i.REGISTRY_NO
    </sql>
    <parameters>
        <parameter prefix="" suffix="">Page.MBR_ID</parameter>
        <parameter prefix="" suffix="">Page.REG_NO</parameter>
    </parameters>
</popupdata>
