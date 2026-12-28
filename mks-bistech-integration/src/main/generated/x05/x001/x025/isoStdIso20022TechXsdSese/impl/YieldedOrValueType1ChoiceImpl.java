/*
 * XML Type:  YieldedOrValueType1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML YieldedOrValueType1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class YieldedOrValueType1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.YieldedOrValueType1Choice
{
    private static final long serialVersionUID = 1L;
    
    public YieldedOrValueType1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName YLDD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Yldd");
    private static final javax.xml.namespace.QName VALTP$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "ValTp");
    
    
    /**
     * Gets the "Yldd" element
     */
    public boolean getYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "Yldd" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator xgetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(YLDD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Yldd" element
     */
    public boolean isSetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(YLDD$0) != 0;
        }
    }
    
    /**
     * Sets the "Yldd" element
     */
    public void setYldd(boolean yldd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(YLDD$0);
            }
            target.setBooleanValue(yldd);
        }
    }
    
    /**
     * Sets (as xml) the "Yldd" element
     */
    public void xsetYldd(x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator yldd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().find_element_user(YLDD$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.YesNoIndicator)get_store().add_element_user(YLDD$0);
            }
            target.set(yldd);
        }
    }
    
    /**
     * Unsets the "Yldd" element
     */
    public void unsetYldd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(YLDD$0, 0);
        }
    }
    
    /**
     * Gets the "ValTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code.Enum getValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return (x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ValTp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code xgetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code)get_store().find_element_user(VALTP$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ValTp" element
     */
    public boolean isSetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VALTP$2) != 0;
        }
    }
    
    /**
     * Sets the "ValTp" element
     */
    public void setValTp(x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code.Enum valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VALTP$2);
            }
            target.setEnumValue(valTp);
        }
    }
    
    /**
     * Sets (as xml) the "ValTp" element
     */
    public void xsetValTp(x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code valTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code)get_store().find_element_user(VALTP$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.PriceValueType1Code)get_store().add_element_user(VALTP$2);
            }
            target.set(valTp);
        }
    }
    
    /**
     * Unsets the "ValTp" element
     */
    public void unsetValTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VALTP$2, 0);
        }
    }
}
