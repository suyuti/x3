/*
 * XML Type:  DateAndDateTimeChoice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML DateAndDateTimeChoice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class DateAndDateTimeChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice
{
    private static final long serialVersionUID = 1L;
    
    public DateAndDateTimeChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Dt");
    private static final javax.xml.namespace.QName DTTM$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DtTm");
    
    
    /**
     * Gets the "Dt" element
     */
    public java.util.Calendar getDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "Dt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate xgetDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(DT$0, 0);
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
    public void setDt(java.util.Calendar dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DT$0);
            }
            target.setCalendarValue(dt);
        }
    }
    
    /**
     * Sets (as xml) the "Dt" element
     */
    public void xsetDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate dt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().find_element_user(DT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODate)get_store().add_element_user(DT$0);
            }
            target.set(dt);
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
     * Gets the "DtTm" element
     */
    public java.util.Calendar getDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DtTm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime xgetDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime)get_store().find_element_user(DTTM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "DtTm" element
     */
    public boolean isSetDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "DtTm" element
     */
    public void setDtTm(java.util.Calendar dtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DTTM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DTTM$2);
            }
            target.setCalendarValue(dtTm);
        }
    }
    
    /**
     * Sets (as xml) the "DtTm" element
     */
    public void xsetDtTm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime dtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime)get_store().find_element_user(DTTM$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ISODateTime)get_store().add_element_user(DTTM$2);
            }
            target.set(dtTm);
        }
    }
    
    /**
     * Unsets the "DtTm" element
     */
    public void unsetDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DTTM$2, 0);
        }
    }
}
