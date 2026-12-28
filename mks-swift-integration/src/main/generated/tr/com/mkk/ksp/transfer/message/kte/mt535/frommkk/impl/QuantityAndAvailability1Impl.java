/*
 * XML Type:  QuantityAndAvailability1
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML QuantityAndAvailability1(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class QuantityAndAvailability1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.QuantityAndAvailability1
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAvailability1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Qty");
    private static final javax.xml.namespace.QName AVLBTYIND$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "AvlbtyInd");
    
    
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
     * Gets the "AvlbtyInd" element
     */
    public boolean getAvlbtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AVLBTYIND$2, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AvlbtyInd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator xgetAvlbtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(AVLBTYIND$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AvlbtyInd" element
     */
    public void setAvlbtyInd(boolean avlbtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AVLBTYIND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AVLBTYIND$2);
            }
            target.setBooleanValue(avlbtyInd);
        }
    }
    
    /**
     * Sets (as xml) the "AvlbtyInd" element
     */
    public void xsetAvlbtyInd(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator avlbtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().find_element_user(AVLBTYIND$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.YesNoIndicator)get_store().add_element_user(AVLBTYIND$2);
            }
            target.set(avlbtyInd);
        }
    }
}
