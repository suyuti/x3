/*
 * XML Type:  FaxType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.FaxType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML FaxType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class FaxTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.FaxType
{
    private static final long serialVersionUID = 1L;
    
    public FaxTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FAXTYPE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "FaxType");
    private static final javax.xml.namespace.QName ISCONTACTFAX$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "IsContactFax");
    private static final javax.xml.namespace.QName FAXNUMBER$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "FaxNumber");
    
    
    /**
     * Gets the "FaxType" element
     */
    public java.lang.String getFaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FaxType" element
     */
    public tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 xgetFaxType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2)get_store().find_element_user(FAXTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FaxType" element
     */
    public void setFaxType(java.lang.String faxType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAXTYPE$0);
            }
            target.setStringValue(faxType);
        }
    }
    
    /**
     * Sets (as xml) the "FaxType" element
     */
    public void xsetFaxType(tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 faxType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2 target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2)get_store().find_element_user(FAXTYPE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2)get_store().add_element_user(FAXTYPE$0);
            }
            target.set(faxType);
        }
    }
    
    /**
     * Gets the "IsContactFax" element
     */
    public java.lang.String getIsContactFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTFAX$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IsContactFax" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsContactFax()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTFAX$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IsContactFax" element
     */
    public void setIsContactFax(java.lang.String isContactFax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTFAX$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCONTACTFAX$2);
            }
            target.setStringValue(isContactFax);
        }
    }
    
    /**
     * Sets (as xml) the "IsContactFax" element
     */
    public void xsetIsContactFax(tr.com.mkk.ksp.common.message.v0005.YesNo isContactFax)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTFAX$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCONTACTFAX$2);
            }
            target.set(isContactFax);
        }
    }
    
    /**
     * Gets the "FaxNumber" element
     */
    public java.lang.String getFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNUMBER$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FaxNumber" element
     */
    public org.apache.xmlbeans.XmlString xgetFaxNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FAXNUMBER$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FaxNumber" element
     */
    public void setFaxNumber(java.lang.String faxNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FAXNUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FAXNUMBER$4);
            }
            target.setStringValue(faxNumber);
        }
    }
    
    /**
     * Sets (as xml) the "FaxNumber" element
     */
    public void xsetFaxNumber(org.apache.xmlbeans.XmlString faxNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FAXNUMBER$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FAXNUMBER$4);
            }
            target.set(faxNumber);
        }
    }
    /**
     * An XML FaxType(@http://ksp.mkk.com.tr/common/message/v0_005).
     *
     * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.FaxType$FaxType2.
     */
    public static class FaxTypeImpl2 extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.common.message.v0005.FaxType.FaxType2
    {
        private static final long serialVersionUID = 1L;
        
        public FaxTypeImpl2(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FaxTypeImpl2(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
