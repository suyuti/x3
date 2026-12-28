/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESTXCXLREQSTSADVC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "SctiesTxCxlReqStsAdvc");
    
    
    /**
     * Gets the "SctiesTxCxlReqStsAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 getSctiesTxCxlReqStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03)get_store().find_element_user(SCTIESTXCXLREQSTSADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxCxlReqStsAdvc" element
     */
    public void setSctiesTxCxlReqStsAdvc(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 sctiesTxCxlReqStsAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03)get_store().find_element_user(SCTIESTXCXLREQSTSADVC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03)get_store().add_element_user(SCTIESTXCXLREQSTSADVC$0);
            }
            target.set(sctiesTxCxlReqStsAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxCxlReqStsAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 addNewSctiesTxCxlReqStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.SecuritiesTransactionCancellationRequestStatusAdvice002V03)get_store().add_element_user(SCTIESTXCXLREQSTSADVC$0);
            return target;
        }
    }
}
