/*
 * XML Type:  YieldedOrValueType1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML YieldedOrValueType1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class YieldedOrValueType1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YieldedOrValueType1Choice
{
    private static final long serialVersionUID = 1L;
    
    public YieldedOrValueType1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName YLDD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Yldd");
    private static final javax.xml.namespace.QName VALTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ValTp");
    
    
    /**
     * Gets the "Yldd" element
     */
    public boolean getYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Yldd" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator xgetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(YLDD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Yldd" element
     */
    public boolean isSetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(YLDD$0) != 0;
        }
    }
    
    /**
     * Sets the "Yldd" element
     */
    public void setYldd(boolean yldd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(YLDD$0);
            }
            target.setBooleanValue(yldd);
        }
    }
    
    /**
     * Sets (as xml) the "Yldd" element
     */
    public void xsetYldd(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator yldd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.YesNoIndicator)get_store().add_element_user(YLDD$0);
            }
            target.set(yldd);
        }
    }
    
    /**
     * Unsets the "Yldd" element
     */
    public void unsetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(YLDD$0, 0);
        }
    }
    
    /**
     * Gets the "ValTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code.Enum getValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValTp" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code xgetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code)get_store().find_element_user(VALTP$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValTp" element
     */
    public boolean isSetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALTP$2) != 0;
        }
    }
    
    /**
     * Sets the "ValTp" element
     */
    public void setValTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code.Enum valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALTP$2);
            }
            target.setEnumValue(valTp);
        }
    }
    
    /**
     * Sets (as xml) the "ValTp" element
     */
    public void xsetValTp(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceValueType1Code)get_store().add_element_user(VALTP$2);
            }
            target.set(valTp);
        }
    }
    
    /**
     * Unsets the "ValTp" element
     */
    public void unsetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALTP$2, 0);
        }
    }
}
