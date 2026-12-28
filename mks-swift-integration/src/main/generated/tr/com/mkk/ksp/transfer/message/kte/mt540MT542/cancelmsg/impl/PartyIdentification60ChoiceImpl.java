/*
 * XML Type:  PartyIdentification60Choice
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.impl;
/**
 * An XML PartyIdentification60Choice(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG).
 *
 * This is a complex type.
 */
public class PartyIdentification60ChoiceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.PartyIdentification60Choice
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentification60ChoiceImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ANYBIC$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "AnyBIC");
    private static final javax.xml.namespace.QName PRTRYID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "PrtryId");
    private static final javax.xml.namespace.QName NMANDADR$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "NmAndAdr");
    private static final javax.xml.namespace.QName CTRY$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/CANCELMSG", "Ctry");
    
    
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
    
    /**
     * Gets the "NmAndAdr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 getNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$4, 0);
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
    public void setNmAndAdr(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 nmAndAdr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12)get_store().find_element_user(NMANDADR$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$4);
            }
            target.set(nmAndAdr);
        }
    }
    
    /**
     * Appends and returns a new empty "NmAndAdr" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 addNewNmAndAdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.NameAndAddress12)get_store().add_element_user(NMANDADR$4);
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
    
    /**
     * Gets the "Ctry" element
     */
    public java.lang.String getCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ctry" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode xgetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode)get_store().find_element_user(CTRY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ctry" element
     */
    public boolean isSetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CTRY$6) != 0;
        }
    }
    
    /**
     * Sets the "Ctry" element
     */
    public void setCtry(java.lang.String ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CTRY$6);
            }
            target.setStringValue(ctry);
        }
    }
    
    /**
     * Sets (as xml) the "Ctry" element
     */
    public void xsetCtry(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode ctry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode)get_store().find_element_user(CTRY$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.cancelmsg.CountryCode)get_store().add_element_user(CTRY$6);
            }
            target.set(ctry);
        }
    }
    
    /**
     * Unsets the "Ctry" element
     */
    public void unsetCtry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CTRY$6, 0);
        }
    }
}
