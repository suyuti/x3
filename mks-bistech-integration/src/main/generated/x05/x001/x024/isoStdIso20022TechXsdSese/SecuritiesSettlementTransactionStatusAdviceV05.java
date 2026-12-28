/*
 * XML Type:  SecuritiesSettlementTransactionStatusAdviceV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese;


/**
 * An XML SecuritiesSettlementTransactionStatusAdviceV05(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionStatusAdviceV05 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionStatusAdviceV05.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securitiessettlementtransactionstatusadvicev0529a2type");
    
    /**
     * Gets the "TxId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 getTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 txId);
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 addNewTxId();
    
    /**
     * Gets the "PrcgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice getPrcgSts();
    
    /**
     * True if has "PrcgSts" element
     */
    boolean isSetPrcgSts();
    
    /**
     * Sets the "PrcgSts" element
     */
    void setPrcgSts(x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice prcgSts);
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice addNewPrcgSts();
    
    /**
     * Unsets the "PrcgSts" element
     */
    void unsetPrcgSts();
    
    /**
     * Gets the "IfrrdMtchgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice getIfrrdMtchgSts();
    
    /**
     * True if has "IfrrdMtchgSts" element
     */
    boolean isSetIfrrdMtchgSts();
    
    /**
     * Sets the "IfrrdMtchgSts" element
     */
    void setIfrrdMtchgSts(x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice ifrrdMtchgSts);
    
    /**
     * Appends and returns a new empty "IfrrdMtchgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice addNewIfrrdMtchgSts();
    
    /**
     * Unsets the "IfrrdMtchgSts" element
     */
    void unsetIfrrdMtchgSts();
    
    /**
     * Gets the "MtchgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice getMtchgSts();
    
    /**
     * True if has "MtchgSts" element
     */
    boolean isSetMtchgSts();
    
    /**
     * Sets the "MtchgSts" element
     */
    void setMtchgSts(x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice mtchgSts);
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice addNewMtchgSts();
    
    /**
     * Unsets the "MtchgSts" element
     */
    void unsetMtchgSts();
    
    /**
     * Gets the "SttlmSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice getSttlmSts();
    
    /**
     * True if has "SttlmSts" element
     */
    boolean isSetSttlmSts();
    
    /**
     * Sets the "SttlmSts" element
     */
    void setSttlmSts(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice sttlmSts);
    
    /**
     * Appends and returns a new empty "SttlmSts" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice addNewSttlmSts();
    
    /**
     * Unsets the "SttlmSts" element
     */
    void unsetSttlmSts();
    
    /**
     * Gets the "TxDtls" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData();
    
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
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 newInstance() {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
