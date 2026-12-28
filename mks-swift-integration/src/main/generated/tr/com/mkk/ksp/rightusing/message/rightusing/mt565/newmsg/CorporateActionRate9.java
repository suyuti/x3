/*
 * XML Type:  CorporateActionRate9
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML CorporateActionRate9(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface CorporateActionRate9 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporateActionRate9.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("corporateactionrate9ec3ftype");
    
    /**
     * Gets the "PropsdRate" element
     */
    java.math.BigDecimal getPropsdRate();
    
    /**
     * Gets (as xml) the "PropsdRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetPropsdRate();
    
    /**
     * True if has "PropsdRate" element
     */
    boolean isSetPropsdRate();
    
    /**
     * Sets the "PropsdRate" element
     */
    void setPropsdRate(java.math.BigDecimal propsdRate);
    
    /**
     * Sets (as xml) the "PropsdRate" element
     */
    void xsetPropsdRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate propsdRate);
    
    /**
     * Unsets the "PropsdRate" element
     */
    void unsetPropsdRate();
    
    /**
     * Gets the "OvrsbcptRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice getOvrsbcptRate();
    
    /**
     * True if has "OvrsbcptRate" element
     */
    boolean isSetOvrsbcptRate();
    
    /**
     * Sets the "OvrsbcptRate" element
     */
    void setOvrsbcptRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice ovrsbcptRate);
    
    /**
     * Appends and returns a new empty "OvrsbcptRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RateAndAmountFormat13Choice addNewOvrsbcptRate();
    
    /**
     * Unsets the "OvrsbcptRate" element
     */
    void unsetOvrsbcptRate();
    
    /**
     * Gets the "ReqdTaxtnRate" element
     */
    java.math.BigDecimal getReqdTaxtnRate();
    
    /**
     * Gets (as xml) the "ReqdTaxtnRate" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetReqdTaxtnRate();
    
    /**
     * True if has "ReqdTaxtnRate" element
     */
    boolean isSetReqdTaxtnRate();
    
    /**
     * Sets the "ReqdTaxtnRate" element
     */
    void setReqdTaxtnRate(java.math.BigDecimal reqdTaxtnRate);
    
    /**
     * Sets (as xml) the "ReqdTaxtnRate" element
     */
    void xsetReqdTaxtnRate(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate reqdTaxtnRate);
    
    /**
     * Unsets the "ReqdTaxtnRate" element
     */
    void unsetReqdTaxtnRate();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionRate9) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
