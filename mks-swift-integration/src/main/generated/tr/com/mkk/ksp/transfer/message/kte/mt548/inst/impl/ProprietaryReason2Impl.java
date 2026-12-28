/*
 * XML Type:  ProprietaryReason2
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML ProprietaryReason2(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class ProprietaryReason2Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.ProprietaryReason2
{
    private static final long serialVersionUID = 1L;
    
    public ProprietaryReason2Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RSN$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Rsn");
    private static final javax.xml.namespace.QName ADDTLRSNINF$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "AddtlRsnInf");
    
    
    /**
     * Gets the "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 getRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().find_element_user(RSN$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Rsn" element
     */
    public boolean isSetRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSN$0) != 0;
        }
    }
    
    /**
     * Sets the "Rsn" element
     */
    public void setRsn(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 rsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().find_element_user(RSN$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().add_element_user(RSN$0);
            }
            target.set(rsn);
        }
    }
    
    /**
     * Appends and returns a new empty "Rsn" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 addNewRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.GenericIdentification25)get_store().add_element_user(RSN$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Rsn" element
     */
    public void unsetRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSN$0, 0);
        }
    }
    
    /**
     * Gets the "AddtlRsnInf" element
     */
    public java.lang.String getAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AddtlRsnInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text xgetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AddtlRsnInf" element
     */
    public boolean isSetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLRSNINF$2) != 0;
        }
    }
    
    /**
     * Sets the "AddtlRsnInf" element
     */
    public void setAddtlRsnInf(java.lang.String addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.setStringValue(addtlRsnInf);
        }
    }
    
    /**
     * Sets (as xml) the "AddtlRsnInf" element
     */
    public void xsetAddtlRsnInf(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.RestrictedFINXMax210Text)get_store().add_element_user(ADDTLRSNINF$2);
            }
            target.set(addtlRsnInf);
        }
    }
    
    /**
     * Unsets the "AddtlRsnInf" element
     */
    public void unsetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLRSNINF$2, 0);
        }
    }
}
