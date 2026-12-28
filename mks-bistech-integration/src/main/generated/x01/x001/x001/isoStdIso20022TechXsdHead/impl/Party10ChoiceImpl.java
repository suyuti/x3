/*
 * XML Type:  Party10Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * An XML Party10Choice(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01).
 *
 * This is a complex type.
 */
public class Party10ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.Party10Choice
{
    private static final long serialVersionUID = 1L;
    
    public Party10ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ORGID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "OrgId");
    private static final javax.xml.namespace.QName PRVTID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "PrvtId");
    
    
    /**
     * Gets the "OrgId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 getOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7)get_store().find_element_user(ORGID$0, 0);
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
    public void setOrgId(x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 orgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7)get_store().find_element_user(ORGID$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7)get_store().add_element_user(ORGID$0);
            }
            target.set(orgId);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 addNewOrgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.OrganisationIdentification7)get_store().add_element_user(ORGID$0);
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
     * Gets the "PrvtId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 getPrvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5)get_store().find_element_user(PRVTID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrvtId" element
     */
    public boolean isSetPrvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRVTID$2) != 0;
        }
    }
    
    /**
     * Sets the "PrvtId" element
     */
    public void setPrvtId(x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 prvtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5)get_store().find_element_user(PRVTID$2, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5)get_store().add_element_user(PRVTID$2);
            }
            target.set(prvtId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrvtId" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 addNewPrvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.PersonIdentification5)get_store().add_element_user(PRVTID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrvtId" element
     */
    public void unsetPrvtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRVTID$2, 0);
        }
    }
}
