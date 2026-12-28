/*
 * XML Type:  BranchData2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead;


/**
 * An XML BranchData2(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public interface BranchData2 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BranchData2.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("branchdata27d89type");
    
    /**
     * Gets the "Id" element
     */
    java.lang.String getId();
    
    /**
     * Gets (as xml) the "Id" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetId();
    
    /**
     * True if has "Id" element
     */
    boolean isSetId();
    
    /**
     * Sets the "Id" element
     */
    void setId(java.lang.String id);
    
    /**
     * Sets (as xml) the "Id" element
     */
    void xsetId(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text id);
    
    /**
     * Unsets the "Id" element
     */
    void unsetId();
    
    /**
     * Gets the "Nm" element
     */
    java.lang.String getNm();
    
    /**
     * Gets (as xml) the "Nm" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text xgetNm();
    
    /**
     * True if has "Nm" element
     */
    boolean isSetNm();
    
    /**
     * Sets the "Nm" element
     */
    void setNm(java.lang.String nm);
    
    /**
     * Sets (as xml) the "Nm" element
     */
    void xsetNm(x01.x001.x001.isoStdIso20022TechXsdHead.Max140Text nm);
    
    /**
     * Unsets the "Nm" element
     */
    void unsetNm();
    
    /**
     * Gets the "PstlAdr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 getPstlAdr();
    
    /**
     * True if has "PstlAdr" element
     */
    boolean isSetPstlAdr();
    
    /**
     * Sets the "PstlAdr" element
     */
    void setPstlAdr(x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 pstlAdr);
    
    /**
     * Appends and returns a new empty "PstlAdr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.PostalAddress6 addNewPstlAdr();
    
    /**
     * Unsets the "PstlAdr" element
     */
    void unsetPstlAdr();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 newInstance() {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
