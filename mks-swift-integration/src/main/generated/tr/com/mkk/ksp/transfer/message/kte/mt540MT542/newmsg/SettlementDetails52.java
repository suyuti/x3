/*
 * XML Type:  SettlementDetails52
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg;


/**
 * An XML SettlementDetails52(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public interface SettlementDetails52 extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SettlementDetails52.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sCCE99FCCFCCD8CCEB3F1E2781CA83230").resolveHandle("settlementdetails529acdtype");
    
    /**
     * Gets the "HldInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.HoldIndicator5 getHldInd();
    
    /**
     * True if has "HldInd" element
     */
    boolean isSetHldInd();
    
    /**
     * Sets the "HldInd" element
     */
    void setHldInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.HoldIndicator5 hldInd);
    
    /**
     * Appends and returns a new empty "HldInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.HoldIndicator5 addNewHldInd();
    
    /**
     * Unsets the "HldInd" element
     */
    void unsetHldInd();
    
    /**
     * Gets the "Prty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PriorityNumeric2Choice getPrty();
    
    /**
     * True if has "Prty" element
     */
    boolean isSetPrty();
    
    /**
     * Sets the "Prty" element
     */
    void setPrty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PriorityNumeric2Choice prty);
    
    /**
     * Appends and returns a new empty "Prty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PriorityNumeric2Choice addNewPrty();
    
    /**
     * Unsets the "Prty" element
     */
    void unsetPrty();
    
    /**
     * Gets the "SctiesTxTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTransactionType16Choice getSctiesTxTp();
    
    /**
     * Sets the "SctiesTxTp" element
     */
    void setSctiesTxTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTransactionType16Choice sctiesTxTp);
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTransactionType16Choice addNewSctiesTxTp();
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice[] getSttlmTxCondArray();
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice getSttlmTxCondArray(int i);
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    int sizeOfSttlmTxCondArray();
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    void setSttlmTxCondArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice[] sttlmTxCondArray);
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    void setSttlmTxCondArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice sttlmTxCond);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice insertNewSttlmTxCond(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition14Choice addNewSttlmTxCond();
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    void removeSttlmTxCond(int i);
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition5Code.Enum getPrtlSttlmInd();
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition5Code xgetPrtlSttlmInd();
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    boolean isSetPrtlSttlmInd();
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    void setPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition5Code.Enum prtlSttlmInd);
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    void xsetPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTransactionCondition5Code prtlSttlmInd);
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    void unsetPrtlSttlmInd();
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BeneficialOwnership2Choice getBnfclOwnrsh();
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    boolean isSetBnfclOwnrsh();
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    void setBnfclOwnrsh(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BeneficialOwnership2Choice bnfclOwnrsh);
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BeneficialOwnership2Choice addNewBnfclOwnrsh();
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    void unsetBnfclOwnrsh();
    
    /**
     * Gets the "BlckTrad" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BlockTrade2Choice getBlckTrad();
    
    /**
     * True if has "BlckTrad" element
     */
    boolean isSetBlckTrad();
    
    /**
     * Sets the "BlckTrad" element
     */
    void setBlckTrad(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BlockTrade2Choice blckTrad);
    
    /**
     * Appends and returns a new empty "BlckTrad" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.BlockTrade2Choice addNewBlckTrad();
    
    /**
     * Unsets the "BlckTrad" element
     */
    void unsetBlckTrad();
    
    /**
     * Gets the "CCPElgblty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CentralCounterPartyEligibility2Choice getCCPElgblty();
    
    /**
     * True if has "CCPElgblty" element
     */
    boolean isSetCCPElgblty();
    
    /**
     * Sets the "CCPElgblty" element
     */
    void setCCPElgblty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CentralCounterPartyEligibility2Choice ccpElgblty);
    
    /**
     * Appends and returns a new empty "CCPElgblty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CentralCounterPartyEligibility2Choice addNewCCPElgblty();
    
    /**
     * Unsets the "CCPElgblty" element
     */
    void unsetCCPElgblty();
    
    /**
     * Gets the "DlvryRtrRsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReturn2Choice getDlvryRtrRsn();
    
    /**
     * True if has "DlvryRtrRsn" element
     */
    boolean isSetDlvryRtrRsn();
    
    /**
     * Sets the "DlvryRtrRsn" element
     */
    void setDlvryRtrRsn(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReturn2Choice dlvryRtrRsn);
    
    /**
     * Appends and returns a new empty "DlvryRtrRsn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DeliveryReturn2Choice addNewDlvryRtrRsn();
    
    /**
     * Unsets the "DlvryRtrRsn" element
     */
    void unsetDlvryRtrRsn();
    
    /**
     * Gets the "CshClrSys" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashSettlementSystem2Choice getCshClrSys();
    
    /**
     * True if has "CshClrSys" element
     */
    boolean isSetCshClrSys();
    
    /**
     * Sets the "CshClrSys" element
     */
    void setCshClrSys(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashSettlementSystem2Choice cshClrSys);
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashSettlementSystem2Choice addNewCshClrSys();
    
    /**
     * Unsets the "CshClrSys" element
     */
    void unsetCshClrSys();
    
    /**
     * Gets the "XpsrTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType7Choice getXpsrTp();
    
    /**
     * True if has "XpsrTp" element
     */
    boolean isSetXpsrTp();
    
    /**
     * Sets the "XpsrTp" element
     */
    void setXpsrTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType7Choice xpsrTp);
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ExposureType7Choice addNewXpsrTp();
    
    /**
     * Unsets the "XpsrTp" element
     */
    void unsetXpsrTp();
    
    /**
     * Gets the "FxStgInstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FXStandingInstruction2Choice getFxStgInstr();
    
    /**
     * True if has "FxStgInstr" element
     */
    boolean isSetFxStgInstr();
    
    /**
     * Sets the "FxStgInstr" element
     */
    void setFxStgInstr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FXStandingInstruction2Choice fxStgInstr);
    
    /**
     * Appends and returns a new empty "FxStgInstr" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FXStandingInstruction2Choice addNewFxStgInstr();
    
    /**
     * Unsets the "FxStgInstr" element
     */
    void unsetFxStgInstr();
    
    /**
     * Gets the "MktClntSd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.MarketClientSide2Choice getMktClntSd();
    
    /**
     * True if has "MktClntSd" element
     */
    boolean isSetMktClntSd();
    
    /**
     * Sets the "MktClntSd" element
     */
    void setMktClntSd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.MarketClientSide2Choice mktClntSd);
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.MarketClientSide2Choice addNewMktClntSd();
    
    /**
     * Unsets the "MktClntSd" element
     */
    void unsetMktClntSd();
    
    /**
     * Gets the "NetgElgblty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NettingEligibility2Choice getNetgElgblty();
    
    /**
     * True if has "NetgElgblty" element
     */
    boolean isSetNetgElgblty();
    
    /**
     * Sets the "NetgElgblty" element
     */
    void setNetgElgblty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NettingEligibility2Choice netgElgblty);
    
    /**
     * Appends and returns a new empty "NetgElgblty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NettingEligibility2Choice addNewNetgElgblty();
    
    /**
     * Unsets the "NetgElgblty" element
     */
    void unsetNetgElgblty();
    
    /**
     * Gets the "Regn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration2Choice getRegn();
    
    /**
     * True if has "Regn" element
     */
    boolean isSetRegn();
    
    /**
     * Sets the "Regn" element
     */
    void setRegn(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration2Choice regn);
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration2Choice addNewRegn();
    
    /**
     * Unsets the "Regn" element
     */
    void unsetRegn();
    
    /**
     * Gets the "RpTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RepurchaseType4Choice getRpTp();
    
    /**
     * True if has "RpTp" element
     */
    boolean isSetRpTp();
    
    /**
     * Sets the "RpTp" element
     */
    void setRpTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RepurchaseType4Choice rpTp);
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RepurchaseType4Choice addNewRpTp();
    
    /**
     * Unsets the "RpTp" element
     */
    void unsetRpTp();
    
    /**
     * Gets the "LglRstrctns" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Restriction2Choice getLglRstrctns();
    
    /**
     * True if has "LglRstrctns" element
     */
    boolean isSetLglRstrctns();
    
    /**
     * Sets the "LglRstrctns" element
     */
    void setLglRstrctns(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Restriction2Choice lglRstrctns);
    
    /**
     * Appends and returns a new empty "LglRstrctns" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Restriction2Choice addNewLglRstrctns();
    
    /**
     * Unsets the "LglRstrctns" element
     */
    void unsetLglRstrctns();
    
    /**
     * Gets the "SctiesRTGS" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesRTGS2Choice getSctiesRTGS();
    
    /**
     * True if has "SctiesRTGS" element
     */
    boolean isSetSctiesRTGS();
    
    /**
     * Sets the "SctiesRTGS" element
     */
    void setSctiesRTGS(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesRTGS2Choice sctiesRTGS);
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesRTGS2Choice addNewSctiesRTGS();
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    void unsetSctiesRTGS();
    
    /**
     * Gets the "SttlgCpcty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlingCapacity2Choice getSttlgCpcty();
    
    /**
     * True if has "SttlgCpcty" element
     */
    boolean isSetSttlgCpcty();
    
    /**
     * Sets the "SttlgCpcty" element
     */
    void setSttlgCpcty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlingCapacity2Choice sttlgCpcty);
    
    /**
     * Appends and returns a new empty "SttlgCpcty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlingCapacity2Choice addNewSttlgCpcty();
    
    /**
     * Unsets the "SttlgCpcty" element
     */
    void unsetSttlgCpcty();
    
    /**
     * Gets the "SttlmSysMtd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementSystemMethod2Choice getSttlmSysMtd();
    
    /**
     * True if has "SttlmSysMtd" element
     */
    boolean isSetSttlmSysMtd();
    
    /**
     * Sets the "SttlmSysMtd" element
     */
    void setSttlmSysMtd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementSystemMethod2Choice sttlmSysMtd);
    
    /**
     * Appends and returns a new empty "SttlmSysMtd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementSystemMethod2Choice addNewSttlmSysMtd();
    
    /**
     * Unsets the "SttlmSysMtd" element
     */
    void unsetSttlmSysMtd();
    
    /**
     * Gets the "TaxCpcty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.TaxCapacityParty2Choice getTaxCpcty();
    
    /**
     * True if has "TaxCpcty" element
     */
    boolean isSetTaxCpcty();
    
    /**
     * Sets the "TaxCpcty" element
     */
    void setTaxCpcty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.TaxCapacityParty2Choice taxCpcty);
    
    /**
     * Appends and returns a new empty "TaxCpcty" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.TaxCapacityParty2Choice addNewTaxCpcty();
    
    /**
     * Unsets the "TaxCpcty" element
     */
    void unsetTaxCpcty();
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 getStmpDtyTaxBsis();
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    boolean isSetStmpDtyTaxBsis();
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    void setStmpDtyTaxBsis(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 stmpDtyTaxBsis);
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 addNewStmpDtyTaxBsis();
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    void unsetStmpDtyTaxBsis();
    
    /**
     * Gets the "Trckg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Tracking2Choice getTrckg();
    
    /**
     * True if has "Trckg" element
     */
    boolean isSetTrckg();
    
    /**
     * Sets the "Trckg" element
     */
    void setTrckg(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Tracking2Choice trckg);
    
    /**
     * Appends and returns a new empty "Trckg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Tracking2Choice addNewTrckg();
    
    /**
     * Unsets the "Trckg" element
     */
    void unsetTrckg();
    
    /**
     * Gets the "AutomtcBrrwg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AutomaticBorrowing4Choice getAutomtcBrrwg();
    
    /**
     * True if has "AutomtcBrrwg" element
     */
    boolean isSetAutomtcBrrwg();
    
    /**
     * Sets the "AutomtcBrrwg" element
     */
    void setAutomtcBrrwg(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AutomaticBorrowing4Choice automtcBrrwg);
    
    /**
     * Appends and returns a new empty "AutomtcBrrwg" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AutomaticBorrowing4Choice addNewAutomtcBrrwg();
    
    /**
     * Unsets the "AutomtcBrrwg" element
     */
    void unsetAutomtcBrrwg();
    
    /**
     * Gets the "LttrOfGrnt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.LetterOfGuarantee2Choice getLttrOfGrnt();
    
    /**
     * True if has "LttrOfGrnt" element
     */
    boolean isSetLttrOfGrnt();
    
    /**
     * Sets the "LttrOfGrnt" element
     */
    void setLttrOfGrnt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.LetterOfGuarantee2Choice lttrOfGrnt);
    
    /**
     * Appends and returns a new empty "LttrOfGrnt" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.LetterOfGuarantee2Choice addNewLttrOfGrnt();
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetRtrLeg();
    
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
    void xsetRtrLeg(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator rtrLeg);
    
    /**
     * Unsets the "RtrLeg" element
     */
    void unsetRtrLeg();
    
    /**
     * Gets the "ModCxlAllwd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ModificationCancellationAllowed2Choice getModCxlAllwd();
    
    /**
     * True if has "ModCxlAllwd" element
     */
    boolean isSetModCxlAllwd();
    
    /**
     * Sets the "ModCxlAllwd" element
     */
    void setModCxlAllwd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ModificationCancellationAllowed2Choice modCxlAllwd);
    
    /**
     * Appends and returns a new empty "ModCxlAllwd" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.ModificationCancellationAllowed2Choice addNewModCxlAllwd();
    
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
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetElgblForColl();
    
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
    void xsetElgblForColl(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator elgblForColl);
    
    /**
     * Unsets the "ElgblForColl" element
     */
    void unsetElgblForColl();
    
    /**
     * Gets the "SctiesSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 getSctiesSubBalTp();
    
    /**
     * True if has "SctiesSubBalTp" element
     */
    boolean isSetSctiesSubBalTp();
    
    /**
     * Sets the "SctiesSubBalTp" element
     */
    void setSctiesSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 sctiesSubBalTp);
    
    /**
     * Appends and returns a new empty "SctiesSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 addNewSctiesSubBalTp();
    
    /**
     * Unsets the "SctiesSubBalTp" element
     */
    void unsetSctiesSubBalTp();
    
    /**
     * Gets the "CshSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 getCshSubBalTp();
    
    /**
     * True if has "CshSubBalTp" element
     */
    boolean isSetCshSubBalTp();
    
    /**
     * Sets the "CshSubBalTp" element
     */
    void setCshSubBalTp(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 cshSubBalTp);
    
    /**
     * Appends and returns a new empty "CshSubBalTp" element
     */
    tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.GenericIdentification25 addNewCshSubBalTp();
    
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
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
