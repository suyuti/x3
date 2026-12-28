/*
 * XML Type:  PartyIdentificationAndAccount19
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML PartyIdentificationAndAccount19(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface PartyIdentificationAndAccount19 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyIdentificationAndAccount19.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("partyidentificationandaccount192343type");
    
    /**
     * Gets the "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getId();
    
    /**
     * True if has "Id" element
     */
    boolean isSetId();
    
    /**
     * Sets the "Id" element
     */
    void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice id);
    
    /**
     * Appends and returns a new empty "Id" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewId();
    
    /**
     * Unsets the "Id" element
     */
    void unsetId();
    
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
     * Gets the "CtryOfRes" element
     */
    java.lang.String getCtryOfRes();
    
    /**
     * Gets (as xml) the "CtryOfRes" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode xgetCtryOfRes();
    
    /**
     * True if has "CtryOfRes" element
     */
    boolean isSetCtryOfRes();
    
    /**
     * Sets the "CtryOfRes" element
     */
    void setCtryOfRes(java.lang.String ctryOfRes);
    
    /**
     * Sets (as xml) the "CtryOfRes" element
     */
    void xsetCtryOfRes(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode ctryOfRes);
    
    /**
     * Unsets the "CtryOfRes" element
     */
    void unsetCtryOfRes();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    java.lang.String getSfkpgAcct();
    
    /**
     * Gets (as xml) the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetSfkpgAcct();
    
    /**
     * True if has "SfkpgAcct" element
     */
    boolean isSetSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(java.lang.String sfkpgAcct);
    
    /**
     * Sets (as xml) the "SfkpgAcct" element
     */
    void xsetSfkpgAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text sfkpgAcct);
    
    /**
     * Unsets the "SfkpgAcct" element
     */
    void unsetSfkpgAcct();
    
    /**
     * Gets the "PrcgId" element
     */
    java.lang.String getPrcgId();
    
    /**
     * Gets (as xml) the "PrcgId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetPrcgId();
    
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
    void xsetPrcgId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text prcgId);
    
    /**
     * Unsets the "PrcgId" element
     */
    void unsetPrcgId();
    
    /**
     * Gets the "AddtlInf" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 getAddtlInf();
    
    /**
     * True if has "AddtlInf" element
     */
    boolean isSetAddtlInf();
    
    /**
     * Sets the "AddtlInf" element
     */
    void setAddtlInf(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 addtlInf);
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 addNewAddtlInf();
    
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
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount19) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
