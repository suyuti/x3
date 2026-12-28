/*
 * XML Type:  NumberCount1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML NumberCount1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class NumberCount1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.NumberCount1Choice
{
    private static final long serialVersionUID = 1L;
    
    public NumberCount1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURINSTRNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CurInstrNb");
    private static final javax.xml.namespace.QName TTLNB$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TtlNb");
    
    
    /**
     * Gets the "CurInstrNb" element
     */
    public java.lang.String getCurInstrNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURINSTRNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurInstrNb" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText xgetCurInstrNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(CURINSTRNB$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CurInstrNb" element
     */
    public boolean isSetCurInstrNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURINSTRNB$0) != 0;
        }
    }
    
    /**
     * Sets the "CurInstrNb" element
     */
    public void setCurInstrNb(java.lang.String curInstrNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURINSTRNB$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURINSTRNB$0);
            }
            target.setStringValue(curInstrNb);
        }
    }
    
    /**
     * Sets (as xml) the "CurInstrNb" element
     */
    public void xsetCurInstrNb(x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText curInstrNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(CURINSTRNB$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().add_element_user(CURINSTRNB$0);
            }
            target.set(curInstrNb);
        }
    }
    
    /**
     * Unsets the "CurInstrNb" element
     */
    public void unsetCurInstrNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURINSTRNB$0, 0);
        }
    }
    
    /**
     * Gets the "TtlNb" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 getTtlNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1)get_store().find_element_user(TTLNB$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TtlNb" element
     */
    public boolean isSetTtlNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TTLNB$2) != 0;
        }
    }
    
    /**
     * Sets the "TtlNb" element
     */
    public void setTtlNb(x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 ttlNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1)get_store().find_element_user(TTLNB$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1)get_store().add_element_user(TTLNB$2);
            }
            target.set(ttlNb);
        }
    }
    
    /**
     * Appends and returns a new empty "TtlNb" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 addNewTtlNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1)get_store().add_element_user(TTLNB$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TtlNb" element
     */
    public void unsetTtlNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TTLNB$2, 0);
        }
    }
}
