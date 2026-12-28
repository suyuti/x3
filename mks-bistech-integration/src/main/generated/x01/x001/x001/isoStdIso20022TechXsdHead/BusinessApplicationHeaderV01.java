/*
 * XML Type:  BusinessApplicationHeaderV01
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead;


/**
 * An XML BusinessApplicationHeaderV01(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public interface BusinessApplicationHeaderV01 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BusinessApplicationHeaderV01.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("businessapplicationheaderv01f143type");
    
    /**
     * Gets the "CharSet" element
     */
    java.lang.String getCharSet();
    
    /**
     * Gets (as xml) the "CharSet" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode xgetCharSet();
    
    /**
     * True if has "CharSet" element
     */
    boolean isSetCharSet();
    
    /**
     * Sets the "CharSet" element
     */
    void setCharSet(java.lang.String charSet);
    
    /**
     * Sets (as xml) the "CharSet" element
     */
    void xsetCharSet(x01.x001.x001.isoStdIso20022TechXsdHead.UnicodeChartsCode charSet);
    
    /**
     * Unsets the "CharSet" element
     */
    void unsetCharSet();
    
    /**
     * Gets the "Fr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice getFr();
    
    /**
     * Sets the "Fr" element
     */
    void setFr(x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice fr);
    
    /**
     * Appends and returns a new empty "Fr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice addNewFr();
    
    /**
     * Gets the "To" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice getTo();
    
    /**
     * Sets the "To" element
     */
    void setTo(x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice to);
    
    /**
     * Appends and returns a new empty "To" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice addNewTo();
    
    /**
     * Gets the "BizMsgIdr" element
     */
    java.lang.String getBizMsgIdr();
    
    /**
     * Gets (as xml) the "BizMsgIdr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetBizMsgIdr();
    
    /**
     * Sets the "BizMsgIdr" element
     */
    void setBizMsgIdr(java.lang.String bizMsgIdr);
    
    /**
     * Sets (as xml) the "BizMsgIdr" element
     */
    void xsetBizMsgIdr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text bizMsgIdr);
    
    /**
     * Gets the "MsgDefIdr" element
     */
    java.lang.String getMsgDefIdr();
    
    /**
     * Gets (as xml) the "MsgDefIdr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetMsgDefIdr();
    
    /**
     * Sets the "MsgDefIdr" element
     */
    void setMsgDefIdr(java.lang.String msgDefIdr);
    
    /**
     * Sets (as xml) the "MsgDefIdr" element
     */
    void xsetMsgDefIdr(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text msgDefIdr);
    
    /**
     * Gets the "BizSvc" element
     */
    java.lang.String getBizSvc();
    
    /**
     * Gets (as xml) the "BizSvc" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text xgetBizSvc();
    
    /**
     * True if has "BizSvc" element
     */
    boolean isSetBizSvc();
    
    /**
     * Sets the "BizSvc" element
     */
    void setBizSvc(java.lang.String bizSvc);
    
    /**
     * Sets (as xml) the "BizSvc" element
     */
    void xsetBizSvc(x01.x001.x001.isoStdIso20022TechXsdHead.Max35Text bizSvc);
    
    /**
     * Unsets the "BizSvc" element
     */
    void unsetBizSvc();
    
    /**
     * Gets the "CreDt" element
     */
    java.util.Calendar getCreDt();
    
    /**
     * Gets (as xml) the "CreDt" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime xgetCreDt();
    
    /**
     * Sets the "CreDt" element
     */
    void setCreDt(java.util.Calendar creDt);
    
    /**
     * Sets (as xml) the "CreDt" element
     */
    void xsetCreDt(x01.x001.x001.isoStdIso20022TechXsdHead.ISONormalisedDateTime creDt);
    
    /**
     * Gets the "CpyDplct" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code.Enum getCpyDplct();
    
    /**
     * Gets (as xml) the "CpyDplct" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code xgetCpyDplct();
    
    /**
     * True if has "CpyDplct" element
     */
    boolean isSetCpyDplct();
    
    /**
     * Sets the "CpyDplct" element
     */
    void setCpyDplct(x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code.Enum cpyDplct);
    
    /**
     * Sets (as xml) the "CpyDplct" element
     */
    void xsetCpyDplct(x01.x001.x001.isoStdIso20022TechXsdHead.CopyDuplicate1Code cpyDplct);
    
    /**
     * Unsets the "CpyDplct" element
     */
    void unsetCpyDplct();
    
    /**
     * Gets the "PssblDplct" element
     */
    boolean getPssblDplct();
    
    /**
     * Gets (as xml) the "PssblDplct" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator xgetPssblDplct();
    
    /**
     * True if has "PssblDplct" element
     */
    boolean isSetPssblDplct();
    
    /**
     * Sets the "PssblDplct" element
     */
    void setPssblDplct(boolean pssblDplct);
    
    /**
     * Sets (as xml) the "PssblDplct" element
     */
    void xsetPssblDplct(x01.x001.x001.isoStdIso20022TechXsdHead.YesNoIndicator pssblDplct);
    
    /**
     * Unsets the "PssblDplct" element
     */
    void unsetPssblDplct();
    
    /**
     * Gets the "Prty" element
     */
    java.lang.String getPrty();
    
    /**
     * Gets (as xml) the "Prty" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode xgetPrty();
    
    /**
     * True if has "Prty" element
     */
    boolean isSetPrty();
    
    /**
     * Sets the "Prty" element
     */
    void setPrty(java.lang.String prty);
    
    /**
     * Sets (as xml) the "Prty" element
     */
    void xsetPrty(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessMessagePriorityCode prty);
    
    /**
     * Unsets the "Prty" element
     */
    void unsetPrty();
    
    /**
     * Gets the "Sgntr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope getSgntr();
    
    /**
     * True if has "Sgntr" element
     */
    boolean isSetSgntr();
    
    /**
     * Sets the "Sgntr" element
     */
    void setSgntr(x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope sgntr);
    
    /**
     * Appends and returns a new empty "Sgntr" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.SignatureEnvelope addNewSgntr();
    
    /**
     * Unsets the "Sgntr" element
     */
    void unsetSgntr();
    
    /**
     * Gets the "Rltd" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 getRltd();
    
    /**
     * True if has "Rltd" element
     */
    boolean isSetRltd();
    
    /**
     * Sets the "Rltd" element
     */
    void setRltd(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 rltd);
    
    /**
     * Appends and returns a new empty "Rltd" element
     */
    x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeader1 addNewRltd();
    
    /**
     * Unsets the "Rltd" element
     */
    void unsetRltd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 newInstance() {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
