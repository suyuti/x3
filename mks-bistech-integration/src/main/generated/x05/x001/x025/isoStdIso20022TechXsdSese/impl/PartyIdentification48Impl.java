/*
 * XML Type:  PartyIdentification48
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification48
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentification48(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class PartyIdentification48Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification48
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification48Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AltrnId");
    private static final javax.xml.namespace.QName PRCGDT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrcgDt");
    private static final javax.xml.namespace.QName PRCGID$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "PrcgId");
    private static final javax.xml.namespace.QName ADDTLINF$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "AddtlInf");
    
    
    /**
     * Gets the "Id" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyIdentification44Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AltrnId" element
     */
    public boolean isSetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTRNID$2) != 0;
        }
    }
    
    /**
     * Sets the "AltrnId" element
     */
    public void setAltrnId(x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AltrnId" element
     */
    public void unsetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTRNID$2, 0);
        }
    }
    
    /**
     * Gets the "PrcgDt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice getPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(PRCGDT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrcgDt" element
     */
    public boolean isSetPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGDT$4) != 0;
        }
    }
    
    /**
     * Sets the "PrcgDt" element
     */
    public void setPrcgDt(x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice prcgDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().find_element_user(PRCGDT$4, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(PRCGDT$4);
            }
            target.set(prcgDt);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgDt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice addNewPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.DateAndDateTimeChoice)get_store().add_element_user(PRCGDT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PrcgDt" element
     */
    public void unsetPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGDT$4, 0);
        }
    }
    
    /**
     * Gets the "PrcgId" element
     */
    public java.lang.String getPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcgId" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrcgId" element
     */
    public boolean isSetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGID$6) != 0;
        }
    }
    
    /**
     * Sets the "PrcgId" element
     */
    public void setPrcgId(java.lang.String prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCGID$6);
            }
            target.setStringValue(prcgId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    public void xsetPrcgId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$6, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCGID$6);
            }
            target.set(prcgId);
        }
    }
    
    /**
     * Unsets the "PrcgId" element
     */
    public void unsetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGID$6, 0);
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1)get_store().find_element_user(ADDTLINF$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AddtlInf" element
     */
    public boolean isSetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLINF$8) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1)get_store().find_element_user(ADDTLINF$8, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1)get_store().add_element_user(ADDTLINF$8);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PartyTextInformation1)get_store().add_element_user(ADDTLINF$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AddtlInf" element
     */
    public void unsetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLINF$8, 0);
        }
    }
}
