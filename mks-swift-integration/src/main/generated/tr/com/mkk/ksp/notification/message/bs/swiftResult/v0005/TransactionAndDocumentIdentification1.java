/*
 * XML Type:  TransactionAndDocumentIdentification1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML TransactionAndDocumentIdentification1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface TransactionAndDocumentIdentification1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionAndDocumentIdentification1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("transactionanddocumentidentification18ba6type");
    
    /**
     * Gets the "TxId" element
     */
    java.lang.String getTxId();
    
    /**
     * Gets (as xml) the "TxId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(java.lang.String txId);
    
    /**
     * Sets (as xml) the "TxId" element
     */
    void xsetTxId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text txId);
    
    /**
     * Gets the "DocId" element
     */
    java.lang.String getDocId();
    
    /**
     * Gets (as xml) the "DocId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetDocId();
    
    /**
     * True if has "DocId" element
     */
    boolean isSetDocId();
    
    /**
     * Sets the "DocId" element
     */
    void setDocId(java.lang.String docId);
    
    /**
     * Sets (as xml) the "DocId" element
     */
    void xsetDocId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text docId);
    
    /**
     * Unsets the "DocId" element
     */
    void unsetDocId();
    
    /**
     * Gets the "CreDtTm" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getCreDtTm();
    
    /**
     * True if has "CreDtTm" element
     */
    boolean isSetCreDtTm();
    
    /**
     * Sets the "CreDtTm" element
     */
    void setCreDtTm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice creDtTm);
    
    /**
     * Appends and returns a new empty "CreDtTm" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewCreDtTm();
    
    /**
     * Unsets the "CreDtTm" element
     */
    void unsetCreDtTm();
    
    /**
     * Gets the "CpyDplct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code.Enum getCpyDplct();
    
    /**
     * Gets (as xml) the "CpyDplct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code xgetCpyDplct();
    
    /**
     * True if has "CpyDplct" element
     */
    boolean isSetCpyDplct();
    
    /**
     * Sets the "CpyDplct" element
     */
    void setCpyDplct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code.Enum cpyDplct);
    
    /**
     * Sets (as xml) the "CpyDplct" element
     */
    void xsetCpyDplct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CopyDuplicate1Code cpyDplct);
    
    /**
     * Unsets the "CpyDplct" element
     */
    void unsetCpyDplct();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
