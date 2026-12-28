/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXSTSADVC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "SctiesSttlmTxStsAdvc");
    
    
    /**
     * Gets the "SctiesSttlmTxStsAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 getSctiesSttlmTxStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03)get_store().find_element_user(SCTIESSTTLMTXSTSADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxStsAdvc" element
     */
    public void setSctiesSttlmTxStsAdvc(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 sctiesSttlmTxStsAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03)get_store().find_element_user(SCTIESSTTLMTXSTSADVC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03)get_store().add_element_user(SCTIESSTTLMTXSTSADVC$0);
            }
            target.set(sctiesSttlmTxStsAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxStsAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 addNewSctiesSttlmTxStsAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.SecuritiesSettlementTransactionStatusAdvice002V03)get_store().add_element_user(SCTIESSTTLMTXSTSADVC$0);
            return target;
        }
    }
}
