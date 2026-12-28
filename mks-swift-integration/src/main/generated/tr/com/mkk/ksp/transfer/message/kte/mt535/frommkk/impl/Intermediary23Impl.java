/*
 * XML Type:  Intermediary23
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Intermediary23(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Intermediary23Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Intermediary23
{
    private static final long serialVersionUID = 1L;
    
    public Intermediary23Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    private static final javax.xml.namespace.QName ROLE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Role");
    private static final javax.xml.namespace.QName ACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Acct");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "Role" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice getRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice)get_store().find_element_user(ROLE$2, 0);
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
    public void setRole(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice role)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice)get_store().find_element_user(ROLE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice)get_store().add_element_user(ROLE$2);
            }
            target.set(role);
        }
    }
    
    /**
     * Appends and returns a new empty "Role" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice addNewRole()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Role2Choice)get_store().add_element_user(ROLE$2);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 getAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13)get_store().find_element_user(ACCT$4, 0);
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
    public void setAcct(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 acct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13)get_store().find_element_user(ACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13)get_store().add_element_user(ACCT$4);
            }
            target.set(acct);
        }
    }
    
    /**
     * Appends and returns a new empty "Acct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 addNewAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13)get_store().add_element_user(ACCT$4);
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
