/*
 * XML Type:  SecuritySecondSessionPrice
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.SecuritySecondSessionPrice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML SecuritySecondSessionPrice(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.common.message.v0005.SecuritySecondSessionPrice.
 */
public class SecuritySecondSessionPriceImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.common.message.v0005.SecuritySecondSessionPrice
{
    private static final long serialVersionUID = 1L;
    
    public SecuritySecondSessionPriceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected SecuritySecondSessionPriceImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
    {
        super(sType, b);
    }
    
    private static final javax.xml.namespace.QName CURRENCY$0 = 
        new javax.xml.namespace.QName("", "Currency");
    
    
    /**
     * Gets the "Currency" attribute
     */
    public java.lang.String getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(CURRENCY$0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_default_attribute_value(CURRENCY$0);
            }
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Currency" attribute
     */
    public tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_attribute_user(CURRENCY$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_default_attribute_value(CURRENCY$0);
            }
            return target;
        }
    }
    
    /**
     * True if has "Currency" attribute
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().find_attribute_user(CURRENCY$0) != null;
        }
    }
    
    /**
     * Sets the "Currency" attribute
     */
    public void setCurrency(java.lang.String currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(CURRENCY$0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(CURRENCY$0);
            }
            target.setStringValue(currency);
        }
    }
    
    /**
     * Sets (as xml) the "Currency" attribute
     */
    public void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CurrencyCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().find_attribute_user(CURRENCY$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CurrencyCode)get_store().add_attribute_user(CURRENCY$0);
            }
            target.set(currency);
        }
    }
    
    /**
     * Unsets the "Currency" attribute
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_attribute(CURRENCY$0);
        }
    }
}
