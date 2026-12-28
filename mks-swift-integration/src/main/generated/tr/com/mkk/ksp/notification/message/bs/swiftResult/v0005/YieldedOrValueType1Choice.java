/*
 * XML Type:  YieldedOrValueType1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML YieldedOrValueType1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface YieldedOrValueType1Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(YieldedOrValueType1Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("yieldedorvaluetype1choice7ffftype");
    
    /**
     * Gets the "Yldd" element
     */
    boolean getYldd();
    
    /**
     * Gets (as xml) the "Yldd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetYldd();
    
    /**
     * True if has "Yldd" element
     */
    boolean isSetYldd();
    
    /**
     * Sets the "Yldd" element
     */
    void setYldd(boolean yldd);
    
    /**
     * Sets (as xml) the "Yldd" element
     */
    void xsetYldd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator yldd);
    
    /**
     * Unsets the "Yldd" element
     */
    void unsetYldd();
    
    /**
     * Gets the "ValTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code.Enum getValTp();
    
    /**
     * Gets (as xml) the "ValTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code xgetValTp();
    
    /**
     * True if has "ValTp" element
     */
    boolean isSetValTp();
    
    /**
     * Sets the "ValTp" element
     */
    void setValTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code.Enum valTp);
    
    /**
     * Sets (as xml) the "ValTp" element
     */
    void xsetValTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code valTp);
    
    /**
     * Unsets the "ValTp" element
     */
    void unsetValTp();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
