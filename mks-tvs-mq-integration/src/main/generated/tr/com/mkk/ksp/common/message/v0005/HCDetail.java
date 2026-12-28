/*
 * XML Type:  HCDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.HCDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005;


/**
 * An XML HCDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public interface HCDetail extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(HCDetail.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("hcdetail8666type");
    
    /**
     * Gets the "HCCustodianMember" element
     */
    java.lang.String getHCCustodianMember();
    
    /**
     * Gets (as xml) the "HCCustodianMember" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetHCCustodianMember();
    
    /**
     * Sets the "HCCustodianMember" element
     */
    void setHCCustodianMember(java.lang.String hcCustodianMember);
    
    /**
     * Sets (as xml) the "HCCustodianMember" element
     */
    void xsetHCCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode hcCustodianMember);
    
    /**
     * Gets the "HCCustodianAccount" element
     */
    java.lang.String getHCCustodianAccount();
    
    /**
     * Gets (as xml) the "HCCustodianAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetHCCustodianAccount();
    
    /**
     * Sets the "HCCustodianAccount" element
     */
    void setHCCustodianAccount(java.lang.String hcCustodianAccount);
    
    /**
     * Sets (as xml) the "HCCustodianAccount" element
     */
    void xsetHCCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber hcCustodianAccount);
    
    /**
     * Gets the "HCSenderSubAccount" element
     */
    java.lang.String getHCSenderSubAccount();
    
    /**
     * Gets (as xml) the "HCSenderSubAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetHCSenderSubAccount();
    
    /**
     * Sets the "HCSenderSubAccount" element
     */
    void setHCSenderSubAccount(java.lang.String hcSenderSubAccount);
    
    /**
     * Sets (as xml) the "HCSenderSubAccount" element
     */
    void xsetHCSenderSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode hcSenderSubAccount);
    
    /**
     * Gets the "InvestorRegistryNo" element
     */
    java.lang.String getInvestorRegistryNo();
    
    /**
     * Gets (as xml) the "InvestorRegistryNo" element
     */
    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvestorRegistryNo();
    
    /**
     * Sets the "InvestorRegistryNo" element
     */
    void setInvestorRegistryNo(java.lang.String investorRegistryNo);
    
    /**
     * Sets (as xml) the "InvestorRegistryNo" element
     */
    void xsetInvestorRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber investorRegistryNo);
    
    /**
     * Gets the "PLDetail" element
     */
    tr.com.mkk.ksp.common.message.v0005.PLDetail getPLDetail();
    
    /**
     * True if has "PLDetail" element
     */
    boolean isSetPLDetail();
    
    /**
     * Sets the "PLDetail" element
     */
    void setPLDetail(tr.com.mkk.ksp.common.message.v0005.PLDetail plDetail);
    
    /**
     * Appends and returns a new empty "PLDetail" element
     */
    tr.com.mkk.ksp.common.message.v0005.PLDetail addNewPLDetail();
    
    /**
     * Unsets the "PLDetail" element
     */
    void unsetPLDetail();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail newInstance() {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.HCDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.HCDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
