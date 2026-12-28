/*
 * XML Type:  PartyTextInformation1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PartyTextInformation1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PartyTextInformation1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1
{
    private static final long serialVersionUID = 1L;
    
    public PartyTextInformation1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DCLRTNDTLS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "DclrtnDtls");
    private static final javax.xml.namespace.QName PTYCTCTDTLS$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PtyCtctDtls");
    private static final javax.xml.namespace.QName REGNDTLS$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "RegnDtls");
    
    
    /**
     * Gets the "DclrtnDtls" element
     */
    public java.lang.String getDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DclrtnDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(DCLRTNDTLS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "DclrtnDtls" element
     */
    public boolean isSetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DCLRTNDTLS$0) != 0;
        }
    }
    
    /**
     * Sets the "DclrtnDtls" element
     */
    public void setDclrtnDtls(java.lang.String dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DCLRTNDTLS$0);
            }
            target.setStringValue(dclrtnDtls);
        }
    }
    
    /**
     * Sets (as xml) the "DclrtnDtls" element
     */
    public void xsetDclrtnDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text dclrtnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(DCLRTNDTLS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(DCLRTNDTLS$0);
            }
            target.set(dclrtnDtls);
        }
    }
    
    /**
     * Unsets the "DclrtnDtls" element
     */
    public void unsetDclrtnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DCLRTNDTLS$0, 0);
        }
    }
    
    /**
     * Gets the "PtyCtctDtls" element
     */
    public java.lang.String getPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PtyCtctDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text xgetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PtyCtctDtls" element
     */
    public boolean isSetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PTYCTCTDTLS$2) != 0;
        }
    }
    
    /**
     * Sets the "PtyCtctDtls" element
     */
    public void setPtyCtctDtls(java.lang.String ptyCtctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PTYCTCTDTLS$2);
            }
            target.setStringValue(ptyCtctDtls);
        }
    }
    
    /**
     * Sets (as xml) the "PtyCtctDtls" element
     */
    public void xsetPtyCtctDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text ptyCtctDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text)get_store().find_element_user(PTYCTCTDTLS$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max140Text)get_store().add_element_user(PTYCTCTDTLS$2);
            }
            target.set(ptyCtctDtls);
        }
    }
    
    /**
     * Unsets the "PtyCtctDtls" element
     */
    public void unsetPtyCtctDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PTYCTCTDTLS$2, 0);
        }
    }
    
    /**
     * Gets the "RegnDtls" element
     */
    public java.lang.String getRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNDTLS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegnDtls" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text xgetRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(REGNDTLS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RegnDtls" element
     */
    public boolean isSetRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REGNDTLS$4) != 0;
        }
    }
    
    /**
     * Sets the "RegnDtls" element
     */
    public void setRegnDtls(java.lang.String regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNDTLS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGNDTLS$4);
            }
            target.setStringValue(regnDtls);
        }
    }
    
    /**
     * Sets (as xml) the "RegnDtls" element
     */
    public void xsetRegnDtls(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text regnDtls)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().find_element_user(REGNDTLS$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max350Text)get_store().add_element_user(REGNDTLS$4);
            }
            target.set(regnDtls);
        }
    }
    
    /**
     * Unsets the "RegnDtls" element
     */
    public void unsetRegnDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REGNDTLS$4, 0);
        }
    }
}
