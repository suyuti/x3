/*
 * XML Type:  SecuritiesSettlementAllegementRemovalAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.remo.impl;
/**
 * An XML SecuritiesSettlementAllegementRemovalAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO).
 *
 * This is a complex type.
 */
public class SecuritiesSettlementAllegementRemovalAdvice002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesSettlementAllegementRemovalAdvice002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTSVCRTXID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "AcctSvcrTxId");
    private static final javax.xml.namespace.QName MKTINFRSTRCTRTXID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "MktInfrstrctrTxId");
    private static final javax.xml.namespace.QName ACCTOWNR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "SfkpgAcct");
    private static final javax.xml.namespace.QName TXDTLS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "TxDtls");
    private static final javax.xml.namespace.QName SPLMTRYDATA$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "SplmtryData");
    
    
    /**
     * Gets the "AcctSvcrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 getAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AcctSvcrTxId" element
     */
    public void setAcctSvcrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 acctSvcrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7)get_store().find_element_user(ACCTSVCRTXID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7)get_store().add_element_user(ACCTSVCRTXID$0);
            }
            target.set(acctSvcrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctSvcrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 addNewAcctSvcrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SettlementTypeAndIdentification7)get_store().add_element_user(ACCTSVCRTXID$0);
            return target;
        }
    }
    
    /**
     * Gets the "MktInfrstrctrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 getMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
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
            return get_store().count_elements(MKTINFRSTRCTRTXID$2) != 0;
        }
    }
    
    /**
     * Sets the "MktInfrstrctrTxId" element
     */
    public void setMktInfrstrctrTxId(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 mktInfrstrctrTxId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4)get_store().find_element_user(MKTINFRSTRCTRTXID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4)get_store().add_element_user(MKTINFRSTRCTRTXID$2);
            }
            target.set(mktInfrstrctrTxId);
        }
    }
    
    /**
     * Appends and returns a new empty "MktInfrstrctrTxId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 addNewMktInfrstrctrTxId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.Identification4)get_store().add_element_user(MKTINFRSTRCTRTXID$2);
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
            get_store().remove_element(MKTINFRSTRCTRTXID$2, 0);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctOwnr" element
     */
    public boolean isSetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNR$4) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$4);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctOwnr" element
     */
    public void unsetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNR$4, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$6);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$6);
            return target;
        }
    }
    
    /**
     * Gets the "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 getTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44)get_store().find_element_user(TXDTLS$8, 0);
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
            return get_store().count_elements(TXDTLS$8) != 0;
        }
    }
    
    /**
     * Sets the "TxDtls" element
     */
    public void setTxDtls(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 txDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44)get_store().find_element_user(TXDTLS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44)get_store().add_element_user(TXDTLS$8);
            }
            target.set(txDtls);
        }
    }
    
    /**
     * Appends and returns a new empty "TxDtls" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 addNewTxDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.TransactionDetails44)get_store().add_element_user(TXDTLS$8);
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
            get_store().remove_element(TXDTLS$8, 0);
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$10, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$10, i);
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
            return get_store().count_elements(SPLMTRYDATA$10);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$10);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$10, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$10, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$10);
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
            get_store().remove_element(SPLMTRYDATA$10, i);
        }
    }
}
