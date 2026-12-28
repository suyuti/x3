/*
 * XML Type:  PartyIdentificationAndAccount39
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentificationAndAccount39(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount39Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount39
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount39Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AltrnId");
    private static final javax.xml.namespace.QName CSHACCT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CshAcct");
    private static final javax.xml.namespace.QName CHRGSACCT$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "ChrgsAcct");
    private static final javax.xml.namespace.QName COMSSNACCT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "ComssnAcct");
    private static final javax.xml.namespace.QName TAXACCT$10 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TaxAcct");
    private static final javax.xml.namespace.QName ADDTLINF$12 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AddtlInf");
    
    
    /**
     * Gets the "Id" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentification43Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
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
    public void setAltrnId(x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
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
     * Gets the "CshAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshAcct" element
     */
    public boolean isSetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "CshAcct" element
     */
    public void setCshAcct(x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$4, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$4);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CshAcct" element
     */
    public void unsetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHACCT$4, 0);
        }
    }
    
    /**
     * Gets the "ChrgsAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CHRGSACCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChrgsAcct" element
     */
    public boolean isSetChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHRGSACCT$6) != 0;
        }
    }
    
    /**
     * Sets the "ChrgsAcct" element
     */
    public void setChrgsAcct(x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice chrgsAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(CHRGSACCT$6, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CHRGSACCT$6);
            }
            target.set(chrgsAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ChrgsAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(CHRGSACCT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ChrgsAcct" element
     */
    public void unsetChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHRGSACCT$6, 0);
        }
    }
    
    /**
     * Gets the "ComssnAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(COMSSNACCT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ComssnAcct" element
     */
    public boolean isSetComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMSSNACCT$8) != 0;
        }
    }
    
    /**
     * Sets the "ComssnAcct" element
     */
    public void setComssnAcct(x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice comssnAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(COMSSNACCT$8, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(COMSSNACCT$8);
            }
            target.set(comssnAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ComssnAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(COMSSNACCT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "ComssnAcct" element
     */
    public void unsetComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMSSNACCT$8, 0);
        }
    }
    
    /**
     * Gets the "TaxAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice getTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(TAXACCT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TaxAcct" element
     */
    public boolean isSetTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXACCT$10) != 0;
        }
    }
    
    /**
     * Sets the "TaxAcct" element
     */
    public void setTaxAcct(x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice taxAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().find_element_user(TAXACCT$10, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(TAXACCT$10);
            }
            target.set(taxAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "TaxAcct" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice addNewTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.CashAccountIdentification5Choice)get_store().add_element_user(TAXACCT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TaxAcct" element
     */
    public void unsetTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXACCT$10, 0);
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2)get_store().find_element_user(ADDTLINF$12, 0);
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
            return get_store().count_elements(ADDTLINF$12) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2)get_store().find_element_user(ADDTLINF$12, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2)get_store().add_element_user(ADDTLINF$12);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyTextInformation2)get_store().add_element_user(ADDTLINF$12);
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
            get_store().remove_element(ADDTLINF$12, 0);
        }
    }
}
