/*
 * An XML document type.
 * Localname: OSBAMessage
 * Namespace: http://ksp.mkk.com.tr/transfer/message/OI/v0_005
 * Java type: tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.oi.v0005;


/**
 * A document containing one OSBAMessage(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005) element.
 *
 * This is a complex type.
 */
public interface OSBAMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBAMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbamessage2819doctype");
    
    /**
     * Gets the "OSBAMessage" element
     */
    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage getOSBAMessage();
    
    /**
     * Sets the "OSBAMessage" element
     */
    void setOSBAMessage(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage osbaMessage);
    
    /**
     * Appends and returns a new empty "OSBAMessage" element
     */
    tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage addNewOSBAMessage();
    
    /**
     * An XML OSBAMessage(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
     *
     * This is a complex type.
     */
    public interface OSBAMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBAMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbamessage9449elemtype");
        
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
         * Gets the "OSBABody" element
         */
        tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody getOSBABody();
        
        /**
         * Sets the "OSBABody" element
         */
        void setOSBABody(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody osbaBody);
        
        /**
         * Appends and returns a new empty "OSBABody" element
         */
        tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody addNewOSBABody();
        
        /**
         * An XML OSBABody(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
         *
         * This is a complex type.
         */
        public interface OSBABody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBABody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbabody27e8elemtype");
            
            /**
             * Gets array of all "OSBARefund" elements
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[] getOSBARefundArray();
            
            /**
             * Gets ith "OSBARefund" element
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund getOSBARefundArray(int i);
            
            /**
             * Returns number of "OSBARefund" element
             */
            int sizeOfOSBARefundArray();
            
            /**
             * Sets array of all "OSBARefund" element
             */
            void setOSBARefundArray(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund[] osbaRefundArray);
            
            /**
             * Sets ith "OSBARefund" element
             */
            void setOSBARefundArray(int i, tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund osbaRefund);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "OSBARefund" element
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund insertNewOSBARefund(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "OSBARefund" element
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund addNewOSBARefund();
            
            /**
             * Removes the ith "OSBARefund" element
             */
            void removeOSBARefund(int i);
            
            /**
             * Gets the "RepoNetCSV" element
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV getRepoNetCSV();
            
            /**
             * True if has "RepoNetCSV" element
             */
            boolean isSetRepoNetCSV();
            
            /**
             * Sets the "RepoNetCSV" element
             */
            void setRepoNetCSV(tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV repoNetCSV);
            
            /**
             * Appends and returns a new empty "RepoNetCSV" element
             */
            tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV addNewRepoNetCSV();
            
            /**
             * Unsets the "RepoNetCSV" element
             */
            void unsetRepoNetCSV();
            
            /**
             * An XML OSBARefund(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
             *
             * This is a complex type.
             */
            public interface OSBARefund extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBARefund.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbarefund53ffelemtype");
                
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
                 * Gets the "TransferDate" element
                 */
                java.lang.String getTransferDate();
                
                /**
                 * Gets (as xml) the "TransferDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTransferDate();
                
                /**
                 * Sets the "TransferDate" element
                 */
                void setTransferDate(java.lang.String transferDate);
                
                /**
                 * Sets (as xml) the "TransferDate" element
                 */
                void xsetTransferDate(tr.com.mkk.ksp.common.message.v0005.DateType transferDate);
                
                /**
                 * Gets the "OSBAOpType" element
                 */
                java.lang.String getOSBAOpType();
                
                /**
                 * Gets (as xml) the "OSBAOpType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.OSBAOpType xgetOSBAOpType();
                
                /**
                 * Sets the "OSBAOpType" element
                 */
                void setOSBAOpType(java.lang.String osbaOpType);
                
                /**
                 * Sets (as xml) the "OSBAOpType" element
                 */
                void xsetOSBAOpType(tr.com.mkk.ksp.common.message.v0005.OSBAOpType osbaOpType);
                
                /**
                 * Gets the "InvestmentFundCHMbrCode" element
                 */
                java.lang.String getInvestmentFundCHMbrCode();
                
                /**
                 * Gets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CHMemberCode xgetInvestmentFundCHMbrCode();
                
                /**
                 * True if has "InvestmentFundCHMbrCode" element
                 */
                boolean isSetInvestmentFundCHMbrCode();
                
                /**
                 * Sets the "InvestmentFundCHMbrCode" element
                 */
                void setInvestmentFundCHMbrCode(java.lang.String investmentFundCHMbrCode);
                
                /**
                 * Sets (as xml) the "InvestmentFundCHMbrCode" element
                 */
                void xsetInvestmentFundCHMbrCode(tr.com.mkk.ksp.common.message.v0005.CHMemberCode investmentFundCHMbrCode);
                
                /**
                 * Unsets the "InvestmentFundCHMbrCode" element
                 */
                void unsetInvestmentFundCHMbrCode();
                
                /**
                 * Gets the "SendInstCode" element
                 */
                java.lang.String getSendInstCode();
                
                /**
                 * Gets (as xml) the "SendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendInstCode();
                
                /**
                 * Sets the "SendInstCode" element
                 */
                void setSendInstCode(java.lang.String sendInstCode);
                
                /**
                 * Sets (as xml) the "SendInstCode" element
                 */
                void xsetSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendInstCode);
                
                /**
                 * Gets the "SendInvsAccNo" element
                 */
                java.lang.String getSendInvsAccNo();
                
                /**
                 * Gets (as xml) the "SendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetSendInvsAccNo();
                
                /**
                 * Sets the "SendInvsAccNo" element
                 */
                void setSendInvsAccNo(java.lang.String sendInvsAccNo);
                
                /**
                 * Sets (as xml) the "SendInvsAccNo" element
                 */
                void xsetSendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber sendInvsAccNo);
                
                /**
                 * Gets the "SendInvsSubAccNo" element
                 */
                java.lang.String getSendInvsSubAccNo();
                
                /**
                 * Gets (as xml) the "SendInvsSubAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSendInvsSubAccNo();
                
                /**
                 * Sets the "SendInvsSubAccNo" element
                 */
                void setSendInvsSubAccNo(java.lang.String sendInvsSubAccNo);
                
                /**
                 * Sets (as xml) the "SendInvsSubAccNo" element
                 */
                void xsetSendInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode sendInvsSubAccNo);
                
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
                 * Gets the "RcvInvsAccNo" element
                 */
                java.lang.String getRcvInvsAccNo();
                
                /**
                 * Gets (as xml) the "RcvInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo();
                
                /**
                 * Sets the "RcvInvsAccNo" element
                 */
                void setRcvInvsAccNo(java.lang.String rcvInvsAccNo);
                
                /**
                 * Sets (as xml) the "RcvInvsAccNo" element
                 */
                void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo);
                
                /**
                 * Gets the "RcvInvsSubAccNo" element
                 */
                java.lang.String getRcvInvsSubAccNo();
                
                /**
                 * Gets (as xml) the "RcvInvsSubAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo();
                
                /**
                 * Sets the "RcvInvsSubAccNo" element
                 */
                void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo);
                
                /**
                 * Sets (as xml) the "RcvInvsSubAccNo" element
                 */
                void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo);
                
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
                    public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund newInstance() {
                      return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.OSBARefund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RepoNetCSV(@http://ksp.mkk.com.tr/transfer/message/OI/v0_005).
             *
             * This is a complex type.
             */
            public interface RepoNetCSV extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RepoNetCSV.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("reponetcsvc6dfelemtype");
                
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
                 * Gets the "TradeCSVSection" element
                 */
                java.lang.String getTradeCSVSection();
                
                /**
                 * Gets (as xml) the "TradeCSVSection" element
                 */
                org.apache.xmlbeans.XmlString xgetTradeCSVSection();
                
                /**
                 * Sets the "TradeCSVSection" element
                 */
                void setTradeCSVSection(java.lang.String tradeCSVSection);
                
                /**
                 * Sets (as xml) the "TradeCSVSection" element
                 */
                void xsetTradeCSVSection(org.apache.xmlbeans.XmlString tradeCSVSection);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV newInstance() {
                      return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody.RepoNetCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage.OSBABody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage newInstance() {
              return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument.OSBAMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument newInstance() {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.oi.v0005.OSBAMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
