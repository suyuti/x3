/*
 * XML Type:  SubBalanceQuantity3Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML SubBalanceQuantity3Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class SubBalanceQuantity3ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SubBalanceQuantity3Choice
{
    private static final long serialVersionUID = 1L;
    
    public SubBalanceQuantity3ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Qty");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Prtry");
    private static final javax.xml.namespace.QName QTYANDAVLBTY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "QtyAndAvlbty");
    
    
    /**
     * Gets the "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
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
    public void setQty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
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
     * Gets the "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Prtry" element
     */
    public boolean isSetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRY$2) != 0;
        }
    }
    
    /**
     * Sets the "Prtry" element
     */
    public void setPrtry(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.GenericIdentification22)get_store().add_element_user(PRTRY$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Prtry" element
     */
    public void unsetPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRY$2, 0);
        }
    }
    
    /**
     * Gets the "QtyAndAvlbty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 getQtyAndAvlbty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1)get_store().find_element_user(QTYANDAVLBTY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtyAndAvlbty" element
     */
    public boolean isSetQtyAndAvlbty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTYANDAVLBTY$4) != 0;
        }
    }
    
    /**
     * Sets the "QtyAndAvlbty" element
     */
    public void setQtyAndAvlbty(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 qtyAndAvlbty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1)get_store().find_element_user(QTYANDAVLBTY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1)get_store().add_element_user(QTYANDAVLBTY$4);
            }
            target.set(qtyAndAvlbty);
        }
    }
    
    /**
     * Appends and returns a new empty "QtyAndAvlbty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 addNewQtyAndAvlbty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1)get_store().add_element_user(QTYANDAVLBTY$4);
            return target;
        }
    }
    
    /**
     * Unsets the "QtyAndAvlbty" element
     */
    public void unsetQtyAndAvlbty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTYANDAVLBTY$4, 0);
        }
    }
}
