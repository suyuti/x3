<popupdata type="sql">
    <sql dataSource="MKKDS">
 select ISIN as ISIN, ALOMKK as ALOMKK 
 FROM ISINS
 WHERE ALOMKK LIKE  ?  
 and ISIN LIKE  ? 
 order by ALOMKK
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ALOMKK</parameter>
        <parameter prefix="" suffix="%">Page.ISIN</parameter>
    </parameters>
</popupdata>
