/*
 * XML Type:  ProcessingStatus37Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese;


/**
 * An XML ProcessingStatus37Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public interface ProcessingStatus37Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessingStatus37Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("processingstatus37choicecd32type");
    
    /**
     * Gets the "AckdAccptd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice getAckdAccptd();
    
    /**
     * True if has "AckdAccptd" element
     */
    boolean isSetAckdAccptd();
    
    /**
     * Sets the "AckdAccptd" element
     */
    void setAckdAccptd(x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice ackdAccptd);
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice addNewAckdAccptd();
    
    /**
     * Unsets the "AckdAccptd" element
     */
    void unsetAckdAccptd();
    
    /**
     * Gets the "PdgPrcg" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice getPdgPrcg();
    
    /**
     * True if has "PdgPrcg" element
     */
    boolean isSetPdgPrcg();
    
    /**
     * Sets the "PdgPrcg" element
     */
    void setPdgPrcg(x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice pdgPrcg);
    
    /**
     * Appends and returns a new empty "PdgPrcg" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice addNewPdgPrcg();
    
    /**
     * Unsets the "PdgPrcg" element
     */
    void unsetPdgPrcg();
    
    /**
     * Gets the "Rjctd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice getRjctd();
    
    /**
     * True if has "Rjctd" element
     */
    boolean isSetRjctd();
    
    /**
     * Sets the "Rjctd" element
     */
    void setRjctd(x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice rjctd);
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice addNewRjctd();
    
    /**
     * Unsets the "Rjctd" element
     */
    void unsetRjctd();
    
    /**
     * Gets the "Rpr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice getRpr();
    
    /**
     * True if has "Rpr" element
     */
    boolean isSetRpr();
    
    /**
     * Sets the "Rpr" element
     */
    void setRpr(x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice rpr);
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice addNewRpr();
    
    /**
     * Unsets the "Rpr" element
     */
    void unsetRpr();
    
    /**
     * Gets the "Canc" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice getCanc();
    
    /**
     * True if has "Canc" element
     */
    boolean isSetCanc();
    
    /**
     * Sets the "Canc" element
     */
    void setCanc(x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice canc);
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice addNewCanc();
    
    /**
     * Unsets the "Canc" element
     */
    void unsetCanc();
    
    /**
     * Gets the "PdgCxl" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice getPdgCxl();
    
    /**
     * True if has "PdgCxl" element
     */
    boolean isSetPdgCxl();
    
    /**
     * Sets the "PdgCxl" element
     */
    void setPdgCxl(x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice pdgCxl);
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice addNewPdgCxl();
    
    /**
     * Unsets the "PdgCxl" element
     */
    void unsetPdgCxl();
    
    /**
     * Gets the "Prtry" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 getPrtry();
    
    /**
     * True if has "Prtry" element
     */
    boolean isSetPrtry();
    
    /**
     * Sets the "Prtry" element
     */
    void setPrtry(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 prtry);
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 addNewPrtry();
    
    /**
     * Unsets the "Prtry" element
     */
    void unsetPrtry();
    
    /**
     * Gets the "CxlReqd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 getCxlReqd();
    
    /**
     * True if has "CxlReqd" element
     */
    boolean isSetCxlReqd();
    
    /**
     * Sets the "CxlReqd" element
     */
    void setCxlReqd(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 cxlReqd);
    
    /**
     * Appends and returns a new empty "CxlReqd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewCxlReqd();
    
    /**
     * Unsets the "CxlReqd" element
     */
    void unsetCxlReqd();
    
    /**
     * Gets the "ModReqd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 getModReqd();
    
    /**
     * True if has "ModReqd" element
     */
    boolean isSetModReqd();
    
    /**
     * Sets the "ModReqd" element
     */
    void setModReqd(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 modReqd);
    
    /**
     * Appends and returns a new empty "ModReqd" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewModReqd();
    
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
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice newInstance() {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
