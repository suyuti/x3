/*
 * XML Type:  ActiveOrHistoricCurrencyAnd13DecimalAmount
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ActiveOrHistoricCurrencyAnd13DecimalAmount(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is an atomic type that is a restriction of x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount.
 */
public class ActiveOrHistoricCurrencyAnd13DecimalAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyAnd13DecimalAmount
{
    private static final long serialVersionUID = 1L;
    
    public ActiveOrHistoricCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected ActiveOrHistoricCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
    {
        super(sType, b);
    }
    
    private static final javax.xml.namespace.QName CCY$0 = 
        new javax.xml.namespace.QName("", "Ccy");
    
    
    /**
     * Gets the "Ccy" attribute
     */
    public java.lang.String getCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ccy" attribute
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
            return target;
        }
    }
    
    /**
     * Sets the "Ccy" attribute
     */
    public void setCcy(java.lang.String ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_attribute_user(CCY$0);
            }
            target.setStringValue(ccy);
        }
    }
    
    /**
     * Sets (as xml) the "Ccy" attribute
     */
    public void xsetCcy(x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.ActiveOrHistoricCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
