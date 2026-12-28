/*
 * An XML document type.
 * Localname: AccountMessage
 * Namespace: http://ksp.mkk.com.tr/account/message/account/v0_005
 * Java type: tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.account.v0005;


/**
 * A document containing one AccountMessage(@http://ksp.mkk.com.tr/account/message/account/v0_005) element.
 *
 * This is a complex type.
 */
public interface AccountMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountmessage4d14doctype");
    
    /**
     * Gets the "AccountMessage" element
     */
    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage getAccountMessage();
    
    /**
     * Sets the "AccountMessage" element
     */
    void setAccountMessage(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage accountMessage);
    
    /**
     * Appends and returns a new empty "AccountMessage" element
     */
    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage addNewAccountMessage();
    
    /**
     * An XML AccountMessage(@http://ksp.mkk.com.tr/account/message/account/v0_005).
     *
     * This is a complex type.
     */
    public interface AccountMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountmessage806aelemtype");
        
        /**
         * Gets the "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType getRootMsg();
        
        /**
         * Sets the "RootMsg" element
         */
        void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageType rootMsg);
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageType addNewRootMsg();
        
        /**
         * Gets the "AccountBody" element
         */
        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody getAccountBody();
        
        /**
         * Sets the "AccountBody" element
         */
        void setAccountBody(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody accountBody);
        
        /**
         * Appends and returns a new empty "AccountBody" element
         */
        tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody addNewAccountBody();
        
        /**
         * An XML AccountBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
         *
         * This is a complex type.
         */
        public interface AccountBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountbodyec4felemtype");
            
            /**
             * Gets the "Account" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account getAccount();
            
            /**
             * True if has "Account" element
             */
            boolean isSetAccount();
            
            /**
             * Sets the "Account" element
             */
            void setAccount(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account account);
            
            /**
             * Appends and returns a new empty "Account" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account addNewAccount();
            
            /**
             * Unsets the "Account" element
             */
            void unsetAccount();
            
            /**
             * Gets the "CSVContent" element
             */
            java.lang.String getCSVContent();
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            org.apache.xmlbeans.XmlString xgetCSVContent();
            
            /**
             * True if has "CSVContent" element
             */
            boolean isSetCSVContent();
            
            /**
             * Sets the "CSVContent" element
             */
            void setCSVContent(java.lang.String csvContent);
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent);
            
            /**
             * Unsets the "CSVContent" element
             */
            void unsetCSVContent();
            
            /**
             * Gets the "InvestorInVisible" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible getInvestorInVisible();
            
            /**
             * True if has "InvestorInVisible" element
             */
            boolean isSetInvestorInVisible();
            
            /**
             * Sets the "InvestorInVisible" element
             */
            void setInvestorInVisible(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible investorInVisible);
            
            /**
             * Appends and returns a new empty "InvestorInVisible" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible addNewInvestorInVisible();
            
            /**
             * Unsets the "InvestorInVisible" element
             */
            void unsetInvestorInVisible();
            
            /**
             * Gets the "Matching" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching getMatching();
            
            /**
             * True if has "Matching" element
             */
            boolean isSetMatching();
            
            /**
             * Sets the "Matching" element
             */
            void setMatching(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching matching);
            
            /**
             * Appends and returns a new empty "Matching" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching addNewMatching();
            
            /**
             * Unsets the "Matching" element
             */
            void unsetMatching();
            
            /**
             * Gets array of all "UpdateAddress" elements
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[] getUpdateAddressArray();
            
            /**
             * Gets ith "UpdateAddress" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress getUpdateAddressArray(int i);
            
            /**
             * Returns number of "UpdateAddress" element
             */
            int sizeOfUpdateAddressArray();
            
            /**
             * Sets array of all "UpdateAddress" element
             */
            void setUpdateAddressArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress[] updateAddressArray);
            
            /**
             * Sets ith "UpdateAddress" element
             */
            void setUpdateAddressArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress updateAddress);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "UpdateAddress" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress insertNewUpdateAddress(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "UpdateAddress" element
             */
            tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress addNewUpdateAddress();
            
            /**
             * Removes the ith "UpdateAddress" element
             */
            void removeUpdateAddress(int i);
            
            /**
             * An XML Account(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public interface Account extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Account.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("account3d76elemtype");
                
                /**
                 * Gets array of all "OpenAccount" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[] getOpenAccountArray();
                
                /**
                 * Gets ith "OpenAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType getOpenAccountArray(int i);
                
                /**
                 * Returns number of "OpenAccount" element
                 */
                int sizeOfOpenAccountArray();
                
                /**
                 * Sets array of all "OpenAccount" element
                 */
                void setOpenAccountArray(tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType[] openAccountArray);
                
                /**
                 * Sets ith "OpenAccount" element
                 */
                void setOpenAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType openAccount);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "OpenAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType insertNewOpenAccount(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "OpenAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.OpenAccountType addNewOpenAccount();
                
                /**
                 * Removes the ith "OpenAccount" element
                 */
                void removeOpenAccount(int i);
                
                /**
                 * Gets the "VOBTVSUpdate" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate getVOBTVSUpdate();
                
                /**
                 * True if has "VOBTVSUpdate" element
                 */
                boolean isSetVOBTVSUpdate();
                
                /**
                 * Sets the "VOBTVSUpdate" element
                 */
                void setVOBTVSUpdate(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate vobtvsUpdate);
                
                /**
                 * Appends and returns a new empty "VOBTVSUpdate" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate addNewVOBTVSUpdate();
                
                /**
                 * Unsets the "VOBTVSUpdate" element
                 */
                void unsetVOBTVSUpdate();
                
                /**
                 * Gets array of all "UpdateAccount" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[] getUpdateAccountArray();
                
                /**
                 * Gets ith "UpdateAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount getUpdateAccountArray(int i);
                
                /**
                 * Returns number of "UpdateAccount" element
                 */
                int sizeOfUpdateAccountArray();
                
                /**
                 * Sets array of all "UpdateAccount" element
                 */
                void setUpdateAccountArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount[] updateAccountArray);
                
                /**
                 * Sets ith "UpdateAccount" element
                 */
                void setUpdateAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount updateAccount);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UpdateAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount insertNewUpdateAccount(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UpdateAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount addNewUpdateAccount();
                
                /**
                 * Removes the ith "UpdateAccount" element
                 */
                void removeUpdateAccount(int i);
                
                /**
                 * Gets array of all "DeleteAccount" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[] getDeleteAccountArray();
                
                /**
                 * Gets ith "DeleteAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount getDeleteAccountArray(int i);
                
                /**
                 * Returns number of "DeleteAccount" element
                 */
                int sizeOfDeleteAccountArray();
                
                /**
                 * Sets array of all "DeleteAccount" element
                 */
                void setDeleteAccountArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount[] deleteAccountArray);
                
                /**
                 * Sets ith "DeleteAccount" element
                 */
                void setDeleteAccountArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount deleteAccount);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "DeleteAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount insertNewDeleteAccount(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "DeleteAccount" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount addNewDeleteAccount();
                
                /**
                 * Removes the ith "DeleteAccount" element
                 */
                void removeDeleteAccount(int i);
                
                /**
                 * An XML VOBTVSUpdate(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface VOBTVSUpdate extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VOBTVSUpdate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobtvsupdate3589elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.VOBTVSUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML UpdateAccount(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface UpdateAccount extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateAccount.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("updateaccount2c06elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * Gets the "IBAN" element
                     */
                    java.lang.String getIBAN();
                    
                    /**
                     * Gets (as xml) the "IBAN" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.IBAN xgetIBAN();
                    
                    /**
                     * True if has "IBAN" element
                     */
                    boolean isSetIBAN();
                    
                    /**
                     * Sets the "IBAN" element
                     */
                    void setIBAN(java.lang.String iban);
                    
                    /**
                     * Sets (as xml) the "IBAN" element
                     */
                    void xsetIBAN(tr.com.mkk.ksp.common.message.v0005.IBAN iban);
                    
                    /**
                     * Unsets the "IBAN" element
                     */
                    void unsetIBAN();
                    
                    /**
                     * Gets the "ProcessStatus" element
                     */
                    java.lang.String getProcessStatus();
                    
                    /**
                     * Gets (as xml) the "ProcessStatus" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus xgetProcessStatus();
                    
                    /**
                     * True if has "ProcessStatus" element
                     */
                    boolean isSetProcessStatus();
                    
                    /**
                     * Sets the "ProcessStatus" element
                     */
                    void setProcessStatus(java.lang.String processStatus);
                    
                    /**
                     * Sets (as xml) the "ProcessStatus" element
                     */
                    void xsetProcessStatus(tr.com.mkk.ksp.common.message.v0005.AccountProcessStatus processStatus);
                    
                    /**
                     * Unsets the "ProcessStatus" element
                     */
                    void unsetProcessStatus();
                    
                    /**
                     * Gets the "PortfolioCode" element
                     */
                    java.lang.String getPortfolioCode();
                    
                    /**
                     * Gets (as xml) the "PortfolioCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PortfolioCode xgetPortfolioCode();
                    
                    /**
                     * True if has "PortfolioCode" element
                     */
                    boolean isSetPortfolioCode();
                    
                    /**
                     * Sets the "PortfolioCode" element
                     */
                    void setPortfolioCode(java.lang.String portfolioCode);
                    
                    /**
                     * Sets (as xml) the "PortfolioCode" element
                     */
                    void xsetPortfolioCode(tr.com.mkk.ksp.common.message.v0005.PortfolioCode portfolioCode);
                    
                    /**
                     * Unsets the "PortfolioCode" element
                     */
                    void unsetPortfolioCode();
                    
                    /**
                     * Gets the "InvestmentFundCHMbrCode" element
                     */
                    java.lang.String getInvestmentFundCHMbrCode();
                    
                    /**
                     * Gets (as xml) the "InvestmentFundCHMbrCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode();
                    
                    /**
                     * True if has "InvestmentFundCHMbrCode" element
                     */
                    boolean isSetInvestmentFundCHMbrCode();
                    
                    /**
                     * Sets the "InvestmentFundCHMbrCode" element
                     */
                    void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode);
                    
                    /**
                     * Sets (as xml) the "InvestmentFundCHMbrCode" element
                     */
                    void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode);
                    
                    /**
                     * Unsets the "InvestmentFundCHMbrCode" element
                     */
                    void unsetInvestmentFundCHMbrCode();
                    
                    /**
                     * Gets the "TrustCompanyCHMbrCode" element
                     */
                    java.lang.String getTrustCompanyCHMbrCode();
                    
                    /**
                     * Gets (as xml) the "TrustCompanyCHMbrCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetTrustCompanyCHMbrCode();
                    
                    /**
                     * True if has "TrustCompanyCHMbrCode" element
                     */
                    boolean isSetTrustCompanyCHMbrCode();
                    
                    /**
                     * Sets the "TrustCompanyCHMbrCode" element
                     */
                    void setTrustCompanyCHMbrCode(java.lang.String trustCompanyCHMbrCode);
                    
                    /**
                     * Sets (as xml) the "TrustCompanyCHMbrCode" element
                     */
                    void xsetTrustCompanyCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode trustCompanyCHMbrCode);
                    
                    /**
                     * Unsets the "TrustCompanyCHMbrCode" element
                     */
                    void unsetTrustCompanyCHMbrCode();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.UpdateAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML DeleteAccount(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DeleteAccount extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DeleteAccount.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("deleteaccountab68elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account.DeleteAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account newInstance() {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Account) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML InvestorInVisible(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public interface InvestorInVisible extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvestorInVisible.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("investorinvisible0cceelemtype");
                
                /**
                 * Gets array of all "InvsCancel" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[] getInvsCancelArray();
                
                /**
                 * Gets ith "InvsCancel" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel getInvsCancelArray(int i);
                
                /**
                 * Returns number of "InvsCancel" element
                 */
                int sizeOfInvsCancelArray();
                
                /**
                 * Sets array of all "InvsCancel" element
                 */
                void setInvsCancelArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel[] invsCancelArray);
                
                /**
                 * Sets ith "InvsCancel" element
                 */
                void setInvsCancelArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel invsCancel);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsCancel" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel insertNewInvsCancel(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsCancel" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel addNewInvsCancel();
                
                /**
                 * Removes the ith "InvsCancel" element
                 */
                void removeInvsCancel(int i);
                
                /**
                 * Gets array of all "InvsConfirm" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[] getInvsConfirmArray();
                
                /**
                 * Gets ith "InvsConfirm" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm getInvsConfirmArray(int i);
                
                /**
                 * Returns number of "InvsConfirm" element
                 */
                int sizeOfInvsConfirmArray();
                
                /**
                 * Sets array of all "InvsConfirm" element
                 */
                void setInvsConfirmArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm[] invsConfirmArray);
                
                /**
                 * Sets ith "InvsConfirm" element
                 */
                void setInvsConfirmArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm invsConfirm);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsConfirm" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm insertNewInvsConfirm(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsConfirm" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm addNewInvsConfirm();
                
                /**
                 * Removes the ith "InvsConfirm" element
                 */
                void removeInvsConfirm(int i);
                
                /**
                 * An XML InvsCancel(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface InvsCancel extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvsCancel.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invscanceldd56elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets array of all "InvsISINBody" elements
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[] getInvsISINBodyArray();
                    
                    /**
                     * Gets ith "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody getInvsISINBodyArray(int i);
                    
                    /**
                     * Returns number of "InvsISINBody" element
                     */
                    int sizeOfInvsISINBodyArray();
                    
                    /**
                     * Sets array of all "InvsISINBody" element
                     */
                    void setInvsISINBodyArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody[] invsISINBodyArray);
                    
                    /**
                     * Sets ith "InvsISINBody" element
                     */
                    void setInvsISINBodyArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody invsISINBody);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody insertNewInvsISINBody(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody addNewInvsISINBody();
                    
                    /**
                     * Removes the ith "InvsISINBody" element
                     */
                    void removeInvsISINBody(int i);
                    
                    /**
                     * An XML InvsISINBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface InvsISINBody extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvsISINBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invsisinbodyd985elemtype");
                      
                      /**
                       * Gets the "InvsAccNo" element
                       */
                      java.lang.String getInvsAccNo();
                      
                      /**
                       * Gets (as xml) the "InvsAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                      
                      /**
                       * Sets the "InvsAccNo" element
                       */
                      void setInvsAccNo(java.lang.String invsAccNo);
                      
                      /**
                       * Sets (as xml) the "InvsAccNo" element
                       */
                      void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                      
                      /**
                       * Gets the "ISINCode" element
                       */
                      java.lang.String getISINCode();
                      
                      /**
                       * Gets (as xml) the "ISINCode" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetISINCode();
                      
                      /**
                       * Sets the "ISINCode" element
                       */
                      void setISINCode(java.lang.String isinCode);
                      
                      /**
                       * Sets (as xml) the "ISINCode" element
                       */
                      void xsetISINCode(tr.com.mkk.ksp.common.message.v0005.AccountNumber isinCode);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody newInstance() {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel.InvsISINBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML InvsConfirm(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface InvsConfirm extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvsConfirm.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invsconfirm7604elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets array of all "InvsISINBody" elements
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[] getInvsISINBodyArray();
                    
                    /**
                     * Gets ith "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody getInvsISINBodyArray(int i);
                    
                    /**
                     * Returns number of "InvsISINBody" element
                     */
                    int sizeOfInvsISINBodyArray();
                    
                    /**
                     * Sets array of all "InvsISINBody" element
                     */
                    void setInvsISINBodyArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody[] invsISINBodyArray);
                    
                    /**
                     * Sets ith "InvsISINBody" element
                     */
                    void setInvsISINBodyArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody invsISINBody);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody insertNewInvsISINBody(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "InvsISINBody" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody addNewInvsISINBody();
                    
                    /**
                     * Removes the ith "InvsISINBody" element
                     */
                    void removeInvsISINBody(int i);
                    
                    /**
                     * An XML InvsISINBody(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface InvsISINBody extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvsISINBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invsisinbodyffb5elemtype");
                      
                      /**
                       * Gets the "InvsAccNo" element
                       */
                      java.lang.String getInvsAccNo();
                      
                      /**
                       * Gets (as xml) the "InvsAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                      
                      /**
                       * Sets the "InvsAccNo" element
                       */
                      void setInvsAccNo(java.lang.String invsAccNo);
                      
                      /**
                       * Sets (as xml) the "InvsAccNo" element
                       */
                      void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                      
                      /**
                       * Gets the "ISINCode" element
                       */
                      java.lang.String getISINCode();
                      
                      /**
                       * Gets (as xml) the "ISINCode" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetISINCode();
                      
                      /**
                       * Sets the "ISINCode" element
                       */
                      void setISINCode(java.lang.String isinCode);
                      
                      /**
                       * Sets (as xml) the "ISINCode" element
                       */
                      void xsetISINCode(tr.com.mkk.ksp.common.message.v0005.AccountNumber isinCode);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody newInstance() {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm.InvsISINBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible.InvsConfirm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible newInstance() {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.InvestorInVisible) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML Matching(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public interface Matching extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Matching.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("matching6336elemtype");
                
                /**
                 * Gets the "MatchingEntry" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry getMatchingEntry();
                
                /**
                 * True if has "MatchingEntry" element
                 */
                boolean isSetMatchingEntry();
                
                /**
                 * Sets the "MatchingEntry" element
                 */
                void setMatchingEntry(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry matchingEntry);
                
                /**
                 * Appends and returns a new empty "MatchingEntry" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry addNewMatchingEntry();
                
                /**
                 * Unsets the "MatchingEntry" element
                 */
                void unsetMatchingEntry();
                
                /**
                 * Gets array of all "ProcessMatching" elements
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[] getProcessMatchingArray();
                
                /**
                 * Gets ith "ProcessMatching" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching getProcessMatchingArray(int i);
                
                /**
                 * Returns number of "ProcessMatching" element
                 */
                int sizeOfProcessMatchingArray();
                
                /**
                 * Sets array of all "ProcessMatching" element
                 */
                void setProcessMatchingArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching[] processMatchingArray);
                
                /**
                 * Sets ith "ProcessMatching" element
                 */
                void setProcessMatchingArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching processMatching);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessMatching" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching insertNewProcessMatching(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessMatching" element
                 */
                tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching addNewProcessMatching();
                
                /**
                 * Removes the ith "ProcessMatching" element
                 */
                void removeProcessMatching(int i);
                
                /**
                 * An XML MatchingEntry(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MatchingEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MatchingEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("matchingentry35f7elemtype");
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * Gets array of all "AccountParticipants" elements
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[] getAccountParticipantsArray();
                    
                    /**
                     * Gets ith "AccountParticipants" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants getAccountParticipantsArray(int i);
                    
                    /**
                     * Returns number of "AccountParticipants" element
                     */
                    int sizeOfAccountParticipantsArray();
                    
                    /**
                     * Sets array of all "AccountParticipants" element
                     */
                    void setAccountParticipantsArray(tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants[] accountParticipantsArray);
                    
                    /**
                     * Sets ith "AccountParticipants" element
                     */
                    void setAccountParticipantsArray(int i, tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants accountParticipants);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "AccountParticipants" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants insertNewAccountParticipants(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "AccountParticipants" element
                     */
                    tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants addNewAccountParticipants();
                    
                    /**
                     * Removes the ith "AccountParticipants" element
                     */
                    void removeAccountParticipants(int i);
                    
                    /**
                     * An XML AccountParticipants(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface AccountParticipants extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountParticipants.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountparticipantsa8b0elemtype");
                      
                      /**
                       * Gets the "CRIRegNo" element
                       */
                      java.lang.String getCRIRegNo();
                      
                      /**
                       * Gets (as xml) the "CRIRegNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetCRIRegNo();
                      
                      /**
                       * True if has "CRIRegNo" element
                       */
                      boolean isSetCRIRegNo();
                      
                      /**
                       * Sets the "CRIRegNo" element
                       */
                      void setCRIRegNo(java.lang.String criRegNo);
                      
                      /**
                       * Sets (as xml) the "CRIRegNo" element
                       */
                      void xsetCRIRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber criRegNo);
                      
                      /**
                       * Unsets the "CRIRegNo" element
                       */
                      void unsetCRIRegNo();
                      
                      /**
                       * Gets the "DomesticForeign" element
                       */
                      java.lang.String getDomesticForeign();
                      
                      /**
                       * Gets (as xml) the "DomesticForeign" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DomesticForeign xgetDomesticForeign();
                      
                      /**
                       * Sets the "DomesticForeign" element
                       */
                      void setDomesticForeign(java.lang.String domesticForeign);
                      
                      /**
                       * Sets (as xml) the "DomesticForeign" element
                       */
                      void xsetDomesticForeign(tr.com.mkk.ksp.common.message.v0005.DomesticForeign domesticForeign);
                      
                      /**
                       * Gets the "ParticipantIdentityType" element
                       */
                      java.lang.String getParticipantIdentityType();
                      
                      /**
                       * Gets (as xml) the "ParticipantIdentityType" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.EntityType xgetParticipantIdentityType();
                      
                      /**
                       * Sets the "ParticipantIdentityType" element
                       */
                      void setParticipantIdentityType(java.lang.String participantIdentityType);
                      
                      /**
                       * Sets (as xml) the "ParticipantIdentityType" element
                       */
                      void xsetParticipantIdentityType(tr.com.mkk.ksp.common.message.v0005.EntityType participantIdentityType);
                      
                      /**
                       * Gets the "TaxpayerType" element
                       */
                      java.lang.String getTaxpayerType();
                      
                      /**
                       * Gets (as xml) the "TaxpayerType" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.TaxpayerType xgetTaxpayerType();
                      
                      /**
                       * Sets the "TaxpayerType" element
                       */
                      void setTaxpayerType(java.lang.String taxpayerType);
                      
                      /**
                       * Sets (as xml) the "TaxpayerType" element
                       */
                      void xsetTaxpayerType(tr.com.mkk.ksp.common.message.v0005.TaxpayerType taxpayerType);
                      
                      /**
                       * Gets the "IsPermanentRepr" element
                       */
                      java.lang.String getIsPermanentRepr();
                      
                      /**
                       * Gets (as xml) the "IsPermanentRepr" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPermanentRepr();
                      
                      /**
                       * True if has "IsPermanentRepr" element
                       */
                      boolean isSetIsPermanentRepr();
                      
                      /**
                       * Sets the "IsPermanentRepr" element
                       */
                      void setIsPermanentRepr(java.lang.String isPermanentRepr);
                      
                      /**
                       * Sets (as xml) the "IsPermanentRepr" element
                       */
                      void xsetIsPermanentRepr(tr.com.mkk.ksp.common.message.v0005.YesNo isPermanentRepr);
                      
                      /**
                       * Unsets the "IsPermanentRepr" element
                       */
                      void unsetIsPermanentRepr();
                      
                      /**
                       * Gets the "PartnershipRatio" element
                       */
                      java.math.BigDecimal getPartnershipRatio();
                      
                      /**
                       * Gets (as xml) the "PartnershipRatio" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio xgetPartnershipRatio();
                      
                      /**
                       * Sets the "PartnershipRatio" element
                       */
                      void setPartnershipRatio(java.math.BigDecimal partnershipRatio);
                      
                      /**
                       * Sets (as xml) the "PartnershipRatio" element
                       */
                      void xsetPartnershipRatio(tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio partnershipRatio);
                      
                      /**
                       * Gets the "Participant" element
                       */
                      tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity getParticipant();
                      
                      /**
                       * Sets the "Participant" element
                       */
                      void setParticipant(tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity participant);
                      
                      /**
                       * Appends and returns a new empty "Participant" element
                       */
                      tr.com.mkk.ksp.account.message.account.v0005.ParticipantIdentity addNewParticipant();
                      
                      /**
                       * Gets array of all "Address" elements
                       */
                      tr.com.mkk.ksp.common.message.v0005.AddressType[] getAddressArray();
                      
                      /**
                       * Gets ith "Address" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AddressType getAddressArray(int i);
                      
                      /**
                       * Returns number of "Address" element
                       */
                      int sizeOfAddressArray();
                      
                      /**
                       * Sets array of all "Address" element
                       */
                      void setAddressArray(tr.com.mkk.ksp.common.message.v0005.AddressType[] addressArray);
                      
                      /**
                       * Sets ith "Address" element
                       */
                      void setAddressArray(int i, tr.com.mkk.ksp.common.message.v0005.AddressType address);
                      
                      /**
                       * Inserts and returns a new empty value (as xml) as the ith "Address" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AddressType insertNewAddress(int i);
                      
                      /**
                       * Appends and returns a new empty value (as xml) as the last "Address" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress();
                      
                      /**
                       * Removes the ith "Address" element
                       */
                      void removeAddress(int i);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants newInstance() {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.MatchingEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ProcessMatching(@http://ksp.mkk.com.tr/account/message/account/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ProcessMatching extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessMatching.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processmatching4f0eelemtype");
                    
                    /**
                     * Gets the "OrderSeqNo" element
                     */
                    java.math.BigDecimal getOrderSeqNo();
                    
                    /**
                     * Gets (as xml) the "OrderSeqNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNo();
                    
                    /**
                     * Sets the "OrderSeqNo" element
                     */
                    void setOrderSeqNo(java.math.BigDecimal orderSeqNo);
                    
                    /**
                     * Sets (as xml) the "OrderSeqNo" element
                     */
                    void xsetOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo);
                    
                    /**
                     * Gets the "InstCode" element
                     */
                    java.lang.String getInstCode();
                    
                    /**
                     * Gets (as xml) the "InstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                    
                    /**
                     * Sets the "InstCode" element
                     */
                    void setInstCode(java.lang.String instCode);
                    
                    /**
                     * Sets (as xml) the "InstCode" element
                     */
                    void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching newInstance() {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching.ProcessMatching) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching newInstance() {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.Matching) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML UpdateAddress(@http://ksp.mkk.com.tr/account/message/account/v0_005).
             *
             * This is a complex type.
             */
            public interface UpdateAddress extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateAddress.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("updateaddressd578elemtype");
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Gets the "InvsAccNo" element
                 */
                java.lang.String getInvsAccNo();
                
                /**
                 * Gets (as xml) the "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                
                /**
                 * Sets the "InvsAccNo" element
                 */
                void setInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) the "InvsAccNo" element
                 */
                void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Gets the "CRIRegNo" element
                 */
                java.lang.String getCRIRegNo();
                
                /**
                 * Gets (as xml) the "CRIRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetCRIRegNo();
                
                /**
                 * Sets the "CRIRegNo" element
                 */
                void setCRIRegNo(java.lang.String criRegNo);
                
                /**
                 * Sets (as xml) the "CRIRegNo" element
                 */
                void xsetCRIRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber criRegNo);
                
                /**
                 * Gets array of all "Address" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType[] getAddressArray();
                
                /**
                 * Gets ith "Address" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType getAddressArray(int i);
                
                /**
                 * Returns number of "Address" element
                 */
                int sizeOfAddressArray();
                
                /**
                 * Sets array of all "Address" element
                 */
                void setAddressArray(tr.com.mkk.ksp.common.message.v0005.AddressType[] addressArray);
                
                /**
                 * Sets ith "Address" element
                 */
                void setAddressArray(int i, tr.com.mkk.ksp.common.message.v0005.AddressType address);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "Address" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType insertNewAddress(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "Address" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress();
                
                /**
                 * Removes the ith "Address" element
                 */
                void removeAddress(int i);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress newInstance() {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody.UpdateAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody newInstance() {
                  return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage.AccountBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage newInstance() {
              return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument.AccountMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument newInstance() {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.account.v0005.AccountMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
