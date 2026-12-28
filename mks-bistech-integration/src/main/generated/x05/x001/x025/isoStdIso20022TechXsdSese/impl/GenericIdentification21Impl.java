/*
 * XML Type:  GenericIdentification21
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.025.001.05
 * Java type: x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification21
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x025.isoStdIso20022TechXsdSese.impl;
/**
 * An XML GenericIdentification21(@urn:iso:std:iso:20022:tech:xsd:sese.025.001.05).
 *
 * This is a complex type.
 */
public class GenericIdentification21Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification21
{
    private static final long serialVersionUID = 1L;
    
    public GenericIdentification21Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TP$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Tp");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.025.001.05", "Id");
    
    
    /**
     * Gets the "Tp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(TP$0, 0);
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
    public void setTp(x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().find_element_user(TP$0, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(TP$0);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20 target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.GenericIdentification20)get_store().add_element_user(TP$0);
            return target;
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$2) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text target = null;
            target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (x05.x001.x025.isoStdIso20022TechXsdSese.Max35Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$2, 0);
        }
    }
}
