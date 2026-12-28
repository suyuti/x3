/*
 * XML Type:  Quantity6Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.Quantity6Choice
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Quantity6Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class Quantity6ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.Quantity6Choice
{
    private static final long serialVersionUID = 1L;
    
    public Quantity6ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName QTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Qty");
    private static final javax.xml.namespace.QName ORGNLANDCURFACE$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "OrgnlAndCurFace");
    
    
    /**
     * Gets the "Qty" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice getQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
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
    public void setQty(x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice qty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().find_element_user(QTY$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
            }
            target.set(qty);
        }
    }
    
    /**
     * Appends and returns a new empty "Qty" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice addNewQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.FinancialInstrumentQuantity1Choice)get_store().add_element_user(QTY$0);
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
     * Gets the "OrgnlAndCurFace" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 getOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1)get_store().find_element_user(ORGNLANDCURFACE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgnlAndCurFace" element
     */
    public boolean isSetOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGNLANDCURFACE$2) != 0;
        }
    }
    
    /**
     * Sets the "OrgnlAndCurFace" element
     */
    public void setOrgnlAndCurFace(x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 orgnlAndCurFace)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1)get_store().find_element_user(ORGNLANDCURFACE$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1)get_store().add_element_user(ORGNLANDCURFACE$2);
            }
            target.set(orgnlAndCurFace);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgnlAndCurFace" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 addNewOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1 target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.OriginalAndCurrentQuantities1)get_store().add_element_user(ORGNLANDCURFACE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgnlAndCurFace" element
     */
    public void unsetOrgnlAndCurFace()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGNLANDCURFACE$2, 0);
        }
    }
}
