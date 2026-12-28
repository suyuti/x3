/*
 * XML Type:  PartyIdentification49Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PartyIdentification49Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class PartyIdentification49ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification49ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ANYBIC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AnyBIC");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "PrtryId");
    private static final javax.xml.namespace.QName NMANDADR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "NmAndAdr");
    
    
    /**
     * Gets the "AnyBIC" element
     */
    public java.lang.String getAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnyBIC" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier xgetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnyBIC" element
     */
    public boolean isSetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANYBIC$0) != 0;
        }
    }
    
    /**
     * Sets the "AnyBIC" element
     */
    public void setAnyBIC(java.lang.String anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANYBIC$0);
            }
            target.setStringValue(anyBIC);
        }
    }
    
    /**
     * Sets (as xml) the "AnyBIC" element
     */
    public void xsetAnyBIC(x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().add_element_user(ANYBIC$0);
            }
            target.set(anyBIC);
        }
    }
    
    /**
     * Unsets the "AnyBIC" element
     */
    public void unsetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANYBIC$0, 0);
        }
    }
    
    /**
     * Gets the "PrtryId" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrtryId" element
     */
    public boolean isSetPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYID$2) != 0;
        }
    }
    
    /**
     * Sets the "PrtryId" element
     */
    public void setPrtryId(x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19)get_store().add_element_user(PRTRYID$2);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification19)get_store().add_element_user(PRTRYID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrtryId" element
     */
    public void unsetPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYID$2, 0);
        }
    }
    
    /**
     * Gets the "NmAndAdr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NmAndAdr" element
     */
    public boolean isSetNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NMANDADR$4) != 0;
        }
    }
    
    /**
     * Sets the "NmAndAdr" element
     */
    public void setNmAndAdr(x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5)get_store().add_element_user(NMANDADR$4);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.NameAndAddress5)get_store().add_element_user(NMANDADR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "NmAndAdr" element
     */
    public void unsetNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NMANDADR$4, 0);
        }
    }
}
