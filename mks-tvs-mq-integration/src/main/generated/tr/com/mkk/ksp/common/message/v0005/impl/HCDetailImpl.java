/*
 * XML Type:  HCDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.HCDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML HCDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class HCDetailImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.HCDetail
{
    private static final long serialVersionUID = 1L;
    
    public HCDetailImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HCCUSTODIANMEMBER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "HCCustodianMember");
    private static final javax.xml.namespace.QName HCCUSTODIANACCOUNT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "HCCustodianAccount");
    private static final javax.xml.namespace.QName HCSENDERSUBACCOUNT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "HCSenderSubAccount");
    private static final javax.xml.namespace.QName INVESTORREGISTRYNO$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "InvestorRegistryNo");
    private static final javax.xml.namespace.QName PLDETAIL$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLDetail");
    
    
    /**
     * Gets the "HCCustodianMember" element
     */
    public java.lang.String getHCCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HCCustodianMember" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetHCCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(HCCUSTODIANMEMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "HCCustodianMember" element
     */
    public void setHCCustodianMember(java.lang.String hcCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HCCUSTODIANMEMBER$0);
            }
            target.setStringValue(hcCustodianMember);
        }
    }
    
    /**
     * Sets (as xml) the "HCCustodianMember" element
     */
    public void xsetHCCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode hcCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(HCCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(HCCUSTODIANMEMBER$0);
            }
            target.set(hcCustodianMember);
        }
    }
    
    /**
     * Gets the "HCCustodianAccount" element
     */
    public java.lang.String getHCCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HCCustodianAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetHCCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(HCCUSTODIANACCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "HCCustodianAccount" element
     */
    public void setHCCustodianAccount(java.lang.String hcCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HCCUSTODIANACCOUNT$2);
            }
            target.setStringValue(hcCustodianAccount);
        }
    }
    
    /**
     * Sets (as xml) the "HCCustodianAccount" element
     */
    public void xsetHCCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber hcCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(HCCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(HCCUSTODIANACCOUNT$2);
            }
            target.set(hcCustodianAccount);
        }
    }
    
    /**
     * Gets the "HCSenderSubAccount" element
     */
    public java.lang.String getHCSenderSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "HCSenderSubAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetHCSenderSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(HCSENDERSUBACCOUNT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "HCSenderSubAccount" element
     */
    public void setHCSenderSubAccount(java.lang.String hcSenderSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HCSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HCSENDERSUBACCOUNT$4);
            }
            target.setStringValue(hcSenderSubAccount);
        }
    }
    
    /**
     * Sets (as xml) the "HCSenderSubAccount" element
     */
    public void xsetHCSenderSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode hcSenderSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(HCSENDERSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(HCSENDERSUBACCOUNT$4);
            }
            target.set(hcSenderSubAccount);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORREGISTRYNO$6, 0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVESTORREGISTRYNO$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTORREGISTRYNO$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTORREGISTRYNO$6);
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
            target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(INVESTORREGISTRYNO$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(INVESTORREGISTRYNO$6);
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
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().find_element_user(PLDETAIL$8, 0);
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
            return get_store().count_elements(PLDETAIL$8) != 0;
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
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().find_element_user(PLDETAIL$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().add_element_user(PLDETAIL$8);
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
            target = (tr.com.mkk.ksp.common.message.v0005.PLDetail)get_store().add_element_user(PLDETAIL$8);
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
            get_store().remove_element(PLDETAIL$8, 0);
        }
    }
}
