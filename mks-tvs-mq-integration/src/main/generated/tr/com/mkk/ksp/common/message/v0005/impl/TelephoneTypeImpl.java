/*
 * XML Type:  TelephoneType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.TelephoneType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML TelephoneType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class TelephoneTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.TelephoneType
{
    private static final long serialVersionUID = 1L;
    
    public TelephoneTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TELEPHONETYPE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "TelephoneType");
    private static final javax.xml.namespace.QName ISCONTACTTELEPHONE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "IsContactTelephone");
    private static final javax.xml.namespace.QName TELEPHONENUMBER$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "TelephoneNumber");
    
    
    /**
     * Gets the "TelephoneType" element
     */
    public java.lang.String getTelephoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TelephoneType" element
     */
    public tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2 xgetTelephoneType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2)get_store().find_element_user(TELEPHONETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TelephoneType" element
     */
    public void setTelephoneType(java.lang.String telephoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TELEPHONETYPE$0);
            }
            target.setStringValue(telephoneType);
        }
    }
    
    /**
     * Sets (as xml) the "TelephoneType" element
     */
    public void xsetTelephoneType(tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2 telephoneType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2)get_store().find_element_user(TELEPHONETYPE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2)get_store().add_element_user(TELEPHONETYPE$0);
            }
            target.set(telephoneType);
        }
    }
    
    /**
     * Gets the "IsContactTelephone" element
     */
    public java.lang.String getIsContactTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTTELEPHONE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsContactTelephone" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsContactTelephone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTTELEPHONE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IsContactTelephone" element
     */
    public void setIsContactTelephone(java.lang.String isContactTelephone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTTELEPHONE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCONTACTTELEPHONE$2);
            }
            target.setStringValue(isContactTelephone);
        }
    }
    
    /**
     * Sets (as xml) the "IsContactTelephone" element
     */
    public void xsetIsContactTelephone(tr.com.mkk.ksp.common.message.v0005.YesNo isContactTelephone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTTELEPHONE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCONTACTTELEPHONE$2);
            }
            target.set(isContactTelephone);
        }
    }
    
    /**
     * Gets the "TelephoneNumber" element
     */
    public java.lang.String getTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONENUMBER$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TelephoneNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetTelephoneNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TELEPHONENUMBER$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TelephoneNumber" element
     */
    public void setTelephoneNumber(java.lang.String telephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TELEPHONENUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TELEPHONENUMBER$4);
            }
            target.setStringValue(telephoneNumber);
        }
    }
    
    /**
     * Sets (as xml) the "TelephoneNumber" element
     */
    public void xsetTelephoneNumber(org.apache.xmlbeans.XmlString telephoneNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TELEPHONENUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TELEPHONENUMBER$4);
            }
            target.set(telephoneNumber);
        }
    }
    /**
     * An XML TelephoneType(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.TelephoneType$TelephoneType2.
     */
    public static class TelephoneTypeImpl2 extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.TelephoneType.TelephoneType2
    {
        private static final long serialVersionUID = 1L;
        
        public TelephoneTypeImpl2(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected TelephoneTypeImpl2(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
