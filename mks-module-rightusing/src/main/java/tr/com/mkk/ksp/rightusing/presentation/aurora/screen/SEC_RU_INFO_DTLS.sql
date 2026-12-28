<popupdata type="sql">
    <sql dataSource="MKKDS">
/* Formatted on 12.05.2016 11:56:57 (QP5 v5.185.11230.41888) */
  SELECT m.message_id,
         DECODE (
                                                  S.ENTITY_NAME
                                                 ,'RuInfoWithPrice', 'Bedelli HK'
                                                 ,'SecRuSqueezeOut', 'Ortaklýktan Çýkarma'
                                                 ,'RightUsingInfo', 'HK Genel'
                                                 ,'RuInfoCapDecrease', 'Sermaye Azaltým'
                                                 ,'RuInfoDivident', 'Temettü'
                                                 ,'RuInfoWOPrice', 'Bedelsiz HK'
                                                 ,'Diðer'
                                                 )
                                  AS ENTITY_NAME,
         dd.VALUE as UPDATED_FIELD,
         S.OLD_VALUE,
         S.NEW_VALUE,
         to_char(S.LOG_DATE,'YYYYMMDD') as LOG_DATE
    FROM SEC_RU_INFO_DTL_LOGS s,
         MESSAGES m,
         (SELECT REGEXP_SUBSTR (cc.aa,
                                '[^,]+',
                                1,
                                1)
                    key,
                 REGEXP_SUBSTR (cc.aa,
                                '[^,]+',
                                1,
                                2)
                    VALUE
            FROM (    SELECT REGEXP_SUBSTR (
                                (SELECT G.KEY_VALUE
                                   FROM GENERAL_PARAMS g
                                  WHERE     G.KEY_CODE = 'SEC_RU_INFO_LOGS_MAPPING'
                                        AND G.RECORD_STATUS = 'A'),
                                '[^|]+',
                                1,
                                LEVEL)
                                aa
                        FROM DUAL
                  CONNECT BY REGEXP_SUBSTR (
                                (SELECT G.KEY_VALUE
                                   FROM GENERAL_PARAMS g
                                  WHERE     G.KEY_CODE = 'SEC_RU_INFO_LOGS_MAPPING'
                                        AND G.RECORD_STATUS = 'A'),
                                '[^|]+',
                                1,
                                LEVEL)
                                IS NOT NULL) cc) dd
   WHERE     S.RECORD_STATUS = 'A'
         AND m.RECORD_STATUS = 'A'
         AND s.msg_id_oid = m.objid
         AND s.ru_refno = ?
         AND m.message_id = ?
         AND dd.key = S.UPDATED_FIELD
ORDER BY m.message_id, S.ENTITY_NAME, S.UPDATED_FIELD
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtMsgNo</parameter>
    </parameters>
</popupdata>
