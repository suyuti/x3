/*
 * An XML document type.
 * Localname: Instruction
 * Namespace: http://ksp.mkk.com.tr/instruction/message/webservice/v0_001
 * Java type: tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.instruction.message.webservice.v0001;


/**
 * A document containing one Instruction(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001) element.
 *
 * This is a complex type.
 */
public interface InstructionDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InstructionDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("instructionb91bdoctype");
    
    /**
     * Gets the "Instruction" element
     */
    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction getInstruction();
    
    /**
     * Sets the "Instruction" element
     */
    void setInstruction(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction instruction);
    
    /**
     * Appends and returns a new empty "Instruction" element
     */
    tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction addNewInstruction();
    
    /**
     * An XML Instruction(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
     *
     * This is a complex type.
     */
    public interface Instruction extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Instruction.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("instructiondd75elemtype");
        
        /**
         * Gets the "Operations" element
         */
        tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations getOperations();
        
        /**
         * Sets the "Operations" element
         */
        void setOperations(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations operations);
        
        /**
         * Appends and returns a new empty "Operations" element
         */
        tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations addNewOperations();
        
        /**
         * An XML Operations(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
         *
         * This is a complex type.
         */
        public interface Operations extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Operations.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("operations041delemtype");
            
            /**
             * Gets the "GetInvBalances" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances getGetInvBalances();
            
            /**
             * True if has "GetInvBalances" element
             */
            boolean isSetGetInvBalances();
            
            /**
             * Sets the "GetInvBalances" element
             */
            void setGetInvBalances(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances getInvBalances);
            
            /**
             * Appends and returns a new empty "GetInvBalances" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances addNewGetInvBalances();
            
            /**
             * Unsets the "GetInvBalances" element
             */
            void unsetGetInvBalances();
            
            /**
             * Gets the "GetIVRInvBalances" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances getGetIVRInvBalances();
            
            /**
             * True if has "GetIVRInvBalances" element
             */
            boolean isSetGetIVRInvBalances();
            
            /**
             * Sets the "GetIVRInvBalances" element
             */
            void setGetIVRInvBalances(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances getIVRInvBalances);
            
            /**
             * Appends and returns a new empty "GetIVRInvBalances" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances addNewGetIVRInvBalances();
            
            /**
             * Unsets the "GetIVRInvBalances" element
             */
            void unsetGetIVRInvBalances();
            
            /**
             * Gets the "GetInvExtre" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre getGetInvExtre();
            
            /**
             * True if has "GetInvExtre" element
             */
            boolean isSetGetInvExtre();
            
            /**
             * Sets the "GetInvExtre" element
             */
            void setGetInvExtre(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre getInvExtre);
            
            /**
             * Appends and returns a new empty "GetInvExtre" element
             */
            tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre addNewGetInvExtre();
            
            /**
             * Unsets the "GetInvExtre" element
             */
            void unsetGetInvExtre();
            
            /**
             * An XML GetInvBalances(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetInvBalances extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetInvBalances.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getinvbalances6f2felemtype");
                
                /**
                 * Gets the "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key getKey();
                
                /**
                 * Sets the "Key" element
                 */
                void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key key);
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key addNewKey();
                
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
                 * Gets the "MemberAccountNo" element
                 */
                java.lang.String getMemberAccountNo();
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                boolean isSetMemberAccountNo();
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                void setMemberAccountNo(java.lang.String memberAccountNo);
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                void unsetMemberAccountNo();
                
                /**
                 * Gets the "SubAccount" element
                 */
                java.lang.String getSubAccount();
                
                /**
                 * Gets (as xml) the "SubAccount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccount();
                
                /**
                 * True if has "SubAccount" element
                 */
                boolean isSetSubAccount();
                
                /**
                 * Sets the "SubAccount" element
                 */
                void setSubAccount(java.lang.String subAccount);
                
                /**
                 * Sets (as xml) the "SubAccount" element
                 */
                void xsetSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccount);
                
                /**
                 * Unsets the "SubAccount" element
                 */
                void unsetSubAccount();
                
                /**
                 * Gets the "SecurityType" element
                 */
                java.lang.String getSecurityType();
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType();
                
                /**
                 * True if has "SecurityType" element
                 */
                boolean isSetSecurityType();
                
                /**
                 * Sets the "SecurityType" element
                 */
                void setSecurityType(java.lang.String securityType);
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType);
                
                /**
                 * Unsets the "SecurityType" element
                 */
                void unsetSecurityType();
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * True if has "ISIN" element
                 */
                boolean isSetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Unsets the "ISIN" element
                 */
                void unsetISIN();
                
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Key extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Key.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("key3f9aelemtype");
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    java.lang.String getMemberAccountNo();
                    
                    /**
                     * Gets (as xml) the "MemberAccountNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    boolean isSetMemberAccountNo();
                    
                    /**
                     * Sets the "MemberAccountNo" element
                     */
                    void setMemberAccountNo(java.lang.String memberAccountNo);
                    
                    /**
                     * Sets (as xml) the "MemberAccountNo" element
                     */
                    void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    void unsetMemberAccountNo();
                    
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
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key newInstance() {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances newInstance() {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetIVRInvBalances(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetIVRInvBalances extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetIVRInvBalances.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getivrinvbalancesd1f8elemtype");
                
                /**
                 * Gets the "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key getKey();
                
                /**
                 * Sets the "Key" element
                 */
                void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key key);
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key addNewKey();
                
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
                 * Gets the "MemberAccountNo" element
                 */
                java.lang.String getMemberAccountNo();
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                boolean isSetMemberAccountNo();
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                void setMemberAccountNo(java.lang.String memberAccountNo);
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                void unsetMemberAccountNo();
                
                /**
                 * Gets the "SubAccount" element
                 */
                java.lang.String getSubAccount();
                
                /**
                 * Gets (as xml) the "SubAccount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccount();
                
                /**
                 * True if has "SubAccount" element
                 */
                boolean isSetSubAccount();
                
                /**
                 * Sets the "SubAccount" element
                 */
                void setSubAccount(java.lang.String subAccount);
                
                /**
                 * Sets (as xml) the "SubAccount" element
                 */
                void xsetSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccount);
                
                /**
                 * Unsets the "SubAccount" element
                 */
                void unsetSubAccount();
                
                /**
                 * Gets the "SecurityType" element
                 */
                java.lang.String getSecurityType();
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType();
                
                /**
                 * True if has "SecurityType" element
                 */
                boolean isSetSecurityType();
                
                /**
                 * Sets the "SecurityType" element
                 */
                void setSecurityType(java.lang.String securityType);
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType);
                
                /**
                 * Unsets the "SecurityType" element
                 */
                void unsetSecurityType();
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * True if has "ISIN" element
                 */
                boolean isSetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Unsets the "ISIN" element
                 */
                void unsetISIN();
                
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Key extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Key.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("keya5adelemtype");
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    java.lang.String getMemberAccountNo();
                    
                    /**
                     * Gets (as xml) the "MemberAccountNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    boolean isSetMemberAccountNo();
                    
                    /**
                     * Sets the "MemberAccountNo" element
                     */
                    void setMemberAccountNo(java.lang.String memberAccountNo);
                    
                    /**
                     * Sets (as xml) the "MemberAccountNo" element
                     */
                    void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    void unsetMemberAccountNo();
                    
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
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key newInstance() {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances newInstance() {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetIVRInvBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GetInvExtre(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
             *
             * This is a complex type.
             */
            public interface GetInvExtre extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetInvExtre.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("getinvextre0ed8elemtype");
                
                /**
                 * Gets the "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key getKey();
                
                /**
                 * Sets the "Key" element
                 */
                void setKey(tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key key);
                
                /**
                 * Appends and returns a new empty "Key" element
                 */
                tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key addNewKey();
                
                /**
                 * Gets the "BeginningDate" element
                 */
                java.lang.String getBeginningDate();
                
                /**
                 * Gets (as xml) the "BeginningDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBeginningDate();
                
                /**
                 * Sets the "BeginningDate" element
                 */
                void setBeginningDate(java.lang.String beginningDate);
                
                /**
                 * Sets (as xml) the "BeginningDate" element
                 */
                void xsetBeginningDate(tr.com.mkk.ksp.common.message.v0005.DateType beginningDate);
                
                /**
                 * Gets the "EndDate" element
                 */
                java.lang.String getEndDate();
                
                /**
                 * Gets (as xml) the "EndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetEndDate();
                
                /**
                 * Sets the "EndDate" element
                 */
                void setEndDate(java.lang.String endDate);
                
                /**
                 * Sets (as xml) the "EndDate" element
                 */
                void xsetEndDate(tr.com.mkk.ksp.common.message.v0005.DateType endDate);
                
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
                 * Gets the "MemberAccountNo" element
                 */
                java.lang.String getMemberAccountNo();
                
                /**
                 * Gets (as xml) the "MemberAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                
                /**
                 * True if has "MemberAccountNo" element
                 */
                boolean isSetMemberAccountNo();
                
                /**
                 * Sets the "MemberAccountNo" element
                 */
                void setMemberAccountNo(java.lang.String memberAccountNo);
                
                /**
                 * Sets (as xml) the "MemberAccountNo" element
                 */
                void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                
                /**
                 * Unsets the "MemberAccountNo" element
                 */
                void unsetMemberAccountNo();
                
                /**
                 * Gets the "SecurityType" element
                 */
                java.lang.String getSecurityType();
                
                /**
                 * Gets (as xml) the "SecurityType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecurityType();
                
                /**
                 * True if has "SecurityType" element
                 */
                boolean isSetSecurityType();
                
                /**
                 * Sets the "SecurityType" element
                 */
                void setSecurityType(java.lang.String securityType);
                
                /**
                 * Sets (as xml) the "SecurityType" element
                 */
                void xsetSecurityType(tr.com.mkk.ksp.common.message.v0005.SecurityType securityType);
                
                /**
                 * Unsets the "SecurityType" element
                 */
                void unsetSecurityType();
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * True if has "ISIN" element
                 */
                boolean isSetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Unsets the "ISIN" element
                 */
                void unsetISIN();
                
                /**
                 * Gets the "TransactionTypeCode" element
                 */
                java.lang.String getTransactionTypeCode();
                
                /**
                 * Gets (as xml) the "TransactionTypeCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode xgetTransactionTypeCode();
                
                /**
                 * True if has "TransactionTypeCode" element
                 */
                boolean isSetTransactionTypeCode();
                
                /**
                 * Sets the "TransactionTypeCode" element
                 */
                void setTransactionTypeCode(java.lang.String transactionTypeCode);
                
                /**
                 * Sets (as xml) the "TransactionTypeCode" element
                 */
                void xsetTransactionTypeCode(tr.com.mkk.ksp.common.message.v0005.TransactionTypeCode transactionTypeCode);
                
                /**
                 * Unsets the "TransactionTypeCode" element
                 */
                void unsetTransactionTypeCode();
                
                /**
                 * Gets the "LastNRecords" element
                 */
                long getLastNRecords();
                
                /**
                 * Gets (as xml) the "LastNRecords" element
                 */
                org.apache.xmlbeans.XmlLong xgetLastNRecords();
                
                /**
                 * True if has "LastNRecords" element
                 */
                boolean isSetLastNRecords();
                
                /**
                 * Sets the "LastNRecords" element
                 */
                void setLastNRecords(long lastNRecords);
                
                /**
                 * Sets (as xml) the "LastNRecords" element
                 */
                void xsetLastNRecords(org.apache.xmlbeans.XmlLong lastNRecords);
                
                /**
                 * Unsets the "LastNRecords" element
                 */
                void unsetLastNRecords();
                
                /**
                 * An XML Key(@http://ksp.mkk.com.tr/instruction/message/webservice/v0_001).
                 *
                 * This is a complex type.
                 */
                public interface Key extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Key.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s58F83C6E9F51706F9A5548250F04B02E").resolveHandle("key0e4delemtype");
                    
                    /**
                     * Gets the "MemberAccountNo" element
                     */
                    java.lang.String getMemberAccountNo();
                    
                    /**
                     * Gets (as xml) the "MemberAccountNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetMemberAccountNo();
                    
                    /**
                     * True if has "MemberAccountNo" element
                     */
                    boolean isSetMemberAccountNo();
                    
                    /**
                     * Sets the "MemberAccountNo" element
                     */
                    void setMemberAccountNo(java.lang.String memberAccountNo);
                    
                    /**
                     * Sets (as xml) the "MemberAccountNo" element
                     */
                    void xsetMemberAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber memberAccountNo);
                    
                    /**
                     * Unsets the "MemberAccountNo" element
                     */
                    void unsetMemberAccountNo();
                    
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
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key newInstance() {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre.Key) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre newInstance() {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations.GetInvExtre) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations newInstance() {
                  return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction.Operations) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction newInstance() {
              return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument.Instruction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument newInstance() {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.instruction.message.webservice.v0001.InstructionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
