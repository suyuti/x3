/*
 * XML Type:  SettlementDetails1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SettlementDetails1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SettlementDetails1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementDetails1
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDetails1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HLDIND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "HldInd");
    private static final javax.xml.namespace.QName PRTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Prty");
    private static final javax.xml.namespace.QName SCTIESTXTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SctiesTxTp");
    private static final javax.xml.namespace.QName STTLMTXCOND$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmTxCond");
    private static final javax.xml.namespace.QName PRTLSTTLMIND$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrtlSttlmInd");
    private static final javax.xml.namespace.QName BNFCLOWNRSH$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "BnfclOwnrsh");
    private static final javax.xml.namespace.QName BLCKTRAD$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "BlckTrad");
    private static final javax.xml.namespace.QName CCPELGBLTY$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CCPElgblty");
    private static final javax.xml.namespace.QName DLVRYRTRRSN$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DlvryRtrRsn");
    private static final javax.xml.namespace.QName CSHCLRSYS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CshClrSys");
    private static final javax.xml.namespace.QName XPSRTP$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "XpsrTp");
    private static final javax.xml.namespace.QName FXSTGINSTR$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "FxStgInstr");
    private static final javax.xml.namespace.QName MKTCLNTSD$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "MktClntSd");
    private static final javax.xml.namespace.QName NETGELGBLTY$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NetgElgblty");
    private static final javax.xml.namespace.QName REGN$28 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Regn");
    private static final javax.xml.namespace.QName RPTP$30 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RpTp");
    private static final javax.xml.namespace.QName LGLRSTRCTNS$32 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LglRstrctns");
    private static final javax.xml.namespace.QName SCTIESRTGS$34 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SctiesRTGS");
    private static final javax.xml.namespace.QName STTLGCPCTY$36 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlgCpcty");
    private static final javax.xml.namespace.QName STTLMSYSMTD$38 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SttlmSysMtd");
    private static final javax.xml.namespace.QName TAXCPCTY$40 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TaxCpcty");
    private static final javax.xml.namespace.QName STMPDTYTAXBSIS$42 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "StmpDtyTaxBsis");
    private static final javax.xml.namespace.QName TRCKG$44 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Trckg");
    private static final javax.xml.namespace.QName AUTOMTCBRRWG$46 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AutomtcBrrwg");
    private static final javax.xml.namespace.QName LTTROFGRNT$48 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "LttrOfGrnt");
    private static final javax.xml.namespace.QName RTRLEG$50 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RtrLeg");
    private static final javax.xml.namespace.QName MODCXLALLWD$52 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ModCxlAllwd");
    private static final javax.xml.namespace.QName ELGBLFORCOLL$54 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ElgblForColl");
    
    
    /**
     * Gets the "HldInd" element
     */
    public boolean getHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "HldInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(HLDIND$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "HldInd" element
     */
    public boolean isSetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HLDIND$0) != 0;
        }
    }
    
    /**
     * Sets the "HldInd" element
     */
    public void setHldInd(boolean hldInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HLDIND$0);
            }
            target.setBooleanValue(hldInd);
        }
    }
    
    /**
     * Sets (as xml) the "HldInd" element
     */
    public void xsetHldInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator hldInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(HLDIND$0);
            }
            target.set(hldInd);
        }
    }
    
    /**
     * Unsets the "HldInd" element
     */
    public void unsetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HLDIND$0, 0);
        }
    }
    
    /**
     * Gets the "Prty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice getPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice)get_store().find_element_user(PRTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prty" element
     */
    public boolean isSetPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prty" element
     */
    public void setPrty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice prty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice)get_store().find_element_user(PRTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice)get_store().add_element_user(PRTY$2);
            }
            target.set(prty);
        }
    }
    
    /**
     * Appends and returns a new empty "Prty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice addNewPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriorityNumeric1Choice)get_store().add_element_user(PRTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Prty" element
     */
    public void unsetPrty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTY$2, 0);
        }
    }
    
    /**
     * Gets the "SctiesTxTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice getSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice)get_store().find_element_user(SCTIESTXTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxTp" element
     */
    public void setSctiesTxTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice sctiesTxTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice)get_store().find_element_user(SCTIESTXTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice)get_store().add_element_user(SCTIESTXTP$4);
            }
            target.set(sctiesTxTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice addNewSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesTransactionType1Choice)get_store().add_element_user(SCTIESTXTP$4);
            return target;
        }
    }
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[] getSttlmTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STTLMTXCOND$6, targetList);
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[] result = new tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice getSttlmTxCondArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice)get_store().find_element_user(STTLMTXCOND$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SttlmTxCond" element
     */
    public int sizeOfSttlmTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMTXCOND$6);
        }
    }
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice[] sttlmTxCondArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(sttlmTxCondArray, STTLMTXCOND$6);
        }
    }
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(int i, tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice sttlmTxCond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice)get_store().find_element_user(STTLMTXCOND$6, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(sttlmTxCond);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SttlmTxCond" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice insertNewSttlmTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice)get_store().insert_element_user(STTLMTXCOND$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice addNewSttlmTxCond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementTransactionCondition1Choice)get_store().add_element_user(STTLMTXCOND$6);
            return target;
        }
    }
    
    /**
     * Removes the ith "SttlmTxCond" element
     */
    public void removeSttlmTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMTXCOND$6, i);
        }
    }
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    public boolean getPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$8, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(PRTLSTTLMIND$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrtlSttlmInd" element
     */
    public boolean isSetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTLSTTLMIND$8) != 0;
        }
    }
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    public void setPrtlSttlmInd(boolean prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTLSTTLMIND$8);
            }
            target.setBooleanValue(prtlSttlmInd);
        }
    }
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    public void xsetPrtlSttlmInd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(PRTLSTTLMIND$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(PRTLSTTLMIND$8);
            }
            target.set(prtlSttlmInd);
        }
    }
    
    /**
     * Unsets the "PrtlSttlmInd" element
     */
    public void unsetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTLSTTLMIND$8, 0);
        }
    }
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice getBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice)get_store().find_element_user(BNFCLOWNRSH$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BnfclOwnrsh" element
     */
    public boolean isSetBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BNFCLOWNRSH$10) != 0;
        }
    }
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    public void setBnfclOwnrsh(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice bnfclOwnrsh)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice)get_store().find_element_user(BNFCLOWNRSH$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice)get_store().add_element_user(BNFCLOWNRSH$10);
            }
            target.set(bnfclOwnrsh);
        }
    }
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice addNewBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BeneficialOwnership1Choice)get_store().add_element_user(BNFCLOWNRSH$10);
            return target;
        }
    }
    
    /**
     * Unsets the "BnfclOwnrsh" element
     */
    public void unsetBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BNFCLOWNRSH$10, 0);
        }
    }
    
    /**
     * Gets the "BlckTrad" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice getBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice)get_store().find_element_user(BLCKTRAD$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BlckTrad" element
     */
    public boolean isSetBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLCKTRAD$12) != 0;
        }
    }
    
    /**
     * Sets the "BlckTrad" element
     */
    public void setBlckTrad(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice blckTrad)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice)get_store().find_element_user(BLCKTRAD$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice)get_store().add_element_user(BLCKTRAD$12);
            }
            target.set(blckTrad);
        }
    }
    
    /**
     * Appends and returns a new empty "BlckTrad" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice addNewBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BlockTrade1Choice)get_store().add_element_user(BLCKTRAD$12);
            return target;
        }
    }
    
    /**
     * Unsets the "BlckTrad" element
     */
    public void unsetBlckTrad()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLCKTRAD$12, 0);
        }
    }
    
    /**
     * Gets the "CCPElgblty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice getCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice)get_store().find_element_user(CCPELGBLTY$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CCPElgblty" element
     */
    public boolean isSetCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCPELGBLTY$14) != 0;
        }
    }
    
    /**
     * Sets the "CCPElgblty" element
     */
    public void setCCPElgblty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice ccpElgblty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice)get_store().find_element_user(CCPELGBLTY$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice)get_store().add_element_user(CCPELGBLTY$14);
            }
            target.set(ccpElgblty);
        }
    }
    
    /**
     * Appends and returns a new empty "CCPElgblty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice addNewCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CentralCounterPartyEligibility1Choice)get_store().add_element_user(CCPELGBLTY$14);
            return target;
        }
    }
    
    /**
     * Unsets the "CCPElgblty" element
     */
    public void unsetCCPElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCPELGBLTY$14, 0);
        }
    }
    
    /**
     * Gets the "DlvryRtrRsn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice getDlvryRtrRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice)get_store().find_element_user(DLVRYRTRRSN$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DlvryRtrRsn" element
     */
    public boolean isSetDlvryRtrRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DLVRYRTRRSN$16) != 0;
        }
    }
    
    /**
     * Sets the "DlvryRtrRsn" element
     */
    public void setDlvryRtrRsn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice dlvryRtrRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice)get_store().find_element_user(DLVRYRTRRSN$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice)get_store().add_element_user(DLVRYRTRRSN$16);
            }
            target.set(dlvryRtrRsn);
        }
    }
    
    /**
     * Appends and returns a new empty "DlvryRtrRsn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice addNewDlvryRtrRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DeliveryReturn1Choice)get_store().add_element_user(DLVRYRTRRSN$16);
            return target;
        }
    }
    
    /**
     * Unsets the "DlvryRtrRsn" element
     */
    public void unsetDlvryRtrRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DLVRYRTRRSN$16, 0);
        }
    }
    
    /**
     * Gets the "CshClrSys" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice getCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice)get_store().find_element_user(CSHCLRSYS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshClrSys" element
     */
    public boolean isSetCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHCLRSYS$18) != 0;
        }
    }
    
    /**
     * Sets the "CshClrSys" element
     */
    public void setCshClrSys(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice cshClrSys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice)get_store().find_element_user(CSHCLRSYS$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice)get_store().add_element_user(CSHCLRSYS$18);
            }
            target.set(cshClrSys);
        }
    }
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice addNewCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashSettlementSystem1Choice)get_store().add_element_user(CSHCLRSYS$18);
            return target;
        }
    }
    
    /**
     * Unsets the "CshClrSys" element
     */
    public void unsetCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHCLRSYS$18, 0);
        }
    }
    
    /**
     * Gets the "XpsrTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice getXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice)get_store().find_element_user(XPSRTP$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "XpsrTp" element
     */
    public boolean isSetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(XPSRTP$20) != 0;
        }
    }
    
    /**
     * Sets the "XpsrTp" element
     */
    public void setXpsrTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice xpsrTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice)get_store().find_element_user(XPSRTP$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice)get_store().add_element_user(XPSRTP$20);
            }
            target.set(xpsrTp);
        }
    }
    
    /**
     * Appends and returns a new empty "XpsrTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice addNewXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ExposureType1Choice)get_store().add_element_user(XPSRTP$20);
            return target;
        }
    }
    
    /**
     * Unsets the "XpsrTp" element
     */
    public void unsetXpsrTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(XPSRTP$20, 0);
        }
    }
    
    /**
     * Gets the "FxStgInstr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice getFxStgInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice)get_store().find_element_user(FXSTGINSTR$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FxStgInstr" element
     */
    public boolean isSetFxStgInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FXSTGINSTR$22) != 0;
        }
    }
    
    /**
     * Sets the "FxStgInstr" element
     */
    public void setFxStgInstr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice fxStgInstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice)get_store().find_element_user(FXSTGINSTR$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice)get_store().add_element_user(FXSTGINSTR$22);
            }
            target.set(fxStgInstr);
        }
    }
    
    /**
     * Appends and returns a new empty "FxStgInstr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice addNewFxStgInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.FXStandingInstruction1Choice)get_store().add_element_user(FXSTGINSTR$22);
            return target;
        }
    }
    
    /**
     * Unsets the "FxStgInstr" element
     */
    public void unsetFxStgInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FXSTGINSTR$22, 0);
        }
    }
    
    /**
     * Gets the "MktClntSd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice getMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice)get_store().find_element_user(MKTCLNTSD$24, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MktClntSd" element
     */
    public boolean isSetMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTCLNTSD$24) != 0;
        }
    }
    
    /**
     * Sets the "MktClntSd" element
     */
    public void setMktClntSd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice mktClntSd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice)get_store().find_element_user(MKTCLNTSD$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice)get_store().add_element_user(MKTCLNTSD$24);
            }
            target.set(mktClntSd);
        }
    }
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice addNewMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketClientSide1Choice)get_store().add_element_user(MKTCLNTSD$24);
            return target;
        }
    }
    
    /**
     * Unsets the "MktClntSd" element
     */
    public void unsetMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTCLNTSD$24, 0);
        }
    }
    
    /**
     * Gets the "NetgElgblty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice getNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice)get_store().find_element_user(NETGELGBLTY$26, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NetgElgblty" element
     */
    public boolean isSetNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NETGELGBLTY$26) != 0;
        }
    }
    
    /**
     * Sets the "NetgElgblty" element
     */
    public void setNetgElgblty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice netgElgblty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice)get_store().find_element_user(NETGELGBLTY$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice)get_store().add_element_user(NETGELGBLTY$26);
            }
            target.set(netgElgblty);
        }
    }
    
    /**
     * Appends and returns a new empty "NetgElgblty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice addNewNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NettingEligibility1Choice)get_store().add_element_user(NETGELGBLTY$26);
            return target;
        }
    }
    
    /**
     * Unsets the "NetgElgblty" element
     */
    public void unsetNetgElgblty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NETGELGBLTY$26, 0);
        }
    }
    
    /**
     * Gets the "Regn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice getRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice)get_store().find_element_user(REGN$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Regn" element
     */
    public boolean isSetRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGN$28) != 0;
        }
    }
    
    /**
     * Sets the "Regn" element
     */
    public void setRegn(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice regn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice)get_store().find_element_user(REGN$28, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice)get_store().add_element_user(REGN$28);
            }
            target.set(regn);
        }
    }
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice addNewRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Registration1Choice)get_store().add_element_user(REGN$28);
            return target;
        }
    }
    
    /**
     * Unsets the "Regn" element
     */
    public void unsetRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGN$28, 0);
        }
    }
    
    /**
     * Gets the "RpTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice getRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice)get_store().find_element_user(RPTP$30, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RpTp" element
     */
    public boolean isSetRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPTP$30) != 0;
        }
    }
    
    /**
     * Sets the "RpTp" element
     */
    public void setRpTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice rpTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice)get_store().find_element_user(RPTP$30, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice)get_store().add_element_user(RPTP$30);
            }
            target.set(rpTp);
        }
    }
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice addNewRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.RepurchaseType1Choice)get_store().add_element_user(RPTP$30);
            return target;
        }
    }
    
    /**
     * Unsets the "RpTp" element
     */
    public void unsetRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPTP$30, 0);
        }
    }
    
    /**
     * Gets the "LglRstrctns" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice getLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice)get_store().find_element_user(LGLRSTRCTNS$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LglRstrctns" element
     */
    public boolean isSetLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LGLRSTRCTNS$32) != 0;
        }
    }
    
    /**
     * Sets the "LglRstrctns" element
     */
    public void setLglRstrctns(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice lglRstrctns)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice)get_store().find_element_user(LGLRSTRCTNS$32, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice)get_store().add_element_user(LGLRSTRCTNS$32);
            }
            target.set(lglRstrctns);
        }
    }
    
    /**
     * Appends and returns a new empty "LglRstrctns" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice addNewLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Restriction1Choice)get_store().add_element_user(LGLRSTRCTNS$32);
            return target;
        }
    }
    
    /**
     * Unsets the "LglRstrctns" element
     */
    public void unsetLglRstrctns()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LGLRSTRCTNS$32, 0);
        }
    }
    
    /**
     * Gets the "SctiesRTGS" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice getSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice)get_store().find_element_user(SCTIESRTGS$34, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SctiesRTGS" element
     */
    public boolean isSetSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCTIESRTGS$34) != 0;
        }
    }
    
    /**
     * Sets the "SctiesRTGS" element
     */
    public void setSctiesRTGS(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice sctiesRTGS)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice)get_store().find_element_user(SCTIESRTGS$34, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice)get_store().add_element_user(SCTIESRTGS$34);
            }
            target.set(sctiesRTGS);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice addNewSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesRTGS1Choice)get_store().add_element_user(SCTIESRTGS$34);
            return target;
        }
    }
    
    /**
     * Unsets the "SctiesRTGS" element
     */
    public void unsetSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCTIESRTGS$34, 0);
        }
    }
    
    /**
     * Gets the "SttlgCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice getSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice)get_store().find_element_user(STTLGCPCTY$36, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlgCpcty" element
     */
    public boolean isSetSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLGCPCTY$36) != 0;
        }
    }
    
    /**
     * Sets the "SttlgCpcty" element
     */
    public void setSttlgCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice sttlgCpcty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice)get_store().find_element_user(STTLGCPCTY$36, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice)get_store().add_element_user(STTLGCPCTY$36);
            }
            target.set(sttlgCpcty);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlgCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice addNewSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlingCapacity1Choice)get_store().add_element_user(STTLGCPCTY$36);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlgCpcty" element
     */
    public void unsetSttlgCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLGCPCTY$36, 0);
        }
    }
    
    /**
     * Gets the "SttlmSysMtd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice getSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice)get_store().find_element_user(STTLMSYSMTD$38, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmSysMtd" element
     */
    public boolean isSetSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMSYSMTD$38) != 0;
        }
    }
    
    /**
     * Sets the "SttlmSysMtd" element
     */
    public void setSttlmSysMtd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice sttlmSysMtd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice)get_store().find_element_user(STTLMSYSMTD$38, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice)get_store().add_element_user(STTLMSYSMTD$38);
            }
            target.set(sttlmSysMtd);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmSysMtd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice addNewSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SettlementSystemMethod1Choice)get_store().add_element_user(STTLMSYSMTD$38);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmSysMtd" element
     */
    public void unsetSttlmSysMtd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMSYSMTD$38, 0);
        }
    }
    
    /**
     * Gets the "TaxCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice getTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice)get_store().find_element_user(TAXCPCTY$40, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TaxCpcty" element
     */
    public boolean isSetTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXCPCTY$40) != 0;
        }
    }
    
    /**
     * Sets the "TaxCpcty" element
     */
    public void setTaxCpcty(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice taxCpcty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice)get_store().find_element_user(TAXCPCTY$40, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice)get_store().add_element_user(TAXCPCTY$40);
            }
            target.set(taxCpcty);
        }
    }
    
    /**
     * Appends and returns a new empty "TaxCpcty" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice addNewTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.TaxCapacityParty1Choice)get_store().add_element_user(TAXCPCTY$40);
            return target;
        }
    }
    
    /**
     * Unsets the "TaxCpcty" element
     */
    public void unsetTaxCpcty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXCPCTY$40, 0);
        }
    }
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 getStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(STMPDTYTAXBSIS$42, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StmpDtyTaxBsis" element
     */
    public boolean isSetStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STMPDTYTAXBSIS$42) != 0;
        }
    }
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    public void setStmpDtyTaxBsis(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 stmpDtyTaxBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(STMPDTYTAXBSIS$42, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(STMPDTYTAXBSIS$42);
            }
            target.set(stmpDtyTaxBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 addNewStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(STMPDTYTAXBSIS$42);
            return target;
        }
    }
    
    /**
     * Unsets the "StmpDtyTaxBsis" element
     */
    public void unsetStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STMPDTYTAXBSIS$42, 0);
        }
    }
    
    /**
     * Gets the "Trckg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice getTrckg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice)get_store().find_element_user(TRCKG$44, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Trckg" element
     */
    public boolean isSetTrckg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRCKG$44) != 0;
        }
    }
    
    /**
     * Sets the "Trckg" element
     */
    public void setTrckg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice trckg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice)get_store().find_element_user(TRCKG$44, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice)get_store().add_element_user(TRCKG$44);
            }
            target.set(trckg);
        }
    }
    
    /**
     * Appends and returns a new empty "Trckg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice addNewTrckg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Tracking1Choice)get_store().add_element_user(TRCKG$44);
            return target;
        }
    }
    
    /**
     * Unsets the "Trckg" element
     */
    public void unsetTrckg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRCKG$44, 0);
        }
    }
    
    /**
     * Gets the "AutomtcBrrwg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice getAutomtcBrrwg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice)get_store().find_element_user(AUTOMTCBRRWG$46, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AutomtcBrrwg" element
     */
    public boolean isSetAutomtcBrrwg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOMTCBRRWG$46) != 0;
        }
    }
    
    /**
     * Sets the "AutomtcBrrwg" element
     */
    public void setAutomtcBrrwg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice automtcBrrwg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice)get_store().find_element_user(AUTOMTCBRRWG$46, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice)get_store().add_element_user(AUTOMTCBRRWG$46);
            }
            target.set(automtcBrrwg);
        }
    }
    
    /**
     * Appends and returns a new empty "AutomtcBrrwg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice addNewAutomtcBrrwg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AutomaticBorrowing1Choice)get_store().add_element_user(AUTOMTCBRRWG$46);
            return target;
        }
    }
    
    /**
     * Unsets the "AutomtcBrrwg" element
     */
    public void unsetAutomtcBrrwg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOMTCBRRWG$46, 0);
        }
    }
    
    /**
     * Gets the "LttrOfGrnt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice getLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice)get_store().find_element_user(LTTROFGRNT$48, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LttrOfGrnt" element
     */
    public boolean isSetLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LTTROFGRNT$48) != 0;
        }
    }
    
    /**
     * Sets the "LttrOfGrnt" element
     */
    public void setLttrOfGrnt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice lttrOfGrnt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice)get_store().find_element_user(LTTROFGRNT$48, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice)get_store().add_element_user(LTTROFGRNT$48);
            }
            target.set(lttrOfGrnt);
        }
    }
    
    /**
     * Appends and returns a new empty "LttrOfGrnt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice addNewLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.LetterOfGuarantee1Choice)get_store().add_element_user(LTTROFGRNT$48);
            return target;
        }
    }
    
    /**
     * Unsets the "LttrOfGrnt" element
     */
    public void unsetLttrOfGrnt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LTTROFGRNT$48, 0);
        }
    }
    
    /**
     * Gets the "RtrLeg" element
     */
    public boolean getRtrLeg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RTRLEG$50, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "RtrLeg" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetRtrLeg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(RTRLEG$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "RtrLeg" element
     */
    public boolean isSetRtrLeg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RTRLEG$50) != 0;
        }
    }
    
    /**
     * Sets the "RtrLeg" element
     */
    public void setRtrLeg(boolean rtrLeg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RTRLEG$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RTRLEG$50);
            }
            target.setBooleanValue(rtrLeg);
        }
    }
    
    /**
     * Sets (as xml) the "RtrLeg" element
     */
    public void xsetRtrLeg(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator rtrLeg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(RTRLEG$50, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(RTRLEG$50);
            }
            target.set(rtrLeg);
        }
    }
    
    /**
     * Unsets the "RtrLeg" element
     */
    public void unsetRtrLeg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RTRLEG$50, 0);
        }
    }
    
    /**
     * Gets the "ModCxlAllwd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice getModCxlAllwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice)get_store().find_element_user(MODCXLALLWD$52, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ModCxlAllwd" element
     */
    public boolean isSetModCxlAllwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODCXLALLWD$52) != 0;
        }
    }
    
    /**
     * Sets the "ModCxlAllwd" element
     */
    public void setModCxlAllwd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice modCxlAllwd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice)get_store().find_element_user(MODCXLALLWD$52, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice)get_store().add_element_user(MODCXLALLWD$52);
            }
            target.set(modCxlAllwd);
        }
    }
    
    /**
     * Appends and returns a new empty "ModCxlAllwd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice addNewModCxlAllwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ModificationCancellationAllowed1Choice)get_store().add_element_user(MODCXLALLWD$52);
            return target;
        }
    }
    
    /**
     * Unsets the "ModCxlAllwd" element
     */
    public void unsetModCxlAllwd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODCXLALLWD$52, 0);
        }
    }
    
    /**
     * Gets the "ElgblForColl" element
     */
    public boolean getElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLL$54, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ElgblForColl" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLL$54, 0);
            return target;
        }
    }
    
    /**
     * True if has "ElgblForColl" element
     */
    public boolean isSetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ELGBLFORCOLL$54) != 0;
        }
    }
    
    /**
     * Sets the "ElgblForColl" element
     */
    public void setElgblForColl(boolean elgblForColl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ELGBLFORCOLL$54, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ELGBLFORCOLL$54);
            }
            target.setBooleanValue(elgblForColl);
        }
    }
    
    /**
     * Sets (as xml) the "ElgblForColl" element
     */
    public void xsetElgblForColl(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator elgblForColl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(ELGBLFORCOLL$54, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(ELGBLFORCOLL$54);
            }
            target.set(elgblForColl);
        }
    }
    
    /**
     * Unsets the "ElgblForColl" element
     */
    public void unsetElgblForColl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ELGBLFORCOLL$54, 0);
        }
    }
}
