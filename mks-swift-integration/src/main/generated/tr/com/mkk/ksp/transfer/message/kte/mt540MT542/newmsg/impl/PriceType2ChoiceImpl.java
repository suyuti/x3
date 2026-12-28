/*
 * XML Type:  PriceType2Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PriceType2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML PriceType2Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class PriceType2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PriceType2Choice
{
    private static final long serialVersionUID = 1L;
    
    public PriceType2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Mkt");
    private static final javax.xml.namespace.QName INDCTV$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Indctv");
    
    
    /**
     * Gets the "Mkt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 getMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().find_element_user(MKT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Mkt" element
     */
    public boolean isSetMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKT$0) != 0;
        }
    }
    
    /**
     * Sets the "Mkt" element
     */
    public void setMkt(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 mkt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().find_element_user(MKT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().add_element_user(MKT$0);
            }
            target.set(mkt);
        }
    }
    
    /**
     * Appends and returns a new empty "Mkt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 addNewMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().add_element_user(MKT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Mkt" element
     */
    public void unsetMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKT$0, 0);
        }
    }
    
    /**
     * Gets the "Indctv" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 getIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().find_element_user(INDCTV$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Indctv" element
     */
    public boolean isSetIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INDCTV$2) != 0;
        }
    }
    
    /**
     * Sets the "Indctv" element
     */
    public void setIndctv(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 indctv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().find_element_user(INDCTV$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().add_element_user(INDCTV$2);
            }
            target.set(indctv);
        }
    }
    
    /**
     * Appends and returns a new empty "Indctv" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 addNewIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.Price3)get_store().add_element_user(INDCTV$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Indctv" element
     */
    public void unsetIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INDCTV$2, 0);
        }
    }
}
