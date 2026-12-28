/*
 * XML Type:  SecuritiesTransactionCancellationRequestStatusAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML SecuritiesTransactionCancellationRequestStatusAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class SecuritiesTransactionCancellationRequestStatusAdvice002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTransactionCancellationRequestStatusAdvice002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CXLREQREF$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "CxlReqRef");
    private static final javax.xml.namespace.QName TXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "TxId");
    private static final javax.xml.namespace.QName PRCGSTS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "PrcgSts");
    private static final javax.xml.namespace.QName TXDTLS$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "TxDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SplmtryData");
    
    
    /**
     * Gets the "CxlReqRef" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 getCxlReqRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4)get_store().find_element_user(CXLREQREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CxlReqRef" element
     */
    public void setCxlReqRef(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 cxlReqRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4)get_store().find_element_user(CXLREQREF$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4)get_store().add_element_user(CXLREQREF$0);
            }
            target.set(cxlReqRef);
        }
    }
    
    /**
     * Appends and returns a new empty "CxlReqRef" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 addNewCxlReqRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.Identification4)get_store().add_element_user(CXLREQREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "TxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23)get_store().find_element_user(TXID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TxId" element
     */
    public boolean isSetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TXID$2) != 0;
        }
    }
    
    /**
     * Sets the "TxId" element
     */
    public void setTxId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23)get_store().find_element_user(TXID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23)get_store().add_element_user(TXID$2);
            }
            target.set(txId);
        }
    }
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 addNewTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionIdentifications23)get_store().add_element_user(TXID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TxId" element
     */
    public void unsetTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TXID$2, 0);
        }
    }
    
    /**
     * Gets the "PrcgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice getPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice)get_store().find_element_user(PRCGSTS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PrcgSts" element
     */
    public void setPrcgSts(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice prcgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice)get_store().find_element_user(PRCGSTS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice)get_store().add_element_user(PRCGSTS$4);
            }
            target.set(prcgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice addNewPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice)get_store().add_element_user(PRCGSTS$4);
            return target;
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35)get_store().find_element_user(TXDTLS$6, 0);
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
            return get_store().count_elements(TXDTLS$6) != 0;
        }
    }
    
    /**
     * Sets the "TxDtls" element
     */
    public void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35)get_store().find_element_user(TXDTLS$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35)get_store().add_element_user(TXDTLS$6);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.TransactionDetails35)get_store().add_element_user(TXDTLS$6);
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
            get_store().remove_element(TXDTLS$6, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$8, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$8, i);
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
            return get_store().count_elements(SPLMTRYDATA$8);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$8);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$8, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$8);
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
            get_store().remove_element(SPLMTRYDATA$8, i);
        }
    }
}
