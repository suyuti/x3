/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESBALCTDYRPT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "SctiesBalCtdyRpt");
    
    
    /**
     * Gets the "SctiesBalCtdyRpt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 getSctiesBalCtdyRpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08)get_store().find_element_user(SCTIESBALCTDYRPT$0, 0);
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
    public void setSctiesBalCtdyRpt(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 sctiesBalCtdyRpt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08)get_store().find_element_user(SCTIESBALCTDYRPT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08)get_store().add_element_user(SCTIESBALCTDYRPT$0);
            }
            target.set(sctiesBalCtdyRpt);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesBalCtdyRpt" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 addNewSctiesBalCtdyRpt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.SecuritiesBalanceCustodyReportV08)get_store().add_element_user(SCTIESBALCTDYRPT$0);
            return target;
        }
    }
}
