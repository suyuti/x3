/*
 * XML Type:  FaxType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.FaxType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005;


/**
 * An XML FaxType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public interface FaxType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FaxType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("faxtypecb9ftype");
    
    /**
     * Gets the "FaxType" element
     */
    java.lang.String getFaxType();
    
    /**
     * Gets (as xml) the "FaxType" element
     */
    tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 xgetFaxType();
    
    /**
     * Sets the "FaxType" element
     */
    void setFaxType(java.lang.String faxType);
    
    /**
     * Sets (as xml) the "FaxType" element
     */
    void xsetFaxType(tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 faxType);
    
    /**
     * Gets the "IsContactFax" element
     */
    java.lang.String getIsContactFax();
    
    /**
     * Gets (as xml) the "IsContactFax" element
     */
    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsContactFax();
    
    /**
     * Sets the "IsContactFax" element
     */
    void setIsContactFax(java.lang.String isContactFax);
    
    /**
     * Sets (as xml) the "IsContactFax" element
     */
    void xsetIsContactFax(tr.com.mkk.ksp.common.message.v0005.YesNo isContactFax);
    
    /**
     * Gets the "FaxNumber" element
     */
    java.lang.String getFaxNumber();
    
    /**
     * Gets (as xml) the "FaxNumber" element
     */
    org.apache.xmlbeans.XmlString xgetFaxNumber();
    
    /**
     * Sets the "FaxNumber" element
     */
    void setFaxNumber(java.lang.String faxNumber);
    
    /**
     * Sets (as xml) the "FaxNumber" element
     */
    void xsetFaxNumber(org.apache.xmlbeans.XmlString faxNumber);
    
    /**
     * An XML FaxType(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.FaxType$FaxType2.
     */
    public interface FaxType2 extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FaxType2.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("faxtype07a2elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 newValue(java.lang.Object obj) {
              return (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2) type.newValue( obj ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 newInstance() {
              return (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.common.message.v0005.FaxType newInstance() {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.common.message.v0005.FaxType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.common.message.v0005.FaxType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
