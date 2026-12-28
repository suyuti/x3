<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT SD.CORRBANK_BRCH AS BRCH
  FROM SVE_DTLS SD
 WHERE SD.CORRBANK_BRCH = ?    
 ORDER BY SD.CORRBANK_BRCH
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtSubeKodu</parameter>
    </parameters>
</popupdata>