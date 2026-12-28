/*
 * XML Type:  RejectionOrRepairStatus20Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML RejectionOrRepairStatus20Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class RejectionOrRepairStatus20ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice
{
    private static final long serialVersionUID = 1L;
    
    public RejectionOrRepairStatus20ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOSPCFDRSN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "NoSpcfdRsn");
    private static final javax.xml.namespace.QName RSN$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Rsn");
    
    
    /**
     * Gets the "NoSpcfdRsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode.Enum getNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NoSpcfdRsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode xgetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode)get_store().find_element_user(NOSPCFDRSN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NoSpcfdRsn" element
     */
    public boolean isSetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOSPCFDRSN$0) != 0;
        }
    }
    
    /**
     * Sets the "NoSpcfdRsn" element
     */
    public void setNoSpcfdRsn(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode.Enum noSpcfdRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOSPCFDRSN$0);
            }
            target.setEnumValue(noSpcfdRsn);
        }
    }
    
    /**
     * Sets (as xml) the "NoSpcfdRsn" element
     */
    public void xsetNoSpcfdRsn(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode noSpcfdRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.NoReasonCode)get_store().add_element_user(NOSPCFDRSN$0);
            }
            target.set(noSpcfdRsn);
        }
    }
    
    /**
     * Unsets the "NoSpcfdRsn" element
     */
    public void unsetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOSPCFDRSN$0, 0);
        }
    }
    
    /**
     * Gets array of all "Rsn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16[] getRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RSN$2, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16[] result = new tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 getRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16)get_store().find_element_user(RSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Rsn" element
     */
    public int sizeOfRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSN$2);
        }
    }
    
    /**
     * Sets array of all "Rsn" element
     */
    public void setRsnArray(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16[] rsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(rsnArray, RSN$2);
        }
    }
    
    /**
     * Sets ith "Rsn" element
     */
    public void setRsnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16)get_store().find_element_user(RSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(rsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 insertNewRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16)get_store().insert_element_user(RSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16)get_store().add_element_user(RSN$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Rsn" element
     */
    public void removeRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSN$2, i);
        }
    }
}
