/*
 * XML Type:  QuantityBreakdown16
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML QuantityBreakdown16(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface QuantityBreakdown16 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(QuantityBreakdown16.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("quantitybreakdown167372type");
    
    /**
     * Gets the "LotNb" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 getLotNb();
    
    /**
     * True if has "LotNb" element
     */
    boolean isSetLotNb();
    
    /**
     * Sets the "LotNb" element
     */
    void setLotNb(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 lotNb);
    
    /**
     * Appends and returns a new empty "LotNb" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification37 addNewLotNb();
    
    /**
     * Unsets the "LotNb" element
     */
    void unsetLotNb();
    
    /**
     * Gets the "LotQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getLotQty();
    
    /**
     * True if has "LotQty" element
     */
    boolean isSetLotQty();
    
    /**
     * Sets the "LotQty" element
     */
    void setLotQty(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice lotQty);
    
    /**
     * Appends and returns a new empty "LotQty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewLotQty();
    
    /**
     * Unsets the "LotQty" element
     */
    void unsetLotQty();
    
    /**
     * Gets the "SctiesSubBalTp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 getSctiesSubBalTp();
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    boolean isSetSctiesSubBalTp();
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    void setSctiesSubBalTp(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 sctiesSubBalTp);
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 addNewSctiesSubBalTp();
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    void unsetSctiesSubBalTp();
    
    /**
     * Gets the "LotDtTm" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getLotDtTm();
    
    /**
     * True if has "LotDtTm" element
     */
    boolean isSetLotDtTm();
    
    /**
     * Sets the "LotDtTm" element
     */
    void setLotDtTm(x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice lotDtTm);
    
    /**
     * Appends and returns a new empty "LotDtTm" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewLotDtTm();
    
    /**
     * Unsets the "LotDtTm" element
     */
    void unsetLotDtTm();
    
    /**
     * Gets the "LotPric" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Price2 getLotPric();
    
    /**
     * True if has "LotPric" element
     */
    boolean isSetLotPric();
    
    /**
     * Sets the "LotPric" element
     */
    void setLotPric(x05.x001.x025.isoStdIso20022TechXsdSese.Price2 lotPric);
    
    /**
     * Appends and returns a new empty "LotPric" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Price2 addNewLotPric();
    
    /**
     * Unsets the "LotPric" element
     */
    void unsetLotPric();
    
    /**
     * Gets the "TpOfPric" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice getTpOfPric();
    
    /**
     * True if has "TpOfPric" element
     */
    boolean isSetTpOfPric();
    
    /**
     * Sets the "TpOfPric" element
     */
    void setTpOfPric(x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice tpOfPric);
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.TypeOfPrice3Choice addNewTpOfPric();
    
    /**
     * Unsets the "TpOfPric" element
     */
    void unsetTpOfPric();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityBreakdown16) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
