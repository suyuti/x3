/*
 * XML Type:  SafekeepingPlaceTypeAndAnyBICIdentifier1
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML SafekeepingPlaceTypeAndAnyBICIdentifier1(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class SafekeepingPlaceTypeAndAnyBICIdentifier1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceTypeAndAnyBICIdentifier1
{
    private static final long serialVersionUID = 1L;
    
    public SafekeepingPlaceTypeAndAnyBICIdentifier1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGPLCTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SfkpgPlcTp");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    
    
    /**
     * Gets the "SfkpgPlcTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code.Enum getSfkpgPlcTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "SfkpgPlcTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code xgetSfkpgPlcTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SfkpgPlcTp" element
     */
    public void setSfkpgPlcTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code.Enum sfkpgPlcTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SFKPGPLCTP$0);
            }
            target.setEnumValue(sfkpgPlcTp);
        }
    }
    
    /**
     * Sets (as xml) the "SfkpgPlcTp" element
     */
    public void xsetSfkpgPlcTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code sfkpgPlcTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code)get_store().find_element_user(SFKPGPLCTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlace1Code)get_store().add_element_user(SFKPGPLCTP$0);
            }
            target.set(sfkpgPlcTp);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().find_element_user(ID$2, 0);
            return target;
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
    public void xsetId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
