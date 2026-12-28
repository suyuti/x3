<popupdata type="sql">
    <sql dataSource="MKKDS">
    SELECT DISTINCT usr.MBR_USERCODE AS USERCODE, USR.FIRST_NAME AS ADI, 
                  USR.LAST_NAME AS SOYADI, MBR.MBR_ID AS MEMBERID
    FROM INSTRUCTION_AUTH ia, MBR_USERS usr, MEMBERS sdr, MSG_TYPES mt, MEMBERS mbr
    WHERE ia.MBR_USERCODE_OID=usr.OBJID
    and ia.MSG_TYPE_OID=mt.OBJID
    and mt.MSG_TYPE='KT'
    and mbr.OBJID=usr.MBR_ID_OID    
    and sdr.OBJID=ia.SDR_MBR_ID_OID   
    AND usr.MBR_USERCODE LIKE ? 
    AND sdr.MBR_ID LIKE ? 
  </sql>
  <parameters>    
    <parameter prefix="" suffix="%">Page.txtusercode</parameter>
    <parameter prefix="" suffix="%">Page.txtKurumKodu</parameter>    
  </parameters>
</popupdata>      