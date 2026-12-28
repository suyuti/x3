/*
 * XML Type:  TransactionIdentifications23
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast;


/**
 * An XML TransactionIdentifications23(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public interface TransactionIdentifications23 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionIdentifications23.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("transactionidentifications23b6a1type");
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    java.lang.String getAcctSvcrTxId();
    
    /**
     * Gets (as xml) the "AcctSvcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetAcctSvcrTxId();
    
    /**
     * True if has "AcctSvcrTxId" element
     */
    boolean isSetAcctSvcrTxId();
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    void setAcctSvcrTxId(java.lang.String acctSvcrTxId);
    
    /**
     * Sets (as xml) the "AcctSvcrTxId" element
     */
    void xsetAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text acctSvcrTxId);
    
    /**
     * Unsets the "AcctSvcrTxId" element
     */
    void unsetAcctSvcrTxId();
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    java.lang.String getMktInfrstrctrTxId();
    
    /**
     * Gets (as xml) the "MktInfrstrctrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetMktInfrstrctrTxId();
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    boolean isSetMktInfrstrctrTxId();
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    void setMktInfrstrctrTxId(java.lang.String mktInfrstrctrTxId);
    
    /**
     * Sets (as xml) the "MktInfrstrctrTxId" element
     */
    void xsetMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text mktInfrstrctrTxId);
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    void unsetMktInfrstrctrTxId();
    
    /**
     * Gets the "PrcrTxId" element
     */
    java.lang.String getPrcrTxId();
    
    /**
     * Gets (as xml) the "PrcrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetPrcrTxId();
    
    /**
     * True if has "PrcrTxId" element
     */
    boolean isSetPrcrTxId();
    
    /**
     * Sets the "PrcrTxId" element
     */
    void setPrcrTxId(java.lang.String prcrTxId);
    
    /**
     * Sets (as xml) the "PrcrTxId" element
     */
    void xsetPrcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text prcrTxId);
    
    /**
     * Unsets the "PrcrTxId" element
     */
    void unsetPrcrTxId();
    
    /**
     * Gets the "AcctOwnrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.References30Choice getAcctOwnrTxId();
    
    /**
     * Sets the "AcctOwnrTxId" element
     */
    void setAcctOwnrTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.References30Choice acctOwnrTxId);
    
    /**
     * Appends and returns a new empty "AcctOwnrTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.References30Choice addNewAcctOwnrTxId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
