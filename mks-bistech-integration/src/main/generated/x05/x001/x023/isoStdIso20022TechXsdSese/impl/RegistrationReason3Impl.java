/*
 * XML Type:  RegistrationReason3
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.023.001.05
 * Java type: x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x023.isoStdIso20022TechXsdSese.impl;
/**
 * An XML RegistrationReason3(@urn:iso:std:iso:20022:tech:xsd:sese.023.001.05).
 *
 * This is a complex type.
 */
public class RegistrationReason3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x023.isoStdIso20022TechXsdSese.RegistrationReason3
{
    private static final long serialVersionUID = 1L;
    
    public RegistrationReason3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "Cd");
    private static final javax.xml.namespace.QName ADDTLINF$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.023.001.05", "AddtlInf");
    
    
    /**
     * Gets the "Cd" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Registration7Choice)get_store().add_element_user(CD$0);
            return target;
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public java.lang.String getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlInf" element
     */
    public x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text xgetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLINF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlInf" element
     */
    public boolean isSetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLINF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(java.lang.String addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLINF$2);
            }
            target.setStringValue(addtlInf);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlInf" element
     */
    public void xsetAddtlInf(x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text target = null;
            target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().find_element_user(ADDTLINF$2, 0);
            if (target == null)
            {
                target = (x05.x001.x023.isoStdIso20022TechXsdSese.Max210Text)get_store().add_element_user(ADDTLINF$2);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Unsets the "AddtlInf" element
     */
    public void unsetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLINF$2, 0);
        }
    }
}
