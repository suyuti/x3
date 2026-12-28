/*
 * XML Type:  SecuritiesSettlementTransactionAllegementNotification002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML SecuritiesSettlementTransactionAllegementNotification002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionAllegementNotification002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionAllegementNotification002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TxId");
    private static final javax.xml.namespace.QName STTLMTPANDADDTLPARAMS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SttlmTpAndAddtlParams");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName TRADDTLS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "TradDtls");
    private static final javax.xml.namespace.QName FININSTRMID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName QTYANDACCTDTLS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "QtyAndAcctDtls");
    private static final javax.xml.namespace.QName SCTIESFINCGDTLS$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SctiesFincgDtls");
    private static final javax.xml.namespace.QName STTLMPARAMS$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SttlmParams");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName CSHPTIES$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "CshPties");
    private static final javax.xml.namespace.QName STTLMAMT$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SttlmAmt");
    private static final javax.xml.namespace.QName OTHRAMTS$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "OthrAmts");
    private static final javax.xml.namespace.QName OTHRBIZPTIES$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "OthrBizPties");
    private static final javax.xml.namespace.QName SPLMTRYDATA$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SplmtryData");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text xgetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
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
    public void xsetTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 getSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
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
    public void setSttlmTpAndAddtlParams(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 sttlmTpAndAddtlParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            }
            target.set(sttlmTpAndAddtlParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 addNewSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTypeAndAdditionalParameters3)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            return target;
        }
    }
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 getMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MktInfrstrctrTxId" element
     */
    public boolean isSetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTINFRSTRCTRTXID$4) != 0;
        }
    }
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    public void setMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4)get_store().find_element_user(MKTINFRSTRCTRTXID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
            }
            target.set(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "MktInfrstrctrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 addNewMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Identification4)get_store().add_element_user(MKTINFRSTRCTRTXID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "MktInfrstrctrTxId" element
     */
    public void unsetMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTINFRSTRCTRTXID$4, 0);
        }
    }
    
    /**
     * Gets the "TradDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 getTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21)get_store().find_element_user(TRADDTLS$6, 0);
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
    public void setTradDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 tradDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21)get_store().find_element_user(TRADDTLS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21)get_store().add_element_user(TRADDTLS$6);
            }
            target.set(tradDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 addNewTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTradeDetails21)get_store().add_element_user(TRADDTLS$6);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$8, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15)get_store().find_element_user(FININSTRMID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$8);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecurityIdentification15)get_store().add_element_user(FININSTRMID$8);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41)get_store().find_element_user(FININSTRMATTRBTS$10, 0);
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
            return get_store().count_elements(FININSTRMATTRBTS$10) != 0;
        }
    }
    
    /**
     * Sets the "FinInstrmAttrbts" element
     */
    public void setFinInstrmAttrbts(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41)get_store().find_element_user(FININSTRMATTRBTS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41)get_store().add_element_user(FININSTRMATTRBTS$10);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.FinancialInstrumentAttributes41)get_store().add_element_user(FININSTRMATTRBTS$10);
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
            get_store().remove_element(FININSTRMATTRBTS$10, 0);
        }
    }
    
    /**
     * Gets the "QtyAndAcctDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 getQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36)get_store().find_element_user(QTYANDACCTDTLS$12, 0);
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
    public void setQtyAndAcctDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 qtyAndAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36)get_store().find_element_user(QTYANDACCTDTLS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36)get_store().add_element_user(QTYANDACCTDTLS$12);
            }
            target.set(qtyAndAcctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 addNewQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.QuantityAndAccount36)get_store().add_element_user(QTYANDACCTDTLS$12);
            return target;
        }
    }
    
    /**
     * Gets the "SctiesFincgDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 getSctiesFincgDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9)get_store().find_element_user(SCTIESFINCGDTLS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesFincgDtls" element
     */
    public boolean isSetSctiesFincgDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESFINCGDTLS$14) != 0;
        }
    }
    
    /**
     * Sets the "SctiesFincgDtls" element
     */
    public void setSctiesFincgDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 sctiesFincgDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9)get_store().find_element_user(SCTIESFINCGDTLS$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9)get_store().add_element_user(SCTIESFINCGDTLS$14);
            }
            target.set(sctiesFincgDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesFincgDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 addNewSctiesFincgDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesFinancingTransactionDetails9)get_store().add_element_user(SCTIESFINCGDTLS$14);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesFincgDtls" element
     */
    public void unsetSctiesFincgDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESFINCGDTLS$14, 0);
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58)get_store().find_element_user(STTLMPARAMS$16, 0);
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
    public void setSttlmParams(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58)get_store().find_element_user(STTLMPARAMS$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58)get_store().add_element_user(STTLMPARAMS$16);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58)get_store().add_element_user(STTLMPARAMS$16);
            return target;
        }
    }
    
    /**
     * Gets the "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().find_element_user(DLVRGSTTLMPTIES$18, 0);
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
            return get_store().count_elements(DLVRGSTTLMPTIES$18) != 0;
        }
    }
    
    /**
     * Sets the "DlvrgSttlmPties" element
     */
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().find_element_user(DLVRGSTTLMPTIES$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().add_element_user(DLVRGSTTLMPTIES$18);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().add_element_user(DLVRGSTTLMPTIES$18);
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
            get_store().remove_element(DLVRGSTTLMPTIES$18, 0);
        }
    }
    
    /**
     * Gets the "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().find_element_user(RCVGSTTLMPTIES$20, 0);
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
            return get_store().count_elements(RCVGSTTLMPTIES$20) != 0;
        }
    }
    
    /**
     * Sets the "RcvgSttlmPties" element
     */
    public void setRcvgSttlmPties(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().find_element_user(RCVGSTTLMPTIES$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().add_element_user(RCVGSTTLMPTIES$20);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementParties18)get_store().add_element_user(RCVGSTTLMPTIES$20);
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
            get_store().remove_element(RCVGSTTLMPTIES$20, 0);
        }
    }
    
    /**
     * Gets the "CshPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 getCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15)get_store().find_element_user(CSHPTIES$22, 0);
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
            return get_store().count_elements(CSHPTIES$22) != 0;
        }
    }
    
    /**
     * Sets the "CshPties" element
     */
    public void setCshPties(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 cshPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15)get_store().find_element_user(CSHPTIES$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15)get_store().add_element_user(CSHPTIES$22);
            }
            target.set(cshPties);
        }
    }
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 addNewCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashParties15)get_store().add_element_user(CSHPTIES$22);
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
            get_store().remove_element(CSHPTIES$22, 0);
        }
    }
    
    /**
     * Gets the "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25)get_store().find_element_user(STTLMAMT$24, 0);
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
            return get_store().count_elements(STTLMAMT$24) != 0;
        }
    }
    
    /**
     * Sets the "SttlmAmt" element
     */
    public void setSttlmAmt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25)get_store().find_element_user(STTLMAMT$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25)get_store().add_element_user(STTLMAMT$24);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.AmountAndDirection25)get_store().add_element_user(STTLMAMT$24);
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
            get_store().remove_element(STTLMAMT$24, 0);
        }
    }
    
    /**
     * Gets the "OthrAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 getOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11)get_store().find_element_user(OTHRAMTS$26, 0);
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
            return get_store().count_elements(OTHRAMTS$26) != 0;
        }
    }
    
    /**
     * Sets the "OthrAmts" element
     */
    public void setOthrAmts(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 othrAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11)get_store().find_element_user(OTHRAMTS$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11)get_store().add_element_user(OTHRAMTS$26);
            }
            target.set(othrAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 addNewOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherAmounts11)get_store().add_element_user(OTHRAMTS$26);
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
            get_store().remove_element(OTHRAMTS$26, 0);
        }
    }
    
    /**
     * Gets the "OthrBizPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 getOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16)get_store().find_element_user(OTHRBIZPTIES$28, 0);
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
            return get_store().count_elements(OTHRBIZPTIES$28) != 0;
        }
    }
    
    /**
     * Sets the "OthrBizPties" element
     */
    public void setOthrBizPties(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 othrBizPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16)get_store().find_element_user(OTHRBIZPTIES$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16)get_store().add_element_user(OTHRBIZPTIES$28);
            }
            target.set(othrBizPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 addNewOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.OtherParties16)get_store().add_element_user(OTHRBIZPTIES$28);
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
            get_store().remove_element(OTHRBIZPTIES$28, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$30, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$30, i);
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
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1[] splmtryDataArray)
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
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$30, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$30, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$30);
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
