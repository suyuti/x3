/*
 * An XML document type.
 * Localname: PledgeeLienor
 * Namespace: http://ksp.mkk.com.tr/collateral/message/RT/v0_005
 * Java type: tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.collateral.message.rt.v0005;


/**
 * A document containing one PledgeeLienor(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005) element.
 *
 * This is a complex type.
 */
public interface PledgeeLienorDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PledgeeLienorDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pledgeelienor156cdoctype");
    
    /**
     * Gets the "PledgeeLienor" element
     */
    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor getPledgeeLienor();
    
    /**
     * Sets the "PledgeeLienor" element
     */
    void setPledgeeLienor(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeeLienor);
    
    /**
     * Appends and returns a new empty "PledgeeLienor" element
     */
    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor addNewPledgeeLienor();
    
    /**
     * An XML PledgeeLienor(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
     *
     * This is a complex type.
     */
    public interface PledgeeLienor extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PledgeeLienor.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pledgeelienor0b4belemtype");
        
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
         * Gets the "PledgeeLienorBody" element
         */
        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody getPledgeeLienorBody();
        
        /**
         * Sets the "PledgeeLienorBody" element
         */
        void setPledgeeLienorBody(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeeLienorBody);
        
        /**
         * Appends and returns a new empty "PledgeeLienorBody" element
         */
        tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody addNewPledgeeLienorBody();
        
        /**
         * An XML PledgeeLienorBody(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
         *
         * This is a complex type.
         */
        public interface PledgeeLienorBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PledgeeLienorBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pledgeelienorbody30a8elemtype");
            
            /**
             * Gets the "NewPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL getNewPL();
            
            /**
             * True if has "NewPL" element
             */
            boolean isSetNewPL();
            
            /**
             * Sets the "NewPL" element
             */
            void setNewPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL newPL);
            
            /**
             * Appends and returns a new empty "NewPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL addNewNewPL();
            
            /**
             * Unsets the "NewPL" element
             */
            void unsetNewPL();
            
            /**
             * Gets the "ExitPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL getExitPL();
            
            /**
             * True if has "ExitPL" element
             */
            boolean isSetExitPL();
            
            /**
             * Sets the "ExitPL" element
             */
            void setExitPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL exitPL);
            
            /**
             * Appends and returns a new empty "ExitPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL addNewExitPL();
            
            /**
             * Unsets the "ExitPL" element
             */
            void unsetExitPL();
            
            /**
             * Gets the "SellPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL getSellPL();
            
            /**
             * True if has "SellPL" element
             */
            boolean isSetSellPL();
            
            /**
             * Sets the "SellPL" element
             */
            void setSellPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL sellPL);
            
            /**
             * Appends and returns a new empty "SellPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL addNewSellPL();
            
            /**
             * Unsets the "SellPL" element
             */
            void unsetSellPL();
            
            /**
             * Gets the "SoldCancelPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL getSoldCancelPL();
            
            /**
             * True if has "SoldCancelPL" element
             */
            boolean isSetSoldCancelPL();
            
            /**
             * Sets the "SoldCancelPL" element
             */
            void setSoldCancelPL(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL soldCancelPL);
            
            /**
             * Appends and returns a new empty "SoldCancelPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL addNewSoldCancelPL();
            
            /**
             * Unsets the "SoldCancelPL" element
             */
            void unsetSoldCancelPL();
            
            /**
             * Gets the "ProratableSell" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell getProratableSell();
            
            /**
             * True if has "ProratableSell" element
             */
            boolean isSetProratableSell();
            
            /**
             * Sets the "ProratableSell" element
             */
            void setProratableSell(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell proratableSell);
            
            /**
             * Appends and returns a new empty "ProratableSell" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell addNewProratableSell();
            
            /**
             * Unsets the "ProratableSell" element
             */
            void unsetProratableSell();
            
            /**
             * Gets array of all "ProcessPL" elements
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] getProcessPLArray();
            
            /**
             * Gets ith "ProcessPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL getProcessPLArray(int i);
            
            /**
             * Returns number of "ProcessPL" element
             */
            int sizeOfProcessPLArray();
            
            /**
             * Sets array of all "ProcessPL" element
             */
            void setProcessPLArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL[] processPLArray);
            
            /**
             * Sets ith "ProcessPL" element
             */
            void setProcessPLArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL processPL);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ProcessPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL insertNewProcessPL(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ProcessPL" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL addNewProcessPL();
            
            /**
             * Removes the ith "ProcessPL" element
             */
            void removeProcessPL(int i);
            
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
             * Gets the "RequestInternalTransferOfCollateral" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral getRequestInternalTransferOfCollateral();
            
            /**
             * True if has "RequestInternalTransferOfCollateral" element
             */
            boolean isSetRequestInternalTransferOfCollateral();
            
            /**
             * Sets the "RequestInternalTransferOfCollateral" element
             */
            void setRequestInternalTransferOfCollateral(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral requestInternalTransferOfCollateral);
            
            /**
             * Appends and returns a new empty "RequestInternalTransferOfCollateral" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral addNewRequestInternalTransferOfCollateral();
            
            /**
             * Unsets the "RequestInternalTransferOfCollateral" element
             */
            void unsetRequestInternalTransferOfCollateral();
            
            /**
             * Gets the "RequestBackUpMbrTransferOfCollateral" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral getRequestBackUpMbrTransferOfCollateral();
            
            /**
             * True if has "RequestBackUpMbrTransferOfCollateral" element
             */
            boolean isSetRequestBackUpMbrTransferOfCollateral();
            
            /**
             * Sets the "RequestBackUpMbrTransferOfCollateral" element
             */
            void setRequestBackUpMbrTransferOfCollateral(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral requestBackUpMbrTransferOfCollateral);
            
            /**
             * Appends and returns a new empty "RequestBackUpMbrTransferOfCollateral" element
             */
            tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral addNewRequestBackUpMbrTransferOfCollateral();
            
            /**
             * Unsets the "RequestBackUpMbrTransferOfCollateral" element
             */
            void unsetRequestBackUpMbrTransferOfCollateral();
            
            /**
             * An XML NewPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface NewPL extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewPL.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newpl29c0elemtype");
                
                /**
                 * Gets the "NewPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry getNewPLEntry();
                
                /**
                 * Sets the "NewPLEntry" element
                 */
                void setNewPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry newPLEntry);
                
                /**
                 * Appends and returns a new empty "NewPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry addNewNewPLEntry();
                
                /**
                 * An XML NewPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface NewPLEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewPLEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newplentry0a8eelemtype");
                    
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
                     * Gets the "CsdInstCode" element
                     */
                    java.lang.String getCsdInstCode();
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    void setCsdInstCode(java.lang.String csdInstCode);
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    java.lang.String getCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo();
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    void setCsdAccNo(java.lang.String csdAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo);
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    java.lang.String getCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetCsdSubAccNo();
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    void setCsdSubAccNo(java.lang.String csdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    void xsetCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode csdSubAccNo);
                    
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
                     * Gets array of all "NewPLEntryOrder" elements
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] getNewPLEntryOrderArray();
                    
                    /**
                     * Gets ith "NewPLEntryOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder getNewPLEntryOrderArray(int i);
                    
                    /**
                     * Returns number of "NewPLEntryOrder" element
                     */
                    int sizeOfNewPLEntryOrderArray();
                    
                    /**
                     * Sets array of all "NewPLEntryOrder" element
                     */
                    void setNewPLEntryOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] newPLEntryOrderArray);
                    
                    /**
                     * Sets ith "NewPLEntryOrder" element
                     */
                    void setNewPLEntryOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder newPLEntryOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "NewPLEntryOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder insertNewNewPLEntryOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "NewPLEntryOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder addNewNewPLEntryOrder();
                    
                    /**
                     * Removes the ith "NewPLEntryOrder" element
                     */
                    void removeNewPLEntryOrder(int i);
                    
                    /**
                     * An XML NewPLEntryOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface NewPLEntryOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewPLEntryOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newplentryorder3392elemtype");
                      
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
                       * Gets the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                      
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
                       * Gets the "PLSendAccNo" element
                       */
                      java.lang.String getPLSendAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      void setPLSendAccNo(java.lang.String plSendAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                      
                      /**
                       * Gets the "PLSendSubAccNo" element
                       */
                      java.lang.String getPLSendSubAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendSubAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo();
                      
                      /**
                       * Sets the "PLSendSubAccNo" element
                       */
                      void setPLSendSubAccNo(java.lang.String plSendSubAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendSubAccNo" element
                       */
                      void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo);
                      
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
                       * Gets the "SecSendInstDesc" element
                       */
                      java.lang.String getSecSendInstDesc();
                      
                      /**
                       * Gets (as xml) the "SecSendInstDesc" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSecSendInstDesc();
                      
                      /**
                       * Sets the "SecSendInstDesc" element
                       */
                      void setSecSendInstDesc(java.lang.String secSendInstDesc);
                      
                      /**
                       * Sets (as xml) the "SecSendInstDesc" element
                       */
                      void xsetSecSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType secSendInstDesc);
                      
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
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ExitPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface ExitPL extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExitPL.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exitplf592elemtype");
                
                /**
                 * Gets the "ExitPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry getExitPLEntry();
                
                /**
                 * Sets the "ExitPLEntry" element
                 */
                void setExitPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry exitPLEntry);
                
                /**
                 * Appends and returns a new empty "ExitPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry addNewExitPLEntry();
                
                /**
                 * An XML ExitPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ExitPLEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExitPLEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exitplentrye2d6elemtype");
                    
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
                     * Gets the "CsdInstCode" element
                     */
                    java.lang.String getCsdInstCode();
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    void setCsdInstCode(java.lang.String csdInstCode);
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
                    
                    /**
                     * Gets the "PLCsdAccNo" element
                     */
                    java.lang.String getPLCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "PLCsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCsdAccNo();
                    
                    /**
                     * Sets the "PLCsdAccNo" element
                     */
                    void setPLCsdAccNo(java.lang.String plCsdAccNo);
                    
                    /**
                     * Sets (as xml) the "PLCsdAccNo" element
                     */
                    void xsetPLCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCsdAccNo);
                    
                    /**
                     * Gets the "PLCsdSubAccNo" element
                     */
                    java.lang.String getPLCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "PLCsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCsdSubAccNo();
                    
                    /**
                     * Sets the "PLCsdSubAccNo" element
                     */
                    void setPLCsdSubAccNo(java.lang.String plCsdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "PLCsdSubAccNo" element
                     */
                    void xsetPLCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCsdSubAccNo);
                    
                    /**
                     * Gets array of all "ExitPLOrder" elements
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] getExitPLOrderArray();
                    
                    /**
                     * Gets ith "ExitPLOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder getExitPLOrderArray(int i);
                    
                    /**
                     * Returns number of "ExitPLOrder" element
                     */
                    int sizeOfExitPLOrderArray();
                    
                    /**
                     * Sets array of all "ExitPLOrder" element
                     */
                    void setExitPLOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] exitPLOrderArray);
                    
                    /**
                     * Sets ith "ExitPLOrder" element
                     */
                    void setExitPLOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder exitPLOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ExitPLOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder insertNewExitPLOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ExitPLOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder addNewExitPLOrder();
                    
                    /**
                     * Removes the ith "ExitPLOrder" element
                     */
                    void removeExitPLOrder(int i);
                    
                    /**
                     * An XML ExitPLOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface ExitPLOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExitPLOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exitplorder0ef6elemtype");
                      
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
                       * Gets the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                      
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
                       * Gets the "PLSendAccNo" element
                       */
                      java.lang.String getPLSendAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      void setPLSendAccNo(java.lang.String plSendAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                      
                      /**
                       * Gets the "PLSendSubAccNo" element
                       */
                      java.lang.String getPLSendSubAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendSubAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo();
                      
                      /**
                       * Sets the "PLSendSubAccNo" element
                       */
                      void setPLSendSubAccNo(java.lang.String plSendSubAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendSubAccNo" element
                       */
                      void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo);
                      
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
                       * Gets the "SecSendInstDesc" element
                       */
                      java.lang.String getSecSendInstDesc();
                      
                      /**
                       * Gets (as xml) the "SecSendInstDesc" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSecSendInstDesc();
                      
                      /**
                       * Sets the "SecSendInstDesc" element
                       */
                      void setSecSendInstDesc(java.lang.String secSendInstDesc);
                      
                      /**
                       * Sets (as xml) the "SecSendInstDesc" element
                       */
                      void xsetSecSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType secSendInstDesc);
                      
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
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SellPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface SellPL extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SellPL.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sellpl09deelemtype");
                
                /**
                 * Gets the "SellPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry getSellPLEntry();
                
                /**
                 * Sets the "SellPLEntry" element
                 */
                void setSellPLEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry sellPLEntry);
                
                /**
                 * Appends and returns a new empty "SellPLEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry addNewSellPLEntry();
                
                /**
                 * An XML SellPLEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface SellPLEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SellPLEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sellplentry966eelemtype");
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    java.lang.String getCsdInstCode();
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    void setCsdInstCode(java.lang.String csdInstCode);
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
                    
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
                     * Gets the "CsdPortAccNo" element
                     */
                    java.lang.String getCsdPortAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdPortAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdPortAccNo();
                    
                    /**
                     * Sets the "CsdPortAccNo" element
                     */
                    void setCsdPortAccNo(java.lang.String csdPortAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdPortAccNo" element
                     */
                    void xsetCsdPortAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdPortAccNo);
                    
                    /**
                     * Gets the "CsdPortSubAccNo" element
                     */
                    java.lang.String getCsdPortSubAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdPortSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetCsdPortSubAccNo();
                    
                    /**
                     * Sets the "CsdPortSubAccNo" element
                     */
                    void setCsdPortSubAccNo(java.lang.String csdPortSubAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdPortSubAccNo" element
                     */
                    void xsetCsdPortSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode csdPortSubAccNo);
                    
                    /**
                     * Gets the "PLCsdAccNo" element
                     */
                    java.lang.String getPLCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "PLCsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLCsdAccNo();
                    
                    /**
                     * Sets the "PLCsdAccNo" element
                     */
                    void setPLCsdAccNo(java.lang.String plCsdAccNo);
                    
                    /**
                     * Sets (as xml) the "PLCsdAccNo" element
                     */
                    void xsetPLCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plCsdAccNo);
                    
                    /**
                     * Gets the "PLCsdSubAccNo" element
                     */
                    java.lang.String getPLCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "PLCsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLCsdSubAccNo();
                    
                    /**
                     * Sets the "PLCsdSubAccNo" element
                     */
                    void setPLCsdSubAccNo(java.lang.String plCsdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "PLCsdSubAccNo" element
                     */
                    void xsetPLCsdSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plCsdSubAccNo);
                    
                    /**
                     * Gets the "PLRef" element
                     */
                    java.lang.String getPLRef();
                    
                    /**
                     * Gets (as xml) the "PLRef" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MessageReference xgetPLRef();
                    
                    /**
                     * Sets the "PLRef" element
                     */
                    void setPLRef(java.lang.String plRef);
                    
                    /**
                     * Sets (as xml) the "PLRef" element
                     */
                    void xsetPLRef(tr.com.mkk.ksp.common.message.v0005.MessageReference plRef);
                    
                    /**
                     * Gets array of all "SellSecurityOrder" elements
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] getSellSecurityOrderArray();
                    
                    /**
                     * Gets ith "SellSecurityOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder getSellSecurityOrderArray(int i);
                    
                    /**
                     * Returns number of "SellSecurityOrder" element
                     */
                    int sizeOfSellSecurityOrderArray();
                    
                    /**
                     * Sets array of all "SellSecurityOrder" element
                     */
                    void setSellSecurityOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] sellSecurityOrderArray);
                    
                    /**
                     * Sets ith "SellSecurityOrder" element
                     */
                    void setSellSecurityOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder sellSecurityOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "SellSecurityOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder insertNewSellSecurityOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "SellSecurityOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder addNewSellSecurityOrder();
                    
                    /**
                     * Removes the ith "SellSecurityOrder" element
                     */
                    void removeSellSecurityOrder(int i);
                    
                    /**
                     * An XML SellSecurityOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface SellSecurityOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SellSecurityOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sellsecurityorderf076elemtype");
                      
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
                       * Gets the "PLSendAccNo" element
                       */
                      java.lang.String getPLSendAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                      
                      /**
                       * True if has "PLSendAccNo" element
                       */
                      boolean isSetPLSendAccNo();
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      void setPLSendAccNo(java.lang.String plSendAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                      
                      /**
                       * Unsets the "PLSendAccNo" element
                       */
                      void unsetPLSendAccNo();
                      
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
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SoldCancelPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface SoldCancelPL extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SoldCancelPL.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("soldcancelplb242elemtype");
                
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
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SoldCancelPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProratableSell(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface ProratableSell extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProratableSell.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("proratableselldbc8elemtype");
                
                /**
                 * Gets the "ProratableSellEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry getProratableSellEntry();
                
                /**
                 * Sets the "ProratableSellEntry" element
                 */
                void setProratableSellEntry(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry proratableSellEntry);
                
                /**
                 * Appends and returns a new empty "ProratableSellEntry" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry addNewProratableSellEntry();
                
                /**
                 * An XML ProratableSellEntry(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ProratableSellEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProratableSellEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("proratablesellentryfec2elemtype");
                    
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
                     * Gets array of all "SellCorrectOrder" elements
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[] getSellCorrectOrderArray();
                    
                    /**
                     * Gets ith "SellCorrectOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder getSellCorrectOrderArray(int i);
                    
                    /**
                     * Returns number of "SellCorrectOrder" element
                     */
                    int sizeOfSellCorrectOrderArray();
                    
                    /**
                     * Sets array of all "SellCorrectOrder" element
                     */
                    void setSellCorrectOrderArray(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder[] sellCorrectOrderArray);
                    
                    /**
                     * Sets ith "SellCorrectOrder" element
                     */
                    void setSellCorrectOrderArray(int i, tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder sellCorrectOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "SellCorrectOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder insertNewSellCorrectOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "SellCorrectOrder" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder addNewSellCorrectOrder();
                    
                    /**
                     * Removes the ith "SellCorrectOrder" element
                     */
                    void removeSellCorrectOrder(int i);
                    
                    /**
                     * An XML SellCorrectOrder(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface SellCorrectOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SellCorrectOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sellcorrectorder9574elemtype");
                      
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
                       * Gets the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                      
                      /**
                       * Gets (as xml) the "PLReason" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                      
                      /**
                       * Sets the "PLReason" element
                       */
                      void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                      
                      /**
                       * Sets (as xml) the "PLReason" element
                       */
                      void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                      
                      /**
                       * Gets the "PLSendAccNo" element
                       */
                      java.lang.String getPLSendAccNo();
                      
                      /**
                       * Gets (as xml) the "PLSendAccNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                      
                      /**
                       * Sets the "PLSendAccNo" element
                       */
                      void setPLSendAccNo(java.lang.String plSendAccNo);
                      
                      /**
                       * Sets (as xml) the "PLSendAccNo" element
                       */
                      void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                      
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
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry.SellCorrectOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell.ProratableSellEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProratableSell) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessPL(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessPL extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessPL.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processpl05d1elemtype");
                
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
                 * Gets the "Explanation" element
                 */
                java.lang.String getExplanation();
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetExplanation();
                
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
                void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType explanation);
                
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
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ProcessPL) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RequestInternalTransferOfCollateral(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface RequestInternalTransferOfCollateral extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestInternalTransferOfCollateral.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("requestinternaltransferofcollateralabb7elemtype");
                
                /**
                 * Gets the "RequestPLTransfer" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer getRequestPLTransfer();
                
                /**
                 * Sets the "RequestPLTransfer" element
                 */
                void setRequestPLTransfer(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer requestPLTransfer);
                
                /**
                 * Appends and returns a new empty "RequestPLTransfer" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer addNewRequestPLTransfer();
                
                /**
                 * An XML RequestPLTransfer(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface RequestPLTransfer extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestPLTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("requestpltransfer62d5elemtype");
                    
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
                     * Gets the "PLSendAccNo" element
                     */
                    java.lang.String getPLSendAccNo();
                    
                    /**
                     * Gets (as xml) the "PLSendAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                    
                    /**
                     * Sets the "PLSendAccNo" element
                     */
                    void setPLSendAccNo(java.lang.String plSendAccNo);
                    
                    /**
                     * Sets (as xml) the "PLSendAccNo" element
                     */
                    void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                    
                    /**
                     * Gets the "PLSendSubAccNo" element
                     */
                    java.lang.String getPLSendSubAccNo();
                    
                    /**
                     * Gets (as xml) the "PLSendSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo();
                    
                    /**
                     * Sets the "PLSendSubAccNo" element
                     */
                    void setPLSendSubAccNo(java.lang.String plSendSubAccNo);
                    
                    /**
                     * Sets (as xml) the "PLSendSubAccNo" element
                     */
                    void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo);
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    java.lang.String getCsdInstCode();
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    void setCsdInstCode(java.lang.String csdInstCode);
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    java.lang.String getCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo();
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    void setCsdAccNo(java.lang.String csdAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo);
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo.Enum getCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo xgetCsdSubAccNo();
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    void setCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo.Enum csdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    void xsetCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo csdSubAccNo);
                    
                    /**
                     * Gets the "NewCsdAccNo" element
                     */
                    java.lang.String getNewCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "NewCsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetNewCsdAccNo();
                    
                    /**
                     * Sets the "NewCsdAccNo" element
                     */
                    void setNewCsdAccNo(java.lang.String newCsdAccNo);
                    
                    /**
                     * Sets (as xml) the "NewCsdAccNo" element
                     */
                    void xsetNewCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber newCsdAccNo);
                    
                    /**
                     * Gets the "NewCsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo.Enum getNewCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "NewCsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo xgetNewCsdSubAccNo();
                    
                    /**
                     * Sets the "NewCsdSubAccNo" element
                     */
                    void setNewCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo.Enum newCsdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "NewCsdSubAccNo" element
                     */
                    void xsetNewCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo newCsdSubAccNo);
                    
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
                     * Gets the "PLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                    
                    /**
                     * Gets (as xml) the "PLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                    
                    /**
                     * Sets the "PLReason" element
                     */
                    void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                    
                    /**
                     * Sets (as xml) the "PLReason" element
                     */
                    void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                    
                    /**
                     * Gets the "NewPLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getNewPLReason();
                    
                    /**
                     * Gets (as xml) the "NewPLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetNewPLReason();
                    
                    /**
                     * Sets the "NewPLReason" element
                     */
                    void setNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum newPLReason);
                    
                    /**
                     * Sets (as xml) the "NewPLReason" element
                     */
                    void xsetNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode newPLReason);
                    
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
                     * An XML CsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$CsdSubAccNo.
                     */
                    public interface CsdSubAccNo extends tr.com.mkk.ksp.common.message.v0005.SubAccountCode
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CsdSubAccNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("csdsubaccnoacf3elemtype");
                      
                      org.apache.xmlbeans.StringEnumAbstractBase enumValue();
                      void set(org.apache.xmlbeans.StringEnumAbstractBase e);
                      
                      static final Enum RHNA = Enum.forString("RHNA");
                      
                      static final int INT_RHNA = Enum.INT_RHNA;
                      
                      /**
                       * Enumeration value class for tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$CsdSubAccNo.
                       * These enum values can be used as follows:
                       * <pre>
                       * enum.toString(); // returns the string value of the enum
                       * enum.intValue(); // returns an int value, useful for switches
                       * // e.g., case Enum.INT_RHNA
                       * Enum.forString(s); // returns the enum value for a string
                       * Enum.forInt(i); // returns the enum value for an int
                       * </pre>
                       * Enumeration objects are immutable singleton objects that
                       * can be compared using == object equality. They have no
                       * public constructor. See the constants defined within this
                       * class for all the valid values.
                       */
                      static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
                      {
                        /**
                         * Returns the enum value for a string, or null if none.
                         */
                        public static Enum forString(java.lang.String s)
                            { return (Enum)table.forString(s); }
                        /**
                         * Returns the enum value corresponding to an int, or null if none.
                         */
                        public static Enum forInt(int i)
                            { return (Enum)table.forInt(i); }
                        
                        private Enum(java.lang.String s, int i)
                            { super(s, i); }
                        
                        static final int INT_RHNA = 1;
                        
                        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                            new org.apache.xmlbeans.StringEnumAbstractBase.Table
                        (
                          new Enum[]
                          {
                            new Enum("RHNA", INT_RHNA),
                          }
                        );
                        private static final long serialVersionUID = 1L;
                        private java.lang.Object readResolve() { return forInt(intValue()); } 
                      }
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.CsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML NewCsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$NewCsdSubAccNo.
                     */
                    public interface NewCsdSubAccNo extends tr.com.mkk.ksp.common.message.v0005.SubAccountCode
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewCsdSubAccNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newcsdsubaccno2e43elemtype");
                      
                      org.apache.xmlbeans.StringEnumAbstractBase enumValue();
                      void set(org.apache.xmlbeans.StringEnumAbstractBase e);
                      
                      static final Enum RHNA = Enum.forString("RHNA");
                      
                      static final int INT_RHNA = Enum.INT_RHNA;
                      
                      /**
                       * Enumeration value class for tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestInternalTransferOfCollateral$RequestPLTransfer$NewCsdSubAccNo.
                       * These enum values can be used as follows:
                       * <pre>
                       * enum.toString(); // returns the string value of the enum
                       * enum.intValue(); // returns an int value, useful for switches
                       * // e.g., case Enum.INT_RHNA
                       * Enum.forString(s); // returns the enum value for a string
                       * Enum.forInt(i); // returns the enum value for an int
                       * </pre>
                       * Enumeration objects are immutable singleton objects that
                       * can be compared using == object equality. They have no
                       * public constructor. See the constants defined within this
                       * class for all the valid values.
                       */
                      static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
                      {
                        /**
                         * Returns the enum value for a string, or null if none.
                         */
                        public static Enum forString(java.lang.String s)
                            { return (Enum)table.forString(s); }
                        /**
                         * Returns the enum value corresponding to an int, or null if none.
                         */
                        public static Enum forInt(int i)
                            { return (Enum)table.forInt(i); }
                        
                        private Enum(java.lang.String s, int i)
                            { super(s, i); }
                        
                        static final int INT_RHNA = 1;
                        
                        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                            new org.apache.xmlbeans.StringEnumAbstractBase.Table
                        (
                          new Enum[]
                          {
                            new Enum("RHNA", INT_RHNA),
                          }
                        );
                        private static final long serialVersionUID = 1L;
                        private java.lang.Object readResolve() { return forInt(intValue()); } 
                      }
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer.NewCsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral.RequestPLTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestInternalTransferOfCollateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RequestBackUpMbrTransferOfCollateral(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
             *
             * This is a complex type.
             */
            public interface RequestBackUpMbrTransferOfCollateral extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestBackUpMbrTransferOfCollateral.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("requestbackupmbrtransferofcollateral1d47elemtype");
                
                /**
                 * Gets the "RequestBackupPLTransfer" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer getRequestBackupPLTransfer();
                
                /**
                 * Sets the "RequestBackupPLTransfer" element
                 */
                void setRequestBackupPLTransfer(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer requestBackupPLTransfer);
                
                /**
                 * Appends and returns a new empty "RequestBackupPLTransfer" element
                 */
                tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer addNewRequestBackupPLTransfer();
                
                /**
                 * An XML RequestBackupPLTransfer(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface RequestBackupPLTransfer extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestBackupPLTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("requestbackuppltransfer888belemtype");
                    
                    /**
                     * Gets the "CsdInstCode" element
                     */
                    java.lang.String getCsdInstCode();
                    
                    /**
                     * Gets (as xml) the "CsdInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetCsdInstCode();
                    
                    /**
                     * Sets the "CsdInstCode" element
                     */
                    void setCsdInstCode(java.lang.String csdInstCode);
                    
                    /**
                     * Sets (as xml) the "CsdInstCode" element
                     */
                    void xsetCsdInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode csdInstCode);
                    
                    /**
                     * Gets the "CsdAccNo" element
                     */
                    java.lang.String getCsdAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetCsdAccNo();
                    
                    /**
                     * Sets the "CsdAccNo" element
                     */
                    void setCsdAccNo(java.lang.String csdAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdAccNo" element
                     */
                    void xsetCsdAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber csdAccNo);
                    
                    /**
                     * Gets the "CsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo.Enum getCsdSubAccNo();
                    
                    /**
                     * Gets (as xml) the "CsdSubAccNo" element
                     */
                    tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo xgetCsdSubAccNo();
                    
                    /**
                     * Sets the "CsdSubAccNo" element
                     */
                    void setCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo.Enum csdSubAccNo);
                    
                    /**
                     * Sets (as xml) the "CsdSubAccNo" element
                     */
                    void xsetCsdSubAccNo(tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo csdSubAccNo);
                    
                    /**
                     * Gets the "PLSendInstCode" element
                     */
                    java.lang.String getPLSendInstCode();
                    
                    /**
                     * Gets (as xml) the "PLSendInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetPLSendInstCode();
                    
                    /**
                     * Sets the "PLSendInstCode" element
                     */
                    void setPLSendInstCode(java.lang.String plSendInstCode);
                    
                    /**
                     * Sets (as xml) the "PLSendInstCode" element
                     */
                    void xsetPLSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode plSendInstCode);
                    
                    /**
                     * Gets the "PLSendAccNo" element
                     */
                    java.lang.String getPLSendAccNo();
                    
                    /**
                     * Gets (as xml) the "PLSendAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetPLSendAccNo();
                    
                    /**
                     * Sets the "PLSendAccNo" element
                     */
                    void setPLSendAccNo(java.lang.String plSendAccNo);
                    
                    /**
                     * Sets (as xml) the "PLSendAccNo" element
                     */
                    void xsetPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber plSendAccNo);
                    
                    /**
                     * Gets the "PLSendSubAccNo" element
                     */
                    java.lang.String getPLSendSubAccNo();
                    
                    /**
                     * Gets (as xml) the "PLSendSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetPLSendSubAccNo();
                    
                    /**
                     * Sets the "PLSendSubAccNo" element
                     */
                    void setPLSendSubAccNo(java.lang.String plSendSubAccNo);
                    
                    /**
                     * Sets (as xml) the "PLSendSubAccNo" element
                     */
                    void xsetPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode plSendSubAccNo);
                    
                    /**
                     * Gets the "NewPLSendInstCode" element
                     */
                    java.lang.String getNewPLSendInstCode();
                    
                    /**
                     * Gets (as xml) the "NewPLSendInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetNewPLSendInstCode();
                    
                    /**
                     * Sets the "NewPLSendInstCode" element
                     */
                    void setNewPLSendInstCode(java.lang.String newPLSendInstCode);
                    
                    /**
                     * Sets (as xml) the "NewPLSendInstCode" element
                     */
                    void xsetNewPLSendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode newPLSendInstCode);
                    
                    /**
                     * Gets the "NewPLSendAccNo" element
                     */
                    java.lang.String getNewPLSendAccNo();
                    
                    /**
                     * Gets (as xml) the "NewPLSendAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetNewPLSendAccNo();
                    
                    /**
                     * Sets the "NewPLSendAccNo" element
                     */
                    void setNewPLSendAccNo(java.lang.String newPLSendAccNo);
                    
                    /**
                     * Sets (as xml) the "NewPLSendAccNo" element
                     */
                    void xsetNewPLSendAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber newPLSendAccNo);
                    
                    /**
                     * Gets the "NewPLSendSubAccNo" element
                     */
                    java.lang.String getNewPLSendSubAccNo();
                    
                    /**
                     * Gets (as xml) the "NewPLSendSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetNewPLSendSubAccNo();
                    
                    /**
                     * Sets the "NewPLSendSubAccNo" element
                     */
                    void setNewPLSendSubAccNo(java.lang.String newPLSendSubAccNo);
                    
                    /**
                     * Sets (as xml) the "NewPLSendSubAccNo" element
                     */
                    void xsetNewPLSendSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode newPLSendSubAccNo);
                    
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
                     * Gets the "PLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getPLReason();
                    
                    /**
                     * Gets (as xml) the "PLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetPLReason();
                    
                    /**
                     * Sets the "PLReason" element
                     */
                    void setPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum plReason);
                    
                    /**
                     * Sets (as xml) the "PLReason" element
                     */
                    void xsetPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode plReason);
                    
                    /**
                     * Gets the "NewPLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum getNewPLReason();
                    
                    /**
                     * Gets (as xml) the "NewPLReason" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLReasonCode xgetNewPLReason();
                    
                    /**
                     * Sets the "NewPLReason" element
                     */
                    void setNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode.Enum newPLReason);
                    
                    /**
                     * Sets (as xml) the "NewPLReason" element
                     */
                    void xsetNewPLReason(tr.com.mkk.ksp.common.message.v0005.PLReasonCode newPLReason);
                    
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
                     * An XML CsdSubAccNo(@http://ksp.mkk.com.tr/collateral/message/RT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestBackUpMbrTransferOfCollateral$RequestBackupPLTransfer$CsdSubAccNo.
                     */
                    public interface CsdSubAccNo extends tr.com.mkk.ksp.common.message.v0005.SubAccountCode
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CsdSubAccNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("csdsubaccno40adelemtype");
                      
                      org.apache.xmlbeans.StringEnumAbstractBase enumValue();
                      void set(org.apache.xmlbeans.StringEnumAbstractBase e);
                      
                      static final Enum RHNA = Enum.forString("RHNA");
                      
                      static final int INT_RHNA = Enum.INT_RHNA;
                      
                      /**
                       * Enumeration value class for tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument$PledgeeLienor$PledgeeLienorBody$RequestBackUpMbrTransferOfCollateral$RequestBackupPLTransfer$CsdSubAccNo.
                       * These enum values can be used as follows:
                       * <pre>
                       * enum.toString(); // returns the string value of the enum
                       * enum.intValue(); // returns an int value, useful for switches
                       * // e.g., case Enum.INT_RHNA
                       * Enum.forString(s); // returns the enum value for a string
                       * Enum.forInt(i); // returns the enum value for an int
                       * </pre>
                       * Enumeration objects are immutable singleton objects that
                       * can be compared using == object equality. They have no
                       * public constructor. See the constants defined within this
                       * class for all the valid values.
                       */
                      static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
                      {
                        /**
                         * Returns the enum value for a string, or null if none.
                         */
                        public static Enum forString(java.lang.String s)
                            { return (Enum)table.forString(s); }
                        /**
                         * Returns the enum value corresponding to an int, or null if none.
                         */
                        public static Enum forInt(int i)
                            { return (Enum)table.forInt(i); }
                        
                        private Enum(java.lang.String s, int i)
                            { super(s, i); }
                        
                        static final int INT_RHNA = 1;
                        
                        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                            new org.apache.xmlbeans.StringEnumAbstractBase.Table
                        (
                          new Enum[]
                          {
                            new Enum("RHNA", INT_RHNA),
                          }
                        );
                        private static final long serialVersionUID = 1L;
                        private java.lang.Object readResolve() { return forInt(intValue()); } 
                      }
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo newInstance() {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer.CsdSubAccNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer newInstance() {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral.RequestBackupPLTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral newInstance() {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.RequestBackUpMbrTransferOfCollateral) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody newInstance() {
                  return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor newInstance() {
              return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument newInstance() {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
