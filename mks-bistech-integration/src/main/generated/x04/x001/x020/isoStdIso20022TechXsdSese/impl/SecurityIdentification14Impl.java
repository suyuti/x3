/*
 * XML Type:  SecurityIdentification14
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML SecurityIdentification14(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is a complex type.
 */
public class SecurityIdentification14Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x04.x001.x020.isoStdIso20022TechXsdSese.SecurityIdentification14
{
    private static final long serialVersionUID = 1L;
    
    public SecurityIdentification14Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISIN$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "ISIN");
    private static final javax.xml.namespace.QName OTHRID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "OthrId");
    private static final javax.xml.namespace.QName DESC$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.020.001.04", "Desc");
    
    
    /**
     * Gets the "ISIN" element
     */
    public java.lang.String getISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ISIN" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier xgetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ISIN" element
     */
    public boolean isSetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISIN$0) != 0;
        }
    }
    
    /**
     * Sets the "ISIN" element
     */
    public void setISIN(java.lang.String isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
            }
            target.setStringValue(isin);
        }
    }
    
    /**
     * Sets (as xml) the "ISIN" element
     */
    public void xsetISIN(x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.ISINIdentifier)get_store().add_element_user(ISIN$0);
            }
            target.set(isin);
        }
    }
    
    /**
     * Unsets the "ISIN" element
     */
    public void unsetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISIN$0, 0);
        }
    }
    
    /**
     * Gets array of all "OthrId" elements
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[] getOthrIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHRID$2, targetList);
            x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[] result = new x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OthrId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 getOthrIdArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1)get_store().find_element_user(OTHRID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OthrId" element
     */
    public int sizeOfOthrIdArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRID$2);
        }
    }
    
    /**
     * Sets array of all "OthrId" element
     */
    public void setOthrIdArray(x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1[] othrIdArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(othrIdArray, OTHRID$2);
        }
    }
    
    /**
     * Sets ith "OthrId" element
     */
    public void setOthrIdArray(int i, x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 othrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1)get_store().find_element_user(OTHRID$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(othrId);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OthrId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 insertNewOthrId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1)get_store().insert_element_user(OTHRID$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OthrId" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 addNewOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1 target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.OtherIdentification1)get_store().add_element_user(OTHRID$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "OthrId" element
     */
    public void removeOthrId(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRID$2, i);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text)get_store().find_element_user(DESC$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$4) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$4);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text)get_store().find_element_user(DESC$4, 0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.Max140Text)get_store().add_element_user(DESC$4);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$4, 0);
        }
    }
}
