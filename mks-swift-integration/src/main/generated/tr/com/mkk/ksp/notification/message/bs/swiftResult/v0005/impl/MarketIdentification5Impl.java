/*
 * XML Type:  MarketIdentification5
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML MarketIdentification5(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class MarketIdentification5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification5
{
    private static final long serialVersionUID = 1L;
    
    public MarketIdentification5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Id");
    private static final javax.xml.namespace.QName TP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Tp");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$0) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketIdentification1Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$0, 0);
        }
    }
    
    /**
     * Gets the "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice)get_store().find_element_user(TP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice)get_store().find_element_user(TP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice)get_store().add_element_user(TP$2);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.MarketType2Choice)get_store().add_element_user(TP$2);
            return target;
        }
    }
}
