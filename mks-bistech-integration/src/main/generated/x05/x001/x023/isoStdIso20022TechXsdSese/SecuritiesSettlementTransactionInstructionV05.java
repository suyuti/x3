/*
 * XML Type:  SecuritiesSettlementTransactionInstructionV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML SecuritiesSettlementTransactionInstructionV05(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionInstructionV05 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionInstructionV05.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securitiessettlementtransactioninstructionv054dabtype");
    
    /**
     * Gets the "TxId" element
     */
    java.lang.String getTxId();
    
    /**
     * Gets (as xml) the "TxId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(java.lang.String txId);
    
    /**
     * Sets (as xml) the "TxId" element
     */
    void xsetTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text txId);
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 getSttlmTpAndAddtlParams();
    
    /**
     * Sets the "SttlmTpAndAddtlParams" element
     */
    void setSttlmTpAndAddtlParams(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 sttlmTpAndAddtlParams);
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 addNewSttlmTpAndAddtlParams();
    
    /**
     * Gets the "NbCounts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice getNbCounts();
    
    /**
     * True if has "NbCounts" element
     */
    boolean isSetNbCounts();
    
    /**
     * Sets the "NbCounts" element
     */
    void setNbCounts(x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice nbCounts);
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice addNewNbCounts();
    
    /**
     * Unsets the "NbCounts" element
     */
    void unsetNbCounts();
    
    /**
     * Gets array of all "Lnkgs" elements
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[] getLnkgsArray();
    
    /**
     * Gets ith "Lnkgs" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 getLnkgsArray(int i);
    
    /**
     * Returns number of "Lnkgs" element
     */
    int sizeOfLnkgsArray();
    
    /**
     * Sets array of all "Lnkgs" element
     */
    void setLnkgsArray(x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[] lnkgsArray);
    
    /**
     * Sets ith "Lnkgs" element
     */
    void setLnkgsArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 lnkgs);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Lnkgs" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 insertNewLnkgs(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 addNewLnkgs();
    
    /**
     * Removes the ith "Lnkgs" element
     */
    void removeLnkgs(int i);
    
    /**
     * Gets the "TradDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 getTradDtls();
    
    /**
     * Sets the "TradDtls" element
     */
    void setTradDtls(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 tradDtls);
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 addNewTradDtls();
    
    /**
     * Gets the "FinInstrmId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 getQtyAndAcctDtls();
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    void setQtyAndAcctDtls(x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 qtyAndAcctDtls);
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 addNewQtyAndAcctDtls();
    
    /**
     * Gets the "SttlmParams" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 addNewSttlmParams();
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 getStgSttlmInstrDtls();
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    boolean isSetStgSttlmInstrDtls();
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    void setStgSttlmInstrDtls(x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 stgSttlmInstrDtls);
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 addNewStgSttlmInstrDtls();
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    void unsetStgSttlmInstrDtls();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "CshPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 getCshPties();
    
    /**
     * True if has "CshPties" element
     */
    boolean isSetCshPties();
    
    /**
     * Sets the "CshPties" element
     */
    void setCshPties(x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 cshPties);
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 addNewCshPties();
    
    /**
     * Unsets the "CshPties" element
     */
    void unsetCshPties();
    
    /**
     * Gets the "SttlmAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "OthrAmts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 getOthrAmts();
    
    /**
     * True if has "OthrAmts" element
     */
    boolean isSetOthrAmts();
    
    /**
     * Sets the "OthrAmts" element
     */
    void setOthrAmts(x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 othrAmts);
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 addNewOthrAmts();
    
    /**
     * Unsets the "OthrAmts" element
     */
    void unsetOthrAmts();
    
    /**
     * Gets the "OthrBizPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 getOthrBizPties();
    
    /**
     * True if has "OthrBizPties" element
     */
    boolean isSetOthrBizPties();
    
    /**
     * Sets the "OthrBizPties" element
     */
    void setOthrBizPties(x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 othrBizPties);
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 addNewOthrBizPties();
    
    /**
     * Unsets the "OthrBizPties" element
     */
    void unsetOthrBizPties();
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 getAddtlPhysOrRegnDtls();
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    boolean isSetAddtlPhysOrRegnDtls();
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    void setAddtlPhysOrRegnDtls(x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 addtlPhysOrRegnDtls);
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 addNewAddtlPhysOrRegnDtls();
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    void unsetAddtlPhysOrRegnDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData();
    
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
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
