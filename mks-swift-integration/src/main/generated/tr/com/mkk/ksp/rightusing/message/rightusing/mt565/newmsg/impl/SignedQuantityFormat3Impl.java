/*
 * XML Type:  SignedQuantityFormat3
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML SignedQuantityFormat3(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class SignedQuantityFormat3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SignedQuantityFormat3
{
    private static final long serialVersionUID = 1L;
    
    public SignedQuantityFormat3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRTLNGPOS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "ShrtLngPos");
    private static final javax.xml.namespace.QName QTYCHC$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "QtyChc");
    
    
    /**
     * Gets the "ShrtLngPos" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum getShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ShrtLngPos" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code xgetShrtLngPos()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().find_element_user(SHRTLNGPOS$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ShrtLngPos" element
     */
    public void setShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code.Enum shrtLngPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRTLNGPOS$0);
            }
            target.setEnumValue(shrtLngPos);
        }
    }
    
    /**
     * Sets (as xml) the "ShrtLngPos" element
     */
    public void xsetShrtLngPos(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code shrtLngPos)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().find_element_user(SHRTLNGPOS$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ShortLong1Code)get_store().add_element_user(SHRTLNGPOS$0);
            }
            target.set(shrtLngPos);
        }
    }
    
    /**
     * Gets the "QtyChc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice getQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice)get_store().find_element_user(QTYCHC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "QtyChc" element
     */
    public void setQtyChc(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice qtyChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice)get_store().find_element_user(QTYCHC$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice)get_store().add_element_user(QTYCHC$2);
            }
            target.set(qtyChc);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyChc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice addNewQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice)get_store().add_element_user(QTYCHC$2);
            return target;
        }
    }
}
