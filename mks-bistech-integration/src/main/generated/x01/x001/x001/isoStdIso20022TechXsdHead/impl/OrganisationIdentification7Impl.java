/*
 * XML Type:  OrganisationIdentification7
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML OrganisationIdentification7(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class OrganisationIdentification7Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7
{
    private static final long serialVersionUID = 1L;
    
    public OrganisationIdentification7Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ANYBIC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "AnyBIC");
    private static final javax.xml.namespace.QName OTHR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Othr");
    
    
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
    public x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier xgetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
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
    public void xsetAnyBIC(x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.AnyBICIdentifier)get_store().add_element_user(ANYBIC$0);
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
     * Gets array of all "Othr" elements
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1[] getOthrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHR$2, targetList);
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1[] result = new x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 getOthrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1)get_store().find_element_user(OTHR$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Othr" element
     */
    public int sizeOfOthrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHR$2);
        }
    }
    
    /**
     * Sets array of all "Othr" element
     */
    public void setOthrArray(x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1[] othrArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(othrArray, OTHR$2);
        }
    }
    
    /**
     * Sets ith "Othr" element
     */
    public void setOthrArray(int i, x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1)get_store().find_element_user(OTHR$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(othr);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 insertNewOthr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1)get_store().insert_element_user(OTHR$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 addNewOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericOrganisationIdentification1)get_store().add_element_user(OTHR$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Othr" element
     */
    public void removeOthr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHR$2, i);
        }
    }
}
