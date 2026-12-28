/*
 * XML Type:  GKDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.GKDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML GKDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class GKDetailImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.GKDetail
{
    private static final long serialVersionUID = 1L;
    
    public GKDetailImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GKCUSTODIANMEMBER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "GKCustodianMember");
    private static final javax.xml.namespace.QName GKCUSTODIANACCOUNT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "GKCustodianAccount");
    private static final javax.xml.namespace.QName GKSENDERSUBACCOUNT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "GKSenderSubAccount");
    private static final javax.xml.namespace.QName GKREFERENCE$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "GKReference");
    private static final javax.xml.namespace.QName INVESTORREGISTRYNO$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "InvestorRegistryNo");
    private static final javax.xml.namespace.QName PLDETAIL$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLDetail");
    private static final javax.xml.namespace.QName HCDETAIL$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "HCDetail");
    
    
    /**
     * Gets the "GKCustodianMember" element
     */
    public java.lang.String getGKCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GKCustodianMember" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetGKCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(GKCUSTODIANMEMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GKCustodianMember" element
     */
    public void setGKCustodianMember(java.lang.String gkCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GKCUSTODIANMEMBER$0);
            }
            target.setStringValue(gkCustodianMember);
        }
    }
    
    /**
     * Sets (as xml) the "GKCustodianMember" element
     */
    public void xsetGKCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode gkCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(GKCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(GKCUSTODIANMEMBER$0);
            }
            target.set(gkCustodianMember);
        }
    }
    
    /**
     * Gets the "GKCustodianAccount" element
     */
    public java.lang.String getGKCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GKCustodianAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetGKCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(GKCUSTODIANACCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GKCustodianAccount" element
     */
    public void setGKCustodianAccount(java.lang.String gkCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GKCUSTODIANACCOUNT$2);
            }
            target.setStringValue(gkCustodianAccount);
        }
    }
    
    /**
     * Sets (as xml) the "GKCustodianAccount" element
     */
    public void xsetGKCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber gkCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(GKCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(GKCUSTODIANACCOUNT$2);
            }
            target.set(gkCustodianAccount);
        }
    }
    
    /**
     * Gets the "GKSenderSubAccount" element
     */
    public java.lang.String getGKSenderSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GKSenderSubAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetGKSenderSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(GKSENDERSUBACCOUNT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GKSenderSubAccount" element
     */
    public void setGKSenderSubAccount(java.lang.String gkSenderSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GKSENDERSUBACCOUNT$4);
            }
            target.setStringValue(gkSenderSubAccount);
        }
    }
    
    /**
     * Sets (as xml) the "GKSenderSubAccount" element
     */
    public void xsetGKSenderSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode gkSenderSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(GKSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(GKSENDERSUBACCOUNT$4);
            }
            target.set(gkSenderSubAccount);
        }
    }
    
    /**
     * Gets the "GKReference" element
     */
    public java.lang.String getGKReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKREFERENCE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GKReference" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetGKReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(GKREFERENCE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "GKReference" element
     */
    public void setGKReference(java.lang.String gkReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GKREFERENCE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GKREFERENCE$6);
            }
            target.setStringValue(gkReference);
        }
    }
    
    /**
     * Sets (as xml) the "GKReference" element
     */
    public void xsetGKReference(tr.com.mkk.ksp.common.message.v0005.MessageReference gkReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(GKREFERENCE$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(GKREFERENCE$6);
            }
            target.set(gkReference);
        }
    }
    
    /**
     * Gets the "InvestorRegistryNo" element
     */
    public java.lang.String getInvestorRegistryNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORREGISTRYNO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InvestorRegistryNo" element
     */
    public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvestorRegistryNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVESTORREGISTRYNO$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "InvestorRegistryNo" element
     */
    public void setInvestorRegistryNo(java.lang.String investorRegistryNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORREGISTRYNO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTORREGISTRYNO$8);
            }
            target.setStringValue(investorRegistryNo);
        }
    }
    
    /**
     * Sets (as xml) the "InvestorRegistryNo" element
     */
    public void xsetInvestorRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber investorRegistryNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVESTORREGISTRYNO$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(INVESTORREGISTRYNO$8);
            }
            target.set(investorRegistryNo);
        }
    }
    
    /**
     * Gets the "PLDetail" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PLDetail getPLDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PLDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().find_element_user(PLDETAIL$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PLDetail" element
     */
    public boolean isSetPLDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PLDETAIL$10) != 0;
        }
    }
    
    /**
     * Sets the "PLDetail" element
     */
    public void setPLDetail(tr.com.mkk.ksp.common.message.v0005.PLDetail plDetail)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PLDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().find_element_user(PLDETAIL$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().add_element_user(PLDETAIL$10);
            }
            target.set(plDetail);
        }
    }
    
    /**
     * Appends and returns a new empty "PLDetail" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PLDetail addNewPLDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PLDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().add_element_user(PLDETAIL$10);
            return target;
        }
    }
    
    /**
     * Unsets the "PLDetail" element
     */
    public void unsetPLDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PLDETAIL$10, 0);
        }
    }
    
    /**
     * Gets the "HCDetail" element
     */
    public tr.com.mkk.ksp.common.message.v0005.HCDetail getHCDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.HCDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.HCDetail)get_store().find_element_user(HCDETAIL$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HCDetail" element
     */
    public boolean isSetHCDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HCDETAIL$12) != 0;
        }
    }
    
    /**
     * Sets the "HCDetail" element
     */
    public void setHCDetail(tr.com.mkk.ksp.common.message.v0005.HCDetail hcDetail)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.HCDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.HCDetail)get_store().find_element_user(HCDETAIL$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.HCDetail)get_store().add_element_user(HCDETAIL$12);
            }
            target.set(hcDetail);
        }
    }
    
    /**
     * Appends and returns a new empty "HCDetail" element
     */
    public tr.com.mkk.ksp.common.message.v0005.HCDetail addNewHCDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.HCDetail target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.HCDetail)get_store().add_element_user(HCDETAIL$12);
            return target;
        }
    }
    
    /**
     * Unsets the "HCDetail" element
     */
    public void unsetHCDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HCDETAIL$12, 0);
        }
    }
}
