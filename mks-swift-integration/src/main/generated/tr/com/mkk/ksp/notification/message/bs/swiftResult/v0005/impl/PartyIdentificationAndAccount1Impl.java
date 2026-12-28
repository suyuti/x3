/*
 * XML Type:  PartyIdentificationAndAccount1
 * Namespace: http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.impl;
/**
 * An XML PartyIdentificationAndAccount1(@http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005).
 *
 * This is a complex type.
 */
public class PartyIdentificationAndAccount1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyIdentificationAndAccount1
{
    private static final long serialVersionUID = 1L;
    
    public PartyIdentificationAndAccount1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ID$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "Id");
    private static final javax.xml.namespace.QName ALTRNID$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "AltrnId");
    private static final javax.xml.namespace.QName SFKPGACCT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "SfkpgAcct");
    private static final javax.xml.namespace.QName PRCGDT$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrcgDt");
    private static final javax.xml.namespace.QName PRCGID$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/notification/message/BS/swiftResult/v0_005", "PrcgId");
    private static final javax.xml.namespace.QName ADDTLINF$10 = 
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
     * Gets the "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$4, 0);
            if (target == null)
            {
                return null;
            }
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
            return get_store().count_elements(SFKPGACCT$4) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgAcct" element
     */
    public void setSfkpgAcct(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13)get_store().find_element_user(SFKPGACCT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$4);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgAcct" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 addNewSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.SecuritiesAccount13)get_store().add_element_user(SFKPGACCT$4);
            return target;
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
            get_store().remove_element(SFKPGACCT$4, 0);
        }
    }
    
    /**
     * Gets the "PrcgDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice getPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(PRCGDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PrcgDt" element
     */
    public boolean isSetPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PRCGDT$6) != 0;
        }
    }
    
    /**
     * Sets the "PrcgDt" element
     */
    public void setPrcgDt(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice prcgDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().find_element_user(PRCGDT$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(PRCGDT$6);
            }
            target.set(prcgDt);
        }
    }
    
    /**
     * Appends and returns a new empty "PrcgDt" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice addNewPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.DateAndDateTimeChoice)get_store().add_element_user(PRCGDT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PrcgDt" element
     */
    public void unsetPrcgDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PRCGDT$6, 0);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text xgetPrcgId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(PRCGID$8, 0);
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
    public void xsetPrcgId(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text prcgId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().find_element_user(PRCGID$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.Max35Text)get_store().add_element_user(PRCGID$8);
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
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 getAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1)get_store().find_element_user(ADDTLINF$10, 0);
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
    public void setAddtlInf(tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 addtlInf)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1)get_store().find_element_user(ADDTLINF$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1)get_store().add_element_user(ADDTLINF$10);
            }
            target.set(addtlInf);
        }
    }
    
    /**
     * Appends and returns a new empty "AddtlInf" element
     */
    public tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 addNewAddtlInf()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1 target = null;
            target = (tr.com.mkk.ksp.notification.message.bs.swiftResult.v0005.PartyTextInformation1)get_store().add_element_user(ADDTLINF$10);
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
