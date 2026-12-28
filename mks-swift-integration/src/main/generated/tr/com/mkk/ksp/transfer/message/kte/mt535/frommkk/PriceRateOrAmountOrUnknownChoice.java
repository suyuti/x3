/*
 * XML Type:  PriceRateOrAmountOrUnknownChoice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML PriceRateOrAmountOrUnknownChoice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface PriceRateOrAmountOrUnknownChoice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PriceRateOrAmountOrUnknownChoice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("pricerateoramountorunknownchoice8383type");
    
    /**
     * Gets the "Rate" element
     */
    java.math.BigDecimal getRate();
    
    /**
     * Gets (as xml) the "Rate" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate xgetRate();
    
    /**
     * True if has "Rate" element
     */
    boolean isSetRate();
    
    /**
     * Sets the "Rate" element
     */
    void setRate(java.math.BigDecimal rate);
    
    /**
     * Sets (as xml) the "Rate" element
     */
    void xsetRate(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PercentageRate rate);
    
    /**
     * Unsets the "Rate" element
     */
    void unsetRate();
    
    /**
     * Gets the "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyAnd13DecimalAmount getAmt();
    
    /**
     * True if has "Amt" element
     */
    boolean isSetAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyAnd13DecimalAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ActiveOrHistoricCurrencyAnd13DecimalAmount addNewAmt();
    
    /**
     * Unsets the "Amt" element
     */
    void unsetAmt();
    
    /**
     * Gets the "UknwnInd" element
     */
    boolean getUknwnInd();
    
    /**
     * Gets (as xml) the "UknwnInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetUknwnInd();
    
    /**
     * True if has "UknwnInd" element
     */
    boolean isSetUknwnInd();
    
    /**
     * Sets the "UknwnInd" element
     */
    void setUknwnInd(boolean uknwnInd);
    
    /**
     * Sets (as xml) the "UknwnInd" element
     */
    void xsetUknwnInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator uknwnInd);
    
    /**
     * Unsets the "UknwnInd" element
     */
    void unsetUknwnInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PriceRateOrAmountOrUnknownChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
