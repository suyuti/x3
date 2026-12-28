/*
 * An XML document type.
 * Localname: MKK
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * A document containing one MKK(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG) element.
 *
 * This is a complex type.
 */
public class MKKDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKDocument
{
    private static final long serialVersionUID = 1L;
    
    public MKKDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MKK$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "MKK");
    
    
    /**
     * Gets the "MKK" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType getMKK()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType)get_store().find_element_user(MKK$0, 0);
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
    public void setMKK(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType mkk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType)get_store().find_element_user(MKK$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType)get_store().add_element_user(MKK$0);
            }
            target.set(mkk);
        }
    }
    
    /**
     * Appends and returns a new empty "MKK" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType addNewMKK()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.MKKType)get_store().add_element_user(MKK$0);
            return target;
        }
    }
}
