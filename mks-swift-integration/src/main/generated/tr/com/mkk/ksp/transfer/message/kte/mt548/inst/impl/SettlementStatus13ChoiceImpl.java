/*
 * XML Type:  SettlementStatus13Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML SettlementStatus13Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class SettlementStatus13ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SettlementStatus13Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementStatus13ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PDG$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Pdg");
    private static final javax.xml.namespace.QName FLNG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Flng");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Prtry");
    
    
    /**
     * Gets the "Pdg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice getPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice)get_store().find_element_user(PDG$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Pdg" element
     */
    public boolean isSetPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDG$0) != 0;
        }
    }
    
    /**
     * Sets the "Pdg" element
     */
    public void setPdg(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice pdg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice)get_store().find_element_user(PDG$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice)get_store().add_element_user(PDG$0);
            }
            target.set(pdg);
        }
    }
    
    /**
     * Appends and returns a new empty "Pdg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice addNewPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus31Choice)get_store().add_element_user(PDG$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Pdg" element
     */
    public void unsetPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDG$0, 0);
        }
    }
    
    /**
     * Gets the "Flng" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice getFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice)get_store().find_element_user(FLNG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Flng" element
     */
    public boolean isSetFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FLNG$2) != 0;
        }
    }
    
    /**
     * Sets the "Flng" element
     */
    public void setFlng(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice flng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice)get_store().find_element_user(FLNG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice)get_store().add_element_user(FLNG$2);
            }
            target.set(flng);
        }
    }
    
    /**
     * Appends and returns a new empty "Flng" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice addNewFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.FailingStatus8Choice)get_store().add_element_user(FLNG$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Flng" element
     */
    public void unsetFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FLNG$2, 0);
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
