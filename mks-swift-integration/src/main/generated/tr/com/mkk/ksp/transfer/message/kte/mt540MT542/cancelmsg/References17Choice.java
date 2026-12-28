/*
 * XML Type:  References17Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg;


/**
 * An XML References17Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public interface References17Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(References17Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("references17choice8e66type");
    
    /**
     * Gets the "SctiesSttlmTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 getSctiesSttlmTxId();
    
    /**
     * True if has "SctiesSttlmTxId" element
     */
    boolean isSetSctiesSttlmTxId();
    
    /**
     * Sets the "SctiesSttlmTxId" element
     */
    void setSctiesSttlmTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 sctiesSttlmTxId);
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 addNewSctiesSttlmTxId();
    
    /**
     * Unsets the "SctiesSttlmTxId" element
     */
    void unsetSctiesSttlmTxId();
    
    /**
     * Gets the "SctiesFincgTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 getSctiesFincgTxId();
    
    /**
     * True if has "SctiesFincgTxId" element
     */
    boolean isSetSctiesFincgTxId();
    
    /**
     * Sets the "SctiesFincgTxId" element
     */
    void setSctiesFincgTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 sctiesFincgTxId);
    
    /**
     * Appends and returns a new empty "SctiesFincgTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SettlementTypeAndIdentification7 addNewSctiesFincgTxId();
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetIntraPosMvmntId();
    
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
    void xsetIntraPosMvmntId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text intraPosMvmntId);
    
    /**
     * Unsets the "IntraPosMvmntId" element
     */
    void unsetIntraPosMvmntId();
    
    /**
     * Gets the "OthrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericDocumentIdentification3 getOthrTxId();
    
    /**
     * True if has "OthrTxId" element
     */
    boolean isSetOthrTxId();
    
    /**
     * Sets the "OthrTxId" element
     */
    void setOthrTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericDocumentIdentification3 othrTxId);
    
    /**
     * Appends and returns a new empty "OthrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericDocumentIdentification3 addNewOthrTxId();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.References17Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
