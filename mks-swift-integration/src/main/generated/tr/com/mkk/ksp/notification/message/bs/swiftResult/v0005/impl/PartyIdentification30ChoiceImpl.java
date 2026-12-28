/*
 * XML Type:  PartyIdentification30Choice
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification30Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PartyIdentification30Choice(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PartyIdentification30ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification30Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification30ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "BIC");
    private static final javax.xml.namespace.QName NMANDADR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "NmAndAdr");
    private static final javax.xml.namespace.QName PRTRYID$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrtryId");
    
    
    /**
     * Gets the "BIC" element
     */
    public java.lang.String getBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BIC" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier xgetBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier)get_store().find_element_user(BIC$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "BIC" element
     */
    public boolean isSetBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIC$0) != 0;
        }
    }
    
    /**
     * Sets the "BIC" element
     */
    public void setBIC(java.lang.String bic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIC$0);
            }
            target.setStringValue(bic);
        }
    }
    
    /**
     * Sets (as xml) the "BIC" element
     */
    public void xsetBIC(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier bic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier)get_store().find_element_user(BIC$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.BICIdentifier)get_store().add_element_user(BIC$0);
            }
            target.set(bic);
        }
    }
    
    /**
     * Unsets the "BIC" element
     */
    public void unsetBIC()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIC$0, 0);
        }
    }
    
    /**
     * Gets the "NmAndAdr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5)get_store().find_element_user(NMANDADR$2, 0);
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
    public void setNmAndAdr(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5)get_store().find_element_user(NMANDADR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5)get_store().add_element_user(NMANDADR$2);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.NameAndAddress5)get_store().add_element_user(NMANDADR$2);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 getPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19)get_store().find_element_user(PRTRYID$4, 0);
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
    public void setPrtryId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 prtryId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19)get_store().find_element_user(PRTRYID$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19)get_store().add_element_user(PRTRYID$4);
            }
            target.set(prtryId);
        }
    }
    
    /**
     * Appends and returns a new empty "PrtryId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 addNewPrtryId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.GenericIdentification19)get_store().add_element_user(PRTRYID$4);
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
