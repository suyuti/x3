/*
 * XML Type:  DocumentIdentification20
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML DocumentIdentification20(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class DocumentIdentification20Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification20
{
    private static final long serialVersionUID = 1L;
    
    public DocumentIdentification20Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Id");
    private static final javax.xml.namespace.QName DOCNB$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "DocNb");
    private static final javax.xml.namespace.QName LKGTP$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "LkgTp");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentIdentification2Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "DocNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice getDocNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice)get_store().find_element_user(DOCNB$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DocNb" element
     */
    public boolean isSetDocNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DOCNB$2) != 0;
        }
    }
    
    /**
     * Sets the "DocNb" element
     */
    public void setDocNb(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice docNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice)get_store().find_element_user(DOCNB$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice)get_store().add_element_user(DOCNB$2);
            }
            target.set(docNb);
        }
    }
    
    /**
     * Appends and returns a new empty "DocNb" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice addNewDocNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.DocumentNumber2Choice)get_store().add_element_user(DOCNB$2);
            return target;
        }
    }
    
    /**
     * Unsets the "DocNb" element
     */
    public void unsetDocNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DOCNB$2, 0);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$4, 0);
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
            return get_store().count_elements(LKGTP$4) != 0;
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().find_element_user(LKGTP$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$4);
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
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.ProcessingPosition3Choice)get_store().add_element_user(LKGTP$4);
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
            get_store().remove_element(LKGTP$4, 0);
        }
    }
}
