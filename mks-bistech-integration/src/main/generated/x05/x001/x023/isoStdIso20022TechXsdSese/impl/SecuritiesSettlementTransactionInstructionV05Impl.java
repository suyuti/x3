/*
 * XML Type:  SecuritiesSettlementTransactionInstructionV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecuritiesSettlementTransactionInstructionV05(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionInstructionV05Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionInstructionV05Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TxId");
    private static final javax.xml.namespace.QName STTLMTPANDADDTLPARAMS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SttlmTpAndAddtlParams");
    private static final javax.xml.namespace.QName NBCOUNTS$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "NbCounts");
    private static final javax.xml.namespace.QName LNKGS$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Lnkgs");
    private static final javax.xml.namespace.QName TRADDTLS$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TradDtls");
    private static final javax.xml.namespace.QName FININSTRMID$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName QTYANDACCTDTLS$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "QtyAndAcctDtls");
    private static final javax.xml.namespace.QName STTLMPARAMS$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SttlmParams");
    private static final javax.xml.namespace.QName STGSTTLMINSTRDTLS$18 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "StgSttlmInstrDtls");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$20 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$22 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName CSHPTIES$24 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CshPties");
    private static final javax.xml.namespace.QName STTLMAMT$26 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SttlmAmt");
    private static final javax.xml.namespace.QName OTHRAMTS$28 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OthrAmts");
    private static final javax.xml.namespace.QName OTHRBIZPTIES$30 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "OthrBizPties");
    private static final javax.xml.namespace.QName ADDTLPHYSORREGNDTLS$32 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AddtlPhysOrRegnDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$34 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SplmtryData");
    
    
    /**
     * Gets the "TxId" element
     */
    public java.lang.String getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TxId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TXID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TxId" element
     */
    public void setTxId(java.lang.String txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TXID$0);
            }
            target.setStringValue(txId);
        }
    }
    
    /**
     * Sets (as xml) the "TxId" element
     */
    public void xsetTxId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 getSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SttlmTpAndAddtlParams" element
     */
    public void setSttlmTpAndAddtlParams(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 sttlmTpAndAddtlParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            }
            target.set(sttlmTpAndAddtlParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 addNewSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementTypeAndAdditionalParameters9)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            return target;
        }
    }
    
    /**
     * Gets the "NbCounts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice getNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NbCounts" element
     */
    public boolean isSetNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NBCOUNTS$4) != 0;
        }
    }
    
    /**
     * Sets the "NbCounts" element
     */
    public void setNbCounts(x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice nbCounts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
            }
            target.set(nbCounts);
        }
    }
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice addNewNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "NbCounts" element
     */
    public void unsetNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NBCOUNTS$4, 0);
        }
    }
    
    /**
     * Gets array of all "Lnkgs" elements
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[] getLnkgsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LNKGS$6, targetList);
            x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[] result = new x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Lnkgs" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 getLnkgsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17)get_store().find_element_user(LNKGS$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Lnkgs" element
     */
    public int sizeOfLnkgsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LNKGS$6);
        }
    }
    
    /**
     * Sets array of all "Lnkgs" element
     */
    public void setLnkgsArray(x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17[] lnkgsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(lnkgsArray, LNKGS$6);
        }
    }
    
    /**
     * Sets ith "Lnkgs" element
     */
    public void setLnkgsArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 lnkgs)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17)get_store().find_element_user(LNKGS$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(lnkgs);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Lnkgs" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 insertNewLnkgs(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17)get_store().insert_element_user(LNKGS$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 addNewLnkgs()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Linkages17)get_store().add_element_user(LNKGS$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "Lnkgs" element
     */
    public void removeLnkgs(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LNKGS$6, i);
        }
    }
    
    /**
     * Gets the "TradDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 getTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33)get_store().find_element_user(TRADDTLS$8, 0);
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
    public void setTradDtls(x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 tradDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33)get_store().find_element_user(TRADDTLS$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33)get_store().add_element_user(TRADDTLS$8);
            }
            target.set(tradDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 addNewTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesTradeDetails33)get_store().add_element_user(TRADDTLS$8);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$10, 0);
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
    public void setFinInstrmId(x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().find_element_user(FININSTRMID$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$10);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SecurityIdentification14)get_store().add_element_user(FININSTRMID$10);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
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
            return get_store().count_elements(FININSTRMATTRBTS$12) != 0;
        }
    }
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    public void setFinInstrmAttrbts(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$12);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentAttributes35)get_store().add_element_user(FININSTRMATTRBTS$12);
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
            get_store().remove_element(FININSTRMATTRBTS$12, 0);
        }
    }
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 getQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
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
    public void setQtyAndAcctDtls(x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 qtyAndAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25)get_store().add_element_user(QTYANDACCTDTLS$14);
            }
            target.set(qtyAndAcctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 addNewQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.QuantityAndAccount25)get_store().add_element_user(QTYANDACCTDTLS$14);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67)get_store().find_element_user(STTLMPARAMS$16, 0);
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
    public void setSttlmParams(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67)get_store().find_element_user(STTLMPARAMS$16, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67)get_store().add_element_user(STTLMPARAMS$16);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementDetails67)get_store().add_element_user(STTLMPARAMS$16);
            return target;
        }
    }
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 getStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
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
            return get_store().count_elements(STGSTTLMINSTRDTLS$18) != 0;
        }
    }
    
    /**
     * Sets the "StgSttlmInstrDtls" element
     */
    public void setStgSttlmInstrDtls(x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 stgSttlmInstrDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
            }
            target.set(stgSttlmInstrDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 addNewStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.StandingSettlementInstruction4)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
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
            get_store().remove_element(STGSTTLMINSTRDTLS$18, 0);
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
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
            return get_store().count_elements(DLVRGSTTLMPTIES$20) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(DLVRGSTTLMPTIES$20);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(DLVRGSTTLMPTIES$20);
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
            get_store().remove_element(DLVRGSTTLMPTIES$20, 0);
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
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
            return get_store().count_elements(RCVGSTTLMPTIES$22) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(RCVGSTTLMPTIES$22);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SettlementParties11)get_store().add_element_user(RCVGSTTLMPTIES$22);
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
            get_store().remove_element(RCVGSTTLMPTIES$22, 0);
        }
    }
    
    /**
     * Gets the "CshPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 getCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17)get_store().find_element_user(CSHPTIES$24, 0);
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
            return get_store().count_elements(CSHPTIES$24) != 0;
        }
    }
    
    /**
     * Sets the "CshPties" element
     */
    public void setCshPties(x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 cshPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17)get_store().find_element_user(CSHPTIES$24, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17)get_store().add_element_user(CSHPTIES$24);
            }
            target.set(cshPties);
        }
    }
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 addNewCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashParties17)get_store().add_element_user(CSHPTIES$24);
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
            get_store().remove_element(CSHPTIES$24, 0);
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().find_element_user(STTLMAMT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmAmt" element
     */
    public boolean isSetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMAMT$26) != 0;
        }
    }
    
    /**
     * Sets the "SttlmAmt" element
     */
    public void setSttlmAmt(x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().find_element_user(STTLMAMT$26, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().add_element_user(STTLMAMT$26);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AmountAndDirection36)get_store().add_element_user(STTLMAMT$26);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmAmt" element
     */
    public void unsetSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMAMT$26, 0);
        }
    }
    
    /**
     * Gets the "OthrAmts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 getOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14)get_store().find_element_user(OTHRAMTS$28, 0);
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
            return get_store().count_elements(OTHRAMTS$28) != 0;
        }
    }
    
    /**
     * Sets the "OthrAmts" element
     */
    public void setOthrAmts(x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 othrAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14)get_store().find_element_user(OTHRAMTS$28, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14)get_store().add_element_user(OTHRAMTS$28);
            }
            target.set(othrAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 addNewOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherAmounts14)get_store().add_element_user(OTHRAMTS$28);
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
            get_store().remove_element(OTHRAMTS$28, 0);
        }
    }
    
    /**
     * Gets the "OthrBizPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 getOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19)get_store().find_element_user(OTHRBIZPTIES$30, 0);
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
            return get_store().count_elements(OTHRBIZPTIES$30) != 0;
        }
    }
    
    /**
     * Sets the "OthrBizPties" element
     */
    public void setOthrBizPties(x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 othrBizPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19)get_store().find_element_user(OTHRBIZPTIES$30, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19)get_store().add_element_user(OTHRBIZPTIES$30);
            }
            target.set(othrBizPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 addNewOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.OtherParties19)get_store().add_element_user(OTHRBIZPTIES$30);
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
            get_store().remove_element(OTHRBIZPTIES$30, 0);
        }
    }
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 getAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$32, 0);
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
            return get_store().count_elements(ADDTLPHYSORREGNDTLS$32) != 0;
        }
    }
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    public void setAddtlPhysOrRegnDtls(x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 addtlPhysOrRegnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$32, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$32);
            }
            target.set(addtlPhysOrRegnDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 addNewAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$32);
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
            get_store().remove_element(ADDTLPHYSORREGNDTLS$32, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$34, targetList);
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[] result = new x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$34, i);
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
            return get_store().count_elements(SPLMTRYDATA$34);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$34);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$34, i);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$34, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$34);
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
            get_store().remove_element(SPLMTRYDATA$34, i);
        }
    }
}
