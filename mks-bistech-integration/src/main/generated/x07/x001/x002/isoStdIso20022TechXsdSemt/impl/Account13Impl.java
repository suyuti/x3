/*
 * XML Type:  Account13
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.Account13
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Account13(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class Account13Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.Account13
{
    private static final long serialVersionUID = 1L;
    
    public Account13Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Id");
    private static final javax.xml.namespace.QName ACCTSVCR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "AcctSvcr");
    
    
    /**
     * Gets the "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26)get_store().find_element_user(ID$0, 0);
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
    public void setId(x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.AccountIdentification26)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AcctSvcr" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice getAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctSvcr" element
     */
    public boolean isSetAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSVCR$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctSvcr" element
     */
    public void setAcctSvcr(x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice acctSvcr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$2);
            }
            target.set(acctSvcr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctSvcr" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice addNewAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctSvcr" element
     */
    public void unsetAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSVCR$2, 0);
        }
    }
}
