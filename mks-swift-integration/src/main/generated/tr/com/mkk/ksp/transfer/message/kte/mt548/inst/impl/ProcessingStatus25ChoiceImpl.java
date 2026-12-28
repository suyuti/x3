/*
 * XML Type:  ProcessingStatus25Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML ProcessingStatus25Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class ProcessingStatus25ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProcessingStatus25Choice
{
    private static final long serialVersionUID = 1L;
    
    public ProcessingStatus25ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACKDACCPTD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "AckdAccptd");
    private static final javax.xml.namespace.QName PDGPRCG$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PdgPrcg");
    private static final javax.xml.namespace.QName RJCTD$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Rjctd");
    private static final javax.xml.namespace.QName RPR$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Rpr");
    private static final javax.xml.namespace.QName CANC$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Canc");
    private static final javax.xml.namespace.QName PDGCXL$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "PdgCxl");
    private static final javax.xml.namespace.QName PRTRY$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Prtry");
    private static final javax.xml.namespace.QName CXLREQD$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "CxlReqd");
    private static final javax.xml.namespace.QName MODREQD$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "ModReqd");
    
    
    /**
     * Gets the "AckdAccptd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice getAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice)get_store().find_element_user(ACKDACCPTD$0, 0);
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
            return get_store().count_elements(ACKDACCPTD$0) != 0;
        }
    }
    
    /**
     * Sets the "AckdAccptd" element
     */
    public void setAckdAccptd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice ackdAccptd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice)get_store().find_element_user(ACKDACCPTD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice)get_store().add_element_user(ACKDACCPTD$0);
            }
            target.set(ackdAccptd);
        }
    }
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice addNewAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.AcknowledgedAcceptedStatus20Choice)get_store().add_element_user(ACKDACCPTD$0);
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
            get_store().remove_element(ACKDACCPTD$0, 0);
        }
    }
    
    /**
     * Gets the "PdgPrcg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice getPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice)get_store().find_element_user(PDGPRCG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PdgPrcg" element
     */
    public boolean isSetPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PDGPRCG$2) != 0;
        }
    }
    
    /**
     * Sets the "PdgPrcg" element
     */
    public void setPdgPrcg(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice pdgPrcg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice)get_store().find_element_user(PDGPRCG$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice)get_store().add_element_user(PDGPRCG$2);
            }
            target.set(pdgPrcg);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgPrcg" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice addNewPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingStatus9Choice)get_store().add_element_user(PDGPRCG$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PdgPrcg" element
     */
    public void unsetPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PDGPRCG$2, 0);
        }
    }
    
    /**
     * Gets the "Rjctd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice getRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice)get_store().find_element_user(RJCTD$4, 0);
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
            return get_store().count_elements(RJCTD$4) != 0;
        }
    }
    
    /**
     * Sets the "Rjctd" element
     */
    public void setRjctd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice rjctd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice)get_store().find_element_user(RJCTD$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice)get_store().add_element_user(RJCTD$4);
            }
            target.set(rjctd);
        }
    }
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice addNewRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RejectionStatus11Choice)get_store().add_element_user(RJCTD$4);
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
            get_store().remove_element(RJCTD$4, 0);
        }
    }
    
    /**
     * Gets the "Rpr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice getRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice)get_store().find_element_user(RPR$6, 0);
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
            return get_store().count_elements(RPR$6) != 0;
        }
    }
    
    /**
     * Sets the "Rpr" element
     */
    public void setRpr(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice rpr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice)get_store().find_element_user(RPR$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice)get_store().add_element_user(RPR$6);
            }
            target.set(rpr);
        }
    }
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice addNewRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RepairStatus10Choice)get_store().add_element_user(RPR$6);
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
            get_store().remove_element(RPR$6, 0);
        }
    }
    
    /**
     * Gets the "Canc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice getCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice)get_store().find_element_user(CANC$8, 0);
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
            return get_store().count_elements(CANC$8) != 0;
        }
    }
    
    /**
     * Sets the "Canc" element
     */
    public void setCanc(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice canc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice)get_store().find_element_user(CANC$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice)get_store().add_element_user(CANC$8);
            }
            target.set(canc);
        }
    }
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice addNewCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.CancellationStatus11Choice)get_store().add_element_user(CANC$8);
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
            get_store().remove_element(CANC$8, 0);
        }
    }
    
    /**
     * Gets the "PdgCxl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice getPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice)get_store().find_element_user(PDGCXL$10, 0);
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
            return get_store().count_elements(PDGCXL$10) != 0;
        }
    }
    
    /**
     * Sets the "PdgCxl" element
     */
    public void setPdgCxl(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice pdgCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice)get_store().find_element_user(PDGCXL$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice)get_store().add_element_user(PDGCXL$10);
            }
            target.set(pdgCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice addNewPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingStatus24Choice)get_store().add_element_user(PDGCXL$10);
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
            get_store().remove_element(PDGCXL$10, 0);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$12, 0);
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
            return get_store().count_elements(PRTRY$12) != 0;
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().find_element_user(PRTRY$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$12);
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
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryStatusAndReason2)get_store().add_element_user(PRTRY$12);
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
            get_store().remove_element(PRTRY$12, 0);
        }
    }
    
    /**
     * Gets the "CxlReqd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(CXLREQD$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CxlReqd" element
     */
    public boolean isSetCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CXLREQD$14) != 0;
        }
    }
    
    /**
     * Sets the "CxlReqd" element
     */
    public void setCxlReqd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 cxlReqd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(CXLREQD$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(CXLREQD$14);
            }
            target.set(cxlReqd);
        }
    }
    
    /**
     * Appends and returns a new empty "CxlReqd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(CXLREQD$14);
            return target;
        }
    }
    
    /**
     * Unsets the "CxlReqd" element
     */
    public void unsetCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CXLREQD$14, 0);
        }
    }
    
    /**
     * Gets the "ModReqd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 getModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(MODREQD$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ModReqd" element
     */
    public boolean isSetModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MODREQD$16) != 0;
        }
    }
    
    /**
     * Sets the "ModReqd" element
     */
    public void setModReqd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 modReqd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().find_element_user(MODREQD$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(MODREQD$16);
            }
            target.set(modReqd);
        }
    }
    
    /**
     * Appends and returns a new empty "ModReqd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 addNewModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2)get_store().add_element_user(MODREQD$16);
            return target;
        }
    }
    
    /**
     * Unsets the "ModReqd" element
     */
    public void unsetModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MODREQD$16, 0);
        }
    }
}
