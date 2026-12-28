/*
 * XML Type:  Counterparty4Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Counterparty4Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class Counterparty4ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.Counterparty4Choice
{
    private static final long serialVersionUID = 1L;
    
    public Counterparty4ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SELLR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Sellr");
    private static final javax.xml.namespace.QName BUYR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Buyr");
    
    
    /**
     * Gets the "Sellr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 getSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().find_element_user(SELLR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Sellr" element
     */
    public boolean isSetSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELLR$0) != 0;
        }
    }
    
    /**
     * Sets the "Sellr" element
     */
    public void setSellr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 sellr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().find_element_user(SELLR$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().add_element_user(SELLR$0);
            }
            target.set(sellr);
        }
    }
    
    /**
     * Appends and returns a new empty "Sellr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 addNewSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().add_element_user(SELLR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Sellr" element
     */
    public void unsetSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELLR$0, 0);
        }
    }
    
    /**
     * Gets the "Buyr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 getBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().find_element_user(BUYR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Buyr" element
     */
    public boolean isSetBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUYR$2) != 0;
        }
    }
    
    /**
     * Sets the "Buyr" element
     */
    public void setBuyr(x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 buyr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().find_element_user(BUYR$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().add_element_user(BUYR$2);
            }
            target.set(buyr);
        }
    }
    
    /**
     * Appends and returns a new empty "Buyr" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 addNewBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PartyIdentificationAndAccount42)get_store().add_element_user(BUYR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Buyr" element
     */
    public void unsetBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUYR$2, 0);
        }
    }
}
