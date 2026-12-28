/*
 * XML Type:  AmountAndDirection36
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML AmountAndDirection36(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface AmountAndDirection36 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AmountAndDirection36.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("amountanddirection36617atype");
    
    /**
     * Gets the "AcrdIntrstInd" element
     */
    boolean getAcrdIntrstInd();
    
    /**
     * Gets (as xml) the "AcrdIntrstInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetAcrdIntrstInd();
    
    /**
     * True if has "AcrdIntrstInd" element
     */
    boolean isSetAcrdIntrstInd();
    
    /**
     * Sets the "AcrdIntrstInd" element
     */
    void setAcrdIntrstInd(boolean acrdIntrstInd);
    
    /**
     * Sets (as xml) the "AcrdIntrstInd" element
     */
    void xsetAcrdIntrstInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator acrdIntrstInd);
    
    /**
     * Unsets the "AcrdIntrstInd" element
     */
    void unsetAcrdIntrstInd();
    
    /**
     * Gets the "StmpDtyInd" element
     */
    boolean getStmpDtyInd();
    
    /**
     * Gets (as xml) the "StmpDtyInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetStmpDtyInd();
    
    /**
     * True if has "StmpDtyInd" element
     */
    boolean isSetStmpDtyInd();
    
    /**
     * Sets the "StmpDtyInd" element
     */
    void setStmpDtyInd(boolean stmpDtyInd);
    
    /**
     * Sets (as xml) the "StmpDtyInd" element
     */
    void xsetStmpDtyInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator stmpDtyInd);
    
    /**
     * Unsets the "StmpDtyInd" element
     */
    void unsetStmpDtyInd();
    
    /**
     * Gets the "BrkrgAmtInd" element
     */
    boolean getBrkrgAmtInd();
    
    /**
     * Gets (as xml) the "BrkrgAmtInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetBrkrgAmtInd();
    
    /**
     * True if has "BrkrgAmtInd" element
     */
    boolean isSetBrkrgAmtInd();
    
    /**
     * Sets the "BrkrgAmtInd" element
     */
    void setBrkrgAmtInd(boolean brkrgAmtInd);
    
    /**
     * Sets (as xml) the "BrkrgAmtInd" element
     */
    void xsetBrkrgAmtInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator brkrgAmtInd);
    
    /**
     * Unsets the "BrkrgAmtInd" element
     */
    void unsetBrkrgAmtInd();
    
    /**
     * Gets the "Amt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount getAmt();
    
    /**
     * Sets the "Amt" element
     */
    void setAmt(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount amt);
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount addNewAmt();
    
    /**
     * Gets the "CdtDbtInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode.Enum getCdtDbtInd();
    
    /**
     * Gets (as xml) the "CdtDbtInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode xgetCdtDbtInd();
    
    /**
     * Sets the "CdtDbtInd" element
     */
    void setCdtDbtInd(x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode.Enum cdtDbtInd);
    
    /**
     * Sets (as xml) the "CdtDbtInd" element
     */
    void xsetCdtDbtInd(x05.x001.x023.isoStdIso20022TechXsdSese.CreditDebitCode cdtDbtInd);
    
    /**
     * Gets the "OrgnlCcyAndOrdrdAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount getOrgnlCcyAndOrdrdAmt();
    
    /**
     * True if has "OrgnlCcyAndOrdrdAmt" element
     */
    boolean isSetOrgnlCcyAndOrdrdAmt();
    
    /**
     * Sets the "OrgnlCcyAndOrdrdAmt" element
     */
    void setOrgnlCcyAndOrdrdAmt(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount orgnlCcyAndOrdrdAmt);
    
    /**
     * Appends and returns a new empty "OrgnlCcyAndOrdrdAmt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAndAmount addNewOrgnlCcyAndOrdrdAmt();
    
    /**
     * Unsets the "OrgnlCcyAndOrdrdAmt" element
     */
    void unsetOrgnlCcyAndOrdrdAmt();
    
    /**
     * Gets the "FXDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 getFXDtls();
    
    /**
     * True if has "FXDtls" element
     */
    boolean isSetFXDtls();
    
    /**
     * Sets the "FXDtls" element
     */
    void setFXDtls(x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 fxDtls);
    
    /**
     * Appends and returns a new empty "FXDtls" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ForeignExchangeTerms11 addNewFXDtls();
    
    /**
     * Unsets the "FXDtls" element
     */
    void unsetFXDtls();
    
    /**
     * Gets the "ValDt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getValDt();
    
    /**
     * True if has "ValDt" element
     */
    boolean isSetValDt();
    
    /**
     * Sets the "ValDt" element
     */
    void setValDt(x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice valDt);
    
    /**
     * Appends and returns a new empty "ValDt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewValDt();
    
    /**
     * Unsets the "ValDt" element
     */
    void unsetValDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
