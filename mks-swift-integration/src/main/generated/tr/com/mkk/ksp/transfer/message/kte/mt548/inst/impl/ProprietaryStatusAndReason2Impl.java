/*
 * XML Type:  ProprietaryStatusAndReason2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML ProprietaryStatusAndReason2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class ProprietaryStatusAndReason2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2
{
    private static final long serialVersionUID = 1L;
    
    public ProprietaryStatusAndReason2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRTRYSTS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PrtrySts");
    private static final javax.xml.namespace.QName PRTRYRSN$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PrtryRsn");
    
    
    /**
     * Gets the "PrtrySts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 getPrtrySts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().find_element_user(PRTRYSTS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PrtrySts" element
     */
    public void setPrtrySts(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 prtrySts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().find_element_user(PRTRYSTS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().add_element_user(PRTRYSTS$0);
            }
            target.set(prtrySts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtrySts" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 addNewPrtrySts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().add_element_user(PRTRYSTS$0);
            return target;
        }
    }
    
    /**
     * Gets array of all "PrtryRsn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2[] getPrtryRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PRTRYRSN$2, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2[] result = new tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PrtryRsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getPrtryRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(PRTRYRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PrtryRsn" element
     */
    public int sizeOfPrtryRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYRSN$2);
        }
    }
    
    /**
     * Sets array of all "PrtryRsn" element
     */
    public void setPrtryRsnArray(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2[] prtryRsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(prtryRsnArray, PRTRYRSN$2);
        }
    }
    
    /**
     * Sets ith "PrtryRsn" element
     */
    public void setPrtryRsnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 prtryRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(PRTRYRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(prtryRsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PrtryRsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 insertNewPrtryRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().insert_element_user(PRTRYRSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PrtryRsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewPrtryRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(PRTRYRSN$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "PrtryRsn" element
     */
    public void removePrtryRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYRSN$2, i);
        }
    }
}
