/*
 * XML Type:  StandingSettlementInstruction1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML StandingSettlementInstruction1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface StandingSettlementInstruction1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StandingSettlementInstruction1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("standingsettlementinstruction11b4btype");
    
    /**
     * Gets the "SttlmStgInstrDB" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice getSttlmStgInstrDB();
    
    /**
     * Sets the "SttlmStgInstrDB" element
     */
    void setSttlmStgInstrDB(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice sttlmStgInstrDB);
    
    /**
     * Appends and returns a new empty "SttlmStgInstrDB" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementStandingInstructionDatabase1Choice addNewSttlmStgInstrDB();
    
    /**
     * Gets the "CtrPty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice getCtrPty();
    
    /**
     * Sets the "CtrPty" element
     */
    void setCtrPty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice ctrPty);
    
    /**
     * Appends and returns a new empty "CtrPty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice addNewCtrPty();
    
    /**
     * Gets the "Vndr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getVndr();
    
    /**
     * True if has "Vndr" element
     */
    boolean isSetVndr();
    
    /**
     * Sets the "Vndr" element
     */
    void setVndr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice vndr);
    
    /**
     * Appends and returns a new empty "Vndr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewVndr();
    
    /**
     * Unsets the "Vndr" element
     */
    void unsetVndr();
    
    /**
     * Gets the "OthrDlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getOthrDlvrgSttlmPties();
    
    /**
     * True if has "OthrDlvrgSttlmPties" element
     */
    boolean isSetOthrDlvrgSttlmPties();
    
    /**
     * Sets the "OthrDlvrgSttlmPties" element
     */
    void setOthrDlvrgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 othrDlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "OthrDlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewOthrDlvrgSttlmPties();
    
    /**
     * Unsets the "OthrDlvrgSttlmPties" element
     */
    void unsetOthrDlvrgSttlmPties();
    
    /**
     * Gets the "OthrRcvgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getOthrRcvgSttlmPties();
    
    /**
     * True if has "OthrRcvgSttlmPties" element
     */
    boolean isSetOthrRcvgSttlmPties();
    
    /**
     * Sets the "OthrRcvgSttlmPties" element
     */
    void setOthrRcvgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 othrRcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "OthrRcvgSttlmPties" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewOthrRcvgSttlmPties();
    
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
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
