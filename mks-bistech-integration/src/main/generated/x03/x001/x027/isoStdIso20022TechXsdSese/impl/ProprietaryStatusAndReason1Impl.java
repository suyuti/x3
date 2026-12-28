/*
 * XML Type:  ProprietaryStatusAndReason1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ProprietaryStatusAndReason1(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class ProprietaryStatusAndReason1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryStatusAndReason1
{
    private static final long serialVersionUID = 1L;
    
    public ProprietaryStatusAndReason1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRTRYSTS$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PrtrySts");
    private static final javax.xml.namespace.QName PRTRYRSN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "PrtryRsn");
    
    
    /**
     * Gets the "PrtrySts" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 getPrtrySts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(PRTRYSTS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PrtrySts" element
     */
    public void setPrtrySts(x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 prtrySts)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(PRTRYSTS$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(PRTRYSTS$0);
            }
            target.set(prtrySts);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtrySts" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 addNewPrtrySts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(PRTRYSTS$0);
            return target;
        }
    }
    
    /**
     * Gets array of all "PrtryRsn" elements
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[] getPrtryRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PRTRYRSN$2, targetList);
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[] result = new x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PrtryRsn" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 getPrtryRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(PRTRYRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PrtryRsn" element
     */
    public int sizeOfPrtryRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYRSN$2);
        }
    }
    
    /**
     * Sets array of all "PrtryRsn" element
     */
    public void setPrtryRsnArray(x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1[] prtryRsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(prtryRsnArray, PRTRYRSN$2);
        }
    }
    
    /**
     * Sets ith "PrtryRsn" element
     */
    public void setPrtryRsnArray(int i, x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 prtryRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().find_element_user(PRTRYRSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(prtryRsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PrtryRsn" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 insertNewPrtryRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().insert_element_user(PRTRYRSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PrtryRsn" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 addNewPrtryRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.ProprietaryReason1)get_store().add_element_user(PRTRYRSN$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "PrtryRsn" element
     */
    public void removePrtryRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYRSN$2, i);
        }
    }
}
