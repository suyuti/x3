/*
 * An XML document type.
 * Localname: MKK
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.impl;
/**
 * A document containing one MKK(@http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK) element.
 *
 * This is a complex type.
 */
public class MKKDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKDocument
{
    private static final long serialVersionUID = 1L;
    
    public MKKDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKK$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT535/FROMMKK", "MKK");
    
    
    /**
     * Gets the "MKK" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType getMKK()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType)get_store().find_element_user(MKK$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "MKK" element
     */
    public void setMKK(tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType mkk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType)get_store().find_element_user(MKK$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType)get_store().add_element_user(MKK$0);
            }
            target.set(mkk);
        }
    }
    
    /**
     * Appends and returns a new empty "MKK" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType addNewMKK()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt535.frommkk.MKKType)get_store().add_element_user(MKK$0);
            return target;
        }
    }
}
