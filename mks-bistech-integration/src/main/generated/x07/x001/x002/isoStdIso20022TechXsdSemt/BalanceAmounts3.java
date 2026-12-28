/*
 * XML Type:  BalanceAmounts3
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt;


/**
 * An XML BalanceAmounts3(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public interface BalanceAmounts3 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BalanceAmounts3.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("balanceamounts32ec7type");
    
    /**
     * Gets the "HldgVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getHldgVal();
    
    /**
     * True if has "HldgVal" element
     */
    boolean isSetHldgVal();
    
    /**
     * Sets the "HldgVal" element
     */
    void setHldgVal(x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 hldgVal);
    
    /**
     * Appends and returns a new empty "HldgVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewHldgVal();
    
    /**
     * Unsets the "HldgVal" element
     */
    void unsetHldgVal();
    
    /**
     * Gets the "PrvsHldgVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getPrvsHldgVal();
    
    /**
     * True if has "PrvsHldgVal" element
     */
    boolean isSetPrvsHldgVal();
    
    /**
     * Sets the "PrvsHldgVal" element
     */
    void setPrvsHldgVal(x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 prvsHldgVal);
    
    /**
     * Appends and returns a new empty "PrvsHldgVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewPrvsHldgVal();
    
    /**
     * Unsets the "PrvsHldgVal" element
     */
    void unsetPrvsHldgVal();
    
    /**
     * Gets the "BookVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getBookVal();
    
    /**
     * True if has "BookVal" element
     */
    boolean isSetBookVal();
    
    /**
     * Sets the "BookVal" element
     */
    void setBookVal(x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 bookVal);
    
    /**
     * Appends and returns a new empty "BookVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewBookVal();
    
    /**
     * Unsets the "BookVal" element
     */
    void unsetBookVal();
    
    /**
     * Gets the "ElgblCollVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getElgblCollVal();
    
    /**
     * True if has "ElgblCollVal" element
     */
    boolean isSetElgblCollVal();
    
    /**
     * Sets the "ElgblCollVal" element
     */
    void setElgblCollVal(x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 elgblCollVal);
    
    /**
     * Appends and returns a new empty "ElgblCollVal" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewElgblCollVal();
    
    /**
     * Unsets the "ElgblCollVal" element
     */
    void unsetElgblCollVal();
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 getAcrdIntrstAmt();
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    boolean isSetAcrdIntrstAmt();
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    void setAcrdIntrstAmt(x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 acrdIntrstAmt);
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    x07.x001.x002.isoStdIso20022TechXsdSemt.AmountAndDirection6 addNewAcrdIntrstAmt();
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    void unsetAcrdIntrstAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 newInstance() {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x07.x001.x002.isoStdIso20022TechXsdSemt.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
