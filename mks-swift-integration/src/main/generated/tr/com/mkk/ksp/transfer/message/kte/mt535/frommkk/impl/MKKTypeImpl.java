/*
 * XML Type:  MKKType
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * An XML MKKType(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK).
 *
 * This is a complex type.
 */
public class MKKTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType
{
    private static final long serialVersionUID = 1L;
    
    public MKKTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HEADER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Header");
    private static final javax.xml.namespace.QName DOCUMENT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "Document");
    
    
    /**
     * Gets the "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType getHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType)get_store().find_element_user(HEADER$0, 0);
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
    public void setHeader(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType header)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType)get_store().find_element_user(HEADER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType)get_store().add_element_user(HEADER$0);
            }
            target.set(header);
        }
    }
    
    /**
     * Appends and returns a new empty "Header" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType addNewHeader()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.HeaderType)get_store().add_element_user(HEADER$0);
            return target;
        }
    }
    
    /**
     * Gets the "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType getDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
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
    public void setDocument(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType document)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType)get_store().find_element_user(DOCUMENT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType)get_store().add_element_user(DOCUMENT$2);
            }
            target.set(document);
        }
    }
    
    /**
     * Appends and returns a new empty "Document" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType addNewDocument()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.DocumentType)get_store().add_element_user(DOCUMENT$2);
            return target;
        }
    }
}
