/*
 * XML Type:  MarketIdentification6
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.07
 * Java type: x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6
 *
 * Automatically generated - do not modify.
 */
package x07.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML MarketIdentification6(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.07).
 *
 * This is a complex type.
 */
public class MarketIdentification6Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification6
{
    private static final long serialVersionUID = 1L;
    
    public MarketIdentification6Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Id");
    private static final javax.xml.namespace.QName TP$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.07", "Tp");
    
    
    /**
     * Gets the "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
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
            return get_store().count_elements(ID$0) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketIdentification1Choice)get_store().add_element_user(ID$0);
            return target;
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
            get_store().remove_element(ID$0, 0);
        }
    }
    
    /**
     * Gets the "Tp" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice getTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice)get_store().find_element_user(TP$2, 0);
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
    public void setTp(x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice tp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice)get_store().find_element_user(TP$2, 0);
            if (target == null)
            {
                target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice)get_store().add_element_user(TP$2);
            }
            target.set(tp);
        }
    }
    
    /**
     * Appends and returns a new empty "Tp" element
     */
    public x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice addNewTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice target = null;
            target = (x07.x001.x002.isoStdIso20022TechXsdSemt.MarketType4Choice)get_store().add_element_user(TP$2);
            return target;
        }
    }
}
