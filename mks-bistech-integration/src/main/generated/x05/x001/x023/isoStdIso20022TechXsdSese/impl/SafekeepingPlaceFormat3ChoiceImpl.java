/*
 * XML Type:  SafekeepingPlaceFormat3Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SafekeepingPlaceFormat3Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class SafekeepingPlaceFormat3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceFormat3Choice
{
    private static final long serialVersionUID = 1L;
    
    public SafekeepingPlaceFormat3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Id");
    private static final javax.xml.namespace.QName CTRY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Ctry");
    private static final javax.xml.namespace.QName TPANDID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TpAndId");
    private static final javax.xml.namespace.QName PRTRY$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Prtry");
    
    
    /**
     * Gets the "Id" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$0) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$2, 0);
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
            return get_store().count_elements(CTRY$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$2);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().find_element_user(CTRY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CountryCode)get_store().add_element_user(CTRY$2);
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
            get_store().remove_element(CTRY$2, 0);
        }
    }
    
    /**
     * Gets the "TpAndId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 getTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TpAndId" element
     */
    public boolean isSetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TPANDID$4) != 0;
        }
    }
    
    /**
     * Sets the "TpAndId" element
     */
    public void setTpAndId(x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 tpAndId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().find_element_user(TPANDID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$4);
            }
            target.set(tpAndId);
        }
    }
    
    /**
     * Appends and returns a new empty "TpAndId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 addNewTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndAnyBICIdentifier1)get_store().add_element_user(TPANDID$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TpAndId" element
     */
    public void unsetTpAndId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TPANDID$4, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21)get_store().find_element_user(PRTRY$6, 0);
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
            return get_store().count_elements(PRTRY$6) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21)get_store().find_element_user(PRTRY$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21)get_store().add_element_user(PRTRY$6);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification21)get_store().add_element_user(PRTRY$6);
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
            get_store().remove_element(PRTRY$6, 0);
        }
    }
}
