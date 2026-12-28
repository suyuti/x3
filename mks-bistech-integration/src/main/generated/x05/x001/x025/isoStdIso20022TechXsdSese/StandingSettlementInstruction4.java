/*
 * XML Type:  StandingSettlementInstruction4
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese;


/**
 * An XML StandingSettlementInstruction4(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public interface StandingSettlementInstruction4 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StandingSettlementInstruction4.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("standingsettlementinstruction48920type");
    
    /**
     * Gets the "SttlmStgInstrDB" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice getSttlmStgInstrDB();
    
    /**
     * Sets the "SttlmStgInstrDB" element
     */
    void setSttlmStgInstrDB(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice sttlmStgInstrDB);
    
    /**
     * Appends and returns a new empty "SttlmStgInstrDB" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementStandingInstructionDatabase1Choice addNewSttlmStgInstrDB();
    
    /**
     * Gets the "CtrPty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Counterparty4Choice getCtrPty();
    
    /**
     * Sets the "CtrPty" element
     */
    void setCtrPty(x05.x001.x025.isoStdIso20022TechXsdSese.Counterparty4Choice ctrPty);
    
    /**
     * Appends and returns a new empty "CtrPty" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.Counterparty4Choice addNewCtrPty();
    
    /**
     * Gets the "Vndr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification43Choice getVndr();
    
    /**
     * True if has "Vndr" element
     */
    boolean isSetVndr();
    
    /**
     * Sets the "Vndr" element
     */
    void setVndr(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification43Choice vndr);
    
    /**
     * Appends and returns a new empty "Vndr" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification43Choice addNewVndr();
    
    /**
     * Unsets the "Vndr" element
     */
    void unsetVndr();
    
    /**
     * Gets the "OthrDlvrgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getOthrDlvrgSttlmPties();
    
    /**
     * True if has "OthrDlvrgSttlmPties" element
     */
    boolean isSetOthrDlvrgSttlmPties();
    
    /**
     * Sets the "OthrDlvrgSttlmPties" element
     */
    void setOthrDlvrgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 othrDlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "OthrDlvrgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewOthrDlvrgSttlmPties();
    
    /**
     * Unsets the "OthrDlvrgSttlmPties" element
     */
    void unsetOthrDlvrgSttlmPties();
    
    /**
     * Gets the "OthrRcvgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getOthrRcvgSttlmPties();
    
    /**
     * True if has "OthrRcvgSttlmPties" element
     */
    boolean isSetOthrRcvgSttlmPties();
    
    /**
     * Sets the "OthrRcvgSttlmPties" element
     */
    void setOthrRcvgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 othrRcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "OthrRcvgSttlmPties" element
     */
    x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewOthrRcvgSttlmPties();
    
    /**
     * Unsets the "OthrRcvgSttlmPties" element
     */
    void unsetOthrRcvgSttlmPties();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 newInstance() {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
