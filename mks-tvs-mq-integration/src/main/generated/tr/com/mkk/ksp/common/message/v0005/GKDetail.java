/*
 * XML Type:  GKDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.GKDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005;


/**
 * An XML GKDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public interface GKDetail extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GKDetail.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("gkdetailda0ftype");
    
    /**
     * Gets the "GKCustodianMember" element
     */
    java.lang.String getGKCustodianMember();
    
    /**
     * Gets (as xml) the "GKCustodianMember" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetGKCustodianMember();
    
    /**
     * Sets the "GKCustodianMember" element
     */
    void setGKCustodianMember(java.lang.String gkCustodianMember);
    
    /**
     * Sets (as xml) the "GKCustodianMember" element
     */
    void xsetGKCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode gkCustodianMember);
    
    /**
     * Gets the "GKCustodianAccount" element
     */
    java.lang.String getGKCustodianAccount();
    
    /**
     * Gets (as xml) the "GKCustodianAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetGKCustodianAccount();
    
    /**
     * Sets the "GKCustodianAccount" element
     */
    void setGKCustodianAccount(java.lang.String gkCustodianAccount);
    
    /**
     * Sets (as xml) the "GKCustodianAccount" element
     */
    void xsetGKCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber gkCustodianAccount);
    
    /**
     * Gets the "GKSenderSubAccount" element
     */
    java.lang.String getGKSenderSubAccount();
    
    /**
     * Gets (as xml) the "GKSenderSubAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetGKSenderSubAccount();
    
    /**
     * Sets the "GKSenderSubAccount" element
     */
    void setGKSenderSubAccount(java.lang.String gkSenderSubAccount);
    
    /**
     * Sets (as xml) the "GKSenderSubAccount" element
     */
    void xsetGKSenderSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode gkSenderSubAccount);
    
    /**
     * Gets the "GKReference" element
     */
    java.lang.String getGKReference();
    
    /**
     * Gets (as xml) the "GKReference" element
     */
    tr.com.mkk.ksp.common.message.v0005.MessageReference xgetGKReference();
    
    /**
     * Sets the "GKReference" element
     */
    void setGKReference(java.lang.String gkReference);
    
    /**
     * Sets (as xml) the "GKReference" element
     */
    void xsetGKReference(tr.com.mkk.ksp.common.message.v0005.MessageReference gkReference);
    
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
     * Gets the "HCDetail" element
     */
    tr.com.mkk.ksp.common.message.v0005.HCDetail getHCDetail();
    
    /**
     * True if has "HCDetail" element
     */
    boolean isSetHCDetail();
    
    /**
     * Sets the "HCDetail" element
     */
    void setHCDetail(tr.com.mkk.ksp.common.message.v0005.HCDetail hcDetail);
    
    /**
     * Appends and returns a new empty "HCDetail" element
     */
    tr.com.mkk.ksp.common.message.v0005.HCDetail addNewHCDetail();
    
    /**
     * Unsets the "HCDetail" element
     */
    void unsetHCDetail();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail newInstance() {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.GKDetail parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
