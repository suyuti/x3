/*
 * An XML document type.
 * Localname: DVPTransferMessage
 * Namespace: http://ksp.mkk.com.tr/dvp/message/SV/v0_005
 * Java type: tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.dvp.message.sv.v0005;


/**
 * A document containing one DVPTransferMessage(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005) element.
 *
 * This is a complex type.
 */
public interface DVPTransferMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPTransferMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvptransfermessage7c8fdoctype");
    
    /**
     * Gets the "DVPTransferMessage" element
     */
    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage getDVPTransferMessage();
    
    /**
     * Sets the "DVPTransferMessage" element
     */
    void setDVPTransferMessage(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage dvpTransferMessage);
    
    /**
     * Appends and returns a new empty "DVPTransferMessage" element
     */
    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage addNewDVPTransferMessage();
    
    /**
     * An XML DVPTransferMessage(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
     *
     * This is a complex type.
     */
    public interface DVPTransferMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPTransferMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvptransfermessage2175elemtype");
        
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
         * Gets the "DVPTransferBody" element
         */
        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody getDVPTransferBody();
        
        /**
         * Sets the "DVPTransferBody" element
         */
        void setDVPTransferBody(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody dvpTransferBody);
        
        /**
         * Appends and returns a new empty "DVPTransferBody" element
         */
        tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody addNewDVPTransferBody();
        
        /**
         * An XML DVPTransferBody(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
         *
         * This is a complex type.
         */
        public interface DVPTransferBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPTransferBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvptransferbody33ecelemtype");
            
            /**
             * Gets the "DVPCreditAllocation" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation getDVPCreditAllocation();
            
            /**
             * True if has "DVPCreditAllocation" element
             */
            boolean isSetDVPCreditAllocation();
            
            /**
             * Sets the "DVPCreditAllocation" element
             */
            void setDVPCreditAllocation(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation dvpCreditAllocation);
            
            /**
             * Appends and returns a new empty "DVPCreditAllocation" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation addNewDVPCreditAllocation();
            
            /**
             * Unsets the "DVPCreditAllocation" element
             */
            void unsetDVPCreditAllocation();
            
            /**
             * Gets array of all "DVPTransferTakasbank" elements
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[] getDVPTransferTakasbankArray();
            
            /**
             * Gets ith "DVPTransferTakasbank" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank getDVPTransferTakasbankArray(int i);
            
            /**
             * Returns number of "DVPTransferTakasbank" element
             */
            int sizeOfDVPTransferTakasbankArray();
            
            /**
             * Sets array of all "DVPTransferTakasbank" element
             */
            void setDVPTransferTakasbankArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank[] dvpTransferTakasbankArray);
            
            /**
             * Sets ith "DVPTransferTakasbank" element
             */
            void setDVPTransferTakasbankArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank dvpTransferTakasbank);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "DVPTransferTakasbank" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank insertNewDVPTransferTakasbank(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "DVPTransferTakasbank" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank addNewDVPTransferTakasbank();
            
            /**
             * Removes the ith "DVPTransferTakasbank" element
             */
            void removeDVPTransferTakasbank(int i);
            
            /**
             * Gets the "MakeDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP getMakeDVP();
            
            /**
             * True if has "MakeDVP" element
             */
            boolean isSetMakeDVP();
            
            /**
             * Sets the "MakeDVP" element
             */
            void setMakeDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP makeDVP);
            
            /**
             * Appends and returns a new empty "MakeDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP addNewMakeDVP();
            
            /**
             * Unsets the "MakeDVP" element
             */
            void unsetMakeDVP();
            
            /**
             * Gets the "ClrdDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP getClrdDVP();
            
            /**
             * True if has "ClrdDVP" element
             */
            boolean isSetClrdDVP();
            
            /**
             * Sets the "ClrdDVP" element
             */
            void setClrdDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP clrdDVP);
            
            /**
             * Appends and returns a new empty "ClrdDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP addNewClrdDVP();
            
            /**
             * Unsets the "ClrdDVP" element
             */
            void unsetClrdDVP();
            
            /**
             * Gets the "ChainDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP getChainDVP();
            
            /**
             * True if has "ChainDVP" element
             */
            boolean isSetChainDVP();
            
            /**
             * Sets the "ChainDVP" element
             */
            void setChainDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP chainDVP);
            
            /**
             * Appends and returns a new empty "ChainDVP" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP addNewChainDVP();
            
            /**
             * Unsets the "ChainDVP" element
             */
            void unsetChainDVP();
            
            /**
             * Gets the "CancelDVPContract" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract getCancelDVPContract();
            
            /**
             * True if has "CancelDVPContract" element
             */
            boolean isSetCancelDVPContract();
            
            /**
             * Sets the "CancelDVPContract" element
             */
            void setCancelDVPContract(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract cancelDVPContract);
            
            /**
             * Appends and returns a new empty "CancelDVPContract" element
             */
            tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract addNewCancelDVPContract();
            
            /**
             * Unsets the "CancelDVPContract" element
             */
            void unsetCancelDVPContract();
            
            /**
             * An XML DVPCreditAllocation(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface DVPCreditAllocation extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPCreditAllocation.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvpcreditallocatione42felemtype");
                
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
                 * Gets the "SendMbrCode" element
                 */
                java.lang.String getSendMbrCode();
                
                /**
                 * Gets (as xml) the "SendMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSendMbrCode();
                
                /**
                 * Sets the "SendMbrCode" element
                 */
                void setSendMbrCode(java.lang.String sendMbrCode);
                
                /**
                 * Sets (as xml) the "SendMbrCode" element
                 */
                void xsetSendMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode sendMbrCode);
                
                /**
                 * Gets the "RcvMbrCode" element
                 */
                java.lang.String getRcvMbrCode();
                
                /**
                 * Gets (as xml) the "RcvMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetRcvMbrCode();
                
                /**
                 * Sets the "RcvMbrCode" element
                 */
                void setRcvMbrCode(java.lang.String rcvMbrCode);
                
                /**
                 * Sets (as xml) the "RcvMbrCode" element
                 */
                void xsetRcvMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode rcvMbrCode);
                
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
                 * Gets the "DVPContractNo" element
                 */
                java.math.BigInteger getDVPContractNo();
                
                /**
                 * Gets (as xml) the "DVPContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                
                /**
                 * Sets the "DVPContractNo" element
                 */
                void setDVPContractNo(java.math.BigInteger dvpContractNo);
                
                /**
                 * Sets (as xml) the "DVPContractNo" element
                 */
                void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                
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
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPCreditAllocation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DVPTransferTakasbank(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface DVPTransferTakasbank extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVPTransferTakasbank.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvptransfertakasbank4a0belemtype");
                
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
                 * Gets the "DVPContractNo" element
                 */
                java.math.BigInteger getDVPContractNo();
                
                /**
                 * Gets (as xml) the "DVPContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                
                /**
                 * Sets the "DVPContractNo" element
                 */
                void setDVPContractNo(java.math.BigInteger dvpContractNo);
                
                /**
                 * Sets (as xml) the "DVPContractNo" element
                 */
                void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                
                /**
                 * Gets the "IsPieceBlockage" element
                 */
                java.lang.String getIsPieceBlockage();
                
                /**
                 * Gets (as xml) the "IsPieceBlockage" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceBlockage();
                
                /**
                 * Sets the "IsPieceBlockage" element
                 */
                void setIsPieceBlockage(java.lang.String isPieceBlockage);
                
                /**
                 * Sets (as xml) the "IsPieceBlockage" element
                 */
                void xsetIsPieceBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceBlockage);
                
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
                 * Gets the "ClrdInstCode" element
                 */
                java.lang.String getClrdInstCode();
                
                /**
                 * Gets (as xml) the "ClrdInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode();
                
                /**
                 * True if has "ClrdInstCode" element
                 */
                boolean isSetClrdInstCode();
                
                /**
                 * Sets the "ClrdInstCode" element
                 */
                void setClrdInstCode(java.lang.String clrdInstCode);
                
                /**
                 * Sets (as xml) the "ClrdInstCode" element
                 */
                void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode);
                
                /**
                 * Unsets the "ClrdInstCode" element
                 */
                void unsetClrdInstCode();
                
                /**
                 * Gets the "ClrdAmount" element
                 */
                java.math.BigDecimal getClrdAmount();
                
                /**
                 * Gets (as xml) the "ClrdAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount();
                
                /**
                 * True if has "ClrdAmount" element
                 */
                boolean isSetClrdAmount();
                
                /**
                 * Sets the "ClrdAmount" element
                 */
                void setClrdAmount(java.math.BigDecimal clrdAmount);
                
                /**
                 * Sets (as xml) the "ClrdAmount" element
                 */
                void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount);
                
                /**
                 * Unsets the "ClrdAmount" element
                 */
                void unsetClrdAmount();
                
                /**
                 * Gets the "MarketContractId" element
                 */
                java.lang.String getMarketContractId();
                
                /**
                 * Gets (as xml) the "MarketContractId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.BicCode xgetMarketContractId();
                
                /**
                 * True if has "MarketContractId" element
                 */
                boolean isSetMarketContractId();
                
                /**
                 * Sets the "MarketContractId" element
                 */
                void setMarketContractId(java.lang.String marketContractId);
                
                /**
                 * Sets (as xml) the "MarketContractId" element
                 */
                void xsetMarketContractId(tr.com.mkk.ksp.common.message.v0005.BicCode marketContractId);
                
                /**
                 * Unsets the "MarketContractId" element
                 */
                void unsetMarketContractId();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.DVPTransferTakasbank) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MakeDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface MakeDVP extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeDVP.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makedvpd188elemtype");
                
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
                 * Gets the "LastExecutionTime" element
                 */
                java.lang.String getLastExecutionTime();
                
                /**
                 * Gets (as xml) the "LastExecutionTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetLastExecutionTime();
                
                /**
                 * Sets the "LastExecutionTime" element
                 */
                void setLastExecutionTime(java.lang.String lastExecutionTime);
                
                /**
                 * Sets (as xml) the "LastExecutionTime" element
                 */
                void xsetLastExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType lastExecutionTime);
                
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
                 * Gets the "ChainNo" element
                 */
                java.math.BigDecimal getChainNo();
                
                /**
                 * Gets (as xml) the "ChainNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetChainNo();
                
                /**
                 * True if has "ChainNo" element
                 */
                boolean isSetChainNo();
                
                /**
                 * Sets the "ChainNo" element
                 */
                void setChainNo(java.math.BigDecimal chainNo);
                
                /**
                 * Sets (as xml) the "ChainNo" element
                 */
                void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.CRINumber chainNo);
                
                /**
                 * Unsets the "ChainNo" element
                 */
                void unsetChainNo();
                
                /**
                 * Gets the "CashTransfer" element
                 */
                java.lang.String getCashTransfer();
                
                /**
                 * Gets (as xml) the "CashTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetCashTransfer();
                
                /**
                 * True if has "CashTransfer" element
                 */
                boolean isSetCashTransfer();
                
                /**
                 * Sets the "CashTransfer" element
                 */
                void setCashTransfer(java.lang.String cashTransfer);
                
                /**
                 * Sets (as xml) the "CashTransfer" element
                 */
                void xsetCashTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo cashTransfer);
                
                /**
                 * Unsets the "CashTransfer" element
                 */
                void unsetCashTransfer();
                
                /**
                 * Gets array of all "MakeDVPOrder" elements
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[] getMakeDVPOrderArray();
                
                /**
                 * Gets ith "MakeDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder getMakeDVPOrderArray(int i);
                
                /**
                 * Returns number of "MakeDVPOrder" element
                 */
                int sizeOfMakeDVPOrderArray();
                
                /**
                 * Sets array of all "MakeDVPOrder" element
                 */
                void setMakeDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder[] makeDVPOrderArray);
                
                /**
                 * Sets ith "MakeDVPOrder" element
                 */
                void setMakeDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder makeDVPOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MakeDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder insertNewMakeDVPOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MakeDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder addNewMakeDVPOrder();
                
                /**
                 * Removes the ith "MakeDVPOrder" element
                 */
                void removeMakeDVPOrder(int i);
                
                /**
                 * An XML MakeDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MakeDVPOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeDVPOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makedvporder73a2elemtype");
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    java.math.BigInteger getDVPContractNo();
                    
                    /**
                     * Gets (as xml) the "DVPContractNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                    
                    /**
                     * Sets the "DVPContractNo" element
                     */
                    void setDVPContractNo(java.math.BigInteger dvpContractNo);
                    
                    /**
                     * Sets (as xml) the "DVPContractNo" element
                     */
                    void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                    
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
                     * Gets the "ClrdInstCode" element
                     */
                    java.lang.String getClrdInstCode();
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode();
                    
                    /**
                     * True if has "ClrdInstCode" element
                     */
                    boolean isSetClrdInstCode();
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    void setClrdInstCode(java.lang.String clrdInstCode);
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode);
                    
                    /**
                     * Unsets the "ClrdInstCode" element
                     */
                    void unsetClrdInstCode();
                    
                    /**
                     * Gets the "ClrdAmount" element
                     */
                    java.math.BigDecimal getClrdAmount();
                    
                    /**
                     * Gets (as xml) the "ClrdAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount();
                    
                    /**
                     * True if has "ClrdAmount" element
                     */
                    boolean isSetClrdAmount();
                    
                    /**
                     * Sets the "ClrdAmount" element
                     */
                    void setClrdAmount(java.math.BigDecimal clrdAmount);
                    
                    /**
                     * Sets (as xml) the "ClrdAmount" element
                     */
                    void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount);
                    
                    /**
                     * Unsets the "ClrdAmount" element
                     */
                    void unsetClrdAmount();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP.MakeDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.MakeDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ClrdDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface ClrdDVP extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClrdDVP.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("clrddvp38fbelemtype");
                
                /**
                 * Gets the "ClrdDVPRequestOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder getClrdDVPRequestOrder();
                
                /**
                 * True if has "ClrdDVPRequestOrder" element
                 */
                boolean isSetClrdDVPRequestOrder();
                
                /**
                 * Sets the "ClrdDVPRequestOrder" element
                 */
                void setClrdDVPRequestOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder clrdDVPRequestOrder);
                
                /**
                 * Appends and returns a new empty "ClrdDVPRequestOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder addNewClrdDVPRequestOrder();
                
                /**
                 * Unsets the "ClrdDVPRequestOrder" element
                 */
                void unsetClrdDVPRequestOrder();
                
                /**
                 * Gets the "ClrdDVPMakeOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder getClrdDVPMakeOrder();
                
                /**
                 * True if has "ClrdDVPMakeOrder" element
                 */
                boolean isSetClrdDVPMakeOrder();
                
                /**
                 * Sets the "ClrdDVPMakeOrder" element
                 */
                void setClrdDVPMakeOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder clrdDVPMakeOrder);
                
                /**
                 * Appends and returns a new empty "ClrdDVPMakeOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder addNewClrdDVPMakeOrder();
                
                /**
                 * Unsets the "ClrdDVPMakeOrder" element
                 */
                void unsetClrdDVPMakeOrder();
                
                /**
                 * Gets the "ClrdDVPCancelOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder getClrdDVPCancelOrder();
                
                /**
                 * True if has "ClrdDVPCancelOrder" element
                 */
                boolean isSetClrdDVPCancelOrder();
                
                /**
                 * Sets the "ClrdDVPCancelOrder" element
                 */
                void setClrdDVPCancelOrder(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder clrdDVPCancelOrder);
                
                /**
                 * Appends and returns a new empty "ClrdDVPCancelOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder addNewClrdDVPCancelOrder();
                
                /**
                 * Unsets the "ClrdDVPCancelOrder" element
                 */
                void unsetClrdDVPCancelOrder();
                
                /**
                 * An XML ClrdDVPRequestOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ClrdDVPRequestOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClrdDVPRequestOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("clrddvprequestorderbb29elemtype");
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    java.math.BigInteger getDVPContractNo();
                    
                    /**
                     * Gets (as xml) the "DVPContractNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                    
                    /**
                     * Sets the "DVPContractNo" element
                     */
                    void setDVPContractNo(java.math.BigInteger dvpContractNo);
                    
                    /**
                     * Sets (as xml) the "DVPContractNo" element
                     */
                    void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                    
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
                     * Gets the "ClrdInstCode" element
                     */
                    java.lang.String getClrdInstCode();
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode();
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    void setClrdInstCode(java.lang.String clrdInstCode);
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPRequestOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ClrdDVPMakeOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ClrdDVPMakeOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClrdDVPMakeOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("clrddvpmakeorderaaf4elemtype");
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    java.math.BigInteger getDVPContractNo();
                    
                    /**
                     * Gets (as xml) the "DVPContractNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                    
                    /**
                     * Sets the "DVPContractNo" element
                     */
                    void setDVPContractNo(java.math.BigInteger dvpContractNo);
                    
                    /**
                     * Sets (as xml) the "DVPContractNo" element
                     */
                    void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                    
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
                     * Gets the "ClrdInstCode" element
                     */
                    java.lang.String getClrdInstCode();
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode();
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    void setClrdInstCode(java.lang.String clrdInstCode);
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode);
                    
                    /**
                     * Gets the "ClrdAmount" element
                     */
                    java.math.BigDecimal getClrdAmount();
                    
                    /**
                     * Gets (as xml) the "ClrdAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetClrdAmount();
                    
                    /**
                     * Sets the "ClrdAmount" element
                     */
                    void setClrdAmount(java.math.BigDecimal clrdAmount);
                    
                    /**
                     * Sets (as xml) the "ClrdAmount" element
                     */
                    void xsetClrdAmount(tr.com.mkk.ksp.common.message.v0005.AmountType clrdAmount);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPMakeOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ClrdDVPCancelOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ClrdDVPCancelOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClrdDVPCancelOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("clrddvpcancelordercba8elemtype");
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    java.math.BigInteger getDVPContractNo();
                    
                    /**
                     * Gets (as xml) the "DVPContractNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                    
                    /**
                     * Sets the "DVPContractNo" element
                     */
                    void setDVPContractNo(java.math.BigInteger dvpContractNo);
                    
                    /**
                     * Sets (as xml) the "DVPContractNo" element
                     */
                    void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                    
                    /**
                     * Gets the "ClrdInstCode" element
                     */
                    java.lang.String getClrdInstCode();
                    
                    /**
                     * Gets (as xml) the "ClrdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetClrdInstCode();
                    
                    /**
                     * Sets the "ClrdInstCode" element
                     */
                    void setClrdInstCode(java.lang.String clrdInstCode);
                    
                    /**
                     * Sets (as xml) the "ClrdInstCode" element
                     */
                    void xsetClrdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode clrdInstCode);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP.ClrdDVPCancelOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ClrdDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ChainDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface ChainDVP extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChainDVP.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("chaindvp6345elemtype");
                
                /**
                 * Gets array of all "CancelChainDVPOrder" elements
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[] getCancelChainDVPOrderArray();
                
                /**
                 * Gets ith "CancelChainDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder getCancelChainDVPOrderArray(int i);
                
                /**
                 * Returns number of "CancelChainDVPOrder" element
                 */
                int sizeOfCancelChainDVPOrderArray();
                
                /**
                 * Sets array of all "CancelChainDVPOrder" element
                 */
                void setCancelChainDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder[] cancelChainDVPOrderArray);
                
                /**
                 * Sets ith "CancelChainDVPOrder" element
                 */
                void setCancelChainDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder cancelChainDVPOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelChainDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder insertNewCancelChainDVPOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelChainDVPOrder" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder addNewCancelChainDVPOrder();
                
                /**
                 * Removes the ith "CancelChainDVPOrder" element
                 */
                void removeCancelChainDVPOrder(int i);
                
                /**
                 * Gets the "MakeChainDVP" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP getMakeChainDVP();
                
                /**
                 * True if has "MakeChainDVP" element
                 */
                boolean isSetMakeChainDVP();
                
                /**
                 * Sets the "MakeChainDVP" element
                 */
                void setMakeChainDVP(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP makeChainDVP);
                
                /**
                 * Appends and returns a new empty "MakeChainDVP" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP addNewMakeChainDVP();
                
                /**
                 * Unsets the "MakeChainDVP" element
                 */
                void unsetMakeChainDVP();
                
                /**
                 * An XML CancelChainDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CancelChainDVPOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelChainDVPOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cancelchaindvporder24c2elemtype");
                    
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
                     * Gets the "ChainNo" element
                     */
                    java.math.BigInteger getChainNo();
                    
                    /**
                     * Gets (as xml) the "ChainNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MessageId xgetChainNo();
                    
                    /**
                     * Sets the "ChainNo" element
                     */
                    void setChainNo(java.math.BigInteger chainNo);
                    
                    /**
                     * Sets (as xml) the "ChainNo" element
                     */
                    void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.MessageId chainNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.CancelChainDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML MakeChainDVP(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MakeChainDVP extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeChainDVP.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makechaindvpb37eelemtype");
                    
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
                     * Gets the "ChainMakeInstCode" element
                     */
                    java.lang.String getChainMakeInstCode();
                    
                    /**
                     * Gets (as xml) the "ChainMakeInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetChainMakeInstCode();
                    
                    /**
                     * Sets the "ChainMakeInstCode" element
                     */
                    void setChainMakeInstCode(java.lang.String chainMakeInstCode);
                    
                    /**
                     * Sets (as xml) the "ChainMakeInstCode" element
                     */
                    void xsetChainMakeInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode chainMakeInstCode);
                    
                    /**
                     * Gets the "ChainMakeInvsAccNo" element
                     */
                    java.lang.String getChainMakeInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "ChainMakeInvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetChainMakeInvsAccNo();
                    
                    /**
                     * Sets the "ChainMakeInvsAccNo" element
                     */
                    void setChainMakeInvsAccNo(java.lang.String chainMakeInvsAccNo);
                    
                    /**
                     * Sets (as xml) the "ChainMakeInvsAccNo" element
                     */
                    void xsetChainMakeInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber chainMakeInvsAccNo);
                    
                    /**
                     * Gets the "ChainMakeInvsSubAccNo" element
                     */
                    java.lang.String getChainMakeInvsSubAccNo();
                    
                    /**
                     * Gets (as xml) the "ChainMakeInvsSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetChainMakeInvsSubAccNo();
                    
                    /**
                     * Sets the "ChainMakeInvsSubAccNo" element
                     */
                    void setChainMakeInvsSubAccNo(java.lang.String chainMakeInvsSubAccNo);
                    
                    /**
                     * Sets (as xml) the "ChainMakeInvsSubAccNo" element
                     */
                    void xsetChainMakeInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode chainMakeInvsSubAccNo);
                    
                    /**
                     * Gets the "ChainNo" element
                     */
                    java.math.BigDecimal getChainNo();
                    
                    /**
                     * Gets (as xml) the "ChainNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetChainNo();
                    
                    /**
                     * Sets the "ChainNo" element
                     */
                    void setChainNo(java.math.BigDecimal chainNo);
                    
                    /**
                     * Sets (as xml) the "ChainNo" element
                     */
                    void xsetChainNo(tr.com.mkk.ksp.common.message.v0005.CRINumber chainNo);
                    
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
                     * Gets the "ChainDebitAmount" element
                     */
                    java.math.BigDecimal getChainDebitAmount();
                    
                    /**
                     * Gets (as xml) the "ChainDebitAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetChainDebitAmount();
                    
                    /**
                     * Sets the "ChainDebitAmount" element
                     */
                    void setChainDebitAmount(java.math.BigDecimal chainDebitAmount);
                    
                    /**
                     * Sets (as xml) the "ChainDebitAmount" element
                     */
                    void xsetChainDebitAmount(tr.com.mkk.ksp.common.message.v0005.AmountType chainDebitAmount);
                    
                    /**
                     * Gets array of all "MakeChainDVPOrder" elements
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[] getMakeChainDVPOrderArray();
                    
                    /**
                     * Gets ith "MakeChainDVPOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder getMakeChainDVPOrderArray(int i);
                    
                    /**
                     * Returns number of "MakeChainDVPOrder" element
                     */
                    int sizeOfMakeChainDVPOrderArray();
                    
                    /**
                     * Sets array of all "MakeChainDVPOrder" element
                     */
                    void setMakeChainDVPOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder[] makeChainDVPOrderArray);
                    
                    /**
                     * Sets ith "MakeChainDVPOrder" element
                     */
                    void setMakeChainDVPOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder makeChainDVPOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "MakeChainDVPOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder insertNewMakeChainDVPOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "MakeChainDVPOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder addNewMakeChainDVPOrder();
                    
                    /**
                     * Removes the ith "MakeChainDVPOrder" element
                     */
                    void removeMakeChainDVPOrder(int i);
                    
                    /**
                     * An XML MakeChainDVPOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface MakeChainDVPOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeChainDVPOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makechaindvporder2c6delemtype");
                      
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
                       * Gets the "DVPContractNo" element
                       */
                      java.math.BigInteger getDVPContractNo();
                      
                      /**
                       * Gets (as xml) the "DVPContractNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                      
                      /**
                       * Sets the "DVPContractNo" element
                       */
                      void setDVPContractNo(java.math.BigInteger dvpContractNo);
                      
                      /**
                       * Sets (as xml) the "DVPContractNo" element
                       */
                      void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                      
                      /**
                       * Gets the "AddOrCancel" element
                       */
                      java.lang.String getAddOrCancel();
                      
                      /**
                       * Gets (as xml) the "AddOrCancel" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.YesNo xgetAddOrCancel();
                      
                      /**
                       * Sets the "AddOrCancel" element
                       */
                      void setAddOrCancel(java.lang.String addOrCancel);
                      
                      /**
                       * Sets (as xml) the "AddOrCancel" element
                       */
                      void xsetAddOrCancel(tr.com.mkk.ksp.common.message.v0005.YesNo addOrCancel);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder newInstance() {
                          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP.MakeChainDVPOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP.MakeChainDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.ChainDVP) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML CancelDVPContract(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
             *
             * This is a complex type.
             */
            public interface CancelDVPContract extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelDVPContract.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceldvpcontractb6aeelemtype");
                
                /**
                 * Gets array of all "CancelDVPContractEntry" elements
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[] getCancelDVPContractEntryArray();
                
                /**
                 * Gets ith "CancelDVPContractEntry" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry getCancelDVPContractEntryArray(int i);
                
                /**
                 * Returns number of "CancelDVPContractEntry" element
                 */
                int sizeOfCancelDVPContractEntryArray();
                
                /**
                 * Sets array of all "CancelDVPContractEntry" element
                 */
                void setCancelDVPContractEntryArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry[] cancelDVPContractEntryArray);
                
                /**
                 * Sets ith "CancelDVPContractEntry" element
                 */
                void setCancelDVPContractEntryArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry cancelDVPContractEntry);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelDVPContractEntry" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry insertNewCancelDVPContractEntry(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelDVPContractEntry" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry addNewCancelDVPContractEntry();
                
                /**
                 * Removes the ith "CancelDVPContractEntry" element
                 */
                void removeCancelDVPContractEntry(int i);
                
                /**
                 * Gets array of all "ProcessCancelDVPContract" elements
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[] getProcessCancelDVPContractArray();
                
                /**
                 * Gets ith "ProcessCancelDVPContract" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract getProcessCancelDVPContractArray(int i);
                
                /**
                 * Returns number of "ProcessCancelDVPContract" element
                 */
                int sizeOfProcessCancelDVPContractArray();
                
                /**
                 * Sets array of all "ProcessCancelDVPContract" element
                 */
                void setProcessCancelDVPContractArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract[] processCancelDVPContractArray);
                
                /**
                 * Sets ith "ProcessCancelDVPContract" element
                 */
                void setProcessCancelDVPContractArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract processCancelDVPContract);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessCancelDVPContract" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract insertNewProcessCancelDVPContract(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessCancelDVPContract" element
                 */
                tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract addNewProcessCancelDVPContract();
                
                /**
                 * Removes the ith "ProcessCancelDVPContract" element
                 */
                void removeProcessCancelDVPContract(int i);
                
                /**
                 * An XML CancelDVPContractEntry(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CancelDVPContractEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelDVPContractEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("canceldvpcontractentry8506elemtype");
                    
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
                     * Gets the "DVPContractNo" element
                     */
                    java.math.BigInteger getDVPContractNo();
                    
                    /**
                     * Gets (as xml) the "DVPContractNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetDVPContractNo();
                    
                    /**
                     * Sets the "DVPContractNo" element
                     */
                    void setDVPContractNo(java.math.BigInteger dvpContractNo);
                    
                    /**
                     * Sets (as xml) the "DVPContractNo" element
                     */
                    void xsetDVPContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber dvpContractNo);
                    
                    /**
                     * Gets the "Explanation" element
                     */
                    java.lang.String getExplanation();
                    
                    /**
                     * Gets (as xml) the "Explanation" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation();
                    
                    /**
                     * Sets the "Explanation" element
                     */
                    void setExplanation(java.lang.String explanation);
                    
                    /**
                     * Sets (as xml) the "Explanation" element
                     */
                    void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.CancelDVPContractEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ProcessCancelDVPContract(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ProcessCancelDVPContract extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessCancelDVPContract.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processcanceldvpcontract94b1elemtype");
                    
                    /**
                     * Gets the "Purpose" element
                     */
                    java.lang.String getPurpose();
                    
                    /**
                     * Gets (as xml) the "Purpose" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType xgetPurpose();
                    
                    /**
                     * Sets the "Purpose" element
                     */
                    void setPurpose(java.lang.String purpose);
                    
                    /**
                     * Sets (as xml) the "Purpose" element
                     */
                    void xsetPurpose(tr.com.mkk.ksp.common.message.v0005.CancelApprovePurposeType purpose);
                    
                    /**
                     * Gets array of all "ProcessCancelDVPContractOrder" elements
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[] getProcessCancelDVPContractOrderArray();
                    
                    /**
                     * Gets ith "ProcessCancelDVPContractOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder getProcessCancelDVPContractOrderArray(int i);
                    
                    /**
                     * Returns number of "ProcessCancelDVPContractOrder" element
                     */
                    int sizeOfProcessCancelDVPContractOrderArray();
                    
                    /**
                     * Sets array of all "ProcessCancelDVPContractOrder" element
                     */
                    void setProcessCancelDVPContractOrderArray(tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder[] processCancelDVPContractOrderArray);
                    
                    /**
                     * Sets ith "ProcessCancelDVPContractOrder" element
                     */
                    void setProcessCancelDVPContractOrderArray(int i, tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder processCancelDVPContractOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ProcessCancelDVPContractOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder insertNewProcessCancelDVPContractOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ProcessCancelDVPContractOrder" element
                     */
                    tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder addNewProcessCancelDVPContractOrder();
                    
                    /**
                     * Removes the ith "ProcessCancelDVPContractOrder" element
                     */
                    void removeProcessCancelDVPContractOrder(int i);
                    
                    /**
                     * An XML ProcessCancelDVPContractOrder(@http://ksp.mkk.com.tr/dvp/message/SV/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface ProcessCancelDVPContractOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessCancelDVPContractOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processcanceldvpcontractordere53eelemtype");
                      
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
                       * Gets the "RelatedContractNo" element
                       */
                      java.math.BigInteger getRelatedContractNo();
                      
                      /**
                       * Gets (as xml) the "RelatedContractNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DVPContractNumber xgetRelatedContractNo();
                      
                      /**
                       * Sets the "RelatedContractNo" element
                       */
                      void setRelatedContractNo(java.math.BigInteger relatedContractNo);
                      
                      /**
                       * Sets (as xml) the "RelatedContractNo" element
                       */
                      void xsetRelatedContractNo(tr.com.mkk.ksp.common.message.v0005.DVPContractNumber relatedContractNo);
                      
                      /**
                       * Gets the "Explanation" element
                       */
                      java.lang.String getExplanation();
                      
                      /**
                       * Gets (as xml) the "Explanation" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetExplanation();
                      
                      /**
                       * True if has "Explanation" element
                       */
                      boolean isSetExplanation();
                      
                      /**
                       * Sets the "Explanation" element
                       */
                      void setExplanation(java.lang.String explanation);
                      
                      /**
                       * Sets (as xml) the "Explanation" element
                       */
                      void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.DescriptionType explanation);
                      
                      /**
                       * Unsets the "Explanation" element
                       */
                      void unsetExplanation();
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder newInstance() {
                          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract.ProcessCancelDVPContractOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract newInstance() {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract.ProcessCancelDVPContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract newInstance() {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody.CancelDVPContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody newInstance() {
                  return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage.DVPTransferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage newInstance() {
              return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument.DVPTransferMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument newInstance() {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.dvp.message.sv.v0005.DVPTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
