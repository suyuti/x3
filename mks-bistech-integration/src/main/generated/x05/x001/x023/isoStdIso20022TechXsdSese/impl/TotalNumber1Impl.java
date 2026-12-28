/*
 * XML Type:  TotalNumber1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML TotalNumber1(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class TotalNumber1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.TotalNumber1
{
    private static final long serialVersionUID = 1L;
    
    public TotalNumber1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURINSTRNB$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "CurInstrNb");
    private static final javax.xml.namespace.QName TTLOFLKDINSTRS$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "TtlOfLkdInstrs");
    
    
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
     * Gets the "TtlOfLkdInstrs" element
     */
    public java.lang.String getTtlOfLkdInstrs()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTLOFLKDINSTRS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TtlOfLkdInstrs" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText xgetTtlOfLkdInstrs()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(TTLOFLKDINSTRS$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TtlOfLkdInstrs" element
     */
    public void setTtlOfLkdInstrs(java.lang.String ttlOfLkdInstrs)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TTLOFLKDINSTRS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TTLOFLKDINSTRS$2);
            }
            target.setStringValue(ttlOfLkdInstrs);
        }
    }
    
    /**
     * Sets (as xml) the "TtlOfLkdInstrs" element
     */
    public void xsetTtlOfLkdInstrs(x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText ttlOfLkdInstrs)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(TTLOFLKDINSTRS$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().add_element_user(TTLOFLKDINSTRS$2);
            }
            target.set(ttlOfLkdInstrs);
        }
    }
}
