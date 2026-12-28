/*
 * XML Type:  Document
 * Namespace: urn:iso:std:iso:20022:tech:xsd:semt.002.001.08
 * Java type: x08.x001.x002.isoStdIso20022TechXsdSemt.Document
 *
 * Automatically generated - do not modify.
 */
package x08.x001.x002.isoStdIso20022TechXsdSemt.impl;
/**
 * An XML Document(@urn:iso:std:iso:20022:tech:xsd:semt.002.001.08).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements x08.x001.x002.isoStdIso20022TechXsdSemt.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESBALCTDYRPT$0 = 
        new javax.xml.namespace.QName("urn:iso:std:iso:20022:tech:xsd:semt.002.001.08", "SctiesBalCtdyRpt");
    
    
    /**
     * Gets the "SctiesBalCtdyRpt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 getSctiesBalCtdyRpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08)get_store().find_element_user(SCTIESBALCTDYRPT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesBalCtdyRpt" element
     */
    public void setSctiesBalCtdyRpt(x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 sctiesBalCtdyRpt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08)get_store().find_element_user(SCTIESBALCTDYRPT$0, 0);
            if (target == null)
            {
                target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08)get_store().add_element_user(SCTIESBALCTDYRPT$0);
            }
            target.set(sctiesBalCtdyRpt);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesBalCtdyRpt" element
     */
    public x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 addNewSctiesBalCtdyRpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08 target = null;
            target = (x08.x001.x002.isoStdIso20022TechXsdSemt.SecuritiesBalanceCustodyReportV08)get_store().add_element_user(SCTIESBALCTDYRPT$0);
            return target;
        }
    }
}
