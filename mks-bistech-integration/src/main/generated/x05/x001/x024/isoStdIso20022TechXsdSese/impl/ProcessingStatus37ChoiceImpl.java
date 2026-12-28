/*
 * XML Type:  ProcessingStatus37Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ProcessingStatus37Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class ProcessingStatus37ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.ProcessingStatus37Choice
{
    private static final long serialVersionUID = 1L;
    
    public ProcessingStatus37ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACKDACCPTD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "AckdAccptd");
    private static final javax.xml.namespace.QName PDGPRCG$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PdgPrcg");
    private static final javax.xml.namespace.QName RJCTD$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Rjctd");
    private static final javax.xml.namespace.QName RPR$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Rpr");
    private static final javax.xml.namespace.QName CANC$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Canc");
    private static final javax.xml.namespace.QName PDGCXL$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PdgCxl");
    private static final javax.xml.namespace.QName PRTRY$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Prtry");
    private static final javax.xml.namespace.QName CXLREQD$14 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "CxlReqd");
    private static final javax.xml.namespace.QName MODREQD$16 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "ModReqd");
    
    
    /**
     * Gets the "AckdAccptd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice getAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice)get_store().find_element_user(ACKDACCPTD$0, 0);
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
    public void setAckdAccptd(x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice ackdAccptd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice)get_store().find_element_user(ACKDACCPTD$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice)get_store().add_element_user(ACKDACCPTD$0);
            }
            target.set(ackdAccptd);
        }
    }
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice addNewAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus7Choice)get_store().add_element_user(ACKDACCPTD$0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice getPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice)get_store().find_element_user(PDGPRCG$2, 0);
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
    public void setPdgPrcg(x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice pdgPrcg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice)get_store().find_element_user(PDGPRCG$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice)get_store().add_element_user(PDGPRCG$2);
            }
            target.set(pdgPrcg);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgPrcg" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice addNewPdgPrcg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice)get_store().add_element_user(PDGPRCG$2);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice getRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice)get_store().find_element_user(RJCTD$4, 0);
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
    public void setRjctd(x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice rjctd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice)get_store().find_element_user(RJCTD$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice)get_store().add_element_user(RJCTD$4);
            }
            target.set(rjctd);
        }
    }
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice addNewRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RejectionStatus13Choice)get_store().add_element_user(RJCTD$4);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice getRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice)get_store().find_element_user(RPR$6, 0);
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
    public void setRpr(x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice rpr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice)get_store().find_element_user(RPR$6, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice)get_store().add_element_user(RPR$6);
            }
            target.set(rpr);
        }
    }
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice addNewRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.RepairStatus5Choice)get_store().add_element_user(RPR$6);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice getCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice)get_store().find_element_user(CANC$8, 0);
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
    public void setCanc(x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice canc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice)get_store().find_element_user(CANC$8, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice)get_store().add_element_user(CANC$8);
            }
            target.set(canc);
        }
    }
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice addNewCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.CancellationStatus7Choice)get_store().add_element_user(CANC$8);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice getPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice)get_store().find_element_user(PDGCXL$10, 0);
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
    public void setPdgCxl(x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice pdgCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice)get_store().find_element_user(PDGCXL$10, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice)get_store().add_element_user(PDGCXL$10);
            }
            target.set(pdgCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice addNewPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus13Choice)get_store().add_element_user(PDGCXL$10);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$12, 0);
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
    public void setPrtry(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$12, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$12);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$12);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 getCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(CXLREQD$14, 0);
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
    public void setCxlReqd(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 cxlReqd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(CXLREQD$14, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(CXLREQD$14);
            }
            target.set(cxlReqd);
        }
    }
    
    /**
     * Appends and returns a new empty "CxlReqd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewCxlReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(CXLREQD$14);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 getModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(MODREQD$16, 0);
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
    public void setModReqd(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 modReqd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(MODREQD$16, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(MODREQD$16);
            }
            target.set(modReqd);
        }
    }
    
    /**
     * Appends and returns a new empty "ModReqd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewModReqd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(MODREQD$16);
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
