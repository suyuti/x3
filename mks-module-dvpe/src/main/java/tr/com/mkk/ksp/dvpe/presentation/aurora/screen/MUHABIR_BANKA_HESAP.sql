<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT SD.CORRBANK_ACC AS BRCH
  FROM SVE_DTLS SD
 WHERE SD.CORRBANK_ACC = ?    
 ORDER BY SD.CORRBANK_ACC
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtAccNo</parameter>
    </parameters>
</popupdata>