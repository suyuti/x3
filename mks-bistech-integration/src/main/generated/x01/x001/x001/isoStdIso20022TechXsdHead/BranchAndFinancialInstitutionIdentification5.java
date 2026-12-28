/*
 * XML Type:  BranchAndFinancialInstitutionIdentification5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead;


/**
 * An XML BranchAndFinancialInstitutionIdentification5(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public interface BranchAndFinancialInstitutionIdentification5 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BranchAndFinancialInstitutionIdentification5.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("branchandfinancialinstitutionidentification51abatype");
    
    /**
     * Gets the "FinInstnId" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 getFinInstnId();
    
    /**
     * Sets the "FinInstnId" element
     */
    void setFinInstnId(x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 finInstnId);
    
    /**
     * Appends and returns a new empty "FinInstnId" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 addNewFinInstnId();
    
    /**
     * Gets the "BrnchId" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 getBrnchId();
    
    /**
     * True if has "BrnchId" element
     */
    boolean isSetBrnchId();
    
    /**
     * Sets the "BrnchId" element
     */
    void setBrnchId(x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 brnchId);
    
    /**
     * Appends and returns a new empty "BrnchId" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 addNewBrnchId();
    
    /**
     * Unsets the "BrnchId" element
     */
    void unsetBrnchId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 newInstance() {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
