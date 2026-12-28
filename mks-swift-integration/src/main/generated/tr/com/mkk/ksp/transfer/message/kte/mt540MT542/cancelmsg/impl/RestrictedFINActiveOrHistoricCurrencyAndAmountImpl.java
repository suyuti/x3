/*
 * XML Type:  RestrictedFINActiveOrHistoricCurrencyAndAmount
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML RestrictedFINActiveOrHistoricCurrencyAndAmount(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount.
 */
public class RestrictedFINActiveOrHistoricCurrencyAndAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINActiveOrHistoricCurrencyAndAmount
{
    private static final long serialVersionUID = 1L;
    
    public RestrictedFINActiveOrHistoricCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected RestrictedFINActiveOrHistoricCurrencyAndAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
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
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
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
    public void xsetCcy(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.ActiveOrHistoricCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
