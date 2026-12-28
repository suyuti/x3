/*
 * XML Type:  MarketIdentification1Choice
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML MarketIdentification1Choice(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class MarketIdentification1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice
{
    private static final long serialVersionUID = 1L;
    
    public MarketIdentification1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKTIDRCD$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "MktIdrCd");
    private static final javax.xml.namespace.QName DESC$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Desc");
    
    
    /**
     * Gets the "MktIdrCd" element
     */
    public java.lang.String getMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MktIdrCd" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier xgetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier)get_store().find_element_user(MKTIDRCD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "MktIdrCd" element
     */
    public boolean isSetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MKTIDRCD$0) != 0;
        }
    }
    
    /**
     * Sets the "MktIdrCd" element
     */
    public void setMktIdrCd(java.lang.String mktIdrCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKTIDRCD$0);
            }
            target.setStringValue(mktIdrCd);
        }
    }
    
    /**
     * Sets (as xml) the "MktIdrCd" element
     */
    public void xsetMktIdrCd(x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier mktIdrCd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier)get_store().find_element_user(MKTIDRCD$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MICIdentifier)get_store().add_element_user(MKTIDRCD$0);
            }
            target.set(mktIdrCd);
        }
    }
    
    /**
     * Unsets the "MktIdrCd" element
     */
    public void unsetMktIdrCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MKTIDRCD$0, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(DESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$2) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$2);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().find_element_user(DESC$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.Max35Text)get_store().add_element_user(DESC$2);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$2, 0);
        }
    }
}
