/*
 * XML Type:  Quantity7Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML Quantity7Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class Quantity7ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.Quantity7Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity7ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Qty");
    private static final javax.xml.namespace.QName PRTRYQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrtryQty");
    
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Qty" element
     */
    public boolean isSetQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTY$0) != 0;
        }
    }
    
    /**
     * Sets the "Qty" element
     */
    public void setQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(QTY$0);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(QTY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Qty" element
     */
    public void unsetQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTY$0, 0);
        }
    }
    
    /**
     * Gets the "PrtryQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 getPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4)get_store().find_element_user(PRTRYQTY$2, 0);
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
    public void setPrtryQty(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 prtryQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4)get_store().find_element_user(PRTRYQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4)get_store().add_element_user(PRTRYQTY$2);
            }
            target.set(prtryQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryQty" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 addNewPrtryQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProprietaryQuantity4)get_store().add_element_user(PRTRYQTY$2);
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
