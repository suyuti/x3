/*
 * An XML document type.
 * Localname: Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:admi.002.001.01
 * Java type: x01.x001.x002.isoStdIso20022TechXsdAdmi.DocumentDocument
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x002.isoStdIso20022TechXsdAdmi.impl;
/**
 * A document containing one Document(@urn:iso:std:iso:20022:tech:xsd:admi.002.001.01) element.
 *
 * This is a complex type.
 */
public class DocumentDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x002.isoStdIso20022TechXsdAdmi.DocumentDocument
{
    private static final long serialVersionUID = 1L;
    
    public DocumentDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:admi.002.001.01", "Document");
    
    
    /**
     * Gets the "Document" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Document getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().find_element_user(DOCUMENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument(x01.x001.x002.isoStdIso20022TechXsdAdmi.Document document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().find_element_user(DOCUMENT$0, 0);
            if (target == null)
            {
                target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().add_element_user(DOCUMENT$0);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x01.x001.x002.isoStdIso20022TechXsdAdmi.Document addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x002.isoStdIso20022TechXsdAdmi.Document target = null;
            target = (x01.x001.x002.isoStdIso20022TechXsdAdmi.Document)get_store().add_element_user(DOCUMENT$0);
            return target;
        }
    }
}
