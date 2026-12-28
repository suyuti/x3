/*
 * XML Type:  PLDetail
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.PLDetail
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML PLDetail(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class PLDetailImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.PLDetail
{
    private static final long serialVersionUID = 1L;
    
    public PLDetailImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLCUSTODIANMEMBER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLCustodianMember");
    private static final javax.xml.namespace.QName PLCUSTODIANACCOUNT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLCustodianAccount");
    private static final javax.xml.namespace.QName PLCUSTODIANSUBACCOUNT$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLCustodianSubAccount");
    private static final javax.xml.namespace.QName PLSENDERMEMBER$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLSenderMember");
    private static final javax.xml.namespace.QName PLSENDERACCOUNT$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLSenderAccount");
    private static final javax.xml.namespace.QName PLREASON$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLReason");
    private static final javax.xml.namespace.QName PLREFERENCE$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLReference");
    
    
    /**
     * Gets the "PLCustodianMember" element
     */
    public java.lang.String getPLCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLCustodianMember" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLCustodianMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLCUSTODIANMEMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLCustodianMember" element
     */
    public void setPLCustodianMember(java.lang.String plCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCUSTODIANMEMBER$0);
            }
            target.setStringValue(plCustodianMember);
        }
    }
    
    /**
     * Sets (as xml) the "PLCustodianMember" element
     */
    public void xsetPLCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode plCustodianMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLCUSTODIANMEMBER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(PLCUSTODIANMEMBER$0);
            }
            target.set(plCustodianMember);
        }
    }
    
    /**
     * Gets the "PLCustodianAccount" element
     */
    public java.lang.String getPLCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLCustodianAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCustodianAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCUSTODIANACCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLCustodianAccount" element
     */
    public void setPLCustodianAccount(java.lang.String plCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCUSTODIANACCOUNT$2);
            }
            target.setStringValue(plCustodianAccount);
        }
    }
    
    /**
     * Sets (as xml) the "PLCustodianAccount" element
     */
    public void xsetPLCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCustodianAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLCUSTODIANACCOUNT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLCUSTODIANACCOUNT$2);
            }
            target.set(plCustodianAccount);
        }
    }
    
    /**
     * Gets the "PLCustodianSubAccount" element
     */
    public java.lang.String getPLCustodianSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANSUBACCOUNT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLCustodianSubAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCustodianSubAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCUSTODIANSUBACCOUNT$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLCustodianSubAccount" element
     */
    public void setPLCustodianSubAccount(java.lang.String plCustodianSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLCUSTODIANSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLCUSTODIANSUBACCOUNT$4);
            }
            target.setStringValue(plCustodianSubAccount);
        }
    }
    
    /**
     * Sets (as xml) the "PLCustodianSubAccount" element
     */
    public void xsetPLCustodianSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCustodianSubAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(PLCUSTODIANSUBACCOUNT$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(PLCUSTODIANSUBACCOUNT$4);
            }
            target.set(plCustodianSubAccount);
        }
    }
    
    /**
     * Gets the "PLSenderMember" element
     */
    public java.lang.String getPLSenderMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERMEMBER$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLSenderMember" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLSenderMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDERMEMBER$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLSenderMember" element
     */
    public void setPLSenderMember(java.lang.String plSenderMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERMEMBER$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDERMEMBER$6);
            }
            target.setStringValue(plSenderMember);
        }
    }
    
    /**
     * Sets (as xml) the "PLSenderMember" element
     */
    public void xsetPLSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode plSenderMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDERMEMBER$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(PLSENDERMEMBER$6);
            }
            target.set(plSenderMember);
        }
    }
    
    /**
     * Gets the "PLSenderAccount" element
     */
    public java.lang.String getPLSenderAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERACCOUNT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLSenderAccount" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSenderAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDERACCOUNT$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLSenderAccount" element
     */
    public void setPLSenderAccount(java.lang.String plSenderAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERACCOUNT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDERACCOUNT$8);
            }
            target.setStringValue(plSenderAccount);
        }
    }
    
    /**
     * Sets (as xml) the "PLSenderAccount" element
     */
    public void xsetPLSenderAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSenderAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDERACCOUNT$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDERACCOUNT$8);
            }
            target.set(plSenderAccount);
        }
    }
    
    /**
     * Gets the "PLReason" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$10, 0);
            if (target == null)
            {
                return null;
            }
            return (tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLReason" element
     */
    public tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLReason" element
     */
    public void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$10);
            }
            target.setEnumValue(plReason);
        }
    }
    
    /**
     * Sets (as xml) the "PLReason" element
     */
    public void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.PLReasonCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$10);
            }
            target.set(plReason);
        }
    }
    
    /**
     * Gets the "PLReference" element
     */
    public java.lang.String getPLReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREFERENCE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PLReference" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREFERENCE$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PLReference" element
     */
    public void setPLReference(java.lang.String plReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREFERENCE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREFERENCE$12);
            }
            target.setStringValue(plReference);
        }
    }
    
    /**
     * Sets (as xml) the "PLReference" element
     */
    public void xsetPLReference(tr.com.mkk.ksp.common.message.v0005.MessageReference plReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReference target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREFERENCE$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREFERENCE$12);
            }
            target.set(plReference);
        }
    }
}
