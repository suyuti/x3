/*
 * XML Type:  SettlementDetails1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005;


/**
 * An XML SettlementDetails1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public interface SettlementDetails1 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementDetails1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementdetails1cbebtype");
    
    /**
     * Gets the "HldInd" element
     */
    boolean getHldInd();
    
    /**
     * Gets (as xml) the "HldInd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetHldInd();
    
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
    void xsetHldInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator hldInd);
    
    /**
     * Unsets the "HldInd" element
     */
    void unsetHldInd();
    
    /**
     * Gets the "Prty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice getPrty();
    
    /**
     * True if has "Prty" element
     */
    boolean isSetPrty();
    
    /**
     * Sets the "Prty" element
     */
    void setPrty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice prty);
    
    /**
     * Appends and returns a new empty "Prty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice addNewPrty();
    
    /**
     * Unsets the "Prty" element
     */
    void unsetPrty();
    
    /**
     * Gets the "SctiesTxTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice getSctiesTxTp();
    
    /**
     * Sets the "SctiesTxTp" element
     */
    void setSctiesTxTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice sctiesTxTp);
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice addNewSctiesTxTp();
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[] getSttlmTxCondArray();
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice getSttlmTxCondArray(int i);
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    int sizeOfSttlmTxCondArray();
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    void setSttlmTxCondArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[] sttlmTxCondArray);
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    void setSttlmTxCondArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice sttlmTxCond);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice insertNewSttlmTxCond(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice addNewSttlmTxCond();
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    void removeSttlmTxCond(int i);
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    boolean getPrtlSttlmInd();
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetPrtlSttlmInd();
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    boolean isSetPrtlSttlmInd();
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    void setPrtlSttlmInd(boolean prtlSttlmInd);
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    void xsetPrtlSttlmInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator prtlSttlmInd);
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    void unsetPrtlSttlmInd();
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice getBnfclOwnrsh();
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    boolean isSetBnfclOwnrsh();
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    void setBnfclOwnrsh(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice bnfclOwnrsh);
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice addNewBnfclOwnrsh();
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    void unsetBnfclOwnrsh();
    
    /**
     * Gets the "BlckTrad" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice getBlckTrad();
    
    /**
     * True if has "BlckTrad" element
     */
    boolean isSetBlckTrad();
    
    /**
     * Sets the "BlckTrad" element
     */
    void setBlckTrad(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice blckTrad);
    
    /**
     * Appends and returns a new empty "BlckTrad" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice addNewBlckTrad();
    
    /**
     * Unsets the "BlckTrad" element
     */
    void unsetBlckTrad();
    
    /**
     * Gets the "CCPElgblty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice getCCPElgblty();
    
    /**
     * True if has "CCPElgblty" element
     */
    boolean isSetCCPElgblty();
    
    /**
     * Sets the "CCPElgblty" element
     */
    void setCCPElgblty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice ccpElgblty);
    
    /**
     * Appends and returns a new empty "CCPElgblty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice addNewCCPElgblty();
    
    /**
     * Unsets the "CCPElgblty" element
     */
    void unsetCCPElgblty();
    
    /**
     * Gets the "DlvryRtrRsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice getDlvryRtrRsn();
    
    /**
     * True if has "DlvryRtrRsn" element
     */
    boolean isSetDlvryRtrRsn();
    
    /**
     * Sets the "DlvryRtrRsn" element
     */
    void setDlvryRtrRsn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice dlvryRtrRsn);
    
    /**
     * Appends and returns a new empty "DlvryRtrRsn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice addNewDlvryRtrRsn();
    
    /**
     * Unsets the "DlvryRtrRsn" element
     */
    void unsetDlvryRtrRsn();
    
    /**
     * Gets the "CshClrSys" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice getCshClrSys();
    
    /**
     * True if has "CshClrSys" element
     */
    boolean isSetCshClrSys();
    
    /**
     * Sets the "CshClrSys" element
     */
    void setCshClrSys(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice cshClrSys);
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice addNewCshClrSys();
    
    /**
     * Unsets the "CshClrSys" element
     */
    void unsetCshClrSys();
    
    /**
     * Gets the "XpsrTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice getXpsrTp();
    
    /**
     * True if has "XpsrTp" element
     */
    boolean isSetXpsrTp();
    
    /**
     * Sets the "XpsrTp" element
     */
    void setXpsrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice xpsrTp);
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice addNewXpsrTp();
    
    /**
     * Unsets the "XpsrTp" element
     */
    void unsetXpsrTp();
    
    /**
     * Gets the "FxStgInstr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice getFxStgInstr();
    
    /**
     * True if has "FxStgInstr" element
     */
    boolean isSetFxStgInstr();
    
    /**
     * Sets the "FxStgInstr" element
     */
    void setFxStgInstr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice fxStgInstr);
    
    /**
     * Appends and returns a new empty "FxStgInstr" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice addNewFxStgInstr();
    
    /**
     * Unsets the "FxStgInstr" element
     */
    void unsetFxStgInstr();
    
    /**
     * Gets the "MktClntSd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice getMktClntSd();
    
    /**
     * True if has "MktClntSd" element
     */
    boolean isSetMktClntSd();
    
    /**
     * Sets the "MktClntSd" element
     */
    void setMktClntSd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice mktClntSd);
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice addNewMktClntSd();
    
    /**
     * Unsets the "MktClntSd" element
     */
    void unsetMktClntSd();
    
    /**
     * Gets the "NetgElgblty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice getNetgElgblty();
    
    /**
     * True if has "NetgElgblty" element
     */
    boolean isSetNetgElgblty();
    
    /**
     * Sets the "NetgElgblty" element
     */
    void setNetgElgblty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice netgElgblty);
    
    /**
     * Appends and returns a new empty "NetgElgblty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice addNewNetgElgblty();
    
    /**
     * Unsets the "NetgElgblty" element
     */
    void unsetNetgElgblty();
    
    /**
     * Gets the "Regn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice getRegn();
    
    /**
     * True if has "Regn" element
     */
    boolean isSetRegn();
    
    /**
     * Sets the "Regn" element
     */
    void setRegn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice regn);
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice addNewRegn();
    
    /**
     * Unsets the "Regn" element
     */
    void unsetRegn();
    
    /**
     * Gets the "RpTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice getRpTp();
    
    /**
     * True if has "RpTp" element
     */
    boolean isSetRpTp();
    
    /**
     * Sets the "RpTp" element
     */
    void setRpTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice rpTp);
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice addNewRpTp();
    
    /**
     * Unsets the "RpTp" element
     */
    void unsetRpTp();
    
    /**
     * Gets the "LglRstrctns" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice getLglRstrctns();
    
    /**
     * True if has "LglRstrctns" element
     */
    boolean isSetLglRstrctns();
    
    /**
     * Sets the "LglRstrctns" element
     */
    void setLglRstrctns(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice lglRstrctns);
    
    /**
     * Appends and returns a new empty "LglRstrctns" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice addNewLglRstrctns();
    
    /**
     * Unsets the "LglRstrctns" element
     */
    void unsetLglRstrctns();
    
    /**
     * Gets the "SctiesRTGS" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice getSctiesRTGS();
    
    /**
     * True if has "SctiesRTGS" element
     */
    boolean isSetSctiesRTGS();
    
    /**
     * Sets the "SctiesRTGS" element
     */
    void setSctiesRTGS(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice sctiesRTGS);
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice addNewSctiesRTGS();
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    void unsetSctiesRTGS();
    
    /**
     * Gets the "SttlgCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice getSttlgCpcty();
    
    /**
     * True if has "SttlgCpcty" element
     */
    boolean isSetSttlgCpcty();
    
    /**
     * Sets the "SttlgCpcty" element
     */
    void setSttlgCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice sttlgCpcty);
    
    /**
     * Appends and returns a new empty "SttlgCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice addNewSttlgCpcty();
    
    /**
     * Unsets the "SttlgCpcty" element
     */
    void unsetSttlgCpcty();
    
    /**
     * Gets the "SttlmSysMtd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice getSttlmSysMtd();
    
    /**
     * True if has "SttlmSysMtd" element
     */
    boolean isSetSttlmSysMtd();
    
    /**
     * Sets the "SttlmSysMtd" element
     */
    void setSttlmSysMtd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice sttlmSysMtd);
    
    /**
     * Appends and returns a new empty "SttlmSysMtd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice addNewSttlmSysMtd();
    
    /**
     * Unsets the "SttlmSysMtd" element
     */
    void unsetSttlmSysMtd();
    
    /**
     * Gets the "TaxCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice getTaxCpcty();
    
    /**
     * True if has "TaxCpcty" element
     */
    boolean isSetTaxCpcty();
    
    /**
     * Sets the "TaxCpcty" element
     */
    void setTaxCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice taxCpcty);
    
    /**
     * Appends and returns a new empty "TaxCpcty" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice addNewTaxCpcty();
    
    /**
     * Unsets the "TaxCpcty" element
     */
    void unsetTaxCpcty();
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 getStmpDtyTaxBsis();
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    boolean isSetStmpDtyTaxBsis();
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    void setStmpDtyTaxBsis(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 stmpDtyTaxBsis);
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 addNewStmpDtyTaxBsis();
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    void unsetStmpDtyTaxBsis();
    
    /**
     * Gets the "Trckg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice getTrckg();
    
    /**
     * True if has "Trckg" element
     */
    boolean isSetTrckg();
    
    /**
     * Sets the "Trckg" element
     */
    void setTrckg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice trckg);
    
    /**
     * Appends and returns a new empty "Trckg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice addNewTrckg();
    
    /**
     * Unsets the "Trckg" element
     */
    void unsetTrckg();
    
    /**
     * Gets the "AutomtcBrrwg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice getAutomtcBrrwg();
    
    /**
     * True if has "AutomtcBrrwg" element
     */
    boolean isSetAutomtcBrrwg();
    
    /**
     * Sets the "AutomtcBrrwg" element
     */
    void setAutomtcBrrwg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice automtcBrrwg);
    
    /**
     * Appends and returns a new empty "AutomtcBrrwg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice addNewAutomtcBrrwg();
    
    /**
     * Unsets the "AutomtcBrrwg" element
     */
    void unsetAutomtcBrrwg();
    
    /**
     * Gets the "LttrOfGrnt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice getLttrOfGrnt();
    
    /**
     * True if has "LttrOfGrnt" element
     */
    boolean isSetLttrOfGrnt();
    
    /**
     * Sets the "LttrOfGrnt" element
     */
    void setLttrOfGrnt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice lttrOfGrnt);
    
    /**
     * Appends and returns a new empty "LttrOfGrnt" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice addNewLttrOfGrnt();
    
    /**
     * Unsets the "LttrOfGrnt" element
     */
    void unsetLttrOfGrnt();
    
    /**
     * Gets the "RtrLeg" element
     */
    boolean getRtrLeg();
    
    /**
     * Gets (as xml) the "RtrLeg" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetRtrLeg();
    
    /**
     * True if has "RtrLeg" element
     */
    boolean isSetRtrLeg();
    
    /**
     * Sets the "RtrLeg" element
     */
    void setRtrLeg(boolean rtrLeg);
    
    /**
     * Sets (as xml) the "RtrLeg" element
     */
    void xsetRtrLeg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator rtrLeg);
    
    /**
     * Unsets the "RtrLeg" element
     */
    void unsetRtrLeg();
    
    /**
     * Gets the "ModCxlAllwd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice getModCxlAllwd();
    
    /**
     * True if has "ModCxlAllwd" element
     */
    boolean isSetModCxlAllwd();
    
    /**
     * Sets the "ModCxlAllwd" element
     */
    void setModCxlAllwd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice modCxlAllwd);
    
    /**
     * Appends and returns a new empty "ModCxlAllwd" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice addNewModCxlAllwd();
    
    /**
     * Unsets the "ModCxlAllwd" element
     */
    void unsetModCxlAllwd();
    
    /**
     * Gets the "ElgblForColl" element
     */
    boolean getElgblForColl();
    
    /**
     * Gets (as xml) the "ElgblForColl" element
     */
    tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetElgblForColl();
    
    /**
     * True if has "ElgblForColl" element
     */
    boolean isSetElgblForColl();
    
    /**
     * Sets the "ElgblForColl" element
     */
    void setElgblForColl(boolean elgblForColl);
    
    /**
     * Sets (as xml) the "ElgblForColl" element
     */
    void xsetElgblForColl(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator elgblForColl);
    
    /**
     * Unsets the "ElgblForColl" element
     */
    void unsetElgblForColl();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 newInstance() {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
