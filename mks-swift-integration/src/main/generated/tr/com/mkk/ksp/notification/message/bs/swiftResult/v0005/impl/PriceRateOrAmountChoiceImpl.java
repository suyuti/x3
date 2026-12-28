/*
 * XML Type:  PriceRateOrAmountChoice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PriceRateOrAmountChoice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PriceRateOrAmountChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PriceRateOrAmountChoice
{
    private static final long serialVersionUID = 1L;
    
    public PriceRateOrAmountChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RATE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Rate");
    private static final javax.xml.namespace.QName AMT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Amt");
    
    
    /**
     * Gets the "Rate" element
     */
    public java.math.BigDecimal getRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Rate" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(RATE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Rate" element
     */
    public boolean isSetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATE$0) != 0;
        }
    }
    
    /**
     * Sets the "Rate" element
     */
    public void setRate(java.math.BigDecimal rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATE$0);
            }
            target.setBigDecimalValue(rate);
        }
    }
    
    /**
     * Sets (as xml) the "Rate" element
     */
    public void xsetRate(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().find_element_user(RATE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PercentageRate)get_store().add_element_user(RATE$0);
            }
            target.set(rate);
        }
    }
    
    /**
     * Unsets the "Rate" element
     */
    public void unsetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATE$0, 0);
        }
    }
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Amt" element
     */
    public boolean isSetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AMT$2) != 0;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$2);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Amt" element
     */
    public void unsetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AMT$2, 0);
        }
    }
}
