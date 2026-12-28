/*
 * XML Type:  AcknowledgedAcceptedStatus18Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast;


/**
 * An XML AcknowledgedAcceptedStatus18Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public interface AcknowledgedAcceptedStatus18Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AcknowledgedAcceptedStatus18Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("acknowledgedacceptedstatus18choice7f22type");
    
    /**
     * Gets the "NoSpcfdRsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode.Enum getNoSpcfdRsn();
    
    /**
     * Gets (as xml) the "NoSpcfdRsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode xgetNoSpcfdRsn();
    
    /**
     * True if has "NoSpcfdRsn" element
     */
    boolean isSetNoSpcfdRsn();
    
    /**
     * Sets the "NoSpcfdRsn" element
     */
    void setNoSpcfdRsn(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode.Enum noSpcfdRsn);
    
    /**
     * Sets (as xml) the "NoSpcfdRsn" element
     */
    void xsetNoSpcfdRsn(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode noSpcfdRsn);
    
    /**
     * Unsets the "NoSpcfdRsn" element
     */
    void unsetNoSpcfdRsn();
    
    /**
     * Gets array of all "Rsn" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4[] getRsnArray();
    
    /**
     * Gets ith "Rsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4 getRsnArray(int i);
    
    /**
     * Returns number of "Rsn" element
     */
    int sizeOfRsnArray();
    
    /**
     * Sets array of all "Rsn" element
     */
    void setRsnArray(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4[] rsnArray);
    
    /**
     * Sets ith "Rsn" element
     */
    void setRsnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4 rsn);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4 insertNewRsn(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgementReason4 addNewRsn();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
