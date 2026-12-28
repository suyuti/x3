/*
 * XML Type:  PercentagePrice1
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PercentagePrice1(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PercentagePrice1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentagePrice1
{
    private static final long serialVersionUID = 1L;
    
    public PercentagePrice1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PCTGPRICTP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PctgPricTp");
    private static final javax.xml.namespace.QName PRICVAL$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PricVal");
    
    
    /**
     * Gets the "PctgPricTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code.Enum getPctgPricTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PCTGPRICTP$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PctgPricTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code xgetPctgPricTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code)get_store().find_element_user(PCTGPRICTP$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PctgPricTp" element
     */
    public void setPctgPricTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code.Enum pctgPricTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PCTGPRICTP$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PCTGPRICTP$0);
            }
            target.setEnumValue(pctgPricTp);
        }
    }
    
    /**
     * Sets (as xml) the "PctgPricTp" element
     */
    public void xsetPctgPricTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code pctgPricTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code)get_store().find_element_user(PCTGPRICTP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PriceRateType3Code)get_store().add_element_user(PCTGPRICTP$0);
            }
            target.set(pctgPricTp);
        }
    }
    
    /**
     * Gets the "PricVal" element
     */
    public java.math.BigDecimal getPricVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRICVAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PricVal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate xgetPricVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PRICVAL$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PricVal" element
     */
    public void setPricVal(java.math.BigDecimal pricVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRICVAL$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRICVAL$2);
            }
            target.setBigDecimalValue(pricVal);
        }
    }
    
    /**
     * Sets (as xml) the "PricVal" element
     */
    public void xsetPricVal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate pricVal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().find_element_user(PRICVAL$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PercentageRate)get_store().add_element_user(PRICVAL$2);
            }
            target.set(pricVal);
        }
    }
}
