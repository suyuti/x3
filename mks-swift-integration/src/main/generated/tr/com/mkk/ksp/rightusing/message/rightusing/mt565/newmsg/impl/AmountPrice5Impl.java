/*
 * XML Type:  AmountPrice5
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML AmountPrice5(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class AmountPrice5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AmountPrice5
{
    private static final long serialVersionUID = 1L;
    
    public AmountPrice5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMTPRICTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AmtPricTp");
    private static final javax.xml.namespace.QName PRICVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PricVal");
    
    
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
}
