/*
 * XML Type:  DocumentIdentification20
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML DocumentIdentification20(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface DocumentIdentification20 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DocumentIdentification20.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("documentidentification200696type");
    
    /**
     * Gets the "Id" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice getId();
    
    /**
     * Sets the "Id" element
     */
    void setId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice id);
    
    /**
     * Appends and returns a new empty "Id" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice addNewId();
    
    /**
     * Gets the "DocNb" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice getDocNb();
    
    /**
     * True if has "DocNb" element
     */
    boolean isSetDocNb();
    
    /**
     * Sets the "DocNb" element
     */
    void setDocNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice docNb);
    
    /**
     * Appends and returns a new empty "DocNb" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice addNewDocNb();
    
    /**
     * Unsets the "DocNb" element
     */
    void unsetDocNb();
    
    /**
     * Gets the "LkgTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice getLkgTp();
    
    /**
     * True if has "LkgTp" element
     */
    boolean isSetLkgTp();
    
    /**
     * Sets the "LkgTp" element
     */
    void setLkgTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice lkgTp);
    
    /**
     * Appends and returns a new empty "LkgTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice addNewLkgTp();
    
    /**
     * Unsets the "LkgTp" element
     */
    void unsetLkgTp();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
