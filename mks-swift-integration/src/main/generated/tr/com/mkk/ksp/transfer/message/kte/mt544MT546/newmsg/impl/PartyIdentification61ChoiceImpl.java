/*
 * XML Type:  PartyIdentification61Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification61Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML PartyIdentification61Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification61ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification61Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification61ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BICFI$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "BICFI");
    private static final javax.xml.namespace.QName NMANDADR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "NmAndAdr");
    private static final javax.xml.namespace.QName PRTRYID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrtryId");
    
    
    /**
     * Gets the "BICFI" element
     */
    public java.lang.String getBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BICFI" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier xgetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BICFI" element
     */
    public boolean isSetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BICFI$0) != 0;
        }
    }
    
    /**
     * Sets the "BICFI" element
     */
    public void setBICFI(java.lang.String bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BICFI$0);
            }
            target.setStringValue(bicfi);
        }
    }
    
    /**
     * Sets (as xml) the "BICFI" element
     */
    public void xsetBICFI(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier bicfi)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier)get_store().find_element_user(BICFI$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.BICFIIdentifier)get_store().add_element_user(BICFI$0);
            }
            target.set(bicfi);
        }
    }
    
    /**
     * Unsets the "BICFI" element
     */
    public void unsetBICFI()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BICFI$0, 0);
        }
    }
    
    /**
     * Gets the "NmAndAdr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$2, 0);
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
            return get_store().count_elements(NMANDADR$2) != 0;
        }
    }
    
    /**
     * Sets the "NmAndAdr" element
     */
    public void setNmAndAdr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$2);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$2);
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
            get_store().remove_element(NMANDADR$2, 0);
        }
    }
    
    /**
     * Gets the "PrtryId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$4, 0);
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
            return get_store().count_elements(PRTRYID$4) != 0;
        }
    }
    
    /**
     * Sets the "PrtryId" element
     */
    public void setPrtryId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24)get_store().find_element_user(PRTRYID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$4);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.GenericIdentification24)get_store().add_element_user(PRTRYID$4);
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
            get_store().remove_element(PRTRYID$4, 0);
        }
    }
}
