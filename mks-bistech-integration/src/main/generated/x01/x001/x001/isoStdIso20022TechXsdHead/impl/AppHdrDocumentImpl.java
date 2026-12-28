/*
 * An XML document type.
 * Localname: AppHdr
 * Namespace: urn:iso:std:iso:20022:tech:xsd:head.001.001.01
 * Java type: x01.x001.x001.isoStdIso20022TechXsdHead.AppHdrDocument
 *
 * Automatically generated - do not modify.
 */
package x01.x001.x001.isoStdIso20022TechXsdHead.impl;
/**
 * A document containing one AppHdr(@urn:iso:std:iso:20022:tech:xsd:head.001.001.01) element.
 *
 * This is a complex type.
 */
public class AppHdrDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x01.x001.x001.isoStdIso20022TechXsdHead.AppHdrDocument
{
    private static final long serialVersionUID = 1L;
    
    public AppHdrDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName APPHDR$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:head.001.001.01", "AppHdr");
    
    
    /**
     * Gets the "AppHdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 getAppHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().find_element_user(APPHDR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AppHdr" element
     */
    public void setAppHdr(x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 appHdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().find_element_user(APPHDR$0, 0);
            if (target == null)
            {
                target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().add_element_user(APPHDR$0);
            }
            target.set(appHdr);
        }
    }
    
    /**
     * Appends and returns a new empty "AppHdr" element
     */
    public x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 addNewAppHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01 target = null;
            target = (x01.x001.x001.isoStdIso20022TechXsdHead.BusinessApplicationHeaderV01)get_store().add_element_user(APPHDR$0);
            return target;
        }
    }
}
