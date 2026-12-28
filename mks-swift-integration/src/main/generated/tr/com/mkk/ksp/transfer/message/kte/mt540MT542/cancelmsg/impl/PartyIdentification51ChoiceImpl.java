/*
 * XML Type:  PartyIdentification51Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML PartyIdentification51Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification51ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification51Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification51ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ANYBIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AnyBIC");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "PrtryId");
    
    
    /**
     * Gets the "AnyBIC" element
     */
    public java.lang.String getAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AnyBIC" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier xgetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AnyBIC" element
     */
    public boolean isSetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ANYBIC$0) != 0;
        }
    }
    
    /**
     * Sets the "AnyBIC" element
     */
    public void setAnyBIC(java.lang.String anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANYBIC$0);
            }
            target.setStringValue(anyBIC);
        }
    }
    
    /**
     * Sets (as xml) the "AnyBIC" element
     */
    public void xsetAnyBIC(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier anyBIC)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier)get_store().find_element_user(ANYBIC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.AnyBICIdentifier)get_store().add_element_user(ANYBIC$0);
            }
            target.set(anyBIC);
        }
    }
    
    /**
     * Unsets the "AnyBIC" element
     */
    public void unsetAnyBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ANYBIC$0, 0);
        }
    }
    
    /**
     * Gets the "PrtryId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrtryId" element
     */
    public boolean isSetPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRTRYID$2) != 0;
        }
    }
    
    /**
     * Sets the "PrtryId" element
     */
    public void setPrtryId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$2);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PrtryId" element
     */
    public void unsetPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRTRYID$2, 0);
        }
    }
}
