/*
 * XML Type:  NameAndAddress5
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML NameAndAddress5(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class NameAndAddress5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5
{
    private static final long serialVersionUID = 1L;
    
    public NameAndAddress5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NM$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Nm");
    private static final javax.xml.namespace.QName ADR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Adr");
    
    
    /**
     * Gets the "Nm" element
     */
    public java.lang.String getNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nm" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(NM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Nm" element
     */
    public void setNm(java.lang.String nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$0);
            }
            target.setStringValue(nm);
        }
    }
    
    /**
     * Sets (as xml) the "Nm" element
     */
    public void xsetNm(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(NM$0);
            }
            target.set(nm);
        }
    }
    
    /**
     * Gets the "Adr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 getAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1)get_store().find_element_user(ADR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Adr" element
     */
    public boolean isSetAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADR$2) != 0;
        }
    }
    
    /**
     * Sets the "Adr" element
     */
    public void setAdr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 adr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1)get_store().find_element_user(ADR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1)get_store().add_element_user(ADR$2);
            }
            target.set(adr);
        }
    }
    
    /**
     * Appends and returns a new empty "Adr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 addNewAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PostalAddress1)get_store().add_element_user(ADR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Adr" element
     */
    public void unsetAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADR$2, 0);
        }
    }
}
