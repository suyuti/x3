/*
 * XML Type:  QuantityAndAvailability1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityAndAvailability1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML QuantityAndAvailability1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class QuantityAndAvailability1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.QuantityAndAvailability1
{
    private static final long serialVersionUID = 1L;
    
    public QuantityAndAvailability1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Qty");
    private static final javax.xml.namespace.QName AVLBTYIND$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "AvlbtyInd");
    
    
    /**
     * Gets the "Qty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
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
    public void setQty(x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator xgetAvlbtyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(AVLBTYIND$2, 0);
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
    public void xsetAvlbtyInd(x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator avlbtyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().find_element_user(AVLBTYIND$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YesNoIndicator)get_store().add_element_user(AVLBTYIND$2);
            }
            target.set(avlbtyInd);
        }
    }
}
