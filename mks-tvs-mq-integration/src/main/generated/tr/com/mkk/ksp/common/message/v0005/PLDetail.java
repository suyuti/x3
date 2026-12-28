/*
 * XML Type:  PLDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.PLDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005;


/**
 * An XML PLDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public interface PLDetail extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PLDetail.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pldetail6527type");
    
    /**
     * Gets the "PLCustodianMember" element
     */
    java.lang.String getPLCustodianMember();
    
    /**
     * Gets (as xml) the "PLCustodianMember" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLCustodianMember();
    
    /**
     * Sets the "PLCustodianMember" element
     */
    void setPLCustodianMember(java.lang.String plCustodianMember);
    
    /**
     * Sets (as xml) the "PLCustodianMember" element
     */
    void xsetPLCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode plCustodianMember);
    
    /**
     * Gets the "PLCustodianAccount" element
     */
    java.lang.String getPLCustodianAccount();
    
    /**
     * Gets (as xml) the "PLCustodianAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCustodianAccount();
    
    /**
     * Sets the "PLCustodianAccount" element
     */
    void setPLCustodianAccount(java.lang.String plCustodianAccount);
    
    /**
     * Sets (as xml) the "PLCustodianAccount" element
     */
    void xsetPLCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCustodianAccount);
    
    /**
     * Gets the "PLCustodianSubAccount" element
     */
    java.lang.String getPLCustodianSubAccount();
    
    /**
     * Gets (as xml) the "PLCustodianSubAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCustodianSubAccount();
    
    /**
     * Sets the "PLCustodianSubAccount" element
     */
    void setPLCustodianSubAccount(java.lang.String plCustodianSubAccount);
    
    /**
     * Sets (as xml) the "PLCustodianSubAccount" element
     */
    void xsetPLCustodianSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCustodianSubAccount);
    
    /**
     * Gets the "PLSenderMember" element
     */
    java.lang.String getPLSenderMember();
    
    /**
     * Gets (as xml) the "PLSenderMember" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLSenderMember();
    
    /**
     * Sets the "PLSenderMember" element
     */
    void setPLSenderMember(java.lang.String plSenderMember);
    
    /**
     * Sets (as xml) the "PLSenderMember" element
     */
    void xsetPLSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode plSenderMember);
    
    /**
     * Gets the "PLSenderAccount" element
     */
    java.lang.String getPLSenderAccount();
    
    /**
     * Gets (as xml) the "PLSenderAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSenderAccount();
    
    /**
     * Sets the "PLSenderAccount" element
     */
    void setPLSenderAccount(java.lang.String plSenderAccount);
    
    /**
     * Sets (as xml) the "PLSenderAccount" element
     */
    void xsetPLSenderAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSenderAccount);
    
    /**
     * Gets the "PLReason" element
     */
    tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
    
    /**
     * Gets (as xml) the "PLReason" element
     */
    tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
    
    /**
     * Sets the "PLReason" element
     */
    void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
    
    /**
     * Sets (as xml) the "PLReason" element
     */
    void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
    
    /**
     * Gets the "PLReference" element
     */
    java.lang.String getPLReference();
    
    /**
     * Gets (as xml) the "PLReference" element
     */
    tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLReference();
    
    /**
     * Sets the "PLReference" element
     */
    void setPLReference(java.lang.String plReference);
    
    /**
     * Sets (as xml) the "PLReference" element
     */
    void xsetPLReference(tr.com.mkk.ksp.common.message.v0005.MessageReference plReference);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail newInstance() {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.PLDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.PLDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
