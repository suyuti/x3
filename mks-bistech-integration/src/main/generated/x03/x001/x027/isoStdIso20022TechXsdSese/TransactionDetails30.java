/*
 * XML Type:  TransactionDetails30
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese;


/**
 * An XML TransactionDetails30(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public interface TransactionDetails30 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionDetails30.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("transactiondetails302496type");
    
    /**
     * Gets the "AcctOwnr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct();
    
    /**
     * Gets the "FinInstrmId" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "SttlmQty" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty();
    
    /**
     * Sets the "SttlmQty" element
     */
    void setSttlmQty(x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty);
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty();
    
    /**
     * Gets the "SttlmAmt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "TradDt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementDate2Choice addNewSttlmDt();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.SettlementParties13 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "Invstr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr();
    
    /**
     * True if has "Invstr" element
     */
    boolean isSetInvstr();
    
    /**
     * Sets the "Invstr" element
     */
    void setInvstr(x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr);
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    x03.x001.x027.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr();
    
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
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 newInstance() {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
