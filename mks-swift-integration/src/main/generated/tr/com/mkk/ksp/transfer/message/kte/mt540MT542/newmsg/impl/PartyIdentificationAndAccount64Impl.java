/*
 * XML Type:  PartyIdentificationAndAccount64
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG
 * Java type: tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount64
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.impl;
/**
 * An XML PartyIdentificationAndAccount64(@http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount64Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentificationAndAccount64
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount64Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AltrnId");
    private static final javax.xml.namespace.QName CSHACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "CshAcct");
    private static final javax.xml.namespace.QName CHRGSACCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "ChrgsAcct");
    private static final javax.xml.namespace.QName COMSSNACCT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "ComssnAcct");
    private static final javax.xml.namespace.QName TAXACCT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "TaxAcct");
    private static final javax.xml.namespace.QName ADDTLINF$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/transfer/message/KTE/MT540MT542/NEWMSG", "AddtlInf");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyIdentification62Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, 0);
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
    public void setAltrnId(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3)get_store().add_element_user(ALTRNID$2);
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.AlternatePartyIdentification3)get_store().add_element_user(ALTRNID$2);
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
     * Gets the "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CshAcct" element
     */
    public boolean isSetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSHACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "CshAcct" element
     */
    public void setCshAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CSHACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$4);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CSHACCT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CshAcct" element
     */
    public void unsetCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSHACCT$4, 0);
        }
    }
    
    /**
     * Gets the "ChrgsAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice getChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CHRGSACCT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChrgsAcct" element
     */
    public boolean isSetChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHRGSACCT$6) != 0;
        }
    }
    
    /**
     * Sets the "ChrgsAcct" element
     */
    public void setChrgsAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice chrgsAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(CHRGSACCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CHRGSACCT$6);
            }
            target.set(chrgsAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ChrgsAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice addNewChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(CHRGSACCT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ChrgsAcct" element
     */
    public void unsetChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHRGSACCT$6, 0);
        }
    }
    
    /**
     * Gets the "ComssnAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice getComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(COMSSNACCT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ComssnAcct" element
     */
    public boolean isSetComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMSSNACCT$8) != 0;
        }
    }
    
    /**
     * Sets the "ComssnAcct" element
     */
    public void setComssnAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice comssnAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(COMSSNACCT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(COMSSNACCT$8);
            }
            target.set(comssnAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ComssnAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice addNewComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(COMSSNACCT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "ComssnAcct" element
     */
    public void unsetComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMSSNACCT$8, 0);
        }
    }
    
    /**
     * Gets the "TaxAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice getTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(TAXACCT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TaxAcct" element
     */
    public boolean isSetTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXACCT$10) != 0;
        }
    }
    
    /**
     * Sets the "TaxAcct" element
     */
    public void setTaxAcct(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice taxAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().find_element_user(TAXACCT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(TAXACCT$10);
            }
            target.set(taxAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "TaxAcct" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice addNewTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.CashAccountIdentification6Choice)get_store().add_element_user(TAXACCT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TaxAcct" element
     */
    public void unsetTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXACCT$10, 0);
        }
    }
    
    /**
     * Gets the "AddtlInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4)get_store().find_element_user(ADDTLINF$12, 0);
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
            return get_store().count_elements(ADDTLINF$12) != 0;
        }
    }
    
    /**
     * Sets the "AddtlInf" element
     */
    public void setAddtlInf(tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4)get_store().find_element_user(ADDTLINF$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4)get_store().add_element_user(ADDTLINF$12);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4 target = null;
            target = (tr.com.mkk.ksp.transfer.message.kte.mt540MT542.newmsg.PartyTextInformation4)get_store().add_element_user(ADDTLINF$12);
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
            get_store().remove_element(ADDTLINF$12, 0);
        }
    }
}
