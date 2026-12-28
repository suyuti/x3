/*
 * XML Type:  BalanceQuantity5Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML BalanceQuantity5Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class BalanceQuantity5ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.BalanceQuantity5Choice
{
    private static final long serialVersionUID = 1L;
    
    public BalanceQuantity5ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Qty");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Prtry");
    
    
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22)get_store().find_element_user(PRTRY$2, 0);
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
    public void setPrtry(x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.GenericIdentification22)get_store().add_element_user(PRTRY$2);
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
}
