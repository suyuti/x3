/*
 * XML Type:  SecuritiesTransactionCancellationRequestStatusAdviceV03
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecuritiesTransactionCancellationRequestStatusAdviceV03(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class SecuritiesTransactionCancellationRequestStatusAdviceV03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.SecuritiesTransactionCancellationRequestStatusAdviceV03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesTransactionCancellationRequestStatusAdviceV03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CXLREQREF$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "CxlReqRef");
    private static final javax.xml.namespace.QName TXID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "TxId");
    private static final javax.xml.namespace.QName PRCGSTS$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PrcgSts");
    private static final javax.xml.namespace.QName TXDTLS$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "TxDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "SplmtryData");
    
    
    /**
     * Gets the "CxlReqRef" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 getCxlReqRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Identification1)get_store().find_element_user(CXLREQREF$0, 0);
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
    public void setCxlReqRef(x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 cxlReqRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Identification1)get_store().find_element_user(CXLREQREF$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Identification1)get_store().add_element_user(CXLREQREF$0);
            }
            target.set(cxlReqRef);
        }
    }
    
    /**
     * Appends and returns a new empty "CxlReqRef" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 addNewCxlReqRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Identification1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Identification1)get_store().add_element_user(CXLREQREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "TxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 getTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17)get_store().find_element_user(TXID$2, 0);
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
    public void setTxId(x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 txId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17)get_store().find_element_user(TXID$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17)get_store().add_element_user(TXID$2);
            }
            target.set(txId);
        }
    }
    
    /**
     * Appends and returns a new empty "TxId" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 addNewTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionIdentifications17)get_store().add_element_user(TXID$2);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice getPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice)get_store().find_element_user(PRCGSTS$4, 0);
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
    public void setPrcgSts(x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice prcgSts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice)get_store().find_element_user(PRCGSTS$4, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice)get_store().add_element_user(PRCGSTS$4);
            }
            target.set(prcgSts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgSts" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice addNewPrcgSts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice)get_store().add_element_user(PRCGSTS$4);
            return target;
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30)get_store().find_element_user(TXDTLS$6, 0);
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
    public void setTxDtls(x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30)get_store().find_element_user(TXDTLS$6, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30)get_store().add_element_user(TXDTLS$6);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.TransactionDetails30)get_store().add_element_user(TXDTLS$6);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$8, targetList);
            x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1[] result = new x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$8, i);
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
    public void setSplmtryDataArray(x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1[] splmtryDataArray)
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
    public void setSplmtryDataArray(int i, x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$8, i);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$8, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$8);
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
