/*
 * XML Type:  PLDetail1
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.PLDetail1
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML PLDetail1(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class PLDetail1Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.PLDetail1
{
    private static final long serialVersionUID = 1L;
    
    public PLDetail1Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PLSENDERMEMBER$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLSenderMember");
    private static final javax.xml.namespace.QName PLSENDERACCOUNT$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLSenderAccount");
    private static final javax.xml.namespace.QName PLREASON$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLReason");
    private static final javax.xml.namespace.QName PLREFERENCE$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PLReference");
    
    
    /**
     * Gets the "PLSenderMember" element
     */
    public java.lang.String getPLSenderMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERMEMBER$0, 0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDERMEMBER$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERMEMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDERMEMBER$0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(PLSENDERMEMBER$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(PLSENDERMEMBER$0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERACCOUNT$2, 0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDERACCOUNT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLSENDERACCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLSENDERACCOUNT$2);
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
            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(PLSENDERACCOUNT$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(PLSENDERACCOUNT$2);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$4, 0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREASON$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREASON$4);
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
            target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().find_element_user(PLREASON$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.PLReasonCode)get_store().add_element_user(PLREASON$4);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREFERENCE$6, 0);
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
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREFERENCE$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PLREFERENCE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PLREFERENCE$6);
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
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().find_element_user(PLREFERENCE$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessageReference)get_store().add_element_user(PLREFERENCE$6);
            }
            target.set(plReference);
        }
    }
}
