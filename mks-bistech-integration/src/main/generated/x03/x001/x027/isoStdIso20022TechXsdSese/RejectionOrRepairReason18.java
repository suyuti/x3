/*
 * XML Type:  RejectionOrRepairReason18
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese;


/**
 * An XML RejectionOrRepairReason18(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public interface RejectionOrRepairReason18 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RejectionOrRepairReason18.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("rejectionorrepairreason185cc5type");
    
    /**
     * Gets the "Cd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice getCd();
    
    /**
     * Sets the "Cd" element
     */
    void setCd(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice cd);
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionAndRepairReason18Choice addNewCd();
    
    /**
     * Gets the "AddtlRsnInf" element
     */
    java.lang.String getAddtlRsnInf();
    
    /**
     * Gets (as xml) the "AddtlRsnInf" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text xgetAddtlRsnInf();
    
    /**
     * True if has "AddtlRsnInf" element
     */
    boolean isSetAddtlRsnInf();
    
    /**
     * Sets the "AddtlRsnInf" element
     */
    void setAddtlRsnInf(java.lang.String addtlRsnInf);
    
    /**
     * Sets (as xml) the "AddtlRsnInf" element
     */
    void xsetAddtlRsnInf(x03.x001.x027.isoStdIso20022TechXsdSese.Max210Text addtlRsnInf);
    
    /**
     * Unsets the "AddtlRsnInf" element
     */
    void unsetAddtlRsnInf();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 newInstance() {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairReason18) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
