/*
 * XML Type:  TerminationDate3Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML TerminationDate3Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class TerminationDate3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.TerminationDate3Choice
{
    private static final long serialVersionUID = 1L;
    
    public TerminationDate3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Dt");
    private static final javax.xml.namespace.QName CD$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Cd");
    
    
    /**
     * Gets the "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Dt" element
     */
    public boolean isSetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DT$0) != 0;
        }
    }
    
    /**
     * Sets the "Dt" element
     */
    public void setDt(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            }
            target.set(dt);
        }
    }
    
    /**
     * Appends and returns a new empty "Dt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice addNewDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateAndDateTimeChoice)get_store().add_element_user(DT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Dt" element
     */
    public void unsetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DT$0, 0);
        }
    }
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice)get_store().find_element_user(CD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Cd" element
     */
    public boolean isSetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CD$2) != 0;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice)get_store().find_element_user(CD$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice)get_store().add_element_user(CD$2);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DateCode5Choice)get_store().add_element_user(CD$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Cd" element
     */
    public void unsetCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CD$2, 0);
        }
    }
}
