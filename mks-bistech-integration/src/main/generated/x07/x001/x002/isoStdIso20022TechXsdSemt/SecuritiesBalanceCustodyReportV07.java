/*
 * XML Type:  SecuritiesBalanceCustodyReportV07
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML SecuritiesBalanceCustodyReportV07(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public interface SecuritiesBalanceCustodyReportV07 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesBalanceCustodyReportV07.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securitiesbalancecustodyreportv073c65type");
    
    /**
     * Gets the "Pgntn" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Pagination getPgntn();
    
    /**
     * Sets the "Pgntn" element
     */
    void setPgntn(x07.x001.x002.isoStdIso20022TechXsdSemt.Pagination pgntn);
    
    /**
     * Appends and returns a new empty "Pgntn" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Pagination addNewPgntn();
    
    /**
     * Gets the "StmtGnlDtls" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Statement33 getStmtGnlDtls();
    
    /**
     * Sets the "StmtGnlDtls" element
     */
    void setStmtGnlDtls(x07.x001.x002.isoStdIso20022TechXsdSemt.Statement33 stmtGnlDtls);
    
    /**
     * Appends and returns a new empty "StmtGnlDtls" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Statement33 addNewStmtGnlDtls();
    
    /**
     * Gets the "AcctOwnr" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "AcctSvcr" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice getAcctSvcr();
    
    /**
     * True if has "AcctSvcr" element
     */
    boolean isSetAcctSvcr();
    
    /**
     * Sets the "AcctSvcr" element
     */
    void setAcctSvcr(x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice acctSvcr);
    
    /**
     * Appends and returns a new empty "AcctSvcr" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice addNewAcctSvcr();
    
    /**
     * Unsets the "AcctSvcr" element
     */
    void unsetAcctSvcr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount11 addNewSfkpgAcct();
    
    /**
     * Gets array of all "IntrmyInf" elements
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[] getIntrmyInfArray();
    
    /**
     * Gets ith "IntrmyInf" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 getIntrmyInfArray(int i);
    
    /**
     * Returns number of "IntrmyInf" element
     */
    int sizeOfIntrmyInfArray();
    
    /**
     * Sets array of all "IntrmyInf" element
     */
    void setIntrmyInfArray(x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23[] intrmyInfArray);
    
    /**
     * Sets ith "IntrmyInf" element
     */
    void setIntrmyInfArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 intrmyInf);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntrmyInf" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 insertNewIntrmyInf(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntrmyInf" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23 addNewIntrmyInf();
    
    /**
     * Removes the ith "IntrmyInf" element
     */
    void removeIntrmyInf(int i);
    
    /**
     * Gets array of all "BalForAcct" elements
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21[] getBalForAcctArray();
    
    /**
     * Gets ith "BalForAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 getBalForAcctArray(int i);
    
    /**
     * Returns number of "BalForAcct" element
     */
    int sizeOfBalForAcctArray();
    
    /**
     * Sets array of all "BalForAcct" element
     */
    void setBalForAcctArray(x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21[] balForAcctArray);
    
    /**
     * Sets ith "BalForAcct" element
     */
    void setBalForAcctArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 balForAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 insertNewBalForAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 addNewBalForAcct();
    
    /**
     * Removes the ith "BalForAcct" element
     */
    void removeBalForAcct(int i);
    
    /**
     * Gets array of all "SubAcctDtls" elements
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28[] getSubAcctDtlsArray();
    
    /**
     * Gets ith "SubAcctDtls" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 getSubAcctDtlsArray(int i);
    
    /**
     * Returns number of "SubAcctDtls" element
     */
    int sizeOfSubAcctDtlsArray();
    
    /**
     * Sets array of all "SubAcctDtls" element
     */
    void setSubAcctDtlsArray(x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28[] subAcctDtlsArray);
    
    /**
     * Sets ith "SubAcctDtls" element
     */
    void setSubAcctDtlsArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 subAcctDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SubAcctDtls" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 insertNewSubAcctDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SubAcctDtls" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 addNewSubAcctDtls();
    
    /**
     * Removes the ith "SubAcctDtls" element
     */
    void removeSubAcctDtls(int i);
    
    /**
     * Gets the "AcctBaseCcyTtlAmts" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 getAcctBaseCcyTtlAmts();
    
    /**
     * True if has "AcctBaseCcyTtlAmts" element
     */
    boolean isSetAcctBaseCcyTtlAmts();
    
    /**
     * Sets the "AcctBaseCcyTtlAmts" element
     */
    void setAcctBaseCcyTtlAmts(x07.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 acctBaseCcyTtlAmts);
    
    /**
     * Appends and returns a new empty "AcctBaseCcyTtlAmts" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 addNewAcctBaseCcyTtlAmts();
    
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
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 newInstance() {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV07) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
