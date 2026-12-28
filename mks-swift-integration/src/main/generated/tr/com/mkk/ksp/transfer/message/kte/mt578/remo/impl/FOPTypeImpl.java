/*
 * XML Type:  FOPType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt578.remo.FOPType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt578.remo.impl;
/**
 * An XML FOPType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO).
 *
 * This is a complex type.
 */
public class FOPTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt578.remo.FOPType
{
    private static final long serialVersionUID = 1L;
    
    public FOPTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HEADER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "Header");
    private static final javax.xml.namespace.QName DOCUMENT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT578/REMO", "Document");
    
    
    /**
     * Gets the "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType getHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType)get_store().find_element_user(HEADER$0, 0);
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
    public void setHeader(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType header)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType)get_store().find_element_user(HEADER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType)get_store().add_element_user(HEADER$0);
            }
            target.set(header);
        }
    }
    
    /**
     * Appends and returns a new empty "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType addNewHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.HeaderType)get_store().add_element_user(HEADER$0);
            return target;
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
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
    public void setDocument(tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType)get_store().add_element_user(DOCUMENT$2);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt578.remo.DocumentType)get_store().add_element_user(DOCUMENT$2);
            return target;
        }
    }
}
