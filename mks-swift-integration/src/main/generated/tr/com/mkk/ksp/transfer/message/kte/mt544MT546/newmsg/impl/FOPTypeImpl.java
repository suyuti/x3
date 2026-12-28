/*
 * XML Type:  FOPType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FOPType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML FOPType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class FOPTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.FOPType
{
    private static final long serialVersionUID = 1L;
    
    public FOPTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HEADER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Header");
    private static final javax.xml.namespace.QName DOCUMENT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Document");
    
    
    /**
     * Gets the "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType getHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType)get_store().find_element_user(HEADER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Header" element
     */
    public void setHeader(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType header)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType)get_store().find_element_user(HEADER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType)get_store().add_element_user(HEADER$0);
            }
            target.set(header);
        }
    }
    
    /**
     * Appends and returns a new empty "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType addNewHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.HeaderType)get_store().add_element_user(HEADER$0);
            return target;
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Document" element
     */
    public void setDocument(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType)get_store().add_element_user(DOCUMENT$2);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.DocumentType)get_store().add_element_user(DOCUMENT$2);
            return target;
        }
    }
}
