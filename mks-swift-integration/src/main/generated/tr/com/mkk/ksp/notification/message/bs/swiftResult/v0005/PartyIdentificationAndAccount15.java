/*
 * XML Type:  PartyIdentificationAndAccount15
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML PartyIdentificationAndAccount15(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface PartyIdentificationAndAccount15 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyIdentificationAndAccount15.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("partyidentificationandaccount1502c7type");
    
    /**
     * Gets the "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification30Choice getId();
    
    /**
     * Sets the "Id" element
     */
    void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification30Choice id);
    
    /**
     * Appends and returns a new empty "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification30Choice addNewId();
    
    /**
     * Gets the "AltrnId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 getAltrnId();
    
    /**
     * True if has "AltrnId" element
     */
    boolean isSetAltrnId();
    
    /**
     * Sets the "AltrnId" element
     */
    void setAltrnId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 altrnId);
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 addNewAltrnId();
    
    /**
     * Unsets the "AltrnId" element
     */
    void unsetAltrnId();
    
    /**
     * Gets the "CshAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getCshAcct();
    
    /**
     * True if has "CshAcct" element
     */
    boolean isSetCshAcct();
    
    /**
     * Sets the "CshAcct" element
     */
    void setCshAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice cshAcct);
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewCshAcct();
    
    /**
     * Unsets the "CshAcct" element
     */
    void unsetCshAcct();
    
    /**
     * Gets the "ChrgsAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getChrgsAcct();
    
    /**
     * True if has "ChrgsAcct" element
     */
    boolean isSetChrgsAcct();
    
    /**
     * Sets the "ChrgsAcct" element
     */
    void setChrgsAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice chrgsAcct);
    
    /**
     * Appends and returns a new empty "ChrgsAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewChrgsAcct();
    
    /**
     * Unsets the "ChrgsAcct" element
     */
    void unsetChrgsAcct();
    
    /**
     * Gets the "ComssnAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getComssnAcct();
    
    /**
     * True if has "ComssnAcct" element
     */
    boolean isSetComssnAcct();
    
    /**
     * Sets the "ComssnAcct" element
     */
    void setComssnAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice comssnAcct);
    
    /**
     * Appends and returns a new empty "ComssnAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewComssnAcct();
    
    /**
     * Unsets the "ComssnAcct" element
     */
    void unsetComssnAcct();
    
    /**
     * Gets the "TaxAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getTaxAcct();
    
    /**
     * True if has "TaxAcct" element
     */
    boolean isSetTaxAcct();
    
    /**
     * Sets the "TaxAcct" element
     */
    void setTaxAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice taxAcct);
    
    /**
     * Appends and returns a new empty "TaxAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewTaxAcct();
    
    /**
     * Unsets the "TaxAcct" element
     */
    void unsetTaxAcct();
    
    /**
     * Gets the "AddtlInf" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 getAddtlInf();
    
    /**
     * True if has "AddtlInf" element
     */
    boolean isSetAddtlInf();
    
    /**
     * Sets the "AddtlInf" element
     */
    void setAddtlInf(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 addtlInf);
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 addNewAddtlInf();
    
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
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
