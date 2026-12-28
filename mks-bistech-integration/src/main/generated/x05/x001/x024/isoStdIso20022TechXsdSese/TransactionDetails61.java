/*
 * XML Type:  TransactionDetails61
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese;


/**
 * An XML TransactionDetails61(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public interface TransactionDetails61 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionDetails61.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("transactiondetails610dddtype");
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[] xgetTradIdArray();
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTradIdArray(int i);
    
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
    void xsetTradIdArray(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text[] tradIdArray);
    
    /**
     * Sets (as xml) ith "TradId" element
     */
    void xsetTradIdArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text tradId);
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text insertNewTradId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text addNewTradId();
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetPoolId();
    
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
    void xsetPoolId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text poolId);
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetCorpActnEvtId();
    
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
    void xsetCorpActnEvtId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text corpActnEvtId);
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTrptyAgtCollTxId();
    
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
    void xsetTrptyAgtCollTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text trptyAgtCollTxId);
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetClntTrptyCollTxId();
    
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
    void xsetClntTrptyCollTxId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text clntTrptyCollTxId);
    
    /**
     * Unsets the "ClntTrptyCollTxId" element
     */
    void unsetClntTrptyCollTxId();
    
    /**
     * Gets the "ClntCollInstrId" element
     */
    java.lang.String getClntCollInstrId();
    
    /**
     * Gets (as xml) the "ClntCollInstrId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetClntCollInstrId();
    
    /**
     * True if has "ClntCollInstrId" element
     */
    boolean isSetClntCollInstrId();
    
    /**
     * Sets the "ClntCollInstrId" element
     */
    void setClntCollInstrId(java.lang.String clntCollInstrId);
    
    /**
     * Sets (as xml) the "ClntCollInstrId" element
     */
    void xsetClntCollInstrId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text clntCollInstrId);
    
    /**
     * Unsets the "ClntCollInstrId" element
     */
    void unsetClntCollInstrId();
    
    /**
     * Gets the "TrptyCollInstrId" element
     */
    java.lang.String getTrptyCollInstrId();
    
    /**
     * Gets (as xml) the "TrptyCollInstrId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetTrptyCollInstrId();
    
    /**
     * True if has "TrptyCollInstrId" element
     */
    boolean isSetTrptyCollInstrId();
    
    /**
     * Sets the "TrptyCollInstrId" element
     */
    void setTrptyCollInstrId(java.lang.String trptyCollInstrId);
    
    /**
     * Sets (as xml) the "TrptyCollInstrId" element
     */
    void xsetTrptyCollInstrId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text trptyCollInstrId);
    
    /**
     * Unsets the "TrptyCollInstrId" element
     */
    void unsetTrptyCollInstrId();
    
    /**
     * Gets the "AcctOwnr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice getAcctOwnr();
    
    /**
     * True if has "AcctOwnr" element
     */
    boolean isSetAcctOwnr();
    
    /**
     * Sets the "AcctOwnr" element
     */
    void setAcctOwnr(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice acctOwnr);
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification36Choice addNewAcctOwnr();
    
    /**
     * Unsets the "AcctOwnr" element
     */
    void unsetAcctOwnr();
    
    /**
     * Gets the "SfkpgAcct" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct();
    
    /**
     * Sets the "SfkpgAcct" element
     */
    void setSfkpgAcct(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct);
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct();
    
    /**
     * Gets the "SfkpgPlc" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice getSfkpgPlc();
    
    /**
     * True if has "SfkpgPlc" element
     */
    boolean isSetSfkpgPlc();
    
    /**
     * Sets the "SfkpgPlc" element
     */
    void setSfkpgPlc(x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice sfkpgPlc);
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice addNewSfkpgPlc();
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    void unsetSfkpgPlc();
    
    /**
     * Gets the "PlcOfTrad" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 getPlcOfTrad();
    
    /**
     * True if has "PlcOfTrad" element
     */
    boolean isSetPlcOfTrad();
    
    /**
     * Sets the "PlcOfTrad" element
     */
    void setPlcOfTrad(x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 plcOfTrad);
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.MarketIdentification78 addNewPlcOfTrad();
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier xgetPlcOfClr();
    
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
    void xsetPlcOfClr(x05.x001.x024.isoStdIso20022TechXsdSese.AnyBICIdentifier plcOfClr);
    
    /**
     * Unsets the "PlcOfClr" element
     */
    void unsetPlcOfClr();
    
    /**
     * Gets the "FinInstrmId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId();
    
    /**
     * Sets the "FinInstrmId" element
     */
    void setFinInstrmId(x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId);
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId();
    
    /**
     * Gets the "SttlmQty" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice getSttlmQty();
    
    /**
     * Sets the "SttlmQty" element
     */
    void setSttlmQty(x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice sttlmQty);
    
    /**
     * Appends and returns a new empty "SttlmQty" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.Quantity6Choice addNewSttlmQty();
    
    /**
     * Gets the "SttlmAmt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 getSttlmAmt();
    
    /**
     * True if has "SttlmAmt" element
     */
    boolean isSetSttlmAmt();
    
    /**
     * Sets the "SttlmAmt" element
     */
    void setSttlmAmt(x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 sttlmAmt);
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.AmountAndDirection8 addNewSttlmAmt();
    
    /**
     * Unsets the "SttlmAmt" element
     */
    void unsetSttlmAmt();
    
    /**
     * Gets the "LateDlvryDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getLateDlvryDt();
    
    /**
     * True if has "LateDlvryDt" element
     */
    boolean isSetLateDlvryDt();
    
    /**
     * Sets the "LateDlvryDt" element
     */
    void setLateDlvryDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice lateDlvryDt);
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewLateDlvryDt();
    
    /**
     * Unsets the "LateDlvryDt" element
     */
    void unsetLateDlvryDt();
    
    /**
     * Gets the "XpctdSttlmDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getXpctdSttlmDt();
    
    /**
     * True if has "XpctdSttlmDt" element
     */
    boolean isSetXpctdSttlmDt();
    
    /**
     * Sets the "XpctdSttlmDt" element
     */
    void setXpctdSttlmDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice xpctdSttlmDt);
    
    /**
     * Appends and returns a new empty "XpctdSttlmDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewXpctdSttlmDt();
    
    /**
     * Unsets the "XpctdSttlmDt" element
     */
    void unsetXpctdSttlmDt();
    
    /**
     * Gets the "XpctdValDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getXpctdValDt();
    
    /**
     * True if has "XpctdValDt" element
     */
    boolean isSetXpctdValDt();
    
    /**
     * Sets the "XpctdValDt" element
     */
    void setXpctdValDt(x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice xpctdValDt);
    
    /**
     * Appends and returns a new empty "XpctdValDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewXpctdValDt();
    
    /**
     * Unsets the "XpctdValDt" element
     */
    void unsetXpctdValDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDate2Choice addNewSttlmDt();
    
    /**
     * Gets the "TradDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.TradeDate1Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SctiesMvmntTp" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum getSctiesMvmntTp();
    
    /**
     * Gets (as xml) the "SctiesMvmntTp" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code xgetSctiesMvmntTp();
    
    /**
     * Sets the "SctiesMvmntTp" element
     */
    void setSctiesMvmntTp(x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code.Enum sctiesMvmntTp);
    
    /**
     * Sets (as xml) the "SctiesMvmntTp" element
     */
    void xsetSctiesMvmntTp(x05.x001.x024.isoStdIso20022TechXsdSese.ReceiveDelivery1Code sctiesMvmntTp);
    
    /**
     * Gets the "Pmt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum getPmt();
    
    /**
     * Gets (as xml) the "Pmt" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code xgetPmt();
    
    /**
     * Sets the "Pmt" element
     */
    void setPmt(x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code.Enum pmt);
    
    /**
     * Sets (as xml) the "Pmt" element
     */
    void xsetPmt(x05.x001.x024.isoStdIso20022TechXsdSese.DeliveryReceiptType2Code pmt);
    
    /**
     * Gets the "SttlmParams" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 getSttlmParams();
    
    /**
     * Sets the "SttlmParams" element
     */
    void setSttlmParams(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 sttlmParams);
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementDetails69 addNewSttlmParams();
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 getRcvgSttlmPties();
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    boolean isSetRcvgSttlmPties();
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    void setRcvgSttlmPties(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 rcvgSttlmPties);
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 addNewRcvgSttlmPties();
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    void unsetRcvgSttlmPties();
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 getDlvrgSttlmPties();
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    boolean isSetDlvrgSttlmPties();
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    void setDlvrgSttlmPties(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 dlvrgSttlmPties);
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.SettlementParties13 addNewDlvrgSttlmPties();
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    void unsetDlvrgSttlmPties();
    
    /**
     * Gets the "Invstr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice getInvstr();
    
    /**
     * True if has "Invstr" element
     */
    boolean isSetInvstr();
    
    /**
     * Sets the "Invstr" element
     */
    void setInvstr(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice invstr);
    
    /**
     * Appends and returns a new empty "Invstr" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification37Choice addNewInvstr();
    
    /**
     * Unsets the "Invstr" element
     */
    void unsetInvstr();
    
    /**
     * Gets the "QlfdFrgnIntrmy" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice getQlfdFrgnIntrmy();
    
    /**
     * True if has "QlfdFrgnIntrmy" element
     */
    boolean isSetQlfdFrgnIntrmy();
    
    /**
     * Sets the "QlfdFrgnIntrmy" element
     */
    void setQlfdFrgnIntrmy(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice qlfdFrgnIntrmy);
    
    /**
     * Appends and returns a new empty "QlfdFrgnIntrmy" element
     */
    x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice addNewQlfdFrgnIntrmy();
    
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
    x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text xgetSttlmInstrPrcgAddtlDtls();
    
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
    void xsetSttlmInstrPrcgAddtlDtls(x05.x001.x024.isoStdIso20022TechXsdSese.Max350Text sttlmInstrPrcgAddtlDtls);
    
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
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 newInstance() {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
