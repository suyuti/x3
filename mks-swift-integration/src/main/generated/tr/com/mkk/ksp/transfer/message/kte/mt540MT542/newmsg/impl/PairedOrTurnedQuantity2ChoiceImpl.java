/*
 * XML Type:  PairedOrTurnedQuantity2Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML PairedOrTurnedQuantity2Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class PairedOrTurnedQuantity2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PairedOrTurnedQuantity2Choice
{
    private static final long serialVersionUID = 1L;
    
    public PairedOrTurnedQuantity2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAIRDOFFQTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "PairdOffQty");
    private static final javax.xml.namespace.QName TRNDQTY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TrndQty");
    
    
    /**
     * Gets the "PairdOffQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice getPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(PAIRDOFFQTY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PairdOffQty" element
     */
    public boolean isSetPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAIRDOFFQTY$0) != 0;
        }
    }
    
    /**
     * Sets the "PairdOffQty" element
     */
    public void setPairdOffQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice pairdOffQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(PAIRDOFFQTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(PAIRDOFFQTY$0);
            }
            target.set(pairdOffQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PairdOffQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice addNewPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(PAIRDOFFQTY$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PairdOffQty" element
     */
    public void unsetPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAIRDOFFQTY$0, 0);
        }
    }
    
    /**
     * Gets the "TrndQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice getTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(TRNDQTY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrndQty" element
     */
    public boolean isSetTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNDQTY$2) != 0;
        }
    }
    
    /**
     * Sets the "TrndQty" element
     */
    public void setTrndQty(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice trndQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().find_element_user(TRNDQTY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(TRNDQTY$2);
            }
            target.set(trndQty);
        }
    }
    
    /**
     * Appends and returns a new empty "TrndQty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice addNewTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FinancialInstrumentQuantity15Choice)get_store().add_element_user(TRNDQTY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TrndQty" element
     */
    public void unsetTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNDQTY$2, 0);
        }
    }
}
