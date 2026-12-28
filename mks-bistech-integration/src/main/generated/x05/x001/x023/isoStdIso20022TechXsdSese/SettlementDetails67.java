/*
 * XML Type:  SettlementDetails67
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese;


/**
 * An XML SettlementDetails67(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public interface SettlementDetails67 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementDetails67.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sC25E1ECAA33614907489E34E88D1F27B").resolveHandle("settlementdetails678cf5type");
    
    /**
     * Gets the "HldInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.HoldIndicator4 getHldInd();
    
    /**
     * True if has "HldInd" element
     */
    boolean isSetHldInd();
    
    /**
     * Sets the "HldInd" element
     */
    void setHldInd(x05.x001.x023.isoStdIso20022TechXsdSese.HoldIndicator4 hldInd);
    
    /**
     * Appends and returns a new empty "HldInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.HoldIndicator4 addNewHldInd();
    
    /**
     * Unsets the "HldInd" element
     */
    void unsetHldInd();
    
    /**
     * Gets the "Prty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PriorityNumeric1Choice getPrty();
    
    /**
     * True if has "Prty" element
     */
    boolean isSetPrty();
    
    /**
     * Sets the "Prty" element
     */
    void setPrty(x05.x001.x023.isoStdIso20022TechXsdSese.PriorityNumeric1Choice prty);
    
    /**
     * Appends and returns a new empty "Prty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.PriorityNumeric1Choice addNewPrty();
    
    /**
     * Unsets the "Prty" element
     */
    void unsetPrty();
    
    /**
     * Gets the "SctiesTxTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice getSctiesTxTp();
    
    /**
     * Sets the "SctiesTxTp" element
     */
    void setSctiesTxTp(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice sctiesTxTp);
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTransactionType9Choice addNewSctiesTxTp();
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[] getSttlmTxCondArray();
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice getSttlmTxCondArray(int i);
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    int sizeOfSttlmTxCondArray();
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    void setSttlmTxCondArray(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice[] sttlmTxCondArray);
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    void setSttlmTxCondArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice sttlmTxCond);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice insertNewSttlmTxCond(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition12Choice addNewSttlmTxCond();
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    void removeSttlmTxCond(int i);
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code.Enum getPrtlSttlmInd();
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code xgetPrtlSttlmInd();
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    boolean isSetPrtlSttlmInd();
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    void setPrtlSttlmInd(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code.Enum prtlSttlmInd);
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    void xsetPrtlSttlmInd(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTransactionCondition5Code prtlSttlmInd);
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    void unsetPrtlSttlmInd();
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice getBnfclOwnrsh();
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    boolean isSetBnfclOwnrsh();
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    void setBnfclOwnrsh(x05.x001.x023.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice bnfclOwnrsh);
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.BeneficialOwnership1Choice addNewBnfclOwnrsh();
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    void unsetBnfclOwnrsh();
    
    /**
     * Gets the "BlckTrad" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.BlockTrade1Choice getBlckTrad();
    
    /**
     * True if has "BlckTrad" element
     */
    boolean isSetBlckTrad();
    
    /**
     * Sets the "BlckTrad" element
     */
    void setBlckTrad(x05.x001.x023.isoStdIso20022TechXsdSese.BlockTrade1Choice blckTrad);
    
    /**
     * Appends and returns a new empty "BlckTrad" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.BlockTrade1Choice addNewBlckTrad();
    
    /**
     * Unsets the "BlckTrad" element
     */
    void unsetBlckTrad();
    
    /**
     * Gets the "CCPElgblty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice getCCPElgblty();
    
    /**
     * True if has "CCPElgblty" element
     */
    boolean isSetCCPElgblty();
    
    /**
     * Sets the "CCPElgblty" element
     */
    void setCCPElgblty(x05.x001.x023.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice ccpElgblty);
    
    /**
     * Appends and returns a new empty "CCPElgblty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CentralCounterPartyEligibility1Choice addNewCCPElgblty();
    
    /**
     * Unsets the "CCPElgblty" element
     */
    void unsetCCPElgblty();
    
    /**
     * Gets the "DlvryRtrRsn" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReturn1Choice getDlvryRtrRsn();
    
    /**
     * True if has "DlvryRtrRsn" element
     */
    boolean isSetDlvryRtrRsn();
    
    /**
     * Sets the "DlvryRtrRsn" element
     */
    void setDlvryRtrRsn(x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReturn1Choice dlvryRtrRsn);
    
    /**
     * Appends and returns a new empty "DlvryRtrRsn" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.DeliveryReturn1Choice addNewDlvryRtrRsn();
    
    /**
     * Unsets the "DlvryRtrRsn" element
     */
    void unsetDlvryRtrRsn();
    
    /**
     * Gets the "CshClrSys" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice getCshClrSys();
    
    /**
     * True if has "CshClrSys" element
     */
    boolean isSetCshClrSys();
    
    /**
     * Sets the "CshClrSys" element
     */
    void setCshClrSys(x05.x001.x023.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice cshClrSys);
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.CashSettlementSystem1Choice addNewCshClrSys();
    
    /**
     * Unsets the "CshClrSys" element
     */
    void unsetCshClrSys();
    
    /**
     * Gets the "XpsrTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ExposureType10Choice getXpsrTp();
    
    /**
     * True if has "XpsrTp" element
     */
    boolean isSetXpsrTp();
    
    /**
     * Sets the "XpsrTp" element
     */
    void setXpsrTp(x05.x001.x023.isoStdIso20022TechXsdSese.ExposureType10Choice xpsrTp);
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ExposureType10Choice addNewXpsrTp();
    
    /**
     * Unsets the "XpsrTp" element
     */
    void unsetXpsrTp();
    
    /**
     * Gets the "FxStgInstr" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FXStandingInstruction1Choice getFxStgInstr();
    
    /**
     * True if has "FxStgInstr" element
     */
    boolean isSetFxStgInstr();
    
    /**
     * Sets the "FxStgInstr" element
     */
    void setFxStgInstr(x05.x001.x023.isoStdIso20022TechXsdSese.FXStandingInstruction1Choice fxStgInstr);
    
    /**
     * Appends and returns a new empty "FxStgInstr" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.FXStandingInstruction1Choice addNewFxStgInstr();
    
    /**
     * Unsets the "FxStgInstr" element
     */
    void unsetFxStgInstr();
    
    /**
     * Gets the "MktClntSd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.MarketClientSide1Choice getMktClntSd();
    
    /**
     * True if has "MktClntSd" element
     */
    boolean isSetMktClntSd();
    
    /**
     * Sets the "MktClntSd" element
     */
    void setMktClntSd(x05.x001.x023.isoStdIso20022TechXsdSese.MarketClientSide1Choice mktClntSd);
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.MarketClientSide1Choice addNewMktClntSd();
    
    /**
     * Unsets the "MktClntSd" element
     */
    void unsetMktClntSd();
    
    /**
     * Gets the "NetgElgblty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.NettingEligibility1Choice getNetgElgblty();
    
    /**
     * True if has "NetgElgblty" element
     */
    boolean isSetNetgElgblty();
    
    /**
     * Sets the "NetgElgblty" element
     */
    void setNetgElgblty(x05.x001.x023.isoStdIso20022TechXsdSese.NettingEligibility1Choice netgElgblty);
    
    /**
     * Appends and returns a new empty "NetgElgblty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.NettingEligibility1Choice addNewNetgElgblty();
    
    /**
     * Unsets the "NetgElgblty" element
     */
    void unsetNetgElgblty();
    
    /**
     * Gets the "Regn" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Registration1Choice getRegn();
    
    /**
     * True if has "Regn" element
     */
    boolean isSetRegn();
    
    /**
     * Sets the "Regn" element
     */
    void setRegn(x05.x001.x023.isoStdIso20022TechXsdSese.Registration1Choice regn);
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Registration1Choice addNewRegn();
    
    /**
     * Unsets the "Regn" element
     */
    void unsetRegn();
    
    /**
     * Gets the "RpTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.RepurchaseType1Choice getRpTp();
    
    /**
     * True if has "RpTp" element
     */
    boolean isSetRpTp();
    
    /**
     * Sets the "RpTp" element
     */
    void setRpTp(x05.x001.x023.isoStdIso20022TechXsdSese.RepurchaseType1Choice rpTp);
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.RepurchaseType1Choice addNewRpTp();
    
    /**
     * Unsets the "RpTp" element
     */
    void unsetRpTp();
    
    /**
     * Gets the "LglRstrctns" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Restriction1Choice getLglRstrctns();
    
    /**
     * True if has "LglRstrctns" element
     */
    boolean isSetLglRstrctns();
    
    /**
     * Sets the "LglRstrctns" element
     */
    void setLglRstrctns(x05.x001.x023.isoStdIso20022TechXsdSese.Restriction1Choice lglRstrctns);
    
    /**
     * Appends and returns a new empty "LglRstrctns" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Restriction1Choice addNewLglRstrctns();
    
    /**
     * Unsets the "LglRstrctns" element
     */
    void unsetLglRstrctns();
    
    /**
     * Gets the "SctiesRTGS" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice getSctiesRTGS();
    
    /**
     * True if has "SctiesRTGS" element
     */
    boolean isSetSctiesRTGS();
    
    /**
     * Sets the "SctiesRTGS" element
     */
    void setSctiesRTGS(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice sctiesRTGS);
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesRTGS1Choice addNewSctiesRTGS();
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    void unsetSctiesRTGS();
    
    /**
     * Gets the "SttlgCpcty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlingCapacity4Choice getSttlgCpcty();
    
    /**
     * True if has "SttlgCpcty" element
     */
    boolean isSetSttlgCpcty();
    
    /**
     * Sets the "SttlgCpcty" element
     */
    void setSttlgCpcty(x05.x001.x023.isoStdIso20022TechXsdSese.SettlingCapacity4Choice sttlgCpcty);
    
    /**
     * Appends and returns a new empty "SttlgCpcty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlingCapacity4Choice addNewSttlgCpcty();
    
    /**
     * Unsets the "SttlgCpcty" element
     */
    void unsetSttlgCpcty();
    
    /**
     * Gets the "SttlmSysMtd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice getSttlmSysMtd();
    
    /**
     * True if has "SttlmSysMtd" element
     */
    boolean isSetSttlmSysMtd();
    
    /**
     * Sets the "SttlmSysMtd" element
     */
    void setSttlmSysMtd(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice sttlmSysMtd);
    
    /**
     * Appends and returns a new empty "SttlmSysMtd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.SettlementSystemMethod1Choice addNewSttlmSysMtd();
    
    /**
     * Unsets the "SttlmSysMtd" element
     */
    void unsetSttlmSysMtd();
    
    /**
     * Gets the "TaxCpcty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice getTaxCpcty();
    
    /**
     * True if has "TaxCpcty" element
     */
    boolean isSetTaxCpcty();
    
    /**
     * Sets the "TaxCpcty" element
     */
    void setTaxCpcty(x05.x001.x023.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice taxCpcty);
    
    /**
     * Appends and returns a new empty "TaxCpcty" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.TaxCapacityParty1Choice addNewTaxCpcty();
    
    /**
     * Unsets the "TaxCpcty" element
     */
    void unsetTaxCpcty();
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 getStmpDtyTaxBsis();
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    boolean isSetStmpDtyTaxBsis();
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    void setStmpDtyTaxBsis(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 stmpDtyTaxBsis);
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 addNewStmpDtyTaxBsis();
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    void unsetStmpDtyTaxBsis();
    
    /**
     * Gets the "Trckg" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Tracking1Choice getTrckg();
    
    /**
     * True if has "Trckg" element
     */
    boolean isSetTrckg();
    
    /**
     * Sets the "Trckg" element
     */
    void setTrckg(x05.x001.x023.isoStdIso20022TechXsdSese.Tracking1Choice trckg);
    
    /**
     * Appends and returns a new empty "Trckg" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.Tracking1Choice addNewTrckg();
    
    /**
     * Unsets the "Trckg" element
     */
    void unsetTrckg();
    
    /**
     * Gets the "AutomtcBrrwg" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AutomaticBorrowing1Choice getAutomtcBrrwg();
    
    /**
     * True if has "AutomtcBrrwg" element
     */
    boolean isSetAutomtcBrrwg();
    
    /**
     * Sets the "AutomtcBrrwg" element
     */
    void setAutomtcBrrwg(x05.x001.x023.isoStdIso20022TechXsdSese.AutomaticBorrowing1Choice automtcBrrwg);
    
    /**
     * Appends and returns a new empty "AutomtcBrrwg" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.AutomaticBorrowing1Choice addNewAutomtcBrrwg();
    
    /**
     * Unsets the "AutomtcBrrwg" element
     */
    void unsetAutomtcBrrwg();
    
    /**
     * Gets the "LttrOfGrnt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice getLttrOfGrnt();
    
    /**
     * True if has "LttrOfGrnt" element
     */
    boolean isSetLttrOfGrnt();
    
    /**
     * Sets the "LttrOfGrnt" element
     */
    void setLttrOfGrnt(x05.x001.x023.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice lttrOfGrnt);
    
    /**
     * Appends and returns a new empty "LttrOfGrnt" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.LetterOfGuarantee1Choice addNewLttrOfGrnt();
    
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
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetRtrLeg();
    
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
    void xsetRtrLeg(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator rtrLeg);
    
    /**
     * Unsets the "RtrLeg" element
     */
    void unsetRtrLeg();
    
    /**
     * Gets the "ModCxlAllwd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice getModCxlAllwd();
    
    /**
     * True if has "ModCxlAllwd" element
     */
    boolean isSetModCxlAllwd();
    
    /**
     * Sets the "ModCxlAllwd" element
     */
    void setModCxlAllwd(x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice modCxlAllwd);
    
    /**
     * Appends and returns a new empty "ModCxlAllwd" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.ModificationCancellationAllowed1Choice addNewModCxlAllwd();
    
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
    x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetElgblForColl();
    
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
    void xsetElgblForColl(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator elgblForColl);
    
    /**
     * Unsets the "ElgblForColl" element
     */
    void unsetElgblForColl();
    
    /**
     * Gets the "SctiesSubBalTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 getSctiesSubBalTp();
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    boolean isSetSctiesSubBalTp();
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    void setSctiesSubBalTp(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 sctiesSubBalTp);
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 addNewSctiesSubBalTp();
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    void unsetSctiesSubBalTp();
    
    /**
     * Gets the "CshSubBalTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 getCshSubBalTp();
    
    /**
     * True if has "CshSubBalTp" element
     */
    boolean isSetCshSubBalTp();
    
    /**
     * Sets the "CshSubBalTp" element
     */
    void setCshSubBalTp(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 cshSubBalTp);
    
    /**
     * Appends and returns a new empty "CshSubBalTp" element
     */
    x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 addNewCshSubBalTp();
    
    /**
     * Unsets the "CshSubBalTp" element
     */
    void unsetCshSubBalTp();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 newInstance() {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
