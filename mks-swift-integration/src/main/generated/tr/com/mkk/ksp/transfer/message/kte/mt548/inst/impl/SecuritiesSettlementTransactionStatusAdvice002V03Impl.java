/*
 * XML Type:  SecuritiesSettlementTransactionStatusAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML SecuritiesSettlementTransactionStatusAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionStatusAdvice002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionStatusAdvice002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "TxId");
    private static final javax.xml.namespace.QName PRCGSTS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PrcgSts");
    private static final javax.xml.namespace.QName IFRRDMTCHGSTS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "IfrrdMtchgSts");
    private static final javax.xml.namespace.QName MTCHGSTS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "MtchgSts");
    private static final javax.xml.namespace.QName STTLMSTS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SttlmSts");
    private static final javax.xml.namespace.QName TXDTLS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "TxDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SplmtryData");
    
    
    /**
     * Gets the "TxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TxId" element
     */
    public void setTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 addNewTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionIdentifications22)get_store().add_element_user(TXID$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrcgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice getPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice)get_store().find_element_user(PRCGSTS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrcgSts" element
     */
    public boolean isSetPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGSTS$2) != 0;
        }
    }
    
    /**
     * Sets the "PrcgSts" element
     */
    public void setPrcgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice prcgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice)get_store().find_element_user(PRCGSTS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice)get_store().add_element_user(PRCGSTS$2);
            }
            target.set(prcgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice addNewPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice)get_store().add_element_user(PRCGSTS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrcgSts" element
     */
    public void unsetPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGSTS$2, 0);
        }
    }
    
    /**
     * Gets the "IfrrdMtchgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice getIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().find_element_user(IFRRDMTCHGSTS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IfrrdMtchgSts" element
     */
    public boolean isSetIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IFRRDMTCHGSTS$4) != 0;
        }
    }
    
    /**
     * Sets the "IfrrdMtchgSts" element
     */
    public void setIfrrdMtchgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice ifrrdMtchgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().find_element_user(IFRRDMTCHGSTS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().add_element_user(IFRRDMTCHGSTS$4);
            }
            target.set(ifrrdMtchgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "IfrrdMtchgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice addNewIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().add_element_user(IFRRDMTCHGSTS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "IfrrdMtchgSts" element
     */
    public void unsetIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IFRRDMTCHGSTS$4, 0);
        }
    }
    
    /**
     * Gets the "MtchgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice getMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().find_element_user(MTCHGSTS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MtchgSts" element
     */
    public boolean isSetMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MTCHGSTS$6) != 0;
        }
    }
    
    /**
     * Sets the "MtchgSts" element
     */
    public void setMtchgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice mtchgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().find_element_user(MTCHGSTS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().add_element_user(MTCHGSTS$6);
            }
            target.set(mtchgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice addNewMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice)get_store().add_element_user(MTCHGSTS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "MtchgSts" element
     */
    public void unsetMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MTCHGSTS$6, 0);
        }
    }
    
    /**
     * Gets the "SttlmSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice getSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice)get_store().find_element_user(STTLMSTS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SttlmSts" element
     */
    public boolean isSetSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STTLMSTS$8) != 0;
        }
    }
    
    /**
     * Sets the "SttlmSts" element
     */
    public void setSttlmSts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice sttlmSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice)get_store().find_element_user(STTLMSTS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice)get_store().add_element_user(STTLMSTS$8);
            }
            target.set(sttlmSts);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice addNewSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice)get_store().add_element_user(STTLMSTS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "SttlmSts" element
     */
    public void unsetSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STTLMSTS$8, 0);
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47)get_store().find_element_user(TXDTLS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TxDtls" element
     */
    public boolean isSetTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXDTLS$10) != 0;
        }
    }
    
    /**
     * Sets the "TxDtls" element
     */
    public void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47)get_store().find_element_user(TXDTLS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47)get_store().add_element_user(TXDTLS$10);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.TransactionDetails47)get_store().add_element_user(TXDTLS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TxDtls" element
     */
    public void unsetTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXDTLS$10, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$12, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$12, i);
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
            return get_store().count_elements(SPLMTRYDATA$12);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$12);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$12, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$12);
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
            get_store().remove_element(SPLMTRYDATA$12, i);
        }
    }
}
