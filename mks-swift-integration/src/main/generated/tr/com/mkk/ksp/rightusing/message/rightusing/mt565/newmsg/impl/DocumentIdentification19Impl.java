/*
 * XML Type:  DocumentIdentification19
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentIdentification19(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentIdentification19Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification19
{
    private static final long serialVersionUID = 1L;
    
    public DocumentIdentification19Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    private static final javax.xml.namespace.QName LKGTP$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LkgTp");
    
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(java.lang.String id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Gets the "LkgTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice getLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LkgTp" element
     */
    public boolean isSetLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LKGTP$2) != 0;
        }
    }
    
    /**
     * Sets the "LkgTp" element
     */
    public void setLkgTp(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice lkgTp)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$2);
            }
            target.set(lkgTp);
        }
    }
    
    /**
     * Appends and returns a new empty "LkgTp" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice addNewLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LkgTp" element
     */
    public void unsetLkgTp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LKGTP$2, 0);
        }
    }
}
