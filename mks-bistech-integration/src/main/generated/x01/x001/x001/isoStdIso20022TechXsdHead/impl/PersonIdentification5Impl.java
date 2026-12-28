/*
 * XML Type:  PersonIdentification5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML PersonIdentification5(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class PersonIdentification5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5
{
    private static final long serialVersionUID = 1L;
    
    public PersonIdentification5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DTANDPLCOFBIRTH$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "DtAndPlcOfBirth");
    private static final javax.xml.namespace.QName OTHR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "Othr");
    
    
    /**
     * Gets the "DtAndPlcOfBirth" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth getDtAndPlcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth)get_store().find_element_user(DTANDPLCOFBIRTH$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DtAndPlcOfBirth" element
     */
    public boolean isSetDtAndPlcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTANDPLCOFBIRTH$0) != 0;
        }
    }
    
    /**
     * Sets the "DtAndPlcOfBirth" element
     */
    public void setDtAndPlcOfBirth(x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth dtAndPlcOfBirth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth)get_store().find_element_user(DTANDPLCOFBIRTH$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth)get_store().add_element_user(DTANDPLCOFBIRTH$0);
            }
            target.set(dtAndPlcOfBirth);
        }
    }
    
    /**
     * Appends and returns a new empty "DtAndPlcOfBirth" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth addNewDtAndPlcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.DateAndPlaceOfBirth)get_store().add_element_user(DTANDPLCOFBIRTH$0);
            return target;
        }
    }
    
    /**
     * Unsets the "DtAndPlcOfBirth" element
     */
    public void unsetDtAndPlcOfBirth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTANDPLCOFBIRTH$0, 0);
        }
    }
    
    /**
     * Gets array of all "Othr" elements
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1[] getOthrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHR$2, targetList);
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1[] result = new x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 getOthrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1)get_store().find_element_user(OTHR$2, i);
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
    public void setOthrArray(x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1[] othrArray)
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
    public void setOthrArray(int i, x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 othr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1)get_store().find_element_user(OTHR$2, i);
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
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 insertNewOthr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1)get_store().insert_element_user(OTHR$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Othr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 addNewOthr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.GenericPersonIdentification1)get_store().add_element_user(OTHR$2);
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
