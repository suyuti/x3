/*
 * XML Type:  SecuritiesTransactionCancellationRequestV04
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese;


/**
 * An XML SecuritiesTransactionCancellationRequestV04(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public interface SecuritiesTransactionCancellationRequestV04 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesTransactionCancellationRequestV04.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securitiestransactioncancellationrequestv04eca3type");
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice getAcctOwnrTxId();
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    void setAcctOwnrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice acctOwnrTxId);
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice addNewAcctOwnrTxId();
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    java.lang.String getAcctSvcrTxId();
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetAcctSvcrTxId();
    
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
    void xsetAcctSvcrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text acctSvcrTxId);
    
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
    x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetMktInfrstrctrTxId();
    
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
    void xsetMktInfrstrctrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text mktInfrstrctrTxId);
    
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
    x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetPrcrTxId();
    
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
    void xsetPrcrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text prcrTxId);
    
    /**
     * Unsets the "PrcrTxId" element
     */
    void unsetPrcrTxId();
    
    /**
     * Gets the "AcctOwnr" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct();
    
    /**
     * Gets the "TxDtls" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 getTxDtls();
    
    /**
     * True if has "TxDtls" element
     */
    boolean isSetTxDtls();
    
    /**
     * Sets the "TxDtls" element
     */
    void setTxDtls(x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 txDtls);
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 addNewTxDtls();
    
    /**
     * Unsets the "TxDtls" element
     */
    void unsetTxDtls();
    
    /**
     * Gets the "FxCxl" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice getFxCxl();
    
    /**
     * True if has "FxCxl" element
     */
    boolean isSetFxCxl();
    
    /**
     * Sets the "FxCxl" element
     */
    void setFxCxl(x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice fxCxl);
    
    /**
     * Appends and returns a new empty "FxCxl" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.FXCancellation1Choice addNewFxCxl();
    
    /**
     * Unsets the "FxCxl" element
     */
    void unsetFxCxl();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData();
    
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
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 newInstance() {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestV04) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
