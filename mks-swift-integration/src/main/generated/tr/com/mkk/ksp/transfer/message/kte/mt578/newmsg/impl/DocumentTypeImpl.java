/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXALLGMTNTFCTN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/NEWMSG", "SctiesSttlmTxAllgmtNtfctn");
    
    
    /**
     * Gets the "SctiesSttlmTxAllgmtNtfctn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 getSctiesSttlmTxAllgmtNtfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03)get_store().find_element_user(SCTIESSTTLMTXALLGMTNTFCTN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmTxAllgmtNtfctn" element
     */
    public void setSctiesSttlmTxAllgmtNtfctn(tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 sctiesSttlmTxAllgmtNtfctn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03)get_store().find_element_user(SCTIESSTTLMTXALLGMTNTFCTN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03)get_store().add_element_user(SCTIESSTTLMTXALLGMTNTFCTN$0);
            }
            target.set(sctiesSttlmTxAllgmtNtfctn);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxAllgmtNtfctn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 addNewSctiesSttlmTxAllgmtNtfctn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.newmsg.SecuritiesSettlementTransactionAllegementNotification002V03)get_store().add_element_user(SCTIESSTTLMTXALLGMTNTFCTN$0);
            return target;
        }
    }
}
