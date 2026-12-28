/*
 * XML Type:  PendingProcessingReason7
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.inst.impl;
/**
 * An XML PendingProcessingReason7(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST).
 *
 * This is a complex type.
 */
public class PendingProcessingReason7Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7
{
    private static final long serialVersionUID = 1L;
    
    public PendingProcessingReason7Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "Cd");
    private static final javax.xml.namespace.QName ADDTLRSNINF$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/INST", "AddtlRsnInf");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Cd" element
     */
    public void setCd(tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.inst.PendingProcessingReason7Choice)get_store().add_element_user(CD$0);
            return target;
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
