/*
 * XML Type:  PairedOrTurnedQuantity1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML PairedOrTurnedQuantity1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface PairedOrTurnedQuantity1Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PairedOrTurnedQuantity1Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("pairedorturnedquantity1choice0900type");
    
    /**
     * Gets the "PairdOffQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getPairdOffQty();
    
    /**
     * True if has "PairdOffQty" element
     */
    boolean isSetPairdOffQty();
    
    /**
     * Sets the "PairdOffQty" element
     */
    void setPairdOffQty(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice pairdOffQty);
    
    /**
     * Appends and returns a new empty "PairdOffQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewPairdOffQty();
    
    /**
     * Unsets the "PairdOffQty" element
     */
    void unsetPairdOffQty();
    
    /**
     * Gets the "TrndQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getTrndQty();
    
    /**
     * True if has "TrndQty" element
     */
    boolean isSetTrndQty();
    
    /**
     * Sets the "TrndQty" element
     */
    void setTrndQty(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice trndQty);
    
    /**
     * Appends and returns a new empty "TrndQty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewTrndQty();
    
    /**
     * Unsets the "TrndQty" element
     */
    void unsetTrndQty();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
