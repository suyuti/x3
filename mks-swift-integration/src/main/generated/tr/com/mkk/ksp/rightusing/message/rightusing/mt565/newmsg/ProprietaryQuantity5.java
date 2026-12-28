/*
 * XML Type:  ProprietaryQuantity5
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML ProprietaryQuantity5(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface ProprietaryQuantity5 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProprietaryQuantity5.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("proprietaryquantity51df2type");
    
    /**
     * Gets the "ShrtLngPos" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum getShrtLngPos();
    
    /**
     * Gets (as xml) the "ShrtLngPos" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code xgetShrtLngPos();
    
    /**
     * True if has "ShrtLngPos" element
     */
    boolean isSetShrtLngPos();
    
    /**
     * Sets the "ShrtLngPos" element
     */
    void setShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum shrtLngPos);
    
    /**
     * Sets (as xml) the "ShrtLngPos" element
     */
    void xsetShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code shrtLngPos);
    
    /**
     * Unsets the "ShrtLngPos" element
     */
    void unsetShrtLngPos();
    
    /**
     * Gets the "Qty" element
     */
    java.math.BigDecimal getQty();
    
    /**
     * Gets (as xml) the "Qty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber xgetQty();
    
    /**
     * Sets the "Qty" element
     */
    void setQty(java.math.BigDecimal qty);
    
    /**
     * Sets (as xml) the "Qty" element
     */
    void xsetQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINDecimalNumber qty);
    
    /**
     * Gets the "QtyTp" element
     */
    java.lang.String getQtyTp();
    
    /**
     * Gets (as xml) the "QtyTp" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText xgetQtyTp();
    
    /**
     * Sets the "QtyTp" element
     */
    void setQtyTp(java.lang.String qtyTp);
    
    /**
     * Sets (as xml) the "QtyTp" element
     */
    void xsetQtyTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Exact4AlphaNumericText qtyTp);
    
    /**
     * Gets the "Issr" element
     */
    java.lang.String getIssr();
    
    /**
     * Gets (as xml) the "Issr" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText xgetIssr();
    
    /**
     * Sets the "Issr" element
     */
    void setIssr(java.lang.String issr);
    
    /**
     * Sets (as xml) the "Issr" element
     */
    void xsetIssr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText issr);
    
    /**
     * Gets the "SchmeNm" element
     */
    java.lang.String getSchmeNm();
    
    /**
     * Gets (as xml) the "SchmeNm" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText xgetSchmeNm();
    
    /**
     * True if has "SchmeNm" element
     */
    boolean isSetSchmeNm();
    
    /**
     * Sets the "SchmeNm" element
     */
    void setSchmeNm(java.lang.String schmeNm);
    
    /**
     * Sets (as xml) the "SchmeNm" element
     */
    void xsetSchmeNm(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Max4AlphaNumericText schmeNm);
    
    /**
     * Unsets the "SchmeNm" element
     */
    void unsetSchmeNm();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
