/*
 * XML Type:  MatchingStatus18Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML MatchingStatus18Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class MatchingStatus18ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.MatchingStatus18Choice
{
    private static final long serialVersionUID = 1L;
    
    public MatchingStatus18ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MTCHD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Mtchd");
    private static final javax.xml.namespace.QName UMTCHD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Umtchd");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Prtry");
    
    
    /**
     * Gets the "Mtchd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(MTCHD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Mtchd" element
     */
    public boolean isSetMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MTCHD$0) != 0;
        }
    }
    
    /**
     * Sets the "Mtchd" element
     */
    public void setMtchd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 mtchd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(MTCHD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(MTCHD$0);
            }
            target.set(mtchd);
        }
    }
    
    /**
     * Appends and returns a new empty "Mtchd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(MTCHD$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Mtchd" element
     */
    public void unsetMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MTCHD$0, 0);
        }
    }
    
    /**
     * Gets the "Umtchd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice getUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice)get_store().find_element_user(UMTCHD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Umtchd" element
     */
    public boolean isSetUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UMTCHD$2) != 0;
        }
    }
    
    /**
     * Sets the "Umtchd" element
     */
    public void setUmtchd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice umtchd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice)get_store().find_element_user(UMTCHD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice)get_store().add_element_user(UMTCHD$2);
            }
            target.set(umtchd);
        }
    }
    
    /**
     * Appends and returns a new empty "Umtchd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice addNewUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.UnmatchedStatus10Choice)get_store().add_element_user(UMTCHD$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Umtchd" element
     */
    public void unsetUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UMTCHD$2, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$4) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$4);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$4, 0);
        }
    }
}
