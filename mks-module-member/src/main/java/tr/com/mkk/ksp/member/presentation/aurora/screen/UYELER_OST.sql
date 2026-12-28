<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
    MEM.MBR_ID AS MEMBER_ID,
    MEM.TITLE AS MEMBER_TITLE, 
    CLASS.MBR_CLASS_CODE AS MBR_CLASS_CODE,
    MT.MBR_TYPE_CODE as MBR_TYPE_CODE,
    CLASS.MBR_CLASS_DESC AS MBR_CLASS_DESC,
    MT.MBR_TYPE_DESC as MBR_TYPE_DESC,
    MEM.OBJID  AS OID,
    MEM.ALO_MKK_CODE AS ALO_MKK_KODU,
    B.BANK_CODE BANK_CODE,
    BB.BRANCH_CODE BANK_BRANCH_CODE
FROM MEMBERS MEM, MEMBER_CLASSES CLASS,BANK_BRANCHES BB,BANKS B,
MEMBER_TYPES MT
WHERE   MEM.MBR_CLASS_CODE_OID=CLASS.OBJID AND
    MEM.MBR_TYPE_CODE_OID=MT.OBJID AND
    BB.OBJID(+) = MEM.BANK_BRANCH_OID AND 
    B.OBJID(+) = BB.BANK_CODE_OID AND 
    CLASS.MBR_CLASS_CODE LIKE  ?  AND
    ( 
      (NOT EXISTS(
          SELECT INSTR(GP.KEY_VALUE,?) FROM GENERAL_PARAMS GP
          WHERE GP.KEY_CODE = 'PP_MEMBERS_ORG_ACCESS'
          AND INSTR(GP.KEY_VALUE,?) >0
          AND GP.RECORD_STATUS='A' )  AND mem.mbr_id = ?)
          OR (EXISTS(
          SELECT INSTR(GP.KEY_VALUE,?) FROM GENERAL_PARAMS GP
          WHERE GP.KEY_CODE = 'PP_MEMBERS_ORG_ACCESS'
          AND INSTR(GP.KEY_VALUE,?) >0
          AND GP.RECORD_STATUS='A' ) AND mem.mbr_id LIKE CONCAT (?, '%'))
      OR (
              ? IS NOT NULL
                AND
              MEM.MBR_ID IN ( 
                               SELECT  MBR_ID FROM MEMBERS 
                 WHERE 
                  (  ( OP_MBR_ID_OID = 
                    (SELECT M3.OBJID FROM MEMBERS M3 WHERE M3.OBJID =  (select mu.mbr_id_oid from mbr_users mu where mu.MBR_USERCODE =  ? AND MU.RECORD_STATUS = 'A' )  AND M3.RECORD_STATUS = 'A')
                    OR MBR_ID = ?
                  )  
                AND RECORD_STATUS='A')
                      )
             )
        )
    AND MEM.TITLE LIKE  ?  AND
    MEM.RECORD_STATUS = 'A' AND
    CLASS.RECORD_STATUS = 'A' AND
    MT.RECORD_STATUS='A'
ORDER BY MEM.MBR_ID, MEM.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.cmbMbrClasses</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtMemberId</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.txtMemberId</parameter>

    <parameter prefix="" suffix="">Page.checkOpMembers</parameter>
    <parameter prefix="" suffix="">Page.txtUser</parameter>
    <parameter prefix="" suffix="">Page.txtOrganization</parameter>

        <parameter prefix="" suffix="%">Page.txtMemberTitle</parameter>
    </parameters>
</popupdata>