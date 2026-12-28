/*
 * XML Type:  OpenAccountType
 * Namespace: http://ksp.mkk.com.tr/account/message/account/v0_005
 * Java type: tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.account.v0005;


/**
 * An XML OpenAccountType(@http://ksp.mkk.com.tr/account/message/account/v0_005).
 *
 * This is a complex type.
 */
public interface OpenAccountType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OpenAccountType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("openaccounttype94f3type");
    
    /**
     * Gets the "InstCode" element
     */
    java.lang.String getInstCode();
    
    /**
     * Gets (as xml) the "InstCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
    
    /**
     * Sets the "InstCode" element
     */
    void setInstCode(java.lang.String instCode);
    
    /**
     * Sets (as xml) the "InstCode" element
     */
    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
    
    /**
     * Gets the "InvsAccNo" element
     */
    java.lang.String getInvsAccNo();
    
    /**
     * Gets (as xml) the "InvsAccNo" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
    
    /**
     * Sets the "InvsAccNo" element
     */
    void setInvsAccNo(java.lang.String invsAccNo);
    
    /**
     * Sets (as xml) the "InvsAccNo" element
     */
    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
    
    /**
     * Gets the "IBAN" element
     */
    java.lang.String getIBAN();
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    tr.com.mkk.ksp.common.message.v0005.IBAN xgetIBAN();
    
    /**
     * True if has "IBAN" element
     */
    boolean isSetIBAN();
    
    /**
     * Sets the "IBAN" element
     */
    void setIBAN(java.lang.String iban);
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    void xsetIBAN(tr.com.mkk.ksp.common.message.v0005.IBAN iban);
    
    /**
     * Unsets the "IBAN" element
     */
    void unsetIBAN();
    
    /**
     * Gets the "OpenReasonCode" element
     */
    java.lang.String getOpenReasonCode();
    
    /**
     * Gets (as xml) the "OpenReasonCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode xgetOpenReasonCode();
    
    /**
     * Sets the "OpenReasonCode" element
     */
    void setOpenReasonCode(java.lang.String openReasonCode);
    
    /**
     * Sets (as xml) the "OpenReasonCode" element
     */
    void xsetOpenReasonCode(tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode openReasonCode);
    
    /**
     * Gets the "ProcessStatus" element
     */
    java.lang.String getProcessStatus();
    
    /**
     * Gets (as xml) the "ProcessStatus" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus xgetProcessStatus();
    
    /**
     * Sets the "ProcessStatus" element
     */
    void setProcessStatus(java.lang.String processStatus);
    
    /**
     * Sets (as xml) the "ProcessStatus" element
     */
    void xsetProcessStatus(tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus processStatus);
    
    /**
     * Gets the "AccClass" element
     */
    java.lang.String getAccClass();
    
    /**
     * Gets (as xml) the "AccClass" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountClassCode xgetAccClass();
    
    /**
     * Sets the "AccClass" element
     */
    void setAccClass(java.lang.String accClass);
    
    /**
     * Sets (as xml) the "AccClass" element
     */
    void xsetAccClass(tr.com.mkk.ksp.common.message.v0005.AccountClassCode accClass);
    
    /**
     * Gets the "CsdInstCode" element
     */
    java.lang.String getCsdInstCode();
    
    /**
     * Gets (as xml) the "CsdInstCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
    
    /**
     * True if has "CsdInstCode" element
     */
    boolean isSetCsdInstCode();
    
    /**
     * Sets the "CsdInstCode" element
     */
    void setCsdInstCode(java.lang.String csdInstCode);
    
    /**
     * Sets (as xml) the "CsdInstCode" element
     */
    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
    
    /**
     * Unsets the "CsdInstCode" element
     */
    void unsetCsdInstCode();
    
    /**
     * Gets the "PortfolioCode" element
     */
    java.lang.String getPortfolioCode();
    
    /**
     * Gets (as xml) the "PortfolioCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.PortfolioCode xgetPortfolioCode();
    
    /**
     * True if has "PortfolioCode" element
     */
    boolean isSetPortfolioCode();
    
    /**
     * Sets the "PortfolioCode" element
     */
    void setPortfolioCode(java.lang.String portfolioCode);
    
    /**
     * Sets (as xml) the "PortfolioCode" element
     */
    void xsetPortfolioCode(tr.com.mkk.ksp.common.message.v0005.PortfolioCode portfolioCode);
    
    /**
     * Unsets the "PortfolioCode" element
     */
    void unsetPortfolioCode();
    
    /**
     * Gets the "InvestmentFundCHMbrCode" element
     */
    java.lang.String getInvestmentFundCHMbrCode();
    
    /**
     * Gets (as xml) the "InvestmentFundCHMbrCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode();
    
    /**
     * True if has "InvestmentFundCHMbrCode" element
     */
    boolean isSetInvestmentFundCHMbrCode();
    
    /**
     * Sets the "InvestmentFundCHMbrCode" element
     */
    void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode);
    
    /**
     * Sets (as xml) the "InvestmentFundCHMbrCode" element
     */
    void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode);
    
    /**
     * Unsets the "InvestmentFundCHMbrCode" element
     */
    void unsetInvestmentFundCHMbrCode();
    
    /**
     * Gets the "TrustCompanyCHMbrCode" element
     */
    java.lang.String getTrustCompanyCHMbrCode();
    
    /**
     * Gets (as xml) the "TrustCompanyCHMbrCode" element
     */
    tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetTrustCompanyCHMbrCode();
    
    /**
     * True if has "TrustCompanyCHMbrCode" element
     */
    boolean isSetTrustCompanyCHMbrCode();
    
    /**
     * Sets the "TrustCompanyCHMbrCode" element
     */
    void setTrustCompanyCHMbrCode(java.lang.String trustCompanyCHMbrCode);
    
    /**
     * Sets (as xml) the "TrustCompanyCHMbrCode" element
     */
    void xsetTrustCompanyCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode trustCompanyCHMbrCode);
    
    /**
     * Unsets the "TrustCompanyCHMbrCode" element
     */
    void unsetTrustCompanyCHMbrCode();
    
    /**
     * Gets the "RegisteredBearedAccount" element
     */
    java.lang.String getRegisteredBearedAccount();
    
    /**
     * Gets (as xml) the "RegisteredBearedAccount" element
     */
    tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount xgetRegisteredBearedAccount();
    
    /**
     * Sets the "RegisteredBearedAccount" element
     */
    void setRegisteredBearedAccount(java.lang.String registeredBearedAccount);
    
    /**
     * Sets (as xml) the "RegisteredBearedAccount" element
     */
    void xsetRegisteredBearedAccount(tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount registeredBearedAccount);
    
    /**
     * Gets the "AccountJointType" element
     */
    java.lang.String getAccountJointType();
    
    /**
     * Gets (as xml) the "AccountJointType" element
     */
    tr.com.mkk.ksp.common.message.v0005.AccountJointType xgetAccountJointType();
    
    /**
     * True if has "AccountJointType" element
     */
    boolean isSetAccountJointType();
    
    /**
     * Sets the "AccountJointType" element
     */
    void setAccountJointType(java.lang.String accountJointType);
    
    /**
     * Sets (as xml) the "AccountJointType" element
     */
    void xsetAccountJointType(tr.com.mkk.ksp.common.message.v0005.AccountJointType accountJointType);
    
    /**
     * Unsets the "AccountJointType" element
     */
    void unsetAccountJointType();
    
    /**
     * Gets the "InvsBlockage" element
     */
    java.lang.String getInvsBlockage();
    
    /**
     * Gets (as xml) the "InvsBlockage" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNo xgetInvsBlockage();
    
    /**
     * True if has "InvsBlockage" element
     */
    boolean isSetInvsBlockage();
    
    /**
     * Sets the "InvsBlockage" element
     */
    void setInvsBlockage(java.lang.String invsBlockage);
    
    /**
     * Sets (as xml) the "InvsBlockage" element
     */
    void xsetInvsBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo invsBlockage);
    
    /**
     * Unsets the "InvsBlockage" element
     */
    void unsetInvsBlockage();
    
    /**
     * Gets the "VOB" element
     */
    java.lang.String getVOB();
    
    /**
     * Gets (as xml) the "VOB" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNo xgetVOB();
    
    /**
     * True if has "VOB" element
     */
    boolean isSetVOB();
    
    /**
     * Sets the "VOB" element
     */
    void setVOB(java.lang.String vob);
    
    /**
     * Sets (as xml) the "VOB" element
     */
    void xsetVOB(tr.com.mkk.ksp.common.message.v0005.YesNo vob);
    
    /**
     * Unsets the "VOB" element
     */
    void unsetVOB();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType newInstance() {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
