/*
 * XML Type:  SafekeepingPlaceTypeAndAnyBICIdentifier1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceTypeAndAnyBICIdentifier1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML SafekeepingPlaceTypeAndAnyBICIdentifier1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class SafekeepingPlaceTypeAndAnyBICIdentifier1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlaceTypeAndAnyBICIdentifier1
{
    private static final long serialVersionUID = 1L;
    
    public SafekeepingPlaceTypeAndAnyBICIdentifier1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGPLCTP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SfkpgPlcTp");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Id");
    
    
    /**
     * Gets the "SfkpgPlcTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code.Enum getSfkpgPlcTp()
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
            return (x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SfkpgPlcTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code xgetSfkpgPlcTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgPlcTp" element
     */
    public void setSfkpgPlcTp(x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code.Enum sfkpgPlcTp)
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
    public void xsetSfkpgPlcTp(x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code sfkpgPlcTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SafekeepingPlace1Code)get_store().add_element_user(SFKPGPLCTP$0);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ID$2, 0);
            return target;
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
    public void xsetId(x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
