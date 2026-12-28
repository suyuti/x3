/*
 * XML Type:  PendingProcessingStatus3Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PendingProcessingStatus3Choice(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05).
 *
 * This is a complex type.
 */
public class PendingProcessingStatus3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingStatus3Choice
{
    private static final long serialVersionUID = 1L;
    
    public PendingProcessingStatus3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOSPCFDRSN$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "NoSpcfdRsn");
    private static final javax.xml.namespace.QName RSN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Rsn");
    
    
    /**
     * Gets the "NoSpcfdRsn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode.Enum getNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "NoSpcfdRsn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode xgetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode)get_store().find_element_user(NOSPCFDRSN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "NoSpcfdRsn" element
     */
    public boolean isSetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NOSPCFDRSN$0) != 0;
        }
    }
    
    /**
     * Sets the "NoSpcfdRsn" element
     */
    public void setNoSpcfdRsn(x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode.Enum noSpcfdRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NOSPCFDRSN$0);
            }
            target.setEnumValue(noSpcfdRsn);
        }
    }
    
    /**
     * Sets (as xml) the "NoSpcfdRsn" element
     */
    public void xsetNoSpcfdRsn(x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode noSpcfdRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode)get_store().find_element_user(NOSPCFDRSN$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.NoReasonCode)get_store().add_element_user(NOSPCFDRSN$0);
            }
            target.set(noSpcfdRsn);
        }
    }
    
    /**
     * Unsets the "NoSpcfdRsn" element
     */
    public void unsetNoSpcfdRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NOSPCFDRSN$0, 0);
        }
    }
    
    /**
     * Gets array of all "Rsn" elements
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3[] getRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RSN$2, targetList);
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3[] result = new x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Rsn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 getRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3)get_store().find_element_user(RSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Rsn" element
     */
    public int sizeOfRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSN$2);
        }
    }
    
    /**
     * Sets array of all "Rsn" element
     */
    public void setRsnArray(x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3[] rsnArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(rsnArray, RSN$2);
        }
    }
    
    /**
     * Sets ith "Rsn" element
     */
    public void setRsnArray(int i, x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3)get_store().find_element_user(RSN$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(rsn);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Rsn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 insertNewRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3)get_store().insert_element_user(RSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3 target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.PendingProcessingReason3)get_store().add_element_user(RSN$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Rsn" element
     */
    public void removeRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSN$2, i);
        }
    }
}
