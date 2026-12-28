/*
 * An XML document type.
 * Localname: SecurityDefaultMessage
 * Namespace: http://ksp.mkk.com.tr/sdd/message/TE/v0_005
 * Java type: tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.sdd.message.te.v0005.impl;
/**
 * A document containing one SecurityDefaultMessage(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005) element.
 *
 * This is a complex type.
 */
public class SecurityDefaultMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public SecurityDefaultMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SECURITYDEFAULTMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecurityDefaultMessage");
    
    
    /**
     * Gets the "SecurityDefaultMessage" element
     */
    public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage getSecurityDefaultMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage target = null;
            target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage)get_store().find_element_user(SECURITYDEFAULTMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SecurityDefaultMessage" element
     */
    public void setSecurityDefaultMessage(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage securityDefaultMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage target = null;
            target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage)get_store().find_element_user(SECURITYDEFAULTMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage)get_store().add_element_user(SECURITYDEFAULTMESSAGE$0);
            }
            target.set(securityDefaultMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "SecurityDefaultMessage" element
     */
    public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage addNewSecurityDefaultMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage target = null;
            target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage)get_store().add_element_user(SECURITYDEFAULTMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML SecurityDefaultMessage(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
     *
     * This is a complex type.
     */
    public static class SecurityDefaultMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage
    {
        private static final long serialVersionUID = 1L;
        
        public SecurityDefaultMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName SECURITYDEFAULTBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecurityDefaultBody");
        
        
        /**
         * Gets the "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "RootMsg" element
         */
        public void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().find_element_user(ROOTMSG$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                }
                target.set(rootMsg);
            }
        }
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        public tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.common.message.v0005.AbstractMessageType target = null;
                target = (tr.com.mkk.ksp.common.message.v0005.AbstractMessageType)get_store().add_element_user(ROOTMSG$0);
                return target;
            }
        }
        
        /**
         * Gets the "SecurityDefaultBody" element
         */
        public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody getSecurityDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody target = null;
                target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody)get_store().find_element_user(SECURITYDEFAULTBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "SecurityDefaultBody" element
         */
        public void setSecurityDefaultBody(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody securityDefaultBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody target = null;
                target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody)get_store().find_element_user(SECURITYDEFAULTBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody)get_store().add_element_user(SECURITYDEFAULTBODY$2);
                }
                target.set(securityDefaultBody);
            }
        }
        
        /**
         * Appends and returns a new empty "SecurityDefaultBody" element
         */
        public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody addNewSecurityDefaultBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody target = null;
                target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody)get_store().add_element_user(SECURITYDEFAULTBODY$2);
                return target;
            }
        }
        /**
         * An XML SecurityDefaultBody(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
         *
         * This is a complex type.
         */
        public static class SecurityDefaultBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody
        {
            private static final long serialVersionUID = 1L;
            
            public SecurityDefaultBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName DEFAULTDEBITCLOSE$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DefaultDebitClose");
            private static final javax.xml.namespace.QName MBRSECDEFAULT$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MbrSecDefault");
            private static final javax.xml.namespace.QName SECDEFAULTCONTRACT$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecDefaultContract");
            private static final javax.xml.namespace.QName CONTRACTCREDITDISTRIBUTION$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ContractCreditDistribution");
            private static final javax.xml.namespace.QName DEFAULTCREDITTRANSFER$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DefaultCreditTransfer");
            private static final javax.xml.namespace.QName CLOSECONTRACTWITHCREDITDEFAULT$10 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseContractWithCreditDefault");
            private static final javax.xml.namespace.QName CREDITDEFAULTWITHCLOSEDEFAULT$12 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CreditDefaultWithCloseDefault");
            private static final javax.xml.namespace.QName CREDITCONTRACTWITHCLOSEDEFAULT$14 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CreditContractWithCloseDefault");
            
            
            /**
             * Gets the "DefaultDebitClose" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose getDefaultDebitClose()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose)get_store().find_element_user(DEFAULTDEBITCLOSE$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DefaultDebitClose" element
             */
            public boolean isSetDefaultDebitClose()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DEFAULTDEBITCLOSE$0) != 0;
                }
            }
            
            /**
             * Sets the "DefaultDebitClose" element
             */
            public void setDefaultDebitClose(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose defaultDebitClose)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose)get_store().find_element_user(DEFAULTDEBITCLOSE$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose)get_store().add_element_user(DEFAULTDEBITCLOSE$0);
                    }
                    target.set(defaultDebitClose);
                }
            }
            
            /**
             * Appends and returns a new empty "DefaultDebitClose" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose addNewDefaultDebitClose()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose)get_store().add_element_user(DEFAULTDEBITCLOSE$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "DefaultDebitClose" element
             */
            public void unsetDefaultDebitClose()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DEFAULTDEBITCLOSE$0, 0);
                }
            }
            
            /**
             * Gets the "MbrSecDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault getMbrSecDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault)get_store().find_element_user(MBRSECDEFAULT$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "MbrSecDefault" element
             */
            public boolean isSetMbrSecDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MBRSECDEFAULT$2) != 0;
                }
            }
            
            /**
             * Sets the "MbrSecDefault" element
             */
            public void setMbrSecDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault mbrSecDefault)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault)get_store().find_element_user(MBRSECDEFAULT$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault)get_store().add_element_user(MBRSECDEFAULT$2);
                    }
                    target.set(mbrSecDefault);
                }
            }
            
            /**
             * Appends and returns a new empty "MbrSecDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault addNewMbrSecDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault)get_store().add_element_user(MBRSECDEFAULT$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "MbrSecDefault" element
             */
            public void unsetMbrSecDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MBRSECDEFAULT$2, 0);
                }
            }
            
            /**
             * Gets the "SecDefaultContract" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract getSecDefaultContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract)get_store().find_element_user(SECDEFAULTCONTRACT$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "SecDefaultContract" element
             */
            public boolean isSetSecDefaultContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(SECDEFAULTCONTRACT$4) != 0;
                }
            }
            
            /**
             * Sets the "SecDefaultContract" element
             */
            public void setSecDefaultContract(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract secDefaultContract)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract)get_store().find_element_user(SECDEFAULTCONTRACT$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract)get_store().add_element_user(SECDEFAULTCONTRACT$4);
                    }
                    target.set(secDefaultContract);
                }
            }
            
            /**
             * Appends and returns a new empty "SecDefaultContract" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract addNewSecDefaultContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract)get_store().add_element_user(SECDEFAULTCONTRACT$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "SecDefaultContract" element
             */
            public void unsetSecDefaultContract()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(SECDEFAULTCONTRACT$4, 0);
                }
            }
            
            /**
             * Gets the "ContractCreditDistribution" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution getContractCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution)get_store().find_element_user(CONTRACTCREDITDISTRIBUTION$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ContractCreditDistribution" element
             */
            public boolean isSetContractCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONTRACTCREDITDISTRIBUTION$6) != 0;
                }
            }
            
            /**
             * Sets the "ContractCreditDistribution" element
             */
            public void setContractCreditDistribution(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution contractCreditDistribution)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution)get_store().find_element_user(CONTRACTCREDITDISTRIBUTION$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution)get_store().add_element_user(CONTRACTCREDITDISTRIBUTION$6);
                    }
                    target.set(contractCreditDistribution);
                }
            }
            
            /**
             * Appends and returns a new empty "ContractCreditDistribution" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution addNewContractCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution)get_store().add_element_user(CONTRACTCREDITDISTRIBUTION$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ContractCreditDistribution" element
             */
            public void unsetContractCreditDistribution()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONTRACTCREDITDISTRIBUTION$6, 0);
                }
            }
            
            /**
             * Gets the "DefaultCreditTransfer" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer getDefaultCreditTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer)get_store().find_element_user(DEFAULTCREDITTRANSFER$8, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "DefaultCreditTransfer" element
             */
            public boolean isSetDefaultCreditTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(DEFAULTCREDITTRANSFER$8) != 0;
                }
            }
            
            /**
             * Sets the "DefaultCreditTransfer" element
             */
            public void setDefaultCreditTransfer(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer defaultCreditTransfer)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer)get_store().find_element_user(DEFAULTCREDITTRANSFER$8, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer)get_store().add_element_user(DEFAULTCREDITTRANSFER$8);
                    }
                    target.set(defaultCreditTransfer);
                }
            }
            
            /**
             * Appends and returns a new empty "DefaultCreditTransfer" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer addNewDefaultCreditTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer)get_store().add_element_user(DEFAULTCREDITTRANSFER$8);
                    return target;
                }
            }
            
            /**
             * Unsets the "DefaultCreditTransfer" element
             */
            public void unsetDefaultCreditTransfer()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(DEFAULTCREDITTRANSFER$8, 0);
                }
            }
            
            /**
             * Gets the "CloseContractWithCreditDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault getCloseContractWithCreditDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault)get_store().find_element_user(CLOSECONTRACTWITHCREDITDEFAULT$10, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CloseContractWithCreditDefault" element
             */
            public boolean isSetCloseContractWithCreditDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CLOSECONTRACTWITHCREDITDEFAULT$10) != 0;
                }
            }
            
            /**
             * Sets the "CloseContractWithCreditDefault" element
             */
            public void setCloseContractWithCreditDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault closeContractWithCreditDefault)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault)get_store().find_element_user(CLOSECONTRACTWITHCREDITDEFAULT$10, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault)get_store().add_element_user(CLOSECONTRACTWITHCREDITDEFAULT$10);
                    }
                    target.set(closeContractWithCreditDefault);
                }
            }
            
            /**
             * Appends and returns a new empty "CloseContractWithCreditDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault addNewCloseContractWithCreditDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault)get_store().add_element_user(CLOSECONTRACTWITHCREDITDEFAULT$10);
                    return target;
                }
            }
            
            /**
             * Unsets the "CloseContractWithCreditDefault" element
             */
            public void unsetCloseContractWithCreditDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CLOSECONTRACTWITHCREDITDEFAULT$10, 0);
                }
            }
            
            /**
             * Gets the "CreditDefaultWithCloseDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault getCreditDefaultWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault)get_store().find_element_user(CREDITDEFAULTWITHCLOSEDEFAULT$12, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreditDefaultWithCloseDefault" element
             */
            public boolean isSetCreditDefaultWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREDITDEFAULTWITHCLOSEDEFAULT$12) != 0;
                }
            }
            
            /**
             * Sets the "CreditDefaultWithCloseDefault" element
             */
            public void setCreditDefaultWithCloseDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault creditDefaultWithCloseDefault)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault)get_store().find_element_user(CREDITDEFAULTWITHCLOSEDEFAULT$12, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault)get_store().add_element_user(CREDITDEFAULTWITHCLOSEDEFAULT$12);
                    }
                    target.set(creditDefaultWithCloseDefault);
                }
            }
            
            /**
             * Appends and returns a new empty "CreditDefaultWithCloseDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault addNewCreditDefaultWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault)get_store().add_element_user(CREDITDEFAULTWITHCLOSEDEFAULT$12);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreditDefaultWithCloseDefault" element
             */
            public void unsetCreditDefaultWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREDITDEFAULTWITHCLOSEDEFAULT$12, 0);
                }
            }
            
            /**
             * Gets the "CreditContractWithCloseDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault getCreditContractWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault)get_store().find_element_user(CREDITCONTRACTWITHCLOSEDEFAULT$14, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "CreditContractWithCloseDefault" element
             */
            public boolean isSetCreditContractWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CREDITCONTRACTWITHCLOSEDEFAULT$14) != 0;
                }
            }
            
            /**
             * Sets the "CreditContractWithCloseDefault" element
             */
            public void setCreditContractWithCloseDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault creditContractWithCloseDefault)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault)get_store().find_element_user(CREDITCONTRACTWITHCLOSEDEFAULT$14, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault)get_store().add_element_user(CREDITCONTRACTWITHCLOSEDEFAULT$14);
                    }
                    target.set(creditContractWithCloseDefault);
                }
            }
            
            /**
             * Appends and returns a new empty "CreditContractWithCloseDefault" element
             */
            public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault addNewCreditContractWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault target = null;
                    target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault)get_store().add_element_user(CREDITCONTRACTWITHCLOSEDEFAULT$14);
                    return target;
                }
            }
            
            /**
             * Unsets the "CreditContractWithCloseDefault" element
             */
            public void unsetCreditContractWithCloseDefault()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CREDITCONTRACTWITHCLOSEDEFAULT$14, 0);
                }
            }
            /**
             * An XML DefaultDebitClose(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class DefaultDebitCloseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose
            {
                private static final long serialVersionUID = 1L;
                
                public DefaultDebitCloseImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SECDELIVERYDEFAULTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecDeliveryDefaultDate");
                private static final javax.xml.namespace.QName INTINSTCODE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName INVSACCNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName INVSSUBACCNO$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "InvsSubAccNo");
                private static final javax.xml.namespace.QName MIC$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Amount");
                
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                public java.lang.String getSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                public void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECDELIVERYDEFAULTDATE$0);
                      }
                      target.setStringValue(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SECDELIVERYDEFAULTDATE$0);
                      }
                      target.set(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$2);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$2);
                      }
                      target.set(intInstCode);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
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
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$4);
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
                      target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$4);
                      }
                      target.set(invsAccNo);
                    }
                }
                
                /**
                 * Gets the "InvsSubAccNo" element
                 */
                public java.lang.String getInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                public void setInvsSubAccNo(java.lang.String invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSSUBACCNO$6);
                      }
                      target.setStringValue(invsSubAccNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                public void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().find_element_user(INVSSUBACCNO$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SubAccountCode)get_store().add_element_user(INVSSUBACCNO$6);
                      }
                      target.set(invsSubAccNo);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$8);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$8);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$10);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$10);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$12);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$12);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "Amount" element
                 */
                public java.math.BigDecimal getAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Amount" element
                 */
                public void setAmount(java.math.BigDecimal amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$14);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$14);
                      }
                      target.set(amount);
                    }
                }
            }
            /**
             * An XML MbrSecDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class MbrSecDefaultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault
            {
                private static final long serialVersionUID = 1L;
                
                public MbrSecDefaultImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SettDate");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName TRANSFER$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Transfer");
                private static final javax.xml.namespace.QName MBRSECDEFAULTORDER$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MbrSecDefaultOrder");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$2);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$2);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "Transfer" element
                 */
                public java.lang.String getTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFER$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Transfer" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetTransfer()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(TRANSFER$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Transfer" element
                 */
                public void setTransfer(java.lang.String transfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFER$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFER$4);
                      }
                      target.setStringValue(transfer);
                    }
                }
                
                /**
                 * Sets (as xml) the "Transfer" element
                 */
                public void xsetTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo transfer)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(TRANSFER$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(TRANSFER$4);
                      }
                      target.set(transfer);
                    }
                }
                
                /**
                 * Gets array of all "MbrSecDefaultOrder" elements
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[] getMbrSecDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(MBRSECDEFAULTORDER$6, targetList);
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[] result = new tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "MbrSecDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder getMbrSecDefaultOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder)get_store().find_element_user(MBRSECDEFAULTORDER$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "MbrSecDefaultOrder" element
                 */
                public int sizeOfMbrSecDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MBRSECDEFAULTORDER$6);
                    }
                }
                
                /**
                 * Sets array of all "MbrSecDefaultOrder" element
                 */
                public void setMbrSecDefaultOrderArray(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[] mbrSecDefaultOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(mbrSecDefaultOrderArray, MBRSECDEFAULTORDER$6);
                    }
                }
                
                /**
                 * Sets ith "MbrSecDefaultOrder" element
                 */
                public void setMbrSecDefaultOrderArray(int i, tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder mbrSecDefaultOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder)get_store().find_element_user(MBRSECDEFAULTORDER$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(mbrSecDefaultOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MbrSecDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder insertNewMbrSecDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder)get_store().insert_element_user(MBRSECDEFAULTORDER$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MbrSecDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder addNewMbrSecDefaultOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder)get_store().add_element_user(MBRSECDEFAULTORDER$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "MbrSecDefaultOrder" element
                 */
                public void removeMbrSecDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MBRSECDEFAULTORDER$6, i);
                    }
                }
                /**
                 * An XML MbrSecDefaultOrder(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MbrSecDefaultOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MbrSecDefaultOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName INTINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                    private static final javax.xml.namespace.QName ISIN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                    private static final javax.xml.namespace.QName SECADDDEF$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                    private static final javax.xml.namespace.QName DEBITORCREDIT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DebitOrCredit");
                    private static final javax.xml.namespace.QName AMOUNT$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Amount");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "IntInstCode" element
                     */
                    public java.lang.String getIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IntInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IntInstCode" element
                     */
                    public void setIntInstCode(java.lang.String intInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$2);
                        }
                        target.setStringValue(intInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IntInstCode" element
                     */
                    public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$2);
                        }
                        target.set(intInstCode);
                      }
                    }
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    public java.lang.String getISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    public void setISIN(java.lang.String isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$4);
                        }
                        target.setStringValue(isin);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$4);
                        }
                        target.set(isin);
                      }
                    }
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    public java.lang.String getSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    public void setSecAddDef(java.lang.String secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$6);
                        }
                        target.setStringValue(secAddDef);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$6);
                        }
                        target.set(secAddDef);
                      }
                    }
                    
                    /**
                     * Gets the "DebitOrCredit" element
                     */
                    public java.lang.String getDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "DebitOrCredit" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "DebitOrCredit" element
                     */
                    public void setDebitOrCredit(java.lang.String debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITORCREDIT$8);
                        }
                        target.setStringValue(debitOrCredit);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "DebitOrCredit" element
                     */
                    public void xsetDebitOrCredit(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().add_element_user(DEBITORCREDIT$8);
                        }
                        target.set(debitOrCredit);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$10, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$10);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$10);
                        }
                        target.set(amount);
                      }
                    }
                }
            }
            /**
             * An XML SecDefaultContract(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class SecDefaultContractImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract
            {
                private static final long serialVersionUID = 1L;
                
                public SecDefaultContractImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SettDate");
                private static final javax.xml.namespace.QName SECDELIVERYDEFAULTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecDeliveryDefaultDate");
                private static final javax.xml.namespace.QName MIC$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName CONTRACTNO$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ContractNo");
                private static final javax.xml.namespace.QName CONTRACTDEFAULTORDER$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ContractDefaultOrder");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                public java.lang.String getSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                public void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.setStringValue(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.set(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$4);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$4);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$6);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$6);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$8);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$8);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "ContractNo" element
                 */
                public java.math.BigDecimal getContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractNo" element
                 */
                public void setContractNo(java.math.BigDecimal contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTNO$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTNO$10);
                      }
                      target.setBigDecimalValue(contractNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                public void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(CONTRACTNO$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(CONTRACTNO$10);
                      }
                      target.set(contractNo);
                    }
                }
                
                /**
                 * Gets array of all "ContractDefaultOrder" elements
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[] getContractDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(CONTRACTDEFAULTORDER$12, targetList);
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[] result = new tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ContractDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder getContractDefaultOrderArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder)get_store().find_element_user(CONTRACTDEFAULTORDER$12, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ContractDefaultOrder" element
                 */
                public int sizeOfContractDefaultOrderArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(CONTRACTDEFAULTORDER$12);
                    }
                }
                
                /**
                 * Sets array of all "ContractDefaultOrder" element
                 */
                public void setContractDefaultOrderArray(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[] contractDefaultOrderArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(contractDefaultOrderArray, CONTRACTDEFAULTORDER$12);
                    }
                }
                
                /**
                 * Sets ith "ContractDefaultOrder" element
                 */
                public void setContractDefaultOrderArray(int i, tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder contractDefaultOrder)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder)get_store().find_element_user(CONTRACTDEFAULTORDER$12, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(contractDefaultOrder);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ContractDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder insertNewContractDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder)get_store().insert_element_user(CONTRACTDEFAULTORDER$12, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ContractDefaultOrder" element
                 */
                public tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder addNewContractDefaultOrder()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder target = null;
                      target = (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder)get_store().add_element_user(CONTRACTDEFAULTORDER$12);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ContractDefaultOrder" element
                 */
                public void removeContractDefaultOrder(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(CONTRACTDEFAULTORDER$12, i);
                    }
                }
                /**
                 * An XML ContractDefaultOrder(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ContractDefaultOrderImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ContractDefaultOrderImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName INTINSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "InvsAccNo");
                    private static final javax.xml.namespace.QName DEBITORCREDIT$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DebitOrCredit");
                    private static final javax.xml.namespace.QName AMOUNT$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Amount");
                    
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    public java.math.BigDecimal getOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    public void setOrderSeqNo(java.math.BigDecimal orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.setBigDecimalValue(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    public void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.CRINumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().find_element_user(ORDERSEQNO$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CRINumber)get_store().add_element_user(ORDERSEQNO$0);
                        }
                        target.set(orderSeqNo);
                      }
                    }
                    
                    /**
                     * Gets the "IntInstCode" element
                     */
                    public java.lang.String getIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "IntInstCode" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "IntInstCode" element
                     */
                    public void setIntInstCode(java.lang.String intInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$2);
                        }
                        target.setStringValue(intInstCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "IntInstCode" element
                     */
                    public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$2);
                        }
                        target.set(intInstCode);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "InvsAccNo" element
                     */
                    public boolean isSetInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INVSACCNO$4) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$4);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$4);
                        }
                        target.set(invsAccNo);
                      }
                    }
                    
                    /**
                     * Unsets the "InvsAccNo" element
                     */
                    public void unsetInvsAccNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INVSACCNO$4, 0);
                      }
                    }
                    
                    /**
                     * Gets the "DebitOrCredit" element
                     */
                    public java.lang.String getDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "DebitOrCredit" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetDebitOrCredit()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "DebitOrCredit" element
                     */
                    public void setDebitOrCredit(java.lang.String debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEBITORCREDIT$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEBITORCREDIT$6);
                        }
                        target.setStringValue(debitOrCredit);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "DebitOrCredit" element
                     */
                    public void xsetDebitOrCredit(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit debitOrCredit)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().find_element_user(DEBITORCREDIT$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit)get_store().add_element_user(DEBITORCREDIT$6);
                        }
                        target.set(debitOrCredit);
                      }
                    }
                    
                    /**
                     * Gets the "Amount" element
                     */
                    public java.math.BigDecimal getAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getBigDecimalValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$8, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Amount" element
                     */
                    public void setAmount(java.math.BigDecimal amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$8);
                        }
                        target.setBigDecimalValue(amount);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$8);
                        }
                        target.set(amount);
                      }
                    }
                }
            }
            /**
             * An XML ContractCreditDistribution(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class ContractCreditDistributionImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution
            {
                private static final long serialVersionUID = 1L;
                
                public ContractCreditDistributionImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SettDate");
                private static final javax.xml.namespace.QName SECDELIVERYDEFAULTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecDeliveryDefaultDate");
                private static final javax.xml.namespace.QName INTINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Amount");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                public java.lang.String getSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                public void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.setStringValue(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.set(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$4);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$4);
                      }
                      target.set(intInstCode);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$6);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$6);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$8);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$8);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "Amount" element
                 */
                public java.math.BigDecimal getAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Amount" element
                 */
                public void setAmount(java.math.BigDecimal amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$12);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$12);
                      }
                      target.set(amount);
                    }
                }
            }
            /**
             * An XML DefaultCreditTransfer(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class DefaultCreditTransferImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer
            {
                private static final long serialVersionUID = 1L;
                
                public DefaultCreditTransferImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName SETTDATE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SettDate");
                private static final javax.xml.namespace.QName SECDELIVERYDEFAULTDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecDeliveryDefaultDate");
                private static final javax.xml.namespace.QName INTINSTCODE$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName MIC$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName AMOUNT$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "Amount");
                
                
                /**
                 * Gets the "SettDate" element
                 */
                public java.lang.String getSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SettDate" element
                 */
                public void setSettDate(java.lang.String settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SETTDATE$0);
                      }
                      target.setStringValue(settDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                public void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SETTDATE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SETTDATE$0);
                      }
                      target.set(settDate);
                    }
                }
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                public java.lang.String getSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                public void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.setStringValue(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                public void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(SECDELIVERYDEFAULTDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(SECDELIVERYDEFAULTDATE$2);
                      }
                      target.set(secDeliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$4);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$4);
                      }
                      target.set(intInstCode);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$6);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$6);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$8);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$8);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$10);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "Amount" element
                 */
                public java.math.BigDecimal getAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "Amount" element
                 */
                public void setAmount(java.math.BigDecimal amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMOUNT$12);
                      }
                      target.setBigDecimalValue(amount);
                    }
                }
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                public void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(AMOUNT$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(AMOUNT$12);
                      }
                      target.set(amount);
                    }
                }
            }
            /**
             * An XML CloseContractWithCreditDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class CloseContractWithCreditDefaultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault
            {
                private static final long serialVersionUID = 1L;
                
                public CloseContractWithCreditDefaultImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INTINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName DELIVERYDEFAULTDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DeliveryDefaultDate");
                private static final javax.xml.namespace.QName DELIVERYAMOUNT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DeliveryAmount");
                private static final javax.xml.namespace.QName CLOSECONTRACTDATE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseContractDate");
                private static final javax.xml.namespace.QName CLOSEAMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseAmount");
                
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.set(intInstCode);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$2);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$2);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$4);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$4);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "DeliveryDefaultDate" element
                 */
                public java.lang.String getDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DeliveryDefaultDate" element
                 */
                public void setDeliveryDefaultDate(java.lang.String deliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYDEFAULTDATE$8);
                      }
                      target.setStringValue(deliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "DeliveryDefaultDate" element
                 */
                public void xsetDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DELIVERYDEFAULTDATE$8);
                      }
                      target.set(deliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "DeliveryAmount" element
                 */
                public java.math.BigDecimal getDeliveryAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DeliveryAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetDeliveryAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DeliveryAmount" element
                 */
                public void setDeliveryAmount(java.math.BigDecimal deliveryAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYAMOUNT$10);
                      }
                      target.setBigDecimalValue(deliveryAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "DeliveryAmount" element
                 */
                public void xsetDeliveryAmount(tr.com.mkk.ksp.common.message.v0005.AmountType deliveryAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(DELIVERYAMOUNT$10);
                      }
                      target.set(deliveryAmount);
                    }
                }
                
                /**
                 * Gets the "CloseContractDate" element
                 */
                public java.lang.String getCloseContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSECONTRACTDATE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSECONTRACTDATE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseContractDate" element
                 */
                public void setCloseContractDate(java.lang.String closeContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSECONTRACTDATE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSECONTRACTDATE$12);
                      }
                      target.setStringValue(closeContractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseContractDate" element
                 */
                public void xsetCloseContractDate(tr.com.mkk.ksp.common.message.v0005.DateType closeContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSECONTRACTDATE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CLOSECONTRACTDATE$12);
                      }
                      target.set(closeContractDate);
                    }
                }
                
                /**
                 * Gets the "CloseAmount" element
                 */
                public java.math.BigDecimal getCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseAmount" element
                 */
                public void setCloseAmount(java.math.BigDecimal closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.setBigDecimalValue(closeAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                public void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.set(closeAmount);
                    }
                }
            }
            /**
             * An XML CreditDefaultWithCloseDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class CreditDefaultWithCloseDefaultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault
            {
                private static final long serialVersionUID = 1L;
                
                public CreditDefaultWithCloseDefaultImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INTINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName DELIVERYDEFAULTDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DeliveryDefaultDate");
                private static final javax.xml.namespace.QName DELIVERYAMOUNT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DeliveryAmount");
                private static final javax.xml.namespace.QName CLOSEDEFAULTDATE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseDefaultDate");
                private static final javax.xml.namespace.QName CLOSEAMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseAmount");
                
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.set(intInstCode);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$2);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$2);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$4);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$4);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "DeliveryDefaultDate" element
                 */
                public java.lang.String getDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DeliveryDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DeliveryDefaultDate" element
                 */
                public void setDeliveryDefaultDate(java.lang.String deliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYDEFAULTDATE$8);
                      }
                      target.setStringValue(deliveryDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "DeliveryDefaultDate" element
                 */
                public void xsetDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYDEFAULTDATE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DELIVERYDEFAULTDATE$8);
                      }
                      target.set(deliveryDefaultDate);
                    }
                }
                
                /**
                 * Gets the "DeliveryAmount" element
                 */
                public java.math.BigDecimal getDeliveryAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DeliveryAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetDeliveryAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DeliveryAmount" element
                 */
                public void setDeliveryAmount(java.math.BigDecimal deliveryAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYAMOUNT$10);
                      }
                      target.setBigDecimalValue(deliveryAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "DeliveryAmount" element
                 */
                public void xsetDeliveryAmount(tr.com.mkk.ksp.common.message.v0005.AmountType deliveryAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(DELIVERYAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(DELIVERYAMOUNT$10);
                      }
                      target.set(deliveryAmount);
                    }
                }
                
                /**
                 * Gets the "CloseDefaultDate" element
                 */
                public java.lang.String getCloseDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseDefaultDate" element
                 */
                public void setCloseDefaultDate(java.lang.String closeDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEDEFAULTDATE$12);
                      }
                      target.setStringValue(closeDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseDefaultDate" element
                 */
                public void xsetCloseDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType closeDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CLOSEDEFAULTDATE$12);
                      }
                      target.set(closeDefaultDate);
                    }
                }
                
                /**
                 * Gets the "CloseAmount" element
                 */
                public java.math.BigDecimal getCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseAmount" element
                 */
                public void setCloseAmount(java.math.BigDecimal closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.setBigDecimalValue(closeAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                public void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.set(closeAmount);
                    }
                }
            }
            /**
             * An XML CreditContractWithCloseDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public static class CreditContractWithCloseDefaultImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault
            {
                private static final long serialVersionUID = 1L;
                
                public CreditContractWithCloseDefaultImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INTINSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "IntInstCode");
                private static final javax.xml.namespace.QName MIC$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "MIC");
                private static final javax.xml.namespace.QName ISIN$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ISIN");
                private static final javax.xml.namespace.QName SECADDDEF$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "SecAddDef");
                private static final javax.xml.namespace.QName DELIVERYCONTRACTDATE$8 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "DeliveryContractDate");
                private static final javax.xml.namespace.QName CONTRACTAMOUNT$10 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "ContractAmount");
                private static final javax.xml.namespace.QName CLOSEDEFAULTDATE$12 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseDefaultDate");
                private static final javax.xml.namespace.QName CLOSEAMOUNT$14 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/sdd/message/TE/v0_005", "CloseAmount");
                
                
                /**
                 * Gets the "IntInstCode" element
                 */
                public java.lang.String getIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "IntInstCode" element
                 */
                public void setIntInstCode(java.lang.String intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.setStringValue(intInstCode);
                    }
                }
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                public void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MemberCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INTINSTCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INTINSTCODE$0);
                      }
                      target.set(intInstCode);
                    }
                }
                
                /**
                 * Gets the "MIC" element
                 */
                public java.lang.String getMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "MIC" element
                 */
                public void setMIC(java.lang.String mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIC$2);
                      }
                      target.setStringValue(mic);
                    }
                }
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                public void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.MICCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().find_element_user(MIC$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.MICCode)get_store().add_element_user(MIC$2);
                      }
                      target.set(mic);
                    }
                }
                
                /**
                 * Gets the "ISIN" element
                 */
                public java.lang.String getISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ISIN" element
                 */
                public void setISIN(java.lang.String isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISIN$4);
                      }
                      target.setStringValue(isin);
                    }
                }
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                public void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.ISIN target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().find_element_user(ISIN$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.ISIN)get_store().add_element_user(ISIN$4);
                      }
                      target.set(isin);
                    }
                }
                
                /**
                 * Gets the "SecAddDef" element
                 */
                public java.lang.String getSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "SecAddDef" element
                 */
                public void setSecAddDef(java.lang.String secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.setStringValue(secAddDef);
                    }
                }
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                public void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().find_element_user(SECADDDEF$6, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode)get_store().add_element_user(SECADDDEF$6);
                      }
                      target.set(secAddDef);
                    }
                }
                
                /**
                 * Gets the "DeliveryContractDate" element
                 */
                public java.lang.String getDeliveryContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYCONTRACTDATE$8, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "DeliveryContractDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryContractDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYCONTRACTDATE$8, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "DeliveryContractDate" element
                 */
                public void setDeliveryContractDate(java.lang.String deliveryContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DELIVERYCONTRACTDATE$8, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DELIVERYCONTRACTDATE$8);
                      }
                      target.setStringValue(deliveryContractDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "DeliveryContractDate" element
                 */
                public void xsetDeliveryContractDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryContractDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(DELIVERYCONTRACTDATE$8, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(DELIVERYCONTRACTDATE$8);
                      }
                      target.set(deliveryContractDate);
                    }
                }
                
                /**
                 * Gets the "ContractAmount" element
                 */
                public java.math.BigDecimal getContractAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTAMOUNT$10, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "ContractAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetContractAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CONTRACTAMOUNT$10, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "ContractAmount" element
                 */
                public void setContractAmount(java.math.BigDecimal contractAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONTRACTAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONTRACTAMOUNT$10);
                      }
                      target.setBigDecimalValue(contractAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "ContractAmount" element
                 */
                public void xsetContractAmount(tr.com.mkk.ksp.common.message.v0005.AmountType contractAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CONTRACTAMOUNT$10, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CONTRACTAMOUNT$10);
                      }
                      target.set(contractAmount);
                    }
                }
                
                /**
                 * Gets the "CloseDefaultDate" element
                 */
                public java.lang.String getCloseDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseDefaultDate" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseDefaultDate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseDefaultDate" element
                 */
                public void setCloseDefaultDate(java.lang.String closeDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEDEFAULTDATE$12);
                      }
                      target.setStringValue(closeDefaultDate);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseDefaultDate" element
                 */
                public void xsetCloseDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType closeDefaultDate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.DateType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().find_element_user(CLOSEDEFAULTDATE$12, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.DateType)get_store().add_element_user(CLOSEDEFAULTDATE$12);
                      }
                      target.set(closeDefaultDate);
                    }
                }
                
                /**
                 * Gets the "CloseAmount" element
                 */
                public java.math.BigDecimal getCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getBigDecimalValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CloseAmount" element
                 */
                public void setCloseAmount(java.math.BigDecimal closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.setBigDecimalValue(closeAmount);
                    }
                }
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                public void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AmountType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().find_element_user(CLOSEAMOUNT$14, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.AmountType)get_store().add_element_user(CLOSEAMOUNT$14);
                      }
                      target.set(closeAmount);
                    }
                }
            }
        }
    }
}
