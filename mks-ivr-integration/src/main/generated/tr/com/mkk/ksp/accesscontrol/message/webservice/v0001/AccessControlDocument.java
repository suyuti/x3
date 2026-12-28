/*
 * An XML document type.
 * Localname: AccessControl
 * Namespace: http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.accesscontrol.message.webservice.v0001;


/**
 * A document containing one AccessControl(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface AccessControlDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccessControlDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("accesscontrol6591doctype");
    
    /**
     * Gets the "AccessControl" element
     */
    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl getAccessControl();
    
    /**
     * Sets the "AccessControl" element
     */
    void setAccessControl(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl accessControl);
    
    /**
     * Appends and returns a new empty "AccessControl" element
     */
    tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl addNewAccessControl();
    
    /**
     * An XML AccessControl(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface AccessControl extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccessControl.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("accesscontrol8676elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations0f1eelemtype");
            
            /**
             * Gets the "AuthInvByAccountNo" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo getAuthInvByAccountNo();
            
            /**
             * True if has "AuthInvByAccountNo" element
             */
            boolean isSetAuthInvByAccountNo();
            
            /**
             * Sets the "AuthInvByAccountNo" element
             */
            void setAuthInvByAccountNo(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo authInvByAccountNo);
            
            /**
             * Appends and returns a new empty "AuthInvByAccountNo" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo addNewAuthInvByAccountNo();
            
            /**
             * Unsets the "AuthInvByAccountNo" element
             */
            void unsetAuthInvByAccountNo();
            
            /**
             * Gets the "AuthInvByRegistryNo" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo getAuthInvByRegistryNo();
            
            /**
             * True if has "AuthInvByRegistryNo" element
             */
            boolean isSetAuthInvByRegistryNo();
            
            /**
             * Sets the "AuthInvByRegistryNo" element
             */
            void setAuthInvByRegistryNo(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo authInvByRegistryNo);
            
            /**
             * Appends and returns a new empty "AuthInvByRegistryNo" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo addNewAuthInvByRegistryNo();
            
            /**
             * Unsets the "AuthInvByRegistryNo" element
             */
            void unsetAuthInvByRegistryNo();
            
            /**
             * Gets the "CreateInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd getCreateInvRegNoPasswd();
            
            /**
             * True if has "CreateInvRegNoPasswd" element
             */
            boolean isSetCreateInvRegNoPasswd();
            
            /**
             * Sets the "CreateInvRegNoPasswd" element
             */
            void setCreateInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd createInvRegNoPasswd);
            
            /**
             * Appends and returns a new empty "CreateInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd addNewCreateInvRegNoPasswd();
            
            /**
             * Unsets the "CreateInvRegNoPasswd" element
             */
            void unsetCreateInvRegNoPasswd();
            
            /**
             * Gets the "ChangeInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd getChangeInvRegNoPasswd();
            
            /**
             * True if has "ChangeInvRegNoPasswd" element
             */
            boolean isSetChangeInvRegNoPasswd();
            
            /**
             * Sets the "ChangeInvRegNoPasswd" element
             */
            void setChangeInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd changeInvRegNoPasswd);
            
            /**
             * Appends and returns a new empty "ChangeInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd addNewChangeInvRegNoPasswd();
            
            /**
             * Unsets the "ChangeInvRegNoPasswd" element
             */
            void unsetChangeInvRegNoPasswd();
            
            /**
             * Gets the "ForgetInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd getForgetInvRegNoPasswd();
            
            /**
             * True if has "ForgetInvRegNoPasswd" element
             */
            boolean isSetForgetInvRegNoPasswd();
            
            /**
             * Sets the "ForgetInvRegNoPasswd" element
             */
            void setForgetInvRegNoPasswd(tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd forgetInvRegNoPasswd);
            
            /**
             * Appends and returns a new empty "ForgetInvRegNoPasswd" element
             */
            tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd addNewForgetInvRegNoPasswd();
            
            /**
             * Unsets the "ForgetInvRegNoPasswd" element
             */
            void unsetForgetInvRegNoPasswd();
            
            /**
             * An XML AuthInvByAccountNo(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface AuthInvByAccountNo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AuthInvByAccountNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("authinvbyaccountno68d4elemtype");
                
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
                 * Gets the "MemberAccountNo" element
                 */
                java.lang.String getMemberAccountNo();
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                void setMemberAccountNo(java.lang.String memberAccountNo);
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                
                /**
                 * Gets the "AccountPassword" element
                 */
                java.lang.String getAccountPassword();
                
                /**
                 * Gets (as xml) the "AccountPassword" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountPassword xgetAccountPassword();
                
                /**
                 * Sets the "AccountPassword" element
                 */
                void setAccountPassword(java.lang.String accountPassword);
                
                /**
                 * Sets (as xml) the "AccountPassword" element
                 */
                void xsetAccountPassword(tr.com.mkk.ksp.common.message.v0005.AccountPassword accountPassword);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo newInstance() {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByAccountNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML AuthInvByRegistryNo(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface AuthInvByRegistryNo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AuthInvByRegistryNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("authinvbyregistryno6a34elemtype");
                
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
                 * Gets the "RegNoPasswd" element
                 */
                java.lang.String getRegNoPasswd();
                
                /**
                 * Gets (as xml) the "RegNoPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetRegNoPasswd();
                
                /**
                 * Sets the "RegNoPasswd" element
                 */
                void setRegNoPasswd(java.lang.String regNoPasswd);
                
                /**
                 * Sets (as xml) the "RegNoPasswd" element
                 */
                void xsetRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword regNoPasswd);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo newInstance() {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.AuthInvByRegistryNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreateInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface CreateInvRegNoPasswd extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreateInvRegNoPasswd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("createinvregnopasswd7e44elemtype");
                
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
                 * Gets the "NewRegNoPasswd" element
                 */
                java.lang.String getNewRegNoPasswd();
                
                /**
                 * Gets (as xml) the "NewRegNoPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoPasswd();
                
                /**
                 * Sets the "NewRegNoPasswd" element
                 */
                void setNewRegNoPasswd(java.lang.String newRegNoPasswd);
                
                /**
                 * Sets (as xml) the "NewRegNoPasswd" element
                 */
                void xsetNewRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoPasswd);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd newInstance() {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.CreateInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ChangeInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface ChangeInvRegNoPasswd extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChangeInvRegNoPasswd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("changeinvregnopasswd2e10elemtype");
                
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
                 * Gets the "CurrentRegNoPasswd" element
                 */
                java.lang.String getCurrentRegNoPasswd();
                
                /**
                 * Gets (as xml) the "CurrentRegNoPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetCurrentRegNoPasswd();
                
                /**
                 * Sets the "CurrentRegNoPasswd" element
                 */
                void setCurrentRegNoPasswd(java.lang.String currentRegNoPasswd);
                
                /**
                 * Sets (as xml) the "CurrentRegNoPasswd" element
                 */
                void xsetCurrentRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword currentRegNoPasswd);
                
                /**
                 * Gets the "NewRegNoPasswd" element
                 */
                java.lang.String getNewRegNoPasswd();
                
                /**
                 * Gets (as xml) the "NewRegNoPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoPasswd();
                
                /**
                 * Sets the "NewRegNoPasswd" element
                 */
                void setNewRegNoPasswd(java.lang.String newRegNoPasswd);
                
                /**
                 * Sets (as xml) the "NewRegNoPasswd" element
                 */
                void xsetNewRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoPasswd);
                
                /**
                 * Gets the "NewRegNoConfirmationPasswd" element
                 */
                java.lang.String getNewRegNoConfirmationPasswd();
                
                /**
                 * Gets (as xml) the "NewRegNoConfirmationPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetNewRegNoConfirmationPasswd();
                
                /**
                 * Sets the "NewRegNoConfirmationPasswd" element
                 */
                void setNewRegNoConfirmationPasswd(java.lang.String newRegNoConfirmationPasswd);
                
                /**
                 * Sets (as xml) the "NewRegNoConfirmationPasswd" element
                 */
                void xsetNewRegNoConfirmationPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword newRegNoConfirmationPasswd);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd newInstance() {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ChangeInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ForgetInvRegNoPasswd(@http://ksp.mkk.com.tr/accesscontrol/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface ForgetInvRegNoPasswd extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ForgetInvRegNoPasswd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("forgetinvregnopasswd0a73elemtype");
                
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
                 * Gets the "ForgetRegNoPasswd" element
                 */
                java.lang.String getForgetRegNoPasswd();
                
                /**
                 * Gets (as xml) the "ForgetRegNoPasswd" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword xgetForgetRegNoPasswd();
                
                /**
                 * Sets the "ForgetRegNoPasswd" element
                 */
                void setForgetRegNoPasswd(java.lang.String forgetRegNoPasswd);
                
                /**
                 * Sets (as xml) the "ForgetRegNoPasswd" element
                 */
                void xsetForgetRegNoPasswd(tr.com.mkk.ksp.common.message.v0005.RegistryNoPassword forgetRegNoPasswd);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd newInstance() {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations.ForgetInvRegNoPasswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations newInstance() {
                  return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl newInstance() {
              return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument.AccessControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument newInstance() {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.accesscontrol.message.webservice.v0001.AccessControlDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
