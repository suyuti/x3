/*
 * XML Type:  PriceInformation5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PriceInformation5(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class PriceInformation5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.PriceInformation5
{
    private static final long serialVersionUID = 1L;
    
    public PriceInformation5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Tp");
    private static final javax.xml.namespace.QName VAL$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Val");
    private static final javax.xml.namespace.QName VALTP$4 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "ValTp");
    private static final javax.xml.namespace.QName SRCOFPRIC$6 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SrcOfPric");
    private static final javax.xml.namespace.QName QTNDT$8 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "QtnDt");
    
    
    /**
     * Gets the "Tp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice)get_store().find_element_user(TP$0, 0);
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
    public void setTp(x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.TypeOfPrice4Choice)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Val" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice getVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice)get_store().find_element_user(VAL$2, 0);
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
    public void setVal(x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice val)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice)get_store().find_element_user(VAL$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice)get_store().add_element_user(VAL$2);
            }
            target.set(val);
        }
    }
    
    /**
     * Appends and returns a new empty "Val" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice addNewVal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PriceRateOrAmountOrUnknownChoice)get_store().add_element_user(VAL$2);
            return target;
        }
    }
    
    /**
     * Gets the "ValTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice getValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().find_element_user(VALTP$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ValTp" element
     */
    public void setValTp(x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().find_element_user(VALTP$4, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().add_element_user(VALTP$4);
            }
            target.set(valTp);
        }
    }
    
    /**
     * Appends and returns a new empty "ValTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice addNewValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.YieldedOrValueType1Choice)get_store().add_element_user(VALTP$4);
            return target;
        }
    }
    
    /**
     * Gets the "SrcOfPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 getSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6)get_store().find_element_user(SRCOFPRIC$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SrcOfPric" element
     */
    public boolean isSetSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SRCOFPRIC$6) != 0;
        }
    }
    
    /**
     * Sets the "SrcOfPric" element
     */
    public void setSrcOfPric(x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 srcOfPric)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6)get_store().find_element_user(SRCOFPRIC$6, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6)get_store().add_element_user(SRCOFPRIC$6);
            }
            target.set(srcOfPric);
        }
    }
    
    /**
     * Appends and returns a new empty "SrcOfPric" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 addNewSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6)get_store().add_element_user(SRCOFPRIC$6);
            return target;
        }
    }
    
    /**
     * Unsets the "SrcOfPric" element
     */
    public void unsetSrcOfPric()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SRCOFPRIC$6, 0);
        }
    }
    
    /**
     * Gets the "QtnDt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice getQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().find_element_user(QTNDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "QtnDt" element
     */
    public boolean isSetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(QTNDT$8) != 0;
        }
    }
    
    /**
     * Sets the "QtnDt" element
     */
    public void setQtnDt(x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice qtnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().find_element_user(QTNDT$8, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().add_element_user(QTNDT$8);
            }
            target.set(qtnDt);
        }
    }
    
    /**
     * Appends and returns a new empty "QtnDt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice addNewQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.DateAndDateTimeChoice)get_store().add_element_user(QTNDT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "QtnDt" element
     */
    public void unsetQtnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(QTNDT$8, 0);
        }
    }
}
