/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXINSTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "SctiesSttlmTxInstr");
    
    
    /**
     * Gets the "SctiesSttlmTxInstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 getSctiesSttlmTxInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03)get_store().find_element_user(SCTIESSTTLMTXINSTR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxInstr" element
     */
    public void setSctiesSttlmTxInstr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 sctiesSttlmTxInstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03)get_store().find_element_user(SCTIESSTTLMTXINSTR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03)get_store().add_element_user(SCTIESSTTLMTXINSTR$0);
            }
            target.set(sctiesSttlmTxInstr);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxInstr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 addNewSctiesSttlmTxInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.SecuritiesSettlementTransactionInstruction002V03)get_store().add_element_user(SCTIESSTTLMTXINSTR$0);
            return target;
        }
    }
}
