/*
 * XML Type:  PartyIdentificationAndAccount20
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PartyIdentificationAndAccount20(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount20Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount20
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount20Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AltrnId");
    private static final javax.xml.namespace.QName CSHACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "CshAcct");
    private static final javax.xml.namespace.QName CHRGSACCT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ChrgsAcct");
    private static final javax.xml.namespace.QName COMSSNACCT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "ComssnAcct");
    private static final javax.xml.namespace.QName TAXACCT$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "TaxAcct");
    private static final javax.xml.namespace.QName ADDTLINF$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AddtlInf");
    
    
    /**
     * Gets the "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice getId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(ID$0, 0);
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
    public void setId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice id)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().find_element_user(ID$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(ID$0);
            }
            target.set(id);
        }
    }
    
    /**
     * Appends and returns a new empty "Id" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice addNewId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentification10Choice)get_store().add_element_user(ID$0);
            return target;
        }
    }
    
    /**
     * Gets the "AltrnId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 getAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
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
    public void setAltrnId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 altrnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2)get_store().find_element_user(ALTRNID$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
            }
            target.set(altrnId);
        }
    }
    
    /**
     * Appends and returns a new empty "AltrnId" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 addNewAltrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.AlternatePartyIdentification2)get_store().add_element_user(ALTRNID$2);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$4, 0);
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
    public void setCshAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice cshAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(CSHACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$4);
            }
            target.set(cshAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "CshAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewCshAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(CSHACCT$4);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(CHRGSACCT$6, 0);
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
    public void setChrgsAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice chrgsAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(CHRGSACCT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(CHRGSACCT$6);
            }
            target.set(chrgsAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ChrgsAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewChrgsAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(CHRGSACCT$6);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(COMSSNACCT$8, 0);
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
    public void setComssnAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice comssnAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(COMSSNACCT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(COMSSNACCT$8);
            }
            target.set(comssnAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "ComssnAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewComssnAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(COMSSNACCT$8);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice getTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(TAXACCT$10, 0);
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
    public void setTaxAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice taxAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().find_element_user(TAXACCT$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(TAXACCT$10);
            }
            target.set(taxAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "TaxAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice addNewTaxAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.CashAccountIdentification5Choice)get_store().add_element_user(TAXACCT$10);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2)get_store().find_element_user(ADDTLINF$12, 0);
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
    public void setAddtlInf(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2)get_store().find_element_user(ADDTLINF$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2)get_store().add_element_user(ADDTLINF$12);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation2)get_store().add_element_user(ADDTLINF$12);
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
