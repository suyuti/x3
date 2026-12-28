/*
 * XML Type:  SettlementDetails58
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML SettlementDetails58(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class SettlementDetails58Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementDetails58
{
    private static final long serialVersionUID = 1L;
    
    public SettlementDetails58Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HLDIND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "HldInd");
    private static final javax.xml.namespace.QName SCTIESTXTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SctiesTxTp");
    private static final javax.xml.namespace.QName STTLMTXCOND$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SttlmTxCond");
    private static final javax.xml.namespace.QName PRTLSTTLMIND$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "PrtlSttlmInd");
    private static final javax.xml.namespace.QName BNFCLOWNRSH$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "BnfclOwnrsh");
    private static final javax.xml.namespace.QName CSHCLRSYS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "CshClrSys");
    private static final javax.xml.namespace.QName MKTCLNTSD$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "MktClntSd");
    private static final javax.xml.namespace.QName REGN$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Regn");
    private static final javax.xml.namespace.QName RPTP$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "RpTp");
    private static final javax.xml.namespace.QName SCTIESRTGS$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SctiesRTGS");
    private static final javax.xml.namespace.QName STMPDTYTAXBSIS$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "StmpDtyTaxBsis");
    
    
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator xgetHldInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(HLDIND$0, 0);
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
    public void xsetHldInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator hldInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().find_element_user(HLDIND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.YesNoIndicator)get_store().add_element_user(HLDIND$0);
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
     * Gets the "SctiesTxTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice getSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice)get_store().find_element_user(SCTIESTXTP$2, 0);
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
    public void setSctiesTxTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice sctiesTxTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice)get_store().find_element_user(SCTIESTXTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice)get_store().add_element_user(SCTIESTXTP$2);
            }
            target.set(sctiesTxTp);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice addNewSctiesTxTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesTransactionType15Choice)get_store().add_element_user(SCTIESTXTP$2);
            return target;
        }
    }
    
    /**
     * Gets array of all "SttlmTxCond" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[] getSttlmTxCondArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(STTLMTXCOND$4, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SttlmTxCond" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice getSttlmTxCondArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice)get_store().find_element_user(STTLMTXCOND$4, i);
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
            return get_store().count_elements(STTLMTXCOND$4);
        }
    }
    
    /**
     * Sets array of all "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice[] sttlmTxCondArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(sttlmTxCondArray, STTLMTXCOND$4);
        }
    }
    
    /**
     * Sets ith "SttlmTxCond" element
     */
    public void setSttlmTxCondArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice sttlmTxCond)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice)get_store().find_element_user(STTLMTXCOND$4, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice insertNewSttlmTxCond(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice)get_store().insert_element_user(STTLMTXCOND$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SttlmTxCond" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice addNewSttlmTxCond()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition10Choice)get_store().add_element_user(STTLMTXCOND$4);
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
            get_store().remove_element(STTLMTXCOND$4, i);
        }
    }
    
    /**
     * Gets the "PrtlSttlmInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code.Enum getPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$6, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrtlSttlmInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code xgetPrtlSttlmInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code)get_store().find_element_user(PRTLSTTLMIND$6, 0);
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
            return get_store().count_elements(PRTLSTTLMIND$6) != 0;
        }
    }
    
    /**
     * Sets the "PrtlSttlmInd" element
     */
    public void setPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code.Enum prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTLSTTLMIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTLSTTLMIND$6);
            }
            target.setEnumValue(prtlSttlmInd);
        }
    }
    
    /**
     * Sets (as xml) the "PrtlSttlmInd" element
     */
    public void xsetPrtlSttlmInd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code prtlSttlmInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code)get_store().find_element_user(PRTLSTTLMIND$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SettlementTransactionCondition5Code)get_store().add_element_user(PRTLSTTLMIND$6);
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
            get_store().remove_element(PRTLSTTLMIND$6, 0);
        }
    }
    
    /**
     * Gets the "BnfclOwnrsh" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice getBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice)get_store().find_element_user(BNFCLOWNRSH$8, 0);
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
            return get_store().count_elements(BNFCLOWNRSH$8) != 0;
        }
    }
    
    /**
     * Sets the "BnfclOwnrsh" element
     */
    public void setBnfclOwnrsh(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice bnfclOwnrsh)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice)get_store().find_element_user(BNFCLOWNRSH$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice)get_store().add_element_user(BNFCLOWNRSH$8);
            }
            target.set(bnfclOwnrsh);
        }
    }
    
    /**
     * Appends and returns a new empty "BnfclOwnrsh" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice addNewBnfclOwnrsh()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.BeneficialOwnership2Choice)get_store().add_element_user(BNFCLOWNRSH$8);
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
            get_store().remove_element(BNFCLOWNRSH$8, 0);
        }
    }
    
    /**
     * Gets the "CshClrSys" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice getCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice)get_store().find_element_user(CSHCLRSYS$10, 0);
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
            return get_store().count_elements(CSHCLRSYS$10) != 0;
        }
    }
    
    /**
     * Sets the "CshClrSys" element
     */
    public void setCshClrSys(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice cshClrSys)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice)get_store().find_element_user(CSHCLRSYS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice)get_store().add_element_user(CSHCLRSYS$10);
            }
            target.set(cshClrSys);
        }
    }
    
    /**
     * Appends and returns a new empty "CshClrSys" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice addNewCshClrSys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.CashSettlementSystem2Choice)get_store().add_element_user(CSHCLRSYS$10);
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
            get_store().remove_element(CSHCLRSYS$10, 0);
        }
    }
    
    /**
     * Gets the "MktClntSd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice getMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice)get_store().find_element_user(MKTCLNTSD$12, 0);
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
            return get_store().count_elements(MKTCLNTSD$12) != 0;
        }
    }
    
    /**
     * Sets the "MktClntSd" element
     */
    public void setMktClntSd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice mktClntSd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice)get_store().find_element_user(MKTCLNTSD$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice)get_store().add_element_user(MKTCLNTSD$12);
            }
            target.set(mktClntSd);
        }
    }
    
    /**
     * Appends and returns a new empty "MktClntSd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice addNewMktClntSd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.MarketClientSide2Choice)get_store().add_element_user(MKTCLNTSD$12);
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
            get_store().remove_element(MKTCLNTSD$12, 0);
        }
    }
    
    /**
     * Gets the "Regn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice getRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice)get_store().find_element_user(REGN$14, 0);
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
            return get_store().count_elements(REGN$14) != 0;
        }
    }
    
    /**
     * Sets the "Regn" element
     */
    public void setRegn(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice regn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice)get_store().find_element_user(REGN$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice)get_store().add_element_user(REGN$14);
            }
            target.set(regn);
        }
    }
    
    /**
     * Appends and returns a new empty "Regn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice addNewRegn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Registration2Choice)get_store().add_element_user(REGN$14);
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
            get_store().remove_element(REGN$14, 0);
        }
    }
    
    /**
     * Gets the "RpTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice getRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice)get_store().find_element_user(RPTP$16, 0);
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
            return get_store().count_elements(RPTP$16) != 0;
        }
    }
    
    /**
     * Sets the "RpTp" element
     */
    public void setRpTp(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice rpTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice)get_store().find_element_user(RPTP$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice)get_store().add_element_user(RPTP$16);
            }
            target.set(rpTp);
        }
    }
    
    /**
     * Appends and returns a new empty "RpTp" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice addNewRpTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.RepurchaseType10Choice)get_store().add_element_user(RPTP$16);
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
            get_store().remove_element(RPTP$16, 0);
        }
    }
    
    /**
     * Gets the "SctiesRTGS" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice getSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice)get_store().find_element_user(SCTIESRTGS$18, 0);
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
            return get_store().count_elements(SCTIESRTGS$18) != 0;
        }
    }
    
    /**
     * Sets the "SctiesRTGS" element
     */
    public void setSctiesRTGS(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice sctiesRTGS)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice)get_store().find_element_user(SCTIESRTGS$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice)get_store().add_element_user(SCTIESRTGS$18);
            }
            target.set(sctiesRTGS);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesRTGS" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice addNewSctiesRTGS()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesRTGS2Choice)get_store().add_element_user(SCTIESRTGS$18);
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
            get_store().remove_element(SCTIESRTGS$18, 0);
        }
    }
    
    /**
     * Gets the "StmpDtyTaxBsis" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 getStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25)get_store().find_element_user(STMPDTYTAXBSIS$20, 0);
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
            return get_store().count_elements(STMPDTYTAXBSIS$20) != 0;
        }
    }
    
    /**
     * Sets the "StmpDtyTaxBsis" element
     */
    public void setStmpDtyTaxBsis(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 stmpDtyTaxBsis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25)get_store().find_element_user(STMPDTYTAXBSIS$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25)get_store().add_element_user(STMPDTYTAXBSIS$20);
            }
            target.set(stmpDtyTaxBsis);
        }
    }
    
    /**
     * Appends and returns a new empty "StmpDtyTaxBsis" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 addNewStmpDtyTaxBsis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.GenericIdentification25)get_store().add_element_user(STMPDTYTAXBSIS$20);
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
            get_store().remove_element(STMPDTYTAXBSIS$20, 0);
        }
    }
}
