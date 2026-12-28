/*
 * XML Type:  PartyIdentificationAndAccount44
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount44
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PartyIdentificationAndAccount44(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount44Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount44
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount44Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Id");
    private static final javax.xml.namespace.QName SFKPGACCT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "SfkpgAcct");
    private static final javax.xml.namespace.QName PRCGID$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "PrcgId");
    
    
    /**
     * Gets the "Id" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PartyIdentification45Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SfkpgAcct" element
     */
    public boolean isSetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFKPGACCT$2) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$2, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$2);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "SfkpgAcct" element
     */
    public void unsetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFKPGACCT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$4, 0);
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
    public x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$4, 0);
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
            return get_store().count_elements(PRCGID$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCGID$4);
            }
            target.setStringValue(prcgId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    public void xsetPrcgId(x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(PRCGID$4, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(PRCGID$4);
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
            get_store().remove_element(PRCGID$4, 0);
        }
    }
}
