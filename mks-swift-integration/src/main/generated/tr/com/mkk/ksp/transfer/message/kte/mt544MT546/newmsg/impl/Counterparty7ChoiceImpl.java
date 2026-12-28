/*
 * XML Type:  Counterparty7Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML Counterparty7Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class Counterparty7ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.Counterparty7Choice
{
    private static final long serialVersionUID = 1L;
    
    public Counterparty7ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SELLR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Sellr");
    private static final javax.xml.namespace.QName BUYR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Buyr");
    
    
    /**
     * Gets the "Sellr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 getSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(SELLR$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Sellr" element
     */
    public boolean isSetSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SELLR$0) != 0;
        }
    }
    
    /**
     * Sets the "Sellr" element
     */
    public void setSellr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 sellr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(SELLR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(SELLR$0);
            }
            target.set(sellr);
        }
    }
    
    /**
     * Appends and returns a new empty "Sellr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 addNewSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(SELLR$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Sellr" element
     */
    public void unsetSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SELLR$0, 0);
        }
    }
    
    /**
     * Gets the "Buyr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 getBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(BUYR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Buyr" element
     */
    public boolean isSetBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BUYR$2) != 0;
        }
    }
    
    /**
     * Sets the "Buyr" element
     */
    public void setBuyr(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 buyr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().find_element_user(BUYR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(BUYR$2);
            }
            target.set(buyr);
        }
    }
    
    /**
     * Appends and returns a new empty "Buyr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 addNewBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount63)get_store().add_element_user(BUYR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "Buyr" element
     */
    public void unsetBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BUYR$2, 0);
        }
    }
}
