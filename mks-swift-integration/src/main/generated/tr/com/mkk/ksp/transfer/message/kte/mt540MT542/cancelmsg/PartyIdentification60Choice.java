/*
 * XML Type:  PartyIdentification60Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg;


/**
 * An XML PartyIdentification60Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public interface PartyIdentification60Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyIdentification60Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("partyidentification60choiceedf4type");
    
    /**
     * Gets the "AnyBIC" element
     */
    java.lang.String getAnyBIC();
    
    /**
     * Gets (as xml) the "AnyBIC" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier xgetAnyBIC();
    
    /**
     * True if has "AnyBIC" element
     */
    boolean isSetAnyBIC();
    
    /**
     * Sets the "AnyBIC" element
     */
    void setAnyBIC(java.lang.String anyBIC);
    
    /**
     * Sets (as xml) the "AnyBIC" element
     */
    void xsetAnyBIC(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier anyBIC);
    
    /**
     * Unsets the "AnyBIC" element
     */
    void unsetAnyBIC();
    
    /**
     * Gets the "PrtryId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 getPrtryId();
    
    /**
     * True if has "PrtryId" element
     */
    boolean isSetPrtryId();
    
    /**
     * Sets the "PrtryId" element
     */
    void setPrtryId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 prtryId);
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 addNewPrtryId();
    
    /**
     * Unsets the "PrtryId" element
     */
    void unsetPrtryId();
    
    /**
     * Gets the "NmAndAdr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 getNmAndAdr();
    
    /**
     * True if has "NmAndAdr" element
     */
    boolean isSetNmAndAdr();
    
    /**
     * Sets the "NmAndAdr" element
     */
    void setNmAndAdr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 nmAndAdr);
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 addNewNmAndAdr();
    
    /**
     * Unsets the "NmAndAdr" element
     */
    void unsetNmAndAdr();
    
    /**
     * Gets the "Ctry" element
     */
    java.lang.String getCtry();
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode xgetCtry();
    
    /**
     * True if has "Ctry" element
     */
    boolean isSetCtry();
    
    /**
     * Sets the "Ctry" element
     */
    void setCtry(java.lang.String ctry);
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    void xsetCtry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode ctry);
    
    /**
     * Unsets the "Ctry" element
     */
    void unsetCtry();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
