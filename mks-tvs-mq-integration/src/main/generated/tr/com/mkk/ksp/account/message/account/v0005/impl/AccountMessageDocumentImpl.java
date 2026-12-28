/*
 * An XML document type.
 * Localname: AccountMessage
 * Namespace: http://ksp.mkk.com.tr/account/message/account/v0_005
 * Java type: tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.account.v0005.impl;
/**
 * A document containing one AccountMessage(@http://ksp.mkk.com.tr/account/message/account/v0_005) element.
 *
 * This is a complex type.
 */
public class AccountMessageDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument
{
    private static final long serialVersionUID = 1L;
    
    public AccountMessageDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNTMESSAGE$0 = 
        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "AccountMessage");
    
    
    /**
     * Gets the "AccountMessage" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage getAccountMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage)get_store().find_element_user(ACCOUNTMESSAGE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AccountMessage" element
     */
    public void setAccountMessage(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage accountMessage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage)get_store().find_element_user(ACCOUNTMESSAGE$0, 0);
            if (target == null)
            {
                target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage)get_store().add_element_user(ACCOUNTMESSAGE$0);
            }
            target.set(accountMessage);
        }
    }
    
    /**
     * Appends and returns a new empty "AccountMessage" element
     */
    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage addNewAccountMessage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage target = null;
            target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage)get_store().add_element_user(ACCOUNTMESSAGE$0);
            return target;
        }
    }
    /**
     * An XML AccountMessage(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public static class AccountMessageImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage
    {
        private static final long serialVersionUID = 1L;
        
        public AccountMessageImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName ROOTMSG$0 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "RootMsg");
        private static final javax.xml.namespace.QName ACCOUNTBODY$2 = 
            new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "AccountBody");
        
        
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
         * Gets the "AccountBody" element
         */
        public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody getAccountBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody target = null;
                target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody)get_store().find_element_user(ACCOUNTBODY$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * Sets the "AccountBody" element
         */
        public void setAccountBody(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody accountBody)
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody target = null;
                target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody)get_store().find_element_user(ACCOUNTBODY$2, 0);
                if (target == null)
                {
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody)get_store().add_element_user(ACCOUNTBODY$2);
                }
                target.set(accountBody);
            }
        }
        
        /**
         * Appends and returns a new empty "AccountBody" element
         */
        public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody addNewAccountBody()
        {
            synchronized (monitor())
            {
                check_orphaned();
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody target = null;
                target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody)get_store().add_element_user(ACCOUNTBODY$2);
                return target;
            }
        }
        /**
         * An XML AccountBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
         *
         * This is a complex type.
         */
        public static class AccountBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody
        {
            private static final long serialVersionUID = 1L;
            
            public AccountBodyImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName ACCOUNT$0 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Account");
            private static final javax.xml.namespace.QName CSVCONTENT$2 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "CSVContent");
            private static final javax.xml.namespace.QName INVESTORINVISIBLE$4 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvestorInVisible");
            private static final javax.xml.namespace.QName MATCHING$6 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Matching");
            private static final javax.xml.namespace.QName UPDATEADDRESS$8 = 
                new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "UpdateAddress");
            
            
            /**
             * Gets the "Account" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account getAccount()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account)get_store().find_element_user(ACCOUNT$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "Account" element
             */
            public boolean isSetAccount()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(ACCOUNT$0) != 0;
                }
            }
            
            /**
             * Sets the "Account" element
             */
            public void setAccount(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account account)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account)get_store().find_element_user(ACCOUNT$0, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account)get_store().add_element_user(ACCOUNT$0);
                    }
                    target.set(account);
                }
            }
            
            /**
             * Appends and returns a new empty "Account" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account addNewAccount()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account)get_store().add_element_user(ACCOUNT$0);
                    return target;
                }
            }
            
            /**
             * Unsets the "Account" element
             */
            public void unsetAccount()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(ACCOUNT$0, 0);
                }
            }
            
            /**
             * Gets the "CSVContent" element
             */
            public java.lang.String getCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            public org.apache.xmlbeans.XmlString xgetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$2, 0);
                    return target;
                }
            }
            
            /**
             * True if has "CSVContent" element
             */
            public boolean isSetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(CSVCONTENT$2) != 0;
                }
            }
            
            /**
             * Sets the "CSVContent" element
             */
            public void setCSVContent(java.lang.String csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CSVCONTENT$2);
                    }
                    target.setStringValue(csvContent);
                }
            }
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            public void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CSVCONTENT$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CSVCONTENT$2);
                    }
                    target.set(csvContent);
                }
            }
            
            /**
             * Unsets the "CSVContent" element
             */
            public void unsetCSVContent()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(CSVCONTENT$2, 0);
                }
            }
            
            /**
             * Gets the "InvestorInVisible" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible getInvestorInVisible()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible)get_store().find_element_user(INVESTORINVISIBLE$4, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "InvestorInVisible" element
             */
            public boolean isSetInvestorInVisible()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(INVESTORINVISIBLE$4) != 0;
                }
            }
            
            /**
             * Sets the "InvestorInVisible" element
             */
            public void setInvestorInVisible(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible investorInVisible)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible)get_store().find_element_user(INVESTORINVISIBLE$4, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible)get_store().add_element_user(INVESTORINVISIBLE$4);
                    }
                    target.set(investorInVisible);
                }
            }
            
            /**
             * Appends and returns a new empty "InvestorInVisible" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible addNewInvestorInVisible()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible)get_store().add_element_user(INVESTORINVISIBLE$4);
                    return target;
                }
            }
            
            /**
             * Unsets the "InvestorInVisible" element
             */
            public void unsetInvestorInVisible()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(INVESTORINVISIBLE$4, 0);
                }
            }
            
            /**
             * Gets the "Matching" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching getMatching()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching)get_store().find_element_user(MATCHING$6, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target;
                }
            }
            
            /**
             * True if has "Matching" element
             */
            public boolean isSetMatching()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(MATCHING$6) != 0;
                }
            }
            
            /**
             * Sets the "Matching" element
             */
            public void setMatching(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching matching)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching)get_store().find_element_user(MATCHING$6, 0);
                    if (target == null)
                    {
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching)get_store().add_element_user(MATCHING$6);
                    }
                    target.set(matching);
                }
            }
            
            /**
             * Appends and returns a new empty "Matching" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching addNewMatching()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching)get_store().add_element_user(MATCHING$6);
                    return target;
                }
            }
            
            /**
             * Unsets the "Matching" element
             */
            public void unsetMatching()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(MATCHING$6, 0);
                }
            }
            
            /**
             * Gets array of all "UpdateAddress" elements
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[] getUpdateAddressArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(UPDATEADDRESS$8, targetList);
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets ith "UpdateAddress" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress getUpdateAddressArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress)get_store().find_element_user(UPDATEADDRESS$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "UpdateAddress" element
             */
            public int sizeOfUpdateAddressArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(UPDATEADDRESS$8);
                }
            }
            
            /**
             * Sets array of all "UpdateAddress" element
             */
            public void setUpdateAddressArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[] updateAddressArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(updateAddressArray, UPDATEADDRESS$8);
                }
            }
            
            /**
             * Sets ith "UpdateAddress" element
             */
            public void setUpdateAddressArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress updateAddress)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress)get_store().find_element_user(UPDATEADDRESS$8, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(updateAddress);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "UpdateAddress" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress insertNewUpdateAddress(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress)get_store().insert_element_user(UPDATEADDRESS$8, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "UpdateAddress" element
             */
            public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress addNewUpdateAddress()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress target = null;
                    target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress)get_store().add_element_user(UPDATEADDRESS$8);
                    return target;
                }
            }
            
            /**
             * Removes the ith "UpdateAddress" element
             */
            public void removeUpdateAddress(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(UPDATEADDRESS$8, i);
                }
            }
            /**
             * An XML Account(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public static class AccountImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account
            {
                private static final long serialVersionUID = 1L;
                
                public AccountImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName OPENACCOUNT$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "OpenAccount");
                private static final javax.xml.namespace.QName VOBTVSUPDATE$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "VOBTVSUpdate");
                private static final javax.xml.namespace.QName UPDATEACCOUNT$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "UpdateAccount");
                private static final javax.xml.namespace.QName DELETEACCOUNT$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DeleteAccount");
                
                
                /**
                 * Gets array of all "OpenAccount" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[] getOpenAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(OPENACCOUNT$0, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[] result = new tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "OpenAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType getOpenAccountArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType)get_store().find_element_user(OPENACCOUNT$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "OpenAccount" element
                 */
                public int sizeOfOpenAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(OPENACCOUNT$0);
                    }
                }
                
                /**
                 * Sets array of all "OpenAccount" element
                 */
                public void setOpenAccountArray(tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[] openAccountArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(openAccountArray, OPENACCOUNT$0);
                    }
                }
                
                /**
                 * Sets ith "OpenAccount" element
                 */
                public void setOpenAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType openAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType)get_store().find_element_user(OPENACCOUNT$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(openAccount);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "OpenAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType insertNewOpenAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType)get_store().insert_element_user(OPENACCOUNT$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "OpenAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType addNewOpenAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType)get_store().add_element_user(OPENACCOUNT$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "OpenAccount" element
                 */
                public void removeOpenAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(OPENACCOUNT$0, i);
                    }
                }
                
                /**
                 * Gets the "VOBTVSUpdate" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate getVOBTVSUpdate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate)get_store().find_element_user(VOBTVSUPDATE$2, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "VOBTVSUpdate" element
                 */
                public boolean isSetVOBTVSUpdate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(VOBTVSUPDATE$2) != 0;
                    }
                }
                
                /**
                 * Sets the "VOBTVSUpdate" element
                 */
                public void setVOBTVSUpdate(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate vobtvsUpdate)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate)get_store().find_element_user(VOBTVSUPDATE$2, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate)get_store().add_element_user(VOBTVSUPDATE$2);
                      }
                      target.set(vobtvsUpdate);
                    }
                }
                
                /**
                 * Appends and returns a new empty "VOBTVSUpdate" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate addNewVOBTVSUpdate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate)get_store().add_element_user(VOBTVSUPDATE$2);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "VOBTVSUpdate" element
                 */
                public void unsetVOBTVSUpdate()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(VOBTVSUPDATE$2, 0);
                    }
                }
                
                /**
                 * Gets array of all "UpdateAccount" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[] getUpdateAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(UPDATEACCOUNT$4, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "UpdateAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount getUpdateAccountArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount)get_store().find_element_user(UPDATEACCOUNT$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "UpdateAccount" element
                 */
                public int sizeOfUpdateAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(UPDATEACCOUNT$4);
                    }
                }
                
                /**
                 * Sets array of all "UpdateAccount" element
                 */
                public void setUpdateAccountArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[] updateAccountArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(updateAccountArray, UPDATEACCOUNT$4);
                    }
                }
                
                /**
                 * Sets ith "UpdateAccount" element
                 */
                public void setUpdateAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount updateAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount)get_store().find_element_user(UPDATEACCOUNT$4, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(updateAccount);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UpdateAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount insertNewUpdateAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount)get_store().insert_element_user(UPDATEACCOUNT$4, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UpdateAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount addNewUpdateAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount)get_store().add_element_user(UPDATEACCOUNT$4);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "UpdateAccount" element
                 */
                public void removeUpdateAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(UPDATEACCOUNT$4, i);
                    }
                }
                
                /**
                 * Gets array of all "DeleteAccount" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[] getDeleteAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(DELETEACCOUNT$6, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "DeleteAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount getDeleteAccountArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount)get_store().find_element_user(DELETEACCOUNT$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "DeleteAccount" element
                 */
                public int sizeOfDeleteAccountArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(DELETEACCOUNT$6);
                    }
                }
                
                /**
                 * Sets array of all "DeleteAccount" element
                 */
                public void setDeleteAccountArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[] deleteAccountArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(deleteAccountArray, DELETEACCOUNT$6);
                    }
                }
                
                /**
                 * Sets ith "DeleteAccount" element
                 */
                public void setDeleteAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount deleteAccount)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount)get_store().find_element_user(DELETEACCOUNT$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(deleteAccount);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "DeleteAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount insertNewDeleteAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount)get_store().insert_element_user(DELETEACCOUNT$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "DeleteAccount" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount addNewDeleteAccount()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount)get_store().add_element_user(DELETEACCOUNT$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "DeleteAccount" element
                 */
                public void removeDeleteAccount(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(DELETEACCOUNT$6, i);
                    }
                }
                /**
                 * An XML VOBTVSUpdate(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class VOBTVSUpdateImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate
                {
                    private static final long serialVersionUID = 1L;
                    
                    public VOBTVSUpdateImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                    
                    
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
                }
                /**
                 * An XML UpdateAccount(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class UpdateAccountImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount
                {
                    private static final long serialVersionUID = 1L;
                    
                    public UpdateAccountImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                    private static final javax.xml.namespace.QName IBAN$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "IBAN");
                    private static final javax.xml.namespace.QName PROCESSSTATUS$6 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ProcessStatus");
                    private static final javax.xml.namespace.QName PORTFOLIOCODE$8 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "PortfolioCode");
                    private static final javax.xml.namespace.QName INVESTMENTFUNDCHMBRCODE$10 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvestmentFundCHMbrCode");
                    private static final javax.xml.namespace.QName TRUSTCOMPANYCHMBRCODE$12 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TrustCompanyCHMbrCode");
                    
                    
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
                     * Gets the "ProcessStatus" element
                     */
                    public java.lang.String getProcessStatus()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSSTATUS$6, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().find_element_user(PROCESSSTATUS$6, 0);
                        return target;
                      }
                    }
                    
                    /**
                     * True if has "ProcessStatus" element
                     */
                    public boolean isSetProcessStatus()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(PROCESSSTATUS$6) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROCESSSTATUS$6, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROCESSSTATUS$6);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().find_element_user(PROCESSSTATUS$6, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus)get_store().add_element_user(PROCESSSTATUS$6);
                        }
                        target.set(processStatus);
                      }
                    }
                    
                    /**
                     * Unsets the "ProcessStatus" element
                     */
                    public void unsetProcessStatus()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(PROCESSSTATUS$6, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PORTFOLIOCODE$8, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().find_element_user(PORTFOLIOCODE$8, 0);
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
                        return get_store().count_elements(PORTFOLIOCODE$8) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PORTFOLIOCODE$8, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PORTFOLIOCODE$8);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().find_element_user(PORTFOLIOCODE$8, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.PortfolioCode)get_store().add_element_user(PORTFOLIOCODE$8);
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
                        get_store().remove_element(PORTFOLIOCODE$8, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$10, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$10, 0);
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
                        return get_store().count_elements(INVESTMENTFUNDCHMBRCODE$10) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$10, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$10);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(INVESTMENTFUNDCHMBRCODE$10, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(INVESTMENTFUNDCHMBRCODE$10);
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
                        get_store().remove_element(INVESTMENTFUNDCHMBRCODE$10, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$12, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$12, 0);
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
                        return get_store().count_elements(TRUSTCOMPANYCHMBRCODE$12) != 0;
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$12, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRUSTCOMPANYCHMBRCODE$12);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().find_element_user(TRUSTCOMPANYCHMBRCODE$12, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.CHMemberCode)get_store().add_element_user(TRUSTCOMPANYCHMBRCODE$12);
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
                        get_store().remove_element(TRUSTCOMPANYCHMBRCODE$12, 0);
                      }
                    }
                }
                /**
                 * An XML DeleteAccount(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class DeleteAccountImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount
                {
                    private static final long serialVersionUID = 1L;
                    
                    public DeleteAccountImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                    
                    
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
                }
            }
            /**
             * An XML InvestorInVisible(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public static class InvestorInVisibleImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible
            {
                private static final long serialVersionUID = 1L;
                
                public InvestorInVisibleImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INVSCANCEL$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsCancel");
                private static final javax.xml.namespace.QName INVSCONFIRM$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsConfirm");
                
                
                /**
                 * Gets array of all "InvsCancel" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[] getInvsCancelArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INVSCANCEL$0, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "InvsCancel" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel getInvsCancelArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel)get_store().find_element_user(INVSCANCEL$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "InvsCancel" element
                 */
                public int sizeOfInvsCancelArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSCANCEL$0);
                    }
                }
                
                /**
                 * Sets array of all "InvsCancel" element
                 */
                public void setInvsCancelArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[] invsCancelArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(invsCancelArray, INVSCANCEL$0);
                    }
                }
                
                /**
                 * Sets ith "InvsCancel" element
                 */
                public void setInvsCancelArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel invsCancel)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel)get_store().find_element_user(INVSCANCEL$0, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(invsCancel);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsCancel" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel insertNewInvsCancel(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel)get_store().insert_element_user(INVSCANCEL$0, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsCancel" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel addNewInvsCancel()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel)get_store().add_element_user(INVSCANCEL$0);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "InvsCancel" element
                 */
                public void removeInvsCancel(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSCANCEL$0, i);
                    }
                }
                
                /**
                 * Gets array of all "InvsConfirm" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[] getInvsConfirmArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(INVSCONFIRM$2, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "InvsConfirm" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm getInvsConfirmArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm)get_store().find_element_user(INVSCONFIRM$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "InvsConfirm" element
                 */
                public int sizeOfInvsConfirmArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(INVSCONFIRM$2);
                    }
                }
                
                /**
                 * Sets array of all "InvsConfirm" element
                 */
                public void setInvsConfirmArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[] invsConfirmArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(invsConfirmArray, INVSCONFIRM$2);
                    }
                }
                
                /**
                 * Sets ith "InvsConfirm" element
                 */
                public void setInvsConfirmArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm invsConfirm)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm)get_store().find_element_user(INVSCONFIRM$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(invsConfirm);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsConfirm" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm insertNewInvsConfirm(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm)get_store().insert_element_user(INVSCONFIRM$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsConfirm" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm addNewInvsConfirm()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm)get_store().add_element_user(INVSCONFIRM$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "InvsConfirm" element
                 */
                public void removeInvsConfirm(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(INVSCONFIRM$2, i);
                    }
                }
                /**
                 * An XML InvsCancel(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class InvsCancelImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel
                {
                    private static final long serialVersionUID = 1L;
                    
                    public InvsCancelImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSISINBODY$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsISINBody");
                    
                    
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
                     * Gets array of all "InvsISINBody" elements
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[] getInvsISINBodyArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(INVSISINBODY$2, targetList);
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody getInvsISINBodyArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody)get_store().find_element_user(INVSISINBODY$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "InvsISINBody" element
                     */
                    public int sizeOfInvsISINBodyArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INVSISINBODY$2);
                      }
                    }
                    
                    /**
                     * Sets array of all "InvsISINBody" element
                     */
                    public void setInvsISINBodyArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[] invsISINBodyArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(invsISINBodyArray, INVSISINBODY$2);
                      }
                    }
                    
                    /**
                     * Sets ith "InvsISINBody" element
                     */
                    public void setInvsISINBodyArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody invsISINBody)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody)get_store().find_element_user(INVSISINBODY$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(invsISINBody);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody insertNewInvsISINBody(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody)get_store().insert_element_user(INVSISINBODY$2, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody addNewInvsISINBody()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody)get_store().add_element_user(INVSISINBODY$2);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "InvsISINBody" element
                     */
                    public void removeInvsISINBody(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INVSISINBODY$2, i);
                      }
                    }
                    /**
                     * An XML InvsISINBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class InvsISINBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public InvsISINBodyImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName INVSACCNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                      private static final javax.xml.namespace.QName ISINCODE$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ISINCode");
                      
                      
                      /**
                       * Gets the "InvsAccNo" element
                       */
                      public java.lang.String getInvsAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$0, 0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$0, 0);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$0);
                          }
                          target.set(invsAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "ISINCode" element
                       */
                      public java.lang.String getISINCode()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ISINCode" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetISINCode()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ISINCODE$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ISINCode" element
                       */
                      public void setISINCode(java.lang.String isinCode)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISINCODE$2);
                          }
                          target.setStringValue(isinCode);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ISINCode" element
                       */
                      public void xsetISINCode(tr.com.mkk.ksp.common.message.v0005.AccountNumber isinCode)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ISINCODE$2);
                          }
                          target.set(isinCode);
                        }
                      }
                    }
                }
                /**
                 * An XML InvsConfirm(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class InvsConfirmImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm
                {
                    private static final long serialVersionUID = 1L;
                    
                    public InvsConfirmImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSISINBODY$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsISINBody");
                    
                    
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
                     * Gets array of all "InvsISINBody" elements
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[] getInvsISINBodyArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(INVSISINBODY$2, targetList);
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody getInvsISINBodyArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody)get_store().find_element_user(INVSISINBODY$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "InvsISINBody" element
                     */
                    public int sizeOfInvsISINBodyArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(INVSISINBODY$2);
                      }
                    }
                    
                    /**
                     * Sets array of all "InvsISINBody" element
                     */
                    public void setInvsISINBodyArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[] invsISINBodyArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(invsISINBodyArray, INVSISINBODY$2);
                      }
                    }
                    
                    /**
                     * Sets ith "InvsISINBody" element
                     */
                    public void setInvsISINBodyArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody invsISINBody)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody)get_store().find_element_user(INVSISINBODY$2, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(invsISINBody);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody insertNewInvsISINBody(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody)get_store().insert_element_user(INVSISINBODY$2, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "InvsISINBody" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody addNewInvsISINBody()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody)get_store().add_element_user(INVSISINBODY$2);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "InvsISINBody" element
                     */
                    public void removeInvsISINBody(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(INVSISINBODY$2, i);
                      }
                    }
                    /**
                     * An XML InvsISINBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class InvsISINBodyImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public InvsISINBodyImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName INVSACCNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                      private static final javax.xml.namespace.QName ISINCODE$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ISINCode");
                      
                      
                      /**
                       * Gets the "InvsAccNo" element
                       */
                      public java.lang.String getInvsAccNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$0, 0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$0, 0);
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
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INVSACCNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INVSACCNO$0);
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
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(INVSACCNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(INVSACCNO$0);
                          }
                          target.set(invsAccNo);
                        }
                      }
                      
                      /**
                       * Gets the "ISINCode" element
                       */
                      public java.lang.String getISINCode()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ISINCode" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetISINCode()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ISINCODE$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ISINCode" element
                       */
                      public void setISINCode(java.lang.String isinCode)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISINCODE$2);
                          }
                          target.setStringValue(isinCode);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ISINCode" element
                       */
                      public void xsetISINCode(tr.com.mkk.ksp.common.message.v0005.AccountNumber isinCode)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().find_element_user(ISINCODE$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountNumber)get_store().add_element_user(ISINCODE$2);
                          }
                          target.set(isinCode);
                        }
                      }
                    }
                }
            }
            /**
             * An XML Matching(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public static class MatchingImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching
            {
                private static final long serialVersionUID = 1L;
                
                public MatchingImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName MATCHINGENTRY$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "MatchingEntry");
                private static final javax.xml.namespace.QName PROCESSMATCHING$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ProcessMatching");
                
                
                /**
                 * Gets the "MatchingEntry" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry getMatchingEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry)get_store().find_element_user(MATCHINGENTRY$0, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target;
                    }
                }
                
                /**
                 * True if has "MatchingEntry" element
                 */
                public boolean isSetMatchingEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(MATCHINGENTRY$0) != 0;
                    }
                }
                
                /**
                 * Sets the "MatchingEntry" element
                 */
                public void setMatchingEntry(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry matchingEntry)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry)get_store().find_element_user(MATCHINGENTRY$0, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry)get_store().add_element_user(MATCHINGENTRY$0);
                      }
                      target.set(matchingEntry);
                    }
                }
                
                /**
                 * Appends and returns a new empty "MatchingEntry" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry addNewMatchingEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry)get_store().add_element_user(MATCHINGENTRY$0);
                      return target;
                    }
                }
                
                /**
                 * Unsets the "MatchingEntry" element
                 */
                public void unsetMatchingEntry()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(MATCHINGENTRY$0, 0);
                    }
                }
                
                /**
                 * Gets array of all "ProcessMatching" elements
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[] getProcessMatchingArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(PROCESSMATCHING$2, targetList);
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "ProcessMatching" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching getProcessMatchingArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching)get_store().find_element_user(PROCESSMATCHING$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "ProcessMatching" element
                 */
                public int sizeOfProcessMatchingArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(PROCESSMATCHING$2);
                    }
                }
                
                /**
                 * Sets array of all "ProcessMatching" element
                 */
                public void setProcessMatchingArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[] processMatchingArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(processMatchingArray, PROCESSMATCHING$2);
                    }
                }
                
                /**
                 * Sets ith "ProcessMatching" element
                 */
                public void setProcessMatchingArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching processMatching)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching)get_store().find_element_user(PROCESSMATCHING$2, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(processMatching);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessMatching" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching insertNewProcessMatching(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching)get_store().insert_element_user(PROCESSMATCHING$2, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessMatching" element
                 */
                public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching addNewProcessMatching()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching target = null;
                      target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching)get_store().add_element_user(PROCESSMATCHING$2);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "ProcessMatching" element
                 */
                public void removeProcessMatching(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(PROCESSMATCHING$2, i);
                    }
                }
                /**
                 * An XML MatchingEntry(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class MatchingEntryImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry
                {
                    private static final long serialVersionUID = 1L;
                    
                    public MatchingEntryImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName INSTCODE$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                    private static final javax.xml.namespace.QName ACCOUNTPARTICIPANTS$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "AccountParticipants");
                    
                    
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
                     * Gets array of all "AccountParticipants" elements
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[] getAccountParticipantsArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        java.util.List targetList = new java.util.ArrayList();
                        get_store().find_all_element_users(ACCOUNTPARTICIPANTS$4, targetList);
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[] result = new tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[targetList.size()];
                        targetList.toArray(result);
                        return result;
                      }
                    }
                    
                    /**
                     * Gets ith "AccountParticipants" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants getAccountParticipantsArray(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants)get_store().find_element_user(ACCOUNTPARTICIPANTS$4, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        return target;
                      }
                    }
                    
                    /**
                     * Returns number of "AccountParticipants" element
                     */
                    public int sizeOfAccountParticipantsArray()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        return get_store().count_elements(ACCOUNTPARTICIPANTS$4);
                      }
                    }
                    
                    /**
                     * Sets array of all "AccountParticipants" element
                     */
                    public void setAccountParticipantsArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[] accountParticipantsArray)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        arraySetterHelper(accountParticipantsArray, ACCOUNTPARTICIPANTS$4);
                      }
                    }
                    
                    /**
                     * Sets ith "AccountParticipants" element
                     */
                    public void setAccountParticipantsArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants accountParticipants)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants)get_store().find_element_user(ACCOUNTPARTICIPANTS$4, i);
                        if (target == null)
                        {
                          throw new IndexOutOfBoundsException();
                        }
                        target.set(accountParticipants);
                      }
                    }
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "AccountParticipants" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants insertNewAccountParticipants(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants)get_store().insert_element_user(ACCOUNTPARTICIPANTS$4, i);
                        return target;
                      }
                    }
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "AccountParticipants" element
                     */
                    public tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants addNewAccountParticipants()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants target = null;
                        target = (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants)get_store().add_element_user(ACCOUNTPARTICIPANTS$4);
                        return target;
                      }
                    }
                    
                    /**
                     * Removes the ith "AccountParticipants" element
                     */
                    public void removeAccountParticipants(int i)
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        get_store().remove_element(ACCOUNTPARTICIPANTS$4, i);
                      }
                    }
                    /**
                     * An XML AccountParticipants(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public static class AccountParticipantsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants
                    {
                      private static final long serialVersionUID = 1L;
                      
                      public AccountParticipantsImpl(org.apache.xmlbeans.SchemaType sType)
                      {
                        super(sType);
                      }
                      
                      private static final javax.xml.namespace.QName CRIREGNO$0 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "CRIRegNo");
                      private static final javax.xml.namespace.QName DOMESTICFOREIGN$2 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "DomesticForeign");
                      private static final javax.xml.namespace.QName PARTICIPANTIDENTITYTYPE$4 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "ParticipantIdentityType");
                      private static final javax.xml.namespace.QName TAXPAYERTYPE$6 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "TaxpayerType");
                      private static final javax.xml.namespace.QName ISPERMANENTREPR$8 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "IsPermanentRepr");
                      private static final javax.xml.namespace.QName PARTNERSHIPRATIO$10 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "PartnershipRatio");
                      private static final javax.xml.namespace.QName PARTICIPANT$12 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Participant");
                      private static final javax.xml.namespace.QName ADDRESS$14 = 
                        new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Address");
                      
                      
                      /**
                       * Gets the "CRIRegNo" element
                       */
                      public java.lang.String getCRIRegNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRIREGNO$0, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "CRIRegNo" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetCRIRegNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(CRIREGNO$0, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "CRIRegNo" element
                       */
                      public boolean isSetCRIRegNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(CRIREGNO$0) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "CRIRegNo" element
                       */
                      public void setCRIRegNo(java.lang.String criRegNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRIREGNO$0, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CRIREGNO$0);
                          }
                          target.setStringValue(criRegNo);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "CRIRegNo" element
                       */
                      public void xsetCRIRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber criRegNo)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(CRIREGNO$0, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().add_element_user(CRIREGNO$0);
                          }
                          target.set(criRegNo);
                        }
                      }
                      
                      /**
                       * Unsets the "CRIRegNo" element
                       */
                      public void unsetCRIRegNo()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(CRIREGNO$0, 0);
                        }
                      }
                      
                      /**
                       * Gets the "DomesticForeign" element
                       */
                      public java.lang.String getDomesticForeign()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMESTICFOREIGN$2, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "DomesticForeign" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.DomesticForeign xgetDomesticForeign()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DomesticForeign target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DomesticForeign)get_store().find_element_user(DOMESTICFOREIGN$2, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "DomesticForeign" element
                       */
                      public void setDomesticForeign(java.lang.String domesticForeign)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOMESTICFOREIGN$2, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOMESTICFOREIGN$2);
                          }
                          target.setStringValue(domesticForeign);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "DomesticForeign" element
                       */
                      public void xsetDomesticForeign(tr.com.mkk.ksp.common.message.v0005.DomesticForeign domesticForeign)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.DomesticForeign target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.DomesticForeign)get_store().find_element_user(DOMESTICFOREIGN$2, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.DomesticForeign)get_store().add_element_user(DOMESTICFOREIGN$2);
                          }
                          target.set(domesticForeign);
                        }
                      }
                      
                      /**
                       * Gets the "ParticipantIdentityType" element
                       */
                      public java.lang.String getParticipantIdentityType()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTICIPANTIDENTITYTYPE$4, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "ParticipantIdentityType" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.EntityType xgetParticipantIdentityType()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.EntityType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.EntityType)get_store().find_element_user(PARTICIPANTIDENTITYTYPE$4, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "ParticipantIdentityType" element
                       */
                      public void setParticipantIdentityType(java.lang.String participantIdentityType)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTICIPANTIDENTITYTYPE$4, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTICIPANTIDENTITYTYPE$4);
                          }
                          target.setStringValue(participantIdentityType);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "ParticipantIdentityType" element
                       */
                      public void xsetParticipantIdentityType(tr.com.mkk.ksp.common.message.v0005.EntityType participantIdentityType)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.EntityType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.EntityType)get_store().find_element_user(PARTICIPANTIDENTITYTYPE$4, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.EntityType)get_store().add_element_user(PARTICIPANTIDENTITYTYPE$4);
                          }
                          target.set(participantIdentityType);
                        }
                      }
                      
                      /**
                       * Gets the "TaxpayerType" element
                       */
                      public java.lang.String getTaxpayerType()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXPAYERTYPE$6, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "TaxpayerType" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.TaxpayerType xgetTaxpayerType()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.TaxpayerType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.TaxpayerType)get_store().find_element_user(TAXPAYERTYPE$6, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "TaxpayerType" element
                       */
                      public void setTaxpayerType(java.lang.String taxpayerType)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXPAYERTYPE$6, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXPAYERTYPE$6);
                          }
                          target.setStringValue(taxpayerType);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "TaxpayerType" element
                       */
                      public void xsetTaxpayerType(tr.com.mkk.ksp.common.message.v0005.TaxpayerType taxpayerType)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.TaxpayerType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.TaxpayerType)get_store().find_element_user(TAXPAYERTYPE$6, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.TaxpayerType)get_store().add_element_user(TAXPAYERTYPE$6);
                          }
                          target.set(taxpayerType);
                        }
                      }
                      
                      /**
                       * Gets the "IsPermanentRepr" element
                       */
                      public java.lang.String getIsPermanentRepr()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPERMANENTREPR$8, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getStringValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "IsPermanentRepr" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPermanentRepr()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPERMANENTREPR$8, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * True if has "IsPermanentRepr" element
                       */
                      public boolean isSetIsPermanentRepr()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(ISPERMANENTREPR$8) != 0;
                        }
                      }
                      
                      /**
                       * Sets the "IsPermanentRepr" element
                       */
                      public void setIsPermanentRepr(java.lang.String isPermanentRepr)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISPERMANENTREPR$8, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISPERMANENTREPR$8);
                          }
                          target.setStringValue(isPermanentRepr);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "IsPermanentRepr" element
                       */
                      public void xsetIsPermanentRepr(tr.com.mkk.ksp.common.message.v0005.YesNo isPermanentRepr)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.YesNo target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().find_element_user(ISPERMANENTREPR$8, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.YesNo)get_store().add_element_user(ISPERMANENTREPR$8);
                          }
                          target.set(isPermanentRepr);
                        }
                      }
                      
                      /**
                       * Unsets the "IsPermanentRepr" element
                       */
                      public void unsetIsPermanentRepr()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(ISPERMANENTREPR$8, 0);
                        }
                      }
                      
                      /**
                       * Gets the "PartnershipRatio" element
                       */
                      public java.math.BigDecimal getPartnershipRatio()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTNERSHIPRATIO$10, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target.getBigDecimalValue();
                        }
                      }
                      
                      /**
                       * Gets (as xml) the "PartnershipRatio" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio xgetPartnershipRatio()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio)get_store().find_element_user(PARTNERSHIPRATIO$10, 0);
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "PartnershipRatio" element
                       */
                      public void setPartnershipRatio(java.math.BigDecimal partnershipRatio)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          org.apache.xmlbeans.SimpleValue target = null;
                          target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTNERSHIPRATIO$10, 0);
                          if (target == null)
                          {
                            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTNERSHIPRATIO$10);
                          }
                          target.setBigDecimalValue(partnershipRatio);
                        }
                      }
                      
                      /**
                       * Sets (as xml) the "PartnershipRatio" element
                       */
                      public void xsetPartnershipRatio(tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio partnershipRatio)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio)get_store().find_element_user(PARTNERSHIPRATIO$10, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio)get_store().add_element_user(PARTNERSHIPRATIO$10);
                          }
                          target.set(partnershipRatio);
                        }
                      }
                      
                      /**
                       * Gets the "Participant" element
                       */
                      public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity getParticipant()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity target = null;
                          target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity)get_store().find_element_user(PARTICIPANT$12, 0);
                          if (target == null)
                          {
                            return null;
                          }
                          return target;
                        }
                      }
                      
                      /**
                       * Sets the "Participant" element
                       */
                      public void setParticipant(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity participant)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity target = null;
                          target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity)get_store().find_element_user(PARTICIPANT$12, 0);
                          if (target == null)
                          {
                            target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity)get_store().add_element_user(PARTICIPANT$12);
                          }
                          target.set(participant);
                        }
                      }
                      
                      /**
                       * Appends and returns a new empty "Participant" element
                       */
                      public tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity addNewParticipant()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity target = null;
                          target = (tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity)get_store().add_element_user(PARTICIPANT$12);
                          return target;
                        }
                      }
                      
                      /**
                       * Gets array of all "Address" elements
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AddressType[] getAddressArray()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          java.util.List targetList = new java.util.ArrayList();
                          get_store().find_all_element_users(ADDRESS$14, targetList);
                          tr.com.mkk.ksp.common.message.v0005.AddressType[] result = new tr.com.mkk.ksp.common.message.v0005.AddressType[targetList.size()];
                          targetList.toArray(result);
                          return result;
                        }
                      }
                      
                      /**
                       * Gets ith "Address" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AddressType getAddressArray(int i)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().find_element_user(ADDRESS$14, i);
                          if (target == null)
                          {
                            throw new IndexOutOfBoundsException();
                          }
                          return target;
                        }
                      }
                      
                      /**
                       * Returns number of "Address" element
                       */
                      public int sizeOfAddressArray()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          return get_store().count_elements(ADDRESS$14);
                        }
                      }
                      
                      /**
                       * Sets array of all "Address" element
                       */
                      public void setAddressArray(tr.com.mkk.ksp.common.message.v0005.AddressType[] addressArray)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          arraySetterHelper(addressArray, ADDRESS$14);
                        }
                      }
                      
                      /**
                       * Sets ith "Address" element
                       */
                      public void setAddressArray(int i, tr.com.mkk.ksp.common.message.v0005.AddressType address)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().find_element_user(ADDRESS$14, i);
                          if (target == null)
                          {
                            throw new IndexOutOfBoundsException();
                          }
                          target.set(address);
                        }
                      }
                      
                      /**
                       * Inserts and returns a new empty value (as xml) as the ith "Address" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AddressType insertNewAddress(int i)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().insert_element_user(ADDRESS$14, i);
                          return target;
                        }
                      }
                      
                      /**
                       * Appends and returns a new empty value (as xml) as the last "Address" element
                       */
                      public tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress()
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                          target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().add_element_user(ADDRESS$14);
                          return target;
                        }
                      }
                      
                      /**
                       * Removes the ith "Address" element
                       */
                      public void removeAddress(int i)
                      {
                        synchronized (monitor())
                        {
                          check_orphaned();
                          get_store().remove_element(ADDRESS$14, i);
                        }
                      }
                    }
                }
                /**
                 * An XML ProcessMatching(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public static class ProcessMatchingImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching
                {
                    private static final long serialVersionUID = 1L;
                    
                    public ProcessMatchingImpl(org.apache.xmlbeans.SchemaType sType)
                    {
                      super(sType);
                    }
                    
                    private static final javax.xml.namespace.QName ORDERSEQNO$0 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "OrderSeqNo");
                    private static final javax.xml.namespace.QName INSTCODE$2 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                    private static final javax.xml.namespace.QName INVSACCNO$4 = 
                      new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                    
                    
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
                     * Gets the "InstCode" element
                     */
                    public java.lang.String getInstCode()
                    {
                      synchronized (monitor())
                      {
                        check_orphaned();
                        org.apache.xmlbeans.SimpleValue target = null;
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, 0);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, 0);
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
                        target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTCODE$2);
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
                        target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().find_element_user(INSTCODE$2, 0);
                        if (target == null)
                        {
                          target = (tr.com.mkk.ksp.common.message.v0005.MemberCode)get_store().add_element_user(INSTCODE$2);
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
                }
            }
            /**
             * An XML UpdateAddress(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public static class UpdateAddressImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress
            {
                private static final long serialVersionUID = 1L;
                
                public UpdateAddressImpl(org.apache.xmlbeans.SchemaType sType)
                {
                    super(sType);
                }
                
                private static final javax.xml.namespace.QName INSTCODE$0 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InstCode");
                private static final javax.xml.namespace.QName INVSACCNO$2 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "InvsAccNo");
                private static final javax.xml.namespace.QName CRIREGNO$4 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "CRIRegNo");
                private static final javax.xml.namespace.QName ADDRESS$6 = 
                    new javax.xml.namespace.QName("http://ksp.mkk.com.tr/account/message/account/v0_005", "Address");
                
                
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
                 * Gets the "CRIRegNo" element
                 */
                public java.lang.String getCRIRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRIREGNO$4, 0);
                      if (target == null)
                      {
                        return null;
                      }
                      return target.getStringValue();
                    }
                }
                
                /**
                 * Gets (as xml) the "CRIRegNo" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetCRIRegNo()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(CRIREGNO$4, 0);
                      return target;
                    }
                }
                
                /**
                 * Sets the "CRIRegNo" element
                 */
                public void setCRIRegNo(java.lang.String criRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      org.apache.xmlbeans.SimpleValue target = null;
                      target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CRIREGNO$4, 0);
                      if (target == null)
                      {
                        target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CRIREGNO$4);
                      }
                      target.setStringValue(criRegNo);
                    }
                }
                
                /**
                 * Sets (as xml) the "CRIRegNo" element
                 */
                public void xsetCRIRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber criRegNo)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().find_element_user(CRIREGNO$4, 0);
                      if (target == null)
                      {
                        target = (tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber)get_store().add_element_user(CRIREGNO$4);
                      }
                      target.set(criRegNo);
                    }
                }
                
                /**
                 * Gets array of all "Address" elements
                 */
                public tr.com.mkk.ksp.common.message.v0005.AddressType[] getAddressArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      java.util.List targetList = new java.util.ArrayList();
                      get_store().find_all_element_users(ADDRESS$6, targetList);
                      tr.com.mkk.ksp.common.message.v0005.AddressType[] result = new tr.com.mkk.ksp.common.message.v0005.AddressType[targetList.size()];
                      targetList.toArray(result);
                      return result;
                    }
                }
                
                /**
                 * Gets ith "Address" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AddressType getAddressArray(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().find_element_user(ADDRESS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      return target;
                    }
                }
                
                /**
                 * Returns number of "Address" element
                 */
                public int sizeOfAddressArray()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      return get_store().count_elements(ADDRESS$6);
                    }
                }
                
                /**
                 * Sets array of all "Address" element
                 */
                public void setAddressArray(tr.com.mkk.ksp.common.message.v0005.AddressType[] addressArray)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      arraySetterHelper(addressArray, ADDRESS$6);
                    }
                }
                
                /**
                 * Sets ith "Address" element
                 */
                public void setAddressArray(int i, tr.com.mkk.ksp.common.message.v0005.AddressType address)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().find_element_user(ADDRESS$6, i);
                      if (target == null)
                      {
                        throw new IndexOutOfBoundsException();
                      }
                      target.set(address);
                    }
                }
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Address" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AddressType insertNewAddress(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().insert_element_user(ADDRESS$6, i);
                      return target;
                    }
                }
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Address" element
                 */
                public tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress()
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      tr.com.mkk.ksp.common.message.v0005.AddressType target = null;
                      target = (tr.com.mkk.ksp.common.message.v0005.AddressType)get_store().add_element_user(ADDRESS$6);
                      return target;
                    }
                }
                
                /**
                 * Removes the ith "Address" element
                 */
                public void removeAddress(int i)
                {
                    synchronized (monitor())
                    {
                      check_orphaned();
                      get_store().remove_element(ADDRESS$6, i);
                    }
                }
            }
        }
    }
}
