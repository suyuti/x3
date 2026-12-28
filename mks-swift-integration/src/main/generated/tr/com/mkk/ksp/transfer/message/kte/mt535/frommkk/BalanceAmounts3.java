/*
 * XML Type:  BalanceAmounts3
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk;


/**
 * An XML BalanceAmounts3(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public interface BalanceAmounts3 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BalanceAmounts3.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("balanceamounts30dc5type");
    
    /**
     * Gets the "HldgVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getHldgVal();
    
    /**
     * True if has "HldgVal" element
     */
    boolean isSetHldgVal();
    
    /**
     * Sets the "HldgVal" element
     */
    void setHldgVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 hldgVal);
    
    /**
     * Appends and returns a new empty "HldgVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewHldgVal();
    
    /**
     * Unsets the "HldgVal" element
     */
    void unsetHldgVal();
    
    /**
     * Gets the "PrvsHldgVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getPrvsHldgVal();
    
    /**
     * True if has "PrvsHldgVal" element
     */
    boolean isSetPrvsHldgVal();
    
    /**
     * Sets the "PrvsHldgVal" element
     */
    void setPrvsHldgVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 prvsHldgVal);
    
    /**
     * Appends and returns a new empty "PrvsHldgVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewPrvsHldgVal();
    
    /**
     * Unsets the "PrvsHldgVal" element
     */
    void unsetPrvsHldgVal();
    
    /**
     * Gets the "BookVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getBookVal();
    
    /**
     * True if has "BookVal" element
     */
    boolean isSetBookVal();
    
    /**
     * Sets the "BookVal" element
     */
    void setBookVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 bookVal);
    
    /**
     * Appends and returns a new empty "BookVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewBookVal();
    
    /**
     * Unsets the "BookVal" element
     */
    void unsetBookVal();
    
    /**
     * Gets the "ElgblCollVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getElgblCollVal();
    
    /**
     * True if has "ElgblCollVal" element
     */
    boolean isSetElgblCollVal();
    
    /**
     * Sets the "ElgblCollVal" element
     */
    void setElgblCollVal(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 elgblCollVal);
    
    /**
     * Appends and returns a new empty "ElgblCollVal" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewElgblCollVal();
    
    /**
     * Unsets the "ElgblCollVal" element
     */
    void unsetElgblCollVal();
    
    /**
     * Gets the "AcrdIntrstAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 getAcrdIntrstAmt();
    
    /**
     * True if has "AcrdIntrstAmt" element
     */
    boolean isSetAcrdIntrstAmt();
    
    /**
     * Sets the "AcrdIntrstAmt" element
     */
    void setAcrdIntrstAmt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 acrdIntrstAmt);
    
    /**
     * Appends and returns a new empty "AcrdIntrstAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AmountAndDirection6 addNewAcrdIntrstAmt();
    
    /**
     * Unsets the "AcrdIntrstAmt" element
     */
    void unsetAcrdIntrstAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceAmounts3) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
