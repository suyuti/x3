/*
 * XML Type:  PairedOrTurnedQuantity1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PairedOrTurnedQuantity1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class PairedOrTurnedQuantity1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.PairedOrTurnedQuantity1Choice
{
    private static final long serialVersionUID = 1L;
    
    public PairedOrTurnedQuantity1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAIRDOFFQTY$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "PairdOffQty");
    private static final javax.xml.namespace.QName TRNDQTY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TrndQty");
    
    
    /**
     * Gets the "PairdOffQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(PAIRDOFFQTY$0, 0);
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
    public void setPairdOffQty(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice pairdOffQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(PAIRDOFFQTY$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(PAIRDOFFQTY$0);
            }
            target.set(pairdOffQty);
        }
    }
    
    /**
     * Appends and returns a new empty "PairdOffQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewPairdOffQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(PAIRDOFFQTY$0);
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
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice getTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(TRNDQTY$2, 0);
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
    public void setTrndQty(x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice trndQty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().find_element_user(TRNDQTY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(TRNDQTY$2);
            }
            target.set(trndQty);
        }
    }
    
    /**
     * Appends and returns a new empty "TrndQty" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice addNewTrndQty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.FinancialInstrumentQuantity1Choice)get_store().add_element_user(TRNDQTY$2);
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
