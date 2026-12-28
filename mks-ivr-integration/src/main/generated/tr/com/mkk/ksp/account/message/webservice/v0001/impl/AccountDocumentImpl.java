/*
 * An XML document type.
 * Localname: Account
 * Namespace: http://ksp.mkk.com.tr/account/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.webservice.v0001.impl;
/**
 * A document containing one Account(@http://ksp.mkk.com.tr/account/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public class AccountDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument
{
    private static final long serialVersionUID = 1L;
    
    public AccountDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNT$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "Account");
    
    
    /**
     * Gets the "Account" element
     */
    public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account getAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account target = null;
            target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account)get_store().find_element_user(ACCOUNT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Account" element
     */
    public void setAccount(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account account)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account target = null;
            target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account)get_store().find_element_user(ACCOUNT$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account)get_store().add_element_user(ACCOUNT$0);
            }
            target.set(account);
        }
    }
    
    /**
     * Appends and returns a new empty "Account" element
     */
    public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account addNewAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account target = null;
            target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account)get_store().add_element_user(ACCOUNT$0);
            return target;
        }
    }
    /**
     * An XML Account(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public static class AccountImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account
    {
        private static final long serialVersionUID = 1L;
        
        public AccountImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPERATIONS$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "Operations");
        
        
        /**
         * Gets the "Operations" element
         */
        public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations getOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations target = null;
                target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations)get_store().find_element_user(OPERATIONS$0, 0);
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
        public void setOperations(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations operations)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations target = null;
                target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations)get_store().find_element_user(OPERATIONS$0, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations)get_store().add_element_user(OPERATIONS$0);
                }
                target.set(operations);
            }
        }
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations addNewOperations()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations target = null;
                target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations)get_store().add_element_user(OPERATIONS$0);
                return target;
            }
        }
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public static class OperationsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations
        {
            private static final long serialVersionUID = 1L;
            
            public OperationsImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName GETACCOUNTIDENTITYINFO$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "GetAccountIdentityInfo");
            private static final javax.xml.namespace.QName GETADDRESS$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "GetAddress");
            private static final javax.xml.namespace.QName UPDATEINVESTORADDRESS$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "UpdateInvestorAddress");
            private static final javax.xml.namespace.QName CONFIRMINVESTORADDRESS$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ConfirmInvestorAddress");
            
            
            /**
             * Gets the "GetAccountIdentityInfo" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo getGetAccountIdentityInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo)get_store().find_element_user(GETACCOUNTIDENTITYINFO$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetAccountIdentityInfo" element
             */
            public boolean isSetGetAccountIdentityInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETACCOUNTIDENTITYINFO$0) != 0;
                }
            }
            
            /**
             * Sets the "GetAccountIdentityInfo" element
             */
            public void setGetAccountIdentityInfo(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo getAccountIdentityInfo)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo)get_store().find_element_user(GETACCOUNTIDENTITYINFO$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo)get_store().add_element_user(GETACCOUNTIDENTITYINFO$0);
                    }
                    target.set(getAccountIdentityInfo);
                }
            }
            
            /**
             * Appends and returns a new empty "GetAccountIdentityInfo" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo addNewGetAccountIdentityInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo)get_store().add_element_user(GETACCOUNTIDENTITYINFO$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetAccountIdentityInfo" element
             */
            public void unsetGetAccountIdentityInfo()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETACCOUNTIDENTITYINFO$0, 0);
                }
            }
            
            /**
             * Gets the "GetAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress getGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress)get_store().find_element_user(GETADDRESS$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "GetAddress" element
             */
            public boolean isSetGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(GETADDRESS$2) != 0;
                }
            }
            
            /**
             * Sets the "GetAddress" element
             */
            public void setGetAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress getAddress)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress)get_store().find_element_user(GETADDRESS$2, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress)get_store().add_element_user(GETADDRESS$2);
                    }
                    target.set(getAddress);
                }
            }
            
            /**
             * Appends and returns a new empty "GetAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress addNewGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress)get_store().add_element_user(GETADDRESS$2);
                    return target;
                }
            }
            
            /**
             * Unsets the "GetAddress" element
             */
            public void unsetGetAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(GETADDRESS$2, 0);
                }
            }
            
            /**
             * Gets the "UpdateInvestorAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress getUpdateInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress)get_store().find_element_user(UPDATEINVESTORADDRESS$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "UpdateInvestorAddress" element
             */
            public boolean isSetUpdateInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(UPDATEINVESTORADDRESS$4) != 0;
                }
            }
            
            /**
             * Sets the "UpdateInvestorAddress" element
             */
            public void setUpdateInvestorAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress updateInvestorAddress)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress)get_store().find_element_user(UPDATEINVESTORADDRESS$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress)get_store().add_element_user(UPDATEINVESTORADDRESS$4);
                    }
                    target.set(updateInvestorAddress);
                }
            }
            
            /**
             * Appends and returns a new empty "UpdateInvestorAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress addNewUpdateInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress)get_store().add_element_user(UPDATEINVESTORADDRESS$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "UpdateInvestorAddress" element
             */
            public void unsetUpdateInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(UPDATEINVESTORADDRESS$4, 0);
                }
            }
            
            /**
             * Gets the "ConfirmInvestorAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress getConfirmInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress)get_store().find_element_user(CONFIRMINVESTORADDRESS$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "ConfirmInvestorAddress" element
             */
            public boolean isSetConfirmInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CONFIRMINVESTORADDRESS$6) != 0;
                }
            }
            
            /**
             * Sets the "ConfirmInvestorAddress" element
             */
            public void setConfirmInvestorAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress confirmInvestorAddress)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress)get_store().find_element_user(CONFIRMINVESTORADDRESS$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress)get_store().add_element_user(CONFIRMINVESTORADDRESS$6);
                    }
                    target.set(confirmInvestorAddress);
                }
            }
            
            /**
             * Appends and returns a new empty "ConfirmInvestorAddress" element
             */
            public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress addNewConfirmInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress)get_store().add_element_user(CONFIRMINVESTORADDRESS$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "ConfirmInvestorAddress" element
             */
            public void unsetConfirmInvestorAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CONFIRMINVESTORADDRESS$6, 0);
                }
            }
            /**
             * An XML GetAccountIdentityInfo(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetAccountIdentityInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo
            {
                private static final long serialVersionUID = 1L;
                
                public GetAccountIdentityInfoImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName BYMEMBERCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ByMemberCode");
                private static final javax.xml.namespace.QName BYREGISTRYNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ByRegistryNo");
                private static final javax.xml.namespace.QName BYMERNIS$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ByMernis");
                
                
                /**
                 * Gets the "ByMemberCode" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode getByMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode)get_store().find_element_user(BYMEMBERCODE$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ByMemberCode" element
                 */
                public boolean isSetByMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BYMEMBERCODE$0) != 0;
                    }
                }
                
                /**
                 * Sets the "ByMemberCode" element
                 */
                public void setByMemberCode(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode byMemberCode)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode)get_store().find_element_user(BYMEMBERCODE$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode)get_store().add_element_user(BYMEMBERCODE$0);
                      }
                      target.set(byMemberCode);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ByMemberCode" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode addNewByMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode)get_store().add_element_user(BYMEMBERCODE$0);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ByMemberCode" element
                 */
                public void unsetByMemberCode()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BYMEMBERCODE$0, 0);
                    }
                }
                
                /**
                 * Gets the "ByRegistryNo" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo getByRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo)get_store().find_element_user(BYREGISTRYNO$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ByRegistryNo" element
                 */
                public boolean isSetByRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BYREGISTRYNO$2) != 0;
                    }
                }
                
                /**
                 * Sets the "ByRegistryNo" element
                 */
                public void setByRegistryNo(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo byRegistryNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo)get_store().find_element_user(BYREGISTRYNO$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo)get_store().add_element_user(BYREGISTRYNO$2);
                      }
                      target.set(byRegistryNo);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ByRegistryNo" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo addNewByRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo)get_store().add_element_user(BYREGISTRYNO$2);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ByRegistryNo" element
                 */
                public void unsetByRegistryNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BYREGISTRYNO$2, 0);
                    }
                }
                
                /**
                 * Gets the "ByMernis" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis getByMernis()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis)get_store().find_element_user(BYMERNIS$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "ByMernis" element
                 */
                public boolean isSetByMernis()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(BYMERNIS$4) != 0;
                    }
                }
                
                /**
                 * Sets the "ByMernis" element
                 */
                public void setByMernis(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis byMernis)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis)get_store().find_element_user(BYMERNIS$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis)get_store().add_element_user(BYMERNIS$4);
                      }
                      target.set(byMernis);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ByMernis" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis addNewByMernis()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis)get_store().add_element_user(BYMERNIS$4);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "ByMernis" element
                 */
                public void unsetByMernis()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(BYMERNIS$4, 0);
                    }
                }
                /**
                 * An XML ByMemberCode(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ByMemberCodeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ByMemberCodeImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MEMBERCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "MemberCode");
                    private static final javax.xml.namespace.QName ACCOUNTNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "AccountNo");
                    
                    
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
                     * Gets the "AccountNo" element
                     */
                    public java.lang.String getAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$2, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "AccountNo" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$2, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "AccountNo" element
                     */
                    public void setAccountNo(java.lang.String accountNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNO$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNO$2);
                        }
                        target.setStringValue(accountNo);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "AccountNo" element
                     */
                    public void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ACCOUNTNO$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ACCOUNTNO$2);
                        }
                        target.set(accountNo);
                      }
                    }
                }
                /**
                 * An XML ByRegistryNo(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ByRegistryNoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ByRegistryNoImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "RegistryNo");
                    
                    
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
                }
                /**
                 * An XML ByMernis(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ByMernisImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ByMernisImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName MERNIS$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "Mernis");
                    
                    
                    /**
                     * Gets the "Mernis" element
                     */
                    public java.lang.String getMernis()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERNIS$0, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Mernis" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetMernis()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(MERNIS$0, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * Sets the "Mernis" element
                     */
                    public void setMernis(java.lang.String mernis)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERNIS$0, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERNIS$0);
                        }
                        target.setStringValue(mernis);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Mernis" element
                     */
                    public void xsetMernis(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber mernis)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(MERNIS$0, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(MERNIS$0);
                        }
                        target.set(mernis);
                      }
                    }
                }
            }
            /**
             * An XML GetAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class GetAddressImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress
            {
                private static final long serialVersionUID = 1L;
                
                public GetAddressImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName BY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "By");
                private static final javax.xml.namespace.QName ISCONTACTADDRESS$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "IsContactAddress");
                
                
                /**
                 * Gets the "By" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By getBy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By)get_store().find_element_user(BY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "By" element
                 */
                public void setBy(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By by)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By)get_store().find_element_user(BY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By)get_store().add_element_user(BY$0);
                      }
                      target.set(by);
                    }
                }
                
                /**
                 * Appends and returns a new empty "By" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By addNewBy()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By)get_store().add_element_user(BY$0);
                      return target;
                    }
                }
                
                /**
                 * Gets the "IsContactAddress" element
                 */
                public java.lang.String getIsContactAddress()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTADDRESS$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "IsContactAddress" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsContactAddress()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTADDRESS$2, 0);
                      return target;
                    }
                }
                
                /**
                 * True if has "IsContactAddress" element
                 */
                public boolean isSetIsContactAddress()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ISCONTACTADDRESS$2) != 0;
                    }
                }
                
                /**
                 * Sets the "IsContactAddress" element
                 */
                public void setIsContactAddress(java.lang.String isContactAddress)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISCONTACTADDRESS$2, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISCONTACTADDRESS$2);
                      }
                      target.setStringValue(isContactAddress);
                    }
                }
                
                /**
                 * Sets (as xml) the "IsContactAddress" element
                 */
                public void xsetIsContactAddress(tr.com.mkk.ksp.common.message.v0005.YesNo isContactAddress)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISCONTACTADDRESS$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISCONTACTADDRESS$2);
                      }
                      target.set(isContactAddress);
                    }
                }
                
                /**
                 * Unsets the "IsContactAddress" element
                 */
                public void unsetIsContactAddress()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ISCONTACTADDRESS$2, 0);
                    }
                }
                /**
                 * An XML By(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ByImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ByImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "RegistryNo");
                    private static final javax.xml.namespace.QName INVIDENTITYNUMBER$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "InvIdentityNumber");
                    private static final javax.xml.namespace.QName MEMBERCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "MemberCode");
                    
                    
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
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$0) != 0;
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
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        return get_store().count_elements(INVIDENTITYNUMBER$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        get_store().remove_element(INVIDENTITYNUMBER$2, 0);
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
                     * True if has "MemberCode" element
                     */
                    public boolean isSetMemberCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MEMBERCODE$4) != 0;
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
                    
                    /**
                     * Unsets the "MemberCode" element
                     */
                    public void unsetMemberCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MEMBERCODE$4, 0);
                      }
                    }
                }
            }
            /**
             * An XML UpdateInvestorAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class UpdateInvestorAddressImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress
            {
                private static final long serialVersionUID = 1L;
                
                public UpdateInvestorAddressImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName UPDATEINVESTORADDRESSREQUEST$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "UpdateInvestorAddressRequest");
                
                
                /**
                 * Gets the "UpdateInvestorAddressRequest" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest getUpdateInvestorAddressRequest()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest)get_store().find_element_user(UPDATEINVESTORADDRESSREQUEST$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "UpdateInvestorAddressRequest" element
                 */
                public void setUpdateInvestorAddressRequest(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest updateInvestorAddressRequest)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest)get_store().find_element_user(UPDATEINVESTORADDRESSREQUEST$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest)get_store().add_element_user(UPDATEINVESTORADDRESSREQUEST$0);
                      }
                      target.set(updateInvestorAddressRequest);
                    }
                }
                
                /**
                 * Appends and returns a new empty "UpdateInvestorAddressRequest" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest addNewUpdateInvestorAddressRequest()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest)get_store().add_element_user(UPDATEINVESTORADDRESSREQUEST$0);
                      return target;
                    }
                }
                /**
                 * An XML UpdateInvestorAddressRequest(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class UpdateInvestorAddressRequestImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest
                {
                    private static final long serialVersionUID = 1L;
                    
                    public UpdateInvestorAddressRequestImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "RegistryNo");
                    private static final javax.xml.namespace.QName INVIDENTITYNUMBER$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "InvIdentityNumber");
                    private static final javax.xml.namespace.QName EMAIL$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "Email");
                    private static final javax.xml.namespace.QName MOBILENUMBER$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "MobileNumber");
                    
                    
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
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$0) != 0;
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
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        return get_store().count_elements(INVIDENTITYNUMBER$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        get_store().remove_element(INVIDENTITYNUMBER$2, 0);
                      }
                    }
                    
                    /**
                     * Gets the "Email" element
                     */
                    public java.lang.String getEmail()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "Email" element
                     */
                    public tr.com.mkk.ksp.common.message.v0005.EMailType xgetEmail()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "Email" element
                     */
                    public boolean isSetEmail()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(EMAIL$4) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "Email" element
                     */
                    public void setEmail(java.lang.String email)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAIL$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAIL$4);
                        }
                        target.setStringValue(email);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "Email" element
                     */
                    public void xsetEmail(tr.com.mkk.ksp.common.message.v0005.EMailType email)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.common.message.v0005.EMailType target = null;
                        target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().find_element_user(EMAIL$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.EMailType)get_store().add_element_user(EMAIL$4);
                        }
                        target.set(email);
                      }
                    }
                    
                    /**
                     * Unsets the "Email" element
                     */
                    public void unsetEmail()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(EMAIL$4, 0);
                      }
                    }
                    
                    /**
                     * Gets the "MobileNumber" element
                     */
                    public java.lang.String getMobileNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$6, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "MobileNumber" element
                     */
                    public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber xgetMobileNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber target = null;
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber)get_store().find_element_user(MOBILENUMBER$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "MobileNumber" element
                     */
                    public boolean isSetMobileNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(MOBILENUMBER$6) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "MobileNumber" element
                     */
                    public void setMobileNumber(java.lang.String mobileNumber)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MOBILENUMBER$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MOBILENUMBER$6);
                        }
                        target.setStringValue(mobileNumber);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "MobileNumber" element
                     */
                    public void xsetMobileNumber(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber mobileNumber)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber target = null;
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber)get_store().find_element_user(MOBILENUMBER$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber)get_store().add_element_user(MOBILENUMBER$6);
                        }
                        target.set(mobileNumber);
                      }
                    }
                    
                    /**
                     * Unsets the "MobileNumber" element
                     */
                    public void unsetMobileNumber()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(MOBILENUMBER$6, 0);
                      }
                    }
                    /**
                     * An XML MobileNumber(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument$Account$Operations$UpdateInvestorAddress$UpdateInvestorAddressRequest$MobileNumber.
                     */
                    public static class MobileNumberImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public MobileNumberImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected MobileNumberImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                }
            }
            /**
             * An XML ConfirmInvestorAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public static class ConfirmInvestorAddressImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress
            {
                private static final long serialVersionUID = 1L;
                
                public ConfirmInvestorAddressImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName CONFIRMINVESTORADDRESSREQUEST$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ConfirmInvestorAddressRequest");
                
                
                /**
                 * Gets the "ConfirmInvestorAddressRequest" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest getConfirmInvestorAddressRequest()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest)get_store().find_element_user(CONFIRMINVESTORADDRESSREQUEST$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * Sets the "ConfirmInvestorAddressRequest" element
                 */
                public void setConfirmInvestorAddressRequest(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest confirmInvestorAddressRequest)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest)get_store().find_element_user(CONFIRMINVESTORADDRESSREQUEST$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest)get_store().add_element_user(CONFIRMINVESTORADDRESSREQUEST$0);
                      }
                      target.set(confirmInvestorAddressRequest);
                    }
                }
                
                /**
                 * Appends and returns a new empty "ConfirmInvestorAddressRequest" element
                 */
                public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest addNewConfirmInvestorAddressRequest()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest target = null;
                      target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest)get_store().add_element_user(CONFIRMINVESTORADDRESSREQUEST$0);
                      return target;
                    }
                }
                /**
                 * An XML ConfirmInvestorAddressRequest(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public static class ConfirmInvestorAddressRequestImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ConfirmInvestorAddressRequestImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName REGISTRYNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "RegistryNo");
                    private static final javax.xml.namespace.QName INVIDENTITYNUMBER$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "InvIdentityNumber");
                    private static final javax.xml.namespace.QName CONFIRMATIONCODE$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/webservice/v0_001", "ConfirmationCode");
                    
                    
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
                     * True if has "RegistryNo" element
                     */
                    public boolean isSetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(REGISTRYNO$0) != 0;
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
                     * Unsets the "RegistryNo" element
                     */
                    public void unsetRegistryNo()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(REGISTRYNO$0, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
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
                        return get_store().count_elements(INVIDENTITYNUMBER$2) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().find_element_user(INVIDENTITYNUMBER$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber)get_store().add_element_user(INVIDENTITYNUMBER$2);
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
                        get_store().remove_element(INVIDENTITYNUMBER$2, 0);
                      }
                    }
                    
                    /**
                     * Gets the "ConfirmationCode" element
                     */
                    public java.lang.String getConfirmationCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIRMATIONCODE$4, 0);
                        if (target == null)
                        {
                          return null;
                        }
                        return target.getStringValue();
                      }
                    }
                    
                    /**
                     * Gets (as xml) the "ConfirmationCode" element
                     */
                    public tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode xgetConfirmationCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode target = null;
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode)get_store().find_element_user(CONFIRMATIONCODE$4, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ConfirmationCode" element
                     */
                    public boolean isSetConfirmationCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(CONFIRMATIONCODE$4) != 0;
                      }
                    }
                    
                    /**
                     * Sets the "ConfirmationCode" element
                     */
                    public void setConfirmationCode(java.lang.String confirmationCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONFIRMATIONCODE$4, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONFIRMATIONCODE$4);
                        }
                        target.setStringValue(confirmationCode);
                      }
                    }
                    
                    /**
                     * Sets (as xml) the "ConfirmationCode" element
                     */
                    public void xsetConfirmationCode(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode confirmationCode)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode target = null;
                        target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode)get_store().find_element_user(CONFIRMATIONCODE$4, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode)get_store().add_element_user(CONFIRMATIONCODE$4);
                        }
                        target.set(confirmationCode);
                      }
                    }
                    
                    /**
                     * Unsets the "ConfirmationCode" element
                     */
                    public void unsetConfirmationCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(CONFIRMATIONCODE$4, 0);
                      }
                    }
                    /**
                     * An XML ConfirmationCode(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument$Account$Operations$ConfirmInvestorAddress$ConfirmInvestorAddressRequest$ConfirmationCode.
                     */
                    public static class ConfirmationCodeImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public ConfirmationCodeImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType, false);
                      }
                      
                      protected ConfirmationCodeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
                      {
                        super(sType, b);
                      }
                    }
                }
            }
        }
    }
}
