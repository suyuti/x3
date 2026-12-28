/*
 * XML Type:  GenericIdentification21
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification21
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML GenericIdentification21(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class GenericIdentification21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification21
{
    private static final long serialVersionUID = 1L;
    
    public GenericIdentification21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Tp");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Id");
    
    
    /**
     * Gets the "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(TP$0, 0);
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
    public void setTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification20)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(ID$2, 0);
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
            return get_store().count_elements(ID$2) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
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
            get_store().remove_element(ID$2, 0);
        }
    }
}
