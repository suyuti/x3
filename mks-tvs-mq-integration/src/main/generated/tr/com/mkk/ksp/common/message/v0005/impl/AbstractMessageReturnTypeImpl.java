/*
 * XML Type:  AbstractMessageReturnType
 * Namespace: http://ksp.mkk.com.tr/common/message/v0_005
 * Java type: tr.com.mkk.ksp.common.message.v0005.AbstractMessageReturnType
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.common.message.v0005.impl;
/**
 * An XML AbstractMessageReturnType(@http://ksp.mkk.com.tr/common/message/v0_005).
 *
 * This is a complex type.
 */
public class AbstractMessageReturnTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.common.message.v0005.AbstractMessageReturnType
{
    private static final long serialVersionUID = 1L;
    
    public AbstractMessageReturnTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TYPE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Type");
    private static final javax.xml.namespace.QName FUNCTION$2 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Function");
    private static final javax.xml.namespace.QName VERSION$4 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Version");
    private static final javax.xml.namespace.QName PREPERATIONDATE$6 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "PreperationDate");
    private static final javax.xml.namespace.QName SENDER$8 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Sender");
    private static final javax.xml.namespace.QName SENDERMEMBER$10 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "SenderMember");
    private static final javax.xml.namespace.QName RECEIVER$12 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Receiver");
    private static final javax.xml.namespace.QName MKKSENDERREFERENCE$14 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "MKKSenderReference");
    private static final javax.xml.namespace.QName SIGN$16 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Sign");
    private static final javax.xml.namespace.QName PASSWORD$18 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/common/message/v0_005", "Password");
    
    
    /**
     * Gets the "Type" element
     */
    public java.lang.String getType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Type" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode xgetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode)get_store().find_element_user(TYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Type" element
     */
    public void setType(java.lang.String type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TYPE$0);
            }
            target.setStringValue(type);
        }
    }
    
    /**
     * Sets (as xml) the "Type" element
     */
    public void xsetType(tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessageReturnTypeCode)get_store().add_element_user(TYPE$0);
            }
            target.set(type);
        }
    }
    
    /**
     * Gets the "Function" element
     */
    public java.lang.String getFunction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTION$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Function" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetFunction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(FUNCTION$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Function" element
     */
    public void setFunction(java.lang.String function)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCTION$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCTION$2);
            }
            target.setStringValue(function);
        }
    }
    
    /**
     * Sets (as xml) the "Function" element
     */
    public void xsetFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode function)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().find_element_user(FUNCTION$2, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode)get_store().add_element_user(FUNCTION$2);
            }
            target.set(function);
        }
    }
    
    /**
     * Gets the "Version" element
     */
    public java.lang.String getVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VERSION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Version" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MessageVersionCode xgetVersion()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageVersionCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageVersionCode)get_store().find_element_user(VERSION$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Version" element
     */
    public void setVersion(java.lang.String version)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VERSION$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VERSION$4);
            }
            target.setStringValue(version);
        }
    }
    
    /**
     * Sets (as xml) the "Version" element
     */
    public void xsetVersion(tr.com.mkk.ksp.common.message.v0005.MessageVersionCode version)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MessageVersionCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MessageVersionCode)get_store().find_element_user(VERSION$4, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MessageVersionCode)get_store().add_element_user(VERSION$4);
            }
            target.set(version);
        }
    }
    
    /**
     * Gets the "PreperationDate" element
     */
    public java.lang.String getPreperationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREPERATIONDATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PreperationDate" element
     */
    public tr.com.mkk.ksp.common.message.v0005.DateType xgetPreperationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.DateType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PREPERATIONDATE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "PreperationDate" element
     */
    public void setPreperationDate(java.lang.String preperationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREPERATIONDATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREPERATIONDATE$6);
            }
            target.setStringValue(preperationDate);
        }
    }
    
    /**
     * Sets (as xml) the "PreperationDate" element
     */
    public void xsetPreperationDate(tr.com.mkk.ksp.common.message.v0005.DateType preperationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.DateType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(PREPERATIONDATE$6, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(PREPERATIONDATE$6);
            }
            target.set(preperationDate);
        }
    }
    
    /**
     * Gets the "Sender" element
     */
    public java.lang.String getSender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDER$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Sender" element
     */
    public tr.com.mkk.ksp.common.message.v0005.UserType xgetSender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.UserType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(SENDER$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Sender" element
     */
    public void setSender(java.lang.String sender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDER$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDER$8);
            }
            target.setStringValue(sender);
        }
    }
    
    /**
     * Sets (as xml) the "Sender" element
     */
    public void xsetSender(tr.com.mkk.ksp.common.message.v0005.UserType sender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.UserType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().find_element_user(SENDER$8, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.UserType)get_store().add_element_user(SENDER$8);
            }
            target.set(sender);
        }
    }
    
    /**
     * Gets the "SenderMember" element
     */
    public java.lang.String getSenderMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERMEMBER$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SenderMember" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSenderMember()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDERMEMBER$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SenderMember" element
     */
    public void setSenderMember(java.lang.String senderMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SENDERMEMBER$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SENDERMEMBER$10);
            }
            target.setStringValue(senderMember);
        }
    }
    
    /**
     * Sets (as xml) the "SenderMember" element
     */
    public void xsetSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode senderMember)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(SENDERMEMBER$10, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(SENDERMEMBER$10);
            }
            target.set(senderMember);
        }
    }
    
    /**
     * Gets the "Receiver" element
     */
    public java.lang.String getReceiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVER$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Receiver" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetReceiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RECEIVER$12, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Receiver" element
     */
    public void setReceiver(java.lang.String receiver)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECEIVER$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECEIVER$12);
            }
            target.setStringValue(receiver);
        }
    }
    
    /**
     * Sets (as xml) the "Receiver" element
     */
    public void xsetReceiver(tr.com.mkk.ksp.common.message.v0005.MemberCode receiver)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(RECEIVER$12, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(RECEIVER$12);
            }
            target.set(receiver);
        }
    }
    
    /**
     * Gets the "MKKSenderReference" element
     */
    public java.lang.String getMKKSenderReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKSENDERREFERENCE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MKKSenderReference" element
     */
    public tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetMKKSenderReference()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(MKKSENDERREFERENCE$14, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MKKSenderReference" element
     */
    public void setMKKSenderReference(java.lang.String mkkSenderReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MKKSENDERREFERENCE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MKKSENDERREFERENCE$14);
            }
            target.setStringValue(mkkSenderReference);
        }
    }
    
    /**
     * Sets (as xml) the "MKKSenderReference" element
     */
    public void xsetMKKSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType mkkSenderReference)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().find_element_user(MKKSENDERREFERENCE$14, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType)get_store().add_element_user(MKKSENDERREFERENCE$14);
            }
            target.set(mkkSenderReference);
        }
    }
    
    /**
     * Gets the "Sign" element
     */
    public java.lang.String getSign()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGN$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Sign" element
     */
    public tr.com.mkk.ksp.common.message.v0005.MKKSignType xgetSign()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MKKSignType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MKKSignType)get_store().find_element_user(SIGN$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "Sign" element
     */
    public boolean isSetSign()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGN$16) != 0;
        }
    }
    
    /**
     * Sets the "Sign" element
     */
    public void setSign(java.lang.String sign)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGN$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGN$16);
            }
            target.setStringValue(sign);
        }
    }
    
    /**
     * Sets (as xml) the "Sign" element
     */
    public void xsetSign(tr.com.mkk.ksp.common.message.v0005.MKKSignType sign)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.MKKSignType target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.MKKSignType)get_store().find_element_user(SIGN$16, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.MKKSignType)get_store().add_element_user(SIGN$16);
            }
            target.set(sign);
        }
    }
    
    /**
     * Unsets the "Sign" element
     */
    public void unsetSign()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGN$16, 0);
        }
    }
    
    /**
     * Gets the "Password" element
     */
    public java.lang.String getPassword()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASSWORD$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Password" element
     */
    public tr.com.mkk.ksp.common.message.v0005.Password xgetPassword()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.Password target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.Password)get_store().find_element_user(PASSWORD$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "Password" element
     */
    public boolean isSetPassword()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASSWORD$18) != 0;
        }
    }
    
    /**
     * Sets the "Password" element
     */
    public void setPassword(java.lang.String password)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASSWORD$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PASSWORD$18);
            }
            target.setStringValue(password);
        }
    }
    
    /**
     * Sets (as xml) the "Password" element
     */
    public void xsetPassword(tr.com.mkk.ksp.common.message.v0005.Password password)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.common.message.v0005.Password target = null;
            target = (tr.com.mkk.ksp.common.message.v0005.Password)get_store().find_element_user(PASSWORD$18, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.common.message.v0005.Password)get_store().add_element_user(PASSWORD$18);
            }
            target.set(password);
        }
    }
    
    /**
     * Unsets the "Password" element
     */
    public void unsetPassword()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASSWORD$18, 0);
        }
    }
}
