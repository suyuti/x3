/*
 * XML Type:  CashParties17
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML CashParties17(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface CashParties17 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CashParties17.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("cashparties1747f6type");
    
    /**
     * Gets the "Dbtr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 getDbtr();
    
    /**
     * True if has "Dbtr" element
     */
    boolean isSetDbtr();
    
    /**
     * Sets the "Dbtr" element
     */
    void setDbtr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 dbtr);
    
    /**
     * Appends and returns a new empty "Dbtr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 addNewDbtr();
    
    /**
     * Unsets the "Dbtr" element
     */
    void unsetDbtr();
    
    /**
     * Gets the "DbtrAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getDbtrAgt();
    
    /**
     * True if has "DbtrAgt" element
     */
    boolean isSetDbtrAgt();
    
    /**
     * Sets the "DbtrAgt" element
     */
    void setDbtrAgt(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 dbtrAgt);
    
    /**
     * Appends and returns a new empty "DbtrAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewDbtrAgt();
    
    /**
     * Unsets the "DbtrAgt" element
     */
    void unsetDbtrAgt();
    
    /**
     * Gets the "Cdtr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 getCdtr();
    
    /**
     * True if has "Cdtr" element
     */
    boolean isSetCdtr();
    
    /**
     * Sets the "Cdtr" element
     */
    void setCdtr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 cdtr);
    
    /**
     * Appends and returns a new empty "Cdtr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39 addNewCdtr();
    
    /**
     * Unsets the "Cdtr" element
     */
    void unsetCdtr();
    
    /**
     * Gets the "CdtrAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getCdtrAgt();
    
    /**
     * True if has "CdtrAgt" element
     */
    boolean isSetCdtrAgt();
    
    /**
     * Sets the "CdtrAgt" element
     */
    void setCdtrAgt(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 cdtrAgt);
    
    /**
     * Appends and returns a new empty "CdtrAgt" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewCdtrAgt();
    
    /**
     * Unsets the "CdtrAgt" element
     */
    void unsetCdtrAgt();
    
    /**
     * Gets the "Intrmy" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 getIntrmy();
    
    /**
     * True if has "Intrmy" element
     */
    boolean isSetIntrmy();
    
    /**
     * Sets the "Intrmy" element
     */
    void setIntrmy(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 intrmy);
    
    /**
     * Appends and returns a new empty "Intrmy" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount50 addNewIntrmy();
    
    /**
     * Unsets the "Intrmy" element
     */
    void unsetIntrmy();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
