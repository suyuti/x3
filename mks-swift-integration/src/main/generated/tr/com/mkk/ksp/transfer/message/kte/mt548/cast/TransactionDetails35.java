/*
 * XML Type:  TransactionDetails35
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast;


/**
 * An XML TransactionDetails35(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public interface TransactionDetails35 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionDetails35.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("transactiondetails35ba7ftype");
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification51Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesAccount17 addNewSfkpgAcct();
    
    /**
     * Gets the "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecurityIdentification15 addNewFinInstrmId();
    
    /**
     * Gets the "SttlmQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice getSttlmQty();
    
    /**
     * Sets the "SttlmQty" element
     */
    void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice sttlmQty);
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Quantity10Choice addNewSttlmQty();
    
    /**
     * Gets the "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AmountAndDirection12 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "TradDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TradeDate2Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementDate6Choice addNewSttlmDt();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SettlementParties21 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "Invstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice getInvstr();
    
    /**
     * True if has "Invstr" element
     */
    boolean isSetInvstr();
    
    /**
     * Sets the "Invstr" element
     */
    void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice invstr);
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PartyIdentification60Choice addNewInvstr();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
