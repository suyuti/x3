/*
 * XML Type:  ActiveCurrencyAndAmount
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.020.001.04
 * Java type: x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount
 *
 * Automatically generated - do not modify.
 */
package x04.x001.x020.isoStdIso20022TechXsdSese.impl;
/**
 * An XML ActiveCurrencyAndAmount(@urn:iso:std:iso:20022:tech:xsd:sese.020.001.04).
 *
 * This is an atomic type that is a restriction of x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount.
 */
public class ActiveCurrencyAndAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyAndAmount
{
    private static final long serialVersionUID = 1L;
    
    public ActiveCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected ActiveCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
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
    public x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_attribute_user(CCY$0);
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
    public void xsetCcy(x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode target = null;
            target = (x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (x04.x001.x020.isoStdIso20022TechXsdSese.ActiveCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
