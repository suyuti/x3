/*
 * XML Type:  MatchingStatus19Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML MatchingStatus19Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class MatchingStatus19ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.MatchingStatus19Choice
{
    private static final long serialVersionUID = 1L;
    
    public MatchingStatus19ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MTCHD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Mtchd");
    private static final javax.xml.namespace.QName UMTCHD$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Umtchd");
    private static final javax.xml.namespace.QName PRTRY$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Prtry");
    
    
    /**
     * Gets the "Mtchd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 getMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(MTCHD$0, 0);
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
    public void setMtchd(x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 mtchd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(MTCHD$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(MTCHD$0);
            }
            target.set(mtchd);
        }
    }
    
    /**
     * Appends and returns a new empty "Mtchd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewMtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(MTCHD$0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice getUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice)get_store().find_element_user(UMTCHD$2, 0);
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
    public void setUmtchd(x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice umtchd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice)get_store().find_element_user(UMTCHD$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice)get_store().add_element_user(UMTCHD$2);
            }
            target.set(umtchd);
        }
    }
    
    /**
     * Appends and returns a new empty "Umtchd" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice addNewUmtchd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.UnmatchedStatus12Choice)get_store().add_element_user(UMTCHD$2);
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
