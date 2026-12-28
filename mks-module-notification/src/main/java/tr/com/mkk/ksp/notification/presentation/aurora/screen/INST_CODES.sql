<popupdata type="sql">
	<sql dataSource="MKKDS">
		 SELECT INST_CODE, 
		 		INST_CODE_DESC,
		        OBJID AS OBJID
		   FROM INST_CODES
		  WHERE RECORD_STATUS = 'A'
		    AND INST_CODE LIKE ? 
		    AND INST_CODE_DESC LIKE ? 
	   ORDER BY INST_CODE
	</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtInstCode</parameter>
        <parameter prefix="" suffix="%">Page.txtInstDesc</parameter>
    </parameters>
</popupdata>