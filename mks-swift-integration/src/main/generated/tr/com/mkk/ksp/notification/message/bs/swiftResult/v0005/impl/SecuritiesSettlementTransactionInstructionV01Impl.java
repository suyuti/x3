/*
 * XML Type:  SecuritiesSettlementTransactionInstructionV01
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SecuritiesSettlementTransactionInstructionV01(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionInstructionV01Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionInstructionV01Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Id");
    private static final javax.xml.namespace.QName STTLMTPANDADDTLPARAMS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmTpAndAddtlParams");
    private static final javax.xml.namespace.QName NBCOUNTS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NbCounts");
    private static final javax.xml.namespace.QName LNKGS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Lnkgs");
    private static final javax.xml.namespace.QName TRADDTLS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TradDtls");
    private static final javax.xml.namespace.QName FININSTRMID$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FinInstrmId");
    private static final javax.xml.namespace.QName FININSTRMATTRBTS$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FinInstrmAttrbts");
    private static final javax.xml.namespace.QName QTYANDACCTDTLS$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "QtyAndAcctDtls");
    private static final javax.xml.namespace.QName STTLMPARAMS$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmParams");
    private static final javax.xml.namespace.QName STGSTTLMINSTRDTLS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "StgSttlmInstrDtls");
    private static final javax.xml.namespace.QName DLVRGSTTLMPTIES$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DlvrgSttlmPties");
    private static final javax.xml.namespace.QName RCVGSTTLMPTIES$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RcvgSttlmPties");
    private static final javax.xml.namespace.QName CSHPTIES$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CshPties");
    private static final javax.xml.namespace.QName STTLMAMT$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmAmt");
    private static final javax.xml.namespace.QName OTHRAMTS$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrAmts");
    private static final javax.xml.namespace.QName OTHRBIZPTIES$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrBizPties");
    private static final javax.xml.namespace.QName MSGORGTR$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MsgOrgtr");
    private static final javax.xml.namespace.QName MSGRCPT$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MsgRcpt");
    private static final javax.xml.namespace.QName ADDTLPHYSORREGNDTLS$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AddtlPhysOrRegnDtls");
    private static final javax.xml.namespace.QName XTNSN$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Xtnsn");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TransactionAndDocumentIdentification1)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 getSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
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
    public void setSttlmTpAndAddtlParams(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 sttlmTpAndAddtlParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1)get_store().find_element_user(STTLMTPANDADDTLPARAMS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            }
            target.set(sttlmTpAndAddtlParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmTpAndAddtlParams" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 addNewSttlmTpAndAddtlParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTypeAndAdditionalParameters1)get_store().add_element_user(STTLMTPANDADDTLPARAMS$2);
            return target;
        }
    }
    
    /**
     * Gets the "NbCounts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice getNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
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
    public void setNbCounts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice nbCounts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice)get_store().find_element_user(NBCOUNTS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
            }
            target.set(nbCounts);
        }
    }
    
    /**
     * Appends and returns a new empty "NbCounts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice addNewNbCounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NumberCount1Choice)get_store().add_element_user(NBCOUNTS$4);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[] getLnkgsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LNKGS$6, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Lnkgs" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 getLnkgsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1)get_store().find_element_user(LNKGS$6, i);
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
    public void setLnkgsArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1[] lnkgsArray)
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
    public void setLnkgsArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 lnkgs)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1)get_store().find_element_user(LNKGS$6, i);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 insertNewLnkgs(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1)get_store().insert_element_user(LNKGS$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Lnkgs" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 addNewLnkgs()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Linkages1)get_store().add_element_user(LNKGS$6);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 getTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1)get_store().find_element_user(TRADDTLS$8, 0);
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
    public void setTradDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 tradDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1)get_store().find_element_user(TRADDTLS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1)get_store().add_element_user(TRADDTLS$8);
            }
            target.set(tradDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TradDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 addNewTradDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTradeDetails1)get_store().add_element_user(TRADDTLS$8);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 getFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().find_element_user(FININSTRMID$10, 0);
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
    public void setFinInstrmId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 finInstrmId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().find_element_user(FININSTRMID$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().add_element_user(FININSTRMID$10);
            }
            target.set(finInstrmId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 addNewFinInstrmId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11)get_store().add_element_user(FININSTRMID$10);
            return target;
        }
    }
    
    /**
     * Gets the "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 getFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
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
    public void setFinInstrmAttrbts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 finInstrmAttrbts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8)get_store().find_element_user(FININSTRMATTRBTS$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8)get_store().add_element_user(FININSTRMATTRBTS$12);
            }
            target.set(finInstrmAttrbts);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstrmAttrbts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 addNewFinInstrmAttrbts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FinancialInstrumentAttributes8)get_store().add_element_user(FININSTRMATTRBTS$12);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 getQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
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
    public void setQtyAndAcctDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 qtyAndAcctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1)get_store().find_element_user(QTYANDACCTDTLS$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1)get_store().add_element_user(QTYANDACCTDTLS$14);
            }
            target.set(qtyAndAcctDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAcctDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 addNewQtyAndAcctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.QuantityAndAccount1)get_store().add_element_user(QTYANDACCTDTLS$14);
            return target;
        }
    }
    
    /**
     * Gets the "SttlmParams" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 getSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1)get_store().find_element_user(STTLMPARAMS$16, 0);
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
    public void setSttlmParams(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 sttlmParams)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1)get_store().find_element_user(STTLMPARAMS$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1)get_store().add_element_user(STTLMPARAMS$16);
            }
            target.set(sttlmParams);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmParams" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 addNewSttlmParams()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1)get_store().add_element_user(STTLMPARAMS$16);
            return target;
        }
    }
    
    /**
     * Gets the "StgSttlmInstrDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 getStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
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
    public void setStgSttlmInstrDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 stgSttlmInstrDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1)get_store().find_element_user(STGSTTLMINSTRDTLS$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
            }
            target.set(stgSttlmInstrDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "StgSttlmInstrDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 addNewStgSttlmInstrDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.StandingSettlementInstruction1)get_store().add_element_user(STGSTTLMINSTRDTLS$18);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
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
    public void setDlvrgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 dlvrgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(DLVRGSTTLMPTIES$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(DLVRGSTTLMPTIES$20);
            }
            target.set(dlvrgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvrgSttlmPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewDlvrgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(DLVRGSTTLMPTIES$20);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 getRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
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
    public void setRcvgSttlmPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 rcvgSttlmPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().find_element_user(RCVGSTTLMPTIES$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(RCVGSTTLMPTIES$22);
            }
            target.set(rcvgSttlmPties);
        }
    }
    
    /**
     * Appends and returns a new empty "RcvgSttlmPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 addNewRcvgSttlmPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementParties5)get_store().add_element_user(RCVGSTTLMPTIES$22);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 getCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3)get_store().find_element_user(CSHPTIES$24, 0);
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
    public void setCshPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 cshPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3)get_store().find_element_user(CSHPTIES$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3)get_store().add_element_user(CSHPTIES$24);
            }
            target.set(cshPties);
        }
    }
    
    /**
     * Appends and returns a new empty "CshPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 addNewCshPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashParties3)get_store().add_element_user(CSHPTIES$24);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 getSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2)get_store().find_element_user(STTLMAMT$26, 0);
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
    public void setSttlmAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 sttlmAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2)get_store().find_element_user(STTLMAMT$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2)get_store().add_element_user(STTLMAMT$26);
            }
            target.set(sttlmAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmAmt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 addNewSttlmAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AmountAndDirection2)get_store().add_element_user(STTLMAMT$26);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 getOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3)get_store().find_element_user(OTHRAMTS$28, 0);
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
    public void setOthrAmts(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 othrAmts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3)get_store().find_element_user(OTHRAMTS$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3)get_store().add_element_user(OTHRAMTS$28);
            }
            target.set(othrAmts);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrAmts" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 addNewOthrAmts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherAmounts3)get_store().add_element_user(OTHRAMTS$28);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 getOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2)get_store().find_element_user(OTHRBIZPTIES$30, 0);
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
    public void setOthrBizPties(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 othrBizPties)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2)get_store().find_element_user(OTHRBIZPTIES$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2)get_store().add_element_user(OTHRBIZPTIES$30);
            }
            target.set(othrBizPties);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrBizPties" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 addNewOthrBizPties()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.OtherParties2)get_store().add_element_user(OTHRBIZPTIES$30);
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
     * Gets the "MsgOrgtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(MSGORGTR$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgOrgtr" element
     */
    public boolean isSetMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGORGTR$32) != 0;
        }
    }
    
    /**
     * Sets the "MsgOrgtr" element
     */
    public void setMsgOrgtr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice msgOrgtr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(MSGORGTR$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(MSGORGTR$32);
            }
            target.set(msgOrgtr);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgOrgtr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(MSGORGTR$32);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgOrgtr" element
     */
    public void unsetMsgOrgtr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGORGTR$32, 0);
        }
    }
    
    /**
     * Gets the "MsgRcpt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(MSGRCPT$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgRcpt" element
     */
    public boolean isSetMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGRCPT$34) != 0;
        }
    }
    
    /**
     * Sets the "MsgRcpt" element
     */
    public void setMsgRcpt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice msgRcpt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(MSGRCPT$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(MSGRCPT$34);
            }
            target.set(msgRcpt);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgRcpt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(MSGRCPT$34);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgRcpt" element
     */
    public void unsetMsgRcpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGRCPT$34, 0);
        }
    }
    
    /**
     * Gets the "AddtlPhysOrRegnDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 getAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$36, 0);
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
            return get_store().count_elements(ADDTLPHYSORREGNDTLS$36) != 0;
        }
    }
    
    /**
     * Sets the "AddtlPhysOrRegnDtls" element
     */
    public void setAddtlPhysOrRegnDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 addtlPhysOrRegnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1)get_store().find_element_user(ADDTLPHYSORREGNDTLS$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$36);
            }
            target.set(addtlPhysOrRegnDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlPhysOrRegnDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 addNewAddtlPhysOrRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RegistrationParameters1)get_store().add_element_user(ADDTLPHYSORREGNDTLS$36);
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
            get_store().remove_element(ADDTLPHYSORREGNDTLS$36, 0);
        }
    }
    
    /**
     * Gets array of all "Xtnsn" elements
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[] getXtnsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(XTNSN$38, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Xtnsn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 getXtnsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2)get_store().find_element_user(XTNSN$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Xtnsn" element
     */
    public int sizeOfXtnsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XTNSN$38);
        }
    }
    
    /**
     * Sets array of all "Xtnsn" element
     */
    public void setXtnsnArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2[] xtnsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(xtnsnArray, XTNSN$38);
        }
    }
    
    /**
     * Sets ith "Xtnsn" element
     */
    public void setXtnsnArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 xtnsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2)get_store().find_element_user(XTNSN$38, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(xtnsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Xtnsn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 insertNewXtnsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2)get_store().insert_element_user(XTNSN$38, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Xtnsn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 addNewXtnsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Extension2)get_store().add_element_user(XTNSN$38);
            return target;
        }
    }
    
    /**
     * Removes the ith "Xtnsn" element
     */
    public void removeXtnsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XTNSN$38, i);
        }
    }
}
