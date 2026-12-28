/*
 * An XML document type.
 * Localname: TradeMessage
 * Namespace: http://ksp.mkk.com.tr/trade/message/AS/v0_005
 * Java type: tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.trade.message.as.v0005;


/**
 * A document containing one TradeMessage(@http://ksp.mkk.com.tr/trade/message/AS/v0_005) element.
 *
 * This is a complex type.
 */
public interface TradeMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("trademessaged70bdoctype");
    
    /**
     * Gets the "TradeMessage" element
     */
    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage getTradeMessage();
    
    /**
     * Sets the "TradeMessage" element
     */
    void setTradeMessage(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage tradeMessage);
    
    /**
     * Appends and returns a new empty "TradeMessage" element
     */
    tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage addNewTradeMessage();
    
    /**
     * An XML TradeMessage(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
     *
     * This is a complex type.
     */
    public interface TradeMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("trademessage98acelemtype");
        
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
         * Gets the "TradeMessageBody" element
         */
        tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody getTradeMessageBody();
        
        /**
         * Sets the "TradeMessageBody" element
         */
        void setTradeMessageBody(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody tradeMessageBody);
        
        /**
         * Appends and returns a new empty "TradeMessageBody" element
         */
        tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody addNewTradeMessageBody();
        
        /**
         * An XML TradeMessageBody(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
         *
         * This is a complex type.
         */
        public interface TradeMessageBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeMessageBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("trademessagebodyb62delemtype");
            
            /**
             * Gets the "CustodianTrade" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade getCustodianTrade();
            
            /**
             * True if has "CustodianTrade" element
             */
            boolean isSetCustodianTrade();
            
            /**
             * Sets the "CustodianTrade" element
             */
            void setCustodianTrade(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade custodianTrade);
            
            /**
             * Appends and returns a new empty "CustodianTrade" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade addNewCustodianTrade();
            
            /**
             * Unsets the "CustodianTrade" element
             */
            void unsetCustodianTrade();
            
            /**
             * Gets array of all "ConfirmTradeInstructionOrder" elements
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[] getConfirmTradeInstructionOrderArray();
            
            /**
             * Gets ith "ConfirmTradeInstructionOrder" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder getConfirmTradeInstructionOrderArray(int i);
            
            /**
             * Returns number of "ConfirmTradeInstructionOrder" element
             */
            int sizeOfConfirmTradeInstructionOrderArray();
            
            /**
             * Sets array of all "ConfirmTradeInstructionOrder" element
             */
            void setConfirmTradeInstructionOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder[] confirmTradeInstructionOrderArray);
            
            /**
             * Sets ith "ConfirmTradeInstructionOrder" element
             */
            void setConfirmTradeInstructionOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder confirmTradeInstructionOrder);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ConfirmTradeInstructionOrder" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder insertNewConfirmTradeInstructionOrder(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ConfirmTradeInstructionOrder" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder addNewConfirmTradeInstructionOrder();
            
            /**
             * Removes the ith "ConfirmTradeInstructionOrder" element
             */
            void removeConfirmTradeInstructionOrder(int i);
            
            /**
             * Gets the "IICIAutoTransfer" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer getIICIAutoTransfer();
            
            /**
             * True if has "IICIAutoTransfer" element
             */
            boolean isSetIICIAutoTransfer();
            
            /**
             * Sets the "IICIAutoTransfer" element
             */
            void setIICIAutoTransfer(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer iiciAutoTransfer);
            
            /**
             * Appends and returns a new empty "IICIAutoTransfer" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer addNewIICIAutoTransfer();
            
            /**
             * Unsets the "IICIAutoTransfer" element
             */
            void unsetIICIAutoTransfer();
            
            /**
             * Gets the "TradeNetCorrectionCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV getTradeNetCorrectionCSV();
            
            /**
             * True if has "TradeNetCorrectionCSV" element
             */
            boolean isSetTradeNetCorrectionCSV();
            
            /**
             * Sets the "TradeNetCorrectionCSV" element
             */
            void setTradeNetCorrectionCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV tradeNetCorrectionCSV);
            
            /**
             * Appends and returns a new empty "TradeNetCorrectionCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV addNewTradeNetCorrectionCSV();
            
            /**
             * Unsets the "TradeNetCorrectionCSV" element
             */
            void unsetTradeNetCorrectionCSV();
            
            /**
             * Gets the "PoolToDefault" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault getPoolToDefault();
            
            /**
             * True if has "PoolToDefault" element
             */
            boolean isSetPoolToDefault();
            
            /**
             * Sets the "PoolToDefault" element
             */
            void setPoolToDefault(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault poolToDefault);
            
            /**
             * Appends and returns a new empty "PoolToDefault" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault addNewPoolToDefault();
            
            /**
             * Unsets the "PoolToDefault" element
             */
            void unsetPoolToDefault();
            
            /**
             * Gets the "ReturnDebitClearing" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing getReturnDebitClearing();
            
            /**
             * True if has "ReturnDebitClearing" element
             */
            boolean isSetReturnDebitClearing();
            
            /**
             * Sets the "ReturnDebitClearing" element
             */
            void setReturnDebitClearing(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing returnDebitClearing);
            
            /**
             * Appends and returns a new empty "ReturnDebitClearing" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing addNewReturnDebitClearing();
            
            /**
             * Unsets the "ReturnDebitClearing" element
             */
            void unsetReturnDebitClearing();
            
            /**
             * Gets the "TradeNetCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV getTradeNetCSV();
            
            /**
             * True if has "TradeNetCSV" element
             */
            boolean isSetTradeNetCSV();
            
            /**
             * Sets the "TradeNetCSV" element
             */
            void setTradeNetCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV tradeNetCSV);
            
            /**
             * Appends and returns a new empty "TradeNetCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV addNewTradeNetCSV();
            
            /**
             * Unsets the "TradeNetCSV" element
             */
            void unsetTradeNetCSV();
            
            /**
             * Gets the "CreditDistribution" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution getCreditDistribution();
            
            /**
             * True if has "CreditDistribution" element
             */
            boolean isSetCreditDistribution();
            
            /**
             * Sets the "CreditDistribution" element
             */
            void setCreditDistribution(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution creditDistribution);
            
            /**
             * Appends and returns a new empty "CreditDistribution" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution addNewCreditDistribution();
            
            /**
             * Unsets the "CreditDistribution" element
             */
            void unsetCreditDistribution();
            
            /**
             * Gets the "CreditDistributionCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV getCreditDistributionCSV();
            
            /**
             * True if has "CreditDistributionCSV" element
             */
            boolean isSetCreditDistributionCSV();
            
            /**
             * Sets the "CreditDistributionCSV" element
             */
            void setCreditDistributionCSV(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV creditDistributionCSV);
            
            /**
             * Appends and returns a new empty "CreditDistributionCSV" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV addNewCreditDistributionCSV();
            
            /**
             * Unsets the "CreditDistributionCSV" element
             */
            void unsetCreditDistributionCSV();
            
            /**
             * Gets the "VIPAccountControl" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl getVIPAccountControl();
            
            /**
             * True if has "VIPAccountControl" element
             */
            boolean isSetVIPAccountControl();
            
            /**
             * Sets the "VIPAccountControl" element
             */
            void setVIPAccountControl(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl vipAccountControl);
            
            /**
             * Appends and returns a new empty "VIPAccountControl" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl addNewVIPAccountControl();
            
            /**
             * Unsets the "VIPAccountControl" element
             */
            void unsetVIPAccountControl();
            
            /**
             * Gets array of all "OSBARefund" elements
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[] getOSBARefundArray();
            
            /**
             * Gets ith "OSBARefund" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund getOSBARefundArray(int i);
            
            /**
             * Returns number of "OSBARefund" element
             */
            int sizeOfOSBARefundArray();
            
            /**
             * Sets array of all "OSBARefund" element
             */
            void setOSBARefundArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund[] osbaRefundArray);
            
            /**
             * Sets ith "OSBARefund" element
             */
            void setOSBARefundArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund osbaRefund);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "OSBARefund" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund insertNewOSBARefund(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "OSBARefund" element
             */
            tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund addNewOSBARefund();
            
            /**
             * Removes the ith "OSBARefund" element
             */
            void removeOSBARefund(int i);
            
            /**
             * An XML CustodianTrade(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface CustodianTrade extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CustodianTrade.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("custodiantrade6d1belemtype");
                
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
                 * Gets the "RelatedMsgId" element
                 */
                java.math.BigInteger getRelatedMsgId();
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetRelatedMsgId();
                
                /**
                 * True if has "RelatedMsgId" element
                 */
                boolean isSetRelatedMsgId();
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                void setRelatedMsgId(java.math.BigInteger relatedMsgId);
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.MessageId relatedMsgId);
                
                /**
                 * Unsets the "RelatedMsgId" element
                 */
                void unsetRelatedMsgId();
                
                /**
                 * Gets array of all "TradeOrder" elements
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[] getTradeOrderArray();
                
                /**
                 * Gets ith "TradeOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder getTradeOrderArray(int i);
                
                /**
                 * Returns number of "TradeOrder" element
                 */
                int sizeOfTradeOrderArray();
                
                /**
                 * Sets array of all "TradeOrder" element
                 */
                void setTradeOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder[] tradeOrderArray);
                
                /**
                 * Sets ith "TradeOrder" element
                 */
                void setTradeOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder tradeOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TradeOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder insertNewTradeOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TradeOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder addNewTradeOrder();
                
                /**
                 * Removes the ith "TradeOrder" element
                 */
                void removeTradeOrder(int i);
                
                /**
                 * An XML TradeOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface TradeOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradeorderc421elemtype");
                    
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
                     * Gets the "CsdMbrCode" element
                     */
                    java.lang.String getCsdMbrCode();
                    
                    /**
                     * Gets (as xml) the "CsdMbrCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdMbrCode();
                    
                    /**
                     * Sets the "CsdMbrCode" element
                     */
                    void setCsdMbrCode(java.lang.String csdMbrCode);
                    
                    /**
                     * Sets (as xml) the "CsdMbrCode" element
                     */
                    void xsetCsdMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdMbrCode);
                    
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
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder newInstance() {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade.TradeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CustodianTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ConfirmTradeInstructionOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface ConfirmTradeInstructionOrder extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfirmTradeInstructionOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("confirmtradeinstructionorder336delemtype");
                
                /**
                 * Gets the "InstructionId" element
                 */
                java.math.BigDecimal getInstructionId();
                
                /**
                 * Gets (as xml) the "InstructionId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InstructionId xgetInstructionId();
                
                /**
                 * Sets the "InstructionId" element
                 */
                void setInstructionId(java.math.BigDecimal instructionId);
                
                /**
                 * Sets (as xml) the "InstructionId" element
                 */
                void xsetInstructionId(tr.com.mkk.ksp.common.message.v0005.InstructionId instructionId);
                
                /**
                 * Gets the "InstructionSeqNo" element
                 */
                java.math.BigDecimal getInstructionSeqNo();
                
                /**
                 * Gets (as xml) the "InstructionSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInstructionSeqNo();
                
                /**
                 * Sets the "InstructionSeqNo" element
                 */
                void setInstructionSeqNo(java.math.BigDecimal instructionSeqNo);
                
                /**
                 * Sets (as xml) the "InstructionSeqNo" element
                 */
                void xsetInstructionSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber instructionSeqNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ConfirmTradeInstructionOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML IICIAutoTransfer(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface IICIAutoTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(IICIAutoTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("iiciautotransfer5eb1elemtype");
                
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
                 * Gets the "ForMbrCode" element
                 */
                java.lang.String getForMbrCode();
                
                /**
                 * Gets (as xml) the "ForMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMbrCode();
                
                /**
                 * Sets the "ForMbrCode" element
                 */
                void setForMbrCode(java.lang.String forMbrCode);
                
                /**
                 * Sets (as xml) the "ForMbrCode" element
                 */
                void xsetForMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forMbrCode);
                
                /**
                 * Gets the "IICIAccNo" element
                 */
                java.lang.String getIICIAccNo();
                
                /**
                 * Gets (as xml) the "IICIAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetIICIAccNo();
                
                /**
                 * Sets the "IICIAccNo" element
                 */
                void setIICIAccNo(java.lang.String iiciAccNo);
                
                /**
                 * Sets (as xml) the "IICIAccNo" element
                 */
                void xsetIICIAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber iiciAccNo);
                
                /**
                 * Gets the "AutomaticTransfer" element
                 */
                java.lang.String getAutomaticTransfer();
                
                /**
                 * Gets (as xml) the "AutomaticTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetAutomaticTransfer();
                
                /**
                 * Sets the "AutomaticTransfer" element
                 */
                void setAutomaticTransfer(java.lang.String automaticTransfer);
                
                /**
                 * Sets (as xml) the "AutomaticTransfer" element
                 */
                void xsetAutomaticTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo automaticTransfer);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.IICIAutoTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML TradeNetCorrectionCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface TradeNetCorrectionCSV extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeNetCorrectionCSV.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradenetcorrectioncsv5bd2elemtype");
                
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
                 * Gets the "TradeCSVCorrectionSection" element
                 */
                java.lang.String getTradeCSVCorrectionSection();
                
                /**
                 * Gets (as xml) the "TradeCSVCorrectionSection" element
                 */
                org.apache.xmlbeans.XmlString xgetTradeCSVCorrectionSection();
                
                /**
                 * Sets the "TradeCSVCorrectionSection" element
                 */
                void setTradeCSVCorrectionSection(java.lang.String tradeCSVCorrectionSection);
                
                /**
                 * Sets (as xml) the "TradeCSVCorrectionSection" element
                 */
                void xsetTradeCSVCorrectionSection(org.apache.xmlbeans.XmlString tradeCSVCorrectionSection);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCorrectionCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PoolToDefault(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface PoolToDefault extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PoolToDefault.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pooltodefault5697elemtype");
                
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
                 * Gets array of all "PoolToDefaultOrder" elements
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[] getPoolToDefaultOrderArray();
                
                /**
                 * Gets ith "PoolToDefaultOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder getPoolToDefaultOrderArray(int i);
                
                /**
                 * Returns number of "PoolToDefaultOrder" element
                 */
                int sizeOfPoolToDefaultOrderArray();
                
                /**
                 * Sets array of all "PoolToDefaultOrder" element
                 */
                void setPoolToDefaultOrderArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder[] poolToDefaultOrderArray);
                
                /**
                 * Sets ith "PoolToDefaultOrder" element
                 */
                void setPoolToDefaultOrderArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder poolToDefaultOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "PoolToDefaultOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder insertNewPoolToDefaultOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "PoolToDefaultOrder" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder addNewPoolToDefaultOrder();
                
                /**
                 * Removes the ith "PoolToDefaultOrder" element
                 */
                void removePoolToDefaultOrder(int i);
                
                /**
                 * An XML PoolToDefaultOrder(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface PoolToDefaultOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PoolToDefaultOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pooltodefaultorder0cf7elemtype");
                    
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
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder newInstance() {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault.PoolToDefaultOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.PoolToDefault) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ReturnDebitClearing(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface ReturnDebitClearing extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReturnDebitClearing.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("returndebitclearingf610elemtype");
                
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
                 * Gets array of all "ReturnDebitClearingDetails" elements
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[] getReturnDebitClearingDetailsArray();
                
                /**
                 * Gets ith "ReturnDebitClearingDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails getReturnDebitClearingDetailsArray(int i);
                
                /**
                 * Returns number of "ReturnDebitClearingDetails" element
                 */
                int sizeOfReturnDebitClearingDetailsArray();
                
                /**
                 * Sets array of all "ReturnDebitClearingDetails" element
                 */
                void setReturnDebitClearingDetailsArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails[] returnDebitClearingDetailsArray);
                
                /**
                 * Sets ith "ReturnDebitClearingDetails" element
                 */
                void setReturnDebitClearingDetailsArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails returnDebitClearingDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ReturnDebitClearingDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails insertNewReturnDebitClearingDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ReturnDebitClearingDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails addNewReturnDebitClearingDetails();
                
                /**
                 * Removes the ith "ReturnDebitClearingDetails" element
                 */
                void removeReturnDebitClearingDetails(int i);
                
                /**
                 * An XML ReturnDebitClearingDetails(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ReturnDebitClearingDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReturnDebitClearingDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("returndebitclearingdetails94a3elemtype");
                    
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
                     * Gets the "TransferAmount" element
                     */
                    java.math.BigDecimal getTransferAmount();
                    
                    /**
                     * Gets (as xml) the "TransferAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferAmount();
                    
                    /**
                     * Sets the "TransferAmount" element
                     */
                    void setTransferAmount(java.math.BigDecimal transferAmount);
                    
                    /**
                     * Sets (as xml) the "TransferAmount" element
                     */
                    void xsetTransferAmount(tr.com.mkk.ksp.common.message.v0005.AmountType transferAmount);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails newInstance() {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing.ReturnDebitClearingDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.ReturnDebitClearing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML TradeNetCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface TradeNetCSV extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeNetCSV.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradenetcsv5114elemtype");
                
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
                 * Gets the "TotIntInst" element
                 */
                java.math.BigDecimal getTotIntInst();
                
                /**
                 * Gets (as xml) the "TotIntInst" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotIntInst();
                
                /**
                 * Sets the "TotIntInst" element
                 */
                void setTotIntInst(java.math.BigDecimal totIntInst);
                
                /**
                 * Sets (as xml) the "TotIntInst" element
                 */
                void xsetTotIntInst(tr.com.mkk.ksp.common.message.v0005.CRINumber totIntInst);
                
                /**
                 * Gets the "TotSec" element
                 */
                java.math.BigDecimal getTotSec();
                
                /**
                 * Gets (as xml) the "TotSec" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSec();
                
                /**
                 * Sets the "TotSec" element
                 */
                void setTotSec(java.math.BigDecimal totSec);
                
                /**
                 * Sets (as xml) the "TotSec" element
                 */
                void xsetTotSec(tr.com.mkk.ksp.common.message.v0005.CRINumber totSec);
                
                /**
                 * Gets the "TotSecCredit" element
                 */
                java.math.BigDecimal getTotSecCredit();
                
                /**
                 * Gets (as xml) the "TotSecCredit" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSecCredit();
                
                /**
                 * Sets the "TotSecCredit" element
                 */
                void setTotSecCredit(java.math.BigDecimal totSecCredit);
                
                /**
                 * Sets (as xml) the "TotSecCredit" element
                 */
                void xsetTotSecCredit(tr.com.mkk.ksp.common.message.v0005.CRINumber totSecCredit);
                
                /**
                 * Gets the "TotSecCreditAmount" element
                 */
                java.math.BigDecimal getTotSecCreditAmount();
                
                /**
                 * Gets (as xml) the "TotSecCreditAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetTotSecCreditAmount();
                
                /**
                 * Sets the "TotSecCreditAmount" element
                 */
                void setTotSecCreditAmount(java.math.BigDecimal totSecCreditAmount);
                
                /**
                 * Sets (as xml) the "TotSecCreditAmount" element
                 */
                void xsetTotSecCreditAmount(tr.com.mkk.ksp.common.message.v0005.AmountType totSecCreditAmount);
                
                /**
                 * Gets the "TotSecDebit" element
                 */
                java.math.BigDecimal getTotSecDebit();
                
                /**
                 * Gets (as xml) the "TotSecDebit" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotSecDebit();
                
                /**
                 * Sets the "TotSecDebit" element
                 */
                void setTotSecDebit(java.math.BigDecimal totSecDebit);
                
                /**
                 * Sets (as xml) the "TotSecDebit" element
                 */
                void xsetTotSecDebit(tr.com.mkk.ksp.common.message.v0005.CRINumber totSecDebit);
                
                /**
                 * Gets the "TotSecDebitAmount" element
                 */
                java.math.BigDecimal getTotSecDebitAmount();
                
                /**
                 * Gets (as xml) the "TotSecDebitAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetTotSecDebitAmount();
                
                /**
                 * Sets the "TotSecDebitAmount" element
                 */
                void setTotSecDebitAmount(java.math.BigDecimal totSecDebitAmount);
                
                /**
                 * Sets (as xml) the "TotSecDebitAmount" element
                 */
                void xsetTotSecDebitAmount(tr.com.mkk.ksp.common.message.v0005.AmountType totSecDebitAmount);
                
                /**
                 * Gets the "TotInvsAccNumber" element
                 */
                java.math.BigDecimal getTotInvsAccNumber();
                
                /**
                 * Gets (as xml) the "TotInvsAccNumber" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotInvsAccNumber();
                
                /**
                 * Sets the "TotInvsAccNumber" element
                 */
                void setTotInvsAccNumber(java.math.BigDecimal totInvsAccNumber);
                
                /**
                 * Sets (as xml) the "TotInvsAccNumber" element
                 */
                void xsetTotInvsAccNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totInvsAccNumber);
                
                /**
                 * Gets the "TotRecNumber" element
                 */
                java.math.BigDecimal getTotRecNumber();
                
                /**
                 * Gets (as xml) the "TotRecNumber" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotRecNumber();
                
                /**
                 * Sets the "TotRecNumber" element
                 */
                void setTotRecNumber(java.math.BigDecimal totRecNumber);
                
                /**
                 * Sets (as xml) the "TotRecNumber" element
                 */
                void xsetTotRecNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totRecNumber);
                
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
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.TradeNetCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreditDistribution(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface CreditDistribution extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditDistribution.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creditdistributionf434elemtype");
                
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
                 * Gets array of all "CreditDistributionDetails" elements
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[] getCreditDistributionDetailsArray();
                
                /**
                 * Gets ith "CreditDistributionDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails getCreditDistributionDetailsArray(int i);
                
                /**
                 * Returns number of "CreditDistributionDetails" element
                 */
                int sizeOfCreditDistributionDetailsArray();
                
                /**
                 * Sets array of all "CreditDistributionDetails" element
                 */
                void setCreditDistributionDetailsArray(tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails[] creditDistributionDetailsArray);
                
                /**
                 * Sets ith "CreditDistributionDetails" element
                 */
                void setCreditDistributionDetailsArray(int i, tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails creditDistributionDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CreditDistributionDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails insertNewCreditDistributionDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CreditDistributionDetails" element
                 */
                tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails addNewCreditDistributionDetails();
                
                /**
                 * Removes the ith "CreditDistributionDetails" element
                 */
                void removeCreditDistributionDetails(int i);
                
                /**
                 * An XML CreditDistributionDetails(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CreditDistributionDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditDistributionDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creditdistributiondetailsd765elemtype");
                    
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
                     * Gets the "TransferAmount" element
                     */
                    java.math.BigDecimal getTransferAmount();
                    
                    /**
                     * Gets (as xml) the "TransferAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetTransferAmount();
                    
                    /**
                     * Sets the "TransferAmount" element
                     */
                    void setTransferAmount(java.math.BigDecimal transferAmount);
                    
                    /**
                     * Sets (as xml) the "TransferAmount" element
                     */
                    void xsetTransferAmount(tr.com.mkk.ksp.common.message.v0005.AmountType transferAmount);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails newInstance() {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution.CreditDistributionDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistribution) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CreditDistributionCSV(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface CreditDistributionCSV extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditDistributionCSV.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("creditdistributioncsv1498elemtype");
                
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
                 * Gets the "CSVDetails" element
                 */
                java.lang.String getCSVDetails();
                
                /**
                 * Gets (as xml) the "CSVDetails" element
                 */
                org.apache.xmlbeans.XmlString xgetCSVDetails();
                
                /**
                 * Sets the "CSVDetails" element
                 */
                void setCSVDetails(java.lang.String csvDetails);
                
                /**
                 * Sets (as xml) the "CSVDetails" element
                 */
                void xsetCSVDetails(org.apache.xmlbeans.XmlString csvDetails);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.CreditDistributionCSV) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VIPAccountControl(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface VIPAccountControl extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VIPAccountControl.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vipaccountcontrolccd4elemtype");
                
                /**
                 * Gets array of all "OrderSeqNo" elements
                 */
                java.math.BigDecimal[] getOrderSeqNoArray();
                
                /**
                 * Gets ith "OrderSeqNo" element
                 */
                java.math.BigDecimal getOrderSeqNoArray(int i);
                
                /**
                 * Gets (as xml) array of all "OrderSeqNo" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber[] xgetOrderSeqNoArray();
                
                /**
                 * Gets (as xml) ith "OrderSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetOrderSeqNoArray(int i);
                
                /**
                 * Returns number of "OrderSeqNo" element
                 */
                int sizeOfOrderSeqNoArray();
                
                /**
                 * Sets array of all "OrderSeqNo" element
                 */
                void setOrderSeqNoArray(java.math.BigDecimal[] orderSeqNoArray);
                
                /**
                 * Sets ith "OrderSeqNo" element
                 */
                void setOrderSeqNoArray(int i, java.math.BigDecimal orderSeqNo);
                
                /**
                 * Sets (as xml) array of all "OrderSeqNo" element
                 */
                void xsetOrderSeqNoArray(tr.com.mkk.ksp.common.message.v0005.CRINumber[] orderSeqNoArray);
                
                /**
                 * Sets (as xml) ith "OrderSeqNo" element
                 */
                void xsetOrderSeqNoArray(int i, tr.com.mkk.ksp.common.message.v0005.CRINumber orderSeqNo);
                
                /**
                 * Inserts the value as the ith "OrderSeqNo" element
                 */
                void insertOrderSeqNo(int i, java.math.BigDecimal orderSeqNo);
                
                /**
                 * Appends the value as the last "OrderSeqNo" element
                 */
                void addOrderSeqNo(java.math.BigDecimal orderSeqNo);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "OrderSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber insertNewOrderSeqNo(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "OrderSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber addNewOrderSeqNo();
                
                /**
                 * Removes the ith "OrderSeqNo" element
                 */
                void removeOrderSeqNo(int i);
                
                /**
                 * Gets array of all "InstCode" elements
                 */
                java.lang.String[] getInstCodeArray();
                
                /**
                 * Gets ith "InstCode" element
                 */
                java.lang.String getInstCodeArray(int i);
                
                /**
                 * Gets (as xml) array of all "InstCode" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode[] xgetInstCodeArray();
                
                /**
                 * Gets (as xml) ith "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetInstCodeArray(int i);
                
                /**
                 * Returns number of "InstCode" element
                 */
                int sizeOfInstCodeArray();
                
                /**
                 * Sets array of all "InstCode" element
                 */
                void setInstCodeArray(java.lang.String[] instCodeArray);
                
                /**
                 * Sets ith "InstCode" element
                 */
                void setInstCodeArray(int i, java.lang.String instCode);
                
                /**
                 * Sets (as xml) array of all "InstCode" element
                 */
                void xsetInstCodeArray(tr.com.mkk.ksp.common.message.v0005.MemberCode[] instCodeArray);
                
                /**
                 * Sets (as xml) ith "InstCode" element
                 */
                void xsetInstCodeArray(int i, tr.com.mkk.ksp.common.message.v0005.MemberCode instCode);
                
                /**
                 * Inserts the value as the ith "InstCode" element
                 */
                void insertInstCode(int i, java.lang.String instCode);
                
                /**
                 * Appends the value as the last "InstCode" element
                 */
                void addInstCode(java.lang.String instCode);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode insertNewInstCode(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode addNewInstCode();
                
                /**
                 * Removes the ith "InstCode" element
                 */
                void removeInstCode(int i);
                
                /**
                 * Gets array of all "InvsAccNo" elements
                 */
                java.lang.String[] getInvsAccNoArray();
                
                /**
                 * Gets ith "InvsAccNo" element
                 */
                java.lang.String getInvsAccNoArray(int i);
                
                /**
                 * Gets (as xml) array of all "InvsAccNo" elements
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber[] xgetInvsAccNoArray();
                
                /**
                 * Gets (as xml) ith "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetInvsAccNoArray(int i);
                
                /**
                 * Returns number of "InvsAccNo" element
                 */
                int sizeOfInvsAccNoArray();
                
                /**
                 * Sets array of all "InvsAccNo" element
                 */
                void setInvsAccNoArray(java.lang.String[] invsAccNoArray);
                
                /**
                 * Sets ith "InvsAccNo" element
                 */
                void setInvsAccNoArray(int i, java.lang.String invsAccNo);
                
                /**
                 * Sets (as xml) array of all "InvsAccNo" element
                 */
                void xsetInvsAccNoArray(tr.com.mkk.ksp.common.message.v0005.AccountNumber[] invsAccNoArray);
                
                /**
                 * Sets (as xml) ith "InvsAccNo" element
                 */
                void xsetInvsAccNoArray(int i, tr.com.mkk.ksp.common.message.v0005.AccountNumber invsAccNo);
                
                /**
                 * Inserts the value as the ith "InvsAccNo" element
                 */
                void insertInvsAccNo(int i, java.lang.String invsAccNo);
                
                /**
                 * Appends the value as the last "InvsAccNo" element
                 */
                void addInvsAccNo(java.lang.String invsAccNo);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber insertNewInvsAccNo(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber addNewInvsAccNo();
                
                /**
                 * Removes the ith "InvsAccNo" element
                 */
                void removeInvsAccNo(int i);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.VIPAccountControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML OSBARefund(@http://ksp.mkk.com.tr/trade/message/AS/v0_005).
             *
             * This is a complex type.
             */
            public interface OSBARefund extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBARefund.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbarefund1236elemtype");
                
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
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund newInstance() {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody.OSBARefund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody newInstance() {
                  return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage.TradeMessageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage newInstance() {
              return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument.TradeMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument newInstance() {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.trade.message.as.v0005.TradeMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
