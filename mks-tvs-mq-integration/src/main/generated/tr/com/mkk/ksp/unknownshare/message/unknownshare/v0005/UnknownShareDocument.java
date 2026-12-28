/*
 * An XML document type.
 * Localname: UnknownShare
 * Namespace: http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005
 * Java type: tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005;


/**
 * A document containing one UnknownShare(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005) element.
 *
 * This is a complex type.
 */
public interface UnknownShareDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UnknownShareDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("unknownshare4bc5doctype");
    
    /**
     * Gets the "UnknownShare" element
     */
    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare getUnknownShare();
    
    /**
     * Sets the "UnknownShare" element
     */
    void setUnknownShare(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare unknownShare);
    
    /**
     * Appends and returns a new empty "UnknownShare" element
     */
    tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare addNewUnknownShare();
    
    /**
     * An XML UnknownShare(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
     *
     * This is a complex type.
     */
    public interface UnknownShare extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UnknownShare.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("unknownshareb476elemtype");
        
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
         * Gets the "UnknownShareBody" element
         */
        tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody getUnknownShareBody();
        
        /**
         * Sets the "UnknownShareBody" element
         */
        void setUnknownShareBody(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody unknownShareBody);
        
        /**
         * Appends and returns a new empty "UnknownShareBody" element
         */
        tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody addNewUnknownShareBody();
        
        /**
         * An XML UnknownShareBody(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
         *
         * This is a complex type.
         */
        public interface UnknownShareBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UnknownShareBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("unknownsharebodyb3a3elemtype");
            
            /**
             * Gets the "NewTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform getNewTransform();
            
            /**
             * True if has "NewTransform" element
             */
            boolean isSetNewTransform();
            
            /**
             * Sets the "NewTransform" element
             */
            void setNewTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform newTransform);
            
            /**
             * Appends and returns a new empty "NewTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform addNewNewTransform();
            
            /**
             * Unsets the "NewTransform" element
             */
            void unsetNewTransform();
            
            /**
             * Gets the "ApproveTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform getApproveTransform();
            
            /**
             * True if has "ApproveTransform" element
             */
            boolean isSetApproveTransform();
            
            /**
             * Sets the "ApproveTransform" element
             */
            void setApproveTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform approveTransform);
            
            /**
             * Appends and returns a new empty "ApproveTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform addNewApproveTransform();
            
            /**
             * Unsets the "ApproveTransform" element
             */
            void unsetApproveTransform();
            
            /**
             * Gets the "CancelTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform getCancelTransform();
            
            /**
             * True if has "CancelTransform" element
             */
            boolean isSetCancelTransform();
            
            /**
             * Sets the "CancelTransform" element
             */
            void setCancelTransform(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform cancelTransform);
            
            /**
             * Appends and returns a new empty "CancelTransform" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform addNewCancelTransform();
            
            /**
             * Unsets the "CancelTransform" element
             */
            void unsetCancelTransform();
            
            /**
             * Gets the "ProcessRegistration" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration getProcessRegistration();
            
            /**
             * True if has "ProcessRegistration" element
             */
            boolean isSetProcessRegistration();
            
            /**
             * Sets the "ProcessRegistration" element
             */
            void setProcessRegistration(tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration processRegistration);
            
            /**
             * Appends and returns a new empty "ProcessRegistration" element
             */
            tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration addNewProcessRegistration();
            
            /**
             * Unsets the "ProcessRegistration" element
             */
            void unsetProcessRegistration();
            
            /**
             * An XML NewTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public interface NewTransform extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewTransform.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newtransformf20belemtype");
                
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
                 * Gets the "IssuerInstCode" element
                 */
                java.lang.String getIssuerInstCode();
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode();
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                void setIssuerInstCode(java.lang.String issuerInstCode);
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode);
                
                /**
                 * Gets the "RcvInstCode" element
                 */
                java.lang.String getRcvInstCode();
                
                /**
                 * Gets (as xml) the "RcvInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvInstCode();
                
                /**
                 * Sets the "RcvInstCode" element
                 */
                void setRcvInstCode(java.lang.String rcvInstCode);
                
                /**
                 * Sets (as xml) the "RcvInstCode" element
                 */
                void xsetRcvInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvInstCode);
                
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
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invsRegNo);
                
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
                 * Gets the "InvsTaxNo" element
                 */
                java.lang.String getInvsTaxNo();
                
                /**
                 * Gets (as xml) the "InvsTaxNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetInvsTaxNo();
                
                /**
                 * True if has "InvsTaxNo" element
                 */
                boolean isSetInvsTaxNo();
                
                /**
                 * Sets the "InvsTaxNo" element
                 */
                void setInvsTaxNo(java.lang.String invsTaxNo);
                
                /**
                 * Sets (as xml) the "InvsTaxNo" element
                 */
                void xsetInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber invsTaxNo);
                
                /**
                 * Unsets the "InvsTaxNo" element
                 */
                void unsetInvsTaxNo();
                
                /**
                 * Gets the "PurchasingCost" element
                 */
                java.math.BigDecimal getPurchasingCost();
                
                /**
                 * Gets (as xml) the "PurchasingCost" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetPurchasingCost();
                
                /**
                 * True if has "PurchasingCost" element
                 */
                boolean isSetPurchasingCost();
                
                /**
                 * Sets the "PurchasingCost" element
                 */
                void setPurchasingCost(java.math.BigDecimal purchasingCost);
                
                /**
                 * Sets (as xml) the "PurchasingCost" element
                 */
                void xsetPurchasingCost(tr.com.mkk.ksp.common.message.v0005.TLAmountType purchasingCost);
                
                /**
                 * Unsets the "PurchasingCost" element
                 */
                void unsetPurchasingCost();
                
                /**
                 * Gets the "PurchasingDate" element
                 */
                java.lang.String getPurchasingDate();
                
                /**
                 * Gets (as xml) the "PurchasingDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetPurchasingDate();
                
                /**
                 * True if has "PurchasingDate" element
                 */
                boolean isSetPurchasingDate();
                
                /**
                 * Sets the "PurchasingDate" element
                 */
                void setPurchasingDate(java.lang.String purchasingDate);
                
                /**
                 * Sets (as xml) the "PurchasingDate" element
                 */
                void xsetPurchasingDate(tr.com.mkk.ksp.common.message.v0005.DateType purchasingDate);
                
                /**
                 * Unsets the "PurchasingDate" element
                 */
                void unsetPurchasingDate();
                
                /**
                 * Gets the "TaxRate" element
                 */
                java.math.BigDecimal getTaxRate();
                
                /**
                 * Gets (as xml) the "TaxRate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RatioType xgetTaxRate();
                
                /**
                 * True if has "TaxRate" element
                 */
                boolean isSetTaxRate();
                
                /**
                 * Sets the "TaxRate" element
                 */
                void setTaxRate(java.math.BigDecimal taxRate);
                
                /**
                 * Sets (as xml) the "TaxRate" element
                 */
                void xsetTaxRate(tr.com.mkk.ksp.common.message.v0005.RatioType taxRate);
                
                /**
                 * Unsets the "TaxRate" element
                 */
                void unsetTaxRate();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform newInstance() {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ApproveTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public interface ApproveTransform extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ApproveTransform.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("approvetransform24feelemtype");
                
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
                 * Gets the "IssuerInstCode" element
                 */
                java.lang.String getIssuerInstCode();
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode();
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                void setIssuerInstCode(java.lang.String issuerInstCode);
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode);
                
                /**
                 * Gets the "UnknownShareRefNo" element
                 */
                java.lang.String getUnknownShareRefNo();
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo();
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                void setUnknownShareRefNo(java.lang.String unknownShareRefNo);
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform newInstance() {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ApproveTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelTransform(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelTransform extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelTransform.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceltransformc201elemtype");
                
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
                 * Gets the "IssuerInstCode" element
                 */
                java.lang.String getIssuerInstCode();
                
                /**
                 * Gets (as xml) the "IssuerInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerInstCode();
                
                /**
                 * Sets the "IssuerInstCode" element
                 */
                void setIssuerInstCode(java.lang.String issuerInstCode);
                
                /**
                 * Sets (as xml) the "IssuerInstCode" element
                 */
                void xsetIssuerInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerInstCode);
                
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
                 * Gets the "UnknownShareRefNo" element
                 */
                java.lang.String getUnknownShareRefNo();
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo();
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                void setUnknownShareRefNo(java.lang.String unknownShareRefNo);
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform newInstance() {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.CancelTransform) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessRegistration(@http://ksp.mkk.com.tr/unknownshare/message/unknownshare/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessRegistration extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessRegistration.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processregistration50b7elemtype");
                
                /**
                 * Gets the "UnknownShareRefNo" element
                 */
                java.lang.String getUnknownShareRefNo();
                
                /**
                 * Gets (as xml) the "UnknownShareRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType xgetUnknownShareRefNo();
                
                /**
                 * Sets the "UnknownShareRefNo" element
                 */
                void setUnknownShareRefNo(java.lang.String unknownShareRefNo);
                
                /**
                 * Sets (as xml) the "UnknownShareRefNo" element
                 */
                void xsetUnknownShareRefNo(tr.com.mkk.ksp.common.message.v0005.UnknownShareReferansNoType unknownShareRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration newInstance() {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.ProcessRegistration) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody newInstance() {
                  return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare newInstance() {
              return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument newInstance() {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
