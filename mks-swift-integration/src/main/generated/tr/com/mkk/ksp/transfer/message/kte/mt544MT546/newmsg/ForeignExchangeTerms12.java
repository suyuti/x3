/*
 * XML Type:  ForeignExchangeTerms12
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML ForeignExchangeTerms12(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface ForeignExchangeTerms12 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ForeignExchangeTerms12.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("foreignexchangeterms1296e0type");
    
    /**
     * Gets the "UnitCcy" element
     */
    java.lang.String getUnitCcy();
    
    /**
     * Gets (as xml) the "UnitCcy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveCurrencyCode xgetUnitCcy();
    
    /**
     * Sets the "UnitCcy" element
     */
    void setUnitCcy(java.lang.String unitCcy);
    
    /**
     * Sets (as xml) the "UnitCcy" element
     */
    void xsetUnitCcy(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveCurrencyCode unitCcy);
    
    /**
     * Gets the "QtdCcy" element
     */
    java.lang.String getQtdCcy();
    
    /**
     * Gets (as xml) the "QtdCcy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveCurrencyCode xgetQtdCcy();
    
    /**
     * Sets the "QtdCcy" element
     */
    void setQtdCcy(java.lang.String qtdCcy);
    
    /**
     * Sets (as xml) the "QtdCcy" element
     */
    void xsetQtdCcy(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveCurrencyCode qtdCcy);
    
    /**
     * Gets the "XchgRate" element
     */
    java.math.BigDecimal getXchgRate();
    
    /**
     * Gets (as xml) the "XchgRate" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BaseOneRate xgetXchgRate();
    
    /**
     * Sets the "XchgRate" element
     */
    void setXchgRate(java.math.BigDecimal xchgRate);
    
    /**
     * Sets (as xml) the "XchgRate" element
     */
    void xsetXchgRate(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BaseOneRate xchgRate);
    
    /**
     * Gets the "RsltgAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount getRsltgAmt();
    
    /**
     * Sets the "RsltgAmt" element
     */
    void setRsltgAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount rsltgAmt);
    
    /**
     * Appends and returns a new empty "RsltgAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount addNewRsltgAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
