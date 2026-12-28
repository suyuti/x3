/*
 * An XML document type.
 * Localname: MutualFund
 * Namespace: http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005
 * Java type: tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.mutualfund.message.yf.v0005;


/**
 * A document containing one MutualFund(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005) element.
 *
 * This is a complex type.
 */
public interface MutualFundDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFundDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mutualfund168ddoctype");
    
    /**
     * Gets the "MutualFund" element
     */
    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund getMutualFund();
    
    /**
     * Sets the "MutualFund" element
     */
    void setMutualFund(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund mutualFund);
    
    /**
     * Appends and returns a new empty "MutualFund" element
     */
    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund addNewMutualFund();
    
    /**
     * An XML MutualFund(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
     *
     * This is a complex type.
     */
    public interface MutualFund extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFund.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mutualfundda42elemtype");
        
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
         * Gets the "MutualFundBody" element
         */
        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody getMutualFundBody();
        
        /**
         * Sets the "MutualFundBody" element
         */
        void setMutualFundBody(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody mutualFundBody);
        
        /**
         * Appends and returns a new empty "MutualFundBody" element
         */
        tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody addNewMutualFundBody();
        
        /**
         * An XML MutualFundBody(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
         *
         * This is a complex type.
         */
        public interface MutualFundBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFundBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mutualfundbody42abelemtype");
            
            /**
             * Gets the "Trade" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade getTrade();
            
            /**
             * True if has "Trade" element
             */
            boolean isSetTrade();
            
            /**
             * Sets the "Trade" element
             */
            void setTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade trade);
            
            /**
             * Appends and returns a new empty "Trade" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade addNewTrade();
            
            /**
             * Unsets the "Trade" element
             */
            void unsetTrade();
            
            /**
             * Gets the "CSVContent" element
             */
            java.lang.String getCSVContent();
            
            /**
             * Gets (as xml) the "CSVContent" element
             */
            org.apache.xmlbeans.XmlString xgetCSVContent();
            
            /**
             * True if has "CSVContent" element
             */
            boolean isSetCSVContent();
            
            /**
             * Sets the "CSVContent" element
             */
            void setCSVContent(java.lang.String csvContent);
            
            /**
             * Sets (as xml) the "CSVContent" element
             */
            void xsetCSVContent(org.apache.xmlbeans.XmlString csvContent);
            
            /**
             * Unsets the "CSVContent" element
             */
            void unsetCSVContent();
            
            /**
             * Gets the "Share" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share getShare();
            
            /**
             * True if has "Share" element
             */
            boolean isSetShare();
            
            /**
             * Sets the "Share" element
             */
            void setShare(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share share);
            
            /**
             * Appends and returns a new empty "Share" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share addNewShare();
            
            /**
             * Unsets the "Share" element
             */
            void unsetShare();
            
            /**
             * Gets the "Param" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param getParam();
            
            /**
             * True if has "Param" element
             */
            boolean isSetParam();
            
            /**
             * Sets the "Param" element
             */
            void setParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param param);
            
            /**
             * Appends and returns a new empty "Param" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param addNewParam();
            
            /**
             * Unsets the "Param" element
             */
            void unsetParam();
            
            /**
             * Gets array of all "MFBlockage" elements
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[] getMFBlockageArray();
            
            /**
             * Gets ith "MFBlockage" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage getMFBlockageArray(int i);
            
            /**
             * Returns number of "MFBlockage" element
             */
            int sizeOfMFBlockageArray();
            
            /**
             * Sets array of all "MFBlockage" element
             */
            void setMFBlockageArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage[] mfBlockageArray);
            
            /**
             * Sets ith "MFBlockage" element
             */
            void setMFBlockageArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage mfBlockage);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MFBlockage" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage insertNewMFBlockage(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MFBlockage" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage addNewMFBlockage();
            
            /**
             * Removes the ith "MFBlockage" element
             */
            void removeMFBlockage(int i);
            
            /**
             * Gets the "MFMakeTrade" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade getMFMakeTrade();
            
            /**
             * True if has "MFMakeTrade" element
             */
            boolean isSetMFMakeTrade();
            
            /**
             * Sets the "MFMakeTrade" element
             */
            void setMFMakeTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade mfMakeTrade);
            
            /**
             * Appends and returns a new empty "MFMakeTrade" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade addNewMFMakeTrade();
            
            /**
             * Unsets the "MFMakeTrade" element
             */
            void unsetMFMakeTrade();
            
            /**
             * Gets the "MFAccountControl" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl getMFAccountControl();
            
            /**
             * True if has "MFAccountControl" element
             */
            boolean isSetMFAccountControl();
            
            /**
             * Sets the "MFAccountControl" element
             */
            void setMFAccountControl(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl mfAccountControl);
            
            /**
             * Appends and returns a new empty "MFAccountControl" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl addNewMFAccountControl();
            
            /**
             * Unsets the "MFAccountControl" element
             */
            void unsetMFAccountControl();
            
            /**
             * Gets array of all "TEFASMbr" elements
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[] getTEFASMbrArray();
            
            /**
             * Gets ith "TEFASMbr" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr getTEFASMbrArray(int i);
            
            /**
             * Returns number of "TEFASMbr" element
             */
            int sizeOfTEFASMbrArray();
            
            /**
             * Sets array of all "TEFASMbr" element
             */
            void setTEFASMbrArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr[] tefasMbrArray);
            
            /**
             * Sets ith "TEFASMbr" element
             */
            void setTEFASMbrArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr tefasMbr);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "TEFASMbr" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr insertNewTEFASMbr(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "TEFASMbr" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr addNewTEFASMbr();
            
            /**
             * Removes the ith "TEFASMbr" element
             */
            void removeTEFASMbr(int i);
            
            /**
             * Gets array of all "TEFASSec" elements
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[] getTEFASSecArray();
            
            /**
             * Gets ith "TEFASSec" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec getTEFASSecArray(int i);
            
            /**
             * Returns number of "TEFASSec" element
             */
            int sizeOfTEFASSecArray();
            
            /**
             * Sets array of all "TEFASSec" element
             */
            void setTEFASSecArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec[] tefasSecArray);
            
            /**
             * Sets ith "TEFASSec" element
             */
            void setTEFASSecArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec tefasSec);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "TEFASSec" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec insertNewTEFASSec(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "TEFASSec" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec addNewTEFASSec();
            
            /**
             * Removes the ith "TEFASSec" element
             */
            void removeTEFASSec(int i);
            
            /**
             * Gets the "YF48" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 getYF48();
            
            /**
             * True if has "YF48" element
             */
            boolean isSetYF48();
            
            /**
             * Sets the "YF48" element
             */
            void setYF48(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 yf48);
            
            /**
             * Appends and returns a new empty "YF48" element
             */
            tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 addNewYF48();
            
            /**
             * Unsets the "YF48" element
             */
            void unsetYF48();
            
            /**
             * An XML Trade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface Trade extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Trade.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradec65belemtype");
                
                /**
                 * Gets the "BatchTrade" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade getBatchTrade();
                
                /**
                 * True if has "BatchTrade" element
                 */
                boolean isSetBatchTrade();
                
                /**
                 * Sets the "BatchTrade" element
                 */
                void setBatchTrade(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade batchTrade);
                
                /**
                 * Appends and returns a new empty "BatchTrade" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade addNewBatchTrade();
                
                /**
                 * Unsets the "BatchTrade" element
                 */
                void unsetBatchTrade();
                
                /**
                 * Gets array of all "ProcessTrade" elements
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[] getProcessTradeArray();
                
                /**
                 * Gets ith "ProcessTrade" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade getProcessTradeArray(int i);
                
                /**
                 * Returns number of "ProcessTrade" element
                 */
                int sizeOfProcessTradeArray();
                
                /**
                 * Sets array of all "ProcessTrade" element
                 */
                void setProcessTradeArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade[] processTradeArray);
                
                /**
                 * Sets ith "ProcessTrade" element
                 */
                void setProcessTradeArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade processTrade);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessTrade" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade insertNewProcessTrade(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessTrade" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade addNewProcessTrade();
                
                /**
                 * Removes the ith "ProcessTrade" element
                 */
                void removeProcessTrade(int i);
                
                /**
                 * Gets the "TradeBatchTransfer" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer getTradeBatchTransfer();
                
                /**
                 * True if has "TradeBatchTransfer" element
                 */
                boolean isSetTradeBatchTransfer();
                
                /**
                 * Sets the "TradeBatchTransfer" element
                 */
                void setTradeBatchTransfer(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer tradeBatchTransfer);
                
                /**
                 * Appends and returns a new empty "TradeBatchTransfer" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer addNewTradeBatchTransfer();
                
                /**
                 * Unsets the "TradeBatchTransfer" element
                 */
                void unsetTradeBatchTransfer();
                
                /**
                 * Gets the "TradeEntry" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry getTradeEntry();
                
                /**
                 * True if has "TradeEntry" element
                 */
                boolean isSetTradeEntry();
                
                /**
                 * Sets the "TradeEntry" element
                 */
                void setTradeEntry(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry tradeEntry);
                
                /**
                 * Appends and returns a new empty "TradeEntry" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry addNewTradeEntry();
                
                /**
                 * Unsets the "TradeEntry" element
                 */
                void unsetTradeEntry();
                
                /**
                 * An XML BatchTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface BatchTrade extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BatchTrade.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("batchtrade46e1elemtype");
                    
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
                     * Gets the "BuyOrSell" element
                     */
                    java.lang.String getBuyOrSell();
                    
                    /**
                     * Gets (as xml) the "BuyOrSell" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BuyOrSell xgetBuyOrSell();
                    
                    /**
                     * Sets the "BuyOrSell" element
                     */
                    void setBuyOrSell(java.lang.String buyOrSell);
                    
                    /**
                     * Sets (as xml) the "BuyOrSell" element
                     */
                    void xsetBuyOrSell(tr.com.mkk.ksp.common.message.v0005.BuyOrSell buyOrSell);
                    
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
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.BatchTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ProcessTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ProcessTrade extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessTrade.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processtrade4a8celemtype");
                    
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
                     * Gets the "RelatedOrderSeqNo" element
                     */
                    java.math.BigDecimal getRelatedOrderSeqNo();
                    
                    /**
                     * Gets (as xml) the "RelatedOrderSeqNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo();
                    
                    /**
                     * Sets the "RelatedOrderSeqNo" element
                     */
                    void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo);
                    
                    /**
                     * Sets (as xml) the "RelatedOrderSeqNo" element
                     */
                    void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.ProcessTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML TradeBatchTransfer(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface TradeBatchTransfer extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeBatchTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradebatchtransfer4198elemtype");
                    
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
                     * Gets the "TradeBatchBody" element
                     */
                    java.lang.String getTradeBatchBody();
                    
                    /**
                     * Gets (as xml) the "TradeBatchBody" element
                     */
                    org.apache.xmlbeans.XmlString xgetTradeBatchBody();
                    
                    /**
                     * Sets the "TradeBatchBody" element
                     */
                    void setTradeBatchBody(java.lang.String tradeBatchBody);
                    
                    /**
                     * Sets (as xml) the "TradeBatchBody" element
                     */
                    void xsetTradeBatchBody(org.apache.xmlbeans.XmlString tradeBatchBody);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeBatchTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML TradeEntry(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface TradeEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradeentry7305elemtype");
                    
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
                     * Gets the "TotalRecords" element
                     */
                    java.math.BigDecimal getTotalRecords();
                    
                    /**
                     * Gets (as xml) the "TotalRecords" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotalRecords();
                    
                    /**
                     * Sets the "TotalRecords" element
                     */
                    void setTotalRecords(java.math.BigDecimal totalRecords);
                    
                    /**
                     * Sets (as xml) the "TotalRecords" element
                     */
                    void xsetTotalRecords(tr.com.mkk.ksp.common.message.v0005.CRINumber totalRecords);
                    
                    /**
                     * Gets the "SumAmount" element
                     */
                    java.math.BigDecimal getSumAmount();
                    
                    /**
                     * Gets (as xml) the "SumAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetSumAmount();
                    
                    /**
                     * Sets the "SumAmount" element
                     */
                    void setSumAmount(java.math.BigDecimal sumAmount);
                    
                    /**
                     * Sets (as xml) the "SumAmount" element
                     */
                    void xsetSumAmount(tr.com.mkk.ksp.common.message.v0005.AmountType sumAmount);
                    
                    /**
                     * Gets array of all "TradeEntryOrder" elements
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[] getTradeEntryOrderArray();
                    
                    /**
                     * Gets ith "TradeEntryOrder" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder getTradeEntryOrderArray(int i);
                    
                    /**
                     * Returns number of "TradeEntryOrder" element
                     */
                    int sizeOfTradeEntryOrderArray();
                    
                    /**
                     * Sets array of all "TradeEntryOrder" element
                     */
                    void setTradeEntryOrderArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder[] tradeEntryOrderArray);
                    
                    /**
                     * Sets ith "TradeEntryOrder" element
                     */
                    void setTradeEntryOrderArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder tradeEntryOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "TradeEntryOrder" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder insertNewTradeEntryOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "TradeEntryOrder" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder addNewTradeEntryOrder();
                    
                    /**
                     * Removes the ith "TradeEntryOrder" element
                     */
                    void removeTradeEntryOrder(int i);
                    
                    /**
                     * An XML TradeEntryOrder(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface TradeEntryOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TradeEntryOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tradeentryorderc4b9elemtype");
                      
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
                       * Gets the "ValueDate" element
                       */
                      java.lang.String getValueDate();
                      
                      /**
                       * Gets (as xml) the "ValueDate" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                      
                      /**
                       * Sets the "ValueDate" element
                       */
                      void setValueDate(java.lang.String valueDate);
                      
                      /**
                       * Sets (as xml) the "ValueDate" element
                       */
                      void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                      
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
                       * Gets the "BuyOrSell" element
                       */
                      java.lang.String getBuyOrSell();
                      
                      /**
                       * Gets (as xml) the "BuyOrSell" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.BuyOrSell xgetBuyOrSell();
                      
                      /**
                       * Sets the "BuyOrSell" element
                       */
                      void setBuyOrSell(java.lang.String buyOrSell);
                      
                      /**
                       * Sets (as xml) the "BuyOrSell" element
                       */
                      void xsetBuyOrSell(tr.com.mkk.ksp.common.message.v0005.BuyOrSell buyOrSell);
                      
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
                       * Gets the "RelatedOrderSeqNo" element
                       */
                      java.math.BigDecimal getRelatedOrderSeqNo();
                      
                      /**
                       * Gets (as xml) the "RelatedOrderSeqNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedOrderSeqNo();
                      
                      /**
                       * True if has "RelatedOrderSeqNo" element
                       */
                      boolean isSetRelatedOrderSeqNo();
                      
                      /**
                       * Sets the "RelatedOrderSeqNo" element
                       */
                      void setRelatedOrderSeqNo(java.math.BigDecimal relatedOrderSeqNo);
                      
                      /**
                       * Sets (as xml) the "RelatedOrderSeqNo" element
                       */
                      void xsetRelatedOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedOrderSeqNo);
                      
                      /**
                       * Unsets the "RelatedOrderSeqNo" element
                       */
                      void unsetRelatedOrderSeqNo();
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder newInstance() {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry.TradeEntryOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade.TradeEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Trade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML Share(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface Share extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Share.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("share8396elemtype");
                
                /**
                 * Gets the "Date" element
                 */
                java.lang.String getDate();
                
                /**
                 * Gets (as xml) the "Date" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDate();
                
                /**
                 * Sets the "Date" element
                 */
                void setDate(java.lang.String date);
                
                /**
                 * Sets (as xml) the "Date" element
                 */
                void xsetDate(tr.com.mkk.ksp.common.message.v0005.DateType date);
                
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
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Share) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML Param(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface Param extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Param.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("paramf7c4elemtype");
                
                /**
                 * Gets the "CancelParam" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam getCancelParam();
                
                /**
                 * True if has "CancelParam" element
                 */
                boolean isSetCancelParam();
                
                /**
                 * Sets the "CancelParam" element
                 */
                void setCancelParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam cancelParam);
                
                /**
                 * Appends and returns a new empty "CancelParam" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam addNewCancelParam();
                
                /**
                 * Unsets the "CancelParam" element
                 */
                void unsetCancelParam();
                
                /**
                 * Gets the "NewParam" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam getNewParam();
                
                /**
                 * True if has "NewParam" element
                 */
                boolean isSetNewParam();
                
                /**
                 * Sets the "NewParam" element
                 */
                void setNewParam(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam newParam);
                
                /**
                 * Appends and returns a new empty "NewParam" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam addNewNewParam();
                
                /**
                 * Unsets the "NewParam" element
                 */
                void unsetNewParam();
                
                /**
                 * An XML CancelParam(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CancelParam extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelParam.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cancelparam6f03elemtype");
                    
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
                     * Gets array of all "Member" elements
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[] getMemberArray();
                    
                    /**
                     * Gets ith "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member getMemberArray(int i);
                    
                    /**
                     * Returns number of "Member" element
                     */
                    int sizeOfMemberArray();
                    
                    /**
                     * Sets array of all "Member" element
                     */
                    void setMemberArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member[] memberArray);
                    
                    /**
                     * Sets ith "Member" element
                     */
                    void setMemberArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member member);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member insertNewMember(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member addNewMember();
                    
                    /**
                     * Removes the ith "Member" element
                     */
                    void removeMember(int i);
                    
                    /**
                     * An XML Member(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface Member extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Member.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("member8d59elemtype");
                      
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
                       * Gets the "NoticeTime" element
                       */
                      java.lang.String getNoticeTime();
                      
                      /**
                       * Gets (as xml) the "NoticeTime" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetNoticeTime();
                      
                      /**
                       * Sets the "NoticeTime" element
                       */
                      void setNoticeTime(java.lang.String noticeTime);
                      
                      /**
                       * Sets (as xml) the "NoticeTime" element
                       */
                      void xsetNoticeTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType noticeTime);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member newInstance() {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam.Member) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.CancelParam) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML NewParam(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface NewParam extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewParam.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newparam188delemtype");
                    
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
                     * Gets the "NoOfDaysForNotification" element
                     */
                    java.math.BigDecimal getNoOfDaysForNotification();
                    
                    /**
                     * Gets (as xml) the "NoOfDaysForNotification" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetNoOfDaysForNotification();
                    
                    /**
                     * Sets the "NoOfDaysForNotification" element
                     */
                    void setNoOfDaysForNotification(java.math.BigDecimal noOfDaysForNotification);
                    
                    /**
                     * Sets (as xml) the "NoOfDaysForNotification" element
                     */
                    void xsetNoOfDaysForNotification(tr.com.mkk.ksp.common.message.v0005.CRINumber noOfDaysForNotification);
                    
                    /**
                     * Gets array of all "Member" elements
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[] getMemberArray();
                    
                    /**
                     * Gets ith "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member getMemberArray(int i);
                    
                    /**
                     * Returns number of "Member" element
                     */
                    int sizeOfMemberArray();
                    
                    /**
                     * Sets array of all "Member" element
                     */
                    void setMemberArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member[] memberArray);
                    
                    /**
                     * Sets ith "Member" element
                     */
                    void setMemberArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member member);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member insertNewMember(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "Member" element
                     */
                    tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member addNewMember();
                    
                    /**
                     * Removes the ith "Member" element
                     */
                    void removeMember(int i);
                    
                    /**
                     * An XML Member(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface Member extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Member.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("member89f7elemtype");
                      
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
                       * Gets the "NoticeTime" element
                       */
                      java.lang.String getNoticeTime();
                      
                      /**
                       * Gets (as xml) the "NoticeTime" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetNoticeTime();
                      
                      /**
                       * Sets the "NoticeTime" element
                       */
                      void setNoticeTime(java.lang.String noticeTime);
                      
                      /**
                       * Sets (as xml) the "NoticeTime" element
                       */
                      void xsetNoticeTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType noticeTime);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member newInstance() {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam.Member) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param.NewParam) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.Param) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MFBlockage(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface MFBlockage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MFBlockage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mfblockage6912elemtype");
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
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
                 * Gets the "CheckAmount" element
                 */
                java.lang.String getCheckAmount();
                
                /**
                 * Gets (as xml) the "CheckAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetCheckAmount();
                
                /**
                 * Sets the "CheckAmount" element
                 */
                void setCheckAmount(java.lang.String checkAmount);
                
                /**
                 * Sets (as xml) the "CheckAmount" element
                 */
                void xsetCheckAmount(tr.com.mkk.ksp.common.message.v0005.YesNo checkAmount);
                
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
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFBlockage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MFMakeTrade(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface MFMakeTrade extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MFMakeTrade.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mfmaketradeb7d4elemtype");
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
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
                 * Gets the "MFType" element
                 */
                java.lang.String getMFType();
                
                /**
                 * Gets (as xml) the "MFType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MFType xgetMFType();
                
                /**
                 * Sets the "MFType" element
                 */
                void setMFType(java.lang.String mfType);
                
                /**
                 * Sets (as xml) the "MFType" element
                 */
                void xsetMFType(tr.com.mkk.ksp.common.message.v0005.MFType mfType);
                
                /**
                 * Gets array of all "MFMakeTradeOrder" elements
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[] getMFMakeTradeOrderArray();
                
                /**
                 * Gets ith "MFMakeTradeOrder" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder getMFMakeTradeOrderArray(int i);
                
                /**
                 * Returns number of "MFMakeTradeOrder" element
                 */
                int sizeOfMFMakeTradeOrderArray();
                
                /**
                 * Sets array of all "MFMakeTradeOrder" element
                 */
                void setMFMakeTradeOrderArray(tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder[] mfMakeTradeOrderArray);
                
                /**
                 * Sets ith "MFMakeTradeOrder" element
                 */
                void setMFMakeTradeOrderArray(int i, tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder mfMakeTradeOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MFMakeTradeOrder" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder insertNewMFMakeTradeOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MFMakeTradeOrder" element
                 */
                tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder addNewMFMakeTradeOrder();
                
                /**
                 * Removes the ith "MFMakeTradeOrder" element
                 */
                void removeMFMakeTradeOrder(int i);
                
                /**
                 * An XML MFMakeTradeOrder(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MFMakeTradeOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MFMakeTradeOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mfmaketradeorder43c1elemtype");
                    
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
                     * Gets the "IntInstCode" element
                     */
                    java.lang.String getIntInstCode();
                    
                    /**
                     * Gets (as xml) the "IntInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIntInstCode();
                    
                    /**
                     * True if has "IntInstCode" element
                     */
                    boolean isSetIntInstCode();
                    
                    /**
                     * Sets the "IntInstCode" element
                     */
                    void setIntInstCode(java.lang.String intInstCode);
                    
                    /**
                     * Sets (as xml) the "IntInstCode" element
                     */
                    void xsetIntInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode intInstCode);
                    
                    /**
                     * Unsets the "IntInstCode" element
                     */
                    void unsetIntInstCode();
                    
                    /**
                     * Gets the "IntInvsAccNo" element
                     */
                    java.lang.String getIntInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "IntInvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetIntInvsAccNo();
                    
                    /**
                     * True if has "IntInvsAccNo" element
                     */
                    boolean isSetIntInvsAccNo();
                    
                    /**
                     * Sets the "IntInvsAccNo" element
                     */
                    void setIntInvsAccNo(java.lang.String intInvsAccNo);
                    
                    /**
                     * Sets (as xml) the "IntInvsAccNo" element
                     */
                    void xsetIntInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber intInvsAccNo);
                    
                    /**
                     * Unsets the "IntInvsAccNo" element
                     */
                    void unsetIntInvsAccNo();
                    
                    /**
                     * Gets the "IntSubAccNo" element
                     */
                    java.lang.String getIntSubAccNo();
                    
                    /**
                     * Gets (as xml) the "IntSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetIntSubAccNo();
                    
                    /**
                     * True if has "IntSubAccNo" element
                     */
                    boolean isSetIntSubAccNo();
                    
                    /**
                     * Sets the "IntSubAccNo" element
                     */
                    void setIntSubAccNo(java.lang.String intSubAccNo);
                    
                    /**
                     * Sets (as xml) the "IntSubAccNo" element
                     */
                    void xsetIntSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode intSubAccNo);
                    
                    /**
                     * Unsets the "IntSubAccNo" element
                     */
                    void unsetIntSubAccNo();
                    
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
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder newInstance() {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade.MFMakeTradeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFMakeTrade) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MFAccountControl(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface MFAccountControl extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MFAccountControl.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mfaccountcontrol48f0elemtype");
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.MFAccountControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML TEFASMbr(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface TEFASMbr extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TEFASMbr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tefasmbrecddelemtype");
                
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
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASMbr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML TEFASSec(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface TEFASSec extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TEFASSec.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("tefassecb8b1elemtype");
                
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
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.TEFASSec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML YF48(@http://ksp.mkk.com.tr/mutualfund/message/YF/v0_005).
             *
             * This is a complex type.
             */
            public interface YF48 extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(YF48.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("yf48bcd8elemtype");
                
                /**
                 * Gets the "OpDate" element
                 */
                java.lang.String getOpDate();
                
                /**
                 * Gets (as xml) the "OpDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetOpDate();
                
                /**
                 * Sets the "OpDate" element
                 */
                void setOpDate(java.lang.String opDate);
                
                /**
                 * Sets (as xml) the "OpDate" element
                 */
                void xsetOpDate(tr.com.mkk.ksp.common.message.v0005.DateType opDate);
                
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
                 * Gets the "MFType" element
                 */
                java.lang.String getMFType();
                
                /**
                 * Gets (as xml) the "MFType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MFType xgetMFType();
                
                /**
                 * Sets the "MFType" element
                 */
                void setMFType(java.lang.String mfType);
                
                /**
                 * Sets (as xml) the "MFType" element
                 */
                void xsetMFType(tr.com.mkk.ksp.common.message.v0005.MFType mfType);
                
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
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 newInstance() {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48 newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody.YF48) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody newInstance() {
                  return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund.MutualFundBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund newInstance() {
              return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument.MutualFund) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument newInstance() {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.mutualfund.message.yf.v0005.MutualFundDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
