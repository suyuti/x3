/*
 * XML Type:  Rate2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML Rate2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class Rate2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.Rate2
{
    private static final long serialVersionUID = 1L;
    
    public Rate2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SGN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Sgn");
    private static final javax.xml.namespace.QName RATE$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "Rate");
    
    
    /**
     * Gets the "Sgn" element
     */
    public boolean getSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SGN$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Sgn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator xgetSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator)get_store().find_element_user(SGN$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Sgn" element
     */
    public boolean isSetSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SGN$0) != 0;
        }
    }
    
    /**
     * Sets the "Sgn" element
     */
    public void setSgn(boolean sgn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SGN$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SGN$0);
            }
            target.setBooleanValue(sgn);
        }
    }
    
    /**
     * Sets (as xml) the "Sgn" element
     */
    public void xsetSgn(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator sgn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator)get_store().find_element_user(SGN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PlusOrMinusIndicator)get_store().add_element_user(SGN$0);
            }
            target.set(sgn);
        }
    }
    
    /**
     * Unsets the "Sgn" element
     */
    public void unsetSgn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SGN$0, 0);
        }
    }
    
    /**
     * Gets the "Rate" element
     */
    public java.math.BigDecimal getRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$2, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate)get_store().find_element_user(RATE$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATE$2);
            }
            target.setBigDecimalValue(rate);
        }
    }
    
    /**
     * Sets (as xml) the "Rate" element
     */
    public void xsetRate(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate)get_store().find_element_user(RATE$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.PercentageRate)get_store().add_element_user(RATE$2);
            }
            target.set(rate);
        }
    }
}
