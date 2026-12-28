/*
 * XML Type:  ActiveOrHistoricCurrencyAndAmount
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML ActiveOrHistoricCurrencyAndAmount(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is an atomic type that is a restriction of x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount.
 */
public class ActiveOrHistoricCurrencyAndAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyAndAmount
{
    private static final long serialVersionUID = 1L;
    
    public ActiveOrHistoricCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected ActiveOrHistoricCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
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
    public x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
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
    public void xsetCcy(x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.ActiveOrHistoricCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
