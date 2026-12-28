/*
 * XML Type:  References2Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese;


/**
 * An XML References2Choice(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public interface References2Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(References2Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("references2choice50e6type");
    
    /**
     * Gets the "SctiesSttlmTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 getSctiesSttlmTxId();
    
    /**
     * True if has "SctiesSttlmTxId" element
     */
    boolean isSetSctiesSttlmTxId();
    
    /**
     * Sets the "SctiesSttlmTxId" element
     */
    void setSctiesSttlmTxId(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 sctiesSttlmTxId);
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 addNewSctiesSttlmTxId();
    
    /**
     * Unsets the "SctiesSttlmTxId" element
     */
    void unsetSctiesSttlmTxId();
    
    /**
     * Gets the "SctiesFincgTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 getSctiesFincgTxId();
    
    /**
     * True if has "SctiesFincgTxId" element
     */
    boolean isSetSctiesFincgTxId();
    
    /**
     * Sets the "SctiesFincgTxId" element
     */
    void setSctiesFincgTxId(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 sctiesFincgTxId);
    
    /**
     * Appends and returns a new empty "SctiesFincgTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification3 addNewSctiesFincgTxId();
    
    /**
     * Unsets the "SctiesFincgTxId" element
     */
    void unsetSctiesFincgTxId();
    
    /**
     * Gets the "IntraPosMvmntId" element
     */
    java.lang.String getIntraPosMvmntId();
    
    /**
     * Gets (as xml) the "IntraPosMvmntId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text xgetIntraPosMvmntId();
    
    /**
     * True if has "IntraPosMvmntId" element
     */
    boolean isSetIntraPosMvmntId();
    
    /**
     * Sets the "IntraPosMvmntId" element
     */
    void setIntraPosMvmntId(java.lang.String intraPosMvmntId);
    
    /**
     * Sets (as xml) the "IntraPosMvmntId" element
     */
    void xsetIntraPosMvmntId(x04.x001.x020.isoStdIso20022TechXsdSese.Max35Text intraPosMvmntId);
    
    /**
     * Unsets the "IntraPosMvmntId" element
     */
    void unsetIntraPosMvmntId();
    
    /**
     * Gets the "OthrTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.GenericDocumentIdentification1 getOthrTxId();
    
    /**
     * True if has "OthrTxId" element
     */
    boolean isSetOthrTxId();
    
    /**
     * Sets the "OthrTxId" element
     */
    void setOthrTxId(x04.x001.x020.isoStdIso20022TechXsdSese.GenericDocumentIdentification1 othrTxId);
    
    /**
     * Appends and returns a new empty "OthrTxId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.GenericDocumentIdentification1 addNewOthrTxId();
    
    /**
     * Unsets the "OthrTxId" element
     */
    void unsetOthrTxId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice newInstance() {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.References2Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
