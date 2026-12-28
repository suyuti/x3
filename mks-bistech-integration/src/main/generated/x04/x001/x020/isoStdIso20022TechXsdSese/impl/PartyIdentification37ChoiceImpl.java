/*
 * XML Type:  PartyIdentification37Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentification37Choice(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class PartyIdentification37ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.PartyIdentification37Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification37ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ANYBIC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "AnyBIC");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "PrtryId");
    private static final javax.xml.namespace.QName NMANDADR$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "NmAndAdr");
    private static final javax.xml.namespace.QName CTRY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Ctry");
    
    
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier xgetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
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
    public void xsetAnyBIC(x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.AnyBICIdentifier)get_store().add_element_user(ANYBIC$0);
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(PRTRYID$2, 0);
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
    public void setPrtryId(x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(PRTRYID$2);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.GenericIdentification19)get_store().add_element_user(PRTRYID$2);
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().find_element_user(NMANDADR$4, 0);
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
    public void setNmAndAdr(x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().add_element_user(NMANDADR$4);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.NameAndAddress5)get_store().add_element_user(NMANDADR$4);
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
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ctry" element
     */
    public boolean isSetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRY$6) != 0;
        }
    }
    
    /**
     * Sets the "Ctry" element
     */
    public void setCtry(java.lang.String ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$6);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.CountryCode)get_store().add_element_user(CTRY$6);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Unsets the "Ctry" element
     */
    public void unsetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRY$6, 0);
        }
    }
}
