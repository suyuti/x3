/*
 * XML Type:  SettlementStatus7Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SettlementStatus7Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class SettlementStatus7ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.SettlementStatus7Choice
{
    private static final long serialVersionUID = 1L;
    
    public SettlementStatus7ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PDG$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Pdg");
    private static final javax.xml.namespace.QName FLNG$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Flng");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Prtry");
    
    
    /**
     * Gets the "Pdg" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice getPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice)get_store().find_element_user(PDG$0, 0);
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
    public void setPdg(x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice pdg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice)get_store().find_element_user(PDG$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice)get_store().add_element_user(PDG$0);
            }
            target.set(pdg);
        }
    }
    
    /**
     * Appends and returns a new empty "Pdg" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice addNewPdg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingStatus9Choice)get_store().add_element_user(PDG$0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice getFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice)get_store().find_element_user(FLNG$2, 0);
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
    public void setFlng(x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice flng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice)get_store().find_element_user(FLNG$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice)get_store().add_element_user(FLNG$2);
            }
            target.set(flng);
        }
    }
    
    /**
     * Appends and returns a new empty "Flng" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice addNewFlng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.FailingStatus3Choice)get_store().add_element_user(FLNG$2);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$4, 0);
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
    public void setPrtry(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().find_element_user(PRTRY$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$4);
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
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1)get_store().add_element_user(PRTRY$4);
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
