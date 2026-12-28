/*
 * XML Type:  Price2
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.Price2
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Price2(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class Price2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.Price2
{
    private static final long serialVersionUID = 1L;
    
    public Price2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Tp");
    private static final javax.xml.namespace.QName VAL$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Val");
    
    
    /**
     * Gets the "Tp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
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
    public void setTp(x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Val" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice getVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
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
    public void setVal(x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice val)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            }
            target.set(val);
        }
    }
    
    /**
     * Appends and returns a new empty "Val" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice addNewVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountChoice)get_store().add_element_user(VAL$2);
            return target;
        }
    }
}
