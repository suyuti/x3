/*
 * An XML document type.
 * Localname: RightIssue
 * Namespace: http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005
 * Java type: tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.rightusing.message.rightusing.v0005;


/**
 * A document containing one RightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005) element.
 *
 * This is a complex type.
 */
public interface RightIssueDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightIssueDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightissue7afddoctype");
    
    /**
     * Gets the "RightIssue" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue getRightIssue();
    
    /**
     * Sets the "RightIssue" element
     */
    void setRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue rightIssue);
    
    /**
     * Appends and returns a new empty "RightIssue" element
     */
    tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue addNewRightIssue();
    
    /**
     * An XML RightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
     *
     * This is a complex type.
     */
    public interface RightIssue extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightIssue.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightissue38d6elemtype");
        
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
         * Gets the "RightIssueBody" element
         */
        tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody getRightIssueBody();
        
        /**
         * Sets the "RightIssueBody" element
         */
        void setRightIssueBody(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody rightIssueBody);
        
        /**
         * Appends and returns a new empty "RightIssueBody" element
         */
        tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody addNewRightIssueBody();
        
        /**
         * An XML RightIssueBody(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
         *
         * This is a complex type.
         */
        public interface RightIssueBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightIssueBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightissuebody559belemtype");
            
            /**
             * Gets the "GetRightIssue" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue getGetRightIssue();
            
            /**
             * True if has "GetRightIssue" element
             */
            boolean isSetGetRightIssue();
            
            /**
             * Sets the "GetRightIssue" element
             */
            void setGetRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue getRightIssue);
            
            /**
             * Appends and returns a new empty "GetRightIssue" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue addNewGetRightIssue();
            
            /**
             * Unsets the "GetRightIssue" element
             */
            void unsetGetRightIssue();
            
            /**
             * Gets the "ProcessGetRightIssue" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue getProcessGetRightIssue();
            
            /**
             * True if has "ProcessGetRightIssue" element
             */
            boolean isSetProcessGetRightIssue();
            
            /**
             * Sets the "ProcessGetRightIssue" element
             */
            void setProcessGetRightIssue(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue processGetRightIssue);
            
            /**
             * Appends and returns a new empty "ProcessGetRightIssue" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue addNewProcessGetRightIssue();
            
            /**
             * Unsets the "ProcessGetRightIssue" element
             */
            void unsetProcessGetRightIssue();
            
            /**
             * Gets the "PassDeductionCancel" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel getPassDeductionCancel();
            
            /**
             * True if has "PassDeductionCancel" element
             */
            boolean isSetPassDeductionCancel();
            
            /**
             * Sets the "PassDeductionCancel" element
             */
            void setPassDeductionCancel(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel passDeductionCancel);
            
            /**
             * Appends and returns a new empty "PassDeductionCancel" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel addNewPassDeductionCancel();
            
            /**
             * Unsets the "PassDeductionCancel" element
             */
            void unsetPassDeductionCancel();
            
            /**
             * Gets the "PassDeduction" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction getPassDeduction();
            
            /**
             * True if has "PassDeduction" element
             */
            boolean isSetPassDeduction();
            
            /**
             * Sets the "PassDeduction" element
             */
            void setPassDeduction(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction passDeduction);
            
            /**
             * Appends and returns a new empty "PassDeduction" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction addNewPassDeduction();
            
            /**
             * Unsets the "PassDeduction" element
             */
            void unsetPassDeduction();
            
            /**
             * Gets the "EarlyDividendRequest" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest getEarlyDividendRequest();
            
            /**
             * True if has "EarlyDividendRequest" element
             */
            boolean isSetEarlyDividendRequest();
            
            /**
             * Sets the "EarlyDividendRequest" element
             */
            void setEarlyDividendRequest(tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest earlyDividendRequest);
            
            /**
             * Appends and returns a new empty "EarlyDividendRequest" element
             */
            tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest addNewEarlyDividendRequest();
            
            /**
             * Unsets the "EarlyDividendRequest" element
             */
            void unsetEarlyDividendRequest();
            
            /**
             * An XML GetRightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public interface GetRightIssue extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetRightIssue.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("getrightissue9cbaelemtype");
                
                /**
                 * Gets the "GetRightIssueRefNo" element
                 */
                java.lang.String getGetRightIssueRefNo();
                
                /**
                 * Gets (as xml) the "GetRightIssueRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetGetRightIssueRefNo();
                
                /**
                 * True if has "GetRightIssueRefNo" element
                 */
                boolean isSetGetRightIssueRefNo();
                
                /**
                 * Sets the "GetRightIssueRefNo" element
                 */
                void setGetRightIssueRefNo(java.lang.String getRightIssueRefNo);
                
                /**
                 * Sets (as xml) the "GetRightIssueRefNo" element
                 */
                void xsetGetRightIssueRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType getRightIssueRefNo);
                
                /**
                 * Unsets the "GetRightIssueRefNo" element
                 */
                void unsetGetRightIssueRefNo();
                
                /**
                 * Gets the "MbrCode" element
                 */
                java.lang.String getMbrCode();
                
                /**
                 * Gets (as xml) the "MbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode();
                
                /**
                 * Sets the "MbrCode" element
                 */
                void setMbrCode(java.lang.String mbrCode);
                
                /**
                 * Sets (as xml) the "MbrCode" element
                 */
                void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode);
                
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
                 * Gets the "SendInstCode" element
                 */
                java.lang.String getSendInstCode();
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode();
                
                /**
                 * True if has "SendInstCode" element
                 */
                boolean isSetSendInstCode();
                
                /**
                 * Sets the "SendInstCode" element
                 */
                void setSendInstCode(java.lang.String sendInstCode);
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode);
                
                /**
                 * Unsets the "SendInstCode" element
                 */
                void unsetSendInstCode();
                
                /**
                 * Gets the "PLAccNo" element
                 */
                java.lang.String getPLAccNo();
                
                /**
                 * Gets (as xml) the "PLAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLAccNo();
                
                /**
                 * True if has "PLAccNo" element
                 */
                boolean isSetPLAccNo();
                
                /**
                 * Sets the "PLAccNo" element
                 */
                void setPLAccNo(java.lang.String plAccNo);
                
                /**
                 * Sets (as xml) the "PLAccNo" element
                 */
                void xsetPLAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plAccNo);
                
                /**
                 * Unsets the "PLAccNo" element
                 */
                void unsetPLAccNo();
                
                /**
                 * Gets the "PLReason" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                
                /**
                 * Gets (as xml) the "PLReason" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                
                /**
                 * True if has "PLReason" element
                 */
                boolean isSetPLReason();
                
                /**
                 * Sets the "PLReason" element
                 */
                void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                
                /**
                 * Sets (as xml) the "PLReason" element
                 */
                void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                
                /**
                 * Unsets the "PLReason" element
                 */
                void unsetPLReason();
                
                /**
                 * Gets the "PLRef" element
                 */
                java.lang.String getPLRef();
                
                /**
                 * Gets (as xml) the "PLRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef();
                
                /**
                 * True if has "PLRef" element
                 */
                boolean isSetPLRef();
                
                /**
                 * Sets the "PLRef" element
                 */
                void setPLRef(java.lang.String plRef);
                
                /**
                 * Sets (as xml) the "PLRef" element
                 */
                void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef);
                
                /**
                 * Unsets the "PLRef" element
                 */
                void unsetPLRef();
                
                /**
                 * Gets the "PLReceiverAccNo" element
                 */
                java.lang.String getPLReceiverAccNo();
                
                /**
                 * Gets (as xml) the "PLReceiverAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLReceiverAccNo();
                
                /**
                 * True if has "PLReceiverAccNo" element
                 */
                boolean isSetPLReceiverAccNo();
                
                /**
                 * Sets the "PLReceiverAccNo" element
                 */
                void setPLReceiverAccNo(java.lang.String plReceiverAccNo);
                
                /**
                 * Sets (as xml) the "PLReceiverAccNo" element
                 */
                void xsetPLReceiverAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plReceiverAccNo);
                
                /**
                 * Unsets the "PLReceiverAccNo" element
                 */
                void unsetPLReceiverAccNo();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.GetRightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessGetRightIssue(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessGetRightIssue extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessGetRightIssue.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processgetrightissue3c3belemtype");
                
                /**
                 * Gets the "GetRightIssueRefNo" element
                 */
                java.lang.String getGetRightIssueRefNo();
                
                /**
                 * Gets (as xml) the "GetRightIssueRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetGetRightIssueRefNo();
                
                /**
                 * Sets the "GetRightIssueRefNo" element
                 */
                void setGetRightIssueRefNo(java.lang.String getRightIssueRefNo);
                
                /**
                 * Sets (as xml) the "GetRightIssueRefNo" element
                 */
                void xsetGetRightIssueRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType getRightIssueRefNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.ProcessGetRightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PassDeductionCancel(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public interface PassDeductionCancel extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PassDeductionCancel.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("passdeductioncancelfd55elemtype");
                
                /**
                 * Gets the "RefNo" element
                 */
                java.lang.String getRefNo();
                
                /**
                 * Gets (as xml) the "RefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetRefNo();
                
                /**
                 * Sets the "RefNo" element
                 */
                void setRefNo(java.lang.String refNo);
                
                /**
                 * Sets (as xml) the "RefNo" element
                 */
                void xsetRefNo(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType refNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeductionCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PassDeduction(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public interface PassDeduction extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PassDeduction.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("passdeduction5b3belemtype");
                
                /**
                 * Gets the "MbrCode" element
                 */
                java.lang.String getMbrCode();
                
                /**
                 * Gets (as xml) the "MbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode();
                
                /**
                 * Sets the "MbrCode" element
                 */
                void setMbrCode(java.lang.String mbrCode);
                
                /**
                 * Sets (as xml) the "MbrCode" element
                 */
                void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.PassDeduction) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML EarlyDividendRequest(@http://ksp.mkk.com.tr/rightusing/message/rightusing/v0_005).
             *
             * This is a complex type.
             */
            public interface EarlyDividendRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EarlyDividendRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("earlydividendrequest3954elemtype");
                
                /**
                 * Gets the "MbrCode" element
                 */
                java.lang.String getMbrCode();
                
                /**
                 * Gets (as xml) the "MbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMbrCode();
                
                /**
                 * Sets the "MbrCode" element
                 */
                void setMbrCode(java.lang.String mbrCode);
                
                /**
                 * Sets (as xml) the "MbrCode" element
                 */
                void xsetMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode mbrCode);
                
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
                 * Gets the "OpType" element
                 */
                java.lang.String getOpType();
                
                /**
                 * Gets (as xml) the "OpType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.OperationType xgetOpType();
                
                /**
                 * Sets the "OpType" element
                 */
                void setOpType(java.lang.String opType);
                
                /**
                 * Sets (as xml) the "OpType" element
                 */
                void xsetOpType(tr.com.mkk.ksp.common.message.v0005.OperationType opType);
                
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
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest newInstance() {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody.EarlyDividendRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody newInstance() {
                  return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue.RightIssueBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue newInstance() {
              return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument.RightIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument newInstance() {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.rightusing.message.rightusing.v0005.RightIssueDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
