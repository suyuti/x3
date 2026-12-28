/*
 * An XML document type.
 * Localname: Commons
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.CommonsDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * A document containing one Commons(@http://ksp.mkk.com.tr/common/message/v0_005) element.
 *
 * This is a complex type.
 */
public class CommonsDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.CommonsDocument
{
    private static final long serialVersionUID = 1L;
    
    public CommonsDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName COMMONS$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Commons");
    
    
    /**
     * Gets the "Commons" element
     */
    public org.apache.xmlbeans.XmlObject getCommons()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(COMMONS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Commons" element
     */
    public void setCommons(org.apache.xmlbeans.XmlObject commons)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().find_element_user(COMMONS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(COMMONS$0);
            }
            target.set(commons);
        }
    }
    
    /**
     * Appends and returns a new empty "Commons" element
     */
    public org.apache.xmlbeans.XmlObject addNewCommons()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlObject target = null;
            target = (org.apache.xmlbeans.XmlObject)get_store().add_element_user(COMMONS$0);
            return target;
        }
    }
}
