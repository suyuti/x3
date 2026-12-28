<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT m.MIC as MIC_KODU, me.ENDEKS_CODE as ENDEKS_KODU, 
 me.ENDEKS_DESC as ENDEKS_ACIKLAMA
 FROM MICS m , MIC_ENDEKS me
 WHERE m.MIC LIKE ? 
 and me.ENDEKS_CODE LIKE  ?  
 and me.ENDEKS_DESC LIKE  ?
 and m.OBJID = me.MIC_OID    
 ORDER BY ENDEKS_KODU
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMicKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtEndeksKod</parameter>
        <parameter prefix="" suffix="%">Page.txtEndeksAd</parameter>
    </parameters>
</popupdata>