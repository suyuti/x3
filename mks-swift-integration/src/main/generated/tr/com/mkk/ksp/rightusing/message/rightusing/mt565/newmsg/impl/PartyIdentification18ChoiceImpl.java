/*
 * XML Type:  PartyIdentification18Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PartyIdentification18Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification18ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification18ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BICORBEI$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BICOrBEI");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrtryId");
    
    
    /**
     * Gets the "BICOrBEI" element
     */
    public java.lang.String getBICOrBEI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICORBEI$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BICOrBEI" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier xgetBICOrBEI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().find_element_user(BICORBEI$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BICOrBEI" element
     */
    public boolean isSetBICOrBEI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BICORBEI$0) != 0;
        }
    }
    
    /**
     * Sets the "BICOrBEI" element
     */
    public void setBICOrBEI(java.lang.String bicOrBEI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICORBEI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BICORBEI$0);
            }
            target.setStringValue(bicOrBEI);
        }
    }
    
    /**
     * Sets (as xml) the "BICOrBEI" element
     */
    public void xsetBICOrBEI(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier bicOrBEI)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().find_element_user(BICORBEI$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AnyBICIdentifier)get_store().add_element_user(BICORBEI$0);
            }
            target.set(bicOrBEI);
        }
    }
    
    /**
     * Unsets the "BICOrBEI" element
     */
    public void unsetBICOrBEI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BICORBEI$0, 0);
        }
    }
    
    /**
     * Gets the "PrtryId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$2, 0);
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
    public void setPrtryId(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$2);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$2);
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
