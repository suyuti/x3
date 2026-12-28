/*
 * XML Type:  SecuritiesSettlementTransactionConfirmationV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecuritiesSettlementTransactionConfirmationV05(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionConfirmationV05Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionConfirmationV05Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXIDDTLS$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "TxIdDtls");
    private static final javax.xml.namespace.QName ADDTLPARAMS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AddtlParams");
    private static final javax.xml.namespace.QName TRADDTLS$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "TradDtls");
    private static final javax.xml.namespace.QName FININSTRMID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName QTYANDACCTDTLS$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "QtyAndAcctDtls");
    private static final javax.xml.namespace.QName STTLMPARAMS$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SttlmParams");
    private static final javax.xml.namespace.QName STGSTTLMINSTRDTLS$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "StgSttlmInstrDtls");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName CSHPTIES$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "CshPties");
    private static final javax.xml.namespace.QName STTLDAMT$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SttldAmt");
    private static final javax.xml.namespace.QName OTHRAMTS$24 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "OthrAmts");
    private static final javax.xml.namespace.QName OTHRBIZPTIES$26 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "OthrBizPties");
    private static final javax.xml.namespace.QName ADDTLPHYSORREGNDTLS$28 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AddtlPhysOrRegnDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$30 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "SplmtryData");
    
    
    /**
     * Gets the "TxIdDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 getTxIdDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15)get_store().find_element_user(TXIDDTLS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TxIdDtls" element
     */
    public void setTxIdDtls(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 txIdDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15)get_store().find_element_user(TXIDDTLS$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15)get_store().add_element_user(TXIDDTLS$0);
            }
            target.set(txIdDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxIdDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 addNewTxIdDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementTypeAndIdentification15)get_store().add_element_user(TXIDDTLS$0);
            return target;
        }
    }
    
    /**
     * Gets the "AddtlParams" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 getAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17)get_store().find_element_user(ADDTLPARAMS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AddtlParams" element
     */
    public boolean isSetAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLPARAMS$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlParams" element
     */
    public void setAddtlParams(x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 addtlParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17)get_store().find_element_user(ADDTLPARAMS$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17)get_store().add_element_user(ADDTLPARAMS$2);
            }
            target.set(addtlParams);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlParams" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 addNewAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AdditionalParameters17)get_store().add_element_user(ADDTLPARAMS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AddtlParams" element
     */
    public void unsetAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLPARAMS$2, 0);
        }
    }
    
    /**
     * Gets the "TradDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 getTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31)get_store().find_element_user(TRADDTLS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TradDtls" element
     */
    public void setTradDtls(x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 tradDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31)get_store().find_element_user(TRADDTLS$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31)get_store().add_element_user(TRADDTLS$4);
            }
            target.set(tradDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 addNewTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesTradeDetails31)get_store().add_element_user(TRADDTLS$4);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FinInstrmId" element
     */
    public void setFinInstrmId(x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$6);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$6);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FinInstrmAttrbts" element
     */
    public boolean isSetFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FININSTRMATTRBTS$8) != 0;
        }
    }
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    public void setFinInstrmAttrbts(x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$8);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "FinInstrmAttrbts" element
     */
    public void unsetFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FININSTRMATTRBTS$8, 0);
        }
    }
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 getQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28)get_store().find_element_user(QTYANDACCTDTLS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "QtyAndAcctDtls" element
     */
    public void setQtyAndAcctDtls(x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 qtyAndAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28)get_store().find_element_user(QTYANDACCTDTLS$10, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28)get_store().add_element_user(QTYANDACCTDTLS$10);
            }
            target.set(qtyAndAcctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 addNewQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.QuantityAndAccount28)get_store().add_element_user(QTYANDACCTDTLS$10);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70)get_store().find_element_user(STTLMPARAMS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmParams" element
     */
    public void setSttlmParams(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70)get_store().find_element_user(STTLMPARAMS$12, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70)get_store().add_element_user(STTLMPARAMS$12);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementDetails70)get_store().add_element_user(STTLMPARAMS$12);
            return target;
        }
    }
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 getStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().find_element_user(STGSTTLMINSTRDTLS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StgSttlmInstrDtls" element
     */
    public boolean isSetStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STGSTTLMINSTRDTLS$14) != 0;
        }
    }
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    public void setStgSttlmInstrDtls(x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 stgSttlmInstrDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().find_element_user(STGSTTLMINSTRDTLS$14, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().add_element_user(STGSTTLMINSTRDTLS$14);
            }
            target.set(stgSttlmInstrDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 addNewStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().add_element_user(STGSTTLMINSTRDTLS$14);
            return target;
        }
    }
    
    /**
     * Unsets the "StgSttlmInstrDtls" element
     */
    public void unsetStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STGSTTLMINSTRDTLS$14, 0);
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(DLVRGSTTLMPTIES$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DlvrgSttlmPties" element
     */
    public boolean isSetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DLVRGSTTLMPTIES$16) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(DLVRGSTTLMPTIES$16, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(DLVRGSTTLMPTIES$16);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(DLVRGSTTLMPTIES$16);
            return target;
        }
    }
    
    /**
     * Unsets the "DlvrgSttlmPties" element
     */
    public void unsetDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DLVRGSTTLMPTIES$16, 0);
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(RCVGSTTLMPTIES$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RcvgSttlmPties" element
     */
    public boolean isSetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RCVGSTTLMPTIES$18) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(RCVGSTTLMPTIES$18, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(RCVGSTTLMPTIES$18);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(RCVGSTTLMPTIES$18);
            return target;
        }
    }
    
    /**
     * Unsets the "RcvgSttlmPties" element
     */
    public void unsetRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RCVGSTTLMPTIES$18, 0);
        }
    }
    
    /**
     * Gets the "CshPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 getCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17)get_store().find_element_user(CSHPTIES$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshPties" element
     */
    public boolean isSetCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHPTIES$20) != 0;
        }
    }
    
    /**
     * Sets the "CshPties" element
     */
    public void setCshPties(x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 cshPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17)get_store().find_element_user(CSHPTIES$20, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17)get_store().add_element_user(CSHPTIES$20);
            }
            target.set(cshPties);
        }
    }
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 addNewCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.CashParties17)get_store().add_element_user(CSHPTIES$20);
            return target;
        }
    }
    
    /**
     * Unsets the "CshPties" element
     */
    public void unsetCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHPTIES$20, 0);
        }
    }
    
    /**
     * Gets the "SttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 getSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().find_element_user(STTLDAMT$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttldAmt" element
     */
    public boolean isSetSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLDAMT$22) != 0;
        }
    }
    
    /**
     * Sets the "SttldAmt" element
     */
    public void setSttldAmt(x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 sttldAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().find_element_user(STTLDAMT$22, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().add_element_user(STTLDAMT$22);
            }
            target.set(sttldAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttldAmt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 addNewSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().add_element_user(STTLDAMT$22);
            return target;
        }
    }
    
    /**
     * Unsets the "SttldAmt" element
     */
    public void unsetSttldAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLDAMT$22, 0);
        }
    }
    
    /**
     * Gets the "OthrAmts" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 getOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18)get_store().find_element_user(OTHRAMTS$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrAmts" element
     */
    public boolean isSetOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRAMTS$24) != 0;
        }
    }
    
    /**
     * Sets the "OthrAmts" element
     */
    public void setOthrAmts(x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 othrAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18)get_store().find_element_user(OTHRAMTS$24, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18)get_store().add_element_user(OTHRAMTS$24);
            }
            target.set(othrAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 addNewOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherAmounts18)get_store().add_element_user(OTHRAMTS$24);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrAmts" element
     */
    public void unsetOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRAMTS$24, 0);
        }
    }
    
    /**
     * Gets the "OthrBizPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 getOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19)get_store().find_element_user(OTHRBIZPTIES$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrBizPties" element
     */
    public boolean isSetOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRBIZPTIES$26) != 0;
        }
    }
    
    /**
     * Sets the "OthrBizPties" element
     */
    public void setOthrBizPties(x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 othrBizPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19)get_store().find_element_user(OTHRBIZPTIES$26, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19)get_store().add_element_user(OTHRBIZPTIES$26);
            }
            target.set(othrBizPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 addNewOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.OtherParties19)get_store().add_element_user(OTHRBIZPTIES$26);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrBizPties" element
     */
    public void unsetOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRBIZPTIES$26, 0);
        }
    }
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 getAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AddtlPhysOrRegnDtls" element
     */
    public boolean isSetAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLPHYSORREGNDTLS$28) != 0;
        }
    }
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    public void setAddtlPhysOrRegnDtls(x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 addtlPhysOrRegnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$28, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$28);
            }
            target.set(addtlPhysOrRegnDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 addNewAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$28);
            return target;
        }
    }
    
    /**
     * Unsets the "AddtlPhysOrRegnDtls" element
     */
    public void unsetAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLPHYSORREGNDTLS$28, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$30, targetList);
            x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[] result = new x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SplmtryData" element
     */
    public int sizeOfSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPLMTRYDATA$30);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$30);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$30, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(splmtryData);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SplmtryData" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$30, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$30);
            return target;
        }
    }
    
    /**
     * Removes the ith "SplmtryData" element
     */
    public void removeSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPLMTRYDATA$30, i);
        }
    }
}
