/*
 * XML Type:  ForeignExchangeTerms11
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML ForeignExchangeTerms11(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface ForeignExchangeTerms11 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ForeignExchangeTerms11.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("foreignexchangeterms11038dtype");
    
    /**
     * Gets the "UnitCcy" element
     */
    java.lang.String getUnitCcy();
    
    /**
     * Gets (as xml) the "UnitCcy" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetUnitCcy();
    
    /**
     * Sets the "UnitCcy" element
     */
    void setUnitCcy(java.lang.String unitCcy);
    
    /**
     * Sets (as xml) the "UnitCcy" element
     */
    void xsetUnitCcy(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode unitCcy);
    
    /**
     * Gets the "QtdCcy" element
     */
    java.lang.String getQtdCcy();
    
    /**
     * Gets (as xml) the "QtdCcy" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetQtdCcy();
    
    /**
     * Sets the "QtdCcy" element
     */
    void setQtdCcy(java.lang.String qtdCcy);
    
    /**
     * Sets (as xml) the "QtdCcy" element
     */
    void xsetQtdCcy(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode qtdCcy);
    
    /**
     * Gets the "XchgRate" element
     */
    java.math.BigDecimal getXchgRate();
    
    /**
     * Gets (as xml) the "XchgRate" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.BaseOneRate xgetXchgRate();
    
    /**
     * Sets the "XchgRate" element
     */
    void setXchgRate(java.math.BigDecimal xchgRate);
    
    /**
     * Sets (as xml) the "XchgRate" element
     */
    void xsetXchgRate(x05.x001.x023.isoStdIso20022TechXsdSese.BaseOneRate xchgRate);
    
    /**
     * Gets the "RsltgAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getRsltgAmt();
    
    /**
     * Sets the "RsltgAmt" element
     */
    void setRsltgAmt(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount rsltgAmt);
    
    /**
     * Appends and returns a new empty "RsltgAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewRsltgAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
