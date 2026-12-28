/*
 * XML Type:  Number2Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.Number2Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML Number2Choice(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class Number2ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.Number2Choice
{
    private static final long serialVersionUID = 1L;
    
    public Number2ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SHRT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Shrt");
    private static final javax.xml.namespace.QName LNG$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Lng");
    
    
    /**
     * Gets the "Shrt" element
     */
    public java.lang.String getShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Shrt" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText xgetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Shrt" element
     */
    public boolean isSetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SHRT$0) != 0;
        }
    }
    
    /**
     * Sets the "Shrt" element
     */
    public void setShrt(java.lang.String shrt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SHRT$0);
            }
            target.setStringValue(shrt);
        }
    }
    
    /**
     * Sets (as xml) the "Shrt" element
     */
    public void xsetShrt(x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText shrt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().find_element_user(SHRT$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Exact3NumericText)get_store().add_element_user(SHRT$0);
            }
            target.set(shrt);
        }
    }
    
    /**
     * Unsets the "Shrt" element
     */
    public void unsetShrt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SHRT$0, 0);
        }
    }
    
    /**
     * Gets the "Lng" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 getLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Lng" element
     */
    public boolean isSetLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LNG$2) != 0;
        }
    }
    
    /**
     * Sets the "Lng" element
     */
    public void setLng(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 lng)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1)get_store().find_element_user(LNG$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1)get_store().add_element_user(LNG$2);
            }
            target.set(lng);
        }
    }
    
    /**
     * Appends and returns a new empty "Lng" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 addNewLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification1)get_store().add_element_user(LNG$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Lng" element
     */
    public void unsetLng()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LNG$2, 0);
        }
    }
}
