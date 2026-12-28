/*
 * XML Type:  Counterparty1Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML Counterparty1Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class Counterparty1ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Counterparty1Choice
{
    private static final long serialVersionUID = 1L;
    
    public Counterparty1ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SELLR$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Sellr");
    private static final javax.xml.namespace.QName BUYR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Buyr");
    
    
    /**
     * Gets the "Sellr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 getSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().find_element_user(SELLR$0, 0);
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
    public void setSellr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 sellr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().find_element_user(SELLR$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().add_element_user(SELLR$0);
            }
            target.set(sellr);
        }
    }
    
    /**
     * Appends and returns a new empty "Sellr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 addNewSellr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().add_element_user(SELLR$0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 getBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().find_element_user(BUYR$2, 0);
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
    public void setBuyr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 buyr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().find_element_user(BUYR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().add_element_user(BUYR$2);
            }
            target.set(buyr);
        }
    }
    
    /**
     * Appends and returns a new empty "Buyr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 addNewBuyr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1)get_store().add_element_user(BUYR$2);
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
