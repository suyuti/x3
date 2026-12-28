/*
 * XML Type:  SafekeepingPlaceTypeAndText3
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SafekeepingPlaceTypeAndText3(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class SafekeepingPlaceTypeAndText3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlaceTypeAndText3
{
    private static final long serialVersionUID = 1L;
    
    public SafekeepingPlaceTypeAndText3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGPLCTP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "SfkpgPlcTp");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Id");
    
    
    /**
     * Gets the "SfkpgPlcTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code.Enum getSfkpgPlcTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SfkpgPlcTp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code xgetSfkpgPlcTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgPlcTp" element
     */
    public void setSfkpgPlcTp(x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code.Enum sfkpgPlcTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SFKPGPLCTP$0);
            }
            target.setEnumValue(sfkpgPlcTp);
        }
    }
    
    /**
     * Sets (as xml) the "SfkpgPlcTp" element
     */
    public void xsetSfkpgPlcTp(x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code sfkpgPlcTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.SafekeepingPlace3Code)get_store().add_element_user(SFKPGPLCTP$0);
            }
            target.set(sfkpgPlcTp);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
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
            return get_store().count_elements(ID$2) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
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
            get_store().remove_element(ID$2, 0);
        }
    }
}
