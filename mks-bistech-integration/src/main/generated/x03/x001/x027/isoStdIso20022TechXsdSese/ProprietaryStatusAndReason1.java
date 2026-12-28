/*
 * XML Type:  ProprietaryStatusAndReason1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese;


/**
 * An XML ProprietaryStatusAndReason1(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public interface ProprietaryStatusAndReason1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProprietaryStatusAndReason1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("proprietarystatusandreason13222type");
    
    /**
     * Gets the "PrtrySts" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 getPrtrySts();
    
    /**
     * Sets the "PrtrySts" element
     */
    void setPrtrySts(x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 prtrySts);
    
    /**
     * Appends and returns a new empty "PrtrySts" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 addNewPrtrySts();
    
    /**
     * Gets array of all "PrtryRsn" elements
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[] getPrtryRsnArray();
    
    /**
     * Gets ith "PrtryRsn" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 getPrtryRsnArray(int i);
    
    /**
     * Returns number of "PrtryRsn" element
     */
    int sizeOfPrtryRsnArray();
    
    /**
     * Sets array of all "PrtryRsn" element
     */
    void setPrtryRsnArray(x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[] prtryRsnArray);
    
    /**
     * Sets ith "PrtryRsn" element
     */
    void setPrtryRsnArray(int i, x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 prtryRsn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PrtryRsn" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 insertNewPrtryRsn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PrtryRsn" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewPrtryRsn();
    
    /**
     * Removes the ith "PrtryRsn" element
     */
    void removePrtryRsn(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 newInstance() {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
