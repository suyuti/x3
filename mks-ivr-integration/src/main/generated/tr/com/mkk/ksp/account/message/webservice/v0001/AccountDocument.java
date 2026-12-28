/*
 * An XML document type.
 * Localname: Account
 * Namespace: http://ksp.mkk.com.tr/account/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.account.message.webservice.v0001;


/**
 * A document containing one Account(@http://ksp.mkk.com.tr/account/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface AccountDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("account8319doctype");
    
    /**
     * Gets the "Account" element
     */
    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account getAccount();
    
    /**
     * Sets the "Account" element
     */
    void setAccount(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account account);
    
    /**
     * Appends and returns a new empty "Account" element
     */
    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account addNewAccount();
    
    /**
     * An XML Account(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface Account extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Account.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("account3f52elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations21faelemtype");
            
            /**
             * Gets the "GetAccountIdentityInfo" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo getGetAccountIdentityInfo();
            
            /**
             * True if has "GetAccountIdentityInfo" element
             */
            boolean isSetGetAccountIdentityInfo();
            
            /**
             * Sets the "GetAccountIdentityInfo" element
             */
            void setGetAccountIdentityInfo(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo getAccountIdentityInfo);
            
            /**
             * Appends and returns a new empty "GetAccountIdentityInfo" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo addNewGetAccountIdentityInfo();
            
            /**
             * Unsets the "GetAccountIdentityInfo" element
             */
            void unsetGetAccountIdentityInfo();
            
            /**
             * Gets the "GetAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress getGetAddress();
            
            /**
             * True if has "GetAddress" element
             */
            boolean isSetGetAddress();
            
            /**
             * Sets the "GetAddress" element
             */
            void setGetAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress getAddress);
            
            /**
             * Appends and returns a new empty "GetAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress addNewGetAddress();
            
            /**
             * Unsets the "GetAddress" element
             */
            void unsetGetAddress();
            
            /**
             * Gets the "UpdateInvestorAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress getUpdateInvestorAddress();
            
            /**
             * True if has "UpdateInvestorAddress" element
             */
            boolean isSetUpdateInvestorAddress();
            
            /**
             * Sets the "UpdateInvestorAddress" element
             */
            void setUpdateInvestorAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress updateInvestorAddress);
            
            /**
             * Appends and returns a new empty "UpdateInvestorAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress addNewUpdateInvestorAddress();
            
            /**
             * Unsets the "UpdateInvestorAddress" element
             */
            void unsetUpdateInvestorAddress();
            
            /**
             * Gets the "ConfirmInvestorAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress getConfirmInvestorAddress();
            
            /**
             * True if has "ConfirmInvestorAddress" element
             */
            boolean isSetConfirmInvestorAddress();
            
            /**
             * Sets the "ConfirmInvestorAddress" element
             */
            void setConfirmInvestorAddress(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress confirmInvestorAddress);
            
            /**
             * Appends and returns a new empty "ConfirmInvestorAddress" element
             */
            tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress addNewConfirmInvestorAddress();
            
            /**
             * Unsets the "ConfirmInvestorAddress" element
             */
            void unsetConfirmInvestorAddress();
            
            /**
             * An XML GetAccountIdentityInfo(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetAccountIdentityInfo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetAccountIdentityInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getaccountidentityinfo35fbelemtype");
                
                /**
                 * Gets the "ByMemberCode" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode getByMemberCode();
                
                /**
                 * True if has "ByMemberCode" element
                 */
                boolean isSetByMemberCode();
                
                /**
                 * Sets the "ByMemberCode" element
                 */
                void setByMemberCode(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode byMemberCode);
                
                /**
                 * Appends and returns a new empty "ByMemberCode" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode addNewByMemberCode();
                
                /**
                 * Unsets the "ByMemberCode" element
                 */
                void unsetByMemberCode();
                
                /**
                 * Gets the "ByRegistryNo" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo getByRegistryNo();
                
                /**
                 * True if has "ByRegistryNo" element
                 */
                boolean isSetByRegistryNo();
                
                /**
                 * Sets the "ByRegistryNo" element
                 */
                void setByRegistryNo(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo byRegistryNo);
                
                /**
                 * Appends and returns a new empty "ByRegistryNo" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo addNewByRegistryNo();
                
                /**
                 * Unsets the "ByRegistryNo" element
                 */
                void unsetByRegistryNo();
                
                /**
                 * Gets the "ByMernis" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis getByMernis();
                
                /**
                 * True if has "ByMernis" element
                 */
                boolean isSetByMernis();
                
                /**
                 * Sets the "ByMernis" element
                 */
                void setByMernis(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis byMernis);
                
                /**
                 * Appends and returns a new empty "ByMernis" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis addNewByMernis();
                
                /**
                 * Unsets the "ByMernis" element
                 */
                void unsetByMernis();
                
                /**
                 * An XML ByMemberCode(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface ByMemberCode extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ByMemberCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("bymembercode1b95elemtype");
                    
                    /**
                     * Gets the "MemberCode" element
                     */
                    java.lang.String getMemberCode();
                    
                    /**
                     * Gets (as xml) the "MemberCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode();
                    
                    /**
                     * Sets the "MemberCode" element
                     */
                    void setMemberCode(java.lang.String memberCode);
                    
                    /**
                     * Sets (as xml) the "MemberCode" element
                     */
                    void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode);
                    
                    /**
                     * Gets the "AccountNo" element
                     */
                    java.lang.String getAccountNo();
                    
                    /**
                     * Gets (as xml) the "AccountNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                    
                    /**
                     * Sets the "AccountNo" element
                     */
                    void setAccountNo(java.lang.String accountNo);
                    
                    /**
                     * Sets (as xml) the "AccountNo" element
                     */
                    void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMemberCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ByRegistryNo(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface ByRegistryNo extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ByRegistryNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("byregistrynod70celemtype");
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    java.lang.String getRegistryNo();
                    
                    /**
                     * Gets (as xml) the "RegistryNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo();
                    
                    /**
                     * Sets the "RegistryNo" element
                     */
                    void setRegistryNo(java.lang.String registryNo);
                    
                    /**
                     * Sets (as xml) the "RegistryNo" element
                     */
                    void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ByMernis(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface ByMernis extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ByMernis.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("bymernis5dacelemtype");
                    
                    /**
                     * Gets the "Mernis" element
                     */
                    java.lang.String getMernis();
                    
                    /**
                     * Gets (as xml) the "Mernis" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetMernis();
                    
                    /**
                     * Sets the "Mernis" element
                     */
                    void setMernis(java.lang.String mernis);
                    
                    /**
                     * Sets (as xml) the "Mernis" element
                     */
                    void xsetMernis(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber mernis);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo.ByMernis) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo newInstance() {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAccountIdentityInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetAddress extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetAddress.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getaddress70c0elemtype");
                
                /**
                 * Gets the "By" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By getBy();
                
                /**
                 * Sets the "By" element
                 */
                void setBy(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By by);
                
                /**
                 * Appends and returns a new empty "By" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By addNewBy();
                
                /**
                 * Gets the "IsContactAddress" element
                 */
                java.lang.String getIsContactAddress();
                
                /**
                 * Gets (as xml) the "IsContactAddress" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsContactAddress();
                
                /**
                 * True if has "IsContactAddress" element
                 */
                boolean isSetIsContactAddress();
                
                /**
                 * Sets the "IsContactAddress" element
                 */
                void setIsContactAddress(java.lang.String isContactAddress);
                
                /**
                 * Sets (as xml) the "IsContactAddress" element
                 */
                void xsetIsContactAddress(tr.com.mkk.ksp.common.message.v0005.YesNo isContactAddress);
                
                /**
                 * Unsets the "IsContactAddress" element
                 */
                void unsetIsContactAddress();
                
                /**
                 * An XML By(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface By extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(By.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("bybd93elemtype");
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    java.lang.String getRegistryNo();
                    
                    /**
                     * Gets (as xml) the "RegistryNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo();
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    boolean isSetRegistryNo();
                    
                    /**
                     * Sets the "RegistryNo" element
                     */
                    void setRegistryNo(java.lang.String registryNo);
                    
                    /**
                     * Sets (as xml) the "RegistryNo" element
                     */
                    void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo);
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    void unsetRegistryNo();
                    
                    /**
                     * Gets the "InvIdentityNumber" element
                     */
                    java.lang.String getInvIdentityNumber();
                    
                    /**
                     * Gets (as xml) the "InvIdentityNumber" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetInvIdentityNumber();
                    
                    /**
                     * True if has "InvIdentityNumber" element
                     */
                    boolean isSetInvIdentityNumber();
                    
                    /**
                     * Sets the "InvIdentityNumber" element
                     */
                    void setInvIdentityNumber(java.lang.String invIdentityNumber);
                    
                    /**
                     * Sets (as xml) the "InvIdentityNumber" element
                     */
                    void xsetInvIdentityNumber(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber invIdentityNumber);
                    
                    /**
                     * Unsets the "InvIdentityNumber" element
                     */
                    void unsetInvIdentityNumber();
                    
                    /**
                     * Gets the "MemberCode" element
                     */
                    java.lang.String getMemberCode();
                    
                    /**
                     * Gets (as xml) the "MemberCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMemberCode();
                    
                    /**
                     * True if has "MemberCode" element
                     */
                    boolean isSetMemberCode();
                    
                    /**
                     * Sets the "MemberCode" element
                     */
                    void setMemberCode(java.lang.String memberCode);
                    
                    /**
                     * Sets (as xml) the "MemberCode" element
                     */
                    void xsetMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode memberCode);
                    
                    /**
                     * Unsets the "MemberCode" element
                     */
                    void unsetMemberCode();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress.By) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress newInstance() {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.GetAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML UpdateInvestorAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface UpdateInvestorAddress extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateInvestorAddress.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("updateinvestoraddress785belemtype");
                
                /**
                 * Gets the "UpdateInvestorAddressRequest" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest getUpdateInvestorAddressRequest();
                
                /**
                 * Sets the "UpdateInvestorAddressRequest" element
                 */
                void setUpdateInvestorAddressRequest(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest updateInvestorAddressRequest);
                
                /**
                 * Appends and returns a new empty "UpdateInvestorAddressRequest" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest addNewUpdateInvestorAddressRequest();
                
                /**
                 * An XML UpdateInvestorAddressRequest(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface UpdateInvestorAddressRequest extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateInvestorAddressRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("updateinvestoraddressrequestffc3elemtype");
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    java.lang.String getRegistryNo();
                    
                    /**
                     * Gets (as xml) the "RegistryNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo();
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    boolean isSetRegistryNo();
                    
                    /**
                     * Sets the "RegistryNo" element
                     */
                    void setRegistryNo(java.lang.String registryNo);
                    
                    /**
                     * Sets (as xml) the "RegistryNo" element
                     */
                    void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo);
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    void unsetRegistryNo();
                    
                    /**
                     * Gets the "InvIdentityNumber" element
                     */
                    java.lang.String getInvIdentityNumber();
                    
                    /**
                     * Gets (as xml) the "InvIdentityNumber" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetInvIdentityNumber();
                    
                    /**
                     * True if has "InvIdentityNumber" element
                     */
                    boolean isSetInvIdentityNumber();
                    
                    /**
                     * Sets the "InvIdentityNumber" element
                     */
                    void setInvIdentityNumber(java.lang.String invIdentityNumber);
                    
                    /**
                     * Sets (as xml) the "InvIdentityNumber" element
                     */
                    void xsetInvIdentityNumber(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber invIdentityNumber);
                    
                    /**
                     * Unsets the "InvIdentityNumber" element
                     */
                    void unsetInvIdentityNumber();
                    
                    /**
                     * Gets the "Email" element
                     */
                    java.lang.String getEmail();
                    
                    /**
                     * Gets (as xml) the "Email" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EMailType xgetEmail();
                    
                    /**
                     * True if has "Email" element
                     */
                    boolean isSetEmail();
                    
                    /**
                     * Sets the "Email" element
                     */
                    void setEmail(java.lang.String email);
                    
                    /**
                     * Sets (as xml) the "Email" element
                     */
                    void xsetEmail(tr.com.mkk.ksp.common.message.v0005.EMailType email);
                    
                    /**
                     * Unsets the "Email" element
                     */
                    void unsetEmail();
                    
                    /**
                     * Gets the "MobileNumber" element
                     */
                    java.lang.String getMobileNumber();
                    
                    /**
                     * Gets (as xml) the "MobileNumber" element
                     */
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber xgetMobileNumber();
                    
                    /**
                     * True if has "MobileNumber" element
                     */
                    boolean isSetMobileNumber();
                    
                    /**
                     * Sets the "MobileNumber" element
                     */
                    void setMobileNumber(java.lang.String mobileNumber);
                    
                    /**
                     * Sets (as xml) the "MobileNumber" element
                     */
                    void xsetMobileNumber(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber mobileNumber);
                    
                    /**
                     * Unsets the "MobileNumber" element
                     */
                    void unsetMobileNumber();
                    
                    /**
                     * An XML MobileNumber(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument$Account$Operations$UpdateInvestorAddress$UpdateInvestorAddressRequest$MobileNumber.
                     */
                    public interface MobileNumber extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MobileNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("mobilenumber310aelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber newInstance() {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest.MobileNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress.UpdateInvestorAddressRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress newInstance() {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.UpdateInvestorAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmInvestorAddress(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface ConfirmInvestorAddress extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmInvestorAddress.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("confirminvestoraddress2ce2elemtype");
                
                /**
                 * Gets the "ConfirmInvestorAddressRequest" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest getConfirmInvestorAddressRequest();
                
                /**
                 * Sets the "ConfirmInvestorAddressRequest" element
                 */
                void setConfirmInvestorAddressRequest(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest confirmInvestorAddressRequest);
                
                /**
                 * Appends and returns a new empty "ConfirmInvestorAddressRequest" element
                 */
                tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest addNewConfirmInvestorAddressRequest();
                
                /**
                 * An XML ConfirmInvestorAddressRequest(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface ConfirmInvestorAddressRequest extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmInvestorAddressRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("confirminvestoraddressrequest6b01elemtype");
                    
                    /**
                     * Gets the "RegistryNo" element
                     */
                    java.lang.String getRegistryNo();
                    
                    /**
                     * Gets (as xml) the "RegistryNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRegistryNo();
                    
                    /**
                     * True if has "RegistryNo" element
                     */
                    boolean isSetRegistryNo();
                    
                    /**
                     * Sets the "RegistryNo" element
                     */
                    void setRegistryNo(java.lang.String registryNo);
                    
                    /**
                     * Sets (as xml) the "RegistryNo" element
                     */
                    void xsetRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber registryNo);
                    
                    /**
                     * Unsets the "RegistryNo" element
                     */
                    void unsetRegistryNo();
                    
                    /**
                     * Gets the "InvIdentityNumber" element
                     */
                    java.lang.String getInvIdentityNumber();
                    
                    /**
                     * Gets (as xml) the "InvIdentityNumber" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetInvIdentityNumber();
                    
                    /**
                     * True if has "InvIdentityNumber" element
                     */
                    boolean isSetInvIdentityNumber();
                    
                    /**
                     * Sets the "InvIdentityNumber" element
                     */
                    void setInvIdentityNumber(java.lang.String invIdentityNumber);
                    
                    /**
                     * Sets (as xml) the "InvIdentityNumber" element
                     */
                    void xsetInvIdentityNumber(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber invIdentityNumber);
                    
                    /**
                     * Unsets the "InvIdentityNumber" element
                     */
                    void unsetInvIdentityNumber();
                    
                    /**
                     * Gets the "ConfirmationCode" element
                     */
                    java.lang.String getConfirmationCode();
                    
                    /**
                     * Gets (as xml) the "ConfirmationCode" element
                     */
                    tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode xgetConfirmationCode();
                    
                    /**
                     * True if has "ConfirmationCode" element
                     */
                    boolean isSetConfirmationCode();
                    
                    /**
                     * Sets the "ConfirmationCode" element
                     */
                    void setConfirmationCode(java.lang.String confirmationCode);
                    
                    /**
                     * Sets (as xml) the "ConfirmationCode" element
                     */
                    void xsetConfirmationCode(tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode confirmationCode);
                    
                    /**
                     * Unsets the "ConfirmationCode" element
                     */
                    void unsetConfirmationCode();
                    
                    /**
                     * An XML ConfirmationCode(@http://ksp.mkk.com.tr/account/message/webservice/v0_001).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument$Account$Operations$ConfirmInvestorAddress$ConfirmInvestorAddressRequest$ConfirmationCode.
                     */
                    public interface ConfirmationCode extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmationCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("confirmationcode4fffelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode newInstance() {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest.ConfirmationCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest newInstance() {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress.ConfirmInvestorAddressRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress newInstance() {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations.ConfirmInvestorAddress) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations newInstance() {
                  return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account newInstance() {
              return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument.Account) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument newInstance() {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.account.message.webservice.v0001.AccountDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
