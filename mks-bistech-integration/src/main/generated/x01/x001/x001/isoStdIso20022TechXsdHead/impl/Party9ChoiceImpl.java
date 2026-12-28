/*
 * XML Type:  Party9Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML Party9Choice(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class Party9ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.Party9Choice
{
    private static final long serialVersionUID = 1L;
    
    public Party9ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORGID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "OrgId");
    private static final javax.xml.namespace.QName FIID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "FIId");
    
    
    /**
     * Gets the "OrgId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 getOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42)get_store().find_element_user(ORGID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgId" element
     */
    public boolean isSetOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGID$0) != 0;
        }
    }
    
    /**
     * Sets the "OrgId" element
     */
    public void setOrgId(x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 orgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42)get_store().find_element_user(ORGID$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42)get_store().add_element_user(ORGID$0);
            }
            target.set(orgId);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 addNewOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PartyIdentification42)get_store().add_element_user(ORGID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgId" element
     */
    public void unsetOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGID$0, 0);
        }
    }
    
    /**
     * Gets the "FIId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 getFIId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5)get_store().find_element_user(FIID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FIId" element
     */
    public boolean isSetFIId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIID$2) != 0;
        }
    }
    
    /**
     * Sets the "FIId" element
     */
    public void setFIId(x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 fiId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5)get_store().find_element_user(FIID$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5)get_store().add_element_user(FIID$2);
            }
            target.set(fiId);
        }
    }
    
    /**
     * Appends and returns a new empty "FIId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 addNewFIId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BranchAndFinancialInstitutionIdentification5)get_store().add_element_user(FIID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FIId" element
     */
    public void unsetFIId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIID$2, 0);
        }
    }
}
