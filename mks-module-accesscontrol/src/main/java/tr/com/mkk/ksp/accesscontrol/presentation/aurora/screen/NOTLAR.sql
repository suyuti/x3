<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT TO_CHAR(MUA.NOTE_DATE,'dd.MM.yyyy') as NOT_TARIHI, MUA.NOTE as NOTE
FROM MBR_USER_UPDATE_ENTRIES MUA, MBR_USERS MU
WHERE MUA.MBR_USERCODE_OID = MU.OBJID
AND MU.MBR_USERCODE = ?
AND (MUA.NOTE_DATE IS NOT NULL OR MUA. NOTE IS NOT NULL)
AND MUA.OP_STAT='ON' AND MUA.OP_TYPE='U'
ORDER BY MUA.CREATION_DATE DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtHiddenUserCode</parameter>
    </parameters>
</popupdata>
