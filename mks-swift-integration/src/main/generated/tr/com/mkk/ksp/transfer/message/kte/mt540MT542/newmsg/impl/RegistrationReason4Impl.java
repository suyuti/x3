/*
 * XML Type:  RegistrationReason4
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML RegistrationReason4(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class RegistrationReason4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RegistrationReason4
{
    private static final long serialVersionUID = 1L;
    
    public RegistrationReason4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Cd");
    private static final javax.xml.namespace.QName ADDTLINF$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AddtlInf");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Registration8Choice)get_store().add_element_user(CD$0);
            return target;
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public java.lang.String getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text xgetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLINF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlInf" element
     */
    public boolean isSetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLINF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(java.lang.String addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLINF$2);
            }
            target.setStringValue(addtlInf);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlInf" element
     */
    public void xsetAddtlInf(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.RestrictedFINXMax210Text)get_store().add_element_user(ADDTLINF$2);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Unsets the "AddtlInf" element
     */
    public void unsetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLINF$2, 0);
        }
    }
}
