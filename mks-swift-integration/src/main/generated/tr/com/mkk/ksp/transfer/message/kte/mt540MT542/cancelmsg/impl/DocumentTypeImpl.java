/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESTXCXLREQ$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "SctiesTxCxlReq");
    
    
    /**
     * Gets the "SctiesTxCxlReq" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 getSctiesTxCxlReq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03)get_store().find_element_user(SCTIESTXCXLREQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesTxCxlReq" element
     */
    public void setSctiesTxCxlReq(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 sctiesTxCxlReq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03)get_store().find_element_user(SCTIESTXCXLREQ$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03)get_store().add_element_user(SCTIESTXCXLREQ$0);
            }
            target.set(sctiesTxCxlReq);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesTxCxlReq" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 addNewSctiesTxCxlReq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.SecuritiesTransactionCancellationRequest002V03)get_store().add_element_user(SCTIESTXCXLREQ$0);
            return target;
        }
    }
}
