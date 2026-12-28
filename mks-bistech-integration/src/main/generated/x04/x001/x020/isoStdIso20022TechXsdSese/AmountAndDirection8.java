/*
 * XML Type:  AmountAndDirection8
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese;


/**
 * An XML AmountAndDirection8(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public interface AmountAndDirection8 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AmountAndDirection8.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("amountanddirection8db99type");
    
    /**
     * Gets the "Amt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewAmt();
    
    /**
     * Gets the "CdtDbtInd" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.CreditDebitCode.Enum getCdtDbtInd();
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.CreditDebitCode xgetCdtDbtInd();
    
    /**
     * Sets the "CdtDbtInd" element
     */
    void setCdtDbtInd(x04.x001.x020.isoStdIso20022TechXsdSese.CreditDebitCode.Enum cdtDbtInd);
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    void xsetCdtDbtInd(x04.x001.x020.isoStdIso20022TechXsdSese.CreditDebitCode cdtDbtInd);
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt();
    
    /**
     * True if has "OrgnlCcyAndOrdrdAmt" element
     */
    boolean isSetOrgnlCcyAndOrdrdAmt();
    
    /**
     * Sets the "OrgnlCcyAndOrdrdAmt" element
     */
    void setOrgnlCcyAndOrdrdAmt(x04.x001.x020.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt);
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt();
    
    /**
     * Unsets the "OrgnlCcyAndOrdrdAmt" element
     */
    void unsetOrgnlCcyAndOrdrdAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 newInstance() {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
