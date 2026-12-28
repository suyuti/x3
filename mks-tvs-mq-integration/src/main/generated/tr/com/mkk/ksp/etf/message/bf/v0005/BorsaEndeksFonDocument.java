/*
 * An XML document type.
 * Localname: BorsaEndeksFon
 * Namespace: http://ksp.mkk.com.tr/etf/message/BF/v0_005
 * Java type: tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.etf.message.bf.v0005;


/**
 * A document containing one BorsaEndeksFon(@http://ksp.mkk.com.tr/etf/message/BF/v0_005) element.
 *
 * This is a complex type.
 */
public interface BorsaEndeksFonDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BorsaEndeksFonDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("borsaendeksfon34a9doctype");
    
    /**
     * Gets the "BorsaEndeksFon" element
     */
    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon getBorsaEndeksFon();
    
    /**
     * Sets the "BorsaEndeksFon" element
     */
    void setBorsaEndeksFon(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon borsaEndeksFon);
    
    /**
     * Appends and returns a new empty "BorsaEndeksFon" element
     */
    tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon addNewBorsaEndeksFon();
    
    /**
     * An XML BorsaEndeksFon(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
     *
     * This is a complex type.
     */
    public interface BorsaEndeksFon extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BorsaEndeksFon.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("borsaendeksfon376delemtype");
        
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
         * Gets the "EndexTradeFundBody" element
         */
        tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody getEndexTradeFundBody();
        
        /**
         * Sets the "EndexTradeFundBody" element
         */
        void setEndexTradeFundBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody endexTradeFundBody);
        
        /**
         * Appends and returns a new empty "EndexTradeFundBody" element
         */
        tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody addNewEndexTradeFundBody();
        
        /**
         * An XML EndexTradeFundBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
         *
         * This is a complex type.
         */
        public interface EndexTradeFundBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EndexTradeFundBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("endextradefundbody19c6elemtype");
            
            /**
             * Gets the "BlokageBody" element
             */
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody getBlokageBody();
            
            /**
             * True if has "BlokageBody" element
             */
            boolean isSetBlokageBody();
            
            /**
             * Sets the "BlokageBody" element
             */
            void setBlokageBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody blokageBody);
            
            /**
             * Appends and returns a new empty "BlokageBody" element
             */
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody addNewBlokageBody();
            
            /**
             * Unsets the "BlokageBody" element
             */
            void unsetBlokageBody();
            
            /**
             * Gets the "CreationRedemptionBody" element
             */
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody getCreationRedemptionBody();
            
            /**
             * True if has "CreationRedemptionBody" element
             */
            boolean isSetCreationRedemptionBody();
            
            /**
             * Sets the "CreationRedemptionBody" element
             */
            void setCreationRedemptionBody(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody creationRedemptionBody);
            
            /**
             * Appends and returns a new empty "CreationRedemptionBody" element
             */
            tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody addNewCreationRedemptionBody();
            
            /**
             * Unsets the "CreationRedemptionBody" element
             */
            void unsetCreationRedemptionBody();
            
            /**
             * An XML BlokageBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
             *
             * This is a complex type.
             */
            public interface BlokageBody extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BlokageBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("blokagebody5f3felemtype");
                
                /**
                 * Gets the "Reference" element
                 */
                java.math.BigDecimal getReference();
                
                /**
                 * Gets (as xml) the "Reference" element
                 */
                org.apache.xmlbeans.XmlDecimal xgetReference();
                
                /**
                 * Sets the "Reference" element
                 */
                void setReference(java.math.BigDecimal reference);
                
                /**
                 * Sets (as xml) the "Reference" element
                 */
                void xsetReference(org.apache.xmlbeans.XmlDecimal reference);
                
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
                 * Gets the "SubAccNo" element
                 */
                java.lang.String getSubAccNo();
                
                /**
                 * Gets (as xml) the "SubAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccNo();
                
                /**
                 * Sets the "SubAccNo" element
                 */
                void setSubAccNo(java.lang.String subAccNo);
                
                /**
                 * Sets (as xml) the "SubAccNo" element
                 */
                void xsetSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccNo);
                
                /**
                 * Gets array of all "SecurityBody" elements
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[] getSecurityBodyArray();
                
                /**
                 * Gets ith "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody getSecurityBodyArray(int i);
                
                /**
                 * Returns number of "SecurityBody" element
                 */
                int sizeOfSecurityBodyArray();
                
                /**
                 * Sets array of all "SecurityBody" element
                 */
                void setSecurityBodyArray(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody[] securityBodyArray);
                
                /**
                 * Sets ith "SecurityBody" element
                 */
                void setSecurityBodyArray(int i, tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody securityBody);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody insertNewSecurityBody(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody addNewSecurityBody();
                
                /**
                 * Removes the ith "SecurityBody" element
                 */
                void removeSecurityBody(int i);
                
                /**
                 * An XML SecurityBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface SecurityBody extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitybody7d41elemtype");
                    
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
                      public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody newInstance() {
                        return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody newInstance() {
                      return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreationRedemptionBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
             *
             * This is a complex type.
             */
            public interface CreationRedemptionBody extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreationRedemptionBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creationredemptionbodycadeelemtype");
                
                /**
                 * Gets the "Reference" element
                 */
                java.math.BigDecimal getReference();
                
                /**
                 * Gets (as xml) the "Reference" element
                 */
                org.apache.xmlbeans.XmlDecimal xgetReference();
                
                /**
                 * Sets the "Reference" element
                 */
                void setReference(java.math.BigDecimal reference);
                
                /**
                 * Sets (as xml) the "Reference" element
                 */
                void xsetReference(org.apache.xmlbeans.XmlDecimal reference);
                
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
                 * Gets the "UnissuedFundSharesAccountNo" element
                 */
                java.lang.String getUnissuedFundSharesAccountNo();
                
                /**
                 * Gets (as xml) the "UnissuedFundSharesAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetUnissuedFundSharesAccountNo();
                
                /**
                 * Sets the "UnissuedFundSharesAccountNo" element
                 */
                void setUnissuedFundSharesAccountNo(java.lang.String unissuedFundSharesAccountNo);
                
                /**
                 * Sets (as xml) the "UnissuedFundSharesAccountNo" element
                 */
                void xsetUnissuedFundSharesAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber unissuedFundSharesAccountNo);
                
                /**
                 * Gets the "FundCustodianAccountNo" element
                 */
                java.lang.String getFundCustodianAccountNo();
                
                /**
                 * Gets (as xml) the "FundCustodianAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetFundCustodianAccountNo();
                
                /**
                 * Sets the "FundCustodianAccountNo" element
                 */
                void setFundCustodianAccountNo(java.lang.String fundCustodianAccountNo);
                
                /**
                 * Sets (as xml) the "FundCustodianAccountNo" element
                 */
                void xsetFundCustodianAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber fundCustodianAccountNo);
                
                /**
                 * Gets the "TransactionType" element
                 */
                java.lang.String getTransactionType();
                
                /**
                 * Gets (as xml) the "TransactionType" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption xgetTransactionType();
                
                /**
                 * Sets the "TransactionType" element
                 */
                void setTransactionType(java.lang.String transactionType);
                
                /**
                 * Sets (as xml) the "TransactionType" element
                 */
                void xsetTransactionType(tr.com.mkk.ksp.etf.message.bf.v0005.CreationRedemption transactionType);
                
                /**
                 * Gets the "EtfMIC" element
                 */
                java.lang.String getEtfMIC();
                
                /**
                 * Gets (as xml) the "EtfMIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetEtfMIC();
                
                /**
                 * Sets the "EtfMIC" element
                 */
                void setEtfMIC(java.lang.String etfMIC);
                
                /**
                 * Sets (as xml) the "EtfMIC" element
                 */
                void xsetEtfMIC(tr.com.mkk.ksp.common.message.v0005.MICCode etfMIC);
                
                /**
                 * Gets the "EtfISIN" element
                 */
                java.lang.String getEtfISIN();
                
                /**
                 * Gets (as xml) the "EtfISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetEtfISIN();
                
                /**
                 * Sets the "EtfISIN" element
                 */
                void setEtfISIN(java.lang.String etfISIN);
                
                /**
                 * Sets (as xml) the "EtfISIN" element
                 */
                void xsetEtfISIN(tr.com.mkk.ksp.common.message.v0005.ISIN etfISIN);
                
                /**
                 * Gets the "EtfSecAddDef" element
                 */
                java.lang.String getEtfSecAddDef();
                
                /**
                 * Gets (as xml) the "EtfSecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetEtfSecAddDef();
                
                /**
                 * Sets the "EtfSecAddDef" element
                 */
                void setEtfSecAddDef(java.lang.String etfSecAddDef);
                
                /**
                 * Sets (as xml) the "EtfSecAddDef" element
                 */
                void xsetEtfSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode etfSecAddDef);
                
                /**
                 * Gets the "EtfAmount" element
                 */
                java.math.BigDecimal getEtfAmount();
                
                /**
                 * Gets (as xml) the "EtfAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetEtfAmount();
                
                /**
                 * Sets the "EtfAmount" element
                 */
                void setEtfAmount(java.math.BigDecimal etfAmount);
                
                /**
                 * Sets (as xml) the "EtfAmount" element
                 */
                void xsetEtfAmount(tr.com.mkk.ksp.common.message.v0005.AmountType etfAmount);
                
                /**
                 * Gets array of all "SecurityBody" elements
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[] getSecurityBodyArray();
                
                /**
                 * Gets ith "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody getSecurityBodyArray(int i);
                
                /**
                 * Returns number of "SecurityBody" element
                 */
                int sizeOfSecurityBodyArray();
                
                /**
                 * Sets array of all "SecurityBody" element
                 */
                void setSecurityBodyArray(tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody[] securityBodyArray);
                
                /**
                 * Sets ith "SecurityBody" element
                 */
                void setSecurityBodyArray(int i, tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody securityBody);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody insertNewSecurityBody(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityBody" element
                 */
                tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody addNewSecurityBody();
                
                /**
                 * Removes the ith "SecurityBody" element
                 */
                void removeSecurityBody(int i);
                
                /**
                 * An XML SecurityBody(@http://ksp.mkk.com.tr/etf/message/BF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface SecurityBody extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitybody379celemtype");
                    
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
                      public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody newInstance() {
                        return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody newInstance() {
                      return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody newInstance() {
                  return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon newInstance() {
              return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument newInstance() {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
