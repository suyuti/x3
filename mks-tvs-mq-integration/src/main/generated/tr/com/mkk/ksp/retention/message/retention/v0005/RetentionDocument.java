/*
 * An XML document type.
 * Localname: Retention
 * Namespace: http://ksp.mkk.com.tr/retention/message/retention/v0_005
 * Java type: tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.retention.message.retention.v0005;


/**
 * A document containing one Retention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005) element.
 *
 * This is a complex type.
 */
public interface RetentionDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetentionDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("retentionb840doctype");
    
    /**
     * Gets the "Retention" element
     */
    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention getRetention();
    
    /**
     * Sets the "Retention" element
     */
    void setRetention(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention retention);
    
    /**
     * Appends and returns a new empty "Retention" element
     */
    tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention addNewRetention();
    
    /**
     * An XML Retention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
     *
     * This is a complex type.
     */
    public interface Retention extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Retention.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("retention3916elemtype");
        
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
         * Gets the "RetentionBody" element
         */
        tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody getRetentionBody();
        
        /**
         * Sets the "RetentionBody" element
         */
        void setRetentionBody(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody retentionBody);
        
        /**
         * Appends and returns a new empty "RetentionBody" element
         */
        tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody addNewRetentionBody();
        
        /**
         * An XML RetentionBody(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
         *
         * This is a complex type.
         */
        public interface RetentionBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetentionBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("retentionbody4a6aelemtype");
            
            /**
             * Gets array of all "NewRetention" elements
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[] getNewRetentionArray();
            
            /**
             * Gets ith "NewRetention" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention getNewRetentionArray(int i);
            
            /**
             * Returns number of "NewRetention" element
             */
            int sizeOfNewRetentionArray();
            
            /**
             * Sets array of all "NewRetention" element
             */
            void setNewRetentionArray(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention[] newRetentionArray);
            
            /**
             * Sets ith "NewRetention" element
             */
            void setNewRetentionArray(int i, tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention newRetention);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewRetention" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention insertNewNewRetention(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewRetention" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention addNewNewRetention();
            
            /**
             * Removes the ith "NewRetention" element
             */
            void removeNewRetention(int i);
            
            /**
             * Gets array of all "NewRetentionRelease" elements
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[] getNewRetentionReleaseArray();
            
            /**
             * Gets ith "NewRetentionRelease" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease getNewRetentionReleaseArray(int i);
            
            /**
             * Returns number of "NewRetentionRelease" element
             */
            int sizeOfNewRetentionReleaseArray();
            
            /**
             * Sets array of all "NewRetentionRelease" element
             */
            void setNewRetentionReleaseArray(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease[] newRetentionReleaseArray);
            
            /**
             * Sets ith "NewRetentionRelease" element
             */
            void setNewRetentionReleaseArray(int i, tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease newRetentionRelease);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "NewRetentionRelease" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease insertNewNewRetentionRelease(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "NewRetentionRelease" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease addNewNewRetentionRelease();
            
            /**
             * Removes the ith "NewRetentionRelease" element
             */
            void removeNewRetentionRelease(int i);
            
            /**
             * Gets the "ProsessRetention" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention getProsessRetention();
            
            /**
             * True if has "ProsessRetention" element
             */
            boolean isSetProsessRetention();
            
            /**
             * Sets the "ProsessRetention" element
             */
            void setProsessRetention(tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention prosessRetention);
            
            /**
             * Appends and returns a new empty "ProsessRetention" element
             */
            tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention addNewProsessRetention();
            
            /**
             * Unsets the "ProsessRetention" element
             */
            void unsetProsessRetention();
            
            /**
             * An XML NewRetention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public interface NewRetention extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewRetention.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newretentione390elemtype");
                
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
                 * Gets the "Explanation" element
                 */
                java.lang.String getExplanation();
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation();
                
                /**
                 * Sets the "Explanation" element
                 */
                void setExplanation(java.lang.String explanation);
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention newInstance() {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewRetentionRelease(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public interface NewRetentionRelease extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewRetentionRelease.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newretentionreleaseaff5elemtype");
                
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
                 * Gets the "RetentionRefNo" element
                 */
                java.lang.String getRetentionRefNo();
                
                /**
                 * Gets (as xml) the "RetentionRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetRetentionRefNo();
                
                /**
                 * Sets the "RetentionRefNo" element
                 */
                void setRetentionRefNo(java.lang.String retentionRefNo);
                
                /**
                 * Sets (as xml) the "RetentionRefNo" element
                 */
                void xsetRetentionRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference retentionRefNo);
                
                /**
                 * Gets the "RetentionReasonCode" element
                 */
                java.lang.String getRetentionReasonCode();
                
                /**
                 * Gets (as xml) the "RetentionReasonCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType xgetRetentionReasonCode();
                
                /**
                 * Sets the "RetentionReasonCode" element
                 */
                void setRetentionReasonCode(java.lang.String retentionReasonCode);
                
                /**
                 * Sets (as xml) the "RetentionReasonCode" element
                 */
                void xsetRetentionReasonCode(tr.com.mkk.ksp.common.message.v0005.ResaonOfRetentionType retentionReasonCode);
                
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
                 * Gets the "Explanation" element
                 */
                java.lang.String getExplanation();
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation();
                
                /**
                 * Sets the "Explanation" element
                 */
                void setExplanation(java.lang.String explanation);
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease newInstance() {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetentionRelease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProsessRetention(@http://ksp.mkk.com.tr/retention/message/retention/v0_005).
             *
             * This is a complex type.
             */
            public interface ProsessRetention extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProsessRetention.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("prosessretentione38felemtype");
                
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
                 * Gets the "RetentionRefNo" element
                 */
                java.lang.String getRetentionRefNo();
                
                /**
                 * Gets (as xml) the "RetentionRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetRetentionRefNo();
                
                /**
                 * Sets the "RetentionRefNo" element
                 */
                void setRetentionRefNo(java.lang.String retentionRefNo);
                
                /**
                 * Sets (as xml) the "RetentionRefNo" element
                 */
                void xsetRetentionRefNo(tr.com.mkk.ksp.common.message.v0005.MessageReference retentionRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention newInstance() {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.ProsessRetention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody newInstance() {
                  return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention newInstance() {
              return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument newInstance() {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
