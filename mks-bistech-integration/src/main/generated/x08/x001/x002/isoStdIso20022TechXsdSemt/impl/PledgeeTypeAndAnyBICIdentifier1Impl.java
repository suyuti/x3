/*
 * XML Type:  PledgeeTypeAndAnyBICIdentifier1
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML PledgeeTypeAndAnyBICIdentifier1(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class PledgeeTypeAndAnyBICIdentifier1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeTypeAndAnyBICIdentifier1
{
    private static final long serialVersionUID = 1L;
    
    public PledgeeTypeAndAnyBICIdentifier1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Id");
    private static final javax.xml.namespace.QName PLDGEETP$2 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "PldgeeTp");
    
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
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
    public x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ID$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.AnyBICIdentifier)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "PldgeeTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code.Enum getPldgeeTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                return null;
            }
            return (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PldgeeTp" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code xgetPldgeeTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code)get_store().find_element_user(PLDGEETP$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PldgeeTp" element
     */
    public void setPldgeeTp(x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code.Enum pldgeeTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLDGEETP$2);
            }
            target.setEnumValue(pldgeeTp);
        }
    }
    
    /**
     * Sets (as xml) the "PldgeeTp" element
     */
    public void xsetPldgeeTp(x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code pldgeeTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code)get_store().find_element_user(PLDGEETP$2, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.PledgeeType1Code)get_store().add_element_user(PLDGEETP$2);
            }
            target.set(pldgeeTp);
        }
    }
}
