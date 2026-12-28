/*
 * XML Type:  SecuritiesSettlementTransactionStatusAdviceV05
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecuritiesSettlementTransactionStatusAdviceV05(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementTransactionStatusAdviceV05Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionStatusAdviceV05
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementTransactionStatusAdviceV05Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TXID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TxId");
    private static final javax.xml.namespace.QName PRCGSTS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PrcgSts");
    private static final javax.xml.namespace.QName IFRRDMTCHGSTS$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "IfrrdMtchgSts");
    private static final javax.xml.namespace.QName MTCHGSTS$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "MtchgSts");
    private static final javax.xml.namespace.QName STTLMSTS$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SttlmSts");
    private static final javax.xml.namespace.QName TXDTLS$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "TxDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SplmtryData");
    
    
    /**
     * Gets the "TxId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16)get_store().find_element_user(TXID$0, 0);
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
    public void setTxId(x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16)get_store().find_element_user(TXID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16)get_store().add_element_user(TXID$0);
            }
            target.set(txId);
        }
    }
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 addNewTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionIdentifications16)get_store().add_element_user(TXID$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrcgSts" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice getPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice)get_store().find_element_user(PRCGSTS$2, 0);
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
    public void setPrcgSts(x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice prcgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice)get_store().find_element_user(PRCGSTS$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice)get_store().add_element_user(PRCGSTS$2);
            }
            target.set(prcgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice addNewPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice)get_store().add_element_user(PRCGSTS$2);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice getIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().find_element_user(IFRRDMTCHGSTS$4, 0);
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
    public void setIfrrdMtchgSts(x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice ifrrdMtchgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().find_element_user(IFRRDMTCHGSTS$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().add_element_user(IFRRDMTCHGSTS$4);
            }
            target.set(ifrrdMtchgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "IfrrdMtchgSts" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice addNewIfrrdMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().add_element_user(IFRRDMTCHGSTS$4);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice getMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().find_element_user(MTCHGSTS$6, 0);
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
    public void setMtchgSts(x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice mtchgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().find_element_user(MTCHGSTS$6, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().add_element_user(MTCHGSTS$6);
            }
            target.set(mtchgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "MtchgSts" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice addNewMtchgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice)get_store().add_element_user(MTCHGSTS$6);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice getSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice)get_store().find_element_user(STTLMSTS$8, 0);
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
    public void setSttlmSts(x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice sttlmSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice)get_store().find_element_user(STTLMSTS$8, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice)get_store().add_element_user(STTLMSTS$8);
            }
            target.set(sttlmSts);
        }
    }
    
    /**
     * Appends and returns a new empty "SttlmSts" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice addNewSttlmSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice)get_store().add_element_user(STTLMSTS$8);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61)get_store().find_element_user(TXDTLS$10, 0);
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
    public void setTxDtls(x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61)get_store().find_element_user(TXDTLS$10, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61)get_store().add_element_user(TXDTLS$10);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.TransactionDetails61)get_store().add_element_user(TXDTLS$10);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$12, targetList);
            x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[] result = new x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$12, i);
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
    public void setSplmtryDataArray(x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray)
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
    public void setSplmtryDataArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$12, i);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$12);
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
