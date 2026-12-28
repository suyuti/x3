/*
 * XML Type:  SubAccountIdentification37
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML SubAccountIdentification37(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface SubAccountIdentification37 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubAccountIdentification37.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("subaccountidentification375da8type");
    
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
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount14 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount14 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesAccount14 addNewSfkpgAcct();
    
    /**
     * Gets the "ActvtyInd" element
     */
    boolean getActvtyInd();
    
    /**
     * Gets (as xml) the "ActvtyInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetActvtyInd();
    
    /**
     * Sets the "ActvtyInd" element
     */
    void setActvtyInd(boolean actvtyInd);
    
    /**
     * Sets (as xml) the "ActvtyInd" element
     */
    void xsetActvtyInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator actvtyInd);
    
    /**
     * Gets array of all "BalForSubAcct" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25[] getBalForSubAcctArray();
    
    /**
     * Gets ith "BalForSubAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 getBalForSubAcctArray(int i);
    
    /**
     * Returns number of "BalForSubAcct" element
     */
    int sizeOfBalForSubAcctArray();
    
    /**
     * Sets array of all "BalForSubAcct" element
     */
    void setBalForSubAcctArray(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25[] balForSubAcctArray);
    
    /**
     * Sets ith "BalForSubAcct" element
     */
    void setBalForSubAcctArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 balForSubAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "BalForSubAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 insertNewBalForSubAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "BalForSubAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AggregateBalanceInformation25 addNewBalForSubAcct();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubAccountIdentification37) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
