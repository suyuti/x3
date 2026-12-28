/*
 * An XML document type.
 * Localname: Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.DocumentDocument
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * A document containing one Document(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08) element.
 *
 * This is a complex type.
 */
public class DocumentDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.DocumentDocument
{
    private static final long serialVersionUID = 1L;
    
    public DocumentDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "Document");
    
    
    /**
     * Gets the "Document" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Document getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT$0, 0);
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
    public void setDocument(x08.x001.x002.isoStdIso20022TechXsdSemt.Document document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().find_element_user(DOCUMENT$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT$0);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.Document addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.Document target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.Document)get_store().add_element_user(DOCUMENT$0);
            return target;
        }
    }
}
