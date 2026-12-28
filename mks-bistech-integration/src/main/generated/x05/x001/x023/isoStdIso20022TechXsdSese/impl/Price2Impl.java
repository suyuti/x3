/*
 * XML Type:  Price2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.Price2
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Price2(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class Price2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.Price2
{
    private static final long serialVersionUID = 1L;
    
    public Price2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Tp");
    private static final javax.xml.namespace.QName VAL$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Val");
    
    
    /**
     * Gets the "Tp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Tp" element
     */
    public void setTp(x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Val" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice getVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Val" element
     */
    public void setVal(x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice val)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            }
            target.set(val);
        }
    }
    
    /**
     * Appends and returns a new empty "Val" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice addNewVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            return target;
        }
    }
}
