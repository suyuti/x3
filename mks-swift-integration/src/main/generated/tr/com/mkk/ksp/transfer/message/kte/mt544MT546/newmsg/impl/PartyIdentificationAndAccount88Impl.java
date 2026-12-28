/*
 * XML Type:  PartyIdentificationAndAccount88
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount88
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.impl;
/**
 * An XML PartyIdentificationAndAccount88(@http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount88Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentificationAndAccount88
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount88Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "AltrnId");
    private static final javax.xml.namespace.QName NTLTY$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "Ntlty");
    private static final javax.xml.namespace.QName SFKPGACCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName PRCGID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "PrcgId");
    private static final javax.xml.namespace.QName ADDTLINF$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT544MT546/NEWMSG", "AddtlInf");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Id" element
     */
    public boolean isSetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ID$0) != 0;
        }
    }
    
    /**
     * Sets the "Id" element
     */
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyIdentification62Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Id" element
     */
    public void unsetId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ID$0, 0);
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AltrnId" element
     */
    public boolean isSetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTRNID$2) != 0;
        }
    }
    
    /**
     * Sets the "AltrnId" element
     */
    public void setAltrnId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3)get_store().add_element_user(ALTRNID$2);
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.AlternatePartyIdentification3)get_store().add_element_user(ALTRNID$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AltrnId" element
     */
    public void unsetAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTRNID$2, 0);
        }
    }
    
    /**
     * Gets the "Ntlty" element
     */
    public java.lang.String getNtlty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NTLTY$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Ntlty" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode xgetNtlty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode)get_store().find_element_user(NTLTY$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Ntlty" element
     */
    public boolean isSetNtlty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NTLTY$4) != 0;
        }
    }
    
    /**
     * Sets the "Ntlty" element
     */
    public void setNtlty(java.lang.String ntlty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NTLTY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NTLTY$4);
            }
            target.setStringValue(ntlty);
        }
    }
    
    /**
     * Sets (as xml) the "Ntlty" element
     */
    public void xsetNtlty(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode ntlty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode)get_store().find_element_user(NTLTY$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.CountryCode)get_store().add_element_user(NTLTY$4);
            }
            target.set(ntlty);
        }
    }
    
    /**
     * Unsets the "Ntlty" element
     */
    public void unsetNtlty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NTLTY$4, 0);
        }
    }
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public java.lang.String getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text xgetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(SFKPGACCT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "SfkpgAcct" element
     */
    public boolean isSetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFKPGACCT$6) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(java.lang.String sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SFKPGACCT$6);
            }
            target.setStringValue(sfkpgAcct);
        }
    }
    
    /**
     * Sets (as xml) the "SfkpgAcct" element
     */
    public void xsetSfkpgAcct(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(SFKPGACCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax35Text)get_store().add_element_user(SFKPGACCT$6);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Unsets the "SfkpgAcct" element
     */
    public void unsetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFKPGACCT$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$8, 0);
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
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCGID$8, 0);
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
            return get_store().count_elements(PRCGID$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRCGID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRCGID$8);
            }
            target.setStringValue(prcgId);
        }
    }
    
    /**
     * Sets (as xml) the "PrcgId" element
     */
    public void xsetPrcgId(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().find_element_user(PRCGID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.RestrictedFINXMax16Text)get_store().add_element_user(PRCGID$8);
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
            get_store().remove_element(PRCGID$8, 0);
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3)get_store().find_element_user(ADDTLINF$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AddtlInf" element
     */
    public boolean isSetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDTLINF$10) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3)get_store().find_element_user(ADDTLINF$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3)get_store().add_element_user(ADDTLINF$10);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt544MT546.newmsg.PartyTextInformation3)get_store().add_element_user(ADDTLINF$10);
            return target;
        }
    }
    
    /**
     * Unsets the "AddtlInf" element
     */
    public void unsetAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDTLINF$10, 0);
        }
    }
}
