/*
 * XML Type:  ProcessingStatus25Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst;


/**
 * An XML ProcessingStatus25Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public interface ProcessingStatus25Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessingStatus25Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("processingstatus25choicedf89type");
    
    /**
     * Gets the "AckdAccptd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice getAckdAccptd();
    
    /**
     * True if has "AckdAccptd" element
     */
    boolean isSetAckdAccptd();
    
    /**
     * Sets the "AckdAccptd" element
     */
    void setAckdAccptd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice ackdAccptd);
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice addNewAckdAccptd();
    
    /**
     * Unsets the "AckdAccptd" element
     */
    void unsetAckdAccptd();
    
    /**
     * Gets the "PdgPrcg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice getPdgPrcg();
    
    /**
     * True if has "PdgPrcg" element
     */
    boolean isSetPdgPrcg();
    
    /**
     * Sets the "PdgPrcg" element
     */
    void setPdgPrcg(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice pdgPrcg);
    
    /**
     * Appends and returns a new empty "PdgPrcg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice addNewPdgPrcg();
    
    /**
     * Unsets the "PdgPrcg" element
     */
    void unsetPdgPrcg();
    
    /**
     * Gets the "Rjctd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice getRjctd();
    
    /**
     * True if has "Rjctd" element
     */
    boolean isSetRjctd();
    
    /**
     * Sets the "Rjctd" element
     */
    void setRjctd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice rjctd);
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice addNewRjctd();
    
    /**
     * Unsets the "Rjctd" element
     */
    void unsetRjctd();
    
    /**
     * Gets the "Rpr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice getRpr();
    
    /**
     * True if has "Rpr" element
     */
    boolean isSetRpr();
    
    /**
     * Sets the "Rpr" element
     */
    void setRpr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice rpr);
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice addNewRpr();
    
    /**
     * Unsets the "Rpr" element
     */
    void unsetRpr();
    
    /**
     * Gets the "Canc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice getCanc();
    
    /**
     * True if has "Canc" element
     */
    boolean isSetCanc();
    
    /**
     * Sets the "Canc" element
     */
    void setCanc(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice canc);
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice addNewCanc();
    
    /**
     * Unsets the "Canc" element
     */
    void unsetCanc();
    
    /**
     * Gets the "PdgCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice getPdgCxl();
    
    /**
     * True if has "PdgCxl" element
     */
    boolean isSetPdgCxl();
    
    /**
     * Sets the "PdgCxl" element
     */
    void setPdgCxl(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice pdgCxl);
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice addNewPdgCxl();
    
    /**
     * Unsets the "PdgCxl" element
     */
    void unsetPdgCxl();
    
    /**
     * Gets the "Prtry" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 getPrtry();
    
    /**
     * True if has "Prtry" element
     */
    boolean isSetPrtry();
    
    /**
     * Sets the "Prtry" element
     */
    void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 prtry);
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 addNewPrtry();
    
    /**
     * Unsets the "Prtry" element
     */
    void unsetPrtry();
    
    /**
     * Gets the "CxlReqd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getCxlReqd();
    
    /**
     * True if has "CxlReqd" element
     */
    boolean isSetCxlReqd();
    
    /**
     * Sets the "CxlReqd" element
     */
    void setCxlReqd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 cxlReqd);
    
    /**
     * Appends and returns a new empty "CxlReqd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewCxlReqd();
    
    /**
     * Unsets the "CxlReqd" element
     */
    void unsetCxlReqd();
    
    /**
     * Gets the "ModReqd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getModReqd();
    
    /**
     * True if has "ModReqd" element
     */
    boolean isSetModReqd();
    
    /**
     * Sets the "ModReqd" element
     */
    void setModReqd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 modReqd);
    
    /**
     * Appends and returns a new empty "ModReqd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewModReqd();
    
    /**
     * Unsets the "ModReqd" element
     */
    void unsetModReqd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
