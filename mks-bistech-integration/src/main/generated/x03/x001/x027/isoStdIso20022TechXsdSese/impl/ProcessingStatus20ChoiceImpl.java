/*
 * XML Type:  ProcessingStatus20Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ProcessingStatus20Choice(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class ProcessingStatus20ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.ProcessingStatus20Choice
{
    private static final long serialVersionUID = 1L;
    
    public ProcessingStatus20ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PDGCXL$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PdgCxl");
    private static final javax.xml.namespace.QName RJCTD$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Rjctd");
    private static final javax.xml.namespace.QName RPR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Rpr");
    private static final javax.xml.namespace.QName ACKDACCPTD$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "AckdAccptd");
    private static final javax.xml.namespace.QName PRTRY$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Prtry");
    private static final javax.xml.namespace.QName DND$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Dnd");
    private static final javax.xml.namespace.QName CANC$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Canc");
    
    
    /**
     * Gets the "PdgCxl" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice getPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice)get_store().find_element_user(PDGCXL$0, 0);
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
    public void setPdgCxl(x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice pdgCxl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice)get_store().find_element_user(PDGCXL$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice)get_store().add_element_user(PDGCXL$0);
            }
            target.set(pdgCxl);
        }
    }
    
    /**
     * Appends and returns a new empty "PdgCxl" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice addNewPdgCxl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PendingStatus11Choice)get_store().add_element_user(PDGCXL$0);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice getRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice)get_store().find_element_user(RJCTD$2, 0);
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
    public void setRjctd(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice rjctd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice)get_store().find_element_user(RJCTD$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice)get_store().add_element_user(RJCTD$2);
            }
            target.set(rjctd);
        }
    }
    
    /**
     * Appends and returns a new empty "Rjctd" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice addNewRjctd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus25Choice)get_store().add_element_user(RJCTD$2);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice getRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice)get_store().find_element_user(RPR$4, 0);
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
    public void setRpr(x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice rpr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice)get_store().find_element_user(RPR$4, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice)get_store().add_element_user(RPR$4);
            }
            target.set(rpr);
        }
    }
    
    /**
     * Appends and returns a new empty "Rpr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice addNewRpr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.RejectionOrRepairStatus14Choice)get_store().add_element_user(RPR$4);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice getAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice)get_store().find_element_user(ACKDACCPTD$6, 0);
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
    public void setAckdAccptd(x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice ackdAccptd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice)get_store().find_element_user(ACKDACCPTD$6, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice)get_store().add_element_user(ACKDACCPTD$6);
            }
            target.set(ackdAccptd);
        }
    }
    
    /**
     * Appends and returns a new empty "AckdAccptd" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice addNewAckdAccptd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.AcknowledgedAcceptedStatus12Choice)get_store().add_element_user(ACKDACCPTD$6);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$8, 0);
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
    public void setPrtry(x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$8, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$8);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$8);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice getDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice)get_store().find_element_user(DND$10, 0);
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
    public void setDnd(x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice dnd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice)get_store().find_element_user(DND$10, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice)get_store().add_element_user(DND$10);
            }
            target.set(dnd);
        }
    }
    
    /**
     * Appends and returns a new empty "Dnd" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice addNewDnd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.DeniedStatus6Choice)get_store().add_element_user(DND$10);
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
    public x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice getCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice)get_store().find_element_user(CANC$12, 0);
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
    public void setCanc(x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice canc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice)get_store().find_element_user(CANC$12, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice)get_store().add_element_user(CANC$12);
            }
            target.set(canc);
        }
    }
    
    /**
     * Appends and returns a new empty "Canc" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice addNewCanc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.CancellationStatus9Choice)get_store().add_element_user(CANC$12);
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
