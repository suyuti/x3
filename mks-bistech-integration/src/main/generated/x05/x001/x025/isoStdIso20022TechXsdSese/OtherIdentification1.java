/*
 * XML Type:  OtherIdentification1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML OtherIdentification1(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface OtherIdentification1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtherIdentification1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("otheridentification15528type");
    
    /**
     * Gets the "Id" element
     */
    java.lang.String getId();
    
    /**
     * Gets (as xml) the "Id" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetId();
    
    /**
     * Sets the "Id" element
     */
    void setId(java.lang.String id);
    
    /**
     * Sets (as xml) the "Id" element
     */
    void xsetId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text id);
    
    /**
     * Gets the "Sfx" element
     */
    java.lang.String getSfx();
    
    /**
     * Gets (as xml) the "Sfx" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text xgetSfx();
    
    /**
     * True if has "Sfx" element
     */
    boolean isSetSfx();
    
    /**
     * Sets the "Sfx" element
     */
    void setSfx(java.lang.String sfx);
    
    /**
     * Sets (as xml) the "Sfx" element
     */
    void xsetSfx(x05.x001.x025.isoStdIso20022TechXsdSese.Max16Text sfx);
    
    /**
     * Unsets the "Sfx" element
     */
    void unsetSfx();
    
    /**
     * Gets the "Tp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice getTp();
    
    /**
     * Sets the "Tp" element
     */
    void setTp(x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice tp);
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.IdentificationSource3Choice addNewTp();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
