/*
 * XML Type:  MessageReference
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi.impl;
/**
 * An XML MessageReference(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01).
 *
 * This is a complex type.
 */
public class MessageReferenceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x002.isoStdIso20022TechXsdAdmi.MessageReference
{
    private static final long serialVersionUID = 1L;
    
    public MessageReferenceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REF$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "Ref");
    
    
    /**
     * Gets the "Ref" element
     */
    public java.lang.String getRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ref" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text xgetRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().find_element_user(REF$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Ref" element
     */
    public void setRef(java.lang.String ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REF$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REF$0);
            }
            target.setStringValue(ref);
        }
    }
    
    /**
     * Sets (as xml) the "Ref" element
     */
    public void xsetRef(x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text ref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().find_element_user(REF$0, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Max35Text)get_store().add_element_user(REF$0);
            }
            target.set(ref);
        }
    }
}
