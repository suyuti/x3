/*
 * XML Type:  SecurityIdentification12Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML SecurityIdentification12Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class SecurityIdentification12ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SecurityIdentification12Choice
{
    private static final long serialVersionUID = 1L;
    
    public SecurityIdentification12ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ISIN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ISIN");
    private static final javax.xml.namespace.QName OTHRID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "OthrId");
    
    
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier xgetISIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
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
    public void xsetISIN(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier isin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier)get_store().find_element_user(ISIN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ISINIdentifier)get_store().add_element_user(ISIN$0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 getOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2)get_store().find_element_user(OTHRID$2, 0);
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
    public void setOthrId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 othrId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2)get_store().find_element_user(OTHRID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2)get_store().add_element_user(OTHRID$2);
            }
            target.set(othrId);
        }
    }
    
    /**
     * Appends and returns a new empty "OthrId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 addNewOthrId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AlternateIdentification2)get_store().add_element_user(OTHRID$2);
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
