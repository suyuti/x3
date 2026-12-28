/*
 * XML Type:  Document
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Document
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML Document(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class DocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Document
{
    private static final long serialVersionUID = 1L;
    
    public DocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMTXINSTR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SctiesSttlmTxInstr");
    
    
    /**
     * Gets the "SctiesSttlmTxInstr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 getSctiesSttlmTxInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01)get_store().find_element_user(SCTIESSTTLMTXINSTR$0, 0);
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
    public void setSctiesSttlmTxInstr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 sctiesSttlmTxInstr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01)get_store().find_element_user(SCTIESSTTLMTXINSTR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01)get_store().add_element_user(SCTIESSTTLMTXINSTR$0);
            }
            target.set(sctiesSttlmTxInstr);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmTxInstr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 addNewSctiesSttlmTxInstr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesSettlementTransactionInstructionV01)get_store().add_element_user(SCTIESSTTLMTXINSTR$0);
            return target;
        }
    }
}
