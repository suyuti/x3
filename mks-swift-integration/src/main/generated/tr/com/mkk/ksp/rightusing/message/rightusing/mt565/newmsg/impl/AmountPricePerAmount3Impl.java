/*
 * XML Type:  AmountPricePerAmount3
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML AmountPricePerAmount3(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class AmountPricePerAmount3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPricePerAmount3
{
    private static final long serialVersionUID = 1L;
    
    public AmountPricePerAmount3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMTPRICTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPricTp");
    private static final javax.xml.namespace.QName PRICVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PricVal");
    private static final javax.xml.namespace.QName AMT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Amt");
    
    
    /**
     * Gets the "AmtPricTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code.Enum getAmtPricTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTPRICTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AmtPricTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code xgetAmtPricTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code)get_store().find_element_user(AMTPRICTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AmtPricTp" element
     */
    public void setAmtPricTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code.Enum amtPricTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMTPRICTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMTPRICTP$0);
            }
            target.setEnumValue(amtPricTp);
        }
    }
    
    /**
     * Sets (as xml) the "AmtPricTp" element
     */
    public void xsetAmtPricTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code amtPricTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code)get_store().find_element_user(AMTPRICTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPriceType1Code)get_store().add_element_user(AMTPRICTP$0);
            }
            target.set(amtPricTp);
        }
    }
    
    /**
     * Gets the "PricVal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount getPricVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().find_element_user(PRICVAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PricVal" element
     */
    public void setPricVal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount pricVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().find_element_user(PRICVAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().add_element_user(PRICVAL$2);
            }
            target.set(pricVal);
        }
    }
    
    /**
     * Appends and returns a new empty "PricVal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount addNewPricVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().add_element_user(PRICVAL$2);
            return target;
        }
    }
    
    /**
     * Gets the "Amt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$4);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$4);
            return target;
        }
    }
}
