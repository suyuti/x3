/*
 * XML Type:  InstructedOrQuantityToReceive2Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML InstructedOrQuantityToReceive2Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class InstructedOrQuantityToReceive2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.InstructedOrQuantityToReceive2Choice
{
    private static final long serialVersionUID = 1L;
    
    public InstructedOrQuantityToReceive2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTDQTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "InstdQty");
    private static final javax.xml.namespace.QName QTYTORCV$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "QtyToRcv");
    
    
    /**
     * Gets the "InstdQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice getInstdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().find_element_user(INSTDQTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InstdQty" element
     */
    public boolean isSetInstdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTDQTY$0) != 0;
        }
    }
    
    /**
     * Sets the "InstdQty" element
     */
    public void setInstdQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice instdQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().find_element_user(INSTDQTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().add_element_user(INSTDQTY$0);
            }
            target.set(instdQty);
        }
    }
    
    /**
     * Appends and returns a new empty "InstdQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice addNewInstdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().add_element_user(INSTDQTY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "InstdQty" element
     */
    public void unsetInstdQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTDQTY$0, 0);
        }
    }
    
    /**
     * Gets the "QtyToRcv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice getQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().find_element_user(QTYTORCV$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtyToRcv" element
     */
    public boolean isSetQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTYTORCV$2) != 0;
        }
    }
    
    /**
     * Sets the "QtyToRcv" element
     */
    public void setQtyToRcv(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice qtyToRcv)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().find_element_user(QTYTORCV$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().add_element_user(QTYTORCV$2);
            }
            target.set(qtyToRcv);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyToRcv" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice addNewQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity11Choice)get_store().add_element_user(QTYTORCV$2);
            return target;
        }
    }
    
    /**
     * Unsets the "QtyToRcv" element
     */
    public void unsetQtyToRcv()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTYTORCV$2, 0);
        }
    }
}
