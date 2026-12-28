/*
 * XML Type:  Account13
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Account13(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Account13Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Account13
{
    private static final long serialVersionUID = 1L;
    
    public Account13Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Id");
    private static final javax.xml.namespace.QName ACCTSVCR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AcctSvcr");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26)get_store().find_element_user(ID$0, 0);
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
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.AccountIdentification26)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AcctSvcr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice getAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$2, 0);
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
    public void setAcctSvcr(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice acctSvcr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().find_element_user(ACCTSVCR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$2);
            }
            target.set(acctSvcr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctSvcr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice addNewAcctSvcr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.PartyIdentification49Choice)get_store().add_element_user(ACCTSVCR$2);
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
