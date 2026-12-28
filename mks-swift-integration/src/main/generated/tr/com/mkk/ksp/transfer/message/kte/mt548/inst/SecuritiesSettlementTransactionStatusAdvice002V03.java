/*
 * XML Type:  SecuritiesSettlementTransactionStatusAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst;


/**
 * An XML SecuritiesSettlementTransactionStatusAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionStatusAdvice002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionStatusAdvice002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiessettlementtransactionstatusadvice002v03e1b6type");
    
    /**
     * Gets the "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 getTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 txId);
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 addNewTxId();
    
    /**
     * Gets the "PrcgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice getPrcgSts();
    
    /**
     * True if has "PrcgSts" element
     */
    boolean isSetPrcgSts();
    
    /**
     * Sets the "PrcgSts" element
     */
    void setPrcgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice prcgSts);
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice addNewPrcgSts();
    
    /**
     * Unsets the "PrcgSts" element
     */
    void unsetPrcgSts();
    
    /**
     * Gets the "IfrrdMtchgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice getIfrrdMtchgSts();
    
    /**
     * True if has "IfrrdMtchgSts" element
     */
    boolean isSetIfrrdMtchgSts();
    
    /**
     * Sets the "IfrrdMtchgSts" element
     */
    void setIfrrdMtchgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice ifrrdMtchgSts);
    
    /**
     * Appends and returns a new empty "IfrrdMtchgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice addNewIfrrdMtchgSts();
    
    /**
     * Unsets the "IfrrdMtchgSts" element
     */
    void unsetIfrrdMtchgSts();
    
    /**
     * Gets the "MtchgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice getMtchgSts();
    
    /**
     * True if has "MtchgSts" element
     */
    boolean isSetMtchgSts();
    
    /**
     * Sets the "MtchgSts" element
     */
    void setMtchgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice mtchgSts);
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice addNewMtchgSts();
    
    /**
     * Unsets the "MtchgSts" element
     */
    void unsetMtchgSts();
    
    /**
     * Gets the "SttlmSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice getSttlmSts();
    
    /**
     * True if has "SttlmSts" element
     */
    boolean isSetSttlmSts();
    
    /**
     * Sets the "SttlmSts" element
     */
    void setSttlmSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice sttlmSts);
    
    /**
     * Appends and returns a new empty "SttlmSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice addNewSttlmSts();
    
    /**
     * Unsets the "SttlmSts" element
     */
    void unsetSttlmSts();
    
    /**
     * Gets the "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 addNewSplmtryData();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
