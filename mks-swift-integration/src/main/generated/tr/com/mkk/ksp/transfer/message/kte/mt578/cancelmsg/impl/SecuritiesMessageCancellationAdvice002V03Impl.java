/*
 * XML Type:  SecuritiesMessageCancellationAdvice002V03
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.impl;
/**
 * An XML SecuritiesMessageCancellationAdvice002V03(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG).
 *
 * This is a complex type.
 */
public class SecuritiesMessageCancellationAdvice002V03Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03
{
    private static final long serialVersionUID = 1L;
    
    public SecuritiesMessageCancellationAdvice002V03Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REF$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "Ref");
    private static final javax.xml.namespace.QName ACCTOWNR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName SPLMTRYDATA$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SplmtryData");
    
    
    /**
     * Gets the "Ref" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice getRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice)get_store().find_element_user(REF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Ref" element
     */
    public void setRef(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice)get_store().find_element_user(REF$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice)get_store().add_element_user(REF$0);
            }
            target.set(ref);
        }
    }
    
    /**
     * Appends and returns a new empty "Ref" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice addNewRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.References29Choice)get_store().add_element_user(REF$0);
            return target;
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$2, 0);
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
            return get_store().count_elements(ACCTOWNR$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice)get_store().find_element_user(ACCTOWNR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$2);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.PartyIdentification51Choice)get_store().add_element_user(ACCTOWNR$2);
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
            get_store().remove_element(ACCTOWNR$2, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$4, 0);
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
    public void setSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17)get_store().find_element_user(SFKPGACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$4);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesAccount17)get_store().add_element_user(SFKPGACCT$4);
            return target;
        }
    }
    
    /**
     * Gets array of all "SplmtryData" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1[] getSplmtryDataArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SPLMTRYDATA$6, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1[] result = new tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 getSplmtryDataArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$6, i);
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
            return get_store().count_elements(SPLMTRYDATA$6);
        }
    }
    
    /**
     * Sets array of all "SplmtryData" element
     */
    public void setSplmtryDataArray(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1[] splmtryDataArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(splmtryDataArray, SPLMTRYDATA$6);
        }
    }
    
    /**
     * Sets ith "SplmtryData" element
     */
    public void setSplmtryDataArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 splmtryData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1)get_store().find_element_user(SPLMTRYDATA$6, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 insertNewSplmtryData(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1)get_store().insert_element_user(SPLMTRYDATA$6, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SplmtryData" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 addNewSplmtryData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SupplementaryData1)get_store().add_element_user(SPLMTRYDATA$6);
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
            get_store().remove_element(SPLMTRYDATA$6, i);
        }
    }
}
