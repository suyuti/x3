/*
 * XML Type:  Quantity8Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML Quantity8Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class Quantity8ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity8Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity8ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTYCHC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "QtyChc");
    private static final javax.xml.namespace.QName PRTRYQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrtryQty");
    
    
    /**
     * Gets the "QtyChc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice getQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice)get_store().find_element_user(QTYCHC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtyChc" element
     */
    public boolean isSetQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTYCHC$0) != 0;
        }
    }
    
    /**
     * Sets the "QtyChc" element
     */
    public void setQtyChc(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice qtyChc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice)get_store().find_element_user(QTYCHC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice)get_store().add_element_user(QTYCHC$0);
            }
            target.set(qtyChc);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyChc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice addNewQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity9Choice)get_store().add_element_user(QTYCHC$0);
            return target;
        }
    }
    
    /**
     * Unsets the "QtyChc" element
     */
    public void unsetQtyChc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTYCHC$0, 0);
        }
    }
    
    /**
     * Gets the "PrtryQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 getPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5)get_store().find_element_user(PRTRYQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrtryQty" element
     */
    public boolean isSetPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "PrtryQty" element
     */
    public void setPrtryQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 prtryQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5)get_store().find_element_user(PRTRYQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5)get_store().add_element_user(PRTRYQTY$2);
            }
            target.set(prtryQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 addNewPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity5)get_store().add_element_user(PRTRYQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrtryQty" element
     */
    public void unsetPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYQTY$2, 0);
        }
    }
}
