<popupdata type="sql">
    <sql dataSource="MKKDS">
 select msgType.MSG_TYPE AS MESAJKODU, msgType.MSG_TYPE_DESC AS MESAJADI from MSG_TYPES msgType
 where msgType.MSG_TYPE LIKE  ?  and
 msgType.MSG_TYPE_DESC LIKE  ?  
 and msgType.RECORD_STATUS = 'A'  ORDER BY msgType.MSG_TYPE, msgType.MSG_TYPE_DESC
 </sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtmesajkodu</parameter>
        <parameter prefix="" suffix="%">Page.txtmesajname</parameter>
    </parameters>
</popupdata>
