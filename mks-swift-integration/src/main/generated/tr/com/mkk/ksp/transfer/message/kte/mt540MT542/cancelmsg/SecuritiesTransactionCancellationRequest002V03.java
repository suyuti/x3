/*
 * XML Type:  SecuritiesTransactionCancellationRequest002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg;


/**
 * An XML SecuritiesTransactionCancellationRequest002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public interface SecuritiesTransactionCancellationRequest002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesTransactionCancellationRequest002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiestransactioncancellationrequest002v03c92atype");
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice getAcctOwnrTxId();
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    void setAcctOwnrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice acctOwnrTxId);
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice addNewAcctOwnrTxId();
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    java.lang.String getAcctSvcrTxId();
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetAcctSvcrTxId();
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    boolean isSetAcctSvcrTxId();
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    void setAcctSvcrTxId(java.lang.String acctSvcrTxId);
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    void xsetAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text acctSvcrTxId);
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    void unsetAcctSvcrTxId();
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    java.lang.String getMktInfrstrctrTxId();
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetMktInfrstrctrTxId();
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    boolean isSetMktInfrstrctrTxId();
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId);
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    void xsetMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text mktInfrstrctrTxId);
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    void unsetMktInfrstrctrTxId();
    
    /**
     * Gets the "PrcrTxId" element
     */
    java.lang.String getPrcrTxId();
    
    /**
     * Gets (as xml) the "PrcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetPrcrTxId();
    
    /**
     * True if has "PrcrTxId" element
     */
    boolean isSetPrcrTxId();
    
    /**
     * Sets the "PrcrTxId" element
     */
    void setPrcrTxId(java.lang.String prcrTxId);
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    void xsetPrcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text prcrTxId);
    
    /**
     * Unsets the "PrcrTxId" element
     */
    void unsetPrcrTxId();
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesAccount17 addNewSfkpgAcct();
    
    /**
     * Gets the "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.TransactionDetails44 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets the "FxCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice getFxCxl();
    
    /**
     * True if has "FxCxl" element
     */
    boolean isSetFxCxl();
    
    /**
     * Sets the "FxCxl" element
     */
    void setFxCxl(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice fxCxl);
    
    /**
     * Appends and returns a new empty "FxCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.FXCancellation2Choice addNewFxCxl();
    
    /**
     * Unsets the "FxCxl" element
     */
    void unsetFxCxl();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SupplementaryData1 addNewSplmtryData();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
