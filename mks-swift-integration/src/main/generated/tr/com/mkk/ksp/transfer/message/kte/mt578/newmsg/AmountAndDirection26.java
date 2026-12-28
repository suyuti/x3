/*
 * XML Type:  AmountAndDirection26
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg;


/**
 * An XML AmountAndDirection26(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public interface AmountAndDirection26 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AmountAndDirection26.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("amountanddirection262762type");
    
    /**
     * Gets the "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount getAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount addNewAmt();
    
    /**
     * Gets the "CdtDbtInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode.Enum getCdtDbtInd();
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode xgetCdtDbtInd();
    
    /**
     * True if has "CdtDbtInd" element
     */
    boolean isSetCdtDbtInd();
    
    /**
     * Sets the "CdtDbtInd" element
     */
    void setCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode.Enum cdtDbtInd);
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    void xsetCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CreditDebitCode cdtDbtInd);
    
    /**
     * Unsets the "CdtDbtInd" element
     */
    void unsetCdtDbtInd();
    
    /**
     * Gets the "FXDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 getFXDtls();
    
    /**
     * True if has "FXDtls" element
     */
    boolean isSetFXDtls();
    
    /**
     * Sets the "FXDtls" element
     */
    void setFXDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 fxDtls);
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.ForeignExchangeTerms12 addNewFXDtls();
    
    /**
     * Unsets the "FXDtls" element
     */
    void unsetFXDtls();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection26) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
