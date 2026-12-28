/*
 * XML Type:  OtherParties19
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML OtherParties19(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface OtherParties19 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtherParties19.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("otherparties19cf9ftype");
    
    /**
     * Gets array of all "Invstr" elements
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[] getInvstrArray();
    
    /**
     * Gets ith "Invstr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 getInvstrArray(int i);
    
    /**
     * Returns number of "Invstr" element
     */
    int sizeOfInvstrArray();
    
    /**
     * Sets array of all "Invstr" element
     */
    void setInvstrArray(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81[] invstrArray);
    
    /**
     * Sets ith "Invstr" element
     */
    void setInvstrArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 invstr);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Invstr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 insertNewInvstr(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Invstr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount81 addNewInvstr();
    
    /**
     * Removes the ith "Invstr" element
     */
    void removeInvstr(int i);
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getQlfdFrgnIntrmy();
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    boolean isSetQlfdFrgnIntrmy();
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    void setQlfdFrgnIntrmy(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 qlfdFrgnIntrmy);
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewQlfdFrgnIntrmy();
    
    /**
     * Unsets the "QlfdFrgnIntrmy" element
     */
    void unsetQlfdFrgnIntrmy();
    
    /**
     * Gets the "StockXchg" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 getStockXchg();
    
    /**
     * True if has "StockXchg" element
     */
    boolean isSetStockXchg();
    
    /**
     * Sets the "StockXchg" element
     */
    void setStockXchg(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 stockXchg);
    
    /**
     * Appends and returns a new empty "StockXchg" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 addNewStockXchg();
    
    /**
     * Unsets the "StockXchg" element
     */
    void unsetStockXchg();
    
    /**
     * Gets the "TradRgltr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 getTradRgltr();
    
    /**
     * True if has "TradRgltr" element
     */
    boolean isSetTradRgltr();
    
    /**
     * Sets the "TradRgltr" element
     */
    void setTradRgltr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 tradRgltr);
    
    /**
     * Appends and returns a new empty "TradRgltr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount86 addNewTradRgltr();
    
    /**
     * Unsets the "TradRgltr" element
     */
    void unsetTradRgltr();
    
    /**
     * Gets the "TrptyAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getTrptyAgt();
    
    /**
     * True if has "TrptyAgt" element
     */
    boolean isSetTrptyAgt();
    
    /**
     * Sets the "TrptyAgt" element
     */
    void setTrptyAgt(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 trptyAgt);
    
    /**
     * Appends and returns a new empty "TrptyAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewTrptyAgt();
    
    /**
     * Unsets the "TrptyAgt" element
     */
    void unsetTrptyAgt();
    
    /**
     * Gets the "Brkr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 getBrkr();
    
    /**
     * True if has "Brkr" element
     */
    boolean isSetBrkr();
    
    /**
     * Sets the "Brkr" element
     */
    void setBrkr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 brkr);
    
    /**
     * Appends and returns a new empty "Brkr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount41 addNewBrkr();
    
    /**
     * Unsets the "Brkr" element
     */
    void unsetBrkr();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
