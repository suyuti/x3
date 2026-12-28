/*
 * XML Type:  CorporateActionGeneralInformation15
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML CorporateActionGeneralInformation15(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface CorporateActionGeneralInformation15 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporateActionGeneralInformation15.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("corporateactiongeneralinformation15bf0ctype");
    
    /**
     * Gets the "CorpActnEvtId" element
     */
    java.lang.String getCorpActnEvtId();
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetCorpActnEvtId();
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    void setCorpActnEvtId(java.lang.String corpActnEvtId);
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    void xsetCorpActnEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text corpActnEvtId);
    
    /**
     * Gets the "OffclCorpActnEvtId" element
     */
    java.lang.String getOffclCorpActnEvtId();
    
    /**
     * Gets (as xml) the "OffclCorpActnEvtId" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetOffclCorpActnEvtId();
    
    /**
     * True if has "OffclCorpActnEvtId" element
     */
    boolean isSetOffclCorpActnEvtId();
    
    /**
     * Sets the "OffclCorpActnEvtId" element
     */
    void setOffclCorpActnEvtId(java.lang.String offclCorpActnEvtId);
    
    /**
     * Sets (as xml) the "OffclCorpActnEvtId" element
     */
    void xsetOffclCorpActnEvtId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text offclCorpActnEvtId);
    
    /**
     * Unsets the "OffclCorpActnEvtId" element
     */
    void unsetOffclCorpActnEvtId();
    
    /**
     * Gets the "EvtTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice getEvtTp();
    
    /**
     * Sets the "EvtTp" element
     */
    void setEvtTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice evtTp);
    
    /**
     * Appends and returns a new empty "EvtTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionEventType4Choice addNewEvtTp();
    
    /**
     * Gets the "UndrlygScty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 getUndrlygScty();
    
    /**
     * True if has "UndrlygScty" element
     */
    boolean isSetUndrlygScty();
    
    /**
     * Sets the "UndrlygScty" element
     */
    void setUndrlygScty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 undrlygScty);
    
    /**
     * Appends and returns a new empty "UndrlygScty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentAttributes9 addNewUndrlygScty();
    
    /**
     * Unsets the "UndrlygScty" element
     */
    void unsetUndrlygScty();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionGeneralInformation15) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
