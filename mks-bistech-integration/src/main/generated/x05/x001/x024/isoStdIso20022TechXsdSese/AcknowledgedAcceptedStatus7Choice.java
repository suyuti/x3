/*
 * XML Type:  AcknowledgedAcceptedStatus7Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese;


/**
 * An XML AcknowledgedAcceptedStatus7Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public interface AcknowledgedAcceptedStatus7Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AcknowledgedAcceptedStatus7Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("acknowledgedacceptedstatus7choice2617type");
    
    /**
     * Gets the "NoSpcfdRsn" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode.Enum getNoSpcfdRsn();
    
    /**
     * Gets (as xml) the "NoSpcfdRsn" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode xgetNoSpcfdRsn();
    
    /**
     * True if has "NoSpcfdRsn" element
     */
    boolean isSetNoSpcfdRsn();
    
    /**
     * Sets the "NoSpcfdRsn" element
     */
    void setNoSpcfdRsn(x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode.Enum noSpcfdRsn);
    
    /**
     * Sets (as xml) the "NoSpcfdRsn" element
     */
    void xsetNoSpcfdRsn(x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode noSpcfdRsn);
    
    /**
     * Unsets the "NoSpcfdRsn" element
     */
    void unsetNoSpcfdRsn();
    
    /**
     * Gets array of all "Rsn" elements
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3[] getRsnArray();
    
    /**
     * Gets ith "Rsn" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3 getRsnArray(int i);
    
    /**
     * Returns number of "Rsn" element
     */
    int sizeOfRsnArray();
    
    /**
     * Sets array of all "Rsn" element
     */
    void setRsnArray(x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3[] rsnArray);
    
    /**
     * Sets ith "Rsn" element
     */
    void setRsnArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3 rsn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rsn" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3 insertNewRsn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgementReason3 addNewRsn();
    
    /**
     * Removes the ith "Rsn" element
     */
    void removeRsn(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice newInstance() {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
