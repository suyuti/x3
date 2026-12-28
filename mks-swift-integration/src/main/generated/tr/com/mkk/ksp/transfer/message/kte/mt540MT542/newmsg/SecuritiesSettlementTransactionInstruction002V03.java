/*
 * XML Type:  SecuritiesSettlementTransactionInstruction002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg;


/**
 * An XML SecuritiesSettlementTransactionInstruction002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public interface SecuritiesSettlementTransactionInstruction002V03 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesSettlementTransactionInstruction002V03.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiessettlementtransactioninstruction002v03d913type");
    
    /**
     * Gets the "TxId" element
     */
    java.lang.String getTxId();
    
    /**
     * Gets (as xml) the "TxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text xgetTxId();
    
    /**
     * Sets the "TxId" element
     */
    void setTxId(java.lang.String txId);
    
    /**
     * Sets (as xml) the "TxId" element
     */
    void xsetTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text txId);
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 getSttlmTpAndAddtlParams();
    
    /**
     * Sets the "SttlmTpAndAddtlParams" element
     */
    void setSttlmTpAndAddtlParams(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 sttlmTpAndAddtlParams);
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 addNewSttlmTpAndAddtlParams();
    
    /**
     * Gets the "NbCounts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice getNbCounts();
    
    /**
     * True if has "NbCounts" element
     */
    boolean isSetNbCounts();
    
    /**
     * Sets the "NbCounts" element
     */
    void setNbCounts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice nbCounts);
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice addNewNbCounts();
    
    /**
     * Unsets the "NbCounts" element
     */
    void unsetNbCounts();
    
    /**
     * Gets array of all "Lnkgs" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[] getLnkgsArray();
    
    /**
     * Gets ith "Lnkgs" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 getLnkgsArray(int i);
    
    /**
     * Returns number of "Lnkgs" element
     */
    int sizeOfLnkgsArray();
    
    /**
     * Sets array of all "Lnkgs" element
     */
    void setLnkgsArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[] lnkgsArray);
    
    /**
     * Sets ith "Lnkgs" element
     */
    void setLnkgsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 lnkgs);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Lnkgs" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 insertNewLnkgs(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 addNewLnkgs();
    
    /**
     * Removes the ith "Lnkgs" element
     */
    void removeLnkgs(int i);
    
    /**
     * Gets the "TradDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 getTradDtls();
    
    /**
     * Sets the "TradDtls" element
     */
    void setTradDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 tradDtls);
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 addNewTradDtls();
    
    /**
     * Gets the "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 addNewFinInstrmId();
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 getFinInstrmAttrbts();
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    boolean isSetFinInstrmAttrbts();
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    void setFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 finInstrmAttrbts);
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 addNewFinInstrmAttrbts();
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    void unsetFinInstrmAttrbts();
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 getQtyAndAcctDtls();
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    void setQtyAndAcctDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 qtyAndAcctDtls);
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 addNewQtyAndAcctDtls();
    
    /**
     * Gets the "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 addNewSttlmParams();
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 getStgSttlmInstrDtls();
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    boolean isSetStgSttlmInstrDtls();
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    void setStgSttlmInstrDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 stgSttlmInstrDtls);
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 addNewStgSttlmInstrDtls();
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    void unsetStgSttlmInstrDtls();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "CshPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 getCshPties();
    
    /**
     * True if has "CshPties" element
     */
    boolean isSetCshPties();
    
    /**
     * Sets the "CshPties" element
     */
    void setCshPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 cshPties);
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 addNewCshPties();
    
    /**
     * Unsets the "CshPties" element
     */
    void unsetCshPties();
    
    /**
     * Gets the "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "OthrAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 getOthrAmts();
    
    /**
     * True if has "OthrAmts" element
     */
    boolean isSetOthrAmts();
    
    /**
     * Sets the "OthrAmts" element
     */
    void setOthrAmts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 othrAmts);
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 addNewOthrAmts();
    
    /**
     * Unsets the "OthrAmts" element
     */
    void unsetOthrAmts();
    
    /**
     * Gets the "OthrBizPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 getOthrBizPties();
    
    /**
     * True if has "OthrBizPties" element
     */
    boolean isSetOthrBizPties();
    
    /**
     * Sets the "OthrBizPties" element
     */
    void setOthrBizPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 othrBizPties);
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 addNewOthrBizPties();
    
    /**
     * Unsets the "OthrBizPties" element
     */
    void unsetOthrBizPties();
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 getAddtlPhysOrRegnDtls();
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    boolean isSetAddtlPhysOrRegnDtls();
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    void setAddtlPhysOrRegnDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 addtlPhysOrRegnDtls);
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 addNewAddtlPhysOrRegnDtls();
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    void unsetAddtlPhysOrRegnDtls();
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[] getSplmtryDataArray();
    
    /**
     * Gets ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 getSplmtryDataArray(int i);
    
    /**
     * Returns number of "SplmtryData" element
     */
    int sizeOfSplmtryDataArray();
    
    /**
     * Sets array of all "SplmtryData" element
     */
    void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[] splmtryDataArray);
    
    /**
     * Sets ith "SplmtryData" element
     */
    void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 splmtryData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 insertNewSplmtryData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 addNewSplmtryData();
    
    /**
     * Removes the ith "SplmtryData" element
     */
    void removeSplmtryData(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
