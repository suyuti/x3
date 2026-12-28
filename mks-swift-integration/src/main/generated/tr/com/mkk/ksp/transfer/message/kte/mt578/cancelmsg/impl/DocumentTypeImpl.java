/*
 * XML Type:  DocumentType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DocumentType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.impl;
/**
 * An XML DocumentType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SCTIESMSGCXLADVC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/CANCELMSG", "SctiesMsgCxlAdvc");
    
    
    /**
     * Gets the "SctiesMsgCxlAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 getSctiesMsgCxlAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03)get_store().find_element_user(SCTIESMSGCXLADVC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SctiesMsgCxlAdvc" element
     */
    public void setSctiesMsgCxlAdvc(tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 sctiesMsgCxlAdvc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03)get_store().find_element_user(SCTIESMSGCXLADVC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03)get_store().add_element_user(SCTIESMSGCXLADVC$0);
            }
            target.set(sctiesMsgCxlAdvc);
        }
    }
    
    /**
     * Appends and returns a new empty "SctiesMsgCxlAdvc" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 addNewSctiesMsgCxlAdvc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.cancelmsg.SecuritiesMessageCancellationAdvice002V03)get_store().add_element_user(SCTIESMSGCXLADVC$0);
            return target;
        }
    }
}
