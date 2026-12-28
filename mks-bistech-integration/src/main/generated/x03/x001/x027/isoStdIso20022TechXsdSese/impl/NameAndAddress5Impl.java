/*
 * XML Type:  NameAndAddress5
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.027.001.03
 * Java type: x03.x001.x027.isoStdIso20022TechXsdSese.NameAndAddress5
 *
 * Automatically generated - do not modify.
 */
package x03.x001.x027.isoStdIso20022TechXsdSese.impl;
/**
 * An XML NameAndAddress5(@urn:iso:std:iso:20022:tech:xsd:sese.027.001.03).
 *
 * This is a complex type.
 */
public class NameAndAddress5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x03.x001.x027.isoStdIso20022TechXsdSese.NameAndAddress5
{
    private static final long serialVersionUID = 1L;
    
    public NameAndAddress5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NM$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Nm");
    private static final javax.xml.namespace.QName ADR$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.027.001.03", "Adr");
    
    
    /**
     * Gets the "Nm" element
     */
    public java.lang.String getNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nm" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text xgetNm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(NM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Nm" element
     */
    public void setNm(java.lang.String nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NM$0);
            }
            target.setStringValue(nm);
        }
    }
    
    /**
     * Sets (as xml) the "Nm" element
     */
    public void xsetNm(x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text nm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text)get_store().find_element_user(NM$0, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.Max350Text)get_store().add_element_user(NM$0);
            }
            target.set(nm);
        }
    }
    
    /**
     * Gets the "Adr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 getAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1)get_store().find_element_user(ADR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Adr" element
     */
    public boolean isSetAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADR$2) != 0;
        }
    }
    
    /**
     * Sets the "Adr" element
     */
    public void setAdr(x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 adr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1)get_store().find_element_user(ADR$2, 0);
            if (target == null)
            {
                target = (x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1)get_store().add_element_user(ADR$2);
            }
            target.set(adr);
        }
    }
    
    /**
     * Appends and returns a new empty "Adr" element
     */
    public x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 addNewAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1 target = null;
            target = (x03.x001.x027.isoStdIso20022TechXsdSese.PostalAddress1)get_store().add_element_user(ADR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Adr" element
     */
    public void unsetAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADR$2, 0);
        }
    }
}
