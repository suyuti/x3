/*
 * XML Type:  PartyIdentification16Choice
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML PartyIdentification16Choice(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification16ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification16Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification16ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BICORBEI$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "BICOrBEI");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "PrtryId");
    private static final javax.xml.namespace.QName NMANDADR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "NmAndAdr");
    
    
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
    
    /**
     * Gets the "NmAndAdr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NmAndAdr" element
     */
    public boolean isSetNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NMANDADR$4) != 0;
        }
    }
    
    /**
     * Sets the "NmAndAdr" element
     */
    public void setNmAndAdr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$4);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$4);
            return target;
        }
    }
    
    /**
     * Unsets the "NmAndAdr" element
     */
    public void unsetNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NMANDADR$4, 0);
        }
    }
}
