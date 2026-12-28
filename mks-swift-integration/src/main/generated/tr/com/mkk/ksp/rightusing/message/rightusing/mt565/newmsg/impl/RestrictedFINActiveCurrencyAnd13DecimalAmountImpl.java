/*
 * XML Type:  RestrictedFINActiveCurrencyAnd13DecimalAmount
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML RestrictedFINActiveCurrencyAnd13DecimalAmount(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is an atomic type that is a restriction of tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount.
 */
public class RestrictedFINActiveCurrencyAnd13DecimalAmountImpl extends org.apache.xmlbeans.impl.values.JavaDecimalHolderEx implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINActiveCurrencyAnd13DecimalAmount
{
    private static final long serialVersionUID = 1L;
    
    public RestrictedFINActiveCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType, true);
    }
    
    protected RestrictedFINActiveCurrencyAnd13DecimalAmountImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
    {
        super(sType, b);
    }
    
    private static final javax.xml.namespace.QName CCY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Ccy");
    
    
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode xgetCcy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_attribute_user(CCY$0);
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
    public void xsetCcy(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode ccy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().find_attribute_user(CCY$0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ActiveCurrencyCode)get_store().add_attribute_user(CCY$0);
            }
            target.set(ccy);
        }
    }
}
