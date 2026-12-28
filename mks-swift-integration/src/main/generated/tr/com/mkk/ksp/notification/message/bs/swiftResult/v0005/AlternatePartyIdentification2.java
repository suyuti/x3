/*
 * XML Type:  AlternatePartyIdentification2
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML AlternatePartyIdentification2(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface AlternatePartyIdentification2 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AlternatePartyIdentification2.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("alternatepartyidentification2fcfdtype");
    
    /**
     * Gets the "IdTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.IdentificationType4Choice getIdTp();
    
    /**
     * Sets the "IdTp" element
     */
    void setIdTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.IdentificationType4Choice idTp);
    
    /**
     * Appends and returns a new empty "IdTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.IdentificationType4Choice addNewIdTp();
    
    /**
     * Gets the "Ctry" element
     */
    java.lang.String getCtry();
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode xgetCtry();
    
    /**
     * Sets the "Ctry" element
     */
    void setCtry(java.lang.String ctry);
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    void xsetCtry(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode ctry);
    
    /**
     * Gets the "AltrnId" element
     */
    java.lang.String getAltrnId();
    
    /**
     * Gets (as xml) the "AltrnId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetAltrnId();
    
    /**
     * Sets the "AltrnId" element
     */
    void setAltrnId(java.lang.String altrnId);
    
    /**
     * Sets (as xml) the "AltrnId" element
     */
    void xsetAltrnId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text altrnId);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
