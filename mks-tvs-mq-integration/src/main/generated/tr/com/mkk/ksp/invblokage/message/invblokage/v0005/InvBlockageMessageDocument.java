/*
 * An XML document type.
 * Localname: InvBlockageMessage
 * Namespace: http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005
 * Java type: tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.invblokage.message.invblokage.v0005;


/**
 * A document containing one InvBlockageMessage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005) element.
 *
 * This is a complex type.
 */
public interface InvBlockageMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvBlockageMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invblockagemessage5596doctype");
    
    /**
     * Gets the "InvBlockageMessage" element
     */
    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage getInvBlockageMessage();
    
    /**
     * Sets the "InvBlockageMessage" element
     */
    void setInvBlockageMessage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage invBlockageMessage);
    
    /**
     * Appends and returns a new empty "InvBlockageMessage" element
     */
    tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage addNewInvBlockageMessage();
    
    /**
     * An XML InvBlockageMessage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
     *
     * This is a complex type.
     */
    public interface InvBlockageMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvBlockageMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invblockagemessage8e76elemtype");
        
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
         * Gets the "InvBlockageBody" element
         */
        tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody getInvBlockageBody();
        
        /**
         * Sets the "InvBlockageBody" element
         */
        void setInvBlockageBody(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody invBlockageBody);
        
        /**
         * Appends and returns a new empty "InvBlockageBody" element
         */
        tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody addNewInvBlockageBody();
        
        /**
         * An XML InvBlockageBody(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
         *
         * This is a complex type.
         */
        public interface InvBlockageBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvBlockageBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("invblockagebody1025elemtype");
            
            /**
             * Gets the "PutBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage getPutBlockage();
            
            /**
             * True if has "PutBlockage" element
             */
            boolean isSetPutBlockage();
            
            /**
             * Sets the "PutBlockage" element
             */
            void setPutBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage putBlockage);
            
            /**
             * Appends and returns a new empty "PutBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage addNewPutBlockage();
            
            /**
             * Unsets the "PutBlockage" element
             */
            void unsetPutBlockage();
            
            /**
             * Gets the "AutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage getAutoBlockage();
            
            /**
             * True if has "AutoBlockage" element
             */
            boolean isSetAutoBlockage();
            
            /**
             * Sets the "AutoBlockage" element
             */
            void setAutoBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage autoBlockage);
            
            /**
             * Appends and returns a new empty "AutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage addNewAutoBlockage();
            
            /**
             * Unsets the "AutoBlockage" element
             */
            void unsetAutoBlockage();
            
            /**
             * Gets the "CancelAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage getCancelAutoBlockage();
            
            /**
             * True if has "CancelAutoBlockage" element
             */
            boolean isSetCancelAutoBlockage();
            
            /**
             * Sets the "CancelAutoBlockage" element
             */
            void setCancelAutoBlockage(tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage cancelAutoBlockage);
            
            /**
             * Appends and returns a new empty "CancelAutoBlockage" element
             */
            tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage addNewCancelAutoBlockage();
            
            /**
             * Unsets the "CancelAutoBlockage" element
             */
            void unsetCancelAutoBlockage();
            
            /**
             * An XML PutBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public interface PutBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PutBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("putblockageffb8elemtype");
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo);
                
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
                 * Gets the "BlockageClass" element
                 */
                java.lang.String getBlockageClass();
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass();
                
                /**
                 * Sets the "BlockageClass" element
                 */
                void setBlockageClass(java.lang.String blockageClass);
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass);
                
                /**
                 * Gets the "BlockageType" element
                 */
                java.lang.String getBlockageType();
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType();
                
                /**
                 * Sets the "BlockageType" element
                 */
                void setBlockageType(java.lang.String blockageType);
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType);
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * True if has "InstCode" element
                 */
                boolean isSetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Unsets the "InstCode" element
                 */
                void unsetInstCode();
                
                /**
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * True if has "MIC" element
                 */
                boolean isSetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Unsets the "MIC" element
                 */
                void unsetMIC();
                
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
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * True if has "SecAddDef" element
                 */
                boolean isSetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Unsets the "SecAddDef" element
                 */
                void unsetSecAddDef();
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * True if has "Amount" element
                 */
                boolean isSetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * Unsets the "Amount" element
                 */
                void unsetAmount();
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.PutBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML AutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public interface AutoBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AutoBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("autoblockage5aa8elemtype");
                
                /**
                 * Gets the "InvsRegNo" element
                 */
                java.lang.String getInvsRegNo();
                
                /**
                 * Gets (as xml) the "InvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetInvsRegNo();
                
                /**
                 * Sets the "InvsRegNo" element
                 */
                void setInvsRegNo(java.lang.String invsRegNo);
                
                /**
                 * Sets (as xml) the "InvsRegNo" element
                 */
                void xsetInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber invsRegNo);
                
                /**
                 * Gets the "BlockageClass" element
                 */
                java.lang.String getBlockageClass();
                
                /**
                 * Gets (as xml) the "BlockageClass" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass xgetBlockageClass();
                
                /**
                 * Sets the "BlockageClass" element
                 */
                void setBlockageClass(java.lang.String blockageClass);
                
                /**
                 * Sets (as xml) the "BlockageClass" element
                 */
                void xsetBlockageClass(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageClass blockageClass);
                
                /**
                 * Gets the "BlockageType" element
                 */
                java.lang.String getBlockageType();
                
                /**
                 * Gets (as xml) the "BlockageType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType xgetBlockageType();
                
                /**
                 * Sets the "BlockageType" element
                 */
                void setBlockageType(java.lang.String blockageType);
                
                /**
                 * Sets (as xml) the "BlockageType" element
                 */
                void xsetBlockageType(tr.com.mkk.ksp.common.message.v0005.InvestorBlockageType blockageType);
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCode();
                
                /**
                 * True if has "InstCode" element
                 */
                boolean isSetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Unsets the "InstCode" element
                 */
                void unsetInstCode();
                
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
                 * Gets the "MIC" element
                 */
                java.lang.String getMIC();
                
                /**
                 * Gets (as xml) the "MIC" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC();
                
                /**
                 * True if has "MIC" element
                 */
                boolean isSetMIC();
                
                /**
                 * Sets the "MIC" element
                 */
                void setMIC(java.lang.String mic);
                
                /**
                 * Sets (as xml) the "MIC" element
                 */
                void xsetMIC(tr.com.mkk.ksp.common.message.v0005.MICCode mic);
                
                /**
                 * Unsets the "MIC" element
                 */
                void unsetMIC();
                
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
                 * Gets the "SecAddDef" element
                 */
                java.lang.String getSecAddDef();
                
                /**
                 * Gets (as xml) the "SecAddDef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDef();
                
                /**
                 * True if has "SecAddDef" element
                 */
                boolean isSetSecAddDef();
                
                /**
                 * Sets the "SecAddDef" element
                 */
                void setSecAddDef(java.lang.String secAddDef);
                
                /**
                 * Sets (as xml) the "SecAddDef" element
                 */
                void xsetSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDef);
                
                /**
                 * Unsets the "SecAddDef" element
                 */
                void unsetSecAddDef();
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount();
                
                /**
                 * True if has "Amount" element
                 */
                boolean isSetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.AmountType amount);
                
                /**
                 * Unsets the "Amount" element
                 */
                void unsetAmount();
                
                /**
                 * Gets the "BlockageStartDate" element
                 */
                java.lang.String getBlockageStartDate();
                
                /**
                 * Gets (as xml) the "BlockageStartDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageStartDate();
                
                /**
                 * Sets the "BlockageStartDate" element
                 */
                void setBlockageStartDate(java.lang.String blockageStartDate);
                
                /**
                 * Sets (as xml) the "BlockageStartDate" element
                 */
                void xsetBlockageStartDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageStartDate);
                
                /**
                 * Gets the "BlockageEndDate" element
                 */
                java.lang.String getBlockageEndDate();
                
                /**
                 * Gets (as xml) the "BlockageEndDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBlockageEndDate();
                
                /**
                 * Sets the "BlockageEndDate" element
                 */
                void setBlockageEndDate(java.lang.String blockageEndDate);
                
                /**
                 * Sets (as xml) the "BlockageEndDate" element
                 */
                void xsetBlockageEndDate(tr.com.mkk.ksp.common.message.v0005.DateType blockageEndDate);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.AutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelAutoBlockage(@http://ksp.mkk.com.tr/invblokage/message/invblokage/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelAutoBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelAutoBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cancelautoblockageb3ceelemtype");
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                java.math.BigInteger getRelatedMsgId();
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId();
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                void setRelatedMsgId(java.math.BigInteger relatedMsgId);
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage newInstance() {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody.CancelAutoBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody newInstance() {
                  return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage.InvBlockageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage newInstance() {
              return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument.InvBlockageMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument newInstance() {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.invblokage.message.invblokage.v0005.InvBlockageMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
