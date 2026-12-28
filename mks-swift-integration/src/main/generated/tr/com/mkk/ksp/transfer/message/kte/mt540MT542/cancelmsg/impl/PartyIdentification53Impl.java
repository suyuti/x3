/*
 * XML Type:  PartyIdentification53
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML PartyIdentification53(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification53Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification53
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification53Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Id");
    private static final javax.xml.namespace.QName PRCGID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "PrcgId");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification58Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "PrcgId" element
     */
    public java.lang.String getPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PrcgId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCGID$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PrcgId" element
     */
    public boolean isSetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGID$2) != 0;
        }
    }
    
    /**
     * Sets the "PrcgId" element
     */
    public void setPrcgId(java.lang.String prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCGID$2);
            }
            target.setStringValue(prcgId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    public void xsetPrcgId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCGID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRCGID$2);
            }
            target.set(prcgId);
        }
    }
    
    /**
     * Unsets the "PrcgId" element
     */
    public void unsetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGID$2, 0);
        }
    }
}
