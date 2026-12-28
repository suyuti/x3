/*
 * XML Type:  TotalValueInPageAndStatement1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML TotalValueInPageAndStatement1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public interface TotalValueInPageAndStatement1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TotalValueInPageAndStatement1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("totalvalueinpageandstatement1bae4type");
    
    /**
     * Gets the "TtlHldgsValOfPg" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlHldgsValOfPg();
    
    /**
     * True if has "TtlHldgsValOfPg" element
     */
    boolean isSetTtlHldgsValOfPg();
    
    /**
     * Sets the "TtlHldgsValOfPg" element
     */
    void setTtlHldgsValOfPg(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlHldgsValOfPg);
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfPg" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlHldgsValOfPg();
    
    /**
     * Unsets the "TtlHldgsValOfPg" element
     */
    void unsetTtlHldgsValOfPg();
    
    /**
     * Gets the "TtlHldgsValOfStmt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlHldgsValOfStmt();
    
    /**
     * Sets the "TtlHldgsValOfStmt" element
     */
    void setTtlHldgsValOfStmt(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlHldgsValOfStmt);
    
    /**
     * Appends and returns a new empty "TtlHldgsValOfStmt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlHldgsValOfStmt();
    
    /**
     * Gets the "TtlBookValOfStmt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlBookValOfStmt();
    
    /**
     * True if has "TtlBookValOfStmt" element
     */
    boolean isSetTtlBookValOfStmt();
    
    /**
     * Sets the "TtlBookValOfStmt" element
     */
    void setTtlBookValOfStmt(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlBookValOfStmt);
    
    /**
     * Appends and returns a new empty "TtlBookValOfStmt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlBookValOfStmt();
    
    /**
     * Unsets the "TtlBookValOfStmt" element
     */
    void unsetTtlBookValOfStmt();
    
    /**
     * Gets the "TtlElgblCollVal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getTtlElgblCollVal();
    
    /**
     * True if has "TtlElgblCollVal" element
     */
    boolean isSetTtlElgblCollVal();
    
    /**
     * Sets the "TtlElgblCollVal" element
     */
    void setTtlElgblCollVal(x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 ttlElgblCollVal);
    
    /**
     * Appends and returns a new empty "TtlElgblCollVal" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewTtlElgblCollVal();
    
    /**
     * Unsets the "TtlElgblCollVal" element
     */
    void unsetTtlElgblCollVal();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 newInstance() {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.TotalValueInPageAndStatement1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
