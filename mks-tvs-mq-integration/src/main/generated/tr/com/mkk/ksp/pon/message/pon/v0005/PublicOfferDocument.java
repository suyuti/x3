/*
 * An XML document type.
 * Localname: PublicOffer
 * Namespace: http://ksp.mkk.com.tr/pon/message/pon/v0_005
 * Java type: tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.pon.message.pon.v0005;


/**
 * A document containing one PublicOffer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005) element.
 *
 * This is a complex type.
 */
public interface PublicOfferDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PublicOfferDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("publicofferb269doctype");
    
    /**
     * Gets the "PublicOffer" element
     */
    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer getPublicOffer();
    
    /**
     * Sets the "PublicOffer" element
     */
    void setPublicOffer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer publicOffer);
    
    /**
     * Appends and returns a new empty "PublicOffer" element
     */
    tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer addNewPublicOffer();
    
    /**
     * An XML PublicOffer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
     *
     * This is a complex type.
     */
    public interface PublicOffer extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PublicOffer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("publicoffer6d4aelemtype");
        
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
         * Gets the "PublicOfferBody" element
         */
        tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody getPublicOfferBody();
        
        /**
         * Sets the "PublicOfferBody" element
         */
        void setPublicOfferBody(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody publicOfferBody);
        
        /**
         * Appends and returns a new empty "PublicOfferBody" element
         */
        tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody addNewPublicOfferBody();
        
        /**
         * An XML PublicOfferBody(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
         *
         * This is a complex type.
         */
        public interface PublicOfferBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PublicOfferBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("publicofferbodyec69elemtype");
            
            /**
             * Gets the "NewNotification" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification getNewNotification();
            
            /**
             * True if has "NewNotification" element
             */
            boolean isSetNewNotification();
            
            /**
             * Sets the "NewNotification" element
             */
            void setNewNotification(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification newNotification);
            
            /**
             * Appends and returns a new empty "NewNotification" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification addNewNewNotification();
            
            /**
             * Unsets the "NewNotification" element
             */
            void unsetNewNotification();
            
            /**
             * Gets the "ProcessNotification" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification getProcessNotification();
            
            /**
             * True if has "ProcessNotification" element
             */
            boolean isSetProcessNotification();
            
            /**
             * Sets the "ProcessNotification" element
             */
            void setProcessNotification(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification processNotification);
            
            /**
             * Appends and returns a new empty "ProcessNotification" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification addNewProcessNotification();
            
            /**
             * Unsets the "ProcessNotification" element
             */
            void unsetProcessNotification();
            
            /**
             * Gets the "NewTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer getNewTransfer();
            
            /**
             * True if has "NewTransfer" element
             */
            boolean isSetNewTransfer();
            
            /**
             * Sets the "NewTransfer" element
             */
            void setNewTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer newTransfer);
            
            /**
             * Appends and returns a new empty "NewTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer addNewNewTransfer();
            
            /**
             * Unsets the "NewTransfer" element
             */
            void unsetNewTransfer();
            
            /**
             * Gets the "ProcessTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer getProcessTransfer();
            
            /**
             * True if has "ProcessTransfer" element
             */
            boolean isSetProcessTransfer();
            
            /**
             * Sets the "ProcessTransfer" element
             */
            void setProcessTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer processTransfer);
            
            /**
             * Appends and returns a new empty "ProcessTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer addNewProcessTransfer();
            
            /**
             * Unsets the "ProcessTransfer" element
             */
            void unsetProcessTransfer();
            
            /**
             * Gets the "CancelTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer getCancelTransfer();
            
            /**
             * True if has "CancelTransfer" element
             */
            boolean isSetCancelTransfer();
            
            /**
             * Sets the "CancelTransfer" element
             */
            void setCancelTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer cancelTransfer);
            
            /**
             * Appends and returns a new empty "CancelTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer addNewCancelTransfer();
            
            /**
             * Unsets the "CancelTransfer" element
             */
            void unsetCancelTransfer();
            
            /**
             * Gets the "ProcessCancelTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer getProcessCancelTransfer();
            
            /**
             * True if has "ProcessCancelTransfer" element
             */
            boolean isSetProcessCancelTransfer();
            
            /**
             * Sets the "ProcessCancelTransfer" element
             */
            void setProcessCancelTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer processCancelTransfer);
            
            /**
             * Appends and returns a new empty "ProcessCancelTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer addNewProcessCancelTransfer();
            
            /**
             * Unsets the "ProcessCancelTransfer" element
             */
            void unsetProcessCancelTransfer();
            
            /**
             * Gets the "UnknownAccTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer getUnknownAccTransfer();
            
            /**
             * True if has "UnknownAccTransfer" element
             */
            boolean isSetUnknownAccTransfer();
            
            /**
             * Sets the "UnknownAccTransfer" element
             */
            void setUnknownAccTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer unknownAccTransfer);
            
            /**
             * Appends and returns a new empty "UnknownAccTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer addNewUnknownAccTransfer();
            
            /**
             * Unsets the "UnknownAccTransfer" element
             */
            void unsetUnknownAccTransfer();
            
            /**
             * Gets the "ProcessUnknownAccTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer getProcessUnknownAccTransfer();
            
            /**
             * True if has "ProcessUnknownAccTransfer" element
             */
            boolean isSetProcessUnknownAccTransfer();
            
            /**
             * Sets the "ProcessUnknownAccTransfer" element
             */
            void setProcessUnknownAccTransfer(tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer processUnknownAccTransfer);
            
            /**
             * Appends and returns a new empty "ProcessUnknownAccTransfer" element
             */
            tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer addNewProcessUnknownAccTransfer();
            
            /**
             * Unsets the "ProcessUnknownAccTransfer" element
             */
            void unsetProcessUnknownAccTransfer();
            
            /**
             * An XML NewNotification(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface NewNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newnotification7f12elemtype");
                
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
                 * Gets the "ProcessDate" element
                 */
                java.lang.String getProcessDate();
                
                /**
                 * Gets (as xml) the "ProcessDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetProcessDate();
                
                /**
                 * Sets the "ProcessDate" element
                 */
                void setProcessDate(java.lang.String processDate);
                
                /**
                 * Sets (as xml) the "ProcessDate" element
                 */
                void xsetProcessDate(tr.com.mkk.ksp.common.message.v0005.DateType processDate);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessNotification(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processnotification2b63elemtype");
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                java.lang.String getPublicOfferRefNo();
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo();
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                void setPublicOfferRefNo(java.lang.String publicOfferRefNo);
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface NewTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newtransfer2c12elemtype");
                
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
                 * Gets the "ForMemberCode" element
                 */
                java.lang.String getForMemberCode();
                
                /**
                 * Gets (as xml) the "ForMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberCode();
                
                /**
                 * Sets the "ForMemberCode" element
                 */
                void setForMemberCode(java.lang.String forMemberCode);
                
                /**
                 * Sets (as xml) the "ForMemberCode" element
                 */
                void xsetForMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMemberCode);
                
                /**
                 * Gets the "ForInvsAccNo" element
                 */
                java.lang.String getForInvsAccNo();
                
                /**
                 * Gets (as xml) the "ForInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetForInvsAccNo();
                
                /**
                 * Sets the "ForInvsAccNo" element
                 */
                void setForInvsAccNo(java.lang.String forInvsAccNo);
                
                /**
                 * Sets (as xml) the "ForInvsAccNo" element
                 */
                void xsetForInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber forInvsAccNo);
                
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
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.NewTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processtransfera8e3elemtype");
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                java.lang.String getPublicOfferRefNo();
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo();
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                void setPublicOfferRefNo(java.lang.String publicOfferRefNo);
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceltransfer5888elemtype");
                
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
                 * Gets the "ForMemberCode" element
                 */
                java.lang.String getForMemberCode();
                
                /**
                 * Gets (as xml) the "ForMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberCode();
                
                /**
                 * Sets the "ForMemberCode" element
                 */
                void setForMemberCode(java.lang.String forMemberCode);
                
                /**
                 * Sets (as xml) the "ForMemberCode" element
                 */
                void xsetForMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMemberCode);
                
                /**
                 * Gets the "ForInvsAccNo" element
                 */
                java.lang.String getForInvsAccNo();
                
                /**
                 * Gets (as xml) the "ForInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetForInvsAccNo();
                
                /**
                 * Sets the "ForInvsAccNo" element
                 */
                void setForInvsAccNo(java.lang.String forInvsAccNo);
                
                /**
                 * Sets (as xml) the "ForInvsAccNo" element
                 */
                void xsetForInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber forInvsAccNo);
                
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
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessCancelTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessCancelTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessCancelTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processcanceltransfer3549elemtype");
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                java.lang.String getPublicOfferRefNo();
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo();
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                void setPublicOfferRefNo(java.lang.String publicOfferRefNo);
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML UnknownAccTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface UnknownAccTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UnknownAccTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("unknownacctransferee0belemtype");
                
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
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.UnknownAccTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessUnknownAccTransfer(@http://ksp.mkk.com.tr/pon/message/pon/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessUnknownAccTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessUnknownAccTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processunknownacctransfer824celemtype");
                
                /**
                 * Gets the "PublicOfferRefNo" element
                 */
                java.lang.String getPublicOfferRefNo();
                
                /**
                 * Gets (as xml) the "PublicOfferRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType xgetPublicOfferRefNo();
                
                /**
                 * Sets the "PublicOfferRefNo" element
                 */
                void setPublicOfferRefNo(java.lang.String publicOfferRefNo);
                
                /**
                 * Sets (as xml) the "PublicOfferRefNo" element
                 */
                void xsetPublicOfferRefNo(tr.com.mkk.ksp.common.message.v0005.PublicOfferReferansNoType publicOfferRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer newInstance() {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessUnknownAccTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody newInstance() {
                  return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer newInstance() {
              return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument newInstance() {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
