<popupdata type="sql">
    <sql dataSource="MKKDS">
select mur.REPORT_ID as NO,
mur.REPORT_TITLE as KONU
from MEVITAS_UNSOLICITED_REPORTS mur,members m 
where mur.MBR_ID_OID=m.OBJID
and m.MBR_ID like ?
and mur.REPORT_ID like ?
and mur.OP_STAT='ON'
order by mur.REPORT_ID asc
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppUye</parameter>
        <parameter prefix="" suffix="%">Page.rpIletim</parameter>
    </parameters>
</popupdata>
