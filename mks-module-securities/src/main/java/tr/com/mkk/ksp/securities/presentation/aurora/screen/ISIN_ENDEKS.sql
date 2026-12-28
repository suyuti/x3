
  <popupdata type="sql">
     <sql dataSource="MKKDS">
		  SELECT ENDEKS_ISIN, ENDEKS_ISIN_ACIKLAMA,'E' FLAG
		  FROM (SELECT E.ENDEKS_CODE AS ENDEKS_ISIN,
		               E.ENDEKS_DESC AS ENDEKS_ISIN_ACIKLAMA
		        FROM MIC_ENDEKS E 
		        WHERE E.RECORD_STATUS = 'A' AND E.ENDEKS_CODE LIKE ?
		              AND ( (E.ENDEKS_DESC LIKE ?))
		        ORDER BY E.ENDEKS_CODE)
		   UNION ALL   
		    SELECT ENDEKS_ISIN, ENDEKS_ISIN_ACIKLAMA, 'D' FLAG
		    FROM (SELECT CURR.CURR_CODE AS ENDEKS_ISIN, CURR.CURR_DESC AS ENDEKS_ISIN_ACIKLAMA
		     FROM CURRENCIES CURR
		     WHERE CURR.RECORD_STATUS = 'A' AND CURR.CURR_CODE LIKE ?
		          AND ((CURR.CURR_DESC LIKE ?))
		     ORDER BY CURR.CURR_CODE)
		  UNION ALL
		  SELECT ENDEKS_ISIN, ENDEKS_ISIN_ACIKLAMA, 'M' FLAG
		   FROM (SELECT EM.EMTIA_CODE AS ENDEKS_ISIN, EM.EMTIA_DESC AS ENDEKS_ISIN_ACIKLAMA
		     FROM EMTIA EM
		     WHERE EM.RECORD_STATUS = 'A' AND EM.EMTIA_CODE LIKE ?
		          AND ((EM.EMTIA_DESC LIKE ?))
		     ORDER BY EM.EMTIA_CODE) 
		   UNION ALL
		   SELECT ENDEKS_ISIN, ENDEKS_ISIN_ACIKLAMA, 'I' FLAG
		   FROM (SELECT I.ISIN AS ENDEKS_ISIN, I.ISIN_DESC AS ENDEKS_ISIN_ACIKLAMA
		     FROM ISINS I
		     WHERE I.RECORD_STATUS = 'A' AND I.ISIN LIKE ?
		          AND ((I.ISIN_DESC LIKE ?))
		     ORDER BY I.ISIN)  
   </sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ENDEKS_ISIN</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.ENDEKS_ISIN</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.ENDEKS_ISIN</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.ENDEKS_ISIN</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
    </parameters>
</popupdata>