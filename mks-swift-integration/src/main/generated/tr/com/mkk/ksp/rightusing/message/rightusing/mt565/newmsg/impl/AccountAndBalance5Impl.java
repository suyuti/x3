/*
 * XML Type:  AccountAndBalance5
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.impl;
/**
 * An XML AccountAndBalance5(@http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG).
 *
 * This is a complex type.
 */
public class AccountAndBalance5Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.AccountAndBalance5
{
    private static final long serialVersionUID = 1L;
    
    public AccountAndBalance5Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SFKPGACCT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SfkpgAcct");
    private static final javax.xml.namespace.QName ACCTOWNR$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "AcctOwnr");
    private static final javax.xml.namespace.QName SFKPGPLC$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "SfkpgPlc");
    private static final javax.xml.namespace.QName BAL$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/rightusing/message/rightusing/MT565/NEWMSG", "Bal");
    
    
    /**
     * Gets the "SfkpgAcct" element
     */
    public java.lang.String getSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGACCT$0, 0);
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
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text xgetSfkpgAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(SFKPGACCT$0, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SFKPGACCT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SFKPGACCT$0);
            }
            target.setStringValue(sfkpgAcct);
        }
    }
    
    /**
     * Sets (as xml) the "SfkpgAcct" element
     */
    public void xsetSfkpgAcct(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text sfkpgAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text)get_store().find_element_user(SFKPGACCT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.RestrictedFINXMax35Text)get_store().add_element_user(SFKPGACCT$0);
            }
            target.set(sfkpgAcct);
        }
    }
    
    /**
     * Gets the "AcctOwnr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice getAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice)get_store().find_element_user(ACCTOWNR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctOwnr" element
     */
    public boolean isSetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTOWNR$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctOwnr" element
     */
    public void setAcctOwnr(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice acctOwnr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice)get_store().find_element_user(ACCTOWNR$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice)get_store().add_element_user(ACCTOWNR$2);
            }
            target.set(acctOwnr);
        }
    }
    
    /**
     * Appends and returns a new empty "AcctOwnr" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice addNewAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.PartyIdentification18Choice)get_store().add_element_user(ACCTOWNR$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctOwnr" element
     */
    public void unsetAcctOwnr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTOWNR$2, 0);
        }
    }
    
    /**
     * Gets the "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice getSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice)get_store().find_element_user(SFKPGPLC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "SfkpgPlc" element
     */
    public boolean isSetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SFKPGPLC$4) != 0;
        }
    }
    
    /**
     * Sets the "SfkpgPlc" element
     */
    public void setSfkpgPlc(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice sfkpgPlc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice)get_store().find_element_user(SFKPGPLC$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice)get_store().add_element_user(SFKPGPLC$4);
            }
            target.set(sfkpgPlc);
        }
    }
    
    /**
     * Appends and returns a new empty "SfkpgPlc" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice addNewSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.SafekeepingPlaceFormat5Choice)get_store().add_element_user(SFKPGPLC$4);
            return target;
        }
    }
    
    /**
     * Unsets the "SfkpgPlc" element
     */
    public void unsetSfkpgPlc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SFKPGPLC$4, 0);
        }
    }
    
    /**
     * Gets the "Bal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 getBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5)get_store().find_element_user(BAL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Bal" element
     */
    public boolean isSetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BAL$6) != 0;
        }
    }
    
    /**
     * Sets the "Bal" element
     */
    public void setBal(tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 bal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5)get_store().find_element_user(BAL$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5)get_store().add_element_user(BAL$6);
            }
            target.set(bal);
        }
    }
    
    /**
     * Appends and returns a new empty "Bal" element
     */
    public tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 addNewBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5 target = null;
            target = (tr.com.mkk.ksp.rightusing.message.rightusing.mt565.newmsg.CorporateActionBalanceDetails5)get_store().add_element_user(BAL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Bal" element
     */
    public void unsetBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BAL$6, 0);
        }
    }
}
