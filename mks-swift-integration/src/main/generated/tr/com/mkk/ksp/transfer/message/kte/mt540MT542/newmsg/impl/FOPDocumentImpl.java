/*
 * An XML document type.
 * Localname: FOP
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * A document containing one FOP(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG) element.
 *
 * This is a complex type.
 */
public class FOPDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPDocument
{
    private static final long serialVersionUID = 1L;
    
    public FOPDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FOP$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "FOP");
    
    
    /**
     * Gets the "FOP" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType getFOP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType)get_store().find_element_user(FOP$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FOP" element
     */
    public void setFOP(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType fop)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType)get_store().find_element_user(FOP$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType)get_store().add_element_user(FOP$0);
            }
            target.set(fop);
        }
    }
    
    /**
     * Appends and returns a new empty "FOP" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType addNewFOP()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.FOPType)get_store().add_element_user(FOP$0);
            return target;
        }
    }
}
