/*
 * An XML document type.
 * Localname: Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:sese.024.001.05
 * Java type: x05.x001.x024.isoStdIso20022TechXsdSese.DocumentDocument
 *
 * Automatically generated - do not modify.
 */
package x05.x001.x024.isoStdIso20022TechXsdSese.impl;
/**
 * A document containing one Document(@urn:iso:std:iso:20022:tech:xsd:sese.024.001.05) element.
 *
 * This is a complex type.
 */
public class DocumentDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x05.x001.x024.isoStdIso20022TechXsdSese.DocumentDocument
{
    private static final long serialVersionUID = 1L;
    
    public DocumentDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:sese.024.001.05", "Document");
    
    
    /**
     * Gets the "Document" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Document getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT$0, 0);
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
    public void setDocument(x05.x001.x024.isoStdIso20022TechXsdSese.Document document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().find_element_user(DOCUMENT$0, 0);
            if (target == null)
            {
                target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT$0);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public x05.x001.x024.isoStdIso20022TechXsdSese.Document addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x05.x001.x024.isoStdIso20022TechXsdSese.Document target = null;
            target = (x05.x001.x024.isoStdIso20022TechXsdSese.Document)get_store().add_element_user(DOCUMENT$0);
            return target;
        }
    }
}
