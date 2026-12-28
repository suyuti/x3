/*
 * XML Type:  RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmount
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmount
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmount(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmount.
 */
public class RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmount
{
    private static final long serialVersionUID = 1L;
    
    public RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected RestrictedFINActiveOrHistoricCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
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
    public void xsetCcy(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.ActiveOrHistoricCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
