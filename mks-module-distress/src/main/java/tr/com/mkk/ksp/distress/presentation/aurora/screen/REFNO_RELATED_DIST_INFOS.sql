<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT
 disInf.FILE_NO AS MKK_HC_DOSYA_NUMARASI,
 disInf.EXECUTIVE_OFFICE AS MKK_HC_BILDIREN_KURUM,
 TO_CHAR(disInf.NOTICE_DATE,'DD/MM/YYYY HH24:MI:SS') AS MKK_HC_BILDIRIM_TARIHI,
 disInf.DIST_DESC AS MKK_HC_ACIKLAMA,
 disInf.CREDIT_AMOUNT AS MKK_HC_CREDIT_AMOUNT,
 disInf.DISTRESS_REF_NO AS MKK_HC_REFNO,
 DECODE(disInf.DIST_REASON,'A','Haciz','P',
 		'İhtiyati Tedbir(Kıymete Tedbir)','C',
 		'İhtiyati Haciz','H',
 		'İhtiyati Tedbir(Hesaba Tedbir)') AS MKK_HC_KARAR,
 disInf.OBJID AS MKK_HC_OBJID
 FROM DIST_INFOS disInf, DIST_INFO_RELS dir
 WHERE disInf.RECORD_STATUS = 'A'
 AND dir.RECORD_STATUS = 'A'
 AND dir.DIST_INFO_OID = disInf.OBJID
 and dir.REFERENCE_NO = ?
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.REF_NO</parameter>
    </parameters>
</popupdata>
