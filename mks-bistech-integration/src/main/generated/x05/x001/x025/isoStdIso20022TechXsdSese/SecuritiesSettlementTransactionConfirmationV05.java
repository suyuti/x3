/*
 * XML Type:  SecuritiesSettlementTransactionConfirmationV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML SecuritiesSettlementTransactionConfirmationV05(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionConfirmationV05 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionConfirmationV05.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securitiessettlementtransactionconfirmationv05c66ctype");
    
    /**
     * Gets the "TxIdDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 getTxIdDtls();
    
    /**
     * Sets the "TxIdDtls" element
     */
    void setTxIdDtls(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 txIdDtls);
    
    /**
     * Appends and returns a new empty "TxIdDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 addNewTxIdDtls();
    
    /**
     * Gets the "AddtlParams" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 getAddtlParams();
    
    /**
     * True if has "AddtlParams" element
     */
    boolean isSetAddtlParams();
    
    /**
     * Sets the "AddtlParams" element
     */
    void setAddtlParams(x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 addtlParams);
    
    /**
     * Appends and returns a new empty "AddtlParams" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 addNewAddtlParams();
    
    /**
     * Unsets the "AddtlParams" element
     */
    void unsetAddtlParams();
    
    /**
     * Gets the "TradDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 getTradDtls();
    
    /**
     * Sets the "TradDtls" element
     */
    void setTradDtls(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 tradDtls);
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 addNewTradDtls();
    
    /**
     * Gets the "FinInstrmId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 getQtyAndAcctDtls();
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    void setQtyAndAcctDtls(x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 qtyAndAcctDtls);
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 addNewQtyAndAcctDtls();
    
    /**
     * Gets the "SttlmParams" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 addNewSttlmParams();
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 getStgSttlmInstrDtls();
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    boolean isSetStgSttlmInstrDtls();
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    void setStgSttlmInstrDtls(x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 stgSttlmInstrDtls);
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 addNewStgSttlmInstrDtls();
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    void unsetStgSttlmInstrDtls();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "CshPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 getCshPties();
    
    /**
     * True if has "CshPties" element
     */
    boolean isSetCshPties();
    
    /**
     * Sets the "CshPties" element
     */
    void setCshPties(x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 cshPties);
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 addNewCshPties();
    
    /**
     * Unsets the "CshPties" element
     */
    void unsetCshPties();
    
    /**
     * Gets the "SttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 getSttldAmt();
    
    /**
     * True if has "SttldAmt" element
     */
    boolean isSetSttldAmt();
    
    /**
     * Sets the "SttldAmt" element
     */
    void setSttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 sttldAmt);
    
    /**
     * Appends and returns a new empty "SttldAmt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 addNewSttldAmt();
    
    /**
     * Unsets the "SttldAmt" element
     */
    void unsetSttldAmt();
    
    /**
     * Gets the "OthrAmts" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 getOthrAmts();
    
    /**
     * True if has "OthrAmts" element
     */
    boolean isSetOthrAmts();
    
    /**
     * Sets the "OthrAmts" element
     */
    void setOthrAmts(x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 othrAmts);
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 addNewOthrAmts();
    
    /**
     * Unsets the "OthrAmts" element
     */
    void unsetOthrAmts();
    
    /**
     * Gets the "OthrBizPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 getOthrBizPties();
    
    /**
     * True if has "OthrBizPties" element
     */
    boolean isSetOthrBizPties();
    
    /**
     * Sets the "OthrBizPties" element
     */
    void setOthrBizPties(x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 othrBizPties);
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 addNewOthrBizPties();
    
    /**
     * Unsets the "OthrBizPties" element
     */
    void unsetOthrBizPties();
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 getAddtlPhysOrRegnDtls();
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    boolean isSetAddtlPhysOrRegnDtls();
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    void setAddtlPhysOrRegnDtls(x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 addtlPhysOrRegnDtls);
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 addNewAddtlPhysOrRegnDtls();
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    void unsetAddtlPhysOrRegnDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData();
    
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
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
