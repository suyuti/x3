/*
 * XML Type:  TransactionDetails28
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese;


/**
 * An XML TransactionDetails28(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public interface TransactionDetails28 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionDetails28.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("transactiondetails285f75type");
    
    /**
     * Gets the "FinInstrmId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "TradDt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementDate1Choice addNewSttlmDt();
    
    /**
     * Gets the "SttlmQty" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty();
    
    /**
     * Sets the "SttlmQty" element
     */
    void setSttlmQty(x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty);
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty();
    
    /**
     * Gets the "SttlmAmt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.SettlementParties12 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "Invstr" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr();
    
    /**
     * True if has "Invstr" element
     */
    boolean isSetInvstr();
    
    /**
     * Sets the "Invstr" element
     */
    void setInvstr(x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr);
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr();
    
    /**
     * Unsets the "Invstr" element
     */
    void unsetInvstr();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 newInstance() {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x04.x001.x020.isoStdIso20022TechXsdSese.TransactionDetails28) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
