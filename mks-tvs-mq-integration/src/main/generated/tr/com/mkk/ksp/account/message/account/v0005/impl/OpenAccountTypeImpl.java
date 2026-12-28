/*
 * XML Type:  OpenAccountType
 * Namespace: http://ksp.mkk.com.tr/account/message/account/v0_005
 * Java type: tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.account.v0005.impl;
/**
 * An XML OpenAccountType(@http://ksp.mkk.com.tr/account/message/account/v0_005).
 *
 * This is a complex type.
 */
public class OpenAccountTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType
{
    private static final long serialVersionUID = 1L;
    
    public OpenAccountTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INSTCODE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
    private static final javax.xml.namespace.QName INVSACCNO$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
    private static final javax.xml.namespace.QName IBAN$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "IBAN");
    private static final javax.xml.namespace.QName OPENREASONCODE$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "OpenReasonCode");
    private static final javax.xml.namespace.QName PROCESSSTATUS$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ProcessStatus");
    private static final javax.xml.namespace.QName ACCCLASS$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "AccClass");
    private static final javax.xml.namespace.QName CSDINSTCODE$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "CsdInstCode");
    private static final javax.xml.namespace.QName PORTFOLIOCODE$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "PortfolioCode");
    private static final javax.xml.namespace.QName INVESTMENTFUNDCHMBRCODE$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvestmentFundCHMbrCode");
    private static final javax.xml.namespace.QName TRUSTCOMPANYCHMBRCODE$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TrustCompanyCHMbrCode");
    private static final javax.xml.namespace.QName REGISTEREDBEAREDACCOUNT$20 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "RegisteredBearedAccount");
    private static final javax.xml.namespace.QName ACCOUNTJOINTTYPE$22 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "AccountJointType");
    private static final javax.xml.namespace.QName INVSBLOCKAGE$24 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsBlockage");
    private static final javax.xml.namespace.QName VOB$26 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "VOB");
    
    
    /**
     * Gets the "InstCode" element
     */
    public java.lang.String getInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "InstCode" element
     */
    public void setInstCode(java.lang.String instCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$0);
            }
            target.setStringValue(instCode);
        }
    }
    
    /**
     * Sets (as xml) the "InstCode" element
     */
    public void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$0);
            }
            target.set(instCode);
        }
    }
    
    /**
     * Gets the "InvsAccNo" element
     */
    public java.lang.String getInvsAccNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InvsAccNo" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "InvsAccNo" element
     */
    public void setInvsAccNo(java.lang.String invsAccNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$2);
            }
            target.setStringValue(invsAccNo);
        }
    }
    
    /**
     * Sets (as xml) the "InvsAccNo" element
     */
    public void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$2);
            }
            target.set(invsAccNo);
        }
    }
    
    /**
     * Gets the "IBAN" element
     */
    public java.lang.String getIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    public tr.com.mkk.ksp.common.message.v0005.IBAN xgetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.IBAN target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.IBAN)get_store().find_element_user(IBAN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "IBAN" element
     */
    public boolean isSetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IBAN$4) != 0;
        }
    }
    
    /**
     * Sets the "IBAN" element
     */
    public void setIBAN(java.lang.String iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(IBAN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(IBAN$4);
            }
            target.setStringValue(iban);
        }
    }
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    public void xsetIBAN(tr.com.mkk.ksp.common.message.v0005.IBAN iban)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.IBAN target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.IBAN)get_store().find_element_user(IBAN$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.IBAN)get_store().add_element_user(IBAN$4);
            }
            target.set(iban);
        }
    }
    
    /**
     * Unsets the "IBAN" element
     */
    public void unsetIBAN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IBAN$4, 0);
        }
    }
    
    /**
     * Gets the "OpenReasonCode" element
     */
    public java.lang.String getOpenReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENREASONCODE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpenReasonCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode xgetOpenReasonCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode)get_store().find_element_user(OPENREASONCODE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "OpenReasonCode" element
     */
    public void setOpenReasonCode(java.lang.String openReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENREASONCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENREASONCODE$6);
            }
            target.setStringValue(openReasonCode);
        }
    }
    
    /**
     * Sets (as xml) the "OpenReasonCode" element
     */
    public void xsetOpenReasonCode(tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode openReasonCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode)get_store().find_element_user(OPENREASONCODE$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountOpenReasonCode)get_store().add_element_user(OPENREASONCODE$6);
            }
            target.set(openReasonCode);
        }
    }
    
    /**
     * Gets the "ProcessStatus" element
     */
    public java.lang.String getProcessStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSSTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProcessStatus" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus xgetProcessStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().find_element_user(PROCESSSTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProcessStatus" element
     */
    public void setProcessStatus(java.lang.String processStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSSTATUS$8);
            }
            target.setStringValue(processStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ProcessStatus" element
     */
    public void xsetProcessStatus(tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus processStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().find_element_user(PROCESSSTATUS$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().add_element_user(PROCESSSTATUS$8);
            }
            target.set(processStatus);
        }
    }
    
    /**
     * Gets the "AccClass" element
     */
    public java.lang.String getAccClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCCLASS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccClass" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountClassCode xgetAccClass()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountClassCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountClassCode)get_store().find_element_user(ACCCLASS$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AccClass" element
     */
    public void setAccClass(java.lang.String accClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCCLASS$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCCLASS$10);
            }
            target.setStringValue(accClass);
        }
    }
    
    /**
     * Sets (as xml) the "AccClass" element
     */
    public void xsetAccClass(tr.com.mkk.ksp.common.message.v0005.AccountClassCode accClass)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountClassCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountClassCode)get_store().find_element_user(ACCCLASS$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountClassCode)get_store().add_element_user(ACCCLASS$10);
            }
            target.set(accClass);
        }
    }
    
    /**
     * Gets the "CsdInstCode" element
     */
    public java.lang.String getCsdInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CsdInstCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CsdInstCode" element
     */
    public boolean isSetCsdInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CSDINSTCODE$12) != 0;
        }
    }
    
    /**
     * Sets the "CsdInstCode" element
     */
    public void setCsdInstCode(java.lang.String csdInstCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSDINSTCODE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSDINSTCODE$12);
            }
            target.setStringValue(csdInstCode);
        }
    }
    
    /**
     * Sets (as xml) the "CsdInstCode" element
     */
    public void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(CSDINSTCODE$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(CSDINSTCODE$12);
            }
            target.set(csdInstCode);
        }
    }
    
    /**
     * Unsets the "CsdInstCode" element
     */
    public void unsetCsdInstCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CSDINSTCODE$12, 0);
        }
    }
    
    /**
     * Gets the "PortfolioCode" element
     */
    public java.lang.String getPortfolioCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PORTFOLIOCODE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PortfolioCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PortfolioCode xgetPortfolioCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PortfolioCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().find_element_user(PORTFOLIOCODE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "PortfolioCode" element
     */
    public boolean isSetPortfolioCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PORTFOLIOCODE$14) != 0;
        }
    }
    
    /**
     * Sets the "PortfolioCode" element
     */
    public void setPortfolioCode(java.lang.String portfolioCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PORTFOLIOCODE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PORTFOLIOCODE$14);
            }
            target.setStringValue(portfolioCode);
        }
    }
    
    /**
     * Sets (as xml) the "PortfolioCode" element
     */
    public void xsetPortfolioCode(tr.com.mkk.ksp.common.message.v0005.PortfolioCode portfolioCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PortfolioCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().find_element_user(PORTFOLIOCODE$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().add_element_user(PORTFOLIOCODE$14);
            }
            target.set(portfolioCode);
        }
    }
    
    /**
     * Unsets the "PortfolioCode" element
     */
    public void unsetPortfolioCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PORTFOLIOCODE$14, 0);
        }
    }
    
    /**
     * Gets the "InvestmentFundCHMbrCode" element
     */
    public java.lang.String getInvestmentFundCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InvestmentFundCHMbrCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "InvestmentFundCHMbrCode" element
     */
    public boolean isSetInvestmentFundCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVESTMENTFUNDCHMBRCODE$16) != 0;
        }
    }
    
    /**
     * Sets the "InvestmentFundCHMbrCode" element
     */
    public void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$16);
            }
            target.setStringValue(investmentFundCHMbrCode);
        }
    }
    
    /**
     * Sets (as xml) the "InvestmentFundCHMbrCode" element
     */
    public void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$16);
            }
            target.set(investmentFundCHMbrCode);
        }
    }
    
    /**
     * Unsets the "InvestmentFundCHMbrCode" element
     */
    public void unsetInvestmentFundCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVESTMENTFUNDCHMBRCODE$16, 0);
        }
    }
    
    /**
     * Gets the "TrustCompanyCHMbrCode" element
     */
    public java.lang.String getTrustCompanyCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrustCompanyCHMbrCode" element
     */
    public tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetTrustCompanyCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrustCompanyCHMbrCode" element
     */
    public boolean isSetTrustCompanyCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRUSTCOMPANYCHMBRCODE$18) != 0;
        }
    }
    
    /**
     * Sets the "TrustCompanyCHMbrCode" element
     */
    public void setTrustCompanyCHMbrCode(java.lang.String trustCompanyCHMbrCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRUSTCOMPANYCHMBRCODE$18);
            }
            target.setStringValue(trustCompanyCHMbrCode);
        }
    }
    
    /**
     * Sets (as xml) the "TrustCompanyCHMbrCode" element
     */
    public void xsetTrustCompanyCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode trustCompanyCHMbrCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.CHMemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(TRUSTCOMPANYCHMBRCODE$18);
            }
            target.set(trustCompanyCHMbrCode);
        }
    }
    
    /**
     * Unsets the "TrustCompanyCHMbrCode" element
     */
    public void unsetTrustCompanyCHMbrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRUSTCOMPANYCHMBRCODE$18, 0);
        }
    }
    
    /**
     * Gets the "RegisteredBearedAccount" element
     */
    public java.lang.String getRegisteredBearedAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTEREDBEAREDACCOUNT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RegisteredBearedAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount xgetRegisteredBearedAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount)get_store().find_element_user(REGISTEREDBEAREDACCOUNT$20, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RegisteredBearedAccount" element
     */
    public void setRegisteredBearedAccount(java.lang.String registeredBearedAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTEREDBEAREDACCOUNT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTEREDBEAREDACCOUNT$20);
            }
            target.setStringValue(registeredBearedAccount);
        }
    }
    
    /**
     * Sets (as xml) the "RegisteredBearedAccount" element
     */
    public void xsetRegisteredBearedAccount(tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount registeredBearedAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount)get_store().find_element_user(REGISTEREDBEAREDACCOUNT$20, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.BearedOrRegisteredAccount)get_store().add_element_user(REGISTEREDBEAREDACCOUNT$20);
            }
            target.set(registeredBearedAccount);
        }
    }
    
    /**
     * Gets the "AccountJointType" element
     */
    public java.lang.String getAccountJointType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTJOINTTYPE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountJointType" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountJointType xgetAccountJointType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountJointType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountJointType)get_store().find_element_user(ACCOUNTJOINTTYPE$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccountJointType" element
     */
    public boolean isSetAccountJointType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTJOINTTYPE$22) != 0;
        }
    }
    
    /**
     * Sets the "AccountJointType" element
     */
    public void setAccountJointType(java.lang.String accountJointType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTJOINTTYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTJOINTTYPE$22);
            }
            target.setStringValue(accountJointType);
        }
    }
    
    /**
     * Sets (as xml) the "AccountJointType" element
     */
    public void xsetAccountJointType(tr.com.mkk.ksp.common.message.v0005.AccountJointType accountJointType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountJointType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountJointType)get_store().find_element_user(ACCOUNTJOINTTYPE$22, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountJointType)get_store().add_element_user(ACCOUNTJOINTTYPE$22);
            }
            target.set(accountJointType);
        }
    }
    
    /**
     * Unsets the "AccountJointType" element
     */
    public void unsetAccountJointType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTJOINTTYPE$22, 0);
        }
    }
    
    /**
     * Gets the "InvsBlockage" element
     */
    public java.lang.String getInvsBlockage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSBLOCKAGE$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InvsBlockage" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetInvsBlockage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(INVSBLOCKAGE$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "InvsBlockage" element
     */
    public boolean isSetInvsBlockage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INVSBLOCKAGE$24) != 0;
        }
    }
    
    /**
     * Sets the "InvsBlockage" element
     */
    public void setInvsBlockage(java.lang.String invsBlockage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSBLOCKAGE$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSBLOCKAGE$24);
            }
            target.setStringValue(invsBlockage);
        }
    }
    
    /**
     * Sets (as xml) the "InvsBlockage" element
     */
    public void xsetInvsBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo invsBlockage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(INVSBLOCKAGE$24, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(INVSBLOCKAGE$24);
            }
            target.set(invsBlockage);
        }
    }
    
    /**
     * Unsets the "InvsBlockage" element
     */
    public void unsetInvsBlockage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INVSBLOCKAGE$24, 0);
        }
    }
    
    /**
     * Gets the "VOB" element
     */
    public java.lang.String getVOB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VOB$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "VOB" element
     */
    public tr.com.mkk.ksp.common.message.v0005.YesNo xgetVOB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(VOB$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "VOB" element
     */
    public boolean isSetVOB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VOB$26) != 0;
        }
    }
    
    /**
     * Sets the "VOB" element
     */
    public void setVOB(java.lang.String vob)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VOB$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VOB$26);
            }
            target.setStringValue(vob);
        }
    }
    
    /**
     * Sets (as xml) the "VOB" element
     */
    public void xsetVOB(tr.com.mkk.ksp.common.message.v0005.YesNo vob)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(VOB$26, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(VOB$26);
            }
            target.set(vob);
        }
    }
    
    /**
     * Unsets the "VOB" element
     */
    public void unsetVOB()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VOB$26, 0);
        }
    }
}
