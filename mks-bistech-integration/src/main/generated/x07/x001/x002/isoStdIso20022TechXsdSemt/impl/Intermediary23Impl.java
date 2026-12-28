/*
 * XML Type:  Intermediary23
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Intermediary23(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class Intermediary23Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.Intermediary23
{
    private static final long serialVersionUID = 1L;
    
    public Intermediary23Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Id");
    private static final javax.xml.namespace.QName ROLE$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Role");
    private static final javax.xml.namespace.QName ACCT$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Acct");
    
    
    /**
     * Gets the "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "Role" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice getRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice)get_store().find_element_user(ROLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Role" element
     */
    public boolean isSetRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ROLE$2) != 0;
        }
    }
    
    /**
     * Sets the "Role" element
     */
    public void setRole(x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice role)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice)get_store().find_element_user(ROLE$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice)get_store().add_element_user(ROLE$2);
            }
            target.set(role);
        }
    }
    
    /**
     * Appends and returns a new empty "Role" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice addNewRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Role2Choice)get_store().add_element_user(ROLE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Role" element
     */
    public void unsetRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ROLE$2, 0);
        }
    }
    
    /**
     * Gets the "Acct" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 getAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Account13)get_store().find_element_user(ACCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Acct" element
     */
    public boolean isSetAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "Acct" element
     */
    public void setAcct(x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 acct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Account13)get_store().find_element_user(ACCT$4, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Account13)get_store().add_element_user(ACCT$4);
            }
            target.set(acct);
        }
    }
    
    /**
     * Appends and returns a new empty "Acct" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 addNewAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Account13 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Account13)get_store().add_element_user(ACCT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Acct" element
     */
    public void unsetAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCT$4, 0);
        }
    }
}
