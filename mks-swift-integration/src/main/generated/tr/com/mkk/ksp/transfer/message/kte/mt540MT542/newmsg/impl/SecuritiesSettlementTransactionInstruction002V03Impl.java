/*
 * XML Type:  SecuritiesSettlementTransactionInstruction002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML SecuritiesSettlementTransactionInstruction002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionInstruction002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionInstruction002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TxId");
    private static final javax.xml.namespace.QName STTLMTPANDADDTLPARAMS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SttlmTpAndAddtlParams");
    private static final javax.xml.namespace.QName NBCOUNTS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "NbCounts");
    private static final javax.xml.namespace.QName LNKGS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Lnkgs");
    private static final javax.xml.namespace.QName TRADDTLS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TradDtls");
    private static final javax.xml.namespace.QName FININSTRMID$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName QTYANDACCTDTLS$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "QtyAndAcctDtls");
    private static final javax.xml.namespace.QName STTLMPARAMS$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SttlmParams");
    private static final javax.xml.namespace.QName STGSTTLMINSTRDTLS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "StgSttlmInstrDtls");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName CSHPTIES$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CshPties");
    private static final javax.xml.namespace.QName STTLMAMT$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SttlmAmt");
    private static final javax.xml.namespace.QName OTHRAMTS$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "OthrAmts");
    private static final javax.xml.namespace.QName OTHRBIZPTIES$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "OthrBizPties");
    private static final javax.xml.namespace.QName ADDTLPHYSORREGNDTLS$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AddtlPhysOrRegnDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SplmtryData");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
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
    public void xsetTxId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 getSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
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
    public void setSttlmTpAndAddtlParams(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 sttlmTpAndAddtlParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            }
            target.set(sttlmTpAndAddtlParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 addNewSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementTypeAndAdditionalParameters4)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            return target;
        }
    }
    
    /**
     * Gets the "NbCounts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice getNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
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
    public void setNbCounts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice nbCounts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
            }
            target.set(nbCounts);
        }
    }
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice addNewNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[] getLnkgsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LNKGS$6, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Lnkgs" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 getLnkgsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24)get_store().find_element_user(LNKGS$6, i);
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
    public void setLnkgsArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24[] lnkgsArray)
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
    public void setLnkgsArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 lnkgs)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24)get_store().find_element_user(LNKGS$6, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 insertNewLnkgs(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24)get_store().insert_element_user(LNKGS$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 addNewLnkgs()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Linkages24)get_store().add_element_user(LNKGS$6);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 getTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15)get_store().find_element_user(TRADDTLS$8, 0);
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
    public void setTradDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 tradDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15)get_store().find_element_user(TRADDTLS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15)get_store().add_element_user(TRADDTLS$8);
            }
            target.set(tradDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 addNewTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesTradeDetails15)get_store().add_element_user(TRADDTLS$8);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$10, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$10);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$10);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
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
    public void setFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41)get_store().add_element_user(FININSTRMATTRBTS$12);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentAttributes41)get_store().add_element_user(FININSTRMATTRBTS$12);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 getQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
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
    public void setQtyAndAcctDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 qtyAndAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34)get_store().add_element_user(QTYANDACCTDTLS$14);
            }
            target.set(qtyAndAcctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 addNewQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.QuantityAndAccount34)get_store().add_element_user(QTYANDACCTDTLS$14);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52)get_store().find_element_user(STTLMPARAMS$16, 0);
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
    public void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52)get_store().find_element_user(STTLMPARAMS$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52)get_store().add_element_user(STTLMPARAMS$16);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementDetails52)get_store().add_element_user(STTLMPARAMS$16);
            return target;
        }
    }
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 getStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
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
    public void setStgSttlmInstrDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 stgSttlmInstrDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
            }
            target.set(stgSttlmInstrDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 addNewStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.StandingSettlementInstruction7)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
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
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().add_element_user(DLVRGSTTLMPTIES$20);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().add_element_user(DLVRGSTTLMPTIES$20);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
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
    public void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().add_element_user(RCVGSTTLMPTIES$22);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SettlementParties18)get_store().add_element_user(RCVGSTTLMPTIES$22);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 getCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14)get_store().find_element_user(CSHPTIES$24, 0);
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
    public void setCshPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 cshPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14)get_store().find_element_user(CSHPTIES$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14)get_store().add_element_user(CSHPTIES$24);
            }
            target.set(cshPties);
        }
    }
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 addNewCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashParties14)get_store().add_element_user(CSHPTIES$24);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16)get_store().find_element_user(STTLMAMT$26, 0);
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
    public void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16)get_store().find_element_user(STTLMAMT$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16)get_store().add_element_user(STTLMAMT$26);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AmountAndDirection16)get_store().add_element_user(STTLMAMT$26);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 getOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20)get_store().find_element_user(OTHRAMTS$28, 0);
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
    public void setOthrAmts(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 othrAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20)get_store().find_element_user(OTHRAMTS$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20)get_store().add_element_user(OTHRAMTS$28);
            }
            target.set(othrAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 addNewOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherAmounts20)get_store().add_element_user(OTHRAMTS$28);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 getOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24)get_store().find_element_user(OTHRBIZPTIES$30, 0);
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
    public void setOthrBizPties(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 othrBizPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24)get_store().find_element_user(OTHRBIZPTIES$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24)get_store().add_element_user(OTHRBIZPTIES$30);
            }
            target.set(othrBizPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 addNewOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.OtherParties24)get_store().add_element_user(OTHRBIZPTIES$30);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 getAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2)get_store().find_element_user(ADDTLPHYSORREGNDTLS$32, 0);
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
    public void setAddtlPhysOrRegnDtls(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 addtlPhysOrRegnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2)get_store().find_element_user(ADDTLPHYSORREGNDTLS$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2)get_store().add_element_user(ADDTLPHYSORREGNDTLS$32);
            }
            target.set(addtlPhysOrRegnDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 addNewAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationParameters2)get_store().add_element_user(ADDTLPHYSORREGNDTLS$32);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$34, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$34, i);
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
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1[] splmtryDataArray)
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
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$34, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$34, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$34);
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
