/*
 * XML Type:  CurrencyToBuyOrSell1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.CurrencyToBuyOrSell1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML CurrencyToBuyOrSell1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class CurrencyToBuyOrSell1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.CurrencyToBuyOrSell1Choice
{
    private static final long serialVersionUID = 1L;
    
    public CurrencyToBuyOrSell1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CCYTOBUY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CcyToBuy");
    private static final javax.xml.namespace.QName CCYTOSELL$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CcyToSell");
    
    
    /**
     * Gets the "CcyToBuy" element
     */
    public java.lang.String getCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToBuy" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToBuy" element
     */
    public boolean isSetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOBUY$0) != 0;
        }
    }
    
    /**
     * Sets the "CcyToBuy" element
     */
    public void setCcyToBuy(java.lang.String ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOBUY$0);
            }
            target.setStringValue(ccyToBuy);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToBuy" element
     */
    public void xsetCcyToBuy(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode ccyToBuy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(CCYTOBUY$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().add_element_user(CCYTOBUY$0);
            }
            target.set(ccyToBuy);
        }
    }
    
    /**
     * Unsets the "CcyToBuy" element
     */
    public void unsetCcyToBuy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOBUY$0, 0);
        }
    }
    
    /**
     * Gets the "CcyToSell" element
     */
    public java.lang.String getCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CcyToSell" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CcyToSell" element
     */
    public boolean isSetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CCYTOSELL$2) != 0;
        }
    }
    
    /**
     * Sets the "CcyToSell" element
     */
    public void setCcyToSell(java.lang.String ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CCYTOSELL$2);
            }
            target.setStringValue(ccyToSell);
        }
    }
    
    /**
     * Sets (as xml) the "CcyToSell" element
     */
    public void xsetCcyToSell(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode ccyToSell)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_element_user(CCYTOSELL$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().add_element_user(CCYTOSELL$2);
            }
            target.set(ccyToSell);
        }
    }
    
    /**
     * Unsets the "CcyToSell" element
     */
    public void unsetCcyToSell()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CCYTOSELL$2, 0);
        }
    }
}
