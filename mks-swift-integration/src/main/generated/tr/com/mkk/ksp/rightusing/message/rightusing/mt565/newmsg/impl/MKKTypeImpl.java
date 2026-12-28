/*
 * XML Type:  MKKType
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML MKKType(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class MKKTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType
{
    private static final long serialVersionUID = 1L;
    
    public MKKTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HEADER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Header");
    private static final javax.xml.namespace.QName DOCUMENT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Document");
    
    
    /**
     * Gets the "Header" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType getHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType)get_store().find_element_user(HEADER$0, 0);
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
    public void setHeader(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType header)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType)get_store().find_element_user(HEADER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType)get_store().add_element_user(HEADER$0);
            }
            target.set(header);
        }
    }
    
    /**
     * Appends and returns a new empty "Header" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType addNewHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.HeaderType)get_store().add_element_user(HEADER$0);
            return target;
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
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
    public void setDocument(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType)get_store().add_element_user(DOCUMENT$2);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentType)get_store().add_element_user(DOCUMENT$2);
            return target;
        }
    }
}
