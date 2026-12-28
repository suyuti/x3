/*
 * XML Type:  BranchAndFinancialInstitutionIdentification5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML BranchAndFinancialInstitutionIdentification5(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class BranchAndFinancialInstitutionIdentification5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5
{
    private static final long serialVersionUID = 1L;
    
    public BranchAndFinancialInstitutionIdentification5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FININSTNID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "FinInstnId");
    private static final javax.xml.namespace.QName BRNCHID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "BrnchId");
    
    
    /**
     * Gets the "FinInstnId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 getFinInstnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8)get_store().find_element_user(FININSTNID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FinInstnId" element
     */
    public void setFinInstnId(x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 finInstnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8)get_store().find_element_user(FININSTNID$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8)get_store().add_element_user(FININSTNID$0);
            }
            target.set(finInstnId);
        }
    }
    
    /**
     * Appends and returns a new empty "FinInstnId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 addNewFinInstnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.FinancialInstitutionIdentification8)get_store().add_element_user(FININSTNID$0);
            return target;
        }
    }
    
    /**
     * Gets the "BrnchId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 getBrnchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2)get_store().find_element_user(BRNCHID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "BrnchId" element
     */
    public boolean isSetBrnchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRNCHID$2) != 0;
        }
    }
    
    /**
     * Sets the "BrnchId" element
     */
    public void setBrnchId(x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 brnchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2)get_store().find_element_user(BRNCHID$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2)get_store().add_element_user(BRNCHID$2);
            }
            target.set(brnchId);
        }
    }
    
    /**
     * Appends and returns a new empty "BrnchId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 addNewBrnchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchData2)get_store().add_element_user(BRNCHID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "BrnchId" element
     */
    public void unsetBrnchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRNCHID$2, 0);
        }
    }
}
