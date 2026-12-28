/*
 * XML Type:  HoldIndicator5
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.HoldIndicator5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML HoldIndicator5(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class HoldIndicator5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.HoldIndicator5
{
    private static final long serialVersionUID = 1L;
    
    public HoldIndicator5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Ind");
    private static final javax.xml.namespace.QName RSN$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Rsn");
    
    
    /**
     * Gets the "Ind" element
     */
    public boolean getInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ind" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator xgetInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Ind" element
     */
    public void setInd(boolean ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IND$0);
            }
            target.setBooleanValue(ind);
        }
    }
    
    /**
     * Sets (as xml) the "Ind" element
     */
    public void xsetInd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.YesNoIndicator)get_store().add_element_user(IND$0);
            }
            target.set(ind);
        }
    }
    
    /**
     * Gets array of all "Rsn" elements
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4[] getRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RSN$2, targetList);
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4[] result = new tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 getRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4)get_store().find_element_user(RSN$2, i);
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
    public void setRsnArray(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4[] rsnArray)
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
    public void setRsnArray(int i, tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4)get_store().find_element_user(RSN$2, i);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 insertNewRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4)get_store().insert_element_user(RSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4)get_store().add_element_user(RSN$2);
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
