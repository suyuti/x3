/*
 * XML Type:  PartyIdentification15
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification15
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PartyIdentification15(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class PartyIdentification15Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification15
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification15Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CTRY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Ctry");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Id");
    
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$0, 0);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode)get_store().find_element_user(CTRY$0, 0);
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
            return get_store().count_elements(CTRY$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$0);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode)get_store().find_element_user(CTRY$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.CountryCode)get_store().add_element_user(CTRY$0);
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
            get_store().remove_element(CTRY$0, 0);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(ID$2, 0);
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
    public void xsetId(x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
