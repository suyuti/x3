/*
 * XML Type:  SecuritiesSettlementAllegementRemovalAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.remo;


/**
 * An XML SecuritiesSettlementAllegementRemovalAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementAllegementRemovalAdvice002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementAllegementRemovalAdvice002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiessettlementallegementremovaladvice002v038184type");
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 getAcctSvcrTxId();
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    void setAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 acctSvcrTxId);
    
    /**
     * Appends and returns a new empty "AcctSvcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 addNewAcctSvcrTxId();
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 getMktInfrstrctrTxId();
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    boolean isSetMktInfrstrctrTxId();
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    void setMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 mktInfrstrctrTxId);
    
    /**
     * Appends and returns a new empty "MktInfrstrctrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 addNewMktInfrstrctrTxId();
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    void unsetMktInfrstrctrTxId();
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 addNewSfkpgAcct();
    
    /**
     * Gets the "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 addNewSplmtryData();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
