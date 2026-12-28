/*
 * XML Type:  IdentificationSource1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.IdentificationSource1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML IdentificationSource1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class IdentificationSource1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.IdentificationSource1Choice
{
    private static final long serialVersionUID = 1L;
    
    public IdentificationSource1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DMST$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Dmst");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Prtry");
    
    
    /**
     * Gets the "Dmst" element
     */
    public java.lang.String getDmst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DMST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Dmst" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode xgetDmst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().find_element_user(DMST$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Dmst" element
     */
    public boolean isSetDmst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DMST$0) != 0;
        }
    }
    
    /**
     * Sets the "Dmst" element
     */
    public void setDmst(java.lang.String dmst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DMST$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DMST$0);
            }
            target.setStringValue(dmst);
        }
    }
    
    /**
     * Sets (as xml) the "Dmst" element
     */
    public void xsetDmst(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode dmst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().find_element_user(DMST$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CountryCode)get_store().add_element_user(DMST$0);
            }
            target.set(dmst);
        }
    }
    
    /**
     * Unsets the "Dmst" element
     */
    public void unsetDmst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DMST$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public java.lang.String getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Prtry" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(PRTRY$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(java.lang.String prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRTRY$2);
            }
            target.setStringValue(prtry);
        }
    }
    
    /**
     * Sets (as xml) the "Prtry" element
     */
    public void xsetPrtry(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$2, 0);
        }
    }
}
