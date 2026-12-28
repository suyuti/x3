/*
 * XML Type:  SecuritiesTransactionCancellationRequestStatusAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast;


/**
 * An XML SecuritiesTransactionCancellationRequestStatusAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public interface SecuritiesTransactionCancellationRequestStatusAdvice002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesTransactionCancellationRequestStatusAdvice002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiestransactioncancellationrequeststatusadvice002v034bf6type");
    
    /**
     * Gets the "CxlReqRef" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 getCxlReqRef();
    
    /**
     * Sets the "CxlReqRef" element
     */
    void setCxlReqRef(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 cxlReqRef);
    
    /**
     * Appends and returns a new empty "CxlReqRef" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 addNewCxlReqRef();
    
    /**
     * Gets the "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 getTxId();
    
    /**
     * True if has "TxId" element
     */
    boolean isSetTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 txId);
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 addNewTxId();
    
    /**
     * Unsets the "TxId" element
     */
    void unsetTxId();
    
    /**
     * Gets the "PrcgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice getPrcgSts();
    
    /**
     * Sets the "PrcgSts" element
     */
    void setPrcgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice prcgSts);
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice addNewPrcgSts();
    
    /**
     * Gets the "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 addNewSplmtryData();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
