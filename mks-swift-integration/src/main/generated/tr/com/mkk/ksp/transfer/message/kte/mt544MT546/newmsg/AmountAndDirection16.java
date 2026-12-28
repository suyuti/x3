/*
 * XML Type:  AmountAndDirection16
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg;


/**
 * An XML AmountAndDirection16(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public interface AmountAndDirection16 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AmountAndDirection16.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("amountanddirection1619ectype");
    
    /**
     * Gets the "AcrdIntrstInd" element
     */
    boolean getAcrdIntrstInd();
    
    /**
     * Gets (as xml) the "AcrdIntrstInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.YesNoIndicator xgetAcrdIntrstInd();
    
    /**
     * True if has "AcrdIntrstInd" element
     */
    boolean isSetAcrdIntrstInd();
    
    /**
     * Sets the "AcrdIntrstInd" element
     */
    void setAcrdIntrstInd(boolean acrdIntrstInd);
    
    /**
     * Sets (as xml) the "AcrdIntrstInd" element
     */
    void xsetAcrdIntrstInd(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.YesNoIndicator acrdIntrstInd);
    
    /**
     * Unsets the "AcrdIntrstInd" element
     */
    void unsetAcrdIntrstInd();
    
    /**
     * Gets the "StmpDtyInd" element
     */
    boolean getStmpDtyInd();
    
    /**
     * Gets (as xml) the "StmpDtyInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.YesNoIndicator xgetStmpDtyInd();
    
    /**
     * True if has "StmpDtyInd" element
     */
    boolean isSetStmpDtyInd();
    
    /**
     * Sets the "StmpDtyInd" element
     */
    void setStmpDtyInd(boolean stmpDtyInd);
    
    /**
     * Sets (as xml) the "StmpDtyInd" element
     */
    void xsetStmpDtyInd(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.YesNoIndicator stmpDtyInd);
    
    /**
     * Unsets the "StmpDtyInd" element
     */
    void unsetStmpDtyInd();
    
    /**
     * Gets the "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount getAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveCurrencyAndAmount addNewAmt();
    
    /**
     * Gets the "CdtDbtInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CreditDebitCode.Enum getCdtDbtInd();
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CreditDebitCode xgetCdtDbtInd();
    
    /**
     * Sets the "CdtDbtInd" element
     */
    void setCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CreditDebitCode.Enum cdtDbtInd);
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    void xsetCdtDbtInd(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CreditDebitCode cdtDbtInd);
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt();
    
    /**
     * True if has "OrgnlCcyAndOrdrdAmt" element
     */
    boolean isSetOrgnlCcyAndOrdrdAmt();
    
    /**
     * Sets the "OrgnlCcyAndOrdrdAmt" element
     */
    void setOrgnlCcyAndOrdrdAmt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt);
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt();
    
    /**
     * Unsets the "OrgnlCcyAndOrdrdAmt" element
     */
    void unsetOrgnlCcyAndOrdrdAmt();
    
    /**
     * Gets the "FXDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 getFXDtls();
    
    /**
     * True if has "FXDtls" element
     */
    boolean isSetFXDtls();
    
    /**
     * Sets the "FXDtls" element
     */
    void setFXDtls(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 fxDtls);
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ForeignExchangeTerms12 addNewFXDtls();
    
    /**
     * Unsets the "FXDtls" element
     */
    void unsetFXDtls();
    
    /**
     * Gets the "ValDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice getValDt();
    
    /**
     * True if has "ValDt" element
     */
    boolean isSetValDt();
    
    /**
     * Sets the "ValDt" element
     */
    void setValDt(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice valDt);
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DateAndDateTimeChoice addNewValDt();
    
    /**
     * Unsets the "ValDt" element
     */
    void unsetValDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AmountAndDirection16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
