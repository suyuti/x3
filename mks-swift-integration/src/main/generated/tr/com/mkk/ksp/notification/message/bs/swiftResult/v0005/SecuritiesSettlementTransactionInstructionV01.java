/*
 * XML Type:  SecuritiesSettlementTransactionInstructionV01
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML SecuritiesSettlementTransactionInstructionV01(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionInstructionV01 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionInstructionV01.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiessettlementtransactioninstructionv011135type");
    
    /**
     * Gets the "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 getId();
    
    /**
     * Sets the "Id" element
     */
    void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 id);
    
    /**
     * Appends and returns a new empty "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 addNewId();
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 getSttlmTpAndAddtlParams();
    
    /**
     * Sets the "SttlmTpAndAddtlParams" element
     */
    void setSttlmTpAndAddtlParams(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 sttlmTpAndAddtlParams);
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 addNewSttlmTpAndAddtlParams();
    
    /**
     * Gets the "NbCounts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice getNbCounts();
    
    /**
     * True if has "NbCounts" element
     */
    boolean isSetNbCounts();
    
    /**
     * Sets the "NbCounts" element
     */
    void setNbCounts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice nbCounts);
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice addNewNbCounts();
    
    /**
     * Unsets the "NbCounts" element
     */
    void unsetNbCounts();
    
    /**
     * Gets array of all "Lnkgs" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[] getLnkgsArray();
    
    /**
     * Gets ith "Lnkgs" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 getLnkgsArray(int i);
    
    /**
     * Returns number of "Lnkgs" element
     */
    int sizeOfLnkgsArray();
    
    /**
     * Sets array of all "Lnkgs" element
     */
    void setLnkgsArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[] lnkgsArray);
    
    /**
     * Sets ith "Lnkgs" element
     */
    void setLnkgsArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 lnkgs);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Lnkgs" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 insertNewLnkgs(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 addNewLnkgs();
    
    /**
     * Removes the ith "Lnkgs" element
     */
    void removeLnkgs(int i);
    
    /**
     * Gets the "TradDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 getTradDtls();
    
    /**
     * Sets the "TradDtls" element
     */
    void setTradDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 tradDtls);
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 addNewTradDtls();
    
    /**
     * Gets the "FinInstrmId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 getQtyAndAcctDtls();
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    void setQtyAndAcctDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 qtyAndAcctDtls);
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 addNewQtyAndAcctDtls();
    
    /**
     * Gets the "SttlmParams" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 addNewSttlmParams();
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 getStgSttlmInstrDtls();
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    boolean isSetStgSttlmInstrDtls();
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    void setStgSttlmInstrDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 stgSttlmInstrDtls);
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 addNewStgSttlmInstrDtls();
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    void unsetStgSttlmInstrDtls();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "CshPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 getCshPties();
    
    /**
     * True if has "CshPties" element
     */
    boolean isSetCshPties();
    
    /**
     * Sets the "CshPties" element
     */
    void setCshPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 cshPties);
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 addNewCshPties();
    
    /**
     * Unsets the "CshPties" element
     */
    void unsetCshPties();
    
    /**
     * Gets the "SttlmAmt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "OthrAmts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 getOthrAmts();
    
    /**
     * True if has "OthrAmts" element
     */
    boolean isSetOthrAmts();
    
    /**
     * Sets the "OthrAmts" element
     */
    void setOthrAmts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 othrAmts);
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 addNewOthrAmts();
    
    /**
     * Unsets the "OthrAmts" element
     */
    void unsetOthrAmts();
    
    /**
     * Gets the "OthrBizPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 getOthrBizPties();
    
    /**
     * True if has "OthrBizPties" element
     */
    boolean isSetOthrBizPties();
    
    /**
     * Sets the "OthrBizPties" element
     */
    void setOthrBizPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 othrBizPties);
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 addNewOthrBizPties();
    
    /**
     * Unsets the "OthrBizPties" element
     */
    void unsetOthrBizPties();
    
    /**
     * Gets the "MsgOrgtr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getMsgOrgtr();
    
    /**
     * True if has "MsgOrgtr" element
     */
    boolean isSetMsgOrgtr();
    
    /**
     * Sets the "MsgOrgtr" element
     */
    void setMsgOrgtr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice msgOrgtr);
    
    /**
     * Appends and returns a new empty "MsgOrgtr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewMsgOrgtr();
    
    /**
     * Unsets the "MsgOrgtr" element
     */
    void unsetMsgOrgtr();
    
    /**
     * Gets the "MsgRcpt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getMsgRcpt();
    
    /**
     * True if has "MsgRcpt" element
     */
    boolean isSetMsgRcpt();
    
    /**
     * Sets the "MsgRcpt" element
     */
    void setMsgRcpt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice msgRcpt);
    
    /**
     * Appends and returns a new empty "MsgRcpt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewMsgRcpt();
    
    /**
     * Unsets the "MsgRcpt" element
     */
    void unsetMsgRcpt();
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 getAddtlPhysOrRegnDtls();
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    boolean isSetAddtlPhysOrRegnDtls();
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    void setAddtlPhysOrRegnDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 addtlPhysOrRegnDtls);
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 addNewAddtlPhysOrRegnDtls();
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    void unsetAddtlPhysOrRegnDtls();
    
    /**
     * Gets array of all "Xtnsn" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[] getXtnsnArray();
    
    /**
     * Gets ith "Xtnsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 getXtnsnArray(int i);
    
    /**
     * Returns number of "Xtnsn" element
     */
    int sizeOfXtnsnArray();
    
    /**
     * Sets array of all "Xtnsn" element
     */
    void setXtnsnArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[] xtnsnArray);
    
    /**
     * Sets ith "Xtnsn" element
     */
    void setXtnsnArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 xtnsn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Xtnsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 insertNewXtnsn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Xtnsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 addNewXtnsn();
    
    /**
     * Removes the ith "Xtnsn" element
     */
    void removeXtnsn(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
