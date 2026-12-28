/*
 * XML Type:  ProcessingStatus20Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese;


/**
 * An XML ProcessingStatus20Choice(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public interface ProcessingStatus20Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessingStatus20Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("processingstatus20choice8833type");
    
    /**
     * Gets the "PdgCxl" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice getPdgCxl();
    
    /**
     * True if has "PdgCxl" element
     */
    boolean isSetPdgCxl();
    
    /**
     * Sets the "PdgCxl" element
     */
    void setPdgCxl(x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice pdgCxl);
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice addNewPdgCxl();
    
    /**
     * Unsets the "PdgCxl" element
     */
    void unsetPdgCxl();
    
    /**
     * Gets the "Rjctd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice getRjctd();
    
    /**
     * True if has "Rjctd" element
     */
    boolean isSetRjctd();
    
    /**
     * Sets the "Rjctd" element
     */
    void setRjctd(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice rjctd);
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice addNewRjctd();
    
    /**
     * Unsets the "Rjctd" element
     */
    void unsetRjctd();
    
    /**
     * Gets the "Rpr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice getRpr();
    
    /**
     * True if has "Rpr" element
     */
    boolean isSetRpr();
    
    /**
     * Sets the "Rpr" element
     */
    void setRpr(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice rpr);
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice addNewRpr();
    
    /**
     * Unsets the "Rpr" element
     */
    void unsetRpr();
    
    /**
     * Gets the "AckdAccptd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice getAckdAccptd();
    
    /**
     * True if has "AckdAccptd" element
     */
    boolean isSetAckdAccptd();
    
    /**
     * Sets the "AckdAccptd" element
     */
    void setAckdAccptd(x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice ackdAccptd);
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice addNewAckdAccptd();
    
    /**
     * Unsets the "AckdAccptd" element
     */
    void unsetAckdAccptd();
    
    /**
     * Gets the "Prtry" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 getPrtry();
    
    /**
     * True if has "Prtry" element
     */
    boolean isSetPrtry();
    
    /**
     * Sets the "Prtry" element
     */
    void setPrtry(x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 prtry);
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 addNewPrtry();
    
    /**
     * Unsets the "Prtry" element
     */
    void unsetPrtry();
    
    /**
     * Gets the "Dnd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice getDnd();
    
    /**
     * True if has "Dnd" element
     */
    boolean isSetDnd();
    
    /**
     * Sets the "Dnd" element
     */
    void setDnd(x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice dnd);
    
    /**
     * Appends and returns a new empty "Dnd" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice addNewDnd();
    
    /**
     * Unsets the "Dnd" element
     */
    void unsetDnd();
    
    /**
     * Gets the "Canc" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice getCanc();
    
    /**
     * True if has "Canc" element
     */
    boolean isSetCanc();
    
    /**
     * Sets the "Canc" element
     */
    void setCanc(x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice canc);
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice addNewCanc();
    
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
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice newInstance() {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
