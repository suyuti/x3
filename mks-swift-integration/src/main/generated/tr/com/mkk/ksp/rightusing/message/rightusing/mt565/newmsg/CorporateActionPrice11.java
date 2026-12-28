/*
 * XML Type:  CorporateActionPrice11
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML CorporateActionPrice11(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface CorporateActionPrice11 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporateActionPrice11.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("corporateactionprice1137eftype");
    
    /**
     * Gets the "IndctvOrMktPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice getIndctvOrMktPric();
    
    /**
     * True if has "IndctvOrMktPric" element
     */
    boolean isSetIndctvOrMktPric();
    
    /**
     * Sets the "IndctvOrMktPric" element
     */
    void setIndctvOrMktPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice indctvOrMktPric);
    
    /**
     * Appends and returns a new empty "IndctvOrMktPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.IndicativeOrMarketPrice4Choice addNewIndctvOrMktPric();
    
    /**
     * Unsets the "IndctvOrMktPric" element
     */
    void unsetIndctvOrMktPric();
    
    /**
     * Gets the "ExrcPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getExrcPric();
    
    /**
     * True if has "ExrcPric" element
     */
    boolean isSetExrcPric();
    
    /**
     * Sets the "ExrcPric" element
     */
    void setExrcPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice exrcPric);
    
    /**
     * Appends and returns a new empty "ExrcPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewExrcPric();
    
    /**
     * Unsets the "ExrcPric" element
     */
    void unsetExrcPric();
    
    /**
     * Gets the "IssePric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getIssePric();
    
    /**
     * True if has "IssePric" element
     */
    boolean isSetIssePric();
    
    /**
     * Sets the "IssePric" element
     */
    void setIssePric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice issePric);
    
    /**
     * Appends and returns a new empty "IssePric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewIssePric();
    
    /**
     * Unsets the "IssePric" element
     */
    void unsetIssePric();
    
    /**
     * Gets the "GncCshPricRcvdPerPdct" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice getGncCshPricRcvdPerPdct();
    
    /**
     * True if has "GncCshPricRcvdPerPdct" element
     */
    boolean isSetGncCshPricRcvdPerPdct();
    
    /**
     * Sets the "GncCshPricRcvdPerPdct" element
     */
    void setGncCshPricRcvdPerPdct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice gncCshPricRcvdPerPdct);
    
    /**
     * Appends and returns a new empty "GncCshPricRcvdPerPdct" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice addNewGncCshPricRcvdPerPdct();
    
    /**
     * Unsets the "GncCshPricRcvdPerPdct" element
     */
    void unsetGncCshPricRcvdPerPdct();
    
    /**
     * Gets the "GncCshPricPdPerPdct" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice getGncCshPricPdPerPdct();
    
    /**
     * True if has "GncCshPricPdPerPdct" element
     */
    boolean isSetGncCshPricPdPerPdct();
    
    /**
     * Sets the "GncCshPricPdPerPdct" element
     */
    void setGncCshPricPdPerPdct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice gncCshPricPdPerPdct);
    
    /**
     * Appends and returns a new empty "GncCshPricPdPerPdct" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat17Choice addNewGncCshPricPdPerPdct();
    
    /**
     * Unsets the "GncCshPricPdPerPdct" element
     */
    void unsetGncCshPricPdPerPdct();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionPrice11) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
