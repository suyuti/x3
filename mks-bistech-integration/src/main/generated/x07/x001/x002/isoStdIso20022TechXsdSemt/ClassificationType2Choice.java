/*
 * XML Type:  ClassificationType2Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML ClassificationType2Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public interface ClassificationType2Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClassificationType2Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("classificationtype2choice6ce8type");
    
    /**
     * Gets the "ClssfctnFinInstrm" element
     */
    java.lang.String getClssfctnFinInstrm();
    
    /**
     * Gets (as xml) the "ClssfctnFinInstrm" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.CFIIdentifier xgetClssfctnFinInstrm();
    
    /**
     * True if has "ClssfctnFinInstrm" element
     */
    boolean isSetClssfctnFinInstrm();
    
    /**
     * Sets the "ClssfctnFinInstrm" element
     */
    void setClssfctnFinInstrm(java.lang.String clssfctnFinInstrm);
    
    /**
     * Sets (as xml) the "ClssfctnFinInstrm" element
     */
    void xsetClssfctnFinInstrm(x07.x001.x002.isoStdIso20022TechXsdSemt.CFIIdentifier clssfctnFinInstrm);
    
    /**
     * Unsets the "ClssfctnFinInstrm" element
     */
    void unsetClssfctnFinInstrm();
    
    /**
     * Gets the "AltrnClssfctn" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 getAltrnClssfctn();
    
    /**
     * True if has "AltrnClssfctn" element
     */
    boolean isSetAltrnClssfctn();
    
    /**
     * Sets the "AltrnClssfctn" element
     */
    void setAltrnClssfctn(x07.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 altrnClssfctn);
    
    /**
     * Appends and returns a new empty "AltrnClssfctn" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 addNewAltrnClssfctn();
    
    /**
     * Unsets the "AltrnClssfctn" element
     */
    void unsetAltrnClssfctn();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice newInstance() {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.ClassificationType2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
