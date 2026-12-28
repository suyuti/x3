<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT SD.CORRBANK_MBR AS MBR
  FROM SVE_DTLS SD
 WHERE SD.CORRBANK_MBR = ?    
 ORDER BY SD.CORRBANK_MBR
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtMemberId</parameter>
    </parameters>
</popupdata>
