/*
 * XML Type:  PriceFormat18Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg;


/**
 * An XML PriceFormat18Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public interface PriceFormat18Choice extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PriceFormat18Choice.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("priceformat18choiced047type");
    
    /**
     * Gets the "PctgPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 getPctgPric();
    
    /**
     * True if has "PctgPric" element
     */
    boolean isSetPctgPric();
    
    /**
     * Sets the "PctgPric" element
     */
    void setPctgPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 pctgPric);
    
    /**
     * Appends and returns a new empty "PctgPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1 addNewPctgPric();
    
    /**
     * Unsets the "PctgPric" element
     */
    void unsetPctgPric();
    
    /**
     * Gets the "AmtPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 getAmtPric();
    
    /**
     * True if has "AmtPric" element
     */
    boolean isSetAmtPric();
    
    /**
     * Sets the "AmtPric" element
     */
    void setAmtPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 amtPric);
    
    /**
     * Appends and returns a new empty "AmtPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5 addNewAmtPric();
    
    /**
     * Unsets the "AmtPric" element
     */
    void unsetAmtPric();
    
    /**
     * Gets the "NotSpcfdPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code.Enum getNotSpcfdPric();
    
    /**
     * Gets (as xml) the "NotSpcfdPric" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code xgetNotSpcfdPric();
    
    /**
     * True if has "NotSpcfdPric" element
     */
    boolean isSetNotSpcfdPric();
    
    /**
     * Sets the "NotSpcfdPric" element
     */
    void setNotSpcfdPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code.Enum notSpcfdPric);
    
    /**
     * Sets (as xml) the "NotSpcfdPric" element
     */
    void xsetNotSpcfdPric(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceValueType4Code notSpcfdPric);
    
    /**
     * Unsets the "NotSpcfdPric" element
     */
    void unsetNotSpcfdPric();
    
    /**
     * Gets the "AmtPricPerFinInstrmQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 getAmtPricPerFinInstrmQty();
    
    /**
     * True if has "AmtPricPerFinInstrmQty" element
     */
    boolean isSetAmtPricPerFinInstrmQty();
    
    /**
     * Sets the "AmtPricPerFinInstrmQty" element
     */
    void setAmtPricPerFinInstrmQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 amtPricPerFinInstrmQty);
    
    /**
     * Appends and returns a new empty "AmtPricPerFinInstrmQty" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerFinancialInstrumentQuantity4 addNewAmtPricPerFinInstrmQty();
    
    /**
     * Unsets the "AmtPricPerFinInstrmQty" element
     */
    void unsetAmtPricPerFinInstrmQty();
    
    /**
     * Gets the "AmtPricPerAmt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 getAmtPricPerAmt();
    
    /**
     * True if has "AmtPricPerAmt" element
     */
    boolean isSetAmtPricPerAmt();
    
    /**
     * Sets the "AmtPricPerAmt" element
     */
    void setAmtPricPerAmt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 amtPricPerAmt);
    
    /**
     * Appends and returns a new empty "AmtPricPerAmt" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3 addNewAmtPricPerAmt();
    
    /**
     * Unsets the "AmtPricPerAmt" element
     */
    void unsetAmtPricPerAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceFormat18Choice) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
