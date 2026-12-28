/*
 * XML Type:  PriceInformation5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML PriceInformation5(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public interface PriceInformation5 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PriceInformation5.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("priceinformation50bcatype");
    
    /**
     * Gets the "Tp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice getTp();
    
    /**
     * Sets the "Tp" element
     */
    void setTp(x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice tp);
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice addNewTp();
    
    /**
     * Gets the "Val" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice getVal();
    
    /**
     * Sets the "Val" element
     */
    void setVal(x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice val);
    
    /**
     * Appends and returns a new empty "Val" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice addNewVal();
    
    /**
     * Gets the "ValTp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice getValTp();
    
    /**
     * Sets the "ValTp" element
     */
    void setValTp(x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice valTp);
    
    /**
     * Appends and returns a new empty "ValTp" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice addNewValTp();
    
    /**
     * Gets the "SrcOfPric" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 getSrcOfPric();
    
    /**
     * True if has "SrcOfPric" element
     */
    boolean isSetSrcOfPric();
    
    /**
     * Sets the "SrcOfPric" element
     */
    void setSrcOfPric(x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 srcOfPric);
    
    /**
     * Appends and returns a new empty "SrcOfPric" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 addNewSrcOfPric();
    
    /**
     * Unsets the "SrcOfPric" element
     */
    void unsetSrcOfPric();
    
    /**
     * Gets the "QtnDt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice getQtnDt();
    
    /**
     * True if has "QtnDt" element
     */
    boolean isSetQtnDt();
    
    /**
     * Sets the "QtnDt" element
     */
    void setQtnDt(x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice qtnDt);
    
    /**
     * Appends and returns a new empty "QtnDt" element
     */
    x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice addNewQtnDt();
    
    /**
     * Unsets the "QtnDt" element
     */
    void unsetQtnDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 newInstance() {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
