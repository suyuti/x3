/*
 * XML Type:  SecurityIdentification11Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML SecurityIdentification11Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class SecurityIdentification11ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecurityIdentification11Choice
{
    private static final long serialVersionUID = 1L;
    
    public SecurityIdentification11ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISIN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ISIN");
    private static final javax.xml.namespace.QName OTHRID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "OthrId");
    
    
    /**
     * Gets the "ISIN" element
     */
    public java.lang.String getISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ISIN" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier xgetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ISIN" element
     */
    public boolean isSetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISIN$0) != 0;
        }
    }
    
    /**
     * Sets the "ISIN" element
     */
    public void setISIN(java.lang.String isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$0);
            }
            target.setStringValue(isin);
        }
    }
    
    /**
     * Sets (as xml) the "ISIN" element
     */
    public void xsetISIN(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISINIdentifier)get_store().add_element_user(ISIN$0);
            }
            target.set(isin);
        }
    }
    
    /**
     * Unsets the "ISIN" element
     */
    public void unsetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISIN$0, 0);
        }
    }
    
    /**
     * Gets the "OthrId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 getOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1)get_store().find_element_user(OTHRID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OthrId" element
     */
    public boolean isSetOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHRID$2) != 0;
        }
    }
    
    /**
     * Sets the "OthrId" element
     */
    public void setOthrId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 othrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1)get_store().find_element_user(OTHRID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1)get_store().add_element_user(OTHRID$2);
            }
            target.set(othrId);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 addNewOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternateIdentification1)get_store().add_element_user(OTHRID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OthrId" element
     */
    public void unsetOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHRID$2, 0);
        }
    }
}
