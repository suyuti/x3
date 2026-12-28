/*
 * XML Type:  SettlementTypeAndIdentification14
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg;


/**
 * An XML SettlementTypeAndIdentification14(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG).
 *
 * This is a complex type.
 */
public interface SettlementTypeAndIdentification14 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementTypeAndIdentification14.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementtypeandidentification144fb7type");
    
    /**
     * Gets the "TxId" element
     */
    java.lang.String getTxId();
    
    /**
     * Gets (as xml) the "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text xgetTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(java.lang.String txId);
    
    /**
     * Sets (as xml) the "TxId" element
     */
    void xsetTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.RestrictedFINXMax16Text txId);
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.ReceiveDelivery1Code.Enum getSctiesMvmntTp();
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.ReceiveDelivery1Code xgetSctiesMvmntTp();
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.ReceiveDelivery1Code.Enum sctiesMvmntTp);
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.ReceiveDelivery1Code sctiesMvmntTp);
    
    /**
     * Gets the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DeliveryReceiptType2Code.Enum getPmt();
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DeliveryReceiptType2Code xgetPmt();
    
    /**
     * Sets the "Pmt" element
     */
    void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DeliveryReceiptType2Code.Enum pmt);
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DeliveryReceiptType2Code pmt);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SettlementTypeAndIdentification14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
