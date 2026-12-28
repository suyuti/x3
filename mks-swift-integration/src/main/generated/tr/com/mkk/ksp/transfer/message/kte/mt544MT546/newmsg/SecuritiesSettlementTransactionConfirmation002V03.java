/*
 * XML Type:  SecuritiesSettlementTransactionConfirmation002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML SecuritiesSettlementTransactionConfirmation002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionConfirmation002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionConfirmation002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiessettlementtransactionconfirmation002v030df0type");
    
    /**
     * Gets the "TxIdDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 getTxIdDtls();
    
    /**
     * Sets the "TxIdDtls" element
     */
    void setTxIdDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 txIdDtls);
    
    /**
     * Appends and returns a new empty "TxIdDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementTypeAndIdentification17 addNewTxIdDtls();
    
    /**
     * Gets the "AddtlParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AdditionalParameters13 getAddtlParams();
    
    /**
     * True if has "AddtlParams" element
     */
    boolean isSetAddtlParams();
    
    /**
     * Sets the "AddtlParams" element
     */
    void setAddtlParams(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AdditionalParameters13 addtlParams);
    
    /**
     * Appends and returns a new empty "AddtlParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AdditionalParameters13 addNewAddtlParams();
    
    /**
     * Unsets the "AddtlParams" element
     */
    void unsetAddtlParams();
    
    /**
     * Gets the "TradDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesTradeDetails16 getTradDtls();
    
    /**
     * Sets the "TradDtls" element
     */
    void setTradDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesTradeDetails16 tradDtls);
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesTradeDetails16 addNewTradDtls();
    
    /**
     * Gets the "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecurityIdentification15 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecurityIdentification15 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecurityIdentification15 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentAttributes41 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentAttributes41 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FinancialInstrumentAttributes41 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 getQtyAndAcctDtls();
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    void setQtyAndAcctDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 qtyAndAcctDtls);
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.QuantityAndAccount37 addNewQtyAndAcctDtls();
    
    /**
     * Gets the "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementDetails54 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementDetails54 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementDetails54 addNewSttlmParams();
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.StandingSettlementInstruction7 getStgSttlmInstrDtls();
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    boolean isSetStgSttlmInstrDtls();
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    void setStgSttlmInstrDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.StandingSettlementInstruction7 stgSttlmInstrDtls);
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.StandingSettlementInstruction7 addNewStgSttlmInstrDtls();
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    void unsetStgSttlmInstrDtls();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SettlementParties18 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "CshPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashParties14 getCshPties();
    
    /**
     * True if has "CshPties" element
     */
    boolean isSetCshPties();
    
    /**
     * Sets the "CshPties" element
     */
    void setCshPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashParties14 cshPties);
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CashParties14 addNewCshPties();
    
    /**
     * Unsets the "CshPties" element
     */
    void unsetCshPties();
    
    /**
     * Gets the "SttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 getSttldAmt();
    
    /**
     * True if has "SttldAmt" element
     */
    boolean isSetSttldAmt();
    
    /**
     * Sets the "SttldAmt" element
     */
    void setSttldAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 sttldAmt);
    
    /**
     * Appends and returns a new empty "SttldAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 addNewSttldAmt();
    
    /**
     * Unsets the "SttldAmt" element
     */
    void unsetSttldAmt();
    
    /**
     * Gets the "OthrAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherAmounts24 getOthrAmts();
    
    /**
     * True if has "OthrAmts" element
     */
    boolean isSetOthrAmts();
    
    /**
     * Sets the "OthrAmts" element
     */
    void setOthrAmts(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherAmounts24 othrAmts);
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherAmounts24 addNewOthrAmts();
    
    /**
     * Unsets the "OthrAmts" element
     */
    void unsetOthrAmts();
    
    /**
     * Gets the "OthrBizPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherParties24 getOthrBizPties();
    
    /**
     * True if has "OthrBizPties" element
     */
    boolean isSetOthrBizPties();
    
    /**
     * Sets the "OthrBizPties" element
     */
    void setOthrBizPties(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherParties24 othrBizPties);
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.OtherParties24 addNewOthrBizPties();
    
    /**
     * Unsets the "OthrBizPties" element
     */
    void unsetOthrBizPties();
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RegistrationParameters2 getAddtlPhysOrRegnDtls();
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    boolean isSetAddtlPhysOrRegnDtls();
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    void setAddtlPhysOrRegnDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RegistrationParameters2 addtlPhysOrRegnDtls);
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RegistrationParameters2 addNewAddtlPhysOrRegnDtls();
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    void unsetAddtlPhysOrRegnDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SupplementaryData1 addNewSplmtryData();
    
    /**
     * Removes the ith "SplmtryData" element
     */
    void removeSplmtryData(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
