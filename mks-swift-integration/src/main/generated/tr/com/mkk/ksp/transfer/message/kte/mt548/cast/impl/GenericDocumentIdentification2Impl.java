/*
 * XML Type:  GenericDocumentIdentification2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML GenericDocumentIdentification2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class GenericDocumentIdentification2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.GenericDocumentIdentification2
{
    private static final long serialVersionUID = 1L;
    
    public GenericDocumentIdentification2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MSGNB$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "MsgNb");
    private static final javax.xml.namespace.QName ID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Id");
    
    
    /**
     * Gets the "MsgNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice getMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice)get_store().find_element_user(MSGNB$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgNb" element
     */
    public boolean isSetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGNB$0) != 0;
        }
    }
    
    /**
     * Sets the "MsgNb" element
     */
    public void setMsgNb(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice msgNb)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice)get_store().find_element_user(MSGNB$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice)get_store().add_element_user(MSGNB$0);
            }
            target.set(msgNb);
        }
    }
    
    /**
     * Appends and returns a new empty "MsgNb" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice addNewMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.DocumentNumber2Choice)get_store().add_element_user(MSGNB$0);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgNb" element
     */
    public void unsetMsgNb()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGNB$0, 0);
        }
    }
    
    /**
     * Gets the "Id" element
     */
    public java.lang.String getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text xgetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(ID$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    /**
     * Sets (as xml) the "Id" element
     */
    public void xsetId(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().find_element_user(ID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax16Text)get_store().add_element_user(ID$2);
            }
            target.set(id);
        }
    }
}
