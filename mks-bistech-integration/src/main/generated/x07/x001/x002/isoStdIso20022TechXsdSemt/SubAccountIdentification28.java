/*
 * XML Type:  SubAccountIdentification28
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML SubAccountIdentification28(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public interface SubAccountIdentification28 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubAccountIdentification28.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("subaccountidentification287648type");
    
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
     * Gets the "SfkpgAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesAccount14 addNewSfkpgAcct();
    
    /**
     * Gets the "ActvtyInd" element
     */
    boolean getActvtyInd();
    
    /**
     * Gets (as xml) the "ActvtyInd" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator xgetActvtyInd();
    
    /**
     * Sets the "ActvtyInd" element
     */
    void setActvtyInd(boolean actvtyInd);
    
    /**
     * Sets (as xml) the "ActvtyInd" element
     */
    void xsetActvtyInd(x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator actvtyInd);
    
    /**
     * Gets array of all "BalForSubAcct" elements
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21[] getBalForSubAcctArray();
    
    /**
     * Gets ith "BalForSubAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 getBalForSubAcctArray(int i);
    
    /**
     * Returns number of "BalForSubAcct" element
     */
    int sizeOfBalForSubAcctArray();
    
    /**
     * Sets array of all "BalForSubAcct" element
     */
    void setBalForSubAcctArray(x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21[] balForSubAcctArray);
    
    /**
     * Sets ith "BalForSubAcct" element
     */
    void setBalForSubAcctArray(int i, x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 balForSubAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForSubAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 insertNewBalForSubAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForSubAcct" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AggregateBalanceInformation21 addNewBalForSubAcct();
    
    /**
     * Removes the ith "BalForSubAcct" element
     */
    void removeBalForSubAcct(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 newInstance() {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.SubAccountIdentification28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
