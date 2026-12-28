/*
 * XML Type:  PartyIdentification38Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification38Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentification38Choice(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class PartyIdentification38ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification38Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification38ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BICFI$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "BICFI");
    private static final javax.xml.namespace.QName NMANDADR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "NmAndAdr");
    private static final javax.xml.namespace.QName PRTRYID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrtryId");
    
    
    /**
     * Gets the "BICFI" element
     */
    public java.lang.String getBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BICFI" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier xgetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BICFI" element
     */
    public boolean isSetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BICFI$0) != 0;
        }
    }
    
    /**
     * Sets the "BICFI" element
     */
    public void setBICFI(java.lang.String bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BICFI$0);
            }
            target.setStringValue(bicfi);
        }
    }
    
    /**
     * Sets (as xml) the "BICFI" element
     */
    public void xsetBICFI(x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.BICFIIdentifier)get_store().add_element_user(BICFI$0);
            }
            target.set(bicfi);
        }
    }
    
    /**
     * Unsets the "BICFI" element
     */
    public void unsetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BICFI$0, 0);
        }
    }
    
    /**
     * Gets the "NmAndAdr" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().find_element_user(NMANDADR$2, 0);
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
            return get_store().count_elements(NMANDADR$2) != 0;
        }
    }
    
    /**
     * Sets the "NmAndAdr" element
     */
    public void setNmAndAdr(x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().find_element_user(NMANDADR$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().add_element_user(NMANDADR$2);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().add_element_user(NMANDADR$2);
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
            get_store().remove_element(NMANDADR$2, 0);
        }
    }
    
    /**
     * Gets the "PrtryId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(PRTRYID$4, 0);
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
            return get_store().count_elements(PRTRYID$4) != 0;
        }
    }
    
    /**
     * Sets the "PrtryId" element
     */
    public void setPrtryId(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(PRTRYID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(PRTRYID$4);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(PRTRYID$4);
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
            get_store().remove_element(PRTRYID$4, 0);
        }
    }
}
