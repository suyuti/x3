/*
 * XML Type:  ProcessingStatus26Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast;


/**
 * An XML ProcessingStatus26Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public interface ProcessingStatus26Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessingStatus26Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("processingstatus26choice9503type");
    
    /**
     * Gets the "PdgCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice getPdgCxl();
    
    /**
     * True if has "PdgCxl" element
     */
    boolean isSetPdgCxl();
    
    /**
     * Sets the "PdgCxl" element
     */
    void setPdgCxl(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice pdgCxl);
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice addNewPdgCxl();
    
    /**
     * Unsets the "PdgCxl" element
     */
    void unsetPdgCxl();
    
    /**
     * Gets the "Rjctd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice getRjctd();
    
    /**
     * True if has "Rjctd" element
     */
    boolean isSetRjctd();
    
    /**
     * Sets the "Rjctd" element
     */
    void setRjctd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice rjctd);
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice addNewRjctd();
    
    /**
     * Unsets the "Rjctd" element
     */
    void unsetRjctd();
    
    /**
     * Gets the "Rpr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice getRpr();
    
    /**
     * True if has "Rpr" element
     */
    boolean isSetRpr();
    
    /**
     * Sets the "Rpr" element
     */
    void setRpr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice rpr);
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice addNewRpr();
    
    /**
     * Unsets the "Rpr" element
     */
    void unsetRpr();
    
    /**
     * Gets the "AckdAccptd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice getAckdAccptd();
    
    /**
     * True if has "AckdAccptd" element
     */
    boolean isSetAckdAccptd();
    
    /**
     * Sets the "AckdAccptd" element
     */
    void setAckdAccptd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice ackdAccptd);
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice addNewAckdAccptd();
    
    /**
     * Unsets the "AckdAccptd" element
     */
    void unsetAckdAccptd();
    
    /**
     * Gets the "Prtry" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 getPrtry();
    
    /**
     * True if has "Prtry" element
     */
    boolean isSetPrtry();
    
    /**
     * Sets the "Prtry" element
     */
    void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 prtry);
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 addNewPrtry();
    
    /**
     * Unsets the "Prtry" element
     */
    void unsetPrtry();
    
    /**
     * Gets the "Dnd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice getDnd();
    
    /**
     * True if has "Dnd" element
     */
    boolean isSetDnd();
    
    /**
     * Sets the "Dnd" element
     */
    void setDnd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice dnd);
    
    /**
     * Appends and returns a new empty "Dnd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice addNewDnd();
    
    /**
     * Unsets the "Dnd" element
     */
    void unsetDnd();
    
    /**
     * Gets the "Canc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice getCanc();
    
    /**
     * True if has "Canc" element
     */
    boolean isSetCanc();
    
    /**
     * Sets the "Canc" element
     */
    void setCanc(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice canc);
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice addNewCanc();
    
    /**
     * Unsets the "Canc" element
     */
    void unsetCanc();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
