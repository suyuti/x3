/*
 * An XML document type.
 * Localname: SecurityDefaultMessage
 * Namespace: http://ksp.mkk.com.tr/sdd/message/TE/v0_005
 * Java type: tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.sdd.message.te.v0005;


/**
 * A document containing one SecurityDefaultMessage(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005) element.
 *
 * This is a complex type.
 */
public interface SecurityDefaultMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityDefaultMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitydefaultmessage1d5edoctype");
    
    /**
     * Gets the "SecurityDefaultMessage" element
     */
    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage getSecurityDefaultMessage();
    
    /**
     * Sets the "SecurityDefaultMessage" element
     */
    void setSecurityDefaultMessage(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage securityDefaultMessage);
    
    /**
     * Appends and returns a new empty "SecurityDefaultMessage" element
     */
    tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage addNewSecurityDefaultMessage();
    
    /**
     * An XML SecurityDefaultMessage(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
     *
     * This is a complex type.
     */
    public interface SecurityDefaultMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityDefaultMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitydefaultmessage15fcelemtype");
        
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
         * Gets the "SecurityDefaultBody" element
         */
        tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody getSecurityDefaultBody();
        
        /**
         * Sets the "SecurityDefaultBody" element
         */
        void setSecurityDefaultBody(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody securityDefaultBody);
        
        /**
         * Appends and returns a new empty "SecurityDefaultBody" element
         */
        tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody addNewSecurityDefaultBody();
        
        /**
         * An XML SecurityDefaultBody(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
         *
         * This is a complex type.
         */
        public interface SecurityDefaultBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityDefaultBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitydefaultbody9e2belemtype");
            
            /**
             * Gets the "DefaultDebitClose" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose getDefaultDebitClose();
            
            /**
             * True if has "DefaultDebitClose" element
             */
            boolean isSetDefaultDebitClose();
            
            /**
             * Sets the "DefaultDebitClose" element
             */
            void setDefaultDebitClose(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose defaultDebitClose);
            
            /**
             * Appends and returns a new empty "DefaultDebitClose" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose addNewDefaultDebitClose();
            
            /**
             * Unsets the "DefaultDebitClose" element
             */
            void unsetDefaultDebitClose();
            
            /**
             * Gets the "MbrSecDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault getMbrSecDefault();
            
            /**
             * True if has "MbrSecDefault" element
             */
            boolean isSetMbrSecDefault();
            
            /**
             * Sets the "MbrSecDefault" element
             */
            void setMbrSecDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault mbrSecDefault);
            
            /**
             * Appends and returns a new empty "MbrSecDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault addNewMbrSecDefault();
            
            /**
             * Unsets the "MbrSecDefault" element
             */
            void unsetMbrSecDefault();
            
            /**
             * Gets the "SecDefaultContract" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract getSecDefaultContract();
            
            /**
             * True if has "SecDefaultContract" element
             */
            boolean isSetSecDefaultContract();
            
            /**
             * Sets the "SecDefaultContract" element
             */
            void setSecDefaultContract(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract secDefaultContract);
            
            /**
             * Appends and returns a new empty "SecDefaultContract" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract addNewSecDefaultContract();
            
            /**
             * Unsets the "SecDefaultContract" element
             */
            void unsetSecDefaultContract();
            
            /**
             * Gets the "ContractCreditDistribution" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution getContractCreditDistribution();
            
            /**
             * True if has "ContractCreditDistribution" element
             */
            boolean isSetContractCreditDistribution();
            
            /**
             * Sets the "ContractCreditDistribution" element
             */
            void setContractCreditDistribution(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution contractCreditDistribution);
            
            /**
             * Appends and returns a new empty "ContractCreditDistribution" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution addNewContractCreditDistribution();
            
            /**
             * Unsets the "ContractCreditDistribution" element
             */
            void unsetContractCreditDistribution();
            
            /**
             * Gets the "DefaultCreditTransfer" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer getDefaultCreditTransfer();
            
            /**
             * True if has "DefaultCreditTransfer" element
             */
            boolean isSetDefaultCreditTransfer();
            
            /**
             * Sets the "DefaultCreditTransfer" element
             */
            void setDefaultCreditTransfer(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer defaultCreditTransfer);
            
            /**
             * Appends and returns a new empty "DefaultCreditTransfer" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer addNewDefaultCreditTransfer();
            
            /**
             * Unsets the "DefaultCreditTransfer" element
             */
            void unsetDefaultCreditTransfer();
            
            /**
             * Gets the "CloseContractWithCreditDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault getCloseContractWithCreditDefault();
            
            /**
             * True if has "CloseContractWithCreditDefault" element
             */
            boolean isSetCloseContractWithCreditDefault();
            
            /**
             * Sets the "CloseContractWithCreditDefault" element
             */
            void setCloseContractWithCreditDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault closeContractWithCreditDefault);
            
            /**
             * Appends and returns a new empty "CloseContractWithCreditDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault addNewCloseContractWithCreditDefault();
            
            /**
             * Unsets the "CloseContractWithCreditDefault" element
             */
            void unsetCloseContractWithCreditDefault();
            
            /**
             * Gets the "CreditDefaultWithCloseDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault getCreditDefaultWithCloseDefault();
            
            /**
             * True if has "CreditDefaultWithCloseDefault" element
             */
            boolean isSetCreditDefaultWithCloseDefault();
            
            /**
             * Sets the "CreditDefaultWithCloseDefault" element
             */
            void setCreditDefaultWithCloseDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault creditDefaultWithCloseDefault);
            
            /**
             * Appends and returns a new empty "CreditDefaultWithCloseDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault addNewCreditDefaultWithCloseDefault();
            
            /**
             * Unsets the "CreditDefaultWithCloseDefault" element
             */
            void unsetCreditDefaultWithCloseDefault();
            
            /**
             * Gets the "CreditContractWithCloseDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault getCreditContractWithCloseDefault();
            
            /**
             * True if has "CreditContractWithCloseDefault" element
             */
            boolean isSetCreditContractWithCloseDefault();
            
            /**
             * Sets the "CreditContractWithCloseDefault" element
             */
            void setCreditContractWithCloseDefault(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault creditContractWithCloseDefault);
            
            /**
             * Appends and returns a new empty "CreditContractWithCloseDefault" element
             */
            tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault addNewCreditContractWithCloseDefault();
            
            /**
             * Unsets the "CreditContractWithCloseDefault" element
             */
            void unsetCreditContractWithCloseDefault();
            
            /**
             * An XML DefaultDebitClose(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface DefaultDebitClose extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DefaultDebitClose.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("defaultdebitclosee784elemtype");
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                java.lang.String getSecDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate();
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate);
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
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
                 * Gets the "InvsSubAccNo" element
                 */
                java.lang.String getInvsSubAccNo();
                
                /**
                 * Gets (as xml) the "InvsSubAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetInvsSubAccNo();
                
                /**
                 * Sets the "InvsSubAccNo" element
                 */
                void setInvsSubAccNo(java.lang.String invsSubAccNo);
                
                /**
                 * Sets (as xml) the "InvsSubAccNo" element
                 */
                void xsetInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode invsSubAccNo);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultDebitClose) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MbrSecDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface MbrSecDefault extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MbrSecDefault.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mbrsecdefaultd804elemtype");
                
                /**
                 * Gets the "SettDate" element
                 */
                java.lang.String getSettDate();
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate();
                
                /**
                 * Sets the "SettDate" element
                 */
                void setSettDate(java.lang.String settDate);
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "Transfer" element
                 */
                java.lang.String getTransfer();
                
                /**
                 * Gets (as xml) the "Transfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetTransfer();
                
                /**
                 * Sets the "Transfer" element
                 */
                void setTransfer(java.lang.String transfer);
                
                /**
                 * Sets (as xml) the "Transfer" element
                 */
                void xsetTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo transfer);
                
                /**
                 * Gets array of all "MbrSecDefaultOrder" elements
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[] getMbrSecDefaultOrderArray();
                
                /**
                 * Gets ith "MbrSecDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder getMbrSecDefaultOrderArray(int i);
                
                /**
                 * Returns number of "MbrSecDefaultOrder" element
                 */
                int sizeOfMbrSecDefaultOrderArray();
                
                /**
                 * Sets array of all "MbrSecDefaultOrder" element
                 */
                void setMbrSecDefaultOrderArray(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder[] mbrSecDefaultOrderArray);
                
                /**
                 * Sets ith "MbrSecDefaultOrder" element
                 */
                void setMbrSecDefaultOrderArray(int i, tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder mbrSecDefaultOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MbrSecDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder insertNewMbrSecDefaultOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MbrSecDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder addNewMbrSecDefaultOrder();
                
                /**
                 * Removes the ith "MbrSecDefaultOrder" element
                 */
                void removeMbrSecDefaultOrder(int i);
                
                /**
                 * An XML MbrSecDefaultOrder(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MbrSecDefaultOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MbrSecDefaultOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mbrsecdefaultorderf981elemtype");
                    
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
                     * Gets the "IntInstCode" element
                     */
                    java.lang.String getIntInstCode();
                    
                    /**
                     * Gets (as xml) the "IntInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                    
                    /**
                     * Sets the "IntInstCode" element
                     */
                    void setIntInstCode(java.lang.String intInstCode);
                    
                    /**
                     * Sets (as xml) the "IntInstCode" element
                     */
                    void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                    
                    /**
                     * Gets the "ISIN" element
                     */
                    java.lang.String getISIN();
                    
                    /**
                     * Gets (as xml) the "ISIN" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                    
                    /**
                     * Sets the "ISIN" element
                     */
                    void setISIN(java.lang.String isin);
                    
                    /**
                     * Sets (as xml) the "ISIN" element
                     */
                    void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                    
                    /**
                     * Gets the "SecAddDef" element
                     */
                    java.lang.String getSecAddDef();
                    
                    /**
                     * Gets (as xml) the "SecAddDef" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                    
                    /**
                     * Sets the "SecAddDef" element
                     */
                    void setSecAddDef(java.lang.String secAddDef);
                    
                    /**
                     * Sets (as xml) the "SecAddDef" element
                     */
                    void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                    
                    /**
                     * Gets the "DebitOrCredit" element
                     */
                    java.lang.String getDebitOrCredit();
                    
                    /**
                     * Gets (as xml) the "DebitOrCredit" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetDebitOrCredit();
                    
                    /**
                     * Sets the "DebitOrCredit" element
                     */
                    void setDebitOrCredit(java.lang.String debitOrCredit);
                    
                    /**
                     * Sets (as xml) the "DebitOrCredit" element
                     */
                    void xsetDebitOrCredit(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit debitOrCredit);
                    
                    /**
                     * Gets the "Amount" element
                     */
                    java.math.BigDecimal getAmount();
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                    
                    /**
                     * Sets the "Amount" element
                     */
                    void setAmount(java.math.BigDecimal amount);
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder newInstance() {
                        return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault.MbrSecDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.MbrSecDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SecDefaultContract(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface SecDefaultContract extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecDefaultContract.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("secdefaultcontract33c9elemtype");
                
                /**
                 * Gets the "SettDate" element
                 */
                java.lang.String getSettDate();
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate();
                
                /**
                 * Sets the "SettDate" element
                 */
                void setSettDate(java.lang.String settDate);
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate);
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                java.lang.String getSecDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate();
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
                /**
                 * Gets array of all "ContractDefaultOrder" elements
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[] getContractDefaultOrderArray();
                
                /**
                 * Gets ith "ContractDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder getContractDefaultOrderArray(int i);
                
                /**
                 * Returns number of "ContractDefaultOrder" element
                 */
                int sizeOfContractDefaultOrderArray();
                
                /**
                 * Sets array of all "ContractDefaultOrder" element
                 */
                void setContractDefaultOrderArray(tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder[] contractDefaultOrderArray);
                
                /**
                 * Sets ith "ContractDefaultOrder" element
                 */
                void setContractDefaultOrderArray(int i, tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder contractDefaultOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ContractDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder insertNewContractDefaultOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ContractDefaultOrder" element
                 */
                tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder addNewContractDefaultOrder();
                
                /**
                 * Removes the ith "ContractDefaultOrder" element
                 */
                void removeContractDefaultOrder(int i);
                
                /**
                 * An XML ContractDefaultOrder(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ContractDefaultOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContractDefaultOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("contractdefaultordere1aeelemtype");
                    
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
                     * Gets the "IntInstCode" element
                     */
                    java.lang.String getIntInstCode();
                    
                    /**
                     * Gets (as xml) the "IntInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                    
                    /**
                     * Sets the "IntInstCode" element
                     */
                    void setIntInstCode(java.lang.String intInstCode);
                    
                    /**
                     * Sets (as xml) the "IntInstCode" element
                     */
                    void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                    
                    /**
                     * Gets the "InvsAccNo" element
                     */
                    java.lang.String getInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "InvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNo();
                    
                    /**
                     * True if has "InvsAccNo" element
                     */
                    boolean isSetInvsAccNo();
                    
                    /**
                     * Sets the "InvsAccNo" element
                     */
                    void setInvsAccNo(java.lang.String invsAccNo);
                    
                    /**
                     * Sets (as xml) the "InvsAccNo" element
                     */
                    void xsetInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                    
                    /**
                     * Unsets the "InvsAccNo" element
                     */
                    void unsetInvsAccNo();
                    
                    /**
                     * Gets the "DebitOrCredit" element
                     */
                    java.lang.String getDebitOrCredit();
                    
                    /**
                     * Gets (as xml) the "DebitOrCredit" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetDebitOrCredit();
                    
                    /**
                     * Sets the "DebitOrCredit" element
                     */
                    void setDebitOrCredit(java.lang.String debitOrCredit);
                    
                    /**
                     * Sets (as xml) the "DebitOrCredit" element
                     */
                    void xsetDebitOrCredit(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit debitOrCredit);
                    
                    /**
                     * Gets the "Amount" element
                     */
                    java.math.BigDecimal getAmount();
                    
                    /**
                     * Gets (as xml) the "Amount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                    
                    /**
                     * Sets the "Amount" element
                     */
                    void setAmount(java.math.BigDecimal amount);
                    
                    /**
                     * Sets (as xml) the "Amount" element
                     */
                    void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder newInstance() {
                        return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract.ContractDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.SecDefaultContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ContractCreditDistribution(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface ContractCreditDistribution extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContractCreditDistribution.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("contractcreditdistribution4a36elemtype");
                
                /**
                 * Gets the "SettDate" element
                 */
                java.lang.String getSettDate();
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate();
                
                /**
                 * Sets the "SettDate" element
                 */
                void setSettDate(java.lang.String settDate);
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate);
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                java.lang.String getSecDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate();
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate);
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.ContractCreditDistribution) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DefaultCreditTransfer(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface DefaultCreditTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DefaultCreditTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("defaultcredittransfera09celemtype");
                
                /**
                 * Gets the "SettDate" element
                 */
                java.lang.String getSettDate();
                
                /**
                 * Gets (as xml) the "SettDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSettDate();
                
                /**
                 * Sets the "SettDate" element
                 */
                void setSettDate(java.lang.String settDate);
                
                /**
                 * Sets (as xml) the "SettDate" element
                 */
                void xsetSettDate(tr.com.mkk.ksp.common.message.v0005.DateType settDate);
                
                /**
                 * Gets the "SecDeliveryDefaultDate" element
                 */
                java.lang.String getSecDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "SecDeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetSecDeliveryDefaultDate();
                
                /**
                 * Sets the "SecDeliveryDefaultDate" element
                 */
                void setSecDeliveryDefaultDate(java.lang.String secDeliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "SecDeliveryDefaultDate" element
                 */
                void xsetSecDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType secDeliveryDefaultDate);
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.DefaultCreditTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CloseContractWithCreditDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface CloseContractWithCreditDefault extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CloseContractWithCreditDefault.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("closecontractwithcreditdefault8ebfelemtype");
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "DeliveryDefaultDate" element
                 */
                java.lang.String getDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "DeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryDefaultDate();
                
                /**
                 * Sets the "DeliveryDefaultDate" element
                 */
                void setDeliveryDefaultDate(java.lang.String deliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "DeliveryDefaultDate" element
                 */
                void xsetDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryDefaultDate);
                
                /**
                 * Gets the "DeliveryAmount" element
                 */
                java.math.BigDecimal getDeliveryAmount();
                
                /**
                 * Gets (as xml) the "DeliveryAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetDeliveryAmount();
                
                /**
                 * Sets the "DeliveryAmount" element
                 */
                void setDeliveryAmount(java.math.BigDecimal deliveryAmount);
                
                /**
                 * Sets (as xml) the "DeliveryAmount" element
                 */
                void xsetDeliveryAmount(tr.com.mkk.ksp.common.message.v0005.AmountType deliveryAmount);
                
                /**
                 * Gets the "CloseContractDate" element
                 */
                java.lang.String getCloseContractDate();
                
                /**
                 * Gets (as xml) the "CloseContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseContractDate();
                
                /**
                 * Sets the "CloseContractDate" element
                 */
                void setCloseContractDate(java.lang.String closeContractDate);
                
                /**
                 * Sets (as xml) the "CloseContractDate" element
                 */
                void xsetCloseContractDate(tr.com.mkk.ksp.common.message.v0005.DateType closeContractDate);
                
                /**
                 * Gets the "CloseAmount" element
                 */
                java.math.BigDecimal getCloseAmount();
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount();
                
                /**
                 * Sets the "CloseAmount" element
                 */
                void setCloseAmount(java.math.BigDecimal closeAmount);
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CloseContractWithCreditDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreditDefaultWithCloseDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface CreditDefaultWithCloseDefault extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditDefaultWithCloseDefault.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creditdefaultwithclosedefaultfb2eelemtype");
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "DeliveryDefaultDate" element
                 */
                java.lang.String getDeliveryDefaultDate();
                
                /**
                 * Gets (as xml) the "DeliveryDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryDefaultDate();
                
                /**
                 * Sets the "DeliveryDefaultDate" element
                 */
                void setDeliveryDefaultDate(java.lang.String deliveryDefaultDate);
                
                /**
                 * Sets (as xml) the "DeliveryDefaultDate" element
                 */
                void xsetDeliveryDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryDefaultDate);
                
                /**
                 * Gets the "DeliveryAmount" element
                 */
                java.math.BigDecimal getDeliveryAmount();
                
                /**
                 * Gets (as xml) the "DeliveryAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetDeliveryAmount();
                
                /**
                 * Sets the "DeliveryAmount" element
                 */
                void setDeliveryAmount(java.math.BigDecimal deliveryAmount);
                
                /**
                 * Sets (as xml) the "DeliveryAmount" element
                 */
                void xsetDeliveryAmount(tr.com.mkk.ksp.common.message.v0005.AmountType deliveryAmount);
                
                /**
                 * Gets the "CloseDefaultDate" element
                 */
                java.lang.String getCloseDefaultDate();
                
                /**
                 * Gets (as xml) the "CloseDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseDefaultDate();
                
                /**
                 * Sets the "CloseDefaultDate" element
                 */
                void setCloseDefaultDate(java.lang.String closeDefaultDate);
                
                /**
                 * Sets (as xml) the "CloseDefaultDate" element
                 */
                void xsetCloseDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType closeDefaultDate);
                
                /**
                 * Gets the "CloseAmount" element
                 */
                java.math.BigDecimal getCloseAmount();
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount();
                
                /**
                 * Sets the "CloseAmount" element
                 */
                void setCloseAmount(java.math.BigDecimal closeAmount);
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditDefaultWithCloseDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreditContractWithCloseDefault(@http://ksp.mkk.com.tr/sdd/message/TE/v0_005).
             *
             * This is a complex type.
             */
            public interface CreditContractWithCloseDefault extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditContractWithCloseDefault.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creditcontractwithclosedefault4441elemtype");
                
                /**
                 * Gets the "IntInstCode" element
                 */
                java.lang.String getIntInstCode();
                
                /**
                 * Gets (as xml) the "IntInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                
                /**
                 * Sets the "IntInstCode" element
                 */
                void setIntInstCode(java.lang.String intInstCode);
                
                /**
                 * Sets (as xml) the "IntInstCode" element
                 */
                void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Gets the "ISIN" element
                 */
                java.lang.String getISIN();
                
                /**
                 * Gets (as xml) the "ISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN();
                
                /**
                 * Sets the "ISIN" element
                 */
                void setISIN(java.lang.String isin);
                
                /**
                 * Sets (as xml) the "ISIN" element
                 */
                void xsetISIN(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                
                /**
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Gets the "DeliveryContractDate" element
                 */
                java.lang.String getDeliveryContractDate();
                
                /**
                 * Gets (as xml) the "DeliveryContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDeliveryContractDate();
                
                /**
                 * Sets the "DeliveryContractDate" element
                 */
                void setDeliveryContractDate(java.lang.String deliveryContractDate);
                
                /**
                 * Sets (as xml) the "DeliveryContractDate" element
                 */
                void xsetDeliveryContractDate(tr.com.mkk.ksp.common.message.v0005.DateType deliveryContractDate);
                
                /**
                 * Gets the "ContractAmount" element
                 */
                java.math.BigDecimal getContractAmount();
                
                /**
                 * Gets (as xml) the "ContractAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetContractAmount();
                
                /**
                 * Sets the "ContractAmount" element
                 */
                void setContractAmount(java.math.BigDecimal contractAmount);
                
                /**
                 * Sets (as xml) the "ContractAmount" element
                 */
                void xsetContractAmount(tr.com.mkk.ksp.common.message.v0005.AmountType contractAmount);
                
                /**
                 * Gets the "CloseDefaultDate" element
                 */
                java.lang.String getCloseDefaultDate();
                
                /**
                 * Gets (as xml) the "CloseDefaultDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetCloseDefaultDate();
                
                /**
                 * Sets the "CloseDefaultDate" element
                 */
                void setCloseDefaultDate(java.lang.String closeDefaultDate);
                
                /**
                 * Sets (as xml) the "CloseDefaultDate" element
                 */
                void xsetCloseDefaultDate(tr.com.mkk.ksp.common.message.v0005.DateType closeDefaultDate);
                
                /**
                 * Gets the "CloseAmount" element
                 */
                java.math.BigDecimal getCloseAmount();
                
                /**
                 * Gets (as xml) the "CloseAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetCloseAmount();
                
                /**
                 * Sets the "CloseAmount" element
                 */
                void setCloseAmount(java.math.BigDecimal closeAmount);
                
                /**
                 * Sets (as xml) the "CloseAmount" element
                 */
                void xsetCloseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType closeAmount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault newInstance() {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody.CreditContractWithCloseDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody newInstance() {
                  return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage.SecurityDefaultBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage newInstance() {
              return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument.SecurityDefaultMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument newInstance() {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.sdd.message.te.v0005.SecurityDefaultMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
