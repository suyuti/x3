/*
 * XML Type:  Balance4
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML Balance4(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class Balance4Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.Balance4
{
    private static final long serialVersionUID = 1L;
    
    public Balance4Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRTLNGIND$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "ShrtLngInd");
    private static final javax.xml.namespace.QName QTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Qty");
    
    
    /**
     * Gets the "ShrtLngInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code.Enum getShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShrtLngInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code xgetShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code)get_store().find_element_user(SHRTLNGIND$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ShrtLngInd" element
     */
    public boolean isSetShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHRTLNGIND$0) != 0;
        }
    }
    
    /**
     * Sets the "ShrtLngInd" element
     */
    public void setShrtLngInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code.Enum shrtLngInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRTLNGIND$0);
            }
            target.setEnumValue(shrtLngInd);
        }
    }
    
    /**
     * Sets (as xml) the "ShrtLngInd" element
     */
    public void xsetShrtLngInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code shrtLngInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code)get_store().find_element_user(SHRTLNGIND$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.ShortLong1Code)get_store().add_element_user(SHRTLNGIND$0);
            }
            target.set(shrtLngInd);
        }
    }
    
    /**
     * Unsets the "ShrtLngInd" element
     */
    public void unsetShrtLngInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHRTLNGIND$0, 0);
        }
    }
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice)get_store().find_element_user(QTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice)get_store().add_element_user(QTY$2);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.BalanceQuantity4Choice)get_store().add_element_user(QTY$2);
            return target;
        }
    }
}
