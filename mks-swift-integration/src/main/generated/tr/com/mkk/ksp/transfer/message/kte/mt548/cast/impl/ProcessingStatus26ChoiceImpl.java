/*
 * XML Type:  ProcessingStatus26Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML ProcessingStatus26Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class ProcessingStatus26ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProcessingStatus26Choice
{
    private static final long serialVersionUID = 1L;
    
    public ProcessingStatus26ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PDGCXL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "PdgCxl");
    private static final javax.xml.namespace.QName RJCTD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Rjctd");
    private static final javax.xml.namespace.QName RPR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Rpr");
    private static final javax.xml.namespace.QName ACKDACCPTD$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "AckdAccptd");
    private static final javax.xml.namespace.QName PRTRY$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Prtry");
    private static final javax.xml.namespace.QName DND$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Dnd");
    private static final javax.xml.namespace.QName CANC$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Canc");
    
    
    /**
     * Gets the "PdgCxl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice getPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice)get_store().find_element_user(PDGCXL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PdgCxl" element
     */
    public boolean isSetPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDGCXL$0) != 0;
        }
    }
    
    /**
     * Sets the "PdgCxl" element
     */
    public void setPdgCxl(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice pdgCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice)get_store().find_element_user(PDGCXL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice)get_store().add_element_user(PDGCXL$0);
            }
            target.set(pdgCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice addNewPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.PendingStatus22Choice)get_store().add_element_user(PDGCXL$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PdgCxl" element
     */
    public void unsetPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDGCXL$0, 0);
        }
    }
    
    /**
     * Gets the "Rjctd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice getRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice)get_store().find_element_user(RJCTD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Rjctd" element
     */
    public boolean isSetRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RJCTD$2) != 0;
        }
    }
    
    /**
     * Sets the "Rjctd" element
     */
    public void setRjctd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice rjctd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice)get_store().find_element_user(RJCTD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice)get_store().add_element_user(RJCTD$2);
            }
            target.set(rjctd);
        }
    }
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice addNewRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus24Choice)get_store().add_element_user(RJCTD$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Rjctd" element
     */
    public void unsetRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RJCTD$2, 0);
        }
    }
    
    /**
     * Gets the "Rpr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice getRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice)get_store().find_element_user(RPR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Rpr" element
     */
    public boolean isSetRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RPR$4) != 0;
        }
    }
    
    /**
     * Sets the "Rpr" element
     */
    public void setRpr(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice rpr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice)get_store().find_element_user(RPR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice)get_store().add_element_user(RPR$4);
            }
            target.set(rpr);
        }
    }
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice addNewRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairStatus20Choice)get_store().add_element_user(RPR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Rpr" element
     */
    public void unsetRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RPR$4, 0);
        }
    }
    
    /**
     * Gets the "AckdAccptd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice getAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice)get_store().find_element_user(ACKDACCPTD$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AckdAccptd" element
     */
    public boolean isSetAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACKDACCPTD$6) != 0;
        }
    }
    
    /**
     * Sets the "AckdAccptd" element
     */
    public void setAckdAccptd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice ackdAccptd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice)get_store().find_element_user(ACKDACCPTD$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice)get_store().add_element_user(ACKDACCPTD$6);
            }
            target.set(ackdAccptd);
        }
    }
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice addNewAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.AcknowledgedAcceptedStatus18Choice)get_store().add_element_user(ACKDACCPTD$6);
            return target;
        }
    }
    
    /**
     * Unsets the "AckdAccptd" element
     */
    public void unsetAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACKDACCPTD$6, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$8, 0);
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
            return get_store().count_elements(PRTRY$8) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$8);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$8);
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
            get_store().remove_element(PRTRY$8, 0);
        }
    }
    
    /**
     * Gets the "Dnd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice getDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice)get_store().find_element_user(DND$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dnd" element
     */
    public boolean isSetDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DND$10) != 0;
        }
    }
    
    /**
     * Sets the "Dnd" element
     */
    public void setDnd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice dnd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice)get_store().find_element_user(DND$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice)get_store().add_element_user(DND$10);
            }
            target.set(dnd);
        }
    }
    
    /**
     * Appends and returns a new empty "Dnd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice addNewDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DeniedStatus9Choice)get_store().add_element_user(DND$10);
            return target;
        }
    }
    
    /**
     * Unsets the "Dnd" element
     */
    public void unsetDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DND$10, 0);
        }
    }
    
    /**
     * Gets the "Canc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice getCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice)get_store().find_element_user(CANC$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Canc" element
     */
    public boolean isSetCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CANC$12) != 0;
        }
    }
    
    /**
     * Sets the "Canc" element
     */
    public void setCanc(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice canc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice)get_store().find_element_user(CANC$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice)get_store().add_element_user(CANC$12);
            }
            target.set(canc);
        }
    }
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice addNewCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.CancellationStatus13Choice)get_store().add_element_user(CANC$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Canc" element
     */
    public void unsetCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CANC$12, 0);
        }
    }
}
