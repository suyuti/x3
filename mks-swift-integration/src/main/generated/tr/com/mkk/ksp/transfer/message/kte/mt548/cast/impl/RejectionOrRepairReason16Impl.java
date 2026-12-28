/*
 * XML Type:  RejectionOrRepairReason16
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt548.cast.impl;
/**
 * An XML RejectionOrRepairReason16(@http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST).
 *
 * This is a complex type.
 */
public class RejectionOrRepairReason16Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionOrRepairReason16
{
    private static final long serialVersionUID = 1L;
    
    public RejectionOrRepairReason16Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CD$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "Cd");
    private static final javax.xml.namespace.QName ADDTLRSNINF$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT548/CAST", "AddtlRsnInf");
    
    
    /**
     * Gets the "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice getCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice)get_store().find_element_user(CD$0, 0);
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
    public void setCd(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice cd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice)get_store().find_element_user(CD$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice)get_store().add_element_user(CD$0);
            }
            target.set(cd);
        }
    }
    
    /**
     * Appends and returns a new empty "Cd" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice addNewCd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RejectionAndRepairReason16Choice)get_store().add_element_user(CD$0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text xgetAddtlRsnInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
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
    public void xsetAddtlRsnInf(tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text addtlRsnInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text)get_store().find_element_user(ADDTLRSNINF$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt548.cast.RestrictedFINXMax210Text)get_store().add_element_user(ADDTLRSNINF$2);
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
