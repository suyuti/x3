/*
 * XML Type:  SecuritiesBalanceCustodyReportV08
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML SecuritiesBalanceCustodyReportV08(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface SecuritiesBalanceCustodyReportV08 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesBalanceCustodyReportV08.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiesbalancecustodyreportv084502type");
    
    /**
     * Gets the "Pgntn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Pagination getPgntn();
    
    /**
     * Sets the "Pgntn" element
     */
    void setPgntn(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Pagination pgntn);
    
    /**
     * Appends and returns a new empty "Pgntn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Pagination addNewPgntn();
    
    /**
     * Gets the "StmtGnlDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 getStmtGnlDtls();
    
    /**
     * Sets the "StmtGnlDtls" element
     */
    void setStmtGnlDtls(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 stmtGnlDtls);
    
    /**
     * Appends and returns a new empty "StmtGnlDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Statement33 addNewStmtGnlDtls();
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "AcctSvcr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice getAcctSvcr();
    
    /**
     * True if has "AcctSvcr" element
     */
    boolean isSetAcctSvcr();
    
    /**
     * Sets the "AcctSvcr" element
     */
    void setAcctSvcr(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice acctSvcr);
    
    /**
     * Appends and returns a new empty "AcctSvcr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice addNewAcctSvcr();
    
    /**
     * Unsets the "AcctSvcr" element
     */
    void unsetAcctSvcr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount11 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount11 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount11 addNewSfkpgAcct();
    
    /**
     * Gets array of all "IntrmyInf" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23[] getIntrmyInfArray();
    
    /**
     * Gets ith "IntrmyInf" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23 getIntrmyInfArray(int i);
    
    /**
     * Returns number of "IntrmyInf" element
     */
    int sizeOfIntrmyInfArray();
    
    /**
     * Sets array of all "IntrmyInf" element
     */
    void setIntrmyInfArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23[] intrmyInfArray);
    
    /**
     * Sets ith "IntrmyInf" element
     */
    void setIntrmyInfArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23 intrmyInf);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntrmyInf" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23 insertNewIntrmyInf(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntrmyInf" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23 addNewIntrmyInf();
    
    /**
     * Removes the ith "IntrmyInf" element
     */
    void removeIntrmyInf(int i);
    
    /**
     * Gets array of all "BalForAcct" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25[] getBalForAcctArray();
    
    /**
     * Gets ith "BalForAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 getBalForAcctArray(int i);
    
    /**
     * Returns number of "BalForAcct" element
     */
    int sizeOfBalForAcctArray();
    
    /**
     * Sets array of all "BalForAcct" element
     */
    void setBalForAcctArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25[] balForAcctArray);
    
    /**
     * Sets ith "BalForAcct" element
     */
    void setBalForAcctArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 balForAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 insertNewBalForAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 addNewBalForAcct();
    
    /**
     * Removes the ith "BalForAcct" element
     */
    void removeBalForAcct(int i);
    
    /**
     * Gets array of all "SubAcctDtls" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37[] getSubAcctDtlsArray();
    
    /**
     * Gets ith "SubAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 getSubAcctDtlsArray(int i);
    
    /**
     * Returns number of "SubAcctDtls" element
     */
    int sizeOfSubAcctDtlsArray();
    
    /**
     * Sets array of all "SubAcctDtls" element
     */
    void setSubAcctDtlsArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37[] subAcctDtlsArray);
    
    /**
     * Sets ith "SubAcctDtls" element
     */
    void setSubAcctDtlsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 subAcctDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SubAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 insertNewSubAcctDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SubAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 addNewSubAcctDtls();
    
    /**
     * Removes the ith "SubAcctDtls" element
     */
    void removeSubAcctDtls(int i);
    
    /**
     * Gets the "AcctBaseCcyTtlAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TotalValueInPageAndStatement1 getAcctBaseCcyTtlAmts();
    
    /**
     * True if has "AcctBaseCcyTtlAmts" element
     */
    boolean isSetAcctBaseCcyTtlAmts();
    
    /**
     * Sets the "AcctBaseCcyTtlAmts" element
     */
    void setAcctBaseCcyTtlAmts(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TotalValueInPageAndStatement1 acctBaseCcyTtlAmts);
    
    /**
     * Appends and returns a new empty "AcctBaseCcyTtlAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.TotalValueInPageAndStatement1 addNewAcctBaseCcyTtlAmts();
    
    /**
     * Unsets the "AcctBaseCcyTtlAmts" element
     */
    void unsetAcctBaseCcyTtlAmts();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
