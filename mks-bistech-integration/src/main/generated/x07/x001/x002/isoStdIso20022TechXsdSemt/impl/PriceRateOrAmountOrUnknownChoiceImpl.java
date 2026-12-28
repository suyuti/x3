/*
 * XML Type:  PriceRateOrAmountOrUnknownChoice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PriceRateOrAmountOrUnknownChoice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class PriceRateOrAmountOrUnknownChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice
{
    private static final long serialVersionUID = 1L;
    
    public PriceRateOrAmountOrUnknownChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RATE$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Rate");
    private static final javax.xml.namespace.QName AMT$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Amt");
    private static final javax.xml.namespace.QName UKNWNIND$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "UknwnInd");
    
    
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate)get_store().find_element_user(RATE$0, 0);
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
    public void xsetRate(x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate)get_store().find_element_user(RATE$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.PercentageRate)get_store().add_element_user(RATE$0);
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$2, 0);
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
    public void setAmt(x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().find_element_user(AMT$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$2);
            }
            target.set(amt);
        }
    }
    
    /**
     * Appends and returns a new empty "Amt" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount addNewAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAnd13DecimalAmount)get_store().add_element_user(AMT$2);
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
    
    /**
     * Gets the "UknwnInd" element
     */
    public boolean getUknwnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UKNWNIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "UknwnInd" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator xgetUknwnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(UKNWNIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "UknwnInd" element
     */
    public boolean isSetUknwnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UKNWNIND$4) != 0;
        }
    }
    
    /**
     * Sets the "UknwnInd" element
     */
    public void setUknwnInd(boolean uknwnInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UKNWNIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UKNWNIND$4);
            }
            target.setBooleanValue(uknwnInd);
        }
    }
    
    /**
     * Sets (as xml) the "UknwnInd" element
     */
    public void xsetUknwnInd(x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator uknwnInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(UKNWNIND$4, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().add_element_user(UKNWNIND$4);
            }
            target.set(uknwnInd);
        }
    }
    
    /**
     * Unsets the "UknwnInd" element
     */
    public void unsetUknwnInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UKNWNIND$4, 0);
        }
    }
}
