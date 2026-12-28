/*
 * XML Type:  PriorityNumeric1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.PriorityNumeric1Choice
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML PriorityNumeric1Choice(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class PriorityNumeric1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.PriorityNumeric1Choice
{
    private static final long serialVersionUID = 1L;
    
    public PriorityNumeric1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NMRC$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Nmrc");
    private static final javax.xml.namespace.QName PRTRY$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Prtry");
    
    
    /**
     * Gets the "Nmrc" element
     */
    public java.lang.String getNmrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NMRC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nmrc" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText xgetNmrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText)get_store().find_element_user(NMRC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nmrc" element
     */
    public boolean isSetNmrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NMRC$0) != 0;
        }
    }
    
    /**
     * Sets the "Nmrc" element
     */
    public void setNmrc(java.lang.String nmrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NMRC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NMRC$0);
            }
            target.setStringValue(nmrc);
        }
    }
    
    /**
     * Sets (as xml) the "Nmrc" element
     */
    public void xsetNmrc(x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText nmrc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText)get_store().find_element_user(NMRC$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Exact4NumericText)get_store().add_element_user(NMRC$0);
            }
            target.set(nmrc);
        }
    }
    
    /**
     * Unsets the "Nmrc" element
     */
    public void unsetNmrc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NMRC$0, 0);
        }
    }
    
    /**
     * Gets the "Prtry" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 getPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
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
    public void setPrtry(x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 prtry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(PRTRY$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(PRTRY$2);
            }
            target.set(prtry);
        }
    }
    
    /**
     * Appends and returns a new empty "Prtry" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 addNewPrtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(PRTRY$2);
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
