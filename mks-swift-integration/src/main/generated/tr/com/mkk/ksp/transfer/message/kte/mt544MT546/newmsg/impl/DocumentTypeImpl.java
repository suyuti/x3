/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXCONF$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SctiesSttlmTxConf");
    
    
    /**
     * Gets the "SctiesSttlmTxConf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 getSctiesSttlmTxConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03)get_store().find_element_user(SCTIESSTTLMTXCONF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxConf" element
     */
    public void setSctiesSttlmTxConf(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 sctiesSttlmTxConf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03)get_store().find_element_user(SCTIESSTTLMTXCONF$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03)get_store().add_element_user(SCTIESSTTLMTXCONF$0);
            }
            target.set(sctiesSttlmTxConf);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxConf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 addNewSctiesSttlmTxConf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.SecuritiesSettlementTransactionConfirmation002V03)get_store().add_element_user(SCTIESSTTLMTXCONF$0);
            return target;
        }
    }
}
