/*
 * XML Type:  PartyIdentificationAndAccount42
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML PartyIdentificationAndAccount42(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface PartyIdentificationAndAccount42 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyIdentificationAndAccount42.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("partyidentificationandaccount4240a7type");
    
    /**
     * Gets the "Id" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice getId();
    
    /**
     * Sets the "Id" element
     */
    void setId(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice id);
    
    /**
     * Appends and returns a new empty "Id" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice addNewId();
    
    /**
     * Gets the "AltrnId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 getAltrnId();
    
    /**
     * True if has "AltrnId" element
     */
    boolean isSetAltrnId();
    
    /**
     * Sets the "AltrnId" element
     */
    void setAltrnId(x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 altrnId);
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 addNewAltrnId();
    
    /**
     * Unsets the "AltrnId" element
     */
    void unsetAltrnId();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct();
    
    /**
     * True if has "SfkpgAcct" element
     */
    boolean isSetSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct();
    
    /**
     * Unsets the "SfkpgAcct" element
     */
    void unsetSfkpgAcct();
    
    /**
     * Gets the "PrcgDt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getPrcgDt();
    
    /**
     * True if has "PrcgDt" element
     */
    boolean isSetPrcgDt();
    
    /**
     * Sets the "PrcgDt" element
     */
    void setPrcgDt(x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice prcgDt);
    
    /**
     * Appends and returns a new empty "PrcgDt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewPrcgDt();
    
    /**
     * Unsets the "PrcgDt" element
     */
    void unsetPrcgDt();
    
    /**
     * Gets the "PrcgId" element
     */
    java.lang.String getPrcgId();
    
    /**
     * Gets (as xml) the "PrcgId" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetPrcgId();
    
    /**
     * True if has "PrcgId" element
     */
    boolean isSetPrcgId();
    
    /**
     * Sets the "PrcgId" element
     */
    void setPrcgId(java.lang.String prcgId);
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    void xsetPrcgId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text prcgId);
    
    /**
     * Unsets the "PrcgId" element
     */
    void unsetPrcgId();
    
    /**
     * Gets the "AddtlInf" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation1 getAddtlInf();
    
    /**
     * True if has "AddtlInf" element
     */
    boolean isSetAddtlInf();
    
    /**
     * Sets the "AddtlInf" element
     */
    void setAddtlInf(x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation1 addtlInf);
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation1 addNewAddtlInf();
    
    /**
     * Unsets the "AddtlInf" element
     */
    void unsetAddtlInf();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
