/*
 * XML Type:  SecurityIdentification14
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese;


/**
 * An XML SecurityIdentification14(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public interface SecurityIdentification14 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityIdentification14.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("securityidentification140b6etype");
    
    /**
     * Gets the "ISIN" element
     */
    java.lang.String getISIN();
    
    /**
     * Gets (as xml) the "ISIN" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier xgetISIN();
    
    /**
     * True if has "ISIN" element
     */
    boolean isSetISIN();
    
    /**
     * Sets the "ISIN" element
     */
    void setISIN(java.lang.String isin);
    
    /**
     * Sets (as xml) the "ISIN" element
     */
    void xsetISIN(x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier isin);
    
    /**
     * Unsets the "ISIN" element
     */
    void unsetISIN();
    
    /**
     * Gets array of all "OthrId" elements
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[] getOthrIdArray();
    
    /**
     * Gets ith "OthrId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 getOthrIdArray(int i);
    
    /**
     * Returns number of "OthrId" element
     */
    int sizeOfOthrIdArray();
    
    /**
     * Sets array of all "OthrId" element
     */
    void setOthrIdArray(x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[] othrIdArray);
    
    /**
     * Sets ith "OthrId" element
     */
    void setOthrIdArray(int i, x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 othrId);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OthrId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 insertNewOthrId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OthrId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 addNewOthrId();
    
    /**
     * Removes the ith "OthrId" element
     */
    void removeOthrId(int i);
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text xgetDesc();
    
    /**
     * True if has "Desc" element
     */
    boolean isSetDesc();
    
    /**
     * Sets the "Desc" element
     */
    void setDesc(java.lang.String desc);
    
    /**
     * Sets (as xml) the "Desc" element
     */
    void xsetDesc(x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 newInstance() {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
