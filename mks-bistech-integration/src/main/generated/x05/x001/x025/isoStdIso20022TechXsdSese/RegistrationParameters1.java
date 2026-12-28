/*
 * XML Type:  RegistrationParameters1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML RegistrationParameters1(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface RegistrationParameters1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RegistrationParameters1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("registrationparameters113fftype");
    
    /**
     * Gets the "CertfctnId" element
     */
    java.lang.String getCertfctnId();
    
    /**
     * Gets (as xml) the "CertfctnId" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetCertfctnId();
    
    /**
     * True if has "CertfctnId" element
     */
    boolean isSetCertfctnId();
    
    /**
     * Sets the "CertfctnId" element
     */
    void setCertfctnId(java.lang.String certfctnId);
    
    /**
     * Sets (as xml) the "CertfctnId" element
     */
    void xsetCertfctnId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text certfctnId);
    
    /**
     * Unsets the "CertfctnId" element
     */
    void unsetCertfctnId();
    
    /**
     * Gets the "CertfctnDtTm" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getCertfctnDtTm();
    
    /**
     * True if has "CertfctnDtTm" element
     */
    boolean isSetCertfctnDtTm();
    
    /**
     * Sets the "CertfctnDtTm" element
     */
    void setCertfctnDtTm(x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice certfctnDtTm);
    
    /**
     * Appends and returns a new empty "CertfctnDtTm" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewCertfctnDtTm();
    
    /**
     * Unsets the "CertfctnDtTm" element
     */
    void unsetCertfctnDtTm();
    
    /**
     * Gets the "RegarAcct" element
     */
    java.lang.String getRegarAcct();
    
    /**
     * Gets (as xml) the "RegarAcct" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetRegarAcct();
    
    /**
     * True if has "RegarAcct" element
     */
    boolean isSetRegarAcct();
    
    /**
     * Sets the "RegarAcct" element
     */
    void setRegarAcct(java.lang.String regarAcct);
    
    /**
     * Sets (as xml) the "RegarAcct" element
     */
    void xsetRegarAcct(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text regarAcct);
    
    /**
     * Unsets the "RegarAcct" element
     */
    void unsetRegarAcct();
    
    /**
     * Gets array of all "CertNb" elements
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[] getCertNbArray();
    
    /**
     * Gets ith "CertNb" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 getCertNbArray(int i);
    
    /**
     * Returns number of "CertNb" element
     */
    int sizeOfCertNbArray();
    
    /**
     * Sets array of all "CertNb" element
     */
    void setCertNbArray(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1[] certNbArray);
    
    /**
     * Sets ith "CertNb" element
     */
    void setCertNbArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 certNb);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CertNb" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 insertNewCertNb(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CertNb" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesCertificate1 addNewCertNb();
    
    /**
     * Removes the ith "CertNb" element
     */
    void removeCertNb(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
