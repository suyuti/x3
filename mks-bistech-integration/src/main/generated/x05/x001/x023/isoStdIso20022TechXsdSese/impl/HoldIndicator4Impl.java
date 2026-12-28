/*
 * XML Type:  HoldIndicator4
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.HoldIndicator4
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML HoldIndicator4(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class HoldIndicator4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.HoldIndicator4
{
    private static final long serialVersionUID = 1L;
    
    public HoldIndicator4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName IND$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Ind");
    private static final javax.xml.namespace.QName RSN$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Rsn");
    
    
    /**
     * Gets the "Ind" element
     */
    public boolean getInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ind" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator xgetInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Ind" element
     */
    public void setInd(boolean ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IND$0);
            }
            target.setBooleanValue(ind);
        }
    }
    
    /**
     * Sets (as xml) the "Ind" element
     */
    public void xsetInd(x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator ind)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(IND$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(IND$0);
            }
            target.set(ind);
        }
    }
    
    /**
     * Gets array of all "Rsn" elements
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3[] getRsnArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RSN$2, targetList);
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3[] result = new x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Rsn" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 getRsnArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3)get_store().find_element_user(RSN$2, i);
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
    public void setRsnArray(x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3[] rsnArray)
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
    public void setRsnArray(int i, x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3)get_store().find_element_user(RSN$2, i);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 insertNewRsn(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3)get_store().insert_element_user(RSN$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Rsn" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3)get_store().add_element_user(RSN$2);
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
