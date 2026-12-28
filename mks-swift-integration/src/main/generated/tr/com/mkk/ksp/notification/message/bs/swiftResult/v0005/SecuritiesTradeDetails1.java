/*
 * XML Type:  SecuritiesTradeDetails1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML SecuritiesTradeDetails1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface SecuritiesTradeDetails1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecuritiesTradeDetails1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("securitiestradedetails1ce40type");
    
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
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] xgetTradIdArray();
    
    /**
     * Gets (as xml) ith "TradId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetTradIdArray(int i);
    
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
    void xsetTradIdArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] tradIdArray);
    
    /**
     * Sets (as xml) ith "TradId" element
     */
    void xsetTradIdArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text tradId);
    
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
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text insertNewTradId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text addNewTradId();
    
    /**
     * Removes the ith "TradId" element
     */
    void removeTradId(int i);
    
    /**
     * Gets array of all "CollTxId" elements
     */
    java.lang.String[] getCollTxIdArray();
    
    /**
     * Gets ith "CollTxId" element
     */
    java.lang.String getCollTxIdArray(int i);
    
    /**
     * Gets (as xml) array of all "CollTxId" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] xgetCollTxIdArray();
    
    /**
     * Gets (as xml) ith "CollTxId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetCollTxIdArray(int i);
    
    /**
     * Returns number of "CollTxId" element
     */
    int sizeOfCollTxIdArray();
    
    /**
     * Sets array of all "CollTxId" element
     */
    void setCollTxIdArray(java.lang.String[] collTxIdArray);
    
    /**
     * Sets ith "CollTxId" element
     */
    void setCollTxIdArray(int i, java.lang.String collTxId);
    
    /**
     * Sets (as xml) array of all "CollTxId" element
     */
    void xsetCollTxIdArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text[] collTxIdArray);
    
    /**
     * Sets (as xml) ith "CollTxId" element
     */
    void xsetCollTxIdArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text collTxId);
    
    /**
     * Inserts the value as the ith "CollTxId" element
     */
    void insertCollTxId(int i, java.lang.String collTxId);
    
    /**
     * Appends the value as the last "CollTxId" element
     */
    void addCollTxId(java.lang.String collTxId);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CollTxId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text insertNewCollTxId(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CollTxId" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text addNewCollTxId();
    
    /**
     * Removes the ith "CollTxId" element
     */
    void removeCollTxId(int i);
    
    /**
     * Gets the "PlcOfTrad" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 getPlcOfTrad();
    
    /**
     * True if has "PlcOfTrad" element
     */
    boolean isSetPlcOfTrad();
    
    /**
     * Sets the "PlcOfTrad" element
     */
    void setPlcOfTrad(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 plcOfTrad);
    
    /**
     * Appends and returns a new empty "PlcOfTrad" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification4 addNewPlcOfTrad();
    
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
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier xgetPlcOfClr();
    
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
    void xsetPlcOfClr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AnyBICIdentifier plcOfClr);
    
    /**
     * Unsets the "PlcOfClr" element
     */
    void unsetPlcOfClr();
    
    /**
     * Gets the "TradDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice getTradDt();
    
    /**
     * True if has "TradDt" element
     */
    boolean isSetTradDt();
    
    /**
     * Sets the "TradDt" element
     */
    void setTradDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice tradDt);
    
    /**
     * Appends and returns a new empty "TradDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeDate1Choice addNewTradDt();
    
    /**
     * Unsets the "TradDt" element
     */
    void unsetTradDt();
    
    /**
     * Gets the "SttlmDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice getSttlmDt();
    
    /**
     * Sets the "SttlmDt" element
     */
    void setSttlmDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice sttlmDt);
    
    /**
     * Appends and returns a new empty "SttlmDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDate1Choice addNewSttlmDt();
    
    /**
     * Gets the "LateDlvryDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getLateDlvryDt();
    
    /**
     * True if has "LateDlvryDt" element
     */
    boolean isSetLateDlvryDt();
    
    /**
     * Sets the "LateDlvryDt" element
     */
    void setLateDlvryDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice lateDlvryDt);
    
    /**
     * Appends and returns a new empty "LateDlvryDt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewLateDlvryDt();
    
    /**
     * Unsets the "LateDlvryDt" element
     */
    void unsetLateDlvryDt();
    
    /**
     * Gets the "DealPric" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getDealPric();
    
    /**
     * True if has "DealPric" element
     */
    boolean isSetDealPric();
    
    /**
     * Sets the "DealPric" element
     */
    void setDealPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 dealPric);
    
    /**
     * Appends and returns a new empty "DealPric" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewDealPric();
    
    /**
     * Unsets the "DealPric" element
     */
    void unsetDealPric();
    
    /**
     * Gets the "NbOfDaysAcrd" element
     */
    int getNbOfDaysAcrd();
    
    /**
     * Gets (as xml) the "NbOfDaysAcrd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number xgetNbOfDaysAcrd();
    
    /**
     * True if has "NbOfDaysAcrd" element
     */
    boolean isSetNbOfDaysAcrd();
    
    /**
     * Sets the "NbOfDaysAcrd" element
     */
    void setNbOfDaysAcrd(int nbOfDaysAcrd);
    
    /**
     * Sets (as xml) the "NbOfDaysAcrd" element
     */
    void xsetNbOfDaysAcrd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max3Number nbOfDaysAcrd);
    
    /**
     * Unsets the "NbOfDaysAcrd" element
     */
    void unsetNbOfDaysAcrd();
    
    /**
     * Gets the "OpngClsg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice getOpngClsg();
    
    /**
     * True if has "OpngClsg" element
     */
    boolean isSetOpngClsg();
    
    /**
     * Sets the "OpngClsg" element
     */
    void setOpngClsg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice opngClsg);
    
    /**
     * Appends and returns a new empty "OpngClsg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OpeningClosing1Choice addNewOpngClsg();
    
    /**
     * Unsets the "OpngClsg" element
     */
    void unsetOpngClsg();
    
    /**
     * Gets array of all "Rptg" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[] getRptgArray();
    
    /**
     * Gets ith "Rptg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice getRptgArray(int i);
    
    /**
     * Returns number of "Rptg" element
     */
    int sizeOfRptgArray();
    
    /**
     * Sets array of all "Rptg" element
     */
    void setRptgArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice[] rptgArray);
    
    /**
     * Sets ith "Rptg" element
     */
    void setRptgArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice rptg);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rptg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice insertNewRptg(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rptg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Reporting2Choice addNewRptg();
    
    /**
     * Removes the ith "Rptg" element
     */
    void removeRptg(int i);
    
    /**
     * Gets array of all "TradTxCond" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[] getTradTxCondArray();
    
    /**
     * Gets ith "TradTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice getTradTxCondArray(int i);
    
    /**
     * Returns number of "TradTxCond" element
     */
    int sizeOfTradTxCondArray();
    
    /**
     * Sets array of all "TradTxCond" element
     */
    void setTradTxCondArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice[] tradTxCondArray);
    
    /**
     * Sets ith "TradTxCond" element
     */
    void setTradTxCondArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice tradTxCond);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TradTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice insertNewTradTxCond(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TradTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeTransactionCondition1Choice addNewTradTxCond();
    
    /**
     * Removes the ith "TradTxCond" element
     */
    void removeTradTxCond(int i);
    
    /**
     * Gets the "InvstrCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice getInvstrCpcty();
    
    /**
     * True if has "InvstrCpcty" element
     */
    boolean isSetInvstrCpcty();
    
    /**
     * Sets the "InvstrCpcty" element
     */
    void setInvstrCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice invstrCpcty);
    
    /**
     * Appends and returns a new empty "InvstrCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.InvestorCapacity1Choice addNewInvstrCpcty();
    
    /**
     * Unsets the "InvstrCpcty" element
     */
    void unsetInvstrCpcty();
    
    /**
     * Gets the "TradOrgtrRole" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice getTradOrgtrRole();
    
    /**
     * True if has "TradOrgtrRole" element
     */
    boolean isSetTradOrgtrRole();
    
    /**
     * Sets the "TradOrgtrRole" element
     */
    void setTradOrgtrRole(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice tradOrgtrRole);
    
    /**
     * Appends and returns a new empty "TradOrgtrRole" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TradeOriginator1Choice addNewTradOrgtrRole();
    
    /**
     * Unsets the "TradOrgtrRole" element
     */
    void unsetTradOrgtrRole();
    
    /**
     * Gets the "TpOfPric" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice getTpOfPric();
    
    /**
     * True if has "TpOfPric" element
     */
    boolean isSetTpOfPric();
    
    /**
     * Sets the "TpOfPric" element
     */
    void setTpOfPric(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice tpOfPric);
    
    /**
     * Appends and returns a new empty "TpOfPric" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TypeOfPrice3Choice addNewTpOfPric();
    
    /**
     * Unsets the "TpOfPric" element
     */
    void unsetTpOfPric();
    
    /**
     * Gets the "CcyToBuyOrSell" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice getCcyToBuyOrSell();
    
    /**
     * True if has "CcyToBuyOrSell" element
     */
    boolean isSetCcyToBuyOrSell();
    
    /**
     * Sets the "CcyToBuyOrSell" element
     */
    void setCcyToBuyOrSell(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice ccyToBuyOrSell);
    
    /**
     * Appends and returns a new empty "CcyToBuyOrSell" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CurrencyToBuyOrSell1Choice addNewCcyToBuyOrSell();
    
    /**
     * Unsets the "CcyToBuyOrSell" element
     */
    void unsetCcyToBuyOrSell();
    
    /**
     * Gets the "MtchgSts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice getMtchgSts();
    
    /**
     * True if has "MtchgSts" element
     */
    boolean isSetMtchgSts();
    
    /**
     * Sets the "MtchgSts" element
     */
    void setMtchgSts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice mtchgSts);
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MatchingStatus1Choice addNewMtchgSts();
    
    /**
     * Unsets the "MtchgSts" element
     */
    void unsetMtchgSts();
    
    /**
     * Gets the "AffirmSts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice getAffirmSts();
    
    /**
     * True if has "AffirmSts" element
     */
    boolean isSetAffirmSts();
    
    /**
     * Sets the "AffirmSts" element
     */
    void setAffirmSts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice affirmSts);
    
    /**
     * Appends and returns a new empty "AffirmSts" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AffirmationStatus1Choice addNewAffirmSts();
    
    /**
     * Unsets the "AffirmSts" element
     */
    void unsetAffirmSts();
    
    /**
     * Gets the "FxAddtlDtls" element
     */
    java.lang.String getFxAddtlDtls();
    
    /**
     * Gets (as xml) the "FxAddtlDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetFxAddtlDtls();
    
    /**
     * True if has "FxAddtlDtls" element
     */
    boolean isSetFxAddtlDtls();
    
    /**
     * Sets the "FxAddtlDtls" element
     */
    void setFxAddtlDtls(java.lang.String fxAddtlDtls);
    
    /**
     * Sets (as xml) the "FxAddtlDtls" element
     */
    void xsetFxAddtlDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text fxAddtlDtls);
    
    /**
     * Unsets the "FxAddtlDtls" element
     */
    void unsetFxAddtlDtls();
    
    /**
     * Gets the "SttlmInstrPrcgAddtlDtls" element
     */
    java.lang.String getSttlmInstrPrcgAddtlDtls();
    
    /**
     * Gets (as xml) the "SttlmInstrPrcgAddtlDtls" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetSttlmInstrPrcgAddtlDtls();
    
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
    void xsetSttlmInstrPrcgAddtlDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text sttlmInstrPrcgAddtlDtls);
    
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
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
