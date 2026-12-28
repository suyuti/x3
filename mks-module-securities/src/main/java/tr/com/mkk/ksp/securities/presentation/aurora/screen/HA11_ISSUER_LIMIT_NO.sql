<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   LIL.ISSUE_LIMIT_NO AS LIMIT_NO, MEM.MBR_ID AS ISSUER_MBR,
		 LIL.AMOUNT AS AMOUNT, 
		 LIL.REMAINDER AS REMAINDER, 
		 TO_CHAR(LIL.START_DATE,'YYYYMMDD') AS START_DATE,
         TO_CHAR(LIL.END_DATE,'YYYYMMDD') AS END_DATE ,
         CUR.CURR_DESC  AS CURRENCY,
         DECODE (
	   		 LIL.SALE_TYPE,
			    'E', 'Tahsisli Satış',
			    'H', 'Halka arz',
			    'Y', 'Yurt Dışı',
			    'N', 'Nitelikli Yatırımcılara Satış',
			    'K', 'Kitle Fonlaması',
			    'E,H', 'Tahsisli Satış,Halka arz',
			    'E,N', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış',
			    'E,K', 'Tahsisli Satış,Kitle Fonlaması',
			    'H,N', 'Halka arz,Nitelikli Yatırımcılara Satış',
			    'H,K', 'Halka arz,Kitle Fonlaması',
			    'N,K', 'Nitelikli Yatırımcılara Satış,Kitle Fonlaması',
			    'E,H,K', 'Tahsisli Satış,Halka arz,Kitle Fonlaması',
			    'E,N,K', 'Tahsisli Satış,Nitelikli Yatırımcılara Satış,Kitle Fonlaması',
			    'H,N,K', 'Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması',
			    'E,H,N', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış',
			    'E,H,N,K', 'Tahsisli Satış,Halka arz,Nitelikli Yatırımcılara Satış,Kitle Fonlaması'
	   ) AS SALE_TYPE_DESC,
	   LSG.EXPLANATION AS SEC_GROUP,
	   LIL.FUND_USER AS FUND_USER
    FROM LMT_ISSUE_LIMITS LIL, MEMBERS MEM, CURRENCIES CUR , LMT_SEC_GROUPS LSG
   WHERE LIL.RECORD_STATUS = 'A'
     AND MEM.RECORD_STATUS = 'A'
     AND LIL.MBR_ID_OID = MEM.OBJID
     AND LIL.OP_STAT = 'ON'
     AND END_DATE >=TRUNC(SYSDATE) 
	 AND REMAINDER >0
	 AND LIL.CURR_CODE_OID = CUR.OBJID
	 AND LIL.LMT_SEC_GROUP_OID = LSG.OBJID
     AND MEM.MBR_ID LIKE ?
     AND LIL.ISSUE_LIMIT_NO LIKE ?
ORDER BY MEM.MBR_ID, LIL.ISSUE_LIMIT_NO
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppIssuerMember</parameter>
        <parameter prefix="" suffix="%">Page.txtLimitNo</parameter>
    </parameters>
</popupdata>
