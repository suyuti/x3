/*
 * XML Type:  PriceType1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PriceType1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PriceType1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceType1Choice
{
    private static final long serialVersionUID = 1L;
    
    public PriceType1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Mkt");
    private static final javax.xml.namespace.QName INDCTV$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Indctv");
    
    
    /**
     * Gets the "Mkt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(MKT$0, 0);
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
    public void setMkt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 mkt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(MKT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(MKT$0);
            }
            target.set(mkt);
        }
    }
    
    /**
     * Appends and returns a new empty "Mkt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewMkt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(MKT$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 getIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(INDCTV$2, 0);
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
    public void setIndctv(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 indctv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().find_element_user(INDCTV$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(INDCTV$2);
            }
            target.set(indctv);
        }
    }
    
    /**
     * Appends and returns a new empty "Indctv" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 addNewIndctv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Price2)get_store().add_element_user(INDCTV$2);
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
