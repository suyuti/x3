/*
 * XML Type:  PriceRateOrAmountChoice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML PriceRateOrAmountChoice(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface PriceRateOrAmountChoice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PriceRateOrAmountChoice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("pricerateoramountchoice0c68type");
    
    /**
     * Gets the "Rate" element
     */
    java.math.BigDecimal getRate();
    
    /**
     * Gets (as xml) the "Rate" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PercentageRate xgetRate();
    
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
    void xsetRate(x05.x001.x025.isoStdIso20022TechXsdSese.PercentageRate rate);
    
    /**
     * Unsets the "Rate" element
     */
    void unsetRate();
    
    /**
     * Gets the "Amt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount getAmt();
    
    /**
     * True if has "Amt" element
     */
    boolean isSetAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount addNewAmt();
    
    /**
     * Unsets the "Amt" element
     */
    void unsetAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
