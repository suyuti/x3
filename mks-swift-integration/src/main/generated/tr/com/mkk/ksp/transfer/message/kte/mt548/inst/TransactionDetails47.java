/*
 * XML Type:  TransactionDetails47
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst;


/**
 * An XML TransactionDetails47(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public interface TransactionDetails47 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionDetails47.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("transactiondetails47a2e7type");
    
    /**
     * Gets array of all "TradId" elements
     */
    java.lang.String[] getTradIdArray();
    
    /**
     * Gets ith "TradId" element
     */
    java.lang.String getTradIdArray(int i);
    
    /**
     * Gets (as xml) array of all "TradId" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[] xgetTradIdArray();
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetTradIdArray(int i);
    
    /**
     * Returns number of "TradId" element
     */
    int sizeOfTradIdArray();
    
    /**
     * Sets array of all "TradId" element
     */
    void setTradIdArray(java.lang.String[] tradIdArray);
    
    /**
     * Sets ith "TradId" element
     */
    void setTradIdArray(int i, java.lang.String tradId);
    
    /**
     * Sets (as xml) array of all "TradId" element
     */
    void xsetTradIdArray(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text[] tradIdArray);
    
    /**
     * Sets (as xml) ith "TradId" element
     */
    void xsetTradIdArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text tradId);
    
    /**
     * Inserts the value as the ith "TradId" element
     */
    void insertTradId(int i, java.lang.String tradId);
    
    /**
     * Appends the value as the last "TradId" element
     */
    void addTradId(java.lang.String tradId);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TradId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text insertNewTradId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text addNewTradId();
    
    /**
     * Removes the ith "TradId" element
     */
    void removeTradId(int i);
    
    /**
     * Gets the "PoolId" element
     */
    java.lang.String getPoolId();
    
    /**
     * Gets (as xml) the "PoolId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetPoolId();
    
    /**
     * True if has "PoolId" element
     */
    boolean isSetPoolId();
    
    /**
     * Sets the "PoolId" element
     */
    void setPoolId(java.lang.String poolId);
    
    /**
     * Sets (as xml) the "PoolId" element
     */
    void xsetPoolId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text poolId);
    
    /**
     * Unsets the "PoolId" element
     */
    void unsetPoolId();
    
    /**
     * Gets the "CorpActnEvtId" element
     */
    java.lang.String getCorpActnEvtId();
    
    /**
     * Gets (as xml) the "CorpActnEvtId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetCorpActnEvtId();
    
    /**
     * True if has "CorpActnEvtId" element
     */
    boolean isSetCorpActnEvtId();
    
    /**
     * Sets the "CorpActnEvtId" element
     */
    void setCorpActnEvtId(java.lang.String corpActnEvtId);
    
    /**
     * Sets (as xml) the "CorpActnEvtId" element
     */
    void xsetCorpActnEvtId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text corpActnEvtId);
    
    /**
     * Unsets the "CorpActnEvtId" element
     */
    void unsetCorpActnEvtId();
    
    /**
     * Gets the "TrptyAgtCollTxId" element
     */
    java.lang.String getTrptyAgtCollTxId();
    
    /**
     * Gets (as xml) the "TrptyAgtCollTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetTrptyAgtCollTxId();
    
    /**
     * True if has "TrptyAgtCollTxId" element
     */
    boolean isSetTrptyAgtCollTxId();
    
    /**
     * Sets the "TrptyAgtCollTxId" element
     */
    void setTrptyAgtCollTxId(java.lang.String trptyAgtCollTxId);
    
    /**
     * Sets (as xml) the "TrptyAgtCollTxId" element
     */
    void xsetTrptyAgtCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text trptyAgtCollTxId);
    
    /**
     * Unsets the "TrptyAgtCollTxId" element
     */
    void unsetTrptyAgtCollTxId();
    
    /**
     * Gets the "ClntTrptyCollTxId" element
     */
    java.lang.String getClntTrptyCollTxId();
    
    /**
     * Gets (as xml) the "ClntTrptyCollTxId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text xgetClntTrptyCollTxId();
    
    /**
     * True if has "ClntTrptyCollTxId" element
     */
    boolean isSetClntTrptyCollTxId();
    
    /**
     * Sets the "ClntTrptyCollTxId" element
     */
    void setClntTrptyCollTxId(java.lang.String clntTrptyCollTxId);
    
    /**
     * Sets (as xml) the "ClntTrptyCollTxId" element
     */
    void xsetClntTrptyCollTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax16Text clntTrptyCollTxId);
    
    /**
     * Unsets the "ClntTrptyCollTxId" element
     */
    void unsetClntTrptyCollTxId();
    
    /**
     * Gets the "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification51Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesAccount17 addNewSfkpgAcct();
    
    /**
     * Gets the "SfkpgPlc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice getSfkpgPlc();
    
    /**
     * True if has "SfkpgPlc" element
     */
    boolean isSetSfkpgPlc();
    
    /**
     * Sets the "SfkpgPlc" element
     */
    void setSfkpgPlc(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice sfkpgPlc);
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SafekeepingPlaceFormat4Choice addNewSfkpgPlc();
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    void unsetSfkpgPlc();
    
    /**
     * Gets the "PlcOfTrad" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 getPlcOfTrad();
    
    /**
     * True if has "PlcOfTrad" element
     */
    boolean isSetPlcOfTrad();
    
    /**
     * Sets the "PlcOfTrad" element
     */
    void setPlcOfTrad(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 plcOfTrad);
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MarketIdentification8 addNewPlcOfTrad();
    
    /**
     * Unsets the "PlcOfTrad" element
     */
    void unsetPlcOfTrad();
    
    /**
     * Gets the "PlcOfClr" element
     */
    java.lang.String getPlcOfClr();
    
    /**
     * Gets (as xml) the "PlcOfClr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier xgetPlcOfClr();
    
    /**
     * True if has "PlcOfClr" element
     */
    boolean isSetPlcOfClr();
    
    /**
     * Sets the "PlcOfClr" element
     */
    void setPlcOfClr(java.lang.String plcOfClr);
    
    /**
     * Sets (as xml) the "PlcOfClr" element
     */
    void xsetPlcOfClr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AnyBICIdentifier plcOfClr);
    
    /**
     * Unsets the "PlcOfClr" element
     */
    void unsetPlcOfClr();
    
    /**
     * Gets the "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecurityIdentification15 addNewFinInstrmId();
    
    /**
     * Gets the "SttlmQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice getSttlmQty();
    
    /**
     * Sets the "SttlmQty" element
     */
    void setSttlmQty(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice sttlmQty);
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.Quantity10Choice addNewSttlmQty();
    
    /**
     * Gets the "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AmountAndDirection12 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "LateDlvryDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getLateDlvryDt();
    
    /**
     * True if has "LateDlvryDt" element
     */
    boolean isSetLateDlvryDt();
    
    /**
     * Sets the "LateDlvryDt" element
     */
    void setLateDlvryDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice lateDlvryDt);
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewLateDlvryDt();
    
    /**
     * Unsets the "LateDlvryDt" element
     */
    void unsetLateDlvryDt();
    
    /**
     * Gets the "XpctdSttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getXpctdSttlmDt();
    
    /**
     * True if has "XpctdSttlmDt" element
     */
    boolean isSetXpctdSttlmDt();
    
    /**
     * Sets the "XpctdSttlmDt" element
     */
    void setXpctdSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice xpctdSttlmDt);
    
    /**
     * Appends and returns a new empty "XpctdSttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewXpctdSttlmDt();
    
    /**
     * Unsets the "XpctdSttlmDt" element
     */
    void unsetXpctdSttlmDt();
    
    /**
     * Gets the "XpctdValDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice getXpctdValDt();
    
    /**
     * True if has "XpctdValDt" element
     */
    boolean isSetXpctdValDt();
    
    /**
     * Sets the "XpctdValDt" element
     */
    void setXpctdValDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice xpctdValDt);
    
    /**
     * Appends and returns a new empty "XpctdValDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DateAndDateTimeChoice addNewXpctdValDt();
    
    /**
     * Unsets the "XpctdValDt" element
     */
    void unsetXpctdValDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDate6Choice addNewSttlmDt();
    
    /**
     * Gets the "TradDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TradeDate2Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code.Enum getSctiesMvmntTp();
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code xgetSctiesMvmntTp();
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    void setSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code.Enum sctiesMvmntTp);
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    void xsetSctiesMvmntTp(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ReceiveDelivery1Code sctiesMvmntTp);
    
    /**
     * Gets the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code.Enum getPmt();
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code xgetPmt();
    
    /**
     * Sets the "Pmt" element
     */
    void setPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code.Enum pmt);
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    void xsetPmt(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DeliveryReceiptType2Code pmt);
    
    /**
     * Gets the "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementDetails53 addNewSttlmParams();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementParties21 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "Invstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice getInvstr();
    
    /**
     * True if has "Invstr" element
     */
    boolean isSetInvstr();
    
    /**
     * Sets the "Invstr" element
     */
    void setInvstr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice invstr);
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification60Choice addNewInvstr();
    
    /**
     * Unsets the "Invstr" element
     */
    void unsetInvstr();
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice getQlfdFrgnIntrmy();
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    boolean isSetQlfdFrgnIntrmy();
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    void setQlfdFrgnIntrmy(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice qlfdFrgnIntrmy);
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PartyIdentification65Choice addNewQlfdFrgnIntrmy();
    
    /**
     * Unsets the "QlfdFrgnIntrmy" element
     */
    void unsetQlfdFrgnIntrmy();
    
    /**
     * Gets the "SttlmInstrPrcgAddtlDtls" element
     */
    java.lang.String getSttlmInstrPrcgAddtlDtls();
    
    /**
     * Gets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text xgetSttlmInstrPrcgAddtlDtls();
    
    /**
     * True if has "SttlmInstrPrcgAddtlDtls" element
     */
    boolean isSetSttlmInstrPrcgAddtlDtls();
    
    /**
     * Sets the "SttlmInstrPrcgAddtlDtls" element
     */
    void setSttlmInstrPrcgAddtlDtls(java.lang.String sttlmInstrPrcgAddtlDtls);
    
    /**
     * Sets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    void xsetSttlmInstrPrcgAddtlDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax350Text sttlmInstrPrcgAddtlDtls);
    
    /**
     * Unsets the "SttlmInstrPrcgAddtlDtls" element
     */
    void unsetSttlmInstrPrcgAddtlDtls();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
