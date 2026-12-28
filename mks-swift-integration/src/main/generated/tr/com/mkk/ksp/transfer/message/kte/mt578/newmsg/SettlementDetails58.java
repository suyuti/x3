/*
 * XML Type:  SettlementDetails58
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg;


/**
 * An XML SettlementDetails58(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public interface SettlementDetails58 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementDetails58.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementdetails58bf48type");
    
    /**
     * Gets the "HldInd" element
     */
    boolean getHldInd();
    
    /**
     * Gets (as xml) the "HldInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetHldInd();
    
    /**
     * True if has "HldInd" element
     */
    boolean isSetHldInd();
    
    /**
     * Sets the "HldInd" element
     */
    void setHldInd(boolean hldInd);
    
    /**
     * Sets (as xml) the "HldInd" element
     */
    void xsetHldInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator hldInd);
    
    /**
     * Unsets the "HldInd" element
     */
    void unsetHldInd();
    
    /**
     * Gets the "SctiesTxTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice getSctiesTxTp();
    
    /**
     * Sets the "SctiesTxTp" element
     */
    void setSctiesTxTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice sctiesTxTp);
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice addNewSctiesTxTp();
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[] getSttlmTxCondArray();
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice getSttlmTxCondArray(int i);
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    int sizeOfSttlmTxCondArray();
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    void setSttlmTxCondArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[] sttlmTxCondArray);
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    void setSttlmTxCondArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice sttlmTxCond);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice insertNewSttlmTxCond(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice addNewSttlmTxCond();
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    void removeSttlmTxCond(int i);
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code.Enum getPrtlSttlmInd();
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code xgetPrtlSttlmInd();
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    boolean isSetPrtlSttlmInd();
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    void setPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code.Enum prtlSttlmInd);
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    void xsetPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code prtlSttlmInd);
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    void unsetPrtlSttlmInd();
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice getBnfclOwnrsh();
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    boolean isSetBnfclOwnrsh();
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    void setBnfclOwnrsh(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice bnfclOwnrsh);
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice addNewBnfclOwnrsh();
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    void unsetBnfclOwnrsh();
    
    /**
     * Gets the "CshClrSys" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice getCshClrSys();
    
    /**
     * True if has "CshClrSys" element
     */
    boolean isSetCshClrSys();
    
    /**
     * Sets the "CshClrSys" element
     */
    void setCshClrSys(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice cshClrSys);
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice addNewCshClrSys();
    
    /**
     * Unsets the "CshClrSys" element
     */
    void unsetCshClrSys();
    
    /**
     * Gets the "MktClntSd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice getMktClntSd();
    
    /**
     * True if has "MktClntSd" element
     */
    boolean isSetMktClntSd();
    
    /**
     * Sets the "MktClntSd" element
     */
    void setMktClntSd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice mktClntSd);
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice addNewMktClntSd();
    
    /**
     * Unsets the "MktClntSd" element
     */
    void unsetMktClntSd();
    
    /**
     * Gets the "Regn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice getRegn();
    
    /**
     * True if has "Regn" element
     */
    boolean isSetRegn();
    
    /**
     * Sets the "Regn" element
     */
    void setRegn(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice regn);
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice addNewRegn();
    
    /**
     * Unsets the "Regn" element
     */
    void unsetRegn();
    
    /**
     * Gets the "RpTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice getRpTp();
    
    /**
     * True if has "RpTp" element
     */
    boolean isSetRpTp();
    
    /**
     * Sets the "RpTp" element
     */
    void setRpTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice rpTp);
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice addNewRpTp();
    
    /**
     * Unsets the "RpTp" element
     */
    void unsetRpTp();
    
    /**
     * Gets the "SctiesRTGS" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice getSctiesRTGS();
    
    /**
     * True if has "SctiesRTGS" element
     */
    boolean isSetSctiesRTGS();
    
    /**
     * Sets the "SctiesRTGS" element
     */
    void setSctiesRTGS(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice sctiesRTGS);
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice addNewSctiesRTGS();
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    void unsetSctiesRTGS();
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 getStmpDtyTaxBsis();
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    boolean isSetStmpDtyTaxBsis();
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    void setStmpDtyTaxBsis(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 stmpDtyTaxBsis);
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 addNewStmpDtyTaxBsis();
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    void unsetStmpDtyTaxBsis();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
