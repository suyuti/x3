/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.remo.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESSTTLMALLGMTRMVLADVC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "SctiesSttlmAllgmtRmvlAdvc");
    
    
    /**
     * Gets the "SctiesSttlmAllgmtRmvlAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 getSctiesSttlmAllgmtRmvlAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03)get_store().find_element_user(SCTIESSTTLMALLGMTRMVLADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesSttlmAllgmtRmvlAdvc" element
     */
    public void setSctiesSttlmAllgmtRmvlAdvc(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 sctiesSttlmAllgmtRmvlAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03)get_store().find_element_user(SCTIESSTTLMALLGMTRMVLADVC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03)get_store().add_element_user(SCTIESSTTLMALLGMTRMVLADVC$0);
            }
            target.set(sctiesSttlmAllgmtRmvlAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesSttlmAllgmtRmvlAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 addNewSctiesSttlmAllgmtRmvlAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.SecuritiesSettlementAllegementRemovalAdvice002V03)get_store().add_element_user(SCTIESSTTLMALLGMTRMVLADVC$0);
            return target;
        }
    }
}
