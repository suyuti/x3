/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.Document
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x002.isoStdIso20022TechXsdAdmi.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ADMI00200101$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "admi.002.001.01");
    
    
    /**
     * Gets the "admi.002.001.01" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 getAdmi00200101()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101)get_store().find_element_user(ADMI00200101$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "admi.002.001.01" element
     */
    public void setAdmi00200101(x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 admi00200101)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101)get_store().find_element_user(ADMI00200101$0, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101)get_store().add_element_user(ADMI00200101$0);
            }
            target.set(admi00200101);
        }
    }
    
    /**
     * Appends and returns a new empty "admi.002.001.01" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 addNewAdmi00200101()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101 target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Admi00200101)get_store().add_element_user(ADMI00200101$0);
            return target;
        }
    }
}
