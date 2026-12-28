/*
 * An XML document type.
 * Localname: AccessControl
 * Namespace: http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.impl;
/**
 * A document containing one AccessControl(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class AccessControlDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument
{
    private static final long serialVersionUID = 1L;
    
    public AccessControlDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCESSCONTROL$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "AccessControl");
    
    
    /**
     * Gets the "AccessControl" element
     */
    public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl getAccessControl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl target = null;
            target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl)get_store().find_element_user(ACCESSCONTROL$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AccessControl" element
     */
    public void setAccessControl(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl accessControl)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl target = null;
            target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl)get_store().find_element_user(ACCESSCONTROL$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl)get_store().add_element_user(ACCESSCONTROL$0);
            }
            target.set(accessControl);
        }
    }
    
    /**
     * Appends and returns a new empty "AccessControl" element
     */
    public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl addNewAccessControl()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl target = null;
            target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl)get_store().add_element_user(ACCESSCONTROL$0);
            return target;
        }
    }
    /**
     * An XML AccessControl(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class AccessControlImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl
    {
        private static final long serialVersionUID = 1L;
        
        public AccessControlImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations target = null;
                target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "Operations" element
         */
        public void setOperations(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations target = null;
                target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations target = null;
                target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName AUTHINVBYACCOUNTNO$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "AuthInvByAccountNo");
            private static final javax.xml.namespace.QName AUTHINVBYREGISTRYNO$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "AuthInvByRegistryNo");
            private static final javax.xml.namespace.QName CREATEINVREGNOPASSWD$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "CreateInvRegNoPasswd");
            private static final javax.xml.namespace.QName CHANGEINVREGNOPASSWD$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "ChangeInvRegNoPasswd");
            private static final javax.xml.namespace.QName FORGETINVREGNOPASSWD$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "ForgetInvRegNoPasswd");
            
            
            /**
             * Gets the "AuthInvByAccountNo" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo getAuthInvByAccountNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo)get_store().find_element_user(AUTHINVBYACCOUNTNO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "AuthInvByAccountNo" element
             */
            public boolean isSetAuthInvByAccountNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(AUTHINVBYACCOUNTNO$0) != 0;
                }
            }
            
            /**
             * Sets the "AuthInvByAccountNo" element
             */
            public void setAuthInvByAccountNo(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo authInvByAccountNo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo)get_store().find_element_user(AUTHINVBYACCOUNTNO$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo)get_store().add_element_user(AUTHINVBYACCOUNTNO$0);
                    }
                    target.set(authInvByAccountNo);
                }
            }
            
            /**
             * Appends and returns a new empty "AuthInvByAccountNo" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo addNewAuthInvByAccountNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo)get_store().add_element_user(AUTHINVBYACCOUNTNO$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "AuthInvByAccountNo" element
             */
            public void unsetAuthInvByAccountNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(AUTHINVBYACCOUNTNO$0, 0);
                }
            }
            
            /**
             * Gets the "AuthInvByRegistryNo" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo getAuthInvByRegistryNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo)get_store().find_element_user(AUTHINVBYREGISTRYNO$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "AuthInvByRegistryNo" element
             */
            public boolean isSetAuthInvByRegistryNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(AUTHINVBYREGISTRYNO$2) != 0;
                }
            }
            
            /**
             * Sets the "AuthInvByRegistryNo" element
             */
            public void setAuthInvByRegistryNo(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo authInvByRegistryNo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo)get_store().find_element_user(AUTHINVBYREGISTRYNO$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo)get_store().add_element_user(AUTHINVBYREGISTRYNO$2);
                    }
                    target.set(authInvByRegistryNo);
                }
            }
            
            /**
             * Appends and returns a new empty "AuthInvByRegistryNo" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo addNewAuthInvByRegistryNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo)get_store().add_element_user(AUTHINVBYREGISTRYNO$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "AuthInvByRegistryNo" element
             */
            public void unsetAuthInvByRegistryNo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(AUTHINVBYREGISTRYNO$2, 0);
                }
            }
            
            /**
             * Gets the "CreateInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd getCreateInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd)get_store().find_element_user(CREATEINVREGNOPASSWD$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreateInvRegNoPasswd" element
             */
            public boolean isSetCreateInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREATEINVREGNOPASSWD$4) != 0;
                }
            }
            
            /**
             * Sets the "CreateInvRegNoPasswd" element
             */
            public void setCreateInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd createInvRegNoPasswd)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd)get_store().find_element_user(CREATEINVREGNOPASSWD$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd)get_store().add_element_user(CREATEINVREGNOPASSWD$4);
                    }
                    target.set(createInvRegNoPasswd);
                }
            }
            
            /**
             * Appends and returns a new empty "CreateInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd addNewCreateInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd)get_store().add_element_user(CREATEINVREGNOPASSWD$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreateInvRegNoPasswd" element
             */
            public void unsetCreateInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREATEINVREGNOPASSWD$4, 0);
                }
            }
            
            /**
             * Gets the "ChangeInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd getChangeInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd)get_store().find_element_user(CHANGEINVREGNOPASSWD$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ChangeInvRegNoPasswd" element
             */
            public boolean isSetChangeInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CHANGEINVREGNOPASSWD$6) != 0;
                }
            }
            
            /**
             * Sets the "ChangeInvRegNoPasswd" element
             */
            public void setChangeInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd changeInvRegNoPasswd)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd)get_store().find_element_user(CHANGEINVREGNOPASSWD$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd)get_store().add_element_user(CHANGEINVREGNOPASSWD$6);
                    }
                    target.set(changeInvRegNoPasswd);
                }
            }
            
            /**
             * Appends and returns a new empty "ChangeInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd addNewChangeInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd)get_store().add_element_user(CHANGEINVREGNOPASSWD$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ChangeInvRegNoPasswd" element
             */
            public void unsetChangeInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CHANGEINVREGNOPASSWD$6, 0);
                }
            }
            
            /**
             * Gets the "ForgetInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd getForgetInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd)get_store().find_element_user(FORGETINVREGNOPASSWD$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ForgetInvRegNoPasswd" element
             */
            public boolean isSetForgetInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(FORGETINVREGNOPASSWD$8) != 0;
                }
            }
            
            /**
             * Sets the "ForgetInvRegNoPasswd" element
             */
            public void setForgetInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd forgetInvRegNoPasswd)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd)get_store().find_element_user(FORGETINVREGNOPASSWD$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd)get_store().add_element_user(FORGETINVREGNOPASSWD$8);
                    }
                    target.set(forgetInvRegNoPasswd);
                }
            }
            
            /**
             * Appends and returns a new empty "ForgetInvRegNoPasswd" element
             */
            public tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd addNewForgetInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd target = null;
                    target = (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd)get_store().add_element_user(FORGETINVREGNOPASSWD$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "ForgetInvRegNoPasswd" element
             */
            public void unsetForgetInvRegNoPasswd()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(FORGETINVREGNOPASSWD$8, 0);
                }
            }
            /**
             * An XML AuthInvByAccountNo(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class AuthInvByAccountNoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo
            {
                private static final long serialVersionUID = 1L;
                
                public AuthInvByAccountNoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MEMBERCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "MemberCode");
                private static final javax.xml.namespace.QName MEMBERACCOUNTNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "MemberAccountNo");
                private static final javax.xml.namespace.QName ACCOUNTPASSWORD$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "AccountPassword");
                private static final javax.xml.namespace.QName INVIDENTITYNUMBER$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "InvIdentityNumber");
                
                
                /**
                 * Gets the "MemberCode" element
                 */
                public java.lang.String getMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberCode" element
                 */
                public void setMemberCode(java.lang.String memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.setStringValue(memberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberCode" element
                 */
                public void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$0);
                      }
                      target.set(memberCode);
                    }
                }
                
                /**
                 * Gets the "MemberAccountNo" element
                 */
                public java.lang.String getMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                public void setMemberAccountNo(java.lang.String memberAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERACCOUNTNO$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERACCOUNTNO$2);
                      }
                      target.setStringValue(memberAccountNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                public void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(MEMBERACCOUNTNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(MEMBERACCOUNTNO$2);
                      }
                      target.set(memberAccountNo);
                    }
                }
                
                /**
                 * Gets the "AccountPassword" element
                 */
                public java.lang.String getAccountPassword()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTPASSWORD$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "AccountPassword" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AccountPassword xgetAccountPassword()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountPassword)get_store().find_element_user(ACCOUNTPASSWORD$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "AccountPassword" element
                 */
                public void setAccountPassword(java.lang.String accountPassword)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTPASSWORD$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTPASSWORD$4);
                      }
                      target.setStringValue(accountPassword);
                    }
                }
                
                /**
                 * Sets (as xml) the "AccountPassword" element
                 */
                public void xsetAccountPassword(tr.com.mkk.ksp.common.message.v0005.AccountPassword accountPassword)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AccountPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountPassword)get_store().find_element_user(ACCOUNTPASSWORD$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountPassword)get_store().add_element_user(ACCOUNTPASSWORD$4);
                      }
                      target.set(accountPassword);
                    }
                }
                
                /**
                 * Gets the "InvIdentityNumber" element
                 */
                public java.lang.String getInvIdentityNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvIdentityNumber" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetInvIdentityNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$6, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "InvIdentityNumber" element
                 */
                public boolean isSetInvIdentityNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVIDENTITYNUMBER$6) != 0;
                    }
                }
                
                /**
                 * Sets the "InvIdentityNumber" element
                 */
                public void setInvIdentityNumber(java.lang.String invIdentityNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVIDENTITYNUMBER$6);
                      }
                      target.setStringValue(invIdentityNumber);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvIdentityNumber" element
                 */
                public void xsetInvIdentityNumber(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber invIdentityNumber)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(INVIDENTITYNUMBER$6);
                      }
                      target.set(invIdentityNumber);
                    }
                }
                
                /**
                 * Unsets the "InvIdentityNumber" element
                 */
                public void unsetInvIdentityNumber()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVIDENTITYNUMBER$6, 0);
                    }
                }
            }
            /**
             * An XML AuthInvByRegistryNo(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class AuthInvByRegistryNoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo
            {
                private static final long serialVersionUID = 1L;
                
                public AuthInvByRegistryNoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName REGNOPASSWD$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "RegNoPasswd");
                
                
                /**
                 * Gets the "RegistryNo" element
                 */
                public java.lang.String getRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RegistryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RegistryNo" element
                 */
                public void setRegistryNo(java.lang.String registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.setStringValue(registryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RegistryNo" element
                 */
                public void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.set(registryNo);
                    }
                }
                
                /**
                 * Gets the "RegNoPasswd" element
                 */
                public java.lang.String getRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RegNoPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(REGNOPASSWD$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RegNoPasswd" element
                 */
                public void setRegNoPasswd(java.lang.String regNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGNOPASSWD$2);
                      }
                      target.setStringValue(regNoPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "RegNoPasswd" element
                 */
                public void xsetRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword regNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(REGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(REGNOPASSWD$2);
                      }
                      target.set(regNoPasswd);
                    }
                }
            }
            /**
             * An XML CreateInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class CreateInvRegNoPasswdImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd
            {
                private static final long serialVersionUID = 1L;
                
                public CreateInvRegNoPasswdImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName NEWREGNOPASSWD$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "NewRegNoPasswd");
                
                
                /**
                 * Gets the "RegistryNo" element
                 */
                public java.lang.String getRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RegistryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RegistryNo" element
                 */
                public void setRegistryNo(java.lang.String registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.setStringValue(registryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RegistryNo" element
                 */
                public void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.set(registryNo);
                    }
                }
                
                /**
                 * Gets the "NewRegNoPasswd" element
                 */
                public java.lang.String getNewRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "NewRegNoPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOPASSWD$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "NewRegNoPasswd" element
                 */
                public void setNewRegNoPasswd(java.lang.String newRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWREGNOPASSWD$2);
                      }
                      target.setStringValue(newRegNoPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "NewRegNoPasswd" element
                 */
                public void xsetNewRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(NEWREGNOPASSWD$2);
                      }
                      target.set(newRegNoPasswd);
                    }
                }
            }
            /**
             * An XML ChangeInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class ChangeInvRegNoPasswdImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd
            {
                private static final long serialVersionUID = 1L;
                
                public ChangeInvRegNoPasswdImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName CURRENTREGNOPASSWD$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "CurrentRegNoPasswd");
                private static final javax.xml.namespace.QName NEWREGNOPASSWD$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "NewRegNoPasswd");
                private static final javax.xml.namespace.QName NEWREGNOCONFIRMATIONPASSWD$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "NewRegNoConfirmationPasswd");
                
                
                /**
                 * Gets the "RegistryNo" element
                 */
                public java.lang.String getRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RegistryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RegistryNo" element
                 */
                public void setRegistryNo(java.lang.String registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.setStringValue(registryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RegistryNo" element
                 */
                public void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.set(registryNo);
                    }
                }
                
                /**
                 * Gets the "CurrentRegNoPasswd" element
                 */
                public java.lang.String getCurrentRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CurrentRegNoPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetCurrentRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(CURRENTREGNOPASSWD$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CurrentRegNoPasswd" element
                 */
                public void setCurrentRegNoPasswd(java.lang.String currentRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURRENTREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURRENTREGNOPASSWD$2);
                      }
                      target.setStringValue(currentRegNoPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "CurrentRegNoPasswd" element
                 */
                public void xsetCurrentRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword currentRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(CURRENTREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(CURRENTREGNOPASSWD$2);
                      }
                      target.set(currentRegNoPasswd);
                    }
                }
                
                /**
                 * Gets the "NewRegNoPasswd" element
                 */
                public java.lang.String getNewRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOPASSWD$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "NewRegNoPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOPASSWD$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "NewRegNoPasswd" element
                 */
                public void setNewRegNoPasswd(java.lang.String newRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOPASSWD$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWREGNOPASSWD$4);
                      }
                      target.setStringValue(newRegNoPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "NewRegNoPasswd" element
                 */
                public void xsetNewRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOPASSWD$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(NEWREGNOPASSWD$4);
                      }
                      target.set(newRegNoPasswd);
                    }
                }
                
                /**
                 * Gets the "NewRegNoConfirmationPasswd" element
                 */
                public java.lang.String getNewRegNoConfirmationPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOCONFIRMATIONPASSWD$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "NewRegNoConfirmationPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoConfirmationPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOCONFIRMATIONPASSWD$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "NewRegNoConfirmationPasswd" element
                 */
                public void setNewRegNoConfirmationPasswd(java.lang.String newRegNoConfirmationPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWREGNOCONFIRMATIONPASSWD$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWREGNOCONFIRMATIONPASSWD$6);
                      }
                      target.setStringValue(newRegNoConfirmationPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "NewRegNoConfirmationPasswd" element
                 */
                public void xsetNewRegNoConfirmationPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoConfirmationPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(NEWREGNOCONFIRMATIONPASSWD$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(NEWREGNOCONFIRMATIONPASSWD$6);
                      }
                      target.set(newRegNoConfirmationPasswd);
                    }
                }
            }
            /**
             * An XML ForgetInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class ForgetInvRegNoPasswdImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd
            {
                private static final long serialVersionUID = 1L;
                
                public ForgetInvRegNoPasswdImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "RegistryNo");
                private static final javax.xml.namespace.QName FORGETREGNOPASSWD$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "ForgetRegNoPasswd");
                private static final javax.xml.namespace.QName MEMBERCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001", "MemberCode");
                
                
                /**
                 * Gets the "RegistryNo" element
                 */
                public java.lang.String getRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "RegistryNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "RegistryNo" element
                 */
                public void setRegistryNo(java.lang.String registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.setStringValue(registryNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "RegistryNo" element
                 */
                public void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().find_element_user(REGISTRYNO$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber)get_store().add_element_user(REGISTRYNO$0);
                      }
                      target.set(registryNo);
                    }
                }
                
                /**
                 * Gets the "ForgetRegNoPasswd" element
                 */
                public java.lang.String getForgetRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORGETREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ForgetRegNoPasswd" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetForgetRegNoPasswd()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(FORGETREGNOPASSWD$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ForgetRegNoPasswd" element
                 */
                public void setForgetRegNoPasswd(java.lang.String forgetRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FORGETREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FORGETREGNOPASSWD$2);
                      }
                      target.setStringValue(forgetRegNoPasswd);
                    }
                }
                
                /**
                 * Sets (as xml) the "ForgetRegNoPasswd" element
                 */
                public void xsetForgetRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword forgetRegNoPasswd)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().find_element_user(FORGETREGNOPASSWD$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword)get_store().add_element_user(FORGETREGNOPASSWD$2);
                      }
                      target.set(forgetRegNoPasswd);
                    }
                }
                
                /**
                 * Gets the "MemberCode" element
                 */
                public java.lang.String getMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MemberCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MemberCode" element
                 */
                public void setMemberCode(java.lang.String memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERCODE$4);
                      }
                      target.setStringValue(memberCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "MemberCode" element
                 */
                public void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(MEMBERCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(MEMBERCODE$4);
                      }
                      target.set(memberCode);
                    }
                }
            }
        }
    }
}
