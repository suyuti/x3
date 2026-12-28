/*
 * XML Type:  DateAndPlaceOfBirth
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead;


/**
 * An XML DateAndPlaceOfBirth(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public interface DateAndPlaceOfBirth extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DateAndPlaceOfBirth.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("dateandplaceofbirth2145type");
    
    /**
     * Gets the "BirthDt" element
     */
    java.util.Calendar getBirthDt();
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.ISODate xgetBirthDt();
    
    /**
     * Sets the "BirthDt" element
     */
    void setBirthDt(java.util.Calendar birthDt);
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    void xsetBirthDt(x01.x001.x001.isoStdIso20022TechXsdHead.ISODate birthDt);
    
    /**
     * Gets the "PrvcOfBirth" element
     */
    java.lang.String getPrvcOfBirth();
    
    /**
     * Gets (as xml) the "PrvcOfBirth" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetPrvcOfBirth();
    
    /**
     * True if has "PrvcOfBirth" element
     */
    boolean isSetPrvcOfBirth();
    
    /**
     * Sets the "PrvcOfBirth" element
     */
    void setPrvcOfBirth(java.lang.String prvcOfBirth);
    
    /**
     * Sets (as xml) the "PrvcOfBirth" element
     */
    void xsetPrvcOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text prvcOfBirth);
    
    /**
     * Unsets the "PrvcOfBirth" element
     */
    void unsetPrvcOfBirth();
    
    /**
     * Gets the "CityOfBirth" element
     */
    java.lang.String getCityOfBirth();
    
    /**
     * Gets (as xml) the "CityOfBirth" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetCityOfBirth();
    
    /**
     * Sets the "CityOfBirth" element
     */
    void setCityOfBirth(java.lang.String cityOfBirth);
    
    /**
     * Sets (as xml) the "CityOfBirth" element
     */
    void xsetCityOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text cityOfBirth);
    
    /**
     * Gets the "CtryOfBirth" element
     */
    java.lang.String getCtryOfBirth();
    
    /**
     * Gets (as xml) the "CtryOfBirth" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode xgetCtryOfBirth();
    
    /**
     * Sets the "CtryOfBirth" element
     */
    void setCtryOfBirth(java.lang.String ctryOfBirth);
    
    /**
     * Sets (as xml) the "CtryOfBirth" element
     */
    void xsetCtryOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.CountryCode ctryOfBirth);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth newInstance() {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
