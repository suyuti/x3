/*
 * An XML document type.
 * Localname: Message
 * Namespace: http://ksp.mkk.com.tr/notification/message/RRR/v0_005
 * Java type: tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.notification.message.rrr.v0005;


/**
 * A document containing one Message(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005) element.
 *
 * This is a complex type.
 */
public interface MessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("message917cdoctype");
    
    /**
     * Gets the "Message" element
     */
    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message getMessage();
    
    /**
     * Sets the "Message" element
     */
    void setMessage(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message message);
    
    /**
     * Appends and returns a new empty "Message" element
     */
    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message addNewMessage();
    
    /**
     * An XML Message(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
     *
     * This is a complex type.
     */
    public interface Message extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Message.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("messageadcfelemtype");
        
        /**
         * Gets the "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageReturnType getRootMsg();
        
        /**
         * Sets the "RootMsg" element
         */
        void setRootMsg(tr.com.mkk.ksp.common.message.v0005.AbstractMessageReturnType rootMsg);
        
        /**
         * Appends and returns a new empty "RootMsg" element
         */
        tr.com.mkk.ksp.common.message.v0005.AbstractMessageReturnType addNewRootMsg();
        
        /**
         * Gets the "ReturnMessageBody" element
         */
        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody getReturnMessageBody();
        
        /**
         * Sets the "ReturnMessageBody" element
         */
        void setReturnMessageBody(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody returnMessageBody);
        
        /**
         * Appends and returns a new empty "ReturnMessageBody" element
         */
        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody addNewReturnMessageBody();
        
        /**
         * An XML ReturnMessageBody(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
         *
         * This is a complex type.
         */
        public interface ReturnMessageBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReturnMessageBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("returnmessagebody0cd4elemtype");
            
            /**
             * Gets the "VobMergeRegNo" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo getVobMergeRegNo();
            
            /**
             * True if has "VobMergeRegNo" element
             */
            boolean isSetVobMergeRegNo();
            
            /**
             * Sets the "VobMergeRegNo" element
             */
            void setVobMergeRegNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo vobMergeRegNo);
            
            /**
             * Appends and returns a new empty "VobMergeRegNo" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo addNewVobMergeRegNo();
            
            /**
             * Unsets the "VobMergeRegNo" element
             */
            void unsetVobMergeRegNo();
            
            /**
             * Gets the "VobRegNoUpdate" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate getVobRegNoUpdate();
            
            /**
             * True if has "VobRegNoUpdate" element
             */
            boolean isSetVobRegNoUpdate();
            
            /**
             * Sets the "VobRegNoUpdate" element
             */
            void setVobRegNoUpdate(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate vobRegNoUpdate);
            
            /**
             * Appends and returns a new empty "VobRegNoUpdate" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate addNewVobRegNoUpdate();
            
            /**
             * Unsets the "VobRegNoUpdate" element
             */
            void unsetVobRegNoUpdate();
            
            /**
             * Gets the "VobAddressUpdate" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate getVobAddressUpdate();
            
            /**
             * True if has "VobAddressUpdate" element
             */
            boolean isSetVobAddressUpdate();
            
            /**
             * Sets the "VobAddressUpdate" element
             */
            void setVobAddressUpdate(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate vobAddressUpdate);
            
            /**
             * Appends and returns a new empty "VobAddressUpdate" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate addNewVobAddressUpdate();
            
            /**
             * Unsets the "VobAddressUpdate" element
             */
            void unsetVobAddressUpdate();
            
            /**
             * Gets the "VobCancelIdentity" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity getVobCancelIdentity();
            
            /**
             * True if has "VobCancelIdentity" element
             */
            boolean isSetVobCancelIdentity();
            
            /**
             * Sets the "VobCancelIdentity" element
             */
            void setVobCancelIdentity(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity vobCancelIdentity);
            
            /**
             * Appends and returns a new empty "VobCancelIdentity" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity addNewVobCancelIdentity();
            
            /**
             * Unsets the "VobCancelIdentity" element
             */
            void unsetVobCancelIdentity();
            
            /**
             * Gets the "VobRegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification getVobRegistryNoNotification();
            
            /**
             * True if has "VobRegistryNoNotification" element
             */
            boolean isSetVobRegistryNoNotification();
            
            /**
             * Sets the "VobRegistryNoNotification" element
             */
            void setVobRegistryNoNotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification vobRegistryNoNotification);
            
            /**
             * Appends and returns a new empty "VobRegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification addNewVobRegistryNoNotification();
            
            /**
             * Unsets the "VobRegistryNoNotification" element
             */
            void unsetVobRegistryNoNotification();
            
            /**
             * Gets the "DividendPaymentEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry getDividendPaymentEntry();
            
            /**
             * True if has "DividendPaymentEntry" element
             */
            boolean isSetDividendPaymentEntry();
            
            /**
             * Sets the "DividendPaymentEntry" element
             */
            void setDividendPaymentEntry(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry dividendPaymentEntry);
            
            /**
             * Appends and returns a new empty "DividendPaymentEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry addNewDividendPaymentEntry();
            
            /**
             * Unsets the "DividendPaymentEntry" element
             */
            void unsetDividendPaymentEntry();
            
            /**
             * Gets the "SecurityTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest getSecurityTransferRequest();
            
            /**
             * True if has "SecurityTransferRequest" element
             */
            boolean isSetSecurityTransferRequest();
            
            /**
             * Sets the "SecurityTransferRequest" element
             */
            void setSecurityTransferRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest securityTransferRequest);
            
            /**
             * Appends and returns a new empty "SecurityTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest addNewSecurityTransferRequest();
            
            /**
             * Unsets the "SecurityTransferRequest" element
             */
            void unsetSecurityTransferRequest();
            
            /**
             * Gets the "MutualFundRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest getMutualFundRequest();
            
            /**
             * True if has "MutualFundRequest" element
             */
            boolean isSetMutualFundRequest();
            
            /**
             * Sets the "MutualFundRequest" element
             */
            void setMutualFundRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest mutualFundRequest);
            
            /**
             * Appends and returns a new empty "MutualFundRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest addNewMutualFundRequest();
            
            /**
             * Unsets the "MutualFundRequest" element
             */
            void unsetMutualFundRequest();
            
            /**
             * Gets the "RegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification getRegistryNoNotification();
            
            /**
             * True if has "RegistryNoNotification" element
             */
            boolean isSetRegistryNoNotification();
            
            /**
             * Sets the "RegistryNoNotification" element
             */
            void setRegistryNoNotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification registryNoNotification);
            
            /**
             * Appends and returns a new empty "RegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification addNewRegistryNoNotification();
            
            /**
             * Unsets the "RegistryNoNotification" element
             */
            void unsetRegistryNoNotification();
            
            /**
             * Gets the "ApproveAttachment" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment getApproveAttachment();
            
            /**
             * True if has "ApproveAttachment" element
             */
            boolean isSetApproveAttachment();
            
            /**
             * Sets the "ApproveAttachment" element
             */
            void setApproveAttachment(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment approveAttachment);
            
            /**
             * Appends and returns a new empty "ApproveAttachment" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment addNewApproveAttachment();
            
            /**
             * Unsets the "ApproveAttachment" element
             */
            void unsetApproveAttachment();
            
            /**
             * Gets the "BankruptNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification getBankruptNotification();
            
            /**
             * True if has "BankruptNotification" element
             */
            boolean isSetBankruptNotification();
            
            /**
             * Sets the "BankruptNotification" element
             */
            void setBankruptNotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification bankruptNotification);
            
            /**
             * Appends and returns a new empty "BankruptNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification addNewBankruptNotification();
            
            /**
             * Unsets the "BankruptNotification" element
             */
            void unsetBankruptNotification();
            
            /**
             * Gets the "BanNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification getBanNotification();
            
            /**
             * True if has "BanNotification" element
             */
            boolean isSetBanNotification();
            
            /**
             * Sets the "BanNotification" element
             */
            void setBanNotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification banNotification);
            
            /**
             * Appends and returns a new empty "BanNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification addNewBanNotification();
            
            /**
             * Unsets the "BanNotification" element
             */
            void unsetBanNotification();
            
            /**
             * Gets the "ApproveBP14" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14 getApproveBP14();
            
            /**
             * True if has "ApproveBP14" element
             */
            boolean isSetApproveBP14();
            
            /**
             * Sets the "ApproveBP14" element
             */
            void setApproveBP14(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14 approveBP14);
            
            /**
             * Appends and returns a new empty "ApproveBP14" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14 addNewApproveBP14();
            
            /**
             * Unsets the "ApproveBP14" element
             */
            void unsetApproveBP14();
            
            /**
             * Gets the "StandartReturnMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage getStandartReturnMessage();
            
            /**
             * True if has "StandartReturnMessage" element
             */
            boolean isSetStandartReturnMessage();
            
            /**
             * Sets the "StandartReturnMessage" element
             */
            void setStandartReturnMessage(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage standartReturnMessage);
            
            /**
             * Appends and returns a new empty "StandartReturnMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage addNewStandartReturnMessage();
            
            /**
             * Unsets the "StandartReturnMessage" element
             */
            void unsetStandartReturnMessage();
            
            /**
             * Gets the "InvestorBalances" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances getInvestorBalances();
            
            /**
             * True if has "InvestorBalances" element
             */
            boolean isSetInvestorBalances();
            
            /**
             * Sets the "InvestorBalances" element
             */
            void setInvestorBalances(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances investorBalances);
            
            /**
             * Appends and returns a new empty "InvestorBalances" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances addNewInvestorBalances();
            
            /**
             * Unsets the "InvestorBalances" element
             */
            void unsetInvestorBalances();
            
            /**
             * Gets the "MemberUnusedCashEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry getMemberUnusedCashEntry();
            
            /**
             * True if has "MemberUnusedCashEntry" element
             */
            boolean isSetMemberUnusedCashEntry();
            
            /**
             * Sets the "MemberUnusedCashEntry" element
             */
            void setMemberUnusedCashEntry(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry memberUnusedCashEntry);
            
            /**
             * Appends and returns a new empty "MemberUnusedCashEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry addNewMemberUnusedCashEntry();
            
            /**
             * Unsets the "MemberUnusedCashEntry" element
             */
            void unsetMemberUnusedCashEntry();
            
            /**
             * Gets the "AllotmentRightEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry getAllotmentRightEntry();
            
            /**
             * True if has "AllotmentRightEntry" element
             */
            boolean isSetAllotmentRightEntry();
            
            /**
             * Sets the "AllotmentRightEntry" element
             */
            void setAllotmentRightEntry(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry allotmentRightEntry);
            
            /**
             * Appends and returns a new empty "AllotmentRightEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry addNewAllotmentRightEntry();
            
            /**
             * Unsets the "AllotmentRightEntry" element
             */
            void unsetAllotmentRightEntry();
            
            /**
             * Gets the "GeneralAssembly" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly getGeneralAssembly();
            
            /**
             * True if has "GeneralAssembly" element
             */
            boolean isSetGeneralAssembly();
            
            /**
             * Sets the "GeneralAssembly" element
             */
            void setGeneralAssembly(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly generalAssembly);
            
            /**
             * Appends and returns a new empty "GeneralAssembly" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly addNewGeneralAssembly();
            
            /**
             * Unsets the "GeneralAssembly" element
             */
            void unsetGeneralAssembly();
            
            /**
             * Gets the "SecurityCancelTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest getSecurityCancelTransferRequest();
            
            /**
             * True if has "SecurityCancelTransferRequest" element
             */
            boolean isSetSecurityCancelTransferRequest();
            
            /**
             * Sets the "SecurityCancelTransferRequest" element
             */
            void setSecurityCancelTransferRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest securityCancelTransferRequest);
            
            /**
             * Appends and returns a new empty "SecurityCancelTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest addNewSecurityCancelTransferRequest();
            
            /**
             * Unsets the "SecurityCancelTransferRequest" element
             */
            void unsetSecurityCancelTransferRequest();
            
            /**
             * Gets the "NewRegistrationRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest getNewRegistrationRequest();
            
            /**
             * True if has "NewRegistrationRequest" element
             */
            boolean isSetNewRegistrationRequest();
            
            /**
             * Sets the "NewRegistrationRequest" element
             */
            void setNewRegistrationRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest newRegistrationRequest);
            
            /**
             * Appends and returns a new empty "NewRegistrationRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest addNewNewRegistrationRequest();
            
            /**
             * Unsets the "NewRegistrationRequest" element
             */
            void unsetNewRegistrationRequest();
            
            /**
             * Gets the "SecurityTransferCancelled" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled getSecurityTransferCancelled();
            
            /**
             * True if has "SecurityTransferCancelled" element
             */
            boolean isSetSecurityTransferCancelled();
            
            /**
             * Sets the "SecurityTransferCancelled" element
             */
            void setSecurityTransferCancelled(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled securityTransferCancelled);
            
            /**
             * Appends and returns a new empty "SecurityTransferCancelled" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled addNewSecurityTransferCancelled();
            
            /**
             * Unsets the "SecurityTransferCancelled" element
             */
            void unsetSecurityTransferCancelled();
            
            /**
             * Gets the "InstructionsReturnMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage getInstructionsReturnMessage();
            
            /**
             * True if has "InstructionsReturnMessage" element
             */
            boolean isSetInstructionsReturnMessage();
            
            /**
             * Sets the "InstructionsReturnMessage" element
             */
            void setInstructionsReturnMessage(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage instructionsReturnMessage);
            
            /**
             * Appends and returns a new empty "InstructionsReturnMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage addNewInstructionsReturnMessage();
            
            /**
             * Unsets the "InstructionsReturnMessage" element
             */
            void unsetInstructionsReturnMessage();
            
            /**
             * Gets array of all "SendComingMessage" elements
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage[] getSendComingMessageArray();
            
            /**
             * Gets ith "SendComingMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage getSendComingMessageArray(int i);
            
            /**
             * Returns number of "SendComingMessage" element
             */
            int sizeOfSendComingMessageArray();
            
            /**
             * Sets array of all "SendComingMessage" element
             */
            void setSendComingMessageArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage[] sendComingMessageArray);
            
            /**
             * Sets ith "SendComingMessage" element
             */
            void setSendComingMessageArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage sendComingMessage);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "SendComingMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage insertNewSendComingMessage(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "SendComingMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage addNewSendComingMessage();
            
            /**
             * Removes the ith "SendComingMessage" element
             */
            void removeSendComingMessage(int i);
            
            /**
             * Gets array of all "ClrdDVPRequestReturn" elements
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn[] getClrdDVPRequestReturnArray();
            
            /**
             * Gets ith "ClrdDVPRequestReturn" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn getClrdDVPRequestReturnArray(int i);
            
            /**
             * Returns number of "ClrdDVPRequestReturn" element
             */
            int sizeOfClrdDVPRequestReturnArray();
            
            /**
             * Sets array of all "ClrdDVPRequestReturn" element
             */
            void setClrdDVPRequestReturnArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn[] clrdDVPRequestReturnArray);
            
            /**
             * Sets ith "ClrdDVPRequestReturn" element
             */
            void setClrdDVPRequestReturnArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn clrdDVPRequestReturn);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ClrdDVPRequestReturn" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn insertNewClrdDVPRequestReturn(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ClrdDVPRequestReturn" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn addNewClrdDVPRequestReturn();
            
            /**
             * Removes the ith "ClrdDVPRequestReturn" element
             */
            void removeClrdDVPRequestReturn(int i);
            
            /**
             * Gets the "RightUsing" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing getRightUsing();
            
            /**
             * True if has "RightUsing" element
             */
            boolean isSetRightUsing();
            
            /**
             * Sets the "RightUsing" element
             */
            void setRightUsing(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing rightUsing);
            
            /**
             * Appends and returns a new empty "RightUsing" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing addNewRightUsing();
            
            /**
             * Unsets the "RightUsing" element
             */
            void unsetRightUsing();
            
            /**
             * Gets the "ReTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest getReTransferRequest();
            
            /**
             * True if has "ReTransferRequest" element
             */
            boolean isSetReTransferRequest();
            
            /**
             * Sets the "ReTransferRequest" element
             */
            void setReTransferRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest reTransferRequest);
            
            /**
             * Appends and returns a new empty "ReTransferRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest addNewReTransferRequest();
            
            /**
             * Unsets the "ReTransferRequest" element
             */
            void unsetReTransferRequest();
            
            /**
             * Gets the "DueDateRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest getDueDateRequest();
            
            /**
             * True if has "DueDateRequest" element
             */
            boolean isSetDueDateRequest();
            
            /**
             * Sets the "DueDateRequest" element
             */
            void setDueDateRequest(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest dueDateRequest);
            
            /**
             * Appends and returns a new empty "DueDateRequest" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest addNewDueDateRequest();
            
            /**
             * Unsets the "DueDateRequest" element
             */
            void unsetDueDateRequest();
            
            /**
             * Gets the "StandartSystemError" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError getStandartSystemError();
            
            /**
             * True if has "StandartSystemError" element
             */
            boolean isSetStandartSystemError();
            
            /**
             * Sets the "StandartSystemError" element
             */
            void setStandartSystemError(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError standartSystemError);
            
            /**
             * Appends and returns a new empty "StandartSystemError" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError addNewStandartSystemError();
            
            /**
             * Unsets the "StandartSystemError" element
             */
            void unsetStandartSystemError();
            
            /**
             * Gets the "ProcessResultNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification getProcessResultNotification();
            
            /**
             * True if has "ProcessResultNotification" element
             */
            boolean isSetProcessResultNotification();
            
            /**
             * Sets the "ProcessResultNotification" element
             */
            void setProcessResultNotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification processResultNotification);
            
            /**
             * Appends and returns a new empty "ProcessResultNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification addNewProcessResultNotification();
            
            /**
             * Unsets the "ProcessResultNotification" element
             */
            void unsetProcessResultNotification();
            
            /**
             * Gets the "BalanceResult" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult getBalanceResult();
            
            /**
             * True if has "BalanceResult" element
             */
            boolean isSetBalanceResult();
            
            /**
             * Sets the "BalanceResult" element
             */
            void setBalanceResult(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult balanceResult);
            
            /**
             * Appends and returns a new empty "BalanceResult" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult addNewBalanceResult();
            
            /**
             * Unsets the "BalanceResult" element
             */
            void unsetBalanceResult();
            
            /**
             * Gets the "StateChange" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange getStateChange();
            
            /**
             * True if has "StateChange" element
             */
            boolean isSetStateChange();
            
            /**
             * Sets the "StateChange" element
             */
            void setStateChange(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange stateChange);
            
            /**
             * Appends and returns a new empty "StateChange" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange addNewStateChange();
            
            /**
             * Unsets the "StateChange" element
             */
            void unsetStateChange();
            
            /**
             * Gets the "RedemptionPaymentEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry getRedemptionPaymentEntry();
            
            /**
             * True if has "RedemptionPaymentEntry" element
             */
            boolean isSetRedemptionPaymentEntry();
            
            /**
             * Sets the "RedemptionPaymentEntry" element
             */
            void setRedemptionPaymentEntry(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry redemptionPaymentEntry);
            
            /**
             * Appends and returns a new empty "RedemptionPaymentEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry addNewRedemptionPaymentEntry();
            
            /**
             * Unsets the "RedemptionPaymentEntry" element
             */
            void unsetRedemptionPaymentEntry();
            
            /**
             * Gets the "MKKTestMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage getMKKTestMessage();
            
            /**
             * True if has "MKKTestMessage" element
             */
            boolean isSetMKKTestMessage();
            
            /**
             * Sets the "MKKTestMessage" element
             */
            void setMKKTestMessage(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage mkkTestMessage);
            
            /**
             * Appends and returns a new empty "MKKTestMessage" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage addNewMKKTestMessage();
            
            /**
             * Unsets the "MKKTestMessage" element
             */
            void unsetMKKTestMessage();
            
            /**
             * Gets the "NewRedemptionISIN" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN getNewRedemptionISIN();
            
            /**
             * True if has "NewRedemptionISIN" element
             */
            boolean isSetNewRedemptionISIN();
            
            /**
             * Sets the "NewRedemptionISIN" element
             */
            void setNewRedemptionISIN(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN newRedemptionISIN);
            
            /**
             * Appends and returns a new empty "NewRedemptionISIN" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN addNewNewRedemptionISIN();
            
            /**
             * Unsets the "NewRedemptionISIN" element
             */
            void unsetNewRedemptionISIN();
            
            /**
             * Gets the "OSBANotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification getOSBANotification();
            
            /**
             * True if has "OSBANotification" element
             */
            boolean isSetOSBANotification();
            
            /**
             * Sets the "OSBANotification" element
             */
            void setOSBANotification(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification osbaNotification);
            
            /**
             * Appends and returns a new empty "OSBANotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification addNewOSBANotification();
            
            /**
             * Unsets the "OSBANotification" element
             */
            void unsetOSBANotification();
            
            /**
             * Gets the "VarantData" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData getVarantData();
            
            /**
             * True if has "VarantData" element
             */
            boolean isSetVarantData();
            
            /**
             * Sets the "VarantData" element
             */
            void setVarantData(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData varantData);
            
            /**
             * Appends and returns a new empty "VarantData" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData addNewVarantData();
            
            /**
             * Unsets the "VarantData" element
             */
            void unsetVarantData();
            
            /**
             * Gets the "PublicDisclosure" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure getPublicDisclosure();
            
            /**
             * True if has "PublicDisclosure" element
             */
            boolean isSetPublicDisclosure();
            
            /**
             * Sets the "PublicDisclosure" element
             */
            void setPublicDisclosure(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure publicDisclosure);
            
            /**
             * Appends and returns a new empty "PublicDisclosure" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure addNewPublicDisclosure();
            
            /**
             * Unsets the "PublicDisclosure" element
             */
            void unsetPublicDisclosure();
            
            /**
             * Gets array of all "RedemptionTotalAmount" elements
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount[] getRedemptionTotalAmountArray();
            
            /**
             * Gets ith "RedemptionTotalAmount" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount getRedemptionTotalAmountArray(int i);
            
            /**
             * Returns number of "RedemptionTotalAmount" element
             */
            int sizeOfRedemptionTotalAmountArray();
            
            /**
             * Sets array of all "RedemptionTotalAmount" element
             */
            void setRedemptionTotalAmountArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount[] redemptionTotalAmountArray);
            
            /**
             * Sets ith "RedemptionTotalAmount" element
             */
            void setRedemptionTotalAmountArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount redemptionTotalAmount);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "RedemptionTotalAmount" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount insertNewRedemptionTotalAmount(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "RedemptionTotalAmount" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount addNewRedemptionTotalAmount();
            
            /**
             * Removes the ith "RedemptionTotalAmount" element
             */
            void removeRedemptionTotalAmount(int i);
            
            /**
             * Gets the "RequestCorrbankAccBalance" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance getRequestCorrbankAccBalance();
            
            /**
             * True if has "RequestCorrbankAccBalance" element
             */
            boolean isSetRequestCorrbankAccBalance();
            
            /**
             * Sets the "RequestCorrbankAccBalance" element
             */
            void setRequestCorrbankAccBalance(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance requestCorrbankAccBalance);
            
            /**
             * Appends and returns a new empty "RequestCorrbankAccBalance" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance addNewRequestCorrbankAccBalance();
            
            /**
             * Unsets the "RequestCorrbankAccBalance" element
             */
            void unsetRequestCorrbankAccBalance();
            
            /**
             * Gets the "EmtiaNotif" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif getEmtiaNotif();
            
            /**
             * True if has "EmtiaNotif" element
             */
            boolean isSetEmtiaNotif();
            
            /**
             * Sets the "EmtiaNotif" element
             */
            void setEmtiaNotif(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif emtiaNotif);
            
            /**
             * Appends and returns a new empty "EmtiaNotif" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif addNewEmtiaNotif();
            
            /**
             * Unsets the "EmtiaNotif" element
             */
            void unsetEmtiaNotif();
            
            /**
             * Gets array of all "OPPRegistryNoNotification" elements
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification[] getOPPRegistryNoNotificationArray();
            
            /**
             * Gets ith "OPPRegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification getOPPRegistryNoNotificationArray(int i);
            
            /**
             * Returns number of "OPPRegistryNoNotification" element
             */
            int sizeOfOPPRegistryNoNotificationArray();
            
            /**
             * Sets array of all "OPPRegistryNoNotification" element
             */
            void setOPPRegistryNoNotificationArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification[] oppRegistryNoNotificationArray);
            
            /**
             * Sets ith "OPPRegistryNoNotification" element
             */
            void setOPPRegistryNoNotificationArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification oppRegistryNoNotification);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "OPPRegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification insertNewOPPRegistryNoNotification(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "OPPRegistryNoNotification" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification addNewOPPRegistryNoNotification();
            
            /**
             * Removes the ith "OPPRegistryNoNotification" element
             */
            void removeOPPRegistryNoNotification(int i);
            
            /**
             * Gets the "NparRepaymentCashEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry getNparRepaymentCashEntry();
            
            /**
             * True if has "NparRepaymentCashEntry" element
             */
            boolean isSetNparRepaymentCashEntry();
            
            /**
             * Sets the "NparRepaymentCashEntry" element
             */
            void setNparRepaymentCashEntry(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry nparRepaymentCashEntry);
            
            /**
             * Appends and returns a new empty "NparRepaymentCashEntry" element
             */
            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry addNewNparRepaymentCashEntry();
            
            /**
             * Unsets the "NparRepaymentCashEntry" element
             */
            void unsetNparRepaymentCashEntry();
            
            /**
             * An XML VobMergeRegNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VobMergeRegNo extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VobMergeRegNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobmergeregnoa966elemtype");
                
                /**
                 * Gets the "OldRegNo" element
                 */
                java.lang.String getOldRegNo();
                
                /**
                 * Gets (as xml) the "OldRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetOldRegNo();
                
                /**
                 * Sets the "OldRegNo" element
                 */
                void setOldRegNo(java.lang.String oldRegNo);
                
                /**
                 * Sets (as xml) the "OldRegNo" element
                 */
                void xsetOldRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber oldRegNo);
                
                /**
                 * Gets array of all "AccountParticipants" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants[] getAccountParticipantsArray();
                
                /**
                 * Gets ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants getAccountParticipantsArray(int i);
                
                /**
                 * Returns number of "AccountParticipants" element
                 */
                int sizeOfAccountParticipantsArray();
                
                /**
                 * Sets array of all "AccountParticipants" element
                 */
                void setAccountParticipantsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants[] accountParticipantsArray);
                
                /**
                 * Sets ith "AccountParticipants" element
                 */
                void setAccountParticipantsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants accountParticipants);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants insertNewAccountParticipants(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants addNewAccountParticipants();
                
                /**
                 * Removes the ith "AccountParticipants" element
                 */
                void removeAccountParticipants(int i);
                
                /**
                 * An XML AccountParticipants(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface AccountParticipants extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountParticipants.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountparticipants885felemtype");
                    
                    /**
                     * Gets the "RegNo" element
                     */
                    java.lang.String getRegNo();
                    
                    /**
                     * Gets (as xml) the "RegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRegNo();
                    
                    /**
                     * Sets the "RegNo" element
                     */
                    void setRegNo(java.lang.String regNo);
                    
                    /**
                     * Sets (as xml) the "RegNo" element
                     */
                    void xsetRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber regNo);
                    
                    /**
                     * Gets the "DomesticForeign" element
                     */
                    java.lang.String getDomesticForeign();
                    
                    /**
                     * Gets (as xml) the "DomesticForeign" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DomesticForeign xgetDomesticForeign();
                    
                    /**
                     * Sets the "DomesticForeign" element
                     */
                    void setDomesticForeign(java.lang.String domesticForeign);
                    
                    /**
                     * Sets (as xml) the "DomesticForeign" element
                     */
                    void xsetDomesticForeign(tr.com.mkk.ksp.common.message.v0005.DomesticForeign domesticForeign);
                    
                    /**
                     * Gets the "ParticipantIdentityType" element
                     */
                    java.lang.String getParticipantIdentityType();
                    
                    /**
                     * Gets (as xml) the "ParticipantIdentityType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EntityType xgetParticipantIdentityType();
                    
                    /**
                     * Sets the "ParticipantIdentityType" element
                     */
                    void setParticipantIdentityType(java.lang.String participantIdentityType);
                    
                    /**
                     * Sets (as xml) the "ParticipantIdentityType" element
                     */
                    void xsetParticipantIdentityType(tr.com.mkk.ksp.common.message.v0005.EntityType participantIdentityType);
                    
                    /**
                     * Gets the "TaxpayerType" element
                     */
                    java.lang.String getTaxpayerType();
                    
                    /**
                     * Gets (as xml) the "TaxpayerType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxpayerType xgetTaxpayerType();
                    
                    /**
                     * True if has "TaxpayerType" element
                     */
                    boolean isSetTaxpayerType();
                    
                    /**
                     * Sets the "TaxpayerType" element
                     */
                    void setTaxpayerType(java.lang.String taxpayerType);
                    
                    /**
                     * Sets (as xml) the "TaxpayerType" element
                     */
                    void xsetTaxpayerType(tr.com.mkk.ksp.common.message.v0005.TaxpayerType taxpayerType);
                    
                    /**
                     * Unsets the "TaxpayerType" element
                     */
                    void unsetTaxpayerType();
                    
                    /**
                     * Gets the "InvsStat" element
                     */
                    java.lang.String getInvsStat();
                    
                    /**
                     * Gets (as xml) the "InvsStat" element
                     */
                    org.apache.xmlbeans.XmlString xgetInvsStat();
                    
                    /**
                     * Sets the "InvsStat" element
                     */
                    void setInvsStat(java.lang.String invsStat);
                    
                    /**
                     * Sets (as xml) the "InvsStat" element
                     */
                    void xsetInvsStat(org.apache.xmlbeans.XmlString invsStat);
                    
                    /**
                     * Gets the "Address" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AddressType getAddress();
                    
                    /**
                     * True if has "Address" element
                     */
                    boolean isSetAddress();
                    
                    /**
                     * Sets the "Address" element
                     */
                    void setAddress(tr.com.mkk.ksp.common.message.v0005.AddressType address);
                    
                    /**
                     * Appends and returns a new empty "Address" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress();
                    
                    /**
                     * Unsets the "Address" element
                     */
                    void unsetAddress();
                    
                    /**
                     * Gets the "Name" element
                     */
                    java.lang.String getName();
                    
                    /**
                     * Gets (as xml) the "Name" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetName();
                    
                    /**
                     * True if has "Name" element
                     */
                    boolean isSetName();
                    
                    /**
                     * Sets the "Name" element
                     */
                    void setName(java.lang.String name);
                    
                    /**
                     * Sets (as xml) the "Name" element
                     */
                    void xsetName(tr.com.mkk.ksp.common.message.v0005.InvestorName name);
                    
                    /**
                     * Unsets the "Name" element
                     */
                    void unsetName();
                    
                    /**
                     * Gets the "Surname" element
                     */
                    java.lang.String getSurname();
                    
                    /**
                     * Gets (as xml) the "Surname" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetSurname();
                    
                    /**
                     * True if has "Surname" element
                     */
                    boolean isSetSurname();
                    
                    /**
                     * Sets the "Surname" element
                     */
                    void setSurname(java.lang.String surname);
                    
                    /**
                     * Sets (as xml) the "Surname" element
                     */
                    void xsetSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName surname);
                    
                    /**
                     * Unsets the "Surname" element
                     */
                    void unsetSurname();
                    
                    /**
                     * Gets the "BirthDate" element
                     */
                    java.lang.String getBirthDate();
                    
                    /**
                     * Gets (as xml) the "BirthDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetBirthDate();
                    
                    /**
                     * True if has "BirthDate" element
                     */
                    boolean isSetBirthDate();
                    
                    /**
                     * Sets the "BirthDate" element
                     */
                    void setBirthDate(java.lang.String birthDate);
                    
                    /**
                     * Sets (as xml) the "BirthDate" element
                     */
                    void xsetBirthDate(tr.com.mkk.ksp.common.message.v0005.DateType birthDate);
                    
                    /**
                     * Unsets the "BirthDate" element
                     */
                    void unsetBirthDate();
                    
                    /**
                     * Gets the "IdentityNo" element
                     */
                    java.lang.String getIdentityNo();
                    
                    /**
                     * Gets (as xml) the "IdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetIdentityNo();
                    
                    /**
                     * True if has "IdentityNo" element
                     */
                    boolean isSetIdentityNo();
                    
                    /**
                     * Sets the "IdentityNo" element
                     */
                    void setIdentityNo(java.lang.String identityNo);
                    
                    /**
                     * Sets (as xml) the "IdentityNo" element
                     */
                    void xsetIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber identityNo);
                    
                    /**
                     * Unsets the "IdentityNo" element
                     */
                    void unsetIdentityNo();
                    
                    /**
                     * Gets the "BirthPlace" element
                     */
                    java.lang.String getBirthPlace();
                    
                    /**
                     * Gets (as xml) the "BirthPlace" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BirthPlace xgetBirthPlace();
                    
                    /**
                     * True if has "BirthPlace" element
                     */
                    boolean isSetBirthPlace();
                    
                    /**
                     * Sets the "BirthPlace" element
                     */
                    void setBirthPlace(java.lang.String birthPlace);
                    
                    /**
                     * Sets (as xml) the "BirthPlace" element
                     */
                    void xsetBirthPlace(tr.com.mkk.ksp.common.message.v0005.BirthPlace birthPlace);
                    
                    /**
                     * Unsets the "BirthPlace" element
                     */
                    void unsetBirthPlace();
                    
                    /**
                     * Gets the "TaxIdentityNo" element
                     */
                    java.lang.String getTaxIdentityNo();
                    
                    /**
                     * Gets (as xml) the "TaxIdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetTaxIdentityNo();
                    
                    /**
                     * True if has "TaxIdentityNo" element
                     */
                    boolean isSetTaxIdentityNo();
                    
                    /**
                     * Sets the "TaxIdentityNo" element
                     */
                    void setTaxIdentityNo(java.lang.String taxIdentityNo);
                    
                    /**
                     * Sets (as xml) the "TaxIdentityNo" element
                     */
                    void xsetTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber taxIdentityNo);
                    
                    /**
                     * Unsets the "TaxIdentityNo" element
                     */
                    void unsetTaxIdentityNo();
                    
                    /**
                     * Gets the "FatherName" element
                     */
                    java.lang.String getFatherName();
                    
                    /**
                     * Gets (as xml) the "FatherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFatherName();
                    
                    /**
                     * True if has "FatherName" element
                     */
                    boolean isSetFatherName();
                    
                    /**
                     * Sets the "FatherName" element
                     */
                    void setFatherName(java.lang.String fatherName);
                    
                    /**
                     * Sets (as xml) the "FatherName" element
                     */
                    void xsetFatherName(tr.com.mkk.ksp.common.message.v0005.InvestorName fatherName);
                    
                    /**
                     * Unsets the "FatherName" element
                     */
                    void unsetFatherName();
                    
                    /**
                     * Gets the "MotherName" element
                     */
                    java.lang.String getMotherName();
                    
                    /**
                     * Gets (as xml) the "MotherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetMotherName();
                    
                    /**
                     * True if has "MotherName" element
                     */
                    boolean isSetMotherName();
                    
                    /**
                     * Sets the "MotherName" element
                     */
                    void setMotherName(java.lang.String motherName);
                    
                    /**
                     * Sets (as xml) the "MotherName" element
                     */
                    void xsetMotherName(tr.com.mkk.ksp.common.message.v0005.InvestorName motherName);
                    
                    /**
                     * Unsets the "MotherName" element
                     */
                    void unsetMotherName();
                    
                    /**
                     * Gets the "VolumeNo" element
                     */
                    java.lang.String getVolumeNo();
                    
                    /**
                     * Gets (as xml) the "VolumeNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo xgetVolumeNo();
                    
                    /**
                     * True if has "VolumeNo" element
                     */
                    boolean isSetVolumeNo();
                    
                    /**
                     * Sets the "VolumeNo" element
                     */
                    void setVolumeNo(java.lang.String volumeNo);
                    
                    /**
                     * Sets (as xml) the "VolumeNo" element
                     */
                    void xsetVolumeNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo volumeNo);
                    
                    /**
                     * Unsets the "VolumeNo" element
                     */
                    void unsetVolumeNo();
                    
                    /**
                     * Gets the "FamilyRowNo" element
                     */
                    java.lang.String getFamilyRowNo();
                    
                    /**
                     * Gets (as xml) the "FamilyRowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo xgetFamilyRowNo();
                    
                    /**
                     * True if has "FamilyRowNo" element
                     */
                    boolean isSetFamilyRowNo();
                    
                    /**
                     * Sets the "FamilyRowNo" element
                     */
                    void setFamilyRowNo(java.lang.String familyRowNo);
                    
                    /**
                     * Sets (as xml) the "FamilyRowNo" element
                     */
                    void xsetFamilyRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo familyRowNo);
                    
                    /**
                     * Unsets the "FamilyRowNo" element
                     */
                    void unsetFamilyRowNo();
                    
                    /**
                     * Gets the "RowNo" element
                     */
                    java.lang.String getRowNo();
                    
                    /**
                     * Gets (as xml) the "RowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo xgetRowNo();
                    
                    /**
                     * True if has "RowNo" element
                     */
                    boolean isSetRowNo();
                    
                    /**
                     * Sets the "RowNo" element
                     */
                    void setRowNo(java.lang.String rowNo);
                    
                    /**
                     * Sets (as xml) the "RowNo" element
                     */
                    void xsetRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo rowNo);
                    
                    /**
                     * Unsets the "RowNo" element
                     */
                    void unsetRowNo();
                    
                    /**
                     * Gets the "NufKayitMahKoy" element
                     */
                    java.lang.String getNufKayitMahKoy();
                    
                    /**
                     * Gets (as xml) the "NufKayitMahKoy" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitMahKoy();
                    
                    /**
                     * True if has "NufKayitMahKoy" element
                     */
                    boolean isSetNufKayitMahKoy();
                    
                    /**
                     * Sets the "NufKayitMahKoy" element
                     */
                    void setNufKayitMahKoy(java.lang.String nufKayitMahKoy);
                    
                    /**
                     * Sets (as xml) the "NufKayitMahKoy" element
                     */
                    void xsetNufKayitMahKoy(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitMahKoy);
                    
                    /**
                     * Unsets the "NufKayitMahKoy" element
                     */
                    void unsetNufKayitMahKoy();
                    
                    /**
                     * Gets the "NufKayitilce" element
                     */
                    java.lang.String getNufKayitilce();
                    
                    /**
                     * Gets (as xml) the "NufKayitilce" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitilce();
                    
                    /**
                     * True if has "NufKayitilce" element
                     */
                    boolean isSetNufKayitilce();
                    
                    /**
                     * Sets the "NufKayitilce" element
                     */
                    void setNufKayitilce(java.lang.String nufKayitilce);
                    
                    /**
                     * Sets (as xml) the "NufKayitilce" element
                     */
                    void xsetNufKayitilce(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitilce);
                    
                    /**
                     * Unsets the "NufKayitilce" element
                     */
                    void unsetNufKayitilce();
                    
                    /**
                     * Gets the "NufKayitilKodu" element
                     */
                    java.lang.String getNufKayitilKodu();
                    
                    /**
                     * Gets (as xml) the "NufKayitilKodu" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CityType xgetNufKayitilKodu();
                    
                    /**
                     * True if has "NufKayitilKodu" element
                     */
                    boolean isSetNufKayitilKodu();
                    
                    /**
                     * Sets the "NufKayitilKodu" element
                     */
                    void setNufKayitilKodu(java.lang.String nufKayitilKodu);
                    
                    /**
                     * Sets (as xml) the "NufKayitilKodu" element
                     */
                    void xsetNufKayitilKodu(tr.com.mkk.ksp.common.message.v0005.CityType nufKayitilKodu);
                    
                    /**
                     * Unsets the "NufKayitilKodu" element
                     */
                    void unsetNufKayitilKodu();
                    
                    /**
                     * Gets the "Gender" element
                     */
                    java.lang.String getGender();
                    
                    /**
                     * Gets (as xml) the "Gender" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorGender xgetGender();
                    
                    /**
                     * True if has "Gender" element
                     */
                    boolean isSetGender();
                    
                    /**
                     * Sets the "Gender" element
                     */
                    void setGender(java.lang.String gender);
                    
                    /**
                     * Sets (as xml) the "Gender" element
                     */
                    void xsetGender(tr.com.mkk.ksp.common.message.v0005.InvestorGender gender);
                    
                    /**
                     * Unsets the "Gender" element
                     */
                    void unsetGender();
                    
                    /**
                     * Gets the "Title" element
                     */
                    java.lang.String getTitle();
                    
                    /**
                     * Gets (as xml) the "Title" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetTitle();
                    
                    /**
                     * True if has "Title" element
                     */
                    boolean isSetTitle();
                    
                    /**
                     * Sets the "Title" element
                     */
                    void setTitle(java.lang.String title);
                    
                    /**
                     * Sets (as xml) the "Title" element
                     */
                    void xsetTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle title);
                    
                    /**
                     * Unsets the "Title" element
                     */
                    void unsetTitle();
                    
                    /**
                     * Gets the "TradeRegDept" element
                     */
                    java.lang.String getTradeRegDept();
                    
                    /**
                     * Gets (as xml) the "TradeRegDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetTradeRegDept();
                    
                    /**
                     * True if has "TradeRegDept" element
                     */
                    boolean isSetTradeRegDept();
                    
                    /**
                     * Sets the "TradeRegDept" element
                     */
                    void setTradeRegDept(java.lang.String tradeRegDept);
                    
                    /**
                     * Sets (as xml) the "TradeRegDept" element
                     */
                    void xsetTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment tradeRegDept);
                    
                    /**
                     * Unsets the "TradeRegDept" element
                     */
                    void unsetTradeRegDept();
                    
                    /**
                     * Gets the "TradeRegDate" element
                     */
                    java.lang.String getTradeRegDate();
                    
                    /**
                     * Gets (as xml) the "TradeRegDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetTradeRegDate();
                    
                    /**
                     * True if has "TradeRegDate" element
                     */
                    boolean isSetTradeRegDate();
                    
                    /**
                     * Sets the "TradeRegDate" element
                     */
                    void setTradeRegDate(java.lang.String tradeRegDate);
                    
                    /**
                     * Sets (as xml) the "TradeRegDate" element
                     */
                    void xsetTradeRegDate(tr.com.mkk.ksp.common.message.v0005.DateType tradeRegDate);
                    
                    /**
                     * Unsets the "TradeRegDate" element
                     */
                    void unsetTradeRegDate();
                    
                    /**
                     * Gets the "TradeRegNo" element
                     */
                    java.lang.String getTradeRegNo();
                    
                    /**
                     * Gets (as xml) the "TradeRegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber xgetTradeRegNo();
                    
                    /**
                     * True if has "TradeRegNo" element
                     */
                    boolean isSetTradeRegNo();
                    
                    /**
                     * Sets the "TradeRegNo" element
                     */
                    void setTradeRegNo(java.lang.String tradeRegNo);
                    
                    /**
                     * Sets (as xml) the "TradeRegNo" element
                     */
                    void xsetTradeRegNo(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber tradeRegNo);
                    
                    /**
                     * Unsets the "TradeRegNo" element
                     */
                    void unsetTradeRegNo();
                    
                    /**
                     * Gets the "TaxDept" element
                     */
                    java.lang.String getTaxDept();
                    
                    /**
                     * Gets (as xml) the "TaxDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxOffice xgetTaxDept();
                    
                    /**
                     * True if has "TaxDept" element
                     */
                    boolean isSetTaxDept();
                    
                    /**
                     * Sets the "TaxDept" element
                     */
                    void setTaxDept(java.lang.String taxDept);
                    
                    /**
                     * Sets (as xml) the "TaxDept" element
                     */
                    void xsetTaxDept(tr.com.mkk.ksp.common.message.v0005.TaxOffice taxDept);
                    
                    /**
                     * Unsets the "TaxDept" element
                     */
                    void unsetTaxDept();
                    
                    /**
                     * Gets the "SwiftBIC" element
                     */
                    java.lang.String getSwiftBIC();
                    
                    /**
                     * Gets (as xml) the "SwiftBIC" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BicCode xgetSwiftBIC();
                    
                    /**
                     * True if has "SwiftBIC" element
                     */
                    boolean isSetSwiftBIC();
                    
                    /**
                     * Sets the "SwiftBIC" element
                     */
                    void setSwiftBIC(java.lang.String swiftBIC);
                    
                    /**
                     * Sets (as xml) the "SwiftBIC" element
                     */
                    void xsetSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode swiftBIC);
                    
                    /**
                     * Unsets the "SwiftBIC" element
                     */
                    void unsetSwiftBIC();
                    
                    /**
                     * Gets the "CCountryCode" element
                     */
                    java.lang.String getCCountryCode();
                    
                    /**
                     * Gets (as xml) the "CCountryCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CountryCode xgetCCountryCode();
                    
                    /**
                     * True if has "CCountryCode" element
                     */
                    boolean isSetCCountryCode();
                    
                    /**
                     * Sets the "CCountryCode" element
                     */
                    void setCCountryCode(java.lang.String cCountryCode);
                    
                    /**
                     * Sets (as xml) the "CCountryCode" element
                     */
                    void xsetCCountryCode(tr.com.mkk.ksp.common.message.v0005.CountryCode cCountryCode);
                    
                    /**
                     * Unsets the "CCountryCode" element
                     */
                    void unsetCCountryCode();
                    
                    /**
                     * Gets the "lei" element
                     */
                    java.lang.String getLei();
                    
                    /**
                     * Gets (as xml) the "lei" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei xgetLei();
                    
                    /**
                     * True if has "lei" element
                     */
                    boolean isSetLei();
                    
                    /**
                     * Sets the "lei" element
                     */
                    void setLei(java.lang.String lei);
                    
                    /**
                     * Sets (as xml) the "lei" element
                     */
                    void xsetLei(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei lei);
                    
                    /**
                     * Unsets the "lei" element
                     */
                    void unsetLei();
                    
                    /**
                     * An XML VolumeNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobMergeRegNo$AccountParticipants$VolumeNo.
                     */
                    public interface VolumeNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VolumeNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("volumeno8c16elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML FamilyRowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobMergeRegNo$AccountParticipants$FamilyRowNo.
                     */
                    public interface FamilyRowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FamilyRowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("familyrowno1762elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML RowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobMergeRegNo$AccountParticipants$RowNo.
                     */
                    public interface RowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rowno5866elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML lei(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobMergeRegNo$AccountParticipants$Lei.
                     */
                    public interface Lei extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Lei.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("leidcdbelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobMergeRegNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VobRegNoUpdate(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VobRegNoUpdate extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VobRegNoUpdate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobregnoupdate89e5elemtype");
                
                /**
                 * Gets array of all "AccountParticipants" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants[] getAccountParticipantsArray();
                
                /**
                 * Gets ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants getAccountParticipantsArray(int i);
                
                /**
                 * Returns number of "AccountParticipants" element
                 */
                int sizeOfAccountParticipantsArray();
                
                /**
                 * Sets array of all "AccountParticipants" element
                 */
                void setAccountParticipantsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants[] accountParticipantsArray);
                
                /**
                 * Sets ith "AccountParticipants" element
                 */
                void setAccountParticipantsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants accountParticipants);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants insertNewAccountParticipants(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants addNewAccountParticipants();
                
                /**
                 * Removes the ith "AccountParticipants" element
                 */
                void removeAccountParticipants(int i);
                
                /**
                 * An XML AccountParticipants(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface AccountParticipants extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountParticipants.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountparticipants8a0celemtype");
                    
                    /**
                     * Gets the "RegNo" element
                     */
                    java.lang.String getRegNo();
                    
                    /**
                     * Gets (as xml) the "RegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRegNo();
                    
                    /**
                     * Sets the "RegNo" element
                     */
                    void setRegNo(java.lang.String regNo);
                    
                    /**
                     * Sets (as xml) the "RegNo" element
                     */
                    void xsetRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber regNo);
                    
                    /**
                     * Gets the "DomesticForeign" element
                     */
                    java.lang.String getDomesticForeign();
                    
                    /**
                     * Gets (as xml) the "DomesticForeign" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DomesticForeign xgetDomesticForeign();
                    
                    /**
                     * Sets the "DomesticForeign" element
                     */
                    void setDomesticForeign(java.lang.String domesticForeign);
                    
                    /**
                     * Sets (as xml) the "DomesticForeign" element
                     */
                    void xsetDomesticForeign(tr.com.mkk.ksp.common.message.v0005.DomesticForeign domesticForeign);
                    
                    /**
                     * Gets the "ParticipantIdentityType" element
                     */
                    java.lang.String getParticipantIdentityType();
                    
                    /**
                     * Gets (as xml) the "ParticipantIdentityType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EntityType xgetParticipantIdentityType();
                    
                    /**
                     * Sets the "ParticipantIdentityType" element
                     */
                    void setParticipantIdentityType(java.lang.String participantIdentityType);
                    
                    /**
                     * Sets (as xml) the "ParticipantIdentityType" element
                     */
                    void xsetParticipantIdentityType(tr.com.mkk.ksp.common.message.v0005.EntityType participantIdentityType);
                    
                    /**
                     * Gets the "TaxpayerType" element
                     */
                    java.lang.String getTaxpayerType();
                    
                    /**
                     * Gets (as xml) the "TaxpayerType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxpayerType xgetTaxpayerType();
                    
                    /**
                     * True if has "TaxpayerType" element
                     */
                    boolean isSetTaxpayerType();
                    
                    /**
                     * Sets the "TaxpayerType" element
                     */
                    void setTaxpayerType(java.lang.String taxpayerType);
                    
                    /**
                     * Sets (as xml) the "TaxpayerType" element
                     */
                    void xsetTaxpayerType(tr.com.mkk.ksp.common.message.v0005.TaxpayerType taxpayerType);
                    
                    /**
                     * Unsets the "TaxpayerType" element
                     */
                    void unsetTaxpayerType();
                    
                    /**
                     * Gets the "InvsStat" element
                     */
                    java.lang.String getInvsStat();
                    
                    /**
                     * Gets (as xml) the "InvsStat" element
                     */
                    org.apache.xmlbeans.XmlString xgetInvsStat();
                    
                    /**
                     * Sets the "InvsStat" element
                     */
                    void setInvsStat(java.lang.String invsStat);
                    
                    /**
                     * Sets (as xml) the "InvsStat" element
                     */
                    void xsetInvsStat(org.apache.xmlbeans.XmlString invsStat);
                    
                    /**
                     * Gets the "Name" element
                     */
                    java.lang.String getName();
                    
                    /**
                     * Gets (as xml) the "Name" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetName();
                    
                    /**
                     * True if has "Name" element
                     */
                    boolean isSetName();
                    
                    /**
                     * Sets the "Name" element
                     */
                    void setName(java.lang.String name);
                    
                    /**
                     * Sets (as xml) the "Name" element
                     */
                    void xsetName(tr.com.mkk.ksp.common.message.v0005.InvestorName name);
                    
                    /**
                     * Unsets the "Name" element
                     */
                    void unsetName();
                    
                    /**
                     * Gets the "Surname" element
                     */
                    java.lang.String getSurname();
                    
                    /**
                     * Gets (as xml) the "Surname" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetSurname();
                    
                    /**
                     * True if has "Surname" element
                     */
                    boolean isSetSurname();
                    
                    /**
                     * Sets the "Surname" element
                     */
                    void setSurname(java.lang.String surname);
                    
                    /**
                     * Sets (as xml) the "Surname" element
                     */
                    void xsetSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName surname);
                    
                    /**
                     * Unsets the "Surname" element
                     */
                    void unsetSurname();
                    
                    /**
                     * Gets the "BirthDate" element
                     */
                    java.lang.String getBirthDate();
                    
                    /**
                     * Gets (as xml) the "BirthDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetBirthDate();
                    
                    /**
                     * True if has "BirthDate" element
                     */
                    boolean isSetBirthDate();
                    
                    /**
                     * Sets the "BirthDate" element
                     */
                    void setBirthDate(java.lang.String birthDate);
                    
                    /**
                     * Sets (as xml) the "BirthDate" element
                     */
                    void xsetBirthDate(tr.com.mkk.ksp.common.message.v0005.DateType birthDate);
                    
                    /**
                     * Unsets the "BirthDate" element
                     */
                    void unsetBirthDate();
                    
                    /**
                     * Gets the "IdentityNo" element
                     */
                    java.lang.String getIdentityNo();
                    
                    /**
                     * Gets (as xml) the "IdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetIdentityNo();
                    
                    /**
                     * True if has "IdentityNo" element
                     */
                    boolean isSetIdentityNo();
                    
                    /**
                     * Sets the "IdentityNo" element
                     */
                    void setIdentityNo(java.lang.String identityNo);
                    
                    /**
                     * Sets (as xml) the "IdentityNo" element
                     */
                    void xsetIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber identityNo);
                    
                    /**
                     * Unsets the "IdentityNo" element
                     */
                    void unsetIdentityNo();
                    
                    /**
                     * Gets the "BirthPlace" element
                     */
                    java.lang.String getBirthPlace();
                    
                    /**
                     * Gets (as xml) the "BirthPlace" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BirthPlace xgetBirthPlace();
                    
                    /**
                     * True if has "BirthPlace" element
                     */
                    boolean isSetBirthPlace();
                    
                    /**
                     * Sets the "BirthPlace" element
                     */
                    void setBirthPlace(java.lang.String birthPlace);
                    
                    /**
                     * Sets (as xml) the "BirthPlace" element
                     */
                    void xsetBirthPlace(tr.com.mkk.ksp.common.message.v0005.BirthPlace birthPlace);
                    
                    /**
                     * Unsets the "BirthPlace" element
                     */
                    void unsetBirthPlace();
                    
                    /**
                     * Gets the "TaxIdentityNo" element
                     */
                    java.lang.String getTaxIdentityNo();
                    
                    /**
                     * Gets (as xml) the "TaxIdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetTaxIdentityNo();
                    
                    /**
                     * True if has "TaxIdentityNo" element
                     */
                    boolean isSetTaxIdentityNo();
                    
                    /**
                     * Sets the "TaxIdentityNo" element
                     */
                    void setTaxIdentityNo(java.lang.String taxIdentityNo);
                    
                    /**
                     * Sets (as xml) the "TaxIdentityNo" element
                     */
                    void xsetTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber taxIdentityNo);
                    
                    /**
                     * Unsets the "TaxIdentityNo" element
                     */
                    void unsetTaxIdentityNo();
                    
                    /**
                     * Gets the "FatherName" element
                     */
                    java.lang.String getFatherName();
                    
                    /**
                     * Gets (as xml) the "FatherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFatherName();
                    
                    /**
                     * True if has "FatherName" element
                     */
                    boolean isSetFatherName();
                    
                    /**
                     * Sets the "FatherName" element
                     */
                    void setFatherName(java.lang.String fatherName);
                    
                    /**
                     * Sets (as xml) the "FatherName" element
                     */
                    void xsetFatherName(tr.com.mkk.ksp.common.message.v0005.InvestorName fatherName);
                    
                    /**
                     * Unsets the "FatherName" element
                     */
                    void unsetFatherName();
                    
                    /**
                     * Gets the "MotherName" element
                     */
                    java.lang.String getMotherName();
                    
                    /**
                     * Gets (as xml) the "MotherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetMotherName();
                    
                    /**
                     * True if has "MotherName" element
                     */
                    boolean isSetMotherName();
                    
                    /**
                     * Sets the "MotherName" element
                     */
                    void setMotherName(java.lang.String motherName);
                    
                    /**
                     * Sets (as xml) the "MotherName" element
                     */
                    void xsetMotherName(tr.com.mkk.ksp.common.message.v0005.InvestorName motherName);
                    
                    /**
                     * Unsets the "MotherName" element
                     */
                    void unsetMotherName();
                    
                    /**
                     * Gets the "VolumeNo" element
                     */
                    java.lang.String getVolumeNo();
                    
                    /**
                     * Gets (as xml) the "VolumeNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo xgetVolumeNo();
                    
                    /**
                     * True if has "VolumeNo" element
                     */
                    boolean isSetVolumeNo();
                    
                    /**
                     * Sets the "VolumeNo" element
                     */
                    void setVolumeNo(java.lang.String volumeNo);
                    
                    /**
                     * Sets (as xml) the "VolumeNo" element
                     */
                    void xsetVolumeNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo volumeNo);
                    
                    /**
                     * Unsets the "VolumeNo" element
                     */
                    void unsetVolumeNo();
                    
                    /**
                     * Gets the "FamilyRowNo" element
                     */
                    java.lang.String getFamilyRowNo();
                    
                    /**
                     * Gets (as xml) the "FamilyRowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo xgetFamilyRowNo();
                    
                    /**
                     * True if has "FamilyRowNo" element
                     */
                    boolean isSetFamilyRowNo();
                    
                    /**
                     * Sets the "FamilyRowNo" element
                     */
                    void setFamilyRowNo(java.lang.String familyRowNo);
                    
                    /**
                     * Sets (as xml) the "FamilyRowNo" element
                     */
                    void xsetFamilyRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo familyRowNo);
                    
                    /**
                     * Unsets the "FamilyRowNo" element
                     */
                    void unsetFamilyRowNo();
                    
                    /**
                     * Gets the "RowNo" element
                     */
                    java.lang.String getRowNo();
                    
                    /**
                     * Gets (as xml) the "RowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo xgetRowNo();
                    
                    /**
                     * True if has "RowNo" element
                     */
                    boolean isSetRowNo();
                    
                    /**
                     * Sets the "RowNo" element
                     */
                    void setRowNo(java.lang.String rowNo);
                    
                    /**
                     * Sets (as xml) the "RowNo" element
                     */
                    void xsetRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo rowNo);
                    
                    /**
                     * Unsets the "RowNo" element
                     */
                    void unsetRowNo();
                    
                    /**
                     * Gets the "NufKayitMahKoy" element
                     */
                    java.lang.String getNufKayitMahKoy();
                    
                    /**
                     * Gets (as xml) the "NufKayitMahKoy" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitMahKoy();
                    
                    /**
                     * True if has "NufKayitMahKoy" element
                     */
                    boolean isSetNufKayitMahKoy();
                    
                    /**
                     * Sets the "NufKayitMahKoy" element
                     */
                    void setNufKayitMahKoy(java.lang.String nufKayitMahKoy);
                    
                    /**
                     * Sets (as xml) the "NufKayitMahKoy" element
                     */
                    void xsetNufKayitMahKoy(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitMahKoy);
                    
                    /**
                     * Unsets the "NufKayitMahKoy" element
                     */
                    void unsetNufKayitMahKoy();
                    
                    /**
                     * Gets the "NufKayitilce" element
                     */
                    java.lang.String getNufKayitilce();
                    
                    /**
                     * Gets (as xml) the "NufKayitilce" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitilce();
                    
                    /**
                     * True if has "NufKayitilce" element
                     */
                    boolean isSetNufKayitilce();
                    
                    /**
                     * Sets the "NufKayitilce" element
                     */
                    void setNufKayitilce(java.lang.String nufKayitilce);
                    
                    /**
                     * Sets (as xml) the "NufKayitilce" element
                     */
                    void xsetNufKayitilce(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitilce);
                    
                    /**
                     * Unsets the "NufKayitilce" element
                     */
                    void unsetNufKayitilce();
                    
                    /**
                     * Gets the "NufKayitilKodu" element
                     */
                    java.lang.String getNufKayitilKodu();
                    
                    /**
                     * Gets (as xml) the "NufKayitilKodu" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CityType xgetNufKayitilKodu();
                    
                    /**
                     * True if has "NufKayitilKodu" element
                     */
                    boolean isSetNufKayitilKodu();
                    
                    /**
                     * Sets the "NufKayitilKodu" element
                     */
                    void setNufKayitilKodu(java.lang.String nufKayitilKodu);
                    
                    /**
                     * Sets (as xml) the "NufKayitilKodu" element
                     */
                    void xsetNufKayitilKodu(tr.com.mkk.ksp.common.message.v0005.CityType nufKayitilKodu);
                    
                    /**
                     * Unsets the "NufKayitilKodu" element
                     */
                    void unsetNufKayitilKodu();
                    
                    /**
                     * Gets the "Gender" element
                     */
                    java.lang.String getGender();
                    
                    /**
                     * Gets (as xml) the "Gender" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorGender xgetGender();
                    
                    /**
                     * True if has "Gender" element
                     */
                    boolean isSetGender();
                    
                    /**
                     * Sets the "Gender" element
                     */
                    void setGender(java.lang.String gender);
                    
                    /**
                     * Sets (as xml) the "Gender" element
                     */
                    void xsetGender(tr.com.mkk.ksp.common.message.v0005.InvestorGender gender);
                    
                    /**
                     * Unsets the "Gender" element
                     */
                    void unsetGender();
                    
                    /**
                     * Gets the "Title" element
                     */
                    java.lang.String getTitle();
                    
                    /**
                     * Gets (as xml) the "Title" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetTitle();
                    
                    /**
                     * True if has "Title" element
                     */
                    boolean isSetTitle();
                    
                    /**
                     * Sets the "Title" element
                     */
                    void setTitle(java.lang.String title);
                    
                    /**
                     * Sets (as xml) the "Title" element
                     */
                    void xsetTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle title);
                    
                    /**
                     * Unsets the "Title" element
                     */
                    void unsetTitle();
                    
                    /**
                     * Gets the "TradeRegDept" element
                     */
                    java.lang.String getTradeRegDept();
                    
                    /**
                     * Gets (as xml) the "TradeRegDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetTradeRegDept();
                    
                    /**
                     * True if has "TradeRegDept" element
                     */
                    boolean isSetTradeRegDept();
                    
                    /**
                     * Sets the "TradeRegDept" element
                     */
                    void setTradeRegDept(java.lang.String tradeRegDept);
                    
                    /**
                     * Sets (as xml) the "TradeRegDept" element
                     */
                    void xsetTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment tradeRegDept);
                    
                    /**
                     * Unsets the "TradeRegDept" element
                     */
                    void unsetTradeRegDept();
                    
                    /**
                     * Gets the "TradeRegDate" element
                     */
                    java.lang.String getTradeRegDate();
                    
                    /**
                     * Gets (as xml) the "TradeRegDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetTradeRegDate();
                    
                    /**
                     * True if has "TradeRegDate" element
                     */
                    boolean isSetTradeRegDate();
                    
                    /**
                     * Sets the "TradeRegDate" element
                     */
                    void setTradeRegDate(java.lang.String tradeRegDate);
                    
                    /**
                     * Sets (as xml) the "TradeRegDate" element
                     */
                    void xsetTradeRegDate(tr.com.mkk.ksp.common.message.v0005.DateType tradeRegDate);
                    
                    /**
                     * Unsets the "TradeRegDate" element
                     */
                    void unsetTradeRegDate();
                    
                    /**
                     * Gets the "TradeRegNo" element
                     */
                    java.lang.String getTradeRegNo();
                    
                    /**
                     * Gets (as xml) the "TradeRegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber xgetTradeRegNo();
                    
                    /**
                     * True if has "TradeRegNo" element
                     */
                    boolean isSetTradeRegNo();
                    
                    /**
                     * Sets the "TradeRegNo" element
                     */
                    void setTradeRegNo(java.lang.String tradeRegNo);
                    
                    /**
                     * Sets (as xml) the "TradeRegNo" element
                     */
                    void xsetTradeRegNo(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber tradeRegNo);
                    
                    /**
                     * Unsets the "TradeRegNo" element
                     */
                    void unsetTradeRegNo();
                    
                    /**
                     * Gets the "TaxDept" element
                     */
                    java.lang.String getTaxDept();
                    
                    /**
                     * Gets (as xml) the "TaxDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxOffice xgetTaxDept();
                    
                    /**
                     * True if has "TaxDept" element
                     */
                    boolean isSetTaxDept();
                    
                    /**
                     * Sets the "TaxDept" element
                     */
                    void setTaxDept(java.lang.String taxDept);
                    
                    /**
                     * Sets (as xml) the "TaxDept" element
                     */
                    void xsetTaxDept(tr.com.mkk.ksp.common.message.v0005.TaxOffice taxDept);
                    
                    /**
                     * Unsets the "TaxDept" element
                     */
                    void unsetTaxDept();
                    
                    /**
                     * Gets the "SwiftBIC" element
                     */
                    java.lang.String getSwiftBIC();
                    
                    /**
                     * Gets (as xml) the "SwiftBIC" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BicCode xgetSwiftBIC();
                    
                    /**
                     * True if has "SwiftBIC" element
                     */
                    boolean isSetSwiftBIC();
                    
                    /**
                     * Sets the "SwiftBIC" element
                     */
                    void setSwiftBIC(java.lang.String swiftBIC);
                    
                    /**
                     * Sets (as xml) the "SwiftBIC" element
                     */
                    void xsetSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode swiftBIC);
                    
                    /**
                     * Unsets the "SwiftBIC" element
                     */
                    void unsetSwiftBIC();
                    
                    /**
                     * Gets the "CCountryCode" element
                     */
                    java.lang.String getCCountryCode();
                    
                    /**
                     * Gets (as xml) the "CCountryCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CountryCode xgetCCountryCode();
                    
                    /**
                     * True if has "CCountryCode" element
                     */
                    boolean isSetCCountryCode();
                    
                    /**
                     * Sets the "CCountryCode" element
                     */
                    void setCCountryCode(java.lang.String cCountryCode);
                    
                    /**
                     * Sets (as xml) the "CCountryCode" element
                     */
                    void xsetCCountryCode(tr.com.mkk.ksp.common.message.v0005.CountryCode cCountryCode);
                    
                    /**
                     * Unsets the "CCountryCode" element
                     */
                    void unsetCCountryCode();
                    
                    /**
                     * Gets the "lei" element
                     */
                    java.lang.String getLei();
                    
                    /**
                     * Gets (as xml) the "lei" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei xgetLei();
                    
                    /**
                     * True if has "lei" element
                     */
                    boolean isSetLei();
                    
                    /**
                     * Sets the "lei" element
                     */
                    void setLei(java.lang.String lei);
                    
                    /**
                     * Sets (as xml) the "lei" element
                     */
                    void xsetLei(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei lei);
                    
                    /**
                     * Unsets the "lei" element
                     */
                    void unsetLei();
                    
                    /**
                     * An XML VolumeNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegNoUpdate$AccountParticipants$VolumeNo.
                     */
                    public interface VolumeNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VolumeNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("volumenofd35elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML FamilyRowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegNoUpdate$AccountParticipants$FamilyRowNo.
                     */
                    public interface FamilyRowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FamilyRowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("familyrownodb69elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML RowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegNoUpdate$AccountParticipants$RowNo.
                     */
                    public interface RowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rownobae5elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML lei(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegNoUpdate$AccountParticipants$Lei.
                     */
                    public interface Lei extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Lei.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("leic510elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegNoUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VobAddressUpdate(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VobAddressUpdate extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VobAddressUpdate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobaddressupdateed24elemtype");
                
                /**
                 * Gets the "RegNo" element
                 */
                java.lang.String getRegNo();
                
                /**
                 * Gets (as xml) the "RegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRegNo();
                
                /**
                 * Sets the "RegNo" element
                 */
                void setRegNo(java.lang.String regNo);
                
                /**
                 * Sets (as xml) the "RegNo" element
                 */
                void xsetRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber regNo);
                
                /**
                 * Gets the "Address" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType getAddress();
                
                /**
                 * True if has "Address" element
                 */
                boolean isSetAddress();
                
                /**
                 * Sets the "Address" element
                 */
                void setAddress(tr.com.mkk.ksp.common.message.v0005.AddressType address);
                
                /**
                 * Appends and returns a new empty "Address" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress();
                
                /**
                 * Unsets the "Address" element
                 */
                void unsetAddress();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobAddressUpdate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VobCancelIdentity(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VobCancelIdentity extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VobCancelIdentity.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobcancelidentitye4e1elemtype");
                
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
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobCancelIdentity) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VobRegistryNoNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VobRegistryNoNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VobRegistryNoNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("vobregistrynonotificationfdb2elemtype");
                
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
                 * Gets the "NCMCode" element
                 */
                java.lang.String getNCMCode();
                
                /**
                 * Gets (as xml) the "NCMCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetNCMCode();
                
                /**
                 * True if has "NCMCode" element
                 */
                boolean isSetNCMCode();
                
                /**
                 * Sets the "NCMCode" element
                 */
                void setNCMCode(java.lang.String ncmCode);
                
                /**
                 * Sets (as xml) the "NCMCode" element
                 */
                void xsetNCMCode(tr.com.mkk.ksp.common.message.v0005.MemberCode ncmCode);
                
                /**
                 * Unsets the "NCMCode" element
                 */
                void unsetNCMCode();
                
                /**
                 * Gets the "Turev" element
                 */
                java.lang.String getTurev();
                
                /**
                 * Gets (as xml) the "Turev" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TurevType xgetTurev();
                
                /**
                 * Sets the "Turev" element
                 */
                void setTurev(java.lang.String turev);
                
                /**
                 * Sets (as xml) the "Turev" element
                 */
                void xsetTurev(tr.com.mkk.ksp.common.message.v0005.TurevType turev);
                
                /**
                 * Gets the "InvsNumber" element
                 */
                java.math.BigDecimal getInvsNumber();
                
                /**
                 * Gets (as xml) the "InvsNumber" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInvsNumber();
                
                /**
                 * Sets the "InvsNumber" element
                 */
                void setInvsNumber(java.math.BigDecimal invsNumber);
                
                /**
                 * Sets (as xml) the "InvsNumber" element
                 */
                void xsetInvsNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber invsNumber);
                
                /**
                 * Gets the "AccountJointType" element
                 */
                java.lang.String getAccountJointType();
                
                /**
                 * Gets (as xml) the "AccountJointType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountJointType xgetAccountJointType();
                
                /**
                 * Sets the "AccountJointType" element
                 */
                void setAccountJointType(java.lang.String accountJointType);
                
                /**
                 * Sets (as xml) the "AccountJointType" element
                 */
                void xsetAccountJointType(tr.com.mkk.ksp.common.message.v0005.AccountJointType accountJointType);
                
                /**
                 * Gets the "PartnershipType" element
                 */
                java.lang.String getPartnershipType();
                
                /**
                 * Gets (as xml) the "PartnershipType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountPartnershipType xgetPartnershipType();
                
                /**
                 * True if has "PartnershipType" element
                 */
                boolean isSetPartnershipType();
                
                /**
                 * Sets the "PartnershipType" element
                 */
                void setPartnershipType(java.lang.String partnershipType);
                
                /**
                 * Sets (as xml) the "PartnershipType" element
                 */
                void xsetPartnershipType(tr.com.mkk.ksp.common.message.v0005.AccountPartnershipType partnershipType);
                
                /**
                 * Unsets the "PartnershipType" element
                 */
                void unsetPartnershipType();
                
                /**
                 * Gets array of all "AccountParticipants" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants[] getAccountParticipantsArray();
                
                /**
                 * Gets ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants getAccountParticipantsArray(int i);
                
                /**
                 * Returns number of "AccountParticipants" element
                 */
                int sizeOfAccountParticipantsArray();
                
                /**
                 * Sets array of all "AccountParticipants" element
                 */
                void setAccountParticipantsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants[] accountParticipantsArray);
                
                /**
                 * Sets ith "AccountParticipants" element
                 */
                void setAccountParticipantsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants accountParticipants);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants insertNewAccountParticipants(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "AccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants addNewAccountParticipants();
                
                /**
                 * Removes the ith "AccountParticipants" element
                 */
                void removeAccountParticipants(int i);
                
                /**
                 * An XML AccountParticipants(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface AccountParticipants extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountParticipants.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountparticipants2f2belemtype");
                    
                    /**
                     * Gets the "RegNo" element
                     */
                    java.lang.String getRegNo();
                    
                    /**
                     * Gets (as xml) the "RegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRegNo();
                    
                    /**
                     * Sets the "RegNo" element
                     */
                    void setRegNo(java.lang.String regNo);
                    
                    /**
                     * Sets (as xml) the "RegNo" element
                     */
                    void xsetRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber regNo);
                    
                    /**
                     * Gets the "DomesticForeign" element
                     */
                    java.lang.String getDomesticForeign();
                    
                    /**
                     * Gets (as xml) the "DomesticForeign" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DomesticForeign xgetDomesticForeign();
                    
                    /**
                     * Sets the "DomesticForeign" element
                     */
                    void setDomesticForeign(java.lang.String domesticForeign);
                    
                    /**
                     * Sets (as xml) the "DomesticForeign" element
                     */
                    void xsetDomesticForeign(tr.com.mkk.ksp.common.message.v0005.DomesticForeign domesticForeign);
                    
                    /**
                     * Gets the "ParticipantIdentityType" element
                     */
                    java.lang.String getParticipantIdentityType();
                    
                    /**
                     * Gets (as xml) the "ParticipantIdentityType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EntityType xgetParticipantIdentityType();
                    
                    /**
                     * Sets the "ParticipantIdentityType" element
                     */
                    void setParticipantIdentityType(java.lang.String participantIdentityType);
                    
                    /**
                     * Sets (as xml) the "ParticipantIdentityType" element
                     */
                    void xsetParticipantIdentityType(tr.com.mkk.ksp.common.message.v0005.EntityType participantIdentityType);
                    
                    /**
                     * Gets the "TaxpayerType" element
                     */
                    java.lang.String getTaxpayerType();
                    
                    /**
                     * Gets (as xml) the "TaxpayerType" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxpayerType xgetTaxpayerType();
                    
                    /**
                     * True if has "TaxpayerType" element
                     */
                    boolean isSetTaxpayerType();
                    
                    /**
                     * Sets the "TaxpayerType" element
                     */
                    void setTaxpayerType(java.lang.String taxpayerType);
                    
                    /**
                     * Sets (as xml) the "TaxpayerType" element
                     */
                    void xsetTaxpayerType(tr.com.mkk.ksp.common.message.v0005.TaxpayerType taxpayerType);
                    
                    /**
                     * Unsets the "TaxpayerType" element
                     */
                    void unsetTaxpayerType();
                    
                    /**
                     * Gets the "InvsStat" element
                     */
                    java.lang.String getInvsStat();
                    
                    /**
                     * Gets (as xml) the "InvsStat" element
                     */
                    org.apache.xmlbeans.XmlString xgetInvsStat();
                    
                    /**
                     * Sets the "InvsStat" element
                     */
                    void setInvsStat(java.lang.String invsStat);
                    
                    /**
                     * Sets (as xml) the "InvsStat" element
                     */
                    void xsetInvsStat(org.apache.xmlbeans.XmlString invsStat);
                    
                    /**
                     * Gets the "PartnershipRatio" element
                     */
                    java.math.BigDecimal getPartnershipRatio();
                    
                    /**
                     * Gets (as xml) the "PartnershipRatio" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio xgetPartnershipRatio();
                    
                    /**
                     * Sets the "PartnershipRatio" element
                     */
                    void setPartnershipRatio(java.math.BigDecimal partnershipRatio);
                    
                    /**
                     * Sets (as xml) the "PartnershipRatio" element
                     */
                    void xsetPartnershipRatio(tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio partnershipRatio);
                    
                    /**
                     * Gets the "Address" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AddressType getAddress();
                    
                    /**
                     * True if has "Address" element
                     */
                    boolean isSetAddress();
                    
                    /**
                     * Sets the "Address" element
                     */
                    void setAddress(tr.com.mkk.ksp.common.message.v0005.AddressType address);
                    
                    /**
                     * Appends and returns a new empty "Address" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AddressType addNewAddress();
                    
                    /**
                     * Unsets the "Address" element
                     */
                    void unsetAddress();
                    
                    /**
                     * Gets the "Name" element
                     */
                    java.lang.String getName();
                    
                    /**
                     * Gets (as xml) the "Name" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetName();
                    
                    /**
                     * True if has "Name" element
                     */
                    boolean isSetName();
                    
                    /**
                     * Sets the "Name" element
                     */
                    void setName(java.lang.String name);
                    
                    /**
                     * Sets (as xml) the "Name" element
                     */
                    void xsetName(tr.com.mkk.ksp.common.message.v0005.InvestorName name);
                    
                    /**
                     * Unsets the "Name" element
                     */
                    void unsetName();
                    
                    /**
                     * Gets the "Surname" element
                     */
                    java.lang.String getSurname();
                    
                    /**
                     * Gets (as xml) the "Surname" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetSurname();
                    
                    /**
                     * True if has "Surname" element
                     */
                    boolean isSetSurname();
                    
                    /**
                     * Sets the "Surname" element
                     */
                    void setSurname(java.lang.String surname);
                    
                    /**
                     * Sets (as xml) the "Surname" element
                     */
                    void xsetSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName surname);
                    
                    /**
                     * Unsets the "Surname" element
                     */
                    void unsetSurname();
                    
                    /**
                     * Gets the "BirthDate" element
                     */
                    java.lang.String getBirthDate();
                    
                    /**
                     * Gets (as xml) the "BirthDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetBirthDate();
                    
                    /**
                     * True if has "BirthDate" element
                     */
                    boolean isSetBirthDate();
                    
                    /**
                     * Sets the "BirthDate" element
                     */
                    void setBirthDate(java.lang.String birthDate);
                    
                    /**
                     * Sets (as xml) the "BirthDate" element
                     */
                    void xsetBirthDate(tr.com.mkk.ksp.common.message.v0005.DateType birthDate);
                    
                    /**
                     * Unsets the "BirthDate" element
                     */
                    void unsetBirthDate();
                    
                    /**
                     * Gets the "IdentityNo" element
                     */
                    java.lang.String getIdentityNo();
                    
                    /**
                     * Gets (as xml) the "IdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetIdentityNo();
                    
                    /**
                     * True if has "IdentityNo" element
                     */
                    boolean isSetIdentityNo();
                    
                    /**
                     * Sets the "IdentityNo" element
                     */
                    void setIdentityNo(java.lang.String identityNo);
                    
                    /**
                     * Sets (as xml) the "IdentityNo" element
                     */
                    void xsetIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber identityNo);
                    
                    /**
                     * Unsets the "IdentityNo" element
                     */
                    void unsetIdentityNo();
                    
                    /**
                     * Gets the "BirthPlace" element
                     */
                    java.lang.String getBirthPlace();
                    
                    /**
                     * Gets (as xml) the "BirthPlace" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BirthPlace xgetBirthPlace();
                    
                    /**
                     * True if has "BirthPlace" element
                     */
                    boolean isSetBirthPlace();
                    
                    /**
                     * Sets the "BirthPlace" element
                     */
                    void setBirthPlace(java.lang.String birthPlace);
                    
                    /**
                     * Sets (as xml) the "BirthPlace" element
                     */
                    void xsetBirthPlace(tr.com.mkk.ksp.common.message.v0005.BirthPlace birthPlace);
                    
                    /**
                     * Unsets the "BirthPlace" element
                     */
                    void unsetBirthPlace();
                    
                    /**
                     * Gets the "TaxIdentityNo" element
                     */
                    java.lang.String getTaxIdentityNo();
                    
                    /**
                     * Gets (as xml) the "TaxIdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetTaxIdentityNo();
                    
                    /**
                     * True if has "TaxIdentityNo" element
                     */
                    boolean isSetTaxIdentityNo();
                    
                    /**
                     * Sets the "TaxIdentityNo" element
                     */
                    void setTaxIdentityNo(java.lang.String taxIdentityNo);
                    
                    /**
                     * Sets (as xml) the "TaxIdentityNo" element
                     */
                    void xsetTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber taxIdentityNo);
                    
                    /**
                     * Unsets the "TaxIdentityNo" element
                     */
                    void unsetTaxIdentityNo();
                    
                    /**
                     * Gets the "FatherName" element
                     */
                    java.lang.String getFatherName();
                    
                    /**
                     * Gets (as xml) the "FatherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetFatherName();
                    
                    /**
                     * True if has "FatherName" element
                     */
                    boolean isSetFatherName();
                    
                    /**
                     * Sets the "FatherName" element
                     */
                    void setFatherName(java.lang.String fatherName);
                    
                    /**
                     * Sets (as xml) the "FatherName" element
                     */
                    void xsetFatherName(tr.com.mkk.ksp.common.message.v0005.InvestorName fatherName);
                    
                    /**
                     * Unsets the "FatherName" element
                     */
                    void unsetFatherName();
                    
                    /**
                     * Gets the "MotherName" element
                     */
                    java.lang.String getMotherName();
                    
                    /**
                     * Gets (as xml) the "MotherName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetMotherName();
                    
                    /**
                     * True if has "MotherName" element
                     */
                    boolean isSetMotherName();
                    
                    /**
                     * Sets the "MotherName" element
                     */
                    void setMotherName(java.lang.String motherName);
                    
                    /**
                     * Sets (as xml) the "MotherName" element
                     */
                    void xsetMotherName(tr.com.mkk.ksp.common.message.v0005.InvestorName motherName);
                    
                    /**
                     * Unsets the "MotherName" element
                     */
                    void unsetMotherName();
                    
                    /**
                     * Gets the "VolumeNo" element
                     */
                    java.lang.String getVolumeNo();
                    
                    /**
                     * Gets (as xml) the "VolumeNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo xgetVolumeNo();
                    
                    /**
                     * True if has "VolumeNo" element
                     */
                    boolean isSetVolumeNo();
                    
                    /**
                     * Sets the "VolumeNo" element
                     */
                    void setVolumeNo(java.lang.String volumeNo);
                    
                    /**
                     * Sets (as xml) the "VolumeNo" element
                     */
                    void xsetVolumeNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo volumeNo);
                    
                    /**
                     * Unsets the "VolumeNo" element
                     */
                    void unsetVolumeNo();
                    
                    /**
                     * Gets the "FamilyRowNo" element
                     */
                    java.lang.String getFamilyRowNo();
                    
                    /**
                     * Gets (as xml) the "FamilyRowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo xgetFamilyRowNo();
                    
                    /**
                     * True if has "FamilyRowNo" element
                     */
                    boolean isSetFamilyRowNo();
                    
                    /**
                     * Sets the "FamilyRowNo" element
                     */
                    void setFamilyRowNo(java.lang.String familyRowNo);
                    
                    /**
                     * Sets (as xml) the "FamilyRowNo" element
                     */
                    void xsetFamilyRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo familyRowNo);
                    
                    /**
                     * Unsets the "FamilyRowNo" element
                     */
                    void unsetFamilyRowNo();
                    
                    /**
                     * Gets the "RowNo" element
                     */
                    java.lang.String getRowNo();
                    
                    /**
                     * Gets (as xml) the "RowNo" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo xgetRowNo();
                    
                    /**
                     * True if has "RowNo" element
                     */
                    boolean isSetRowNo();
                    
                    /**
                     * Sets the "RowNo" element
                     */
                    void setRowNo(java.lang.String rowNo);
                    
                    /**
                     * Sets (as xml) the "RowNo" element
                     */
                    void xsetRowNo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo rowNo);
                    
                    /**
                     * Unsets the "RowNo" element
                     */
                    void unsetRowNo();
                    
                    /**
                     * Gets the "NufKayitMahKoy" element
                     */
                    java.lang.String getNufKayitMahKoy();
                    
                    /**
                     * Gets (as xml) the "NufKayitMahKoy" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitMahKoy();
                    
                    /**
                     * True if has "NufKayitMahKoy" element
                     */
                    boolean isSetNufKayitMahKoy();
                    
                    /**
                     * Sets the "NufKayitMahKoy" element
                     */
                    void setNufKayitMahKoy(java.lang.String nufKayitMahKoy);
                    
                    /**
                     * Sets (as xml) the "NufKayitMahKoy" element
                     */
                    void xsetNufKayitMahKoy(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitMahKoy);
                    
                    /**
                     * Unsets the "NufKayitMahKoy" element
                     */
                    void unsetNufKayitMahKoy();
                    
                    /**
                     * Gets the "NufKayitilce" element
                     */
                    java.lang.String getNufKayitilce();
                    
                    /**
                     * Gets (as xml) the "NufKayitilce" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.WardType xgetNufKayitilce();
                    
                    /**
                     * True if has "NufKayitilce" element
                     */
                    boolean isSetNufKayitilce();
                    
                    /**
                     * Sets the "NufKayitilce" element
                     */
                    void setNufKayitilce(java.lang.String nufKayitilce);
                    
                    /**
                     * Sets (as xml) the "NufKayitilce" element
                     */
                    void xsetNufKayitilce(tr.com.mkk.ksp.common.message.v0005.WardType nufKayitilce);
                    
                    /**
                     * Unsets the "NufKayitilce" element
                     */
                    void unsetNufKayitilce();
                    
                    /**
                     * Gets the "NufKayitilKodu" element
                     */
                    java.lang.String getNufKayitilKodu();
                    
                    /**
                     * Gets (as xml) the "NufKayitilKodu" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CityType xgetNufKayitilKodu();
                    
                    /**
                     * True if has "NufKayitilKodu" element
                     */
                    boolean isSetNufKayitilKodu();
                    
                    /**
                     * Sets the "NufKayitilKodu" element
                     */
                    void setNufKayitilKodu(java.lang.String nufKayitilKodu);
                    
                    /**
                     * Sets (as xml) the "NufKayitilKodu" element
                     */
                    void xsetNufKayitilKodu(tr.com.mkk.ksp.common.message.v0005.CityType nufKayitilKodu);
                    
                    /**
                     * Unsets the "NufKayitilKodu" element
                     */
                    void unsetNufKayitilKodu();
                    
                    /**
                     * Gets the "Gender" element
                     */
                    java.lang.String getGender();
                    
                    /**
                     * Gets (as xml) the "Gender" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorGender xgetGender();
                    
                    /**
                     * True if has "Gender" element
                     */
                    boolean isSetGender();
                    
                    /**
                     * Sets the "Gender" element
                     */
                    void setGender(java.lang.String gender);
                    
                    /**
                     * Sets (as xml) the "Gender" element
                     */
                    void xsetGender(tr.com.mkk.ksp.common.message.v0005.InvestorGender gender);
                    
                    /**
                     * Unsets the "Gender" element
                     */
                    void unsetGender();
                    
                    /**
                     * Gets the "Title" element
                     */
                    java.lang.String getTitle();
                    
                    /**
                     * Gets (as xml) the "Title" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetTitle();
                    
                    /**
                     * True if has "Title" element
                     */
                    boolean isSetTitle();
                    
                    /**
                     * Sets the "Title" element
                     */
                    void setTitle(java.lang.String title);
                    
                    /**
                     * Sets (as xml) the "Title" element
                     */
                    void xsetTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle title);
                    
                    /**
                     * Unsets the "Title" element
                     */
                    void unsetTitle();
                    
                    /**
                     * Gets the "TradeRegDept" element
                     */
                    java.lang.String getTradeRegDept();
                    
                    /**
                     * Gets (as xml) the "TradeRegDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment xgetTradeRegDept();
                    
                    /**
                     * True if has "TradeRegDept" element
                     */
                    boolean isSetTradeRegDept();
                    
                    /**
                     * Sets the "TradeRegDept" element
                     */
                    void setTradeRegDept(java.lang.String tradeRegDept);
                    
                    /**
                     * Sets (as xml) the "TradeRegDept" element
                     */
                    void xsetTradeRegDept(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationDepartment tradeRegDept);
                    
                    /**
                     * Unsets the "TradeRegDept" element
                     */
                    void unsetTradeRegDept();
                    
                    /**
                     * Gets the "TradeRegDate" element
                     */
                    java.lang.String getTradeRegDate();
                    
                    /**
                     * Gets (as xml) the "TradeRegDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetTradeRegDate();
                    
                    /**
                     * True if has "TradeRegDate" element
                     */
                    boolean isSetTradeRegDate();
                    
                    /**
                     * Sets the "TradeRegDate" element
                     */
                    void setTradeRegDate(java.lang.String tradeRegDate);
                    
                    /**
                     * Sets (as xml) the "TradeRegDate" element
                     */
                    void xsetTradeRegDate(tr.com.mkk.ksp.common.message.v0005.DateType tradeRegDate);
                    
                    /**
                     * Unsets the "TradeRegDate" element
                     */
                    void unsetTradeRegDate();
                    
                    /**
                     * Gets the "TradeRegNo" element
                     */
                    java.lang.String getTradeRegNo();
                    
                    /**
                     * Gets (as xml) the "TradeRegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber xgetTradeRegNo();
                    
                    /**
                     * True if has "TradeRegNo" element
                     */
                    boolean isSetTradeRegNo();
                    
                    /**
                     * Sets the "TradeRegNo" element
                     */
                    void setTradeRegNo(java.lang.String tradeRegNo);
                    
                    /**
                     * Sets (as xml) the "TradeRegNo" element
                     */
                    void xsetTradeRegNo(tr.com.mkk.ksp.common.message.v0005.InvestorTradeRegistrationNumber tradeRegNo);
                    
                    /**
                     * Unsets the "TradeRegNo" element
                     */
                    void unsetTradeRegNo();
                    
                    /**
                     * Gets the "TaxDept" element
                     */
                    java.lang.String getTaxDept();
                    
                    /**
                     * Gets (as xml) the "TaxDept" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxOffice xgetTaxDept();
                    
                    /**
                     * True if has "TaxDept" element
                     */
                    boolean isSetTaxDept();
                    
                    /**
                     * Sets the "TaxDept" element
                     */
                    void setTaxDept(java.lang.String taxDept);
                    
                    /**
                     * Sets (as xml) the "TaxDept" element
                     */
                    void xsetTaxDept(tr.com.mkk.ksp.common.message.v0005.TaxOffice taxDept);
                    
                    /**
                     * Unsets the "TaxDept" element
                     */
                    void unsetTaxDept();
                    
                    /**
                     * Gets the "SwiftBIC" element
                     */
                    java.lang.String getSwiftBIC();
                    
                    /**
                     * Gets (as xml) the "SwiftBIC" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.BicCode xgetSwiftBIC();
                    
                    /**
                     * True if has "SwiftBIC" element
                     */
                    boolean isSetSwiftBIC();
                    
                    /**
                     * Sets the "SwiftBIC" element
                     */
                    void setSwiftBIC(java.lang.String swiftBIC);
                    
                    /**
                     * Sets (as xml) the "SwiftBIC" element
                     */
                    void xsetSwiftBIC(tr.com.mkk.ksp.common.message.v0005.BicCode swiftBIC);
                    
                    /**
                     * Unsets the "SwiftBIC" element
                     */
                    void unsetSwiftBIC();
                    
                    /**
                     * Gets the "CCountryCode" element
                     */
                    java.lang.String getCCountryCode();
                    
                    /**
                     * Gets (as xml) the "CCountryCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CountryCode xgetCCountryCode();
                    
                    /**
                     * True if has "CCountryCode" element
                     */
                    boolean isSetCCountryCode();
                    
                    /**
                     * Sets the "CCountryCode" element
                     */
                    void setCCountryCode(java.lang.String cCountryCode);
                    
                    /**
                     * Sets (as xml) the "CCountryCode" element
                     */
                    void xsetCCountryCode(tr.com.mkk.ksp.common.message.v0005.CountryCode cCountryCode);
                    
                    /**
                     * Unsets the "CCountryCode" element
                     */
                    void unsetCCountryCode();
                    
                    /**
                     * Gets the "lei" element
                     */
                    java.lang.String getLei();
                    
                    /**
                     * Gets (as xml) the "lei" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei xgetLei();
                    
                    /**
                     * True if has "lei" element
                     */
                    boolean isSetLei();
                    
                    /**
                     * Sets the "lei" element
                     */
                    void setLei(java.lang.String lei);
                    
                    /**
                     * Sets (as xml) the "lei" element
                     */
                    void xsetLei(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei lei);
                    
                    /**
                     * Unsets the "lei" element
                     */
                    void unsetLei();
                    
                    /**
                     * An XML VolumeNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegistryNoNotification$AccountParticipants$VolumeNo.
                     */
                    public interface VolumeNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VolumeNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("volumeno5862elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.VolumeNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML FamilyRowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegistryNoNotification$AccountParticipants$FamilyRowNo.
                     */
                    public interface FamilyRowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FamilyRowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("familyrowno51aeelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.FamilyRowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML RowNo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegistryNoNotification$AccountParticipants$RowNo.
                     */
                    public interface RowNo extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RowNo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rowno2cb2elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.RowNo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML lei(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VobRegistryNoNotification$AccountParticipants$Lei.
                     */
                    public interface Lei extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Lei.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("leia9a7elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants.Lei) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification.AccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VobRegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DividendPaymentEntry(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface DividendPaymentEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DividendPaymentEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dividendpaymententry52ebelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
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
                 * Gets the "PaymentAccountBranchCode" element
                 */
                java.lang.String getPaymentAccountBranchCode();
                
                /**
                 * Gets (as xml) the "PaymentAccountBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetPaymentAccountBranchCode();
                
                /**
                 * Sets the "PaymentAccountBranchCode" element
                 */
                void setPaymentAccountBranchCode(java.lang.String paymentAccountBranchCode);
                
                /**
                 * Sets (as xml) the "PaymentAccountBranchCode" element
                 */
                void xsetPaymentAccountBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode paymentAccountBranchCode);
                
                /**
                 * Gets the "MKKPaymentAccountNo" element
                 */
                java.lang.String getMKKPaymentAccountNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKPaymentAccountNo();
                
                /**
                 * Sets the "MKKPaymentAccountNo" element
                 */
                void setMKKPaymentAccountNo(java.lang.String mkkPaymentAccountNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentAccountNo" element
                 */
                void xsetMKKPaymentAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkPaymentAccountNo);
                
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
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "TA" element
                 */
                java.math.BigDecimal getTA();
                
                /**
                 * Gets (as xml) the "TA" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetTA();
                
                /**
                 * Sets the "TA" element
                 */
                void setTA(java.math.BigDecimal ta);
                
                /**
                 * Sets (as xml) the "TA" element
                 */
                void xsetTA(tr.com.mkk.ksp.common.message.v0005.TLAmountType ta);
                
                /**
                 * Gets the "TK" element
                 */
                java.math.BigDecimal getTK();
                
                /**
                 * Gets (as xml) the "TK" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetTK();
                
                /**
                 * Sets the "TK" element
                 */
                void setTK(java.math.BigDecimal tk);
                
                /**
                 * Sets (as xml) the "TK" element
                 */
                void xsetTK(tr.com.mkk.ksp.common.message.v0005.TLAmountType tk);
                
                /**
                 * Gets the "DA" element
                 */
                java.math.BigDecimal getDA();
                
                /**
                 * Gets (as xml) the "DA" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetDA();
                
                /**
                 * Sets the "DA" element
                 */
                void setDA(java.math.BigDecimal da);
                
                /**
                 * Sets (as xml) the "DA" element
                 */
                void xsetDA(tr.com.mkk.ksp.common.message.v0005.TLAmountType da);
                
                /**
                 * Gets the "DK" element
                 */
                java.math.BigDecimal getDK();
                
                /**
                 * Gets (as xml) the "DK" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetDK();
                
                /**
                 * Sets the "DK" element
                 */
                void setDK(java.math.BigDecimal dk);
                
                /**
                 * Sets (as xml) the "DK" element
                 */
                void xsetDK(tr.com.mkk.ksp.common.message.v0005.TLAmountType dk);
                
                /**
                 * Gets the "OK" element
                 */
                java.math.BigDecimal getOK();
                
                /**
                 * Gets (as xml) the "OK" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetOK();
                
                /**
                 * True if has "OK" element
                 */
                boolean isSetOK();
                
                /**
                 * Sets the "OK" element
                 */
                void setOK(java.math.BigDecimal ok);
                
                /**
                 * Sets (as xml) the "OK" element
                 */
                void xsetOK(tr.com.mkk.ksp.common.message.v0005.TLAmountType ok);
                
                /**
                 * Unsets the "OK" element
                 */
                void unsetOK();
                
                /**
                 * Gets the "OA" element
                 */
                java.math.BigDecimal getOA();
                
                /**
                 * Gets (as xml) the "OA" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetOA();
                
                /**
                 * True if has "OA" element
                 */
                boolean isSetOA();
                
                /**
                 * Sets the "OA" element
                 */
                void setOA(java.math.BigDecimal oa);
                
                /**
                 * Sets (as xml) the "OA" element
                 */
                void xsetOA(tr.com.mkk.ksp.common.message.v0005.TLAmountType oa);
                
                /**
                 * Unsets the "OA" element
                 */
                void unsetOA();
                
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
                 * Gets the "EFTinfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo getEFTinfo();
                
                /**
                 * True if has "EFTinfo" element
                 */
                boolean isSetEFTinfo();
                
                /**
                 * Sets the "EFTinfo" element
                 */
                void setEFTinfo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo efTinfo);
                
                /**
                 * Appends and returns a new empty "EFTinfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo addNewEFTinfo();
                
                /**
                 * Unsets the "EFTinfo" element
                 */
                void unsetEFTinfo();
                
                /**
                 * An XML EFTinfo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface EFTinfo extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EFTinfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("eftinfo199eelemtype");
                    
                    /**
                     * Gets the "InstEFTCode" element
                     */
                    java.lang.String getInstEFTCode();
                    
                    /**
                     * Gets (as xml) the "InstEFTCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetInstEFTCode();
                    
                    /**
                     * Sets the "InstEFTCode" element
                     */
                    void setInstEFTCode(java.lang.String instEFTCode);
                    
                    /**
                     * Sets (as xml) the "InstEFTCode" element
                     */
                    void xsetInstEFTCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode instEFTCode);
                    
                    /**
                     * Gets the "InstEFTBranchCode" element
                     */
                    java.lang.String getInstEFTBranchCode();
                    
                    /**
                     * Gets (as xml) the "InstEFTBranchCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetInstEFTBranchCode();
                    
                    /**
                     * Sets the "InstEFTBranchCode" element
                     */
                    void setInstEFTBranchCode(java.lang.String instEFTBranchCode);
                    
                    /**
                     * Sets (as xml) the "InstEFTBranchCode" element
                     */
                    void xsetInstEFTBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode instEFTBranchCode);
                    
                    /**
                     * Gets the "AccNo" element
                     */
                    java.lang.String getAccNo();
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetAccNo();
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    void setAccNo(java.lang.String accNo);
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber accNo);
                    
                    /**
                     * Gets the "EFTAlacakliAdSoyadUnvan" element
                     */
                    java.lang.String getEFTAlacakliAdSoyadUnvan();
                    
                    /**
                     * Gets (as xml) the "EFTAlacakliAdSoyadUnvan" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorNewTitle xgetEFTAlacakliAdSoyadUnvan();
                    
                    /**
                     * Sets the "EFTAlacakliAdSoyadUnvan" element
                     */
                    void setEFTAlacakliAdSoyadUnvan(java.lang.String eftAlacakliAdSoyadUnvan);
                    
                    /**
                     * Sets (as xml) the "EFTAlacakliAdSoyadUnvan" element
                     */
                    void xsetEFTAlacakliAdSoyadUnvan(tr.com.mkk.ksp.common.message.v0005.InvestorNewTitle eftAlacakliAdSoyadUnvan);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry.EFTinfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DividendPaymentEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SecurityTransferRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface SecurityTransferRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransferRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransferrequestf1e4elemtype");
                
                /**
                 * Gets the "MsgId" element
                 */
                java.math.BigDecimal getMsgId();
                
                /**
                 * Gets (as xml) the "MsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgId();
                
                /**
                 * Sets the "MsgId" element
                 */
                void setMsgId(java.math.BigDecimal msgId);
                
                /**
                 * Sets (as xml) the "MsgId" element
                 */
                void xsetMsgId(tr.com.mkk.ksp.common.message.v0005.CRINumber msgId);
                
                /**
                 * Gets the "MsgOrderNo" element
                 */
                java.math.BigDecimal getMsgOrderNo();
                
                /**
                 * Gets (as xml) the "MsgOrderNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgOrderNo();
                
                /**
                 * Sets the "MsgOrderNo" element
                 */
                void setMsgOrderNo(java.math.BigDecimal msgOrderNo);
                
                /**
                 * Sets (as xml) the "MsgOrderNo" element
                 */
                void xsetMsgOrderNo(tr.com.mkk.ksp.common.message.v0005.CRINumber msgOrderNo);
                
                /**
                 * Gets the "ProcessType" element
                 */
                java.lang.String getProcessType();
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType xgetProcessType();
                
                /**
                 * Sets the "ProcessType" element
                 */
                void setProcessType(java.lang.String processType);
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType processType);
                
                /**
                 * Gets the "ReasonCode" element
                 */
                java.lang.String getReasonCode();
                
                /**
                 * Gets (as xml) the "ReasonCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode();
                
                /**
                 * Sets the "ReasonCode" element
                 */
                void setReasonCode(java.lang.String reasonCode);
                
                /**
                 * Sets (as xml) the "ReasonCode" element
                 */
                void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode);
                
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
                 * Gets the "ExpiryDate" element
                 */
                java.lang.String getExpiryDate();
                
                /**
                 * Gets (as xml) the "ExpiryDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetExpiryDate();
                
                /**
                 * Sets the "ExpiryDate" element
                 */
                void setExpiryDate(java.lang.String expiryDate);
                
                /**
                 * Sets (as xml) the "ExpiryDate" element
                 */
                void xsetExpiryDate(tr.com.mkk.ksp.common.message.v0005.DateType expiryDate);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference);
                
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
                 * Gets the "SendInvsDesc" element
                 */
                java.lang.String getSendInvsDesc();
                
                /**
                 * Gets (as xml) the "SendInvsDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInvsDesc();
                
                /**
                 * Sets the "SendInvsDesc" element
                 */
                void setSendInvsDesc(java.lang.String sendInvsDesc);
                
                /**
                 * Sets (as xml) the "SendInvsDesc" element
                 */
                void xsetSendInvsDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInvsDesc);
                
                /**
                 * Gets the "SendInstDesc" element
                 */
                java.lang.String getSendInstDesc();
                
                /**
                 * Gets (as xml) the "SendInstDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInstDesc();
                
                /**
                 * Sets the "SendInstDesc" element
                 */
                void setSendInstDesc(java.lang.String sendInstDesc);
                
                /**
                 * Sets (as xml) the "SendInstDesc" element
                 */
                void xsetSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInstDesc);
                
                /**
                 * Gets the "SendInvsRef" element
                 */
                java.lang.String getSendInvsRef();
                
                /**
                 * Gets (as xml) the "SendInvsRef" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef xgetSendInvsRef();
                
                /**
                 * Sets the "SendInvsRef" element
                 */
                void setSendInvsRef(java.lang.String sendInvsRef);
                
                /**
                 * Sets (as xml) the "SendInvsRef" element
                 */
                void xsetSendInvsRef(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef sendInvsRef);
                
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
                 * Gets the "RcvInvsName" element
                 */
                java.lang.String getRcvInvsName();
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                void setRcvInvsName(java.lang.String rcvInvsName);
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                java.lang.String getRcvInvsSurname();
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                
                /**
                 * Gets the "RcvInvsRegNo" element
                 */
                java.lang.String getRcvInvsRegNo();
                
                /**
                 * Gets (as xml) the "RcvInvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRcvInvsRegNo();
                
                /**
                 * True if has "RcvInvsRegNo" element
                 */
                boolean isSetRcvInvsRegNo();
                
                /**
                 * Sets the "RcvInvsRegNo" element
                 */
                void setRcvInvsRegNo(java.lang.String rcvInvsRegNo);
                
                /**
                 * Sets (as xml) the "RcvInvsRegNo" element
                 */
                void xsetRcvInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber rcvInvsRegNo);
                
                /**
                 * Unsets the "RcvInvsRegNo" element
                 */
                void unsetRcvInvsRegNo();
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                java.lang.String getRcvInvsTitle();
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle xgetRcvInvsTitle();
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                void xsetRcvInvsTitle(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle rcvInvsTitle);
                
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
                 * Gets the "EarliestExecutionTime" element
                 */
                java.lang.String getEarliestExecutionTime();
                
                /**
                 * Gets (as xml) the "EarliestExecutionTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEarliestExecutionTime();
                
                /**
                 * Sets the "EarliestExecutionTime" element
                 */
                void setEarliestExecutionTime(java.lang.String earliestExecutionTime);
                
                /**
                 * Sets (as xml) the "EarliestExecutionTime" element
                 */
                void xsetEarliestExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType earliestExecutionTime);
                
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
                 * Gets the "IsGuaranteeTransfer" element
                 */
                java.lang.String getIsGuaranteeTransfer();
                
                /**
                 * Gets (as xml) the "IsGuaranteeTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsGuaranteeTransfer();
                
                /**
                 * Sets the "IsGuaranteeTransfer" element
                 */
                void setIsGuaranteeTransfer(java.lang.String isGuaranteeTransfer);
                
                /**
                 * Sets (as xml) the "IsGuaranteeTransfer" element
                 */
                void xsetIsGuaranteeTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isGuaranteeTransfer);
                
                /**
                 * Gets the "IsImmediateTransfer" element
                 */
                java.lang.String getIsImmediateTransfer();
                
                /**
                 * Gets (as xml) the "IsImmediateTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsImmediateTransfer();
                
                /**
                 * Sets the "IsImmediateTransfer" element
                 */
                void setIsImmediateTransfer(java.lang.String isImmediateTransfer);
                
                /**
                 * Sets (as xml) the "IsImmediateTransfer" element
                 */
                void xsetIsImmediateTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isImmediateTransfer);
                
                /**
                 * Gets the "IsPieceTransfer" element
                 */
                java.lang.String getIsPieceTransfer();
                
                /**
                 * Gets (as xml) the "IsPieceTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceTransfer();
                
                /**
                 * Sets the "IsPieceTransfer" element
                 */
                void setIsPieceTransfer(java.lang.String isPieceTransfer);
                
                /**
                 * Sets (as xml) the "IsPieceTransfer" element
                 */
                void xsetIsPieceTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceTransfer);
                
                /**
                 * Gets the "SendInvsTaxNo" element
                 */
                java.lang.String getSendInvsTaxNo();
                
                /**
                 * Gets (as xml) the "SendInvsTaxNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetSendInvsTaxNo();
                
                /**
                 * True if has "SendInvsTaxNo" element
                 */
                boolean isSetSendInvsTaxNo();
                
                /**
                 * Sets the "SendInvsTaxNo" element
                 */
                void setSendInvsTaxNo(java.lang.String sendInvsTaxNo);
                
                /**
                 * Sets (as xml) the "SendInvsTaxNo" element
                 */
                void xsetSendInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber sendInvsTaxNo);
                
                /**
                 * Unsets the "SendInvsTaxNo" element
                 */
                void unsetSendInvsTaxNo();
                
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
                 * An XML SendInvsRef(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$SecurityTransferRequest$SendInvsRef.
                 */
                public interface SendInvsRef extends tr.com.mkk.ksp.common.message.v0005.MessageReference
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SendInvsRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sendinvsreff519elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.SendInvsRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML RcvInvsTitle(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$SecurityTransferRequest$RcvInvsTitle.
                 */
                public interface RcvInvsTitle extends tr.com.mkk.ksp.common.message.v0005.InvestorTitle
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvInvsTitle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvinvstitle0191elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MutualFundRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface MutualFundRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFundRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mutualfundrequest3af6elemtype");
                
                /**
                 * Gets the "MessageId" element
                 */
                java.math.BigInteger getMessageId();
                
                /**
                 * Gets (as xml) the "MessageId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetMessageId();
                
                /**
                 * Sets the "MessageId" element
                 */
                void setMessageId(java.math.BigInteger messageId);
                
                /**
                 * Sets (as xml) the "MessageId" element
                 */
                void xsetMessageId(tr.com.mkk.ksp.common.message.v0005.MessageId messageId);
                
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
                 * Gets the "IssuerMbrCode" element
                 */
                java.lang.String getIssuerMbrCode();
                
                /**
                 * Gets (as xml) the "IssuerMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerMbrCode();
                
                /**
                 * Sets the "IssuerMbrCode" element
                 */
                void setIssuerMbrCode(java.lang.String issuerMbrCode);
                
                /**
                 * Sets (as xml) the "IssuerMbrCode" element
                 */
                void xsetIssuerMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerMbrCode);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MutualFundRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RegistryNoNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface RegistryNoNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RegistryNoNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("registrynonotification07b9elemtype");
                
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
                 * Gets the "AccountNo" element
                 */
                java.lang.String getAccountNo();
                
                /**
                 * Gets (as xml) the "AccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                
                /**
                 * Sets the "AccountNo" element
                 */
                void setAccountNo(java.lang.String accountNo);
                
                /**
                 * Sets (as xml) the "AccountNo" element
                 */
                void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                
                /**
                 * Gets the "InvRegNo" element
                 */
                java.lang.String getInvRegNo();
                
                /**
                 * Gets (as xml) the "InvRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvRegNo();
                
                /**
                 * Sets the "InvRegNo" element
                 */
                void setInvRegNo(java.lang.String invRegNo);
                
                /**
                 * Sets (as xml) the "InvRegNo" element
                 */
                void xsetInvRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invRegNo);
                
                /**
                 * Gets the "InvestorFirstName" element
                 */
                java.lang.String getInvestorFirstName();
                
                /**
                 * Gets (as xml) the "InvestorFirstName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetInvestorFirstName();
                
                /**
                 * True if has "InvestorFirstName" element
                 */
                boolean isSetInvestorFirstName();
                
                /**
                 * Sets the "InvestorFirstName" element
                 */
                void setInvestorFirstName(java.lang.String investorFirstName);
                
                /**
                 * Sets (as xml) the "InvestorFirstName" element
                 */
                void xsetInvestorFirstName(tr.com.mkk.ksp.common.message.v0005.InvestorName investorFirstName);
                
                /**
                 * Unsets the "InvestorFirstName" element
                 */
                void unsetInvestorFirstName();
                
                /**
                 * Gets the "InvestorSurname" element
                 */
                java.lang.String getInvestorSurname();
                
                /**
                 * Gets (as xml) the "InvestorSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetInvestorSurname();
                
                /**
                 * True if has "InvestorSurname" element
                 */
                boolean isSetInvestorSurname();
                
                /**
                 * Sets the "InvestorSurname" element
                 */
                void setInvestorSurname(java.lang.String investorSurname);
                
                /**
                 * Sets (as xml) the "InvestorSurname" element
                 */
                void xsetInvestorSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName investorSurname);
                
                /**
                 * Unsets the "InvestorSurname" element
                 */
                void unsetInvestorSurname();
                
                /**
                 * Gets the "InvestorTitle" element
                 */
                java.lang.String getInvestorTitle();
                
                /**
                 * Gets (as xml) the "InvestorTitle" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetInvestorTitle();
                
                /**
                 * True if has "InvestorTitle" element
                 */
                boolean isSetInvestorTitle();
                
                /**
                 * Sets the "InvestorTitle" element
                 */
                void setInvestorTitle(java.lang.String investorTitle);
                
                /**
                 * Sets (as xml) the "InvestorTitle" element
                 */
                void xsetInvestorTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle investorTitle);
                
                /**
                 * Unsets the "InvestorTitle" element
                 */
                void unsetInvestorTitle();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ApproveAttachment(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface ApproveAttachment extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ApproveAttachment.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("approveattachment6a70elemtype");
                
                /**
                 * Gets the "DistressInfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo getDistressInfo();
                
                /**
                 * Sets the "DistressInfo" element
                 */
                void setDistressInfo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo distressInfo);
                
                /**
                 * Appends and returns a new empty "DistressInfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo addNewDistressInfo();
                
                /**
                 * Gets the "DistressEntries" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries getDistressEntries();
                
                /**
                 * Sets the "DistressEntries" element
                 */
                void setDistressEntries(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries distressEntries);
                
                /**
                 * Appends and returns a new empty "DistressEntries" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries addNewDistressEntries();
                
                /**
                 * An XML DistressInfo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DistressInfo extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DistressInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("distressinfo9f33elemtype");
                    
                    /**
                     * Gets the "DistressRef" element
                     */
                    java.lang.String getDistressRef();
                    
                    /**
                     * Gets (as xml) the "DistressRef" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AttachmentReferansNoType xgetDistressRef();
                    
                    /**
                     * Sets the "DistressRef" element
                     */
                    void setDistressRef(java.lang.String distressRef);
                    
                    /**
                     * Sets (as xml) the "DistressRef" element
                     */
                    void xsetDistressRef(tr.com.mkk.ksp.common.message.v0005.AttachmentReferansNoType distressRef);
                    
                    /**
                     * Gets the "DistressCourt" element
                     */
                    java.lang.String getDistressCourt();
                    
                    /**
                     * Gets (as xml) the "DistressCourt" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt xgetDistressCourt();
                    
                    /**
                     * Sets the "DistressCourt" element
                     */
                    void setDistressCourt(java.lang.String distressCourt);
                    
                    /**
                     * Sets (as xml) the "DistressCourt" element
                     */
                    void xsetDistressCourt(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt distressCourt);
                    
                    /**
                     * Gets the "DistressDate" element
                     */
                    java.lang.String getDistressDate();
                    
                    /**
                     * Gets (as xml) the "DistressDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetDistressDate();
                    
                    /**
                     * Sets the "DistressDate" element
                     */
                    void setDistressDate(java.lang.String distressDate);
                    
                    /**
                     * Sets (as xml) the "DistressDate" element
                     */
                    void xsetDistressDate(tr.com.mkk.ksp.common.message.v0005.DateType distressDate);
                    
                    /**
                     * Gets the "FileNumber" element
                     */
                    java.lang.String getFileNumber();
                    
                    /**
                     * Gets (as xml) the "FileNumber" element
                     */
                    org.apache.xmlbeans.XmlString xgetFileNumber();
                    
                    /**
                     * Sets the "FileNumber" element
                     */
                    void setFileNumber(java.lang.String fileNumber);
                    
                    /**
                     * Sets (as xml) the "FileNumber" element
                     */
                    void xsetFileNumber(org.apache.xmlbeans.XmlString fileNumber);
                    
                    /**
                     * Gets the "InvRegNo" element
                     */
                    java.lang.String getInvRegNo();
                    
                    /**
                     * Gets (as xml) the "InvRegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvRegNo();
                    
                    /**
                     * Sets the "InvRegNo" element
                     */
                    void setInvRegNo(java.lang.String invRegNo);
                    
                    /**
                     * Sets (as xml) the "InvRegNo" element
                     */
                    void xsetInvRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber invRegNo);
                    
                    /**
                     * Gets the "Decision" element
                     */
                    java.lang.String getDecision();
                    
                    /**
                     * Gets (as xml) the "Decision" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AttachmentOrderType xgetDecision();
                    
                    /**
                     * Sets the "Decision" element
                     */
                    void setDecision(java.lang.String decision);
                    
                    /**
                     * Sets (as xml) the "Decision" element
                     */
                    void xsetDecision(tr.com.mkk.ksp.common.message.v0005.AttachmentOrderType decision);
                    
                    /**
                     * Gets the "DebtAmount" element
                     */
                    java.math.BigDecimal getDebtAmount();
                    
                    /**
                     * Gets (as xml) the "DebtAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetDebtAmount();
                    
                    /**
                     * True if has "DebtAmount" element
                     */
                    boolean isSetDebtAmount();
                    
                    /**
                     * Sets the "DebtAmount" element
                     */
                    void setDebtAmount(java.math.BigDecimal debtAmount);
                    
                    /**
                     * Sets (as xml) the "DebtAmount" element
                     */
                    void xsetDebtAmount(tr.com.mkk.ksp.common.message.v0005.AmountType debtAmount);
                    
                    /**
                     * Unsets the "DebtAmount" element
                     */
                    void unsetDebtAmount();
                    
                    /**
                     * Gets the "Explanation" element
                     */
                    java.lang.String getExplanation();
                    
                    /**
                     * Gets (as xml) the "Explanation" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation xgetExplanation();
                    
                    /**
                     * Sets the "Explanation" element
                     */
                    void setExplanation(java.lang.String explanation);
                    
                    /**
                     * Sets (as xml) the "Explanation" element
                     */
                    void xsetExplanation(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation explanation);
                    
                    /**
                     * Gets the "ErrorCode" element
                     */
                    java.lang.String getErrorCode();
                    
                    /**
                     * Gets (as xml) the "ErrorCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                    
                    /**
                     * Sets the "ErrorCode" element
                     */
                    void setErrorCode(java.lang.String errorCode);
                    
                    /**
                     * Sets (as xml) the "ErrorCode" element
                     */
                    void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                    
                    /**
                     * Gets the "DistressRmvSecurityTransfer" element
                     */
                    java.lang.String getDistressRmvSecurityTransfer();
                    
                    /**
                     * Gets (as xml) the "DistressRmvSecurityTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetDistressRmvSecurityTransfer();
                    
                    /**
                     * True if has "DistressRmvSecurityTransfer" element
                     */
                    boolean isSetDistressRmvSecurityTransfer();
                    
                    /**
                     * Sets the "DistressRmvSecurityTransfer" element
                     */
                    void setDistressRmvSecurityTransfer(java.lang.String distressRmvSecurityTransfer);
                    
                    /**
                     * Sets (as xml) the "DistressRmvSecurityTransfer" element
                     */
                    void xsetDistressRmvSecurityTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo distressRmvSecurityTransfer);
                    
                    /**
                     * Unsets the "DistressRmvSecurityTransfer" element
                     */
                    void unsetDistressRmvSecurityTransfer();
                    
                    /**
                     * An XML DistressCourt(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$ApproveAttachment$DistressInfo$DistressCourt.
                     */
                    public interface DistressCourt extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DistressCourt.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("distresscourtde15elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.DistressCourt) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML Explanation(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$ApproveAttachment$DistressInfo$Explanation.
                     */
                    public interface Explanation extends org.apache.xmlbeans.XmlString
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Explanation.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("explanation1d6eelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo.Explanation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML DistressEntries(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DistressEntries extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DistressEntries.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("distressentriesbbd3elemtype");
                    
                    /**
                     * Gets the "SenderMember" element
                     */
                    java.lang.String getSenderMember();
                    
                    /**
                     * Gets (as xml) the "SenderMember" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSenderMember();
                    
                    /**
                     * Sets the "SenderMember" element
                     */
                    void setSenderMember(java.lang.String senderMember);
                    
                    /**
                     * Sets (as xml) the "SenderMember" element
                     */
                    void xsetSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode senderMember);
                    
                    /**
                     * Gets the "Account" element
                     */
                    java.lang.String getAccount();
                    
                    /**
                     * Gets (as xml) the "Account" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccount();
                    
                    /**
                     * Sets the "Account" element
                     */
                    void setAccount(java.lang.String account);
                    
                    /**
                     * Sets (as xml) the "Account" element
                     */
                    void xsetAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber account);
                    
                    /**
                     * Gets the "Subaccount" element
                     */
                    java.lang.String getSubaccount();
                    
                    /**
                     * Gets (as xml) the "Subaccount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubaccount();
                    
                    /**
                     * Sets the "Subaccount" element
                     */
                    void setSubaccount(java.lang.String subaccount);
                    
                    /**
                     * Sets (as xml) the "Subaccount" element
                     */
                    void xsetSubaccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subaccount);
                    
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
                     * Gets the "SecAddDefCode" element
                     */
                    java.lang.String getSecAddDefCode();
                    
                    /**
                     * Gets (as xml) the "SecAddDefCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetSecAddDefCode();
                    
                    /**
                     * Sets the "SecAddDefCode" element
                     */
                    void setSecAddDefCode(java.lang.String secAddDefCode);
                    
                    /**
                     * Sets (as xml) the "SecAddDefCode" element
                     */
                    void xsetSecAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode secAddDefCode);
                    
                    /**
                     * Gets the "DistressAmount" element
                     */
                    java.math.BigDecimal getDistressAmount();
                    
                    /**
                     * Gets (as xml) the "DistressAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetDistressAmount();
                    
                    /**
                     * Sets the "DistressAmount" element
                     */
                    void setDistressAmount(java.math.BigDecimal distressAmount);
                    
                    /**
                     * Sets (as xml) the "DistressAmount" element
                     */
                    void xsetDistressAmount(tr.com.mkk.ksp.common.message.v0005.AmountType distressAmount);
                    
                    /**
                     * Gets the "PL_Detail" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLDetail getPLDetail();
                    
                    /**
                     * True if has "PL_Detail" element
                     */
                    boolean isSetPLDetail();
                    
                    /**
                     * Sets the "PL_Detail" element
                     */
                    void setPLDetail(tr.com.mkk.ksp.common.message.v0005.PLDetail plDetail);
                    
                    /**
                     * Appends and returns a new empty "PL_Detail" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PLDetail addNewPLDetail();
                    
                    /**
                     * Unsets the "PL_Detail" element
                     */
                    void unsetPLDetail();
                    
                    /**
                     * Gets the "GK_Detail" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail getGKDetail();
                    
                    /**
                     * True if has "GK_Detail" element
                     */
                    boolean isSetGKDetail();
                    
                    /**
                     * Sets the "GK_Detail" element
                     */
                    void setGKDetail(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail gkDetail);
                    
                    /**
                     * Appends and returns a new empty "GK_Detail" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail addNewGKDetail();
                    
                    /**
                     * Unsets the "GK_Detail" element
                     */
                    void unsetGKDetail();
                    
                    /**
                     * An XML GK_Detail(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface GKDetail extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GKDetail.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("gkdetail426belemtype");
                      
                      /**
                       * Gets the "GKCustodianMember" element
                       */
                      java.lang.String getGKCustodianMember();
                      
                      /**
                       * Gets (as xml) the "GKCustodianMember" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.MemberCode xgetGKCustodianMember();
                      
                      /**
                       * Sets the "GKCustodianMember" element
                       */
                      void setGKCustodianMember(java.lang.String gkCustodianMember);
                      
                      /**
                       * Sets (as xml) the "GKCustodianMember" element
                       */
                      void xsetGKCustodianMember(tr.com.mkk.ksp.common.message.v0005.MemberCode gkCustodianMember);
                      
                      /**
                       * Gets the "GKCustodianAccount" element
                       */
                      java.lang.String getGKCustodianAccount();
                      
                      /**
                       * Gets (as xml) the "GKCustodianAccount" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetGKCustodianAccount();
                      
                      /**
                       * Sets the "GKCustodianAccount" element
                       */
                      void setGKCustodianAccount(java.lang.String gkCustodianAccount);
                      
                      /**
                       * Sets (as xml) the "GKCustodianAccount" element
                       */
                      void xsetGKCustodianAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber gkCustodianAccount);
                      
                      /**
                       * Gets the "GKSenderSubAccount" element
                       */
                      java.lang.String getGKSenderSubAccount();
                      
                      /**
                       * Gets (as xml) the "GKSenderSubAccount" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetGKSenderSubAccount();
                      
                      /**
                       * Sets the "GKSenderSubAccount" element
                       */
                      void setGKSenderSubAccount(java.lang.String gkSenderSubAccount);
                      
                      /**
                       * Sets (as xml) the "GKSenderSubAccount" element
                       */
                      void xsetGKSenderSubAccount(tr.com.mkk.ksp.common.message.v0005.SubAccountCode gkSenderSubAccount);
                      
                      /**
                       * Gets the "GKReference" element
                       */
                      java.lang.String getGKReference();
                      
                      /**
                       * Gets (as xml) the "GKReference" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetGKReference();
                      
                      /**
                       * Sets the "GKReference" element
                       */
                      void setGKReference(java.lang.String gkReference);
                      
                      /**
                       * Sets (as xml) the "GKReference" element
                       */
                      void xsetGKReference(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType gkReference);
                      
                      /**
                       * Gets the "InvestorRegistryNo" element
                       */
                      java.lang.String getInvestorRegistryNo();
                      
                      /**
                       * Gets (as xml) the "InvestorRegistryNo" element
                       */
                      tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetInvestorRegistryNo();
                      
                      /**
                       * Sets the "InvestorRegistryNo" element
                       */
                      void setInvestorRegistryNo(java.lang.String investorRegistryNo);
                      
                      /**
                       * Sets (as xml) the "InvestorRegistryNo" element
                       */
                      void xsetInvestorRegistryNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber investorRegistryNo);
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries.GKDetail) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment.DistressEntries) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveAttachment) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML BankruptNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface BankruptNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BankruptNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("bankruptnotification405eelemtype");
                
                /**
                 * Gets the "CustodianMemberCode" element
                 */
                java.lang.String getCustodianMemberCode();
                
                /**
                 * Gets (as xml) the "CustodianMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberTypeCode xgetCustodianMemberCode();
                
                /**
                 * Sets the "CustodianMemberCode" element
                 */
                void setCustodianMemberCode(java.lang.String custodianMemberCode);
                
                /**
                 * Sets (as xml) the "CustodianMemberCode" element
                 */
                void xsetCustodianMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberTypeCode custodianMemberCode);
                
                /**
                 * Gets the "AccountNo" element
                 */
                java.lang.String getAccountNo();
                
                /**
                 * Gets (as xml) the "AccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                
                /**
                 * Sets the "AccountNo" element
                 */
                void setAccountNo(java.lang.String accountNo);
                
                /**
                 * Sets (as xml) the "AccountNo" element
                 */
                void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                
                /**
                 * Gets the "SubAccountCode" element
                 */
                java.lang.String getSubAccountCode();
                
                /**
                 * Gets (as xml) the "SubAccountCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode();
                
                /**
                 * Sets the "SubAccountCode" element
                 */
                void setSubAccountCode(java.lang.String subAccountCode);
                
                /**
                 * Sets (as xml) the "SubAccountCode" element
                 */
                void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode);
                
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
                 * Gets the "AddDefCode" element
                 */
                java.lang.String getAddDefCode();
                
                /**
                 * Gets (as xml) the "AddDefCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetAddDefCode();
                
                /**
                 * Sets the "AddDefCode" element
                 */
                void setAddDefCode(java.lang.String addDefCode);
                
                /**
                 * Sets (as xml) the "AddDefCode" element
                 */
                void xsetAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode addDefCode);
                
                /**
                 * Gets the "BanAmount" element
                 */
                java.math.BigDecimal getBanAmount();
                
                /**
                 * Gets (as xml) the "BanAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetBanAmount();
                
                /**
                 * Sets the "BanAmount" element
                 */
                void setBanAmount(java.math.BigDecimal banAmount);
                
                /**
                 * Sets (as xml) the "BanAmount" element
                 */
                void xsetBanAmount(tr.com.mkk.ksp.common.message.v0005.AmountType banAmount);
                
                /**
                 * Gets the "PLDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLDetail1 getPLDetail();
                
                /**
                 * True if has "PLDetail" element
                 */
                boolean isSetPLDetail();
                
                /**
                 * Sets the "PLDetail" element
                 */
                void setPLDetail(tr.com.mkk.ksp.common.message.v0005.PLDetail1 plDetail);
                
                /**
                 * Appends and returns a new empty "PLDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLDetail1 addNewPLDetail();
                
                /**
                 * Unsets the "PLDetail" element
                 */
                void unsetPLDetail();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BankruptNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML BanNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface BanNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BanNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("bannotification6d3aelemtype");
                
                /**
                 * Gets the "CustodianMemberCode" element
                 */
                java.lang.String getCustodianMemberCode();
                
                /**
                 * Gets (as xml) the "CustodianMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberTypeCode xgetCustodianMemberCode();
                
                /**
                 * Sets the "CustodianMemberCode" element
                 */
                void setCustodianMemberCode(java.lang.String custodianMemberCode);
                
                /**
                 * Sets (as xml) the "CustodianMemberCode" element
                 */
                void xsetCustodianMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberTypeCode custodianMemberCode);
                
                /**
                 * Gets the "AccountNo" element
                 */
                java.lang.String getAccountNo();
                
                /**
                 * Gets (as xml) the "AccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                
                /**
                 * Sets the "AccountNo" element
                 */
                void setAccountNo(java.lang.String accountNo);
                
                /**
                 * Sets (as xml) the "AccountNo" element
                 */
                void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                
                /**
                 * Gets the "SubAccountCode" element
                 */
                java.lang.String getSubAccountCode();
                
                /**
                 * Gets (as xml) the "SubAccountCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode();
                
                /**
                 * Sets the "SubAccountCode" element
                 */
                void setSubAccountCode(java.lang.String subAccountCode);
                
                /**
                 * Sets (as xml) the "SubAccountCode" element
                 */
                void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode);
                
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
                 * Gets the "AddDefCode" element
                 */
                java.lang.String getAddDefCode();
                
                /**
                 * Gets (as xml) the "AddDefCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetAddDefCode();
                
                /**
                 * Sets the "AddDefCode" element
                 */
                void setAddDefCode(java.lang.String addDefCode);
                
                /**
                 * Sets (as xml) the "AddDefCode" element
                 */
                void xsetAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode addDefCode);
                
                /**
                 * Gets the "NewAddDefCode" element
                 */
                java.lang.String getNewAddDefCode();
                
                /**
                 * Gets (as xml) the "NewAddDefCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetNewAddDefCode();
                
                /**
                 * Sets the "NewAddDefCode" element
                 */
                void setNewAddDefCode(java.lang.String newAddDefCode);
                
                /**
                 * Sets (as xml) the "NewAddDefCode" element
                 */
                void xsetNewAddDefCode(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode newAddDefCode);
                
                /**
                 * Gets the "BanAmount" element
                 */
                java.math.BigDecimal getBanAmount();
                
                /**
                 * Gets (as xml) the "BanAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetBanAmount();
                
                /**
                 * Sets the "BanAmount" element
                 */
                void setBanAmount(java.math.BigDecimal banAmount);
                
                /**
                 * Sets (as xml) the "BanAmount" element
                 */
                void xsetBanAmount(tr.com.mkk.ksp.common.message.v0005.AmountType banAmount);
                
                /**
                 * Gets the "PLDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLDetail getPLDetail();
                
                /**
                 * True if has "PLDetail" element
                 */
                boolean isSetPLDetail();
                
                /**
                 * Sets the "PLDetail" element
                 */
                void setPLDetail(tr.com.mkk.ksp.common.message.v0005.PLDetail plDetail);
                
                /**
                 * Appends and returns a new empty "PLDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.PLDetail addNewPLDetail();
                
                /**
                 * Unsets the "PLDetail" element
                 */
                void unsetPLDetail();
                
                /**
                 * Gets the "GKDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GKDetail getGKDetail();
                
                /**
                 * True if has "GKDetail" element
                 */
                boolean isSetGKDetail();
                
                /**
                 * Sets the "GKDetail" element
                 */
                void setGKDetail(tr.com.mkk.ksp.common.message.v0005.GKDetail gkDetail);
                
                /**
                 * Appends and returns a new empty "GKDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GKDetail addNewGKDetail();
                
                /**
                 * Unsets the "GKDetail" element
                 */
                void unsetGKDetail();
                
                /**
                 * Gets the "HCDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.HCDetail getHCDetail();
                
                /**
                 * True if has "HCDetail" element
                 */
                boolean isSetHCDetail();
                
                /**
                 * Sets the "HCDetail" element
                 */
                void setHCDetail(tr.com.mkk.ksp.common.message.v0005.HCDetail hcDetail);
                
                /**
                 * Appends and returns a new empty "HCDetail" element
                 */
                tr.com.mkk.ksp.common.message.v0005.HCDetail addNewHCDetail();
                
                /**
                 * Unsets the "HCDetail" element
                 */
                void unsetHCDetail();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BanNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ApproveBP14(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface ApproveBP14 extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ApproveBP14.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("approvebp14275eelemtype");
                
                /**
                 * Gets the "TransformDate" element
                 */
                java.lang.String getTransformDate();
                
                /**
                 * Gets (as xml) the "TransformDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetTransformDate();
                
                /**
                 * Sets the "TransformDate" element
                 */
                void setTransformDate(java.lang.String transformDate);
                
                /**
                 * Sets (as xml) the "TransformDate" element
                 */
                void xsetTransformDate(tr.com.mkk.ksp.common.message.v0005.DateType transformDate);
                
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
                 * Gets the "OldISIN" element
                 */
                java.lang.String getOldISIN();
                
                /**
                 * Gets (as xml) the "OldISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetOldISIN();
                
                /**
                 * Sets the "OldISIN" element
                 */
                void setOldISIN(java.lang.String oldISIN);
                
                /**
                 * Sets (as xml) the "OldISIN" element
                 */
                void xsetOldISIN(tr.com.mkk.ksp.common.message.v0005.ISIN oldISIN);
                
                /**
                 * Gets the "OldISINGroupCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode.Enum getOldISINGroupCode();
                
                /**
                 * Gets (as xml) the "OldISINGroupCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode xgetOldISINGroupCode();
                
                /**
                 * Sets the "OldISINGroupCode" element
                 */
                void setOldISINGroupCode(tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode.Enum oldISINGroupCode);
                
                /**
                 * Sets (as xml) the "OldISINGroupCode" element
                 */
                void xsetOldISINGroupCode(tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode oldISINGroupCode);
                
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
                 * Gets the "ISINGroupCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode.Enum getISINGroupCode();
                
                /**
                 * Gets (as xml) the "ISINGroupCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode xgetISINGroupCode();
                
                /**
                 * Sets the "ISINGroupCode" element
                 */
                void setISINGroupCode(tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode.Enum isinGroupCode);
                
                /**
                 * Sets (as xml) the "ISINGroupCode" element
                 */
                void xsetISINGroupCode(tr.com.mkk.ksp.common.message.v0005.ClearingGroupCode isinGroupCode);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14 newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14 newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ApproveBP14) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML StandartReturnMessage(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface StandartReturnMessage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StandartReturnMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("standartreturnmessage5b8aelemtype");
                
                /**
                 * Gets the "MKKMessageRef" element
                 */
                java.math.BigInteger getMKKMessageRef();
                
                /**
                 * Gets (as xml) the "MKKMessageRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetMKKMessageRef();
                
                /**
                 * Sets the "MKKMessageRef" element
                 */
                void setMKKMessageRef(java.math.BigInteger mkkMessageRef);
                
                /**
                 * Sets (as xml) the "MKKMessageRef" element
                 */
                void xsetMKKMessageRef(tr.com.mkk.ksp.common.message.v0005.MessageId mkkMessageRef);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.MessageReference senderReference);
                
                /**
                 * Gets array of all "ErrorBody" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody[] getErrorBodyArray();
                
                /**
                 * Gets ith "ErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody getErrorBodyArray(int i);
                
                /**
                 * Returns number of "ErrorBody" element
                 */
                int sizeOfErrorBodyArray();
                
                /**
                 * Sets array of all "ErrorBody" element
                 */
                void setErrorBodyArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody[] errorBodyArray);
                
                /**
                 * Sets ith "ErrorBody" element
                 */
                void setErrorBodyArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody errorBody);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody insertNewErrorBody(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody addNewErrorBody();
                
                /**
                 * Removes the ith "ErrorBody" element
                 */
                void removeErrorBody(int i);
                
                /**
                 * An XML ErrorBody(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ErrorBody extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ErrorBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("errorbodyfd20elemtype");
                    
                    /**
                     * Gets the "MKKOrderSeqNo" element
                     */
                    java.math.BigDecimal getMKKOrderSeqNo();
                    
                    /**
                     * Gets (as xml) the "MKKOrderSeqNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKOrderSeqNo();
                    
                    /**
                     * Sets the "MKKOrderSeqNo" element
                     */
                    void setMKKOrderSeqNo(java.math.BigDecimal mkkOrderSeqNo);
                    
                    /**
                     * Sets (as xml) the "MKKOrderSeqNo" element
                     */
                    void xsetMKKOrderSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkOrderSeqNo);
                    
                    /**
                     * Gets the "MessageNo" element
                     */
                    java.math.BigInteger getMessageNo();
                    
                    /**
                     * Gets (as xml) the "MessageNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MessageId xgetMessageNo();
                    
                    /**
                     * Sets the "MessageNo" element
                     */
                    void setMessageNo(java.math.BigInteger messageNo);
                    
                    /**
                     * Sets (as xml) the "MessageNo" element
                     */
                    void xsetMessageNo(tr.com.mkk.ksp.common.message.v0005.MessageId messageNo);
                    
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
                     * Gets the "ErrorCode" element
                     */
                    java.lang.String getErrorCode();
                    
                    /**
                     * Gets (as xml) the "ErrorCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                    
                    /**
                     * Sets the "ErrorCode" element
                     */
                    void setErrorCode(java.lang.String errorCode);
                    
                    /**
                     * Sets (as xml) the "ErrorCode" element
                     */
                    void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage.ErrorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartReturnMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML InvestorBalances(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface InvestorBalances extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvestorBalances.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("investorbalances4a1felemtype");
                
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
                 * Gets the "BalanceDate" element
                 */
                java.util.Calendar getBalanceDate();
                
                /**
                 * Gets (as xml) the "BalanceDate" element
                 */
                org.apache.xmlbeans.XmlDate xgetBalanceDate();
                
                /**
                 * Sets the "BalanceDate" element
                 */
                void setBalanceDate(java.util.Calendar balanceDate);
                
                /**
                 * Sets (as xml) the "BalanceDate" element
                 */
                void xsetBalanceDate(org.apache.xmlbeans.XmlDate balanceDate);
                
                /**
                 * Gets array of all "BalanceCSV" elements
                 */
                java.util.Calendar[] getBalanceCSVArray();
                
                /**
                 * Gets ith "BalanceCSV" element
                 */
                java.util.Calendar getBalanceCSVArray(int i);
                
                /**
                 * Gets (as xml) array of all "BalanceCSV" elements
                 */
                org.apache.xmlbeans.XmlDate[] xgetBalanceCSVArray();
                
                /**
                 * Gets (as xml) ith "BalanceCSV" element
                 */
                org.apache.xmlbeans.XmlDate xgetBalanceCSVArray(int i);
                
                /**
                 * Returns number of "BalanceCSV" element
                 */
                int sizeOfBalanceCSVArray();
                
                /**
                 * Sets array of all "BalanceCSV" element
                 */
                void setBalanceCSVArray(java.util.Calendar[] balanceCSVArray);
                
                /**
                 * Sets ith "BalanceCSV" element
                 */
                void setBalanceCSVArray(int i, java.util.Calendar balanceCSV);
                
                /**
                 * Sets (as xml) array of all "BalanceCSV" element
                 */
                void xsetBalanceCSVArray(org.apache.xmlbeans.XmlDate[] balanceCSVArray);
                
                /**
                 * Sets (as xml) ith "BalanceCSV" element
                 */
                void xsetBalanceCSVArray(int i, org.apache.xmlbeans.XmlDate balanceCSV);
                
                /**
                 * Inserts the value as the ith "BalanceCSV" element
                 */
                void insertBalanceCSV(int i, java.util.Calendar balanceCSV);
                
                /**
                 * Appends the value as the last "BalanceCSV" element
                 */
                void addBalanceCSV(java.util.Calendar balanceCSV);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceCSV" element
                 */
                org.apache.xmlbeans.XmlDate insertNewBalanceCSV(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceCSV" element
                 */
                org.apache.xmlbeans.XmlDate addNewBalanceCSV();
                
                /**
                 * Removes the ith "BalanceCSV" element
                 */
                void removeBalanceCSV(int i);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InvestorBalances) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MemberUnusedCashEntry(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface MemberUnusedCashEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MemberUnusedCashEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("memberunusedcashentry3fafelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "PaymentAccountBranchCode" element
                 */
                java.lang.String getPaymentAccountBranchCode();
                
                /**
                 * Gets (as xml) the "PaymentAccountBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetPaymentAccountBranchCode();
                
                /**
                 * Sets the "PaymentAccountBranchCode" element
                 */
                void setPaymentAccountBranchCode(java.lang.String paymentAccountBranchCode);
                
                /**
                 * Sets (as xml) the "PaymentAccountBranchCode" element
                 */
                void xsetPaymentAccountBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode paymentAccountBranchCode);
                
                /**
                 * Gets the "MKKPaymentAccountNo" element
                 */
                java.lang.String getMKKPaymentAccountNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKPaymentAccountNo();
                
                /**
                 * Sets the "MKKPaymentAccountNo" element
                 */
                void setMKKPaymentAccountNo(java.lang.String mkkPaymentAccountNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentAccountNo" element
                 */
                void xsetMKKPaymentAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkPaymentAccountNo);
                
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
                 * Gets the "InstTitle" element
                 */
                java.lang.String getInstTitle();
                
                /**
                 * Gets (as xml) the "InstTitle" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DescriptionNewType xgetInstTitle();
                
                /**
                 * Sets the "InstTitle" element
                 */
                void setInstTitle(java.lang.String instTitle);
                
                /**
                 * Sets (as xml) the "InstTitle" element
                 */
                void xsetInstTitle(tr.com.mkk.ksp.common.message.v0005.DescriptionNewType instTitle);
                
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
                 * Gets the "InstEFTCode" element
                 */
                java.lang.String getInstEFTCode();
                
                /**
                 * Gets (as xml) the "InstEFTCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetInstEFTCode();
                
                /**
                 * Sets the "InstEFTCode" element
                 */
                void setInstEFTCode(java.lang.String instEFTCode);
                
                /**
                 * Sets (as xml) the "InstEFTCode" element
                 */
                void xsetInstEFTCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode instEFTCode);
                
                /**
                 * Gets the "InstEFTBranchCode" element
                 */
                java.lang.String getInstEFTBranchCode();
                
                /**
                 * Gets (as xml) the "InstEFTBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetInstEFTBranchCode();
                
                /**
                 * Sets the "InstEFTBranchCode" element
                 */
                void setInstEFTBranchCode(java.lang.String instEFTBranchCode);
                
                /**
                 * Sets (as xml) the "InstEFTBranchCode" element
                 */
                void xsetInstEFTBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode instEFTBranchCode);
                
                /**
                 * Gets the "AccNo" element
                 */
                java.lang.String getAccNo();
                
                /**
                 * Gets (as xml) the "AccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetAccNo();
                
                /**
                 * Sets the "AccNo" element
                 */
                void setAccNo(java.lang.String accNo);
                
                /**
                 * Sets (as xml) the "AccNo" element
                 */
                void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber accNo);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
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
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MemberUnusedCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML AllotmentRightEntry(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface AllotmentRightEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AllotmentRightEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("allotmentrightentryd31aelemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
                /**
                 * Gets the "PaymentAccountBranchCode" element
                 */
                java.lang.String getPaymentAccountBranchCode();
                
                /**
                 * Gets (as xml) the "PaymentAccountBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetPaymentAccountBranchCode();
                
                /**
                 * Sets the "PaymentAccountBranchCode" element
                 */
                void setPaymentAccountBranchCode(java.lang.String paymentAccountBranchCode);
                
                /**
                 * Sets (as xml) the "PaymentAccountBranchCode" element
                 */
                void xsetPaymentAccountBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode paymentAccountBranchCode);
                
                /**
                 * Gets the "MKKPaymentAccountNo" element
                 */
                java.lang.String getMKKPaymentAccountNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKPaymentAccountNo();
                
                /**
                 * Sets the "MKKPaymentAccountNo" element
                 */
                void setMKKPaymentAccountNo(java.lang.String mkkPaymentAccountNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentAccountNo" element
                 */
                void xsetMKKPaymentAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkPaymentAccountNo);
                
                /**
                 * Gets the "IhrUyeTitle" element
                 */
                java.lang.String getIhrUyeTitle();
                
                /**
                 * Gets (as xml) the "IhrUyeTitle" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DescriptionNewType xgetIhrUyeTitle();
                
                /**
                 * Sets the "IhrUyeTitle" element
                 */
                void setIhrUyeTitle(java.lang.String ihrUyeTitle);
                
                /**
                 * Sets (as xml) the "IhrUyeTitle" element
                 */
                void xsetIhrUyeTitle(tr.com.mkk.ksp.common.message.v0005.DescriptionNewType ihrUyeTitle);
                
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
                 * Gets the "InstEFTCode" element
                 */
                java.lang.String getInstEFTCode();
                
                /**
                 * Gets (as xml) the "InstEFTCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetInstEFTCode();
                
                /**
                 * Sets the "InstEFTCode" element
                 */
                void setInstEFTCode(java.lang.String instEFTCode);
                
                /**
                 * Sets (as xml) the "InstEFTCode" element
                 */
                void xsetInstEFTCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode instEFTCode);
                
                /**
                 * Gets the "InstEFTBranchCode" element
                 */
                java.lang.String getInstEFTBranchCode();
                
                /**
                 * Gets (as xml) the "InstEFTBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetInstEFTBranchCode();
                
                /**
                 * Sets the "InstEFTBranchCode" element
                 */
                void setInstEFTBranchCode(java.lang.String instEFTBranchCode);
                
                /**
                 * Sets (as xml) the "InstEFTBranchCode" element
                 */
                void xsetInstEFTBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode instEFTBranchCode);
                
                /**
                 * Gets the "AccNo" element
                 */
                java.lang.String getAccNo();
                
                /**
                 * Gets (as xml) the "AccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetAccNo();
                
                /**
                 * Sets the "AccNo" element
                 */
                void setAccNo(java.lang.String accNo);
                
                /**
                 * Sets (as xml) the "AccNo" element
                 */
                void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber accNo);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "Explanation" element
                 */
                java.lang.String getExplanation();
                
                /**
                 * Gets (as xml) the "Explanation" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ExplanationType xgetExplanation();
                
                /**
                 * Sets the "Explanation" element
                 */
                void setExplanation(java.lang.String explanation);
                
                /**
                 * Sets (as xml) the "Explanation" element
                 */
                void xsetExplanation(tr.com.mkk.ksp.common.message.v0005.ExplanationType explanation);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.AllotmentRightEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML GeneralAssembly(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface GeneralAssembly extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GeneralAssembly.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("generalassembly0a8eelemtype");
                
                /**
                 * Gets the "IssuerMemberCode" element
                 */
                java.lang.String getIssuerMemberCode();
                
                /**
                 * Gets (as xml) the "IssuerMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerMemberCode();
                
                /**
                 * Sets the "IssuerMemberCode" element
                 */
                void setIssuerMemberCode(java.lang.String issuerMemberCode);
                
                /**
                 * Sets (as xml) the "IssuerMemberCode" element
                 */
                void xsetIssuerMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerMemberCode);
                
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
                 * Gets the "GkRefNo" element
                 */
                java.lang.String getGkRefNo();
                
                /**
                 * Gets (as xml) the "GkRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType xgetGkRefNo();
                
                /**
                 * Sets the "GkRefNo" element
                 */
                void setGkRefNo(java.lang.String gkRefNo);
                
                /**
                 * Sets (as xml) the "GkRefNo" element
                 */
                void xsetGkRefNo(tr.com.mkk.ksp.common.message.v0005.GeneralAssemblyReferansNoType gkRefNo);
                
                /**
                 * Gets the "GenAsslPlace" element
                 */
                java.lang.String getGenAsslPlace();
                
                /**
                 * Gets (as xml) the "GenAsslPlace" element
                 */
                org.apache.xmlbeans.XmlString xgetGenAsslPlace();
                
                /**
                 * Sets the "GenAsslPlace" element
                 */
                void setGenAsslPlace(java.lang.String genAsslPlace);
                
                /**
                 * Sets (as xml) the "GenAsslPlace" element
                 */
                void xsetGenAsslPlace(org.apache.xmlbeans.XmlString genAsslPlace);
                
                /**
                 * Gets the "GenAsslDate" element
                 */
                java.lang.String getGenAsslDate();
                
                /**
                 * Gets (as xml) the "GenAsslDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetGenAsslDate();
                
                /**
                 * Sets the "GenAsslDate" element
                 */
                void setGenAsslDate(java.lang.String genAsslDate);
                
                /**
                 * Sets (as xml) the "GenAsslDate" element
                 */
                void xsetGenAsslDate(tr.com.mkk.ksp.common.message.v0005.DateType genAsslDate);
                
                /**
                 * Gets the "GenAsslTime" element
                 */
                java.lang.String getGenAsslTime();
                
                /**
                 * Gets (as xml) the "GenAsslTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetGenAsslTime();
                
                /**
                 * Sets the "GenAsslTime" element
                 */
                void setGenAsslTime(java.lang.String genAsslTime);
                
                /**
                 * Sets (as xml) the "GenAsslTime" element
                 */
                void xsetGenAsslTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType genAsslTime);
                
                /**
                 * Gets the "GenAsslExplanation" element
                 */
                java.lang.String getGenAsslExplanation();
                
                /**
                 * Gets (as xml) the "GenAsslExplanation" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation xgetGenAsslExplanation();
                
                /**
                 * True if has "GenAsslExplanation" element
                 */
                boolean isSetGenAsslExplanation();
                
                /**
                 * Sets the "GenAsslExplanation" element
                 */
                void setGenAsslExplanation(java.lang.String genAsslExplanation);
                
                /**
                 * Sets (as xml) the "GenAsslExplanation" element
                 */
                void xsetGenAsslExplanation(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation genAsslExplanation);
                
                /**
                 * Unsets the "GenAsslExplanation" element
                 */
                void unsetGenAsslExplanation();
                
                /**
                 * An XML GenAsslExplanation(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$GeneralAssembly$GenAsslExplanation.
                 */
                public interface GenAsslExplanation extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GenAsslExplanation.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("genasslexplanationc6e8elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly.GenAsslExplanation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.GeneralAssembly) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SecurityCancelTransferRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface SecurityCancelTransferRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityCancelTransferRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitycanceltransferrequestb38aelemtype");
                
                /**
                 * Gets the "MsgId" element
                 */
                java.math.BigDecimal getMsgId();
                
                /**
                 * Gets (as xml) the "MsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgId();
                
                /**
                 * Sets the "MsgId" element
                 */
                void setMsgId(java.math.BigDecimal msgId);
                
                /**
                 * Sets (as xml) the "MsgId" element
                 */
                void xsetMsgId(tr.com.mkk.ksp.common.message.v0005.CRINumber msgId);
                
                /**
                 * Gets the "MsgOrderNo" element
                 */
                java.math.BigDecimal getMsgOrderNo();
                
                /**
                 * Gets (as xml) the "MsgOrderNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgOrderNo();
                
                /**
                 * Sets the "MsgOrderNo" element
                 */
                void setMsgOrderNo(java.math.BigDecimal msgOrderNo);
                
                /**
                 * Sets (as xml) the "MsgOrderNo" element
                 */
                void xsetMsgOrderNo(tr.com.mkk.ksp.common.message.v0005.CRINumber msgOrderNo);
                
                /**
                 * Gets the "ProcessType" element
                 */
                java.lang.String getProcessType();
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType xgetProcessType();
                
                /**
                 * Sets the "ProcessType" element
                 */
                void setProcessType(java.lang.String processType);
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType processType);
                
                /**
                 * Gets the "ReasonCode" element
                 */
                java.lang.String getReasonCode();
                
                /**
                 * Gets (as xml) the "ReasonCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode();
                
                /**
                 * Sets the "ReasonCode" element
                 */
                void setReasonCode(java.lang.String reasonCode);
                
                /**
                 * Sets (as xml) the "ReasonCode" element
                 */
                void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode);
                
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
                 * Gets the "ExpiryDate" element
                 */
                java.lang.String getExpiryDate();
                
                /**
                 * Gets (as xml) the "ExpiryDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetExpiryDate();
                
                /**
                 * Sets the "ExpiryDate" element
                 */
                void setExpiryDate(java.lang.String expiryDate);
                
                /**
                 * Sets (as xml) the "ExpiryDate" element
                 */
                void xsetExpiryDate(tr.com.mkk.ksp.common.message.v0005.DateType expiryDate);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference);
                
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
                 * Gets the "SendInvsDesc" element
                 */
                java.lang.String getSendInvsDesc();
                
                /**
                 * Gets (as xml) the "SendInvsDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInvsDesc();
                
                /**
                 * Sets the "SendInvsDesc" element
                 */
                void setSendInvsDesc(java.lang.String sendInvsDesc);
                
                /**
                 * Sets (as xml) the "SendInvsDesc" element
                 */
                void xsetSendInvsDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInvsDesc);
                
                /**
                 * Gets the "SendInstDesc" element
                 */
                java.lang.String getSendInstDesc();
                
                /**
                 * Gets (as xml) the "SendInstDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInstDesc();
                
                /**
                 * Sets the "SendInstDesc" element
                 */
                void setSendInstDesc(java.lang.String sendInstDesc);
                
                /**
                 * Sets (as xml) the "SendInstDesc" element
                 */
                void xsetSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInstDesc);
                
                /**
                 * Gets the "SendInvsRef" element
                 */
                java.lang.String getSendInvsRef();
                
                /**
                 * Gets (as xml) the "SendInvsRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSendInvsRef();
                
                /**
                 * Sets the "SendInvsRef" element
                 */
                void setSendInvsRef(java.lang.String sendInvsRef);
                
                /**
                 * Sets (as xml) the "SendInvsRef" element
                 */
                void xsetSendInvsRef(tr.com.mkk.ksp.common.message.v0005.MessageReference sendInvsRef);
                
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
                 * Gets the "RcvInvsName" element
                 */
                java.lang.String getRcvInvsName();
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                void setRcvInvsName(java.lang.String rcvInvsName);
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                java.lang.String getRcvInvsSurname();
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                
                /**
                 * Gets the "RcvInvsRegNo" element
                 */
                java.lang.String getRcvInvsRegNo();
                
                /**
                 * Gets (as xml) the "RcvInvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRcvInvsRegNo();
                
                /**
                 * True if has "RcvInvsRegNo" element
                 */
                boolean isSetRcvInvsRegNo();
                
                /**
                 * Sets the "RcvInvsRegNo" element
                 */
                void setRcvInvsRegNo(java.lang.String rcvInvsRegNo);
                
                /**
                 * Sets (as xml) the "RcvInvsRegNo" element
                 */
                void xsetRcvInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber rcvInvsRegNo);
                
                /**
                 * Unsets the "RcvInvsRegNo" element
                 */
                void unsetRcvInvsRegNo();
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                java.lang.String getRcvInvsTitle();
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle xgetRcvInvsTitle();
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                void xsetRcvInvsTitle(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle rcvInvsTitle);
                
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
                 * Gets the "EarliestExecutionTime" element
                 */
                java.lang.String getEarliestExecutionTime();
                
                /**
                 * Gets (as xml) the "EarliestExecutionTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEarliestExecutionTime();
                
                /**
                 * Sets the "EarliestExecutionTime" element
                 */
                void setEarliestExecutionTime(java.lang.String earliestExecutionTime);
                
                /**
                 * Sets (as xml) the "EarliestExecutionTime" element
                 */
                void xsetEarliestExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType earliestExecutionTime);
                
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
                 * Gets the "IsGuaranteeTransfer" element
                 */
                java.lang.String getIsGuaranteeTransfer();
                
                /**
                 * Gets (as xml) the "IsGuaranteeTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsGuaranteeTransfer();
                
                /**
                 * Sets the "IsGuaranteeTransfer" element
                 */
                void setIsGuaranteeTransfer(java.lang.String isGuaranteeTransfer);
                
                /**
                 * Sets (as xml) the "IsGuaranteeTransfer" element
                 */
                void xsetIsGuaranteeTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isGuaranteeTransfer);
                
                /**
                 * Gets the "IsImmediateTransfer" element
                 */
                java.lang.String getIsImmediateTransfer();
                
                /**
                 * Gets (as xml) the "IsImmediateTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsImmediateTransfer();
                
                /**
                 * Sets the "IsImmediateTransfer" element
                 */
                void setIsImmediateTransfer(java.lang.String isImmediateTransfer);
                
                /**
                 * Sets (as xml) the "IsImmediateTransfer" element
                 */
                void xsetIsImmediateTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isImmediateTransfer);
                
                /**
                 * Gets the "IsPieceTransfer" element
                 */
                java.lang.String getIsPieceTransfer();
                
                /**
                 * Gets (as xml) the "IsPieceTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceTransfer();
                
                /**
                 * Sets the "IsPieceTransfer" element
                 */
                void setIsPieceTransfer(java.lang.String isPieceTransfer);
                
                /**
                 * Sets (as xml) the "IsPieceTransfer" element
                 */
                void xsetIsPieceTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceTransfer);
                
                /**
                 * Gets the "IsCompletedCancel" element
                 */
                java.lang.String getIsCompletedCancel();
                
                /**
                 * Gets (as xml) the "IsCompletedCancel" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCompletedCancel();
                
                /**
                 * Sets the "IsCompletedCancel" element
                 */
                void setIsCompletedCancel(java.lang.String isCompletedCancel);
                
                /**
                 * Sets (as xml) the "IsCompletedCancel" element
                 */
                void xsetIsCompletedCancel(tr.com.mkk.ksp.common.message.v0005.YesNo isCompletedCancel);
                
                /**
                 * Gets the "RelatedMsgId" element
                 */
                java.math.BigDecimal getRelatedMsgId();
                
                /**
                 * Gets (as xml) the "RelatedMsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedMsgId();
                
                /**
                 * Sets the "RelatedMsgId" element
                 */
                void setRelatedMsgId(java.math.BigDecimal relatedMsgId);
                
                /**
                 * Sets (as xml) the "RelatedMsgId" element
                 */
                void xsetRelatedMsgId(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedMsgId);
                
                /**
                 * Gets the "RelatedMsgOrderNo" element
                 */
                java.math.BigDecimal getRelatedMsgOrderNo();
                
                /**
                 * Gets (as xml) the "RelatedMsgOrderNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRelatedMsgOrderNo();
                
                /**
                 * Sets the "RelatedMsgOrderNo" element
                 */
                void setRelatedMsgOrderNo(java.math.BigDecimal relatedMsgOrderNo);
                
                /**
                 * Sets (as xml) the "RelatedMsgOrderNo" element
                 */
                void xsetRelatedMsgOrderNo(tr.com.mkk.ksp.common.message.v0005.CRINumber relatedMsgOrderNo);
                
                /**
                 * Gets the "RelatedReference" element
                 */
                java.lang.String getRelatedReference();
                
                /**
                 * Gets (as xml) the "RelatedReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetRelatedReference();
                
                /**
                 * Sets the "RelatedReference" element
                 */
                void setRelatedReference(java.lang.String relatedReference);
                
                /**
                 * Sets (as xml) the "RelatedReference" element
                 */
                void xsetRelatedReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType relatedReference);
                
                /**
                 * An XML RcvInvsTitle(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$SecurityCancelTransferRequest$RcvInvsTitle.
                 */
                public interface RcvInvsTitle extends tr.com.mkk.ksp.common.message.v0005.InvestorTitle
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvInvsTitle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvinvstitle8d77elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityCancelTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewRegistrationRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface NewRegistrationRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewRegistrationRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newregistrationrequestede6elemtype");
                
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
                 * Gets the "DenominationCurreny" element
                 */
                java.lang.String getDenominationCurreny();
                
                /**
                 * Gets (as xml) the "DenominationCurreny" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetDenominationCurreny();
                
                /**
                 * Sets the "DenominationCurreny" element
                 */
                void setDenominationCurreny(java.lang.String denominationCurreny);
                
                /**
                 * Sets (as xml) the "DenominationCurreny" element
                 */
                void xsetDenominationCurreny(tr.com.mkk.ksp.common.message.v0005.CurrencyCode denominationCurreny);
                
                /**
                 * Gets array of all "DenominationDetails" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails[] getDenominationDetailsArray();
                
                /**
                 * Gets ith "DenominationDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails getDenominationDetailsArray(int i);
                
                /**
                 * Returns number of "DenominationDetails" element
                 */
                int sizeOfDenominationDetailsArray();
                
                /**
                 * Sets array of all "DenominationDetails" element
                 */
                void setDenominationDetailsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails[] denominationDetailsArray);
                
                /**
                 * Sets ith "DenominationDetails" element
                 */
                void setDenominationDetailsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails denominationDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "DenominationDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails insertNewDenominationDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "DenominationDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails addNewDenominationDetails();
                
                /**
                 * Removes the ith "DenominationDetails" element
                 */
                void removeDenominationDetails(int i);
                
                /**
                 * An XML DenominationDetails(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DenominationDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DenominationDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("denominationdetails20ddelemtype");
                    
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
                     * Gets the "FirstSerialNo" element
                     */
                    java.lang.String getFirstSerialNo();
                    
                    /**
                     * Gets (as xml) the "FirstSerialNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SeriNumberType xgetFirstSerialNo();
                    
                    /**
                     * Sets the "FirstSerialNo" element
                     */
                    void setFirstSerialNo(java.lang.String firstSerialNo);
                    
                    /**
                     * Sets (as xml) the "FirstSerialNo" element
                     */
                    void xsetFirstSerialNo(tr.com.mkk.ksp.common.message.v0005.SeriNumberType firstSerialNo);
                    
                    /**
                     * Gets the "LastSerialNo" element
                     */
                    java.lang.String getLastSerialNo();
                    
                    /**
                     * Gets (as xml) the "LastSerialNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SeriNumberType xgetLastSerialNo();
                    
                    /**
                     * Sets the "LastSerialNo" element
                     */
                    void setLastSerialNo(java.lang.String lastSerialNo);
                    
                    /**
                     * Sets (as xml) the "LastSerialNo" element
                     */
                    void xsetLastSerialNo(tr.com.mkk.ksp.common.message.v0005.SeriNumberType lastSerialNo);
                    
                    /**
                     * Gets the "Formation" element
                     */
                    java.lang.String getFormation();
                    
                    /**
                     * Gets (as xml) the "Formation" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.FormationType xgetFormation();
                    
                    /**
                     * Sets the "Formation" element
                     */
                    void setFormation(java.lang.String formation);
                    
                    /**
                     * Sets (as xml) the "Formation" element
                     */
                    void xsetFormation(tr.com.mkk.ksp.common.message.v0005.FormationType formation);
                    
                    /**
                     * Gets the "FormationGroup" element
                     */
                    java.lang.String getFormationGroup();
                    
                    /**
                     * Gets (as xml) the "FormationGroup" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.FormationGroupType xgetFormationGroup();
                    
                    /**
                     * Sets the "FormationGroup" element
                     */
                    void setFormationGroup(java.lang.String formationGroup);
                    
                    /**
                     * Sets (as xml) the "FormationGroup" element
                     */
                    void xsetFormationGroup(tr.com.mkk.ksp.common.message.v0005.FormationGroupType formationGroup);
                    
                    /**
                     * Gets the "Denomination" element
                     */
                    java.math.BigDecimal getDenomination();
                    
                    /**
                     * Gets (as xml) the "Denomination" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DenominationType xgetDenomination();
                    
                    /**
                     * Sets the "Denomination" element
                     */
                    void setDenomination(java.math.BigDecimal denomination);
                    
                    /**
                     * Sets (as xml) the "Denomination" element
                     */
                    void xsetDenomination(tr.com.mkk.ksp.common.message.v0005.DenominationType denomination);
                    
                    /**
                     * Gets the "IsBearer" element
                     */
                    java.lang.String getIsBearer();
                    
                    /**
                     * Gets (as xml) the "IsBearer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsBearer();
                    
                    /**
                     * Sets the "IsBearer" element
                     */
                    void setIsBearer(java.lang.String isBearer);
                    
                    /**
                     * Sets (as xml) the "IsBearer" element
                     */
                    void xsetIsBearer(tr.com.mkk.ksp.common.message.v0005.YesNo isBearer);
                    
                    /**
                     * Gets the "DividendCouponNo" element
                     */
                    java.lang.String getDividendCouponNo();
                    
                    /**
                     * Gets (as xml) the "DividendCouponNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DividentCouponNoType xgetDividendCouponNo();
                    
                    /**
                     * Sets the "DividendCouponNo" element
                     */
                    void setDividendCouponNo(java.lang.String dividendCouponNo);
                    
                    /**
                     * Sets (as xml) the "DividendCouponNo" element
                     */
                    void xsetDividendCouponNo(tr.com.mkk.ksp.common.message.v0005.DividentCouponNoType dividendCouponNo);
                    
                    /**
                     * Gets the "PreferenceCouponNo" element
                     */
                    java.lang.String getPreferenceCouponNo();
                    
                    /**
                     * Gets (as xml) the "PreferenceCouponNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.PreferenceCouponNoType xgetPreferenceCouponNo();
                    
                    /**
                     * Sets the "PreferenceCouponNo" element
                     */
                    void setPreferenceCouponNo(java.lang.String preferenceCouponNo);
                    
                    /**
                     * Sets (as xml) the "PreferenceCouponNo" element
                     */
                    void xsetPreferenceCouponNo(tr.com.mkk.ksp.common.message.v0005.PreferenceCouponNoType preferenceCouponNo);
                    
                    /**
                     * Gets the "Unit" element
                     */
                    java.lang.String getUnit();
                    
                    /**
                     * Gets (as xml) the "Unit" element
                     */
                    org.apache.xmlbeans.XmlString xgetUnit();
                    
                    /**
                     * Sets the "Unit" element
                     */
                    void setUnit(java.lang.String unit);
                    
                    /**
                     * Sets (as xml) the "Unit" element
                     */
                    void xsetUnit(org.apache.xmlbeans.XmlString unit);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest.DenominationDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRegistrationRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SecurityTransferCancelled(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface SecurityTransferCancelled extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransferCancelled.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransfercancelleddde6elemtype");
                
                /**
                 * Gets the "MsgId" element
                 */
                java.math.BigDecimal getMsgId();
                
                /**
                 * Gets (as xml) the "MsgId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgId();
                
                /**
                 * Sets the "MsgId" element
                 */
                void setMsgId(java.math.BigDecimal msgId);
                
                /**
                 * Sets (as xml) the "MsgId" element
                 */
                void xsetMsgId(tr.com.mkk.ksp.common.message.v0005.CRINumber msgId);
                
                /**
                 * Gets the "MsgOrderNo" element
                 */
                java.math.BigDecimal getMsgOrderNo();
                
                /**
                 * Gets (as xml) the "MsgOrderNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgOrderNo();
                
                /**
                 * Sets the "MsgOrderNo" element
                 */
                void setMsgOrderNo(java.math.BigDecimal msgOrderNo);
                
                /**
                 * Sets (as xml) the "MsgOrderNo" element
                 */
                void xsetMsgOrderNo(tr.com.mkk.ksp.common.message.v0005.CRINumber msgOrderNo);
                
                /**
                 * Gets the "ProcessType" element
                 */
                java.lang.String getProcessType();
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType xgetProcessType();
                
                /**
                 * Sets the "ProcessType" element
                 */
                void setProcessType(java.lang.String processType);
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.SecurityTransferProcessType processType);
                
                /**
                 * Gets the "ReasonCode" element
                 */
                java.lang.String getReasonCode();
                
                /**
                 * Gets (as xml) the "ReasonCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode();
                
                /**
                 * Sets the "ReasonCode" element
                 */
                void setReasonCode(java.lang.String reasonCode);
                
                /**
                 * Sets (as xml) the "ReasonCode" element
                 */
                void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode);
                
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
                 * Gets the "ExpiryDate" element
                 */
                java.lang.String getExpiryDate();
                
                /**
                 * Gets (as xml) the "ExpiryDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetExpiryDate();
                
                /**
                 * Sets the "ExpiryDate" element
                 */
                void setExpiryDate(java.lang.String expiryDate);
                
                /**
                 * Sets (as xml) the "ExpiryDate" element
                 */
                void xsetExpiryDate(tr.com.mkk.ksp.common.message.v0005.DateType expiryDate);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.AbstractReferenceType senderReference);
                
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
                 * Gets the "SendInvsDesc" element
                 */
                java.lang.String getSendInvsDesc();
                
                /**
                 * Gets (as xml) the "SendInvsDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInvsDesc();
                
                /**
                 * Sets the "SendInvsDesc" element
                 */
                void setSendInvsDesc(java.lang.String sendInvsDesc);
                
                /**
                 * Sets (as xml) the "SendInvsDesc" element
                 */
                void xsetSendInvsDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInvsDesc);
                
                /**
                 * Gets the "SendInstDesc" element
                 */
                java.lang.String getSendInstDesc();
                
                /**
                 * Gets (as xml) the "SendInstDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType xgetSendInstDesc();
                
                /**
                 * Sets the "SendInstDesc" element
                 */
                void setSendInstDesc(java.lang.String sendInstDesc);
                
                /**
                 * Sets (as xml) the "SendInstDesc" element
                 */
                void xsetSendInstDesc(tr.com.mkk.ksp.common.message.v0005.FreeDescriptionType sendInstDesc);
                
                /**
                 * Gets the "SendInvsRef" element
                 */
                java.lang.String getSendInvsRef();
                
                /**
                 * Gets (as xml) the "SendInvsRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSendInvsRef();
                
                /**
                 * Sets the "SendInvsRef" element
                 */
                void setSendInvsRef(java.lang.String sendInvsRef);
                
                /**
                 * Sets (as xml) the "SendInvsRef" element
                 */
                void xsetSendInvsRef(tr.com.mkk.ksp.common.message.v0005.MessageReference sendInvsRef);
                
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
                 * Gets the "RcvInvsName" element
                 */
                java.lang.String getRcvInvsName();
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                void setRcvInvsName(java.lang.String rcvInvsName);
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                java.lang.String getRcvInvsSurname();
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                
                /**
                 * Gets the "RcvInvsRegNo" element
                 */
                java.lang.String getRcvInvsRegNo();
                
                /**
                 * Gets (as xml) the "RcvInvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber xgetRcvInvsRegNo();
                
                /**
                 * True if has "RcvInvsRegNo" element
                 */
                boolean isSetRcvInvsRegNo();
                
                /**
                 * Sets the "RcvInvsRegNo" element
                 */
                void setRcvInvsRegNo(java.lang.String rcvInvsRegNo);
                
                /**
                 * Sets (as xml) the "RcvInvsRegNo" element
                 */
                void xsetRcvInvsRegNo(tr.com.mkk.ksp.common.message.v0005.TakasbankRegisterNumber rcvInvsRegNo);
                
                /**
                 * Unsets the "RcvInvsRegNo" element
                 */
                void unsetRcvInvsRegNo();
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                java.lang.String getRcvInvsTitle();
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle xgetRcvInvsTitle();
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                void xsetRcvInvsTitle(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle rcvInvsTitle);
                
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
                 * Gets the "EarliestExecutionTime" element
                 */
                java.lang.String getEarliestExecutionTime();
                
                /**
                 * Gets (as xml) the "EarliestExecutionTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEarliestExecutionTime();
                
                /**
                 * Sets the "EarliestExecutionTime" element
                 */
                void setEarliestExecutionTime(java.lang.String earliestExecutionTime);
                
                /**
                 * Sets (as xml) the "EarliestExecutionTime" element
                 */
                void xsetEarliestExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType earliestExecutionTime);
                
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
                 * Gets the "IsGuaranteeTransfer" element
                 */
                java.lang.String getIsGuaranteeTransfer();
                
                /**
                 * Gets (as xml) the "IsGuaranteeTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsGuaranteeTransfer();
                
                /**
                 * Sets the "IsGuaranteeTransfer" element
                 */
                void setIsGuaranteeTransfer(java.lang.String isGuaranteeTransfer);
                
                /**
                 * Sets (as xml) the "IsGuaranteeTransfer" element
                 */
                void xsetIsGuaranteeTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isGuaranteeTransfer);
                
                /**
                 * Gets the "IsImmediateTransfer" element
                 */
                java.lang.String getIsImmediateTransfer();
                
                /**
                 * Gets (as xml) the "IsImmediateTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsImmediateTransfer();
                
                /**
                 * Sets the "IsImmediateTransfer" element
                 */
                void setIsImmediateTransfer(java.lang.String isImmediateTransfer);
                
                /**
                 * Sets (as xml) the "IsImmediateTransfer" element
                 */
                void xsetIsImmediateTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isImmediateTransfer);
                
                /**
                 * Gets the "IsPieceTransfer" element
                 */
                java.lang.String getIsPieceTransfer();
                
                /**
                 * Gets (as xml) the "IsPieceTransfer" element
                 */
                tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceTransfer();
                
                /**
                 * Sets the "IsPieceTransfer" element
                 */
                void setIsPieceTransfer(java.lang.String isPieceTransfer);
                
                /**
                 * Sets (as xml) the "IsPieceTransfer" element
                 */
                void xsetIsPieceTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceTransfer);
                
                /**
                 * An XML RcvInvsTitle(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$SecurityTransferCancelled$RcvInvsTitle.
                 */
                public interface RcvInvsTitle extends tr.com.mkk.ksp.common.message.v0005.InvestorTitle
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvInvsTitle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvinvstitleb653elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SecurityTransferCancelled) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML InstructionsReturnMessage(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface InstructionsReturnMessage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InstructionsReturnMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("instructionsreturnmessage59b2elemtype");
                
                /**
                 * Gets the "InstCode" element
                 */
                java.lang.String getInstCode();
                
                /**
                 * Gets (as xml) the "InstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InstructionCode xgetInstCode();
                
                /**
                 * Sets the "InstCode" element
                 */
                void setInstCode(java.lang.String instCode);
                
                /**
                 * Sets (as xml) the "InstCode" element
                 */
                void xsetInstCode(tr.com.mkk.ksp.common.message.v0005.InstructionCode instCode);
                
                /**
                 * Gets the "MessageId" element
                 */
                java.math.BigInteger getMessageId();
                
                /**
                 * Gets (as xml) the "MessageId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetMessageId();
                
                /**
                 * Sets the "MessageId" element
                 */
                void setMessageId(java.math.BigInteger messageId);
                
                /**
                 * Sets (as xml) the "MessageId" element
                 */
                void xsetMessageId(tr.com.mkk.ksp.common.message.v0005.MessageId messageId);
                
                /**
                 * Gets the "SenderMember" element
                 */
                java.lang.String getSenderMember();
                
                /**
                 * Gets (as xml) the "SenderMember" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetSenderMember();
                
                /**
                 * Sets the "SenderMember" element
                 */
                void setSenderMember(java.lang.String senderMember);
                
                /**
                 * Sets (as xml) the "SenderMember" element
                 */
                void xsetSenderMember(tr.com.mkk.ksp.common.message.v0005.MemberCode senderMember);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.MessageReference senderReference);
                
                /**
                 * Gets the "MsgSeqNo" element
                 */
                java.math.BigDecimal getMsgSeqNo();
                
                /**
                 * Gets (as xml) the "MsgSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMsgSeqNo();
                
                /**
                 * Sets the "MsgSeqNo" element
                 */
                void setMsgSeqNo(java.math.BigDecimal msgSeqNo);
                
                /**
                 * Sets (as xml) the "MsgSeqNo" element
                 */
                void xsetMsgSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber msgSeqNo);
                
                /**
                 * Gets the "InstId" element
                 */
                java.math.BigDecimal getInstId();
                
                /**
                 * Gets (as xml) the "InstId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInstId();
                
                /**
                 * Sets the "InstId" element
                 */
                void setInstId(java.math.BigDecimal instId);
                
                /**
                 * Sets (as xml) the "InstId" element
                 */
                void xsetInstId(tr.com.mkk.ksp.common.message.v0005.CRINumber instId);
                
                /**
                 * Gets the "InstSeqNo" element
                 */
                java.math.BigDecimal getInstSeqNo();
                
                /**
                 * Gets (as xml) the "InstSeqNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInstSeqNo();
                
                /**
                 * Sets the "InstSeqNo" element
                 */
                void setInstSeqNo(java.math.BigDecimal instSeqNo);
                
                /**
                 * Sets (as xml) the "InstSeqNo" element
                 */
                void xsetInstSeqNo(tr.com.mkk.ksp.common.message.v0005.CRINumber instSeqNo);
                
                /**
                 * Gets the "InstDate" element
                 */
                java.lang.String getInstDate();
                
                /**
                 * Gets (as xml) the "InstDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetInstDate();
                
                /**
                 * Sets the "InstDate" element
                 */
                void setInstDate(java.lang.String instDate);
                
                /**
                 * Sets (as xml) the "InstDate" element
                 */
                void xsetInstDate(tr.com.mkk.ksp.common.message.v0005.DateType instDate);
                
                /**
                 * Gets the "InstStat" element
                 */
                java.lang.String getInstStat();
                
                /**
                 * Gets (as xml) the "InstStat" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InstructionStat xgetInstStat();
                
                /**
                 * Sets the "InstStat" element
                 */
                void setInstStat(java.lang.String instStat);
                
                /**
                 * Sets (as xml) the "InstStat" element
                 */
                void xsetInstStat(tr.com.mkk.ksp.common.message.v0005.InstructionStat instStat);
                
                /**
                 * Gets the "InstTime" element
                 */
                java.lang.String getInstTime();
                
                /**
                 * Gets (as xml) the "InstTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetInstTime();
                
                /**
                 * Sets the "InstTime" element
                 */
                void setInstTime(java.lang.String instTime);
                
                /**
                 * Sets (as xml) the "InstTime" element
                 */
                void xsetInstTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType instTime);
                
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
                 * Gets the "TransferTime" element
                 */
                java.lang.String getTransferTime();
                
                /**
                 * Gets (as xml) the "TransferTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTransferTime();
                
                /**
                 * Sets the "TransferTime" element
                 */
                void setTransferTime(java.lang.String transferTime);
                
                /**
                 * Sets (as xml) the "TransferTime" element
                 */
                void xsetTransferTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType transferTime);
                
                /**
                 * Gets the "FromMbrCode" element
                 */
                java.lang.String getFromMbrCode();
                
                /**
                 * Gets (as xml) the "FromMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetFromMbrCode();
                
                /**
                 * True if has "FromMbrCode" element
                 */
                boolean isSetFromMbrCode();
                
                /**
                 * Sets the "FromMbrCode" element
                 */
                void setFromMbrCode(java.lang.String fromMbrCode);
                
                /**
                 * Sets (as xml) the "FromMbrCode" element
                 */
                void xsetFromMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode fromMbrCode);
                
                /**
                 * Unsets the "FromMbrCode" element
                 */
                void unsetFromMbrCode();
                
                /**
                 * Gets the "FromMbrAccNo" element
                 */
                java.lang.String getFromMbrAccNo();
                
                /**
                 * Gets (as xml) the "FromMbrAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetFromMbrAccNo();
                
                /**
                 * True if has "FromMbrAccNo" element
                 */
                boolean isSetFromMbrAccNo();
                
                /**
                 * Sets the "FromMbrAccNo" element
                 */
                void setFromMbrAccNo(java.lang.String fromMbrAccNo);
                
                /**
                 * Sets (as xml) the "FromMbrAccNo" element
                 */
                void xsetFromMbrAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber fromMbrAccNo);
                
                /**
                 * Unsets the "FromMbrAccNo" element
                 */
                void unsetFromMbrAccNo();
                
                /**
                 * Gets the "FromMbrSubAccCode" element
                 */
                java.lang.String getFromMbrSubAccCode();
                
                /**
                 * Gets (as xml) the "FromMbrSubAccCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetFromMbrSubAccCode();
                
                /**
                 * True if has "FromMbrSubAccCode" element
                 */
                boolean isSetFromMbrSubAccCode();
                
                /**
                 * Sets the "FromMbrSubAccCode" element
                 */
                void setFromMbrSubAccCode(java.lang.String fromMbrSubAccCode);
                
                /**
                 * Sets (as xml) the "FromMbrSubAccCode" element
                 */
                void xsetFromMbrSubAccCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode fromMbrSubAccCode);
                
                /**
                 * Unsets the "FromMbrSubAccCode" element
                 */
                void unsetFromMbrSubAccCode();
                
                /**
                 * Gets the "ToMbrCode" element
                 */
                java.lang.String getToMbrCode();
                
                /**
                 * Gets (as xml) the "ToMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetToMbrCode();
                
                /**
                 * True if has "ToMbrCode" element
                 */
                boolean isSetToMbrCode();
                
                /**
                 * Sets the "ToMbrCode" element
                 */
                void setToMbrCode(java.lang.String toMbrCode);
                
                /**
                 * Sets (as xml) the "ToMbrCode" element
                 */
                void xsetToMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode toMbrCode);
                
                /**
                 * Unsets the "ToMbrCode" element
                 */
                void unsetToMbrCode();
                
                /**
                 * Gets the "ToMbrAccNo" element
                 */
                java.lang.String getToMbrAccNo();
                
                /**
                 * Gets (as xml) the "ToMbrAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetToMbrAccNo();
                
                /**
                 * True if has "ToMbrAccNo" element
                 */
                boolean isSetToMbrAccNo();
                
                /**
                 * Sets the "ToMbrAccNo" element
                 */
                void setToMbrAccNo(java.lang.String toMbrAccNo);
                
                /**
                 * Sets (as xml) the "ToMbrAccNo" element
                 */
                void xsetToMbrAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber toMbrAccNo);
                
                /**
                 * Unsets the "ToMbrAccNo" element
                 */
                void unsetToMbrAccNo();
                
                /**
                 * Gets the "ToMbrSubAccCode" element
                 */
                java.lang.String getToMbrSubAccCode();
                
                /**
                 * Gets (as xml) the "ToMbrSubAccCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetToMbrSubAccCode();
                
                /**
                 * True if has "ToMbrSubAccCode" element
                 */
                boolean isSetToMbrSubAccCode();
                
                /**
                 * Sets the "ToMbrSubAccCode" element
                 */
                void setToMbrSubAccCode(java.lang.String toMbrSubAccCode);
                
                /**
                 * Sets (as xml) the "ToMbrSubAccCode" element
                 */
                void xsetToMbrSubAccCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode toMbrSubAccCode);
                
                /**
                 * Unsets the "ToMbrSubAccCode" element
                 */
                void unsetToMbrSubAccCode();
                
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
                 * Gets the "Remainder" element
                 */
                java.math.BigDecimal getRemainder();
                
                /**
                 * Gets (as xml) the "Remainder" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetRemainder();
                
                /**
                 * Sets the "Remainder" element
                 */
                void setRemainder(java.math.BigDecimal remainder);
                
                /**
                 * Sets (as xml) the "Remainder" element
                 */
                void xsetRemainder(tr.com.mkk.ksp.common.message.v0005.AmountType remainder);
                
                /**
                 * Gets the "ErrorCode" element
                 */
                java.lang.String getErrorCode();
                
                /**
                 * Gets (as xml) the "ErrorCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                
                /**
                 * Sets the "ErrorCode" element
                 */
                void setErrorCode(java.lang.String errorCode);
                
                /**
                 * Sets (as xml) the "ErrorCode" element
                 */
                void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                
                /**
                 * Gets the "SendInvsTaxNo" element
                 */
                java.lang.String getSendInvsTaxNo();
                
                /**
                 * Gets (as xml) the "SendInvsTaxNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetSendInvsTaxNo();
                
                /**
                 * True if has "SendInvsTaxNo" element
                 */
                boolean isSetSendInvsTaxNo();
                
                /**
                 * Sets the "SendInvsTaxNo" element
                 */
                void setSendInvsTaxNo(java.lang.String sendInvsTaxNo);
                
                /**
                 * Sets (as xml) the "SendInvsTaxNo" element
                 */
                void xsetSendInvsTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber sendInvsTaxNo);
                
                /**
                 * Unsets the "SendInvsTaxNo" element
                 */
                void unsetSendInvsTaxNo();
                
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
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.InstructionsReturnMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML SendComingMessage(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface SendComingMessage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SendComingMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sendcomingmessage60feelemtype");
                
                /**
                 * Gets the "NotifRefNo" element
                 */
                java.math.BigDecimal getNotifRefNo();
                
                /**
                 * Gets (as xml) the "NotifRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetNotifRefNo();
                
                /**
                 * Sets the "NotifRefNo" element
                 */
                void setNotifRefNo(java.math.BigDecimal notifRefNo);
                
                /**
                 * Sets (as xml) the "NotifRefNo" element
                 */
                void xsetNotifRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber notifRefNo);
                
                /**
                 * Gets the "NotifStatus" element
                 */
                java.lang.String getNotifStatus();
                
                /**
                 * Gets (as xml) the "NotifStatus" element
                 */
                tr.com.mkk.ksp.common.message.v0005.NotifStatusType xgetNotifStatus();
                
                /**
                 * Sets the "NotifStatus" element
                 */
                void setNotifStatus(java.lang.String notifStatus);
                
                /**
                 * Sets (as xml) the "NotifStatus" element
                 */
                void xsetNotifStatus(tr.com.mkk.ksp.common.message.v0005.NotifStatusType notifStatus);
                
                /**
                 * Gets the "MessageCode" element
                 */
                java.lang.String getMessageCode();
                
                /**
                 * Gets (as xml) the "MessageCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetMessageCode();
                
                /**
                 * Sets the "MessageCode" element
                 */
                void setMessageCode(java.lang.String messageCode);
                
                /**
                 * Sets (as xml) the "MessageCode" element
                 */
                void xsetMessageCode(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode messageCode);
                
                /**
                 * Gets the "MessageFunction" element
                 */
                java.lang.String getMessageFunction();
                
                /**
                 * Gets (as xml) the "MessageFunction" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetMessageFunction();
                
                /**
                 * Sets the "MessageFunction" element
                 */
                void setMessageFunction(java.lang.String messageFunction);
                
                /**
                 * Sets (as xml) the "MessageFunction" element
                 */
                void xsetMessageFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode messageFunction);
                
                /**
                 * Gets the "NotifSendDate" element
                 */
                java.lang.String getNotifSendDate();
                
                /**
                 * Gets (as xml) the "NotifSendDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetNotifSendDate();
                
                /**
                 * Sets the "NotifSendDate" element
                 */
                void setNotifSendDate(java.lang.String notifSendDate);
                
                /**
                 * Sets (as xml) the "NotifSendDate" element
                 */
                void xsetNotifSendDate(tr.com.mkk.ksp.common.message.v0005.DateType notifSendDate);
                
                /**
                 * Gets the "NotifSendTime" element
                 */
                java.lang.String getNotifSendTime();
                
                /**
                 * Gets (as xml) the "NotifSendTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetNotifSendTime();
                
                /**
                 * Sets the "NotifSendTime" element
                 */
                void setNotifSendTime(java.lang.String notifSendTime);
                
                /**
                 * Sets (as xml) the "NotifSendTime" element
                 */
                void xsetNotifSendTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType notifSendTime);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.SendComingMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ClrdDVPRequestReturn(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface ClrdDVPRequestReturn extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ClrdDVPRequestReturn.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("clrddvprequestreturnb92celemtype");
                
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
                 * Gets the "MKKMessageRef" element
                 */
                java.math.BigDecimal getMKKMessageRef();
                
                /**
                 * Gets (as xml) the "MKKMessageRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKMessageRef();
                
                /**
                 * Sets the "MKKMessageRef" element
                 */
                void setMKKMessageRef(java.math.BigDecimal mkkMessageRef);
                
                /**
                 * Sets (as xml) the "MKKMessageRef" element
                 */
                void xsetMKKMessageRef(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkMessageRef);
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.math.BigDecimal getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.math.BigDecimal senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.CRINumber senderReference);
                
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
                 * Gets the "InvSettStat" element
                 */
                java.lang.String getInvSettStat();
                
                /**
                 * Gets (as xml) the "InvSettStat" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetInvSettStat();
                
                /**
                 * Sets the "InvSettStat" element
                 */
                void setInvSettStat(java.lang.String invSettStat);
                
                /**
                 * Sets (as xml) the "InvSettStat" element
                 */
                void xsetInvSettStat(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit invSettStat);
                
                /**
                 * Gets the "InvSettBalance" element
                 */
                java.math.BigDecimal getInvSettBalance();
                
                /**
                 * Gets (as xml) the "InvSettBalance" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetInvSettBalance();
                
                /**
                 * Sets the "InvSettBalance" element
                 */
                void setInvSettBalance(java.math.BigDecimal invSettBalance);
                
                /**
                 * Sets (as xml) the "InvSettBalance" element
                 */
                void xsetInvSettBalance(tr.com.mkk.ksp.common.message.v0005.AmountType invSettBalance);
                
                /**
                 * Gets the "MbrSettStat" element
                 */
                java.lang.String getMbrSettStat();
                
                /**
                 * Gets (as xml) the "MbrSettStat" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit xgetMbrSettStat();
                
                /**
                 * Sets the "MbrSettStat" element
                 */
                void setMbrSettStat(java.lang.String mbrSettStat);
                
                /**
                 * Sets (as xml) the "MbrSettStat" element
                 */
                void xsetMbrSettStat(tr.com.mkk.ksp.common.message.v0005.ChoiceDebitCredit mbrSettStat);
                
                /**
                 * Gets the "MbrSettBalance" element
                 */
                java.math.BigDecimal getMbrSettBalance();
                
                /**
                 * Gets (as xml) the "MbrSettBalance" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetMbrSettBalance();
                
                /**
                 * Sets the "MbrSettBalance" element
                 */
                void setMbrSettBalance(java.math.BigDecimal mbrSettBalance);
                
                /**
                 * Sets (as xml) the "MbrSettBalance" element
                 */
                void xsetMbrSettBalance(tr.com.mkk.ksp.common.message.v0005.AmountType mbrSettBalance);
                
                /**
                 * Gets the "ErrorCode" element
                 */
                java.lang.String getErrorCode();
                
                /**
                 * Gets (as xml) the "ErrorCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                
                /**
                 * Sets the "ErrorCode" element
                 */
                void setErrorCode(java.lang.String errorCode);
                
                /**
                 * Sets (as xml) the "ErrorCode" element
                 */
                void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ClrdDVPRequestReturn) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RightUsing(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface RightUsing extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsing.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightusing9058elemtype");
                
                /**
                 * Gets the "RightUsingInformation" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation getRightUsingInformation();
                
                /**
                 * Sets the "RightUsingInformation" element
                 */
                void setRightUsingInformation(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation rightUsingInformation);
                
                /**
                 * Appends and returns a new empty "RightUsingInformation" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation addNewRightUsingInformation();
                
                /**
                 * Gets the "AllotmentRight" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight getAllotmentRight();
                
                /**
                 * Sets the "AllotmentRight" element
                 */
                void setAllotmentRight(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight allotmentRight);
                
                /**
                 * Appends and returns a new empty "AllotmentRight" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight addNewAllotmentRight();
                
                /**
                 * Gets the "BonusIssue" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue getBonusIssue();
                
                /**
                 * Sets the "BonusIssue" element
                 */
                void setBonusIssue(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue bonusIssue);
                
                /**
                 * Appends and returns a new empty "BonusIssue" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue addNewBonusIssue();
                
                /**
                 * Gets the "CapitalDecrease" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease getCapitalDecrease();
                
                /**
                 * Sets the "CapitalDecrease" element
                 */
                void setCapitalDecrease(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease capitalDecrease);
                
                /**
                 * Appends and returns a new empty "CapitalDecrease" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease addNewCapitalDecrease();
                
                /**
                 * Gets the "Dividend" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend getDividend();
                
                /**
                 * Sets the "Dividend" element
                 */
                void setDividend(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend dividend);
                
                /**
                 * Appends and returns a new empty "Dividend" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend addNewDividend();
                
                /**
                 * Gets the "SqueezeOut" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut getSqueezeOut();
                
                /**
                 * True if has "SqueezeOut" element
                 */
                boolean isSetSqueezeOut();
                
                /**
                 * Sets the "SqueezeOut" element
                 */
                void setSqueezeOut(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut squeezeOut);
                
                /**
                 * Appends and returns a new empty "SqueezeOut" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut addNewSqueezeOut();
                
                /**
                 * Unsets the "SqueezeOut" element
                 */
                void unsetSqueezeOut();
                
                /**
                 * An XML RightUsingInformation(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface RightUsingInformation extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsingInformation.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightusinginformation6bc8elemtype");
                    
                    /**
                     * Gets the "IssuerMemberCode" element
                     */
                    java.lang.String getIssuerMemberCode();
                    
                    /**
                     * Gets (as xml) the "IssuerMemberCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerMemberCode();
                    
                    /**
                     * Sets the "IssuerMemberCode" element
                     */
                    void setIssuerMemberCode(java.lang.String issuerMemberCode);
                    
                    /**
                     * Sets (as xml) the "IssuerMemberCode" element
                     */
                    void xsetIssuerMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerMemberCode);
                    
                    /**
                     * Gets the "FromISIN" element
                     */
                    java.lang.String getFromISIN();
                    
                    /**
                     * Gets (as xml) the "FromISIN" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ISIN xgetFromISIN();
                    
                    /**
                     * Sets the "FromISIN" element
                     */
                    void setFromISIN(java.lang.String fromISIN);
                    
                    /**
                     * Sets (as xml) the "FromISIN" element
                     */
                    void xsetFromISIN(tr.com.mkk.ksp.common.message.v0005.ISIN fromISIN);
                    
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
                     * Gets the "FromSecAddDef" element
                     */
                    java.lang.String getFromSecAddDef();
                    
                    /**
                     * Gets (as xml) the "FromSecAddDef" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode xgetFromSecAddDef();
                    
                    /**
                     * Sets the "FromSecAddDef" element
                     */
                    void setFromSecAddDef(java.lang.String fromSecAddDef);
                    
                    /**
                     * Sets (as xml) the "FromSecAddDef" element
                     */
                    void xsetFromSecAddDef(tr.com.mkk.ksp.common.message.v0005.SecurityAdditionalDefinitionCode fromSecAddDef);
                    
                    /**
                     * Gets the "CapitalIncreaseDate" element
                     */
                    java.lang.String getCapitalIncreaseDate();
                    
                    /**
                     * Gets (as xml) the "CapitalIncreaseDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetCapitalIncreaseDate();
                    
                    /**
                     * Sets the "CapitalIncreaseDate" element
                     */
                    void setCapitalIncreaseDate(java.lang.String capitalIncreaseDate);
                    
                    /**
                     * Sets (as xml) the "CapitalIncreaseDate" element
                     */
                    void xsetCapitalIncreaseDate(tr.com.mkk.ksp.common.message.v0005.DateType capitalIncreaseDate);
                    
                    /**
                     * Gets the "TransactionDate" element
                     */
                    java.lang.String getTransactionDate();
                    
                    /**
                     * Gets (as xml) the "TransactionDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetTransactionDate();
                    
                    /**
                     * Sets the "TransactionDate" element
                     */
                    void setTransactionDate(java.lang.String transactionDate);
                    
                    /**
                     * Sets (as xml) the "TransactionDate" element
                     */
                    void xsetTransactionDate(tr.com.mkk.ksp.common.message.v0005.DateType transactionDate);
                    
                    /**
                     * Gets the "Offset" element
                     */
                    java.lang.String getOffset();
                    
                    /**
                     * Gets (as xml) the "Offset" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetOffset();
                    
                    /**
                     * Sets the "Offset" element
                     */
                    void setOffset(java.lang.String offset);
                    
                    /**
                     * Sets (as xml) the "Offset" element
                     */
                    void xsetOffset(tr.com.mkk.ksp.common.message.v0005.YesNo offset);
                    
                    /**
                     * Gets the "RightUsingCode" element
                     */
                    java.lang.String getRightUsingCode();
                    
                    /**
                     * Gets (as xml) the "RightUsingCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetRightUsingCode();
                    
                    /**
                     * Sets the "RightUsingCode" element
                     */
                    void setRightUsingCode(java.lang.String rightUsingCode);
                    
                    /**
                     * Sets (as xml) the "RightUsingCode" element
                     */
                    void xsetRightUsingCode(tr.com.mkk.ksp.common.message.v0005.DescriptionType rightUsingCode);
                    
                    /**
                     * Gets the "RightUsingRefNo" element
                     */
                    java.math.BigDecimal getRightUsingRefNo();
                    
                    /**
                     * Gets (as xml) the "RightUsingRefNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRightUsingRefNo();
                    
                    /**
                     * Sets the "RightUsingRefNo" element
                     */
                    void setRightUsingRefNo(java.math.BigDecimal rightUsingRefNo);
                    
                    /**
                     * Sets (as xml) the "RightUsingRefNo" element
                     */
                    void xsetRightUsingRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber rightUsingRefNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.RightUsingInformation) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML AllotmentRight(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface AllotmentRight extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AllotmentRight.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("allotmentrightfe44elemtype");
                    
                    /**
                     * Gets the "AllotmentRightIncreaseAmount" element
                     */
                    java.math.BigDecimal getAllotmentRightIncreaseAmount();
                    
                    /**
                     * Gets (as xml) the "AllotmentRightIncreaseAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetAllotmentRightIncreaseAmount();
                    
                    /**
                     * Sets the "AllotmentRightIncreaseAmount" element
                     */
                    void setAllotmentRightIncreaseAmount(java.math.BigDecimal allotmentRightIncreaseAmount);
                    
                    /**
                     * Sets (as xml) the "AllotmentRightIncreaseAmount" element
                     */
                    void xsetAllotmentRightIncreaseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType allotmentRightIncreaseAmount);
                    
                    /**
                     * Gets the "SubscriptionRightLatestUseDate" element
                     */
                    java.lang.String getSubscriptionRightLatestUseDate();
                    
                    /**
                     * Gets (as xml) the "SubscriptionRightLatestUseDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetSubscriptionRightLatestUseDate();
                    
                    /**
                     * Sets the "SubscriptionRightLatestUseDate" element
                     */
                    void setSubscriptionRightLatestUseDate(java.lang.String subscriptionRightLatestUseDate);
                    
                    /**
                     * Sets (as xml) the "SubscriptionRightLatestUseDate" element
                     */
                    void xsetSubscriptionRightLatestUseDate(tr.com.mkk.ksp.common.message.v0005.DateType subscriptionRightLatestUseDate);
                    
                    /**
                     * Gets the "AllotmentRightLastTime" element
                     */
                    java.lang.String getAllotmentRightLastTime();
                    
                    /**
                     * Gets (as xml) the "AllotmentRightLastTime" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetAllotmentRightLastTime();
                    
                    /**
                     * Sets the "AllotmentRightLastTime" element
                     */
                    void setAllotmentRightLastTime(java.lang.String allotmentRightLastTime);
                    
                    /**
                     * Sets (as xml) the "AllotmentRightLastTime" element
                     */
                    void xsetAllotmentRightLastTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType allotmentRightLastTime);
                    
                    /**
                     * Gets the "Isin" element
                     */
                    java.lang.String getIsin();
                    
                    /**
                     * Gets (as xml) the "Isin" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ISIN xgetIsin();
                    
                    /**
                     * Sets the "Isin" element
                     */
                    void setIsin(java.lang.String isin);
                    
                    /**
                     * Sets (as xml) the "Isin" element
                     */
                    void xsetIsin(tr.com.mkk.ksp.common.message.v0005.ISIN isin);
                    
                    /**
                     * Gets the "AllotmentRightCouponNo" element
                     */
                    java.lang.String getAllotmentRightCouponNo();
                    
                    /**
                     * Gets (as xml) the "AllotmentRightCouponNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetAllotmentRightCouponNo();
                    
                    /**
                     * True if has "AllotmentRightCouponNo" element
                     */
                    boolean isSetAllotmentRightCouponNo();
                    
                    /**
                     * Sets the "AllotmentRightCouponNo" element
                     */
                    void setAllotmentRightCouponNo(java.lang.String allotmentRightCouponNo);
                    
                    /**
                     * Sets (as xml) the "AllotmentRightCouponNo" element
                     */
                    void xsetAllotmentRightCouponNo(tr.com.mkk.ksp.common.message.v0005.DescriptionType allotmentRightCouponNo);
                    
                    /**
                     * Unsets the "AllotmentRightCouponNo" element
                     */
                    void unsetAllotmentRightCouponNo();
                    
                    /**
                     * Gets the "PreEmptiveRight" element
                     */
                    java.lang.String getPreEmptiveRight();
                    
                    /**
                     * Gets (as xml) the "PreEmptiveRight" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ISIN xgetPreEmptiveRight();
                    
                    /**
                     * Sets the "PreEmptiveRight" element
                     */
                    void setPreEmptiveRight(java.lang.String preEmptiveRight);
                    
                    /**
                     * Sets (as xml) the "PreEmptiveRight" element
                     */
                    void xsetPreEmptiveRight(tr.com.mkk.ksp.common.message.v0005.ISIN preEmptiveRight);
                    
                    /**
                     * Gets the "RightUsingRatio" element
                     */
                    java.math.BigDecimal getRightUsingRatio();
                    
                    /**
                     * Gets (as xml) the "RightUsingRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio xgetRightUsingRatio();
                    
                    /**
                     * Sets the "RightUsingRatio" element
                     */
                    void setRightUsingRatio(java.math.BigDecimal rightUsingRatio);
                    
                    /**
                     * Sets (as xml) the "RightUsingRatio" element
                     */
                    void xsetRightUsingRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio rightUsingRatio);
                    
                    /**
                     * Gets the "AllotmentRightPrice" element
                     */
                    java.math.BigDecimal getAllotmentRightPrice();
                    
                    /**
                     * Gets (as xml) the "AllotmentRightPrice" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAllotmentRightPrice();
                    
                    /**
                     * Sets the "AllotmentRightPrice" element
                     */
                    void setAllotmentRightPrice(java.math.BigDecimal allotmentRightPrice);
                    
                    /**
                     * Sets (as xml) the "AllotmentRightPrice" element
                     */
                    void xsetAllotmentRightPrice(tr.com.mkk.ksp.common.message.v0005.TLAmountType allotmentRightPrice);
                    
                    /**
                     * Gets the "BankEFTCode" element
                     */
                    java.math.BigDecimal getBankEFTCode();
                    
                    /**
                     * Gets (as xml) the "BankEFTCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetBankEFTCode();
                    
                    /**
                     * Sets the "BankEFTCode" element
                     */
                    void setBankEFTCode(java.math.BigDecimal bankEFTCode);
                    
                    /**
                     * Sets (as xml) the "BankEFTCode" element
                     */
                    void xsetBankEFTCode(tr.com.mkk.ksp.common.message.v0005.CRINumber bankEFTCode);
                    
                    /**
                     * Gets the "BankBranchCode" element
                     */
                    java.math.BigDecimal getBankBranchCode();
                    
                    /**
                     * Gets (as xml) the "BankBranchCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetBankBranchCode();
                    
                    /**
                     * Sets the "BankBranchCode" element
                     */
                    void setBankBranchCode(java.math.BigDecimal bankBranchCode);
                    
                    /**
                     * Sets (as xml) the "BankBranchCode" element
                     */
                    void xsetBankBranchCode(tr.com.mkk.ksp.common.message.v0005.CRINumber bankBranchCode);
                    
                    /**
                     * Gets the "BankAccountNo" element
                     */
                    java.lang.String getBankAccountNo();
                    
                    /**
                     * Gets (as xml) the "BankAccountNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetBankAccountNo();
                    
                    /**
                     * Sets the "BankAccountNo" element
                     */
                    void setBankAccountNo(java.lang.String bankAccountNo);
                    
                    /**
                     * Sets (as xml) the "BankAccountNo" element
                     */
                    void xsetBankAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber bankAccountNo);
                    
                    /**
                     * An XML RightUsingRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$AllotmentRight$RightUsingRatio.
                     */
                    public interface RightUsingRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsingRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightusingratio2b33elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.AllotmentRight) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML BonusIssue(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface BonusIssue extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BonusIssue.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("bonusissue0fe2elemtype");
                    
                    /**
                     * Gets the "BonusIssueCouponNo" element
                     */
                    java.lang.String getBonusIssueCouponNo();
                    
                    /**
                     * Gets (as xml) the "BonusIssueCouponNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetBonusIssueCouponNo();
                    
                    /**
                     * True if has "BonusIssueCouponNo" element
                     */
                    boolean isSetBonusIssueCouponNo();
                    
                    /**
                     * Sets the "BonusIssueCouponNo" element
                     */
                    void setBonusIssueCouponNo(java.lang.String bonusIssueCouponNo);
                    
                    /**
                     * Sets (as xml) the "BonusIssueCouponNo" element
                     */
                    void xsetBonusIssueCouponNo(tr.com.mkk.ksp.common.message.v0005.DescriptionType bonusIssueCouponNo);
                    
                    /**
                     * Unsets the "BonusIssueCouponNo" element
                     */
                    void unsetBonusIssueCouponNo();
                    
                    /**
                     * Gets the "BonusIssueAmount" element
                     */
                    java.math.BigDecimal getBonusIssueAmount();
                    
                    /**
                     * Gets (as xml) the "BonusIssueAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetBonusIssueAmount();
                    
                    /**
                     * Sets the "BonusIssueAmount" element
                     */
                    void setBonusIssueAmount(java.math.BigDecimal bonusIssueAmount);
                    
                    /**
                     * Sets (as xml) the "BonusIssueAmount" element
                     */
                    void xsetBonusIssueAmount(tr.com.mkk.ksp.common.message.v0005.AmountType bonusIssueAmount);
                    
                    /**
                     * Gets the "BonusIssueISIN" element
                     */
                    java.lang.String getBonusIssueISIN();
                    
                    /**
                     * Gets (as xml) the "BonusIssueISIN" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ISIN xgetBonusIssueISIN();
                    
                    /**
                     * Sets the "BonusIssueISIN" element
                     */
                    void setBonusIssueISIN(java.lang.String bonusIssueISIN);
                    
                    /**
                     * Sets (as xml) the "BonusIssueISIN" element
                     */
                    void xsetBonusIssueISIN(tr.com.mkk.ksp.common.message.v0005.ISIN bonusIssueISIN);
                    
                    /**
                     * Gets the "RightUsingRatio" element
                     */
                    java.math.BigDecimal getRightUsingRatio();
                    
                    /**
                     * Gets (as xml) the "RightUsingRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio xgetRightUsingRatio();
                    
                    /**
                     * Sets the "RightUsingRatio" element
                     */
                    void setRightUsingRatio(java.math.BigDecimal rightUsingRatio);
                    
                    /**
                     * Sets (as xml) the "RightUsingRatio" element
                     */
                    void xsetRightUsingRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio rightUsingRatio);
                    
                    /**
                     * Gets the "FromDividendRatio" element
                     */
                    java.math.BigDecimal getFromDividendRatio();
                    
                    /**
                     * Gets (as xml) the "FromDividendRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio xgetFromDividendRatio();
                    
                    /**
                     * Sets the "FromDividendRatio" element
                     */
                    void setFromDividendRatio(java.math.BigDecimal fromDividendRatio);
                    
                    /**
                     * Sets (as xml) the "FromDividendRatio" element
                     */
                    void xsetFromDividendRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio fromDividendRatio);
                    
                    /**
                     * Gets the "FromOtherRatio" element
                     */
                    java.math.BigDecimal getFromOtherRatio();
                    
                    /**
                     * Gets (as xml) the "FromOtherRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio xgetFromOtherRatio();
                    
                    /**
                     * Sets the "FromOtherRatio" element
                     */
                    void setFromOtherRatio(java.math.BigDecimal fromOtherRatio);
                    
                    /**
                     * Sets (as xml) the "FromOtherRatio" element
                     */
                    void xsetFromOtherRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio fromOtherRatio);
                    
                    /**
                     * An XML RightUsingRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$BonusIssue$RightUsingRatio.
                     */
                    public interface RightUsingRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsingRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightusingratio0c51elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML FromDividendRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$BonusIssue$FromDividendRatio.
                     */
                    public interface FromDividendRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FromDividendRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("fromdividendratiob200elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML FromOtherRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$BonusIssue$FromOtherRatio.
                     */
                    public interface FromOtherRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FromOtherRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("fromotherratio0dc3elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue.FromOtherRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.BonusIssue) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML CapitalDecrease(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CapitalDecrease extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CapitalDecrease.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("capitaldecrease9aa6elemtype");
                    
                    /**
                     * Gets the "CapitalDecreaseAmount" element
                     */
                    java.math.BigDecimal getCapitalDecreaseAmount();
                    
                    /**
                     * Gets (as xml) the "CapitalDecreaseAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetCapitalDecreaseAmount();
                    
                    /**
                     * Sets the "CapitalDecreaseAmount" element
                     */
                    void setCapitalDecreaseAmount(java.math.BigDecimal capitalDecreaseAmount);
                    
                    /**
                     * Sets (as xml) the "CapitalDecreaseAmount" element
                     */
                    void xsetCapitalDecreaseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType capitalDecreaseAmount);
                    
                    /**
                     * Gets the "RightUsingRatio" element
                     */
                    java.math.BigDecimal getRightUsingRatio();
                    
                    /**
                     * Gets (as xml) the "RightUsingRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio xgetRightUsingRatio();
                    
                    /**
                     * Sets the "RightUsingRatio" element
                     */
                    void setRightUsingRatio(java.math.BigDecimal rightUsingRatio);
                    
                    /**
                     * Sets (as xml) the "RightUsingRatio" element
                     */
                    void xsetRightUsingRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio rightUsingRatio);
                    
                    /**
                     * An XML RightUsingRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$CapitalDecrease$RightUsingRatio.
                     */
                    public interface RightUsingRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RightUsingRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rightusingratio0b97elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease.RightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.CapitalDecrease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Dividend(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface Dividend extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Dividend.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dividenda6cdelemtype");
                    
                    /**
                     * Gets the "NetDividendRatio" element
                     */
                    java.math.BigDecimal getNetDividendRatio();
                    
                    /**
                     * Gets (as xml) the "NetDividendRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio xgetNetDividendRatio();
                    
                    /**
                     * Sets the "NetDividendRatio" element
                     */
                    void setNetDividendRatio(java.math.BigDecimal netDividendRatio);
                    
                    /**
                     * Sets (as xml) the "NetDividendRatio" element
                     */
                    void xsetNetDividendRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio netDividendRatio);
                    
                    /**
                     * Gets the "GrossDividendRatio" element
                     */
                    java.math.BigDecimal getGrossDividendRatio();
                    
                    /**
                     * Gets (as xml) the "GrossDividendRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio xgetGrossDividendRatio();
                    
                    /**
                     * Sets the "GrossDividendRatio" element
                     */
                    void setGrossDividendRatio(java.math.BigDecimal grossDividendRatio);
                    
                    /**
                     * Sets (as xml) the "GrossDividendRatio" element
                     */
                    void xsetGrossDividendRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio grossDividendRatio);
                    
                    /**
                     * Gets the "DividendCouponNo" element
                     */
                    java.lang.String getDividendCouponNo();
                    
                    /**
                     * Gets (as xml) the "DividendCouponNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetDividendCouponNo();
                    
                    /**
                     * True if has "DividendCouponNo" element
                     */
                    boolean isSetDividendCouponNo();
                    
                    /**
                     * Sets the "DividendCouponNo" element
                     */
                    void setDividendCouponNo(java.lang.String dividendCouponNo);
                    
                    /**
                     * Sets (as xml) the "DividendCouponNo" element
                     */
                    void xsetDividendCouponNo(tr.com.mkk.ksp.common.message.v0005.DescriptionType dividendCouponNo);
                    
                    /**
                     * Unsets the "DividendCouponNo" element
                     */
                    void unsetDividendCouponNo();
                    
                    /**
                     * An XML NetDividendRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$Dividend$NetDividendRatio.
                     */
                    public interface NetDividendRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NetDividendRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("netdividendratio9c08elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.NetDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML GrossDividendRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$Dividend$GrossDividendRatio.
                     */
                    public interface GrossDividendRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GrossDividendRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("grossdividendratio5c01elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend.GrossDividendRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.Dividend) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML SqueezeOut(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface SqueezeOut extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SqueezeOut.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("squeezeoutc6d0elemtype");
                    
                    /**
                     * Gets the "SqueezeOutDecreaseAmount" element
                     */
                    java.math.BigDecimal getSqueezeOutDecreaseAmount();
                    
                    /**
                     * Gets (as xml) the "SqueezeOutDecreaseAmount" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetSqueezeOutDecreaseAmount();
                    
                    /**
                     * Sets the "SqueezeOutDecreaseAmount" element
                     */
                    void setSqueezeOutDecreaseAmount(java.math.BigDecimal squeezeOutDecreaseAmount);
                    
                    /**
                     * Sets (as xml) the "SqueezeOutDecreaseAmount" element
                     */
                    void xsetSqueezeOutDecreaseAmount(tr.com.mkk.ksp.common.message.v0005.AmountType squeezeOutDecreaseAmount);
                    
                    /**
                     * Gets the "SqueezeOutDecreaseRatio" element
                     */
                    java.math.BigDecimal getSqueezeOutDecreaseRatio();
                    
                    /**
                     * Gets (as xml) the "SqueezeOutDecreaseRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio xgetSqueezeOutDecreaseRatio();
                    
                    /**
                     * Sets the "SqueezeOutDecreaseRatio" element
                     */
                    void setSqueezeOutDecreaseRatio(java.math.BigDecimal squeezeOutDecreaseRatio);
                    
                    /**
                     * Sets (as xml) the "SqueezeOutDecreaseRatio" element
                     */
                    void xsetSqueezeOutDecreaseRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio squeezeOutDecreaseRatio);
                    
                    /**
                     * Gets the "SqueezeOutRightUsingRatio" element
                     */
                    java.math.BigDecimal getSqueezeOutRightUsingRatio();
                    
                    /**
                     * Gets (as xml) the "SqueezeOutRightUsingRatio" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio xgetSqueezeOutRightUsingRatio();
                    
                    /**
                     * Sets the "SqueezeOutRightUsingRatio" element
                     */
                    void setSqueezeOutRightUsingRatio(java.math.BigDecimal squeezeOutRightUsingRatio);
                    
                    /**
                     * Sets (as xml) the "SqueezeOutRightUsingRatio" element
                     */
                    void xsetSqueezeOutRightUsingRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio squeezeOutRightUsingRatio);
                    
                    /**
                     * An XML SqueezeOutDecreaseRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$SqueezeOut$SqueezeOutDecreaseRatio.
                     */
                    public interface SqueezeOutDecreaseRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SqueezeOutDecreaseRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("squeezeoutdecreaseratiodfbdelemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutDecreaseRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML SqueezeOutRightUsingRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RightUsing$SqueezeOut$SqueezeOutRightUsingRatio.
                     */
                    public interface SqueezeOutRightUsingRatio extends tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SqueezeOutRightUsingRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("squeezeoutrightusingratio05d3elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut.SqueezeOutRightUsingRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing.SqueezeOut) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RightUsing) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ReTransferRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface ReTransferRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReTransferRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("retransferrequestf7d1elemtype");
                
                /**
                 * Gets the "MessageId" element
                 */
                java.math.BigInteger getMessageId();
                
                /**
                 * Gets (as xml) the "MessageId" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetMessageId();
                
                /**
                 * Sets the "MessageId" element
                 */
                void setMessageId(java.math.BigInteger messageId);
                
                /**
                 * Sets (as xml) the "MessageId" element
                 */
                void xsetMessageId(tr.com.mkk.ksp.common.message.v0005.MessageId messageId);
                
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
                 * Gets the "SecSendInvsRef" element
                 */
                java.lang.String getSecSendInvsRef();
                
                /**
                 * Gets (as xml) the "SecSendInvsRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSecSendInvsRef();
                
                /**
                 * Sets the "SecSendInvsRef" element
                 */
                void setSecSendInvsRef(java.lang.String secSendInvsRef);
                
                /**
                 * Sets (as xml) the "SecSendInvsRef" element
                 */
                void xsetSecSendInvsRef(tr.com.mkk.ksp.common.message.v0005.MessageReference secSendInvsRef);
                
                /**
                 * Gets the "SecSendInstDesc" element
                 */
                java.lang.String getSecSendInstDesc();
                
                /**
                 * Gets (as xml) the "SecSendInstDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetSecSendInstDesc();
                
                /**
                 * Sets the "SecSendInstDesc" element
                 */
                void setSecSendInstDesc(java.lang.String secSendInstDesc);
                
                /**
                 * Sets (as xml) the "SecSendInstDesc" element
                 */
                void xsetSecSendInstDesc(tr.com.mkk.ksp.common.message.v0005.DescriptionType secSendInstDesc);
                
                /**
                 * Gets the "SecSendInvsDesc" element
                 */
                java.lang.String getSecSendInvsDesc();
                
                /**
                 * Gets (as xml) the "SecSendInvsDesc" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetSecSendInvsDesc();
                
                /**
                 * Sets the "SecSendInvsDesc" element
                 */
                void setSecSendInvsDesc(java.lang.String secSendInvsDesc);
                
                /**
                 * Sets (as xml) the "SecSendInvsDesc" element
                 */
                void xsetSecSendInvsDesc(tr.com.mkk.ksp.common.message.v0005.DescriptionType secSendInvsDesc);
                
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
                 * Gets the "SecRcvInstRef" element
                 */
                java.lang.String getSecRcvInstRef();
                
                /**
                 * Gets (as xml) the "SecRcvInstRef" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetSecRcvInstRef();
                
                /**
                 * Sets the "SecRcvInstRef" element
                 */
                void setSecRcvInstRef(java.lang.String secRcvInstRef);
                
                /**
                 * Sets (as xml) the "SecRcvInstRef" element
                 */
                void xsetSecRcvInstRef(tr.com.mkk.ksp.common.message.v0005.DescriptionType secRcvInstRef);
                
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
                 * Gets the "RcvInvsName" element
                 */
                java.lang.String getRcvInvsName();
                
                /**
                 * Gets (as xml) the "RcvInvsName" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                
                /**
                 * Sets the "RcvInvsName" element
                 */
                void setRcvInvsName(java.lang.String rcvInvsName);
                
                /**
                 * Sets (as xml) the "RcvInvsName" element
                 */
                void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                
                /**
                 * Gets the "RcvInvsSurname" element
                 */
                java.lang.String getRcvInvsSurname();
                
                /**
                 * Gets (as xml) the "RcvInvsSurname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                
                /**
                 * Sets the "RcvInvsSurname" element
                 */
                void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                
                /**
                 * Sets (as xml) the "RcvInvsSurname" element
                 */
                void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                
                /**
                 * Gets the "RcvInvsTitle" element
                 */
                java.lang.String getRcvInvsTitle();
                
                /**
                 * Gets (as xml) the "RcvInvsTitle" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetRcvInvsTitle();
                
                /**
                 * Sets the "RcvInvsTitle" element
                 */
                void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                
                /**
                 * Sets (as xml) the "RcvInvsTitle" element
                 */
                void xsetRcvInvsTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle rcvInvsTitle);
                
                /**
                 * Gets the "RcvInvsRegNo" element
                 */
                java.lang.String getRcvInvsRegNo();
                
                /**
                 * Gets (as xml) the "RcvInvsRegNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRcvInvsRegNo();
                
                /**
                 * Sets the "RcvInvsRegNo" element
                 */
                void setRcvInvsRegNo(java.lang.String rcvInvsRegNo);
                
                /**
                 * Sets (as xml) the "RcvInvsRegNo" element
                 */
                void xsetRcvInvsRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber rcvInvsRegNo);
                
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
                 * Gets the "ReasonCode" element
                 */
                java.lang.String getReasonCode();
                
                /**
                 * Gets (as xml) the "ReasonCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.GEDAVTransferType xgetReasonCode();
                
                /**
                 * Sets the "ReasonCode" element
                 */
                void setReasonCode(java.lang.String reasonCode);
                
                /**
                 * Sets (as xml) the "ReasonCode" element
                 */
                void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.GEDAVTransferType reasonCode);
                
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
                 * Gets the "DueDate" element
                 */
                java.lang.String getDueDate();
                
                /**
                 * Gets (as xml) the "DueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetDueDate();
                
                /**
                 * True if has "DueDate" element
                 */
                boolean isSetDueDate();
                
                /**
                 * Sets the "DueDate" element
                 */
                void setDueDate(java.lang.String dueDate);
                
                /**
                 * Sets (as xml) the "DueDate" element
                 */
                void xsetDueDate(tr.com.mkk.ksp.common.message.v0005.DateType dueDate);
                
                /**
                 * Unsets the "DueDate" element
                 */
                void unsetDueDate();
                
                /**
                 * Gets the "EarliestExecutionTime" element
                 */
                java.lang.String getEarliestExecutionTime();
                
                /**
                 * Gets (as xml) the "EarliestExecutionTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetEarliestExecutionTime();
                
                /**
                 * Sets the "EarliestExecutionTime" element
                 */
                void setEarliestExecutionTime(java.lang.String earliestExecutionTime);
                
                /**
                 * Sets (as xml) the "EarliestExecutionTime" element
                 */
                void xsetEarliestExecutionTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType earliestExecutionTime);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ReTransferRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML DueDateRequest(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface DueDateRequest extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DueDateRequest.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("duedaterequestde3delemtype");
                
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
                 * Gets array of all "DueDateOrder" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder[] getDueDateOrderArray();
                
                /**
                 * Gets ith "DueDateOrder" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder getDueDateOrderArray(int i);
                
                /**
                 * Returns number of "DueDateOrder" element
                 */
                int sizeOfDueDateOrderArray();
                
                /**
                 * Sets array of all "DueDateOrder" element
                 */
                void setDueDateOrderArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder[] dueDateOrderArray);
                
                /**
                 * Sets ith "DueDateOrder" element
                 */
                void setDueDateOrderArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder dueDateOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "DueDateOrder" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder insertNewDueDateOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "DueDateOrder" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder addNewDueDateOrder();
                
                /**
                 * Removes the ith "DueDateOrder" element
                 */
                void removeDueDateOrder(int i);
                
                /**
                 * An XML DueDateOrder(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DueDateOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DueDateOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("duedateorder37d5elemtype");
                    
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
                     * Gets the "NewDueDate" element
                     */
                    java.lang.String getNewDueDate();
                    
                    /**
                     * Gets (as xml) the "NewDueDate" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DateType xgetNewDueDate();
                    
                    /**
                     * True if has "NewDueDate" element
                     */
                    boolean isSetNewDueDate();
                    
                    /**
                     * Sets the "NewDueDate" element
                     */
                    void setNewDueDate(java.lang.String newDueDate);
                    
                    /**
                     * Sets (as xml) the "NewDueDate" element
                     */
                    void xsetNewDueDate(tr.com.mkk.ksp.common.message.v0005.DateType newDueDate);
                    
                    /**
                     * Unsets the "NewDueDate" element
                     */
                    void unsetNewDueDate();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest.DueDateOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.DueDateRequest) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML StandartSystemError(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface StandartSystemError extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StandartSystemError.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("standartsystemerrord72celemtype");
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.MessageReference senderReference);
                
                /**
                 * Gets array of all "StandartSystemErrorBody" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody[] getStandartSystemErrorBodyArray();
                
                /**
                 * Gets ith "StandartSystemErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody getStandartSystemErrorBodyArray(int i);
                
                /**
                 * Returns number of "StandartSystemErrorBody" element
                 */
                int sizeOfStandartSystemErrorBodyArray();
                
                /**
                 * Sets array of all "StandartSystemErrorBody" element
                 */
                void setStandartSystemErrorBodyArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody[] standartSystemErrorBodyArray);
                
                /**
                 * Sets ith "StandartSystemErrorBody" element
                 */
                void setStandartSystemErrorBodyArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody standartSystemErrorBody);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "StandartSystemErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody insertNewStandartSystemErrorBody(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "StandartSystemErrorBody" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody addNewStandartSystemErrorBody();
                
                /**
                 * Removes the ith "StandartSystemErrorBody" element
                 */
                void removeStandartSystemErrorBody(int i);
                
                /**
                 * An XML StandartSystemErrorBody(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface StandartSystemErrorBody extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StandartSystemErrorBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("standartsystemerrorbody2646elemtype");
                    
                    /**
                     * Gets the "ErrorCode" element
                     */
                    java.lang.String getErrorCode();
                    
                    /**
                     * Gets (as xml) the "ErrorCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                    
                    /**
                     * Sets the "ErrorCode" element
                     */
                    void setErrorCode(java.lang.String errorCode);
                    
                    /**
                     * Sets (as xml) the "ErrorCode" element
                     */
                    void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                    
                    /**
                     * Gets the "ErrorDesc" element
                     */
                    java.lang.String getErrorDesc();
                    
                    /**
                     * Gets (as xml) the "ErrorDesc" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.DescriptionType xgetErrorDesc();
                    
                    /**
                     * Sets the "ErrorDesc" element
                     */
                    void setErrorDesc(java.lang.String errorDesc);
                    
                    /**
                     * Sets (as xml) the "ErrorDesc" element
                     */
                    void xsetErrorDesc(tr.com.mkk.ksp.common.message.v0005.DescriptionType errorDesc);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError.StandartSystemErrorBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StandartSystemError) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ProcessResultNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface ProcessResultNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessResultNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processresultnotificationce57elemtype");
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageReference xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.common.message.v0005.MessageReference senderReference);
                
                /**
                 * Gets the "MessageNo" element
                 */
                java.math.BigInteger getMessageNo();
                
                /**
                 * Gets (as xml) the "MessageNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MessageId xgetMessageNo();
                
                /**
                 * Sets the "MessageNo" element
                 */
                void setMessageNo(java.math.BigInteger messageNo);
                
                /**
                 * Sets (as xml) the "MessageNo" element
                 */
                void xsetMessageNo(tr.com.mkk.ksp.common.message.v0005.MessageId messageNo);
                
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
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.ProcessResultNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML BalanceResult(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface BalanceResult extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BalanceResult.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("balanceresultd279elemtype");
                
                /**
                 * Gets the "SenderReference" element
                 */
                java.lang.String getSenderReference();
                
                /**
                 * Gets (as xml) the "SenderReference" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference xgetSenderReference();
                
                /**
                 * Sets the "SenderReference" element
                 */
                void setSenderReference(java.lang.String senderReference);
                
                /**
                 * Sets (as xml) the "SenderReference" element
                 */
                void xsetSenderReference(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference senderReference);
                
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
                 * Gets the "BalanceDate" element
                 */
                java.lang.String getBalanceDate();
                
                /**
                 * Gets (as xml) the "BalanceDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetBalanceDate();
                
                /**
                 * Sets the "BalanceDate" element
                 */
                void setBalanceDate(java.lang.String balanceDate);
                
                /**
                 * Sets (as xml) the "BalanceDate" element
                 */
                void xsetBalanceDate(tr.com.mkk.ksp.common.message.v0005.DateType balanceDate);
                
                /**
                 * Gets the "BalanceTime" element
                 */
                java.lang.String getBalanceTime();
                
                /**
                 * Gets (as xml) the "BalanceTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetBalanceTime();
                
                /**
                 * Sets the "BalanceTime" element
                 */
                void setBalanceTime(java.lang.String balanceTime);
                
                /**
                 * Sets (as xml) the "BalanceTime" element
                 */
                void xsetBalanceTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType balanceTime);
                
                /**
                 * Gets the "AccountNo" element
                 */
                java.lang.String getAccountNo();
                
                /**
                 * Gets (as xml) the "AccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                
                /**
                 * Sets the "AccountNo" element
                 */
                void setAccountNo(java.lang.String accountNo);
                
                /**
                 * Sets (as xml) the "AccountNo" element
                 */
                void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                
                /**
                 * Gets array of all "BalanceResultDetails" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails[] getBalanceResultDetailsArray();
                
                /**
                 * Gets ith "BalanceResultDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails getBalanceResultDetailsArray(int i);
                
                /**
                 * Returns number of "BalanceResultDetails" element
                 */
                int sizeOfBalanceResultDetailsArray();
                
                /**
                 * Sets array of all "BalanceResultDetails" element
                 */
                void setBalanceResultDetailsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails[] balanceResultDetailsArray);
                
                /**
                 * Sets ith "BalanceResultDetails" element
                 */
                void setBalanceResultDetailsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails balanceResultDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "BalanceResultDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails insertNewBalanceResultDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "BalanceResultDetails" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails addNewBalanceResultDetails();
                
                /**
                 * Removes the ith "BalanceResultDetails" element
                 */
                void removeBalanceResultDetails(int i);
                
                /**
                 * An XML SenderReference(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$BalanceResult$SenderReference.
                 */
                public interface SenderReference extends tr.com.mkk.ksp.common.message.v0005.MessageReference
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SenderReference.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("senderreferencee3dbelemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.SenderReference) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML BalanceResultDetails(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface BalanceResultDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BalanceResultDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("balanceresultdetailsf05eelemtype");
                    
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
                     * Gets the "SubAccountCode" element
                     */
                    java.lang.String getSubAccountCode();
                    
                    /**
                     * Gets (as xml) the "SubAccountCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetSubAccountCode();
                    
                    /**
                     * Sets the "SubAccountCode" element
                     */
                    void setSubAccountCode(java.lang.String subAccountCode);
                    
                    /**
                     * Sets (as xml) the "SubAccountCode" element
                     */
                    void xsetSubAccountCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode subAccountCode);
                    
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
                     * Gets the "Balance" element
                     */
                    java.math.BigDecimal getBalance();
                    
                    /**
                     * Gets (as xml) the "Balance" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetBalance();
                    
                    /**
                     * Sets the "Balance" element
                     */
                    void setBalance(java.math.BigDecimal balance);
                    
                    /**
                     * Sets (as xml) the "Balance" element
                     */
                    void xsetBalance(tr.com.mkk.ksp.common.message.v0005.AmountType balance);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult.BalanceResultDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.BalanceResult) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML StateChange(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface StateChange extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StateChange.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("statechange6c01elemtype");
                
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
                 * Gets the "AccountNo" element
                 */
                java.lang.String getAccountNo();
                
                /**
                 * Gets (as xml) the "AccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccountNo();
                
                /**
                 * Sets the "AccountNo" element
                 */
                void setAccountNo(java.lang.String accountNo);
                
                /**
                 * Sets (as xml) the "AccountNo" element
                 */
                void xsetAccountNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accountNo);
                
                /**
                 * Gets the "Name" element
                 */
                java.lang.String getName();
                
                /**
                 * Gets (as xml) the "Name" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorName xgetName();
                
                /**
                 * True if has "Name" element
                 */
                boolean isSetName();
                
                /**
                 * Sets the "Name" element
                 */
                void setName(java.lang.String name);
                
                /**
                 * Sets (as xml) the "Name" element
                 */
                void xsetName(tr.com.mkk.ksp.common.message.v0005.InvestorName name);
                
                /**
                 * Unsets the "Name" element
                 */
                void unsetName();
                
                /**
                 * Gets the "Surname" element
                 */
                java.lang.String getSurname();
                
                /**
                 * Gets (as xml) the "Surname" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorSurName xgetSurname();
                
                /**
                 * True if has "Surname" element
                 */
                boolean isSetSurname();
                
                /**
                 * Sets the "Surname" element
                 */
                void setSurname(java.lang.String surname);
                
                /**
                 * Sets (as xml) the "Surname" element
                 */
                void xsetSurname(tr.com.mkk.ksp.common.message.v0005.InvestorSurName surname);
                
                /**
                 * Unsets the "Surname" element
                 */
                void unsetSurname();
                
                /**
                 * Gets the "Title" element
                 */
                java.lang.String getTitle();
                
                /**
                 * Gets (as xml) the "Title" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorTitle xgetTitle();
                
                /**
                 * True if has "Title" element
                 */
                boolean isSetTitle();
                
                /**
                 * Sets the "Title" element
                 */
                void setTitle(java.lang.String title);
                
                /**
                 * Sets (as xml) the "Title" element
                 */
                void xsetTitle(tr.com.mkk.ksp.common.message.v0005.InvestorTitle title);
                
                /**
                 * Unsets the "Title" element
                 */
                void unsetTitle();
                
                /**
                 * Gets the "Mernis" element
                 */
                java.lang.String getMernis();
                
                /**
                 * Gets (as xml) the "Mernis" element
                 */
                tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetMernis();
                
                /**
                 * True if has "Mernis" element
                 */
                boolean isSetMernis();
                
                /**
                 * Sets the "Mernis" element
                 */
                void setMernis(java.lang.String mernis);
                
                /**
                 * Sets (as xml) the "Mernis" element
                 */
                void xsetMernis(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber mernis);
                
                /**
                 * Unsets the "Mernis" element
                 */
                void unsetMernis();
                
                /**
                 * Gets the "TaxNo" element
                 */
                java.lang.String getTaxNo();
                
                /**
                 * Gets (as xml) the "TaxNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetTaxNo();
                
                /**
                 * True if has "TaxNo" element
                 */
                boolean isSetTaxNo();
                
                /**
                 * Sets the "TaxNo" element
                 */
                void setTaxNo(java.lang.String taxNo);
                
                /**
                 * Sets (as xml) the "TaxNo" element
                 */
                void xsetTaxNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber taxNo);
                
                /**
                 * Unsets the "TaxNo" element
                 */
                void unsetTaxNo();
                
                /**
                 * Gets the "MernisLastState" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MernisState.Enum getMernisLastState();
                
                /**
                 * Gets (as xml) the "MernisLastState" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MernisState xgetMernisLastState();
                
                /**
                 * Sets the "MernisLastState" element
                 */
                void setMernisLastState(tr.com.mkk.ksp.common.message.v0005.MernisState.Enum mernisLastState);
                
                /**
                 * Sets (as xml) the "MernisLastState" element
                 */
                void xsetMernisLastState(tr.com.mkk.ksp.common.message.v0005.MernisState mernisLastState);
                
                /**
                 * Gets the "MaliyeLastState" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MaliyeState.Enum getMaliyeLastState();
                
                /**
                 * Gets (as xml) the "MaliyeLastState" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MaliyeState xgetMaliyeLastState();
                
                /**
                 * Sets the "MaliyeLastState" element
                 */
                void setMaliyeLastState(tr.com.mkk.ksp.common.message.v0005.MaliyeState.Enum maliyeLastState);
                
                /**
                 * Sets (as xml) the "MaliyeLastState" element
                 */
                void xsetMaliyeLastState(tr.com.mkk.ksp.common.message.v0005.MaliyeState maliyeLastState);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.StateChange) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RedemptionPaymentEntry(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface RedemptionPaymentEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RedemptionPaymentEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("redemptionpaymententryb427elemtype");
                
                /**
                 * Gets the "MKKPaymentRefNo" element
                 */
                java.math.BigDecimal getMKKPaymentRefNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentRefNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetMKKPaymentRefNo();
                
                /**
                 * Sets the "MKKPaymentRefNo" element
                 */
                void setMKKPaymentRefNo(java.math.BigDecimal mkkPaymentRefNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentRefNo" element
                 */
                void xsetMKKPaymentRefNo(tr.com.mkk.ksp.common.message.v0005.CRINumber mkkPaymentRefNo);
                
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
                 * Gets the "PaymentAccountBranchCode" element
                 */
                java.lang.String getPaymentAccountBranchCode();
                
                /**
                 * Gets (as xml) the "PaymentAccountBranchCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetPaymentAccountBranchCode();
                
                /**
                 * Sets the "PaymentAccountBranchCode" element
                 */
                void setPaymentAccountBranchCode(java.lang.String paymentAccountBranchCode);
                
                /**
                 * Sets (as xml) the "PaymentAccountBranchCode" element
                 */
                void xsetPaymentAccountBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode paymentAccountBranchCode);
                
                /**
                 * Gets the "MKKPaymentAccountNo" element
                 */
                java.lang.String getMKKPaymentAccountNo();
                
                /**
                 * Gets (as xml) the "MKKPaymentAccountNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetMKKPaymentAccountNo();
                
                /**
                 * Sets the "MKKPaymentAccountNo" element
                 */
                void setMKKPaymentAccountNo(java.lang.String mkkPaymentAccountNo);
                
                /**
                 * Sets (as xml) the "MKKPaymentAccountNo" element
                 */
                void xsetMKKPaymentAccountNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber mkkPaymentAccountNo);
                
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
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "Currency" element
                 */
                java.lang.String getCurrency();
                
                /**
                 * Gets (as xml) the "Currency" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CurrencyCode xgetCurrency();
                
                /**
                 * Sets the "Currency" element
                 */
                void setCurrency(java.lang.String currency);
                
                /**
                 * Sets (as xml) the "Currency" element
                 */
                void xsetCurrency(tr.com.mkk.ksp.common.message.v0005.CurrencyCode currency);
                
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
                 * Gets the "EFTinfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo getEFTinfo();
                
                /**
                 * True if has "EFTinfo" element
                 */
                boolean isSetEFTinfo();
                
                /**
                 * Sets the "EFTinfo" element
                 */
                void setEFTinfo(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo efTinfo);
                
                /**
                 * Appends and returns a new empty "EFTinfo" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo addNewEFTinfo();
                
                /**
                 * Unsets the "EFTinfo" element
                 */
                void unsetEFTinfo();
                
                /**
                 * An XML EFTinfo(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface EFTinfo extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EFTinfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("eftinfo9a1aelemtype");
                    
                    /**
                     * Gets the "InstEFTCode" element
                     */
                    java.lang.String getInstEFTCode();
                    
                    /**
                     * Gets (as xml) the "InstEFTCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTBankCode xgetInstEFTCode();
                    
                    /**
                     * Sets the "InstEFTCode" element
                     */
                    void setInstEFTCode(java.lang.String instEFTCode);
                    
                    /**
                     * Sets (as xml) the "InstEFTCode" element
                     */
                    void xsetInstEFTCode(tr.com.mkk.ksp.common.message.v0005.EFTBankCode instEFTCode);
                    
                    /**
                     * Gets the "InstEFTBranchCode" element
                     */
                    java.lang.String getInstEFTBranchCode();
                    
                    /**
                     * Gets (as xml) the "InstEFTBranchCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode xgetInstEFTBranchCode();
                    
                    /**
                     * Sets the "InstEFTBranchCode" element
                     */
                    void setInstEFTBranchCode(java.lang.String instEFTBranchCode);
                    
                    /**
                     * Sets (as xml) the "InstEFTBranchCode" element
                     */
                    void xsetInstEFTBranchCode(tr.com.mkk.ksp.common.message.v0005.EFTBankBranchCode instEFTBranchCode);
                    
                    /**
                     * Gets the "AccNo" element
                     */
                    java.lang.String getAccNo();
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber xgetAccNo();
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    void setAccNo(java.lang.String accNo);
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.EFTAccountNumber accNo);
                    
                    /**
                     * Gets the "EFTAlacakliAdSoyadUnvan" element
                     */
                    java.lang.String getEFTAlacakliAdSoyadUnvan();
                    
                    /**
                     * Gets (as xml) the "EFTAlacakliAdSoyadUnvan" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorNewTitle xgetEFTAlacakliAdSoyadUnvan();
                    
                    /**
                     * Sets the "EFTAlacakliAdSoyadUnvan" element
                     */
                    void setEFTAlacakliAdSoyadUnvan(java.lang.String eftAlacakliAdSoyadUnvan);
                    
                    /**
                     * Sets (as xml) the "EFTAlacakliAdSoyadUnvan" element
                     */
                    void xsetEFTAlacakliAdSoyadUnvan(tr.com.mkk.ksp.common.message.v0005.InvestorNewTitle eftAlacakliAdSoyadUnvan);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry.EFTinfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionPaymentEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MKKTestMessage(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface MKKTestMessage extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MKKTestMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mkktestmessage7ed8elemtype");
                
                /**
                 * Gets the "Message" element
                 */
                java.lang.String getMessage();
                
                /**
                 * Gets (as xml) the "Message" element
                 */
                org.apache.xmlbeans.XmlString xgetMessage();
                
                /**
                 * Sets the "Message" element
                 */
                void setMessage(java.lang.String message);
                
                /**
                 * Sets (as xml) the "Message" element
                 */
                void xsetMessage(org.apache.xmlbeans.XmlString message);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.MKKTestMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NewRedemptionISIN(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface NewRedemptionISIN extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NewRedemptionISIN.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("newredemptionisin92daelemtype");
                
                /**
                 * Gets the "IssuerMemberCode" element
                 */
                java.lang.String getIssuerMemberCode();
                
                /**
                 * Gets (as xml) the "IssuerMemberCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerMemberCode();
                
                /**
                 * Sets the "IssuerMemberCode" element
                 */
                void setIssuerMemberCode(java.lang.String issuerMemberCode);
                
                /**
                 * Sets (as xml) the "IssuerMemberCode" element
                 */
                void xsetIssuerMemberCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerMemberCode);
                
                /**
                 * Gets the "FromISIN" element
                 */
                java.lang.String getFromISIN();
                
                /**
                 * Gets (as xml) the "FromISIN" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetFromISIN();
                
                /**
                 * Sets the "FromISIN" element
                 */
                void setFromISIN(java.lang.String fromISIN);
                
                /**
                 * Sets (as xml) the "FromISIN" element
                 */
                void xsetFromISIN(tr.com.mkk.ksp.common.message.v0005.ISIN fromISIN);
                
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
                 * Gets the "RedemptionDate" element
                 */
                java.lang.String getRedemptionDate();
                
                /**
                 * Gets (as xml) the "RedemptionDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetRedemptionDate();
                
                /**
                 * Sets the "RedemptionDate" element
                 */
                void setRedemptionDate(java.lang.String redemptionDate);
                
                /**
                 * Sets (as xml) the "RedemptionDate" element
                 */
                void xsetRedemptionDate(tr.com.mkk.ksp.common.message.v0005.DateType redemptionDate);
                
                /**
                 * Gets the "ISIN1" element
                 */
                java.lang.String getISIN1();
                
                /**
                 * Gets (as xml) the "ISIN1" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN1();
                
                /**
                 * Sets the "ISIN1" element
                 */
                void setISIN1(java.lang.String isin1);
                
                /**
                 * Sets (as xml) the "ISIN1" element
                 */
                void xsetISIN1(tr.com.mkk.ksp.common.message.v0005.ISIN isin1);
                
                /**
                 * Gets the "MIC1" element
                 */
                java.lang.String getMIC1();
                
                /**
                 * Gets (as xml) the "MIC1" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC1();
                
                /**
                 * Sets the "MIC1" element
                 */
                void setMIC1(java.lang.String mic1);
                
                /**
                 * Sets (as xml) the "MIC1" element
                 */
                void xsetMIC1(tr.com.mkk.ksp.common.message.v0005.MICCode mic1);
                
                /**
                 * Gets the "Amount1" element
                 */
                java.math.BigDecimal getAmount1();
                
                /**
                 * Gets (as xml) the "Amount1" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount1();
                
                /**
                 * Sets the "Amount1" element
                 */
                void setAmount1(java.math.BigDecimal amount1);
                
                /**
                 * Sets (as xml) the "Amount1" element
                 */
                void xsetAmount1(tr.com.mkk.ksp.common.message.v0005.AmountType amount1);
                
                /**
                 * Gets the "ISIN2" element
                 */
                java.lang.String getISIN2();
                
                /**
                 * Gets (as xml) the "ISIN2" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN2();
                
                /**
                 * True if has "ISIN2" element
                 */
                boolean isSetISIN2();
                
                /**
                 * Sets the "ISIN2" element
                 */
                void setISIN2(java.lang.String isin2);
                
                /**
                 * Sets (as xml) the "ISIN2" element
                 */
                void xsetISIN2(tr.com.mkk.ksp.common.message.v0005.ISIN isin2);
                
                /**
                 * Unsets the "ISIN2" element
                 */
                void unsetISIN2();
                
                /**
                 * Gets the "MIC2" element
                 */
                java.lang.String getMIC2();
                
                /**
                 * Gets (as xml) the "MIC2" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC2();
                
                /**
                 * True if has "MIC2" element
                 */
                boolean isSetMIC2();
                
                /**
                 * Sets the "MIC2" element
                 */
                void setMIC2(java.lang.String mic2);
                
                /**
                 * Sets (as xml) the "MIC2" element
                 */
                void xsetMIC2(tr.com.mkk.ksp.common.message.v0005.MICCode mic2);
                
                /**
                 * Unsets the "MIC2" element
                 */
                void unsetMIC2();
                
                /**
                 * Gets the "Amount2" element
                 */
                java.math.BigDecimal getAmount2();
                
                /**
                 * Gets (as xml) the "Amount2" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount2();
                
                /**
                 * True if has "Amount2" element
                 */
                boolean isSetAmount2();
                
                /**
                 * Sets the "Amount2" element
                 */
                void setAmount2(java.math.BigDecimal amount2);
                
                /**
                 * Sets (as xml) the "Amount2" element
                 */
                void xsetAmount2(tr.com.mkk.ksp.common.message.v0005.AmountType amount2);
                
                /**
                 * Unsets the "Amount2" element
                 */
                void unsetAmount2();
                
                /**
                 * Gets the "ISIN3" element
                 */
                java.lang.String getISIN3();
                
                /**
                 * Gets (as xml) the "ISIN3" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN3();
                
                /**
                 * True if has "ISIN3" element
                 */
                boolean isSetISIN3();
                
                /**
                 * Sets the "ISIN3" element
                 */
                void setISIN3(java.lang.String isin3);
                
                /**
                 * Sets (as xml) the "ISIN3" element
                 */
                void xsetISIN3(tr.com.mkk.ksp.common.message.v0005.ISIN isin3);
                
                /**
                 * Unsets the "ISIN3" element
                 */
                void unsetISIN3();
                
                /**
                 * Gets the "MIC3" element
                 */
                java.lang.String getMIC3();
                
                /**
                 * Gets (as xml) the "MIC3" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC3();
                
                /**
                 * True if has "MIC3" element
                 */
                boolean isSetMIC3();
                
                /**
                 * Sets the "MIC3" element
                 */
                void setMIC3(java.lang.String mic3);
                
                /**
                 * Sets (as xml) the "MIC3" element
                 */
                void xsetMIC3(tr.com.mkk.ksp.common.message.v0005.MICCode mic3);
                
                /**
                 * Unsets the "MIC3" element
                 */
                void unsetMIC3();
                
                /**
                 * Gets the "Amount3" element
                 */
                java.math.BigDecimal getAmount3();
                
                /**
                 * Gets (as xml) the "Amount3" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount3();
                
                /**
                 * True if has "Amount3" element
                 */
                boolean isSetAmount3();
                
                /**
                 * Sets the "Amount3" element
                 */
                void setAmount3(java.math.BigDecimal amount3);
                
                /**
                 * Sets (as xml) the "Amount3" element
                 */
                void xsetAmount3(tr.com.mkk.ksp.common.message.v0005.AmountType amount3);
                
                /**
                 * Unsets the "Amount3" element
                 */
                void unsetAmount3();
                
                /**
                 * Gets the "ISIN4" element
                 */
                java.lang.String getISIN4();
                
                /**
                 * Gets (as xml) the "ISIN4" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN4();
                
                /**
                 * True if has "ISIN4" element
                 */
                boolean isSetISIN4();
                
                /**
                 * Sets the "ISIN4" element
                 */
                void setISIN4(java.lang.String isin4);
                
                /**
                 * Sets (as xml) the "ISIN4" element
                 */
                void xsetISIN4(tr.com.mkk.ksp.common.message.v0005.ISIN isin4);
                
                /**
                 * Unsets the "ISIN4" element
                 */
                void unsetISIN4();
                
                /**
                 * Gets the "MIC4" element
                 */
                java.lang.String getMIC4();
                
                /**
                 * Gets (as xml) the "MIC4" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC4();
                
                /**
                 * True if has "MIC4" element
                 */
                boolean isSetMIC4();
                
                /**
                 * Sets the "MIC4" element
                 */
                void setMIC4(java.lang.String mic4);
                
                /**
                 * Sets (as xml) the "MIC4" element
                 */
                void xsetMIC4(tr.com.mkk.ksp.common.message.v0005.MICCode mic4);
                
                /**
                 * Unsets the "MIC4" element
                 */
                void unsetMIC4();
                
                /**
                 * Gets the "Amount4" element
                 */
                java.math.BigDecimal getAmount4();
                
                /**
                 * Gets (as xml) the "Amount4" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount4();
                
                /**
                 * True if has "Amount4" element
                 */
                boolean isSetAmount4();
                
                /**
                 * Sets the "Amount4" element
                 */
                void setAmount4(java.math.BigDecimal amount4);
                
                /**
                 * Sets (as xml) the "Amount4" element
                 */
                void xsetAmount4(tr.com.mkk.ksp.common.message.v0005.AmountType amount4);
                
                /**
                 * Unsets the "Amount4" element
                 */
                void unsetAmount4();
                
                /**
                 * Gets the "ISIN5" element
                 */
                java.lang.String getISIN5();
                
                /**
                 * Gets (as xml) the "ISIN5" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN5();
                
                /**
                 * True if has "ISIN5" element
                 */
                boolean isSetISIN5();
                
                /**
                 * Sets the "ISIN5" element
                 */
                void setISIN5(java.lang.String isin5);
                
                /**
                 * Sets (as xml) the "ISIN5" element
                 */
                void xsetISIN5(tr.com.mkk.ksp.common.message.v0005.ISIN isin5);
                
                /**
                 * Unsets the "ISIN5" element
                 */
                void unsetISIN5();
                
                /**
                 * Gets the "MIC5" element
                 */
                java.lang.String getMIC5();
                
                /**
                 * Gets (as xml) the "MIC5" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC5();
                
                /**
                 * True if has "MIC5" element
                 */
                boolean isSetMIC5();
                
                /**
                 * Sets the "MIC5" element
                 */
                void setMIC5(java.lang.String mic5);
                
                /**
                 * Sets (as xml) the "MIC5" element
                 */
                void xsetMIC5(tr.com.mkk.ksp.common.message.v0005.MICCode mic5);
                
                /**
                 * Unsets the "MIC5" element
                 */
                void unsetMIC5();
                
                /**
                 * Gets the "Amount5" element
                 */
                java.math.BigDecimal getAmount5();
                
                /**
                 * Gets (as xml) the "Amount5" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount5();
                
                /**
                 * True if has "Amount5" element
                 */
                boolean isSetAmount5();
                
                /**
                 * Sets the "Amount5" element
                 */
                void setAmount5(java.math.BigDecimal amount5);
                
                /**
                 * Sets (as xml) the "Amount5" element
                 */
                void xsetAmount5(tr.com.mkk.ksp.common.message.v0005.AmountType amount5);
                
                /**
                 * Unsets the "Amount5" element
                 */
                void unsetAmount5();
                
                /**
                 * Gets the "ISIN6" element
                 */
                java.lang.String getISIN6();
                
                /**
                 * Gets (as xml) the "ISIN6" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN6();
                
                /**
                 * True if has "ISIN6" element
                 */
                boolean isSetISIN6();
                
                /**
                 * Sets the "ISIN6" element
                 */
                void setISIN6(java.lang.String isin6);
                
                /**
                 * Sets (as xml) the "ISIN6" element
                 */
                void xsetISIN6(tr.com.mkk.ksp.common.message.v0005.ISIN isin6);
                
                /**
                 * Unsets the "ISIN6" element
                 */
                void unsetISIN6();
                
                /**
                 * Gets the "MIC6" element
                 */
                java.lang.String getMIC6();
                
                /**
                 * Gets (as xml) the "MIC6" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC6();
                
                /**
                 * True if has "MIC6" element
                 */
                boolean isSetMIC6();
                
                /**
                 * Sets the "MIC6" element
                 */
                void setMIC6(java.lang.String mic6);
                
                /**
                 * Sets (as xml) the "MIC6" element
                 */
                void xsetMIC6(tr.com.mkk.ksp.common.message.v0005.MICCode mic6);
                
                /**
                 * Unsets the "MIC6" element
                 */
                void unsetMIC6();
                
                /**
                 * Gets the "Amount6" element
                 */
                java.math.BigDecimal getAmount6();
                
                /**
                 * Gets (as xml) the "Amount6" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount6();
                
                /**
                 * True if has "Amount6" element
                 */
                boolean isSetAmount6();
                
                /**
                 * Sets the "Amount6" element
                 */
                void setAmount6(java.math.BigDecimal amount6);
                
                /**
                 * Sets (as xml) the "Amount6" element
                 */
                void xsetAmount6(tr.com.mkk.ksp.common.message.v0005.AmountType amount6);
                
                /**
                 * Unsets the "Amount6" element
                 */
                void unsetAmount6();
                
                /**
                 * Gets the "ISIN7" element
                 */
                java.lang.String getISIN7();
                
                /**
                 * Gets (as xml) the "ISIN7" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN7();
                
                /**
                 * True if has "ISIN7" element
                 */
                boolean isSetISIN7();
                
                /**
                 * Sets the "ISIN7" element
                 */
                void setISIN7(java.lang.String isin7);
                
                /**
                 * Sets (as xml) the "ISIN7" element
                 */
                void xsetISIN7(tr.com.mkk.ksp.common.message.v0005.ISIN isin7);
                
                /**
                 * Unsets the "ISIN7" element
                 */
                void unsetISIN7();
                
                /**
                 * Gets the "MIC7" element
                 */
                java.lang.String getMIC7();
                
                /**
                 * Gets (as xml) the "MIC7" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC7();
                
                /**
                 * True if has "MIC7" element
                 */
                boolean isSetMIC7();
                
                /**
                 * Sets the "MIC7" element
                 */
                void setMIC7(java.lang.String mic7);
                
                /**
                 * Sets (as xml) the "MIC7" element
                 */
                void xsetMIC7(tr.com.mkk.ksp.common.message.v0005.MICCode mic7);
                
                /**
                 * Unsets the "MIC7" element
                 */
                void unsetMIC7();
                
                /**
                 * Gets the "Amount7" element
                 */
                java.math.BigDecimal getAmount7();
                
                /**
                 * Gets (as xml) the "Amount7" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount7();
                
                /**
                 * True if has "Amount7" element
                 */
                boolean isSetAmount7();
                
                /**
                 * Sets the "Amount7" element
                 */
                void setAmount7(java.math.BigDecimal amount7);
                
                /**
                 * Sets (as xml) the "Amount7" element
                 */
                void xsetAmount7(tr.com.mkk.ksp.common.message.v0005.AmountType amount7);
                
                /**
                 * Unsets the "Amount7" element
                 */
                void unsetAmount7();
                
                /**
                 * Gets the "ISIN8" element
                 */
                java.lang.String getISIN8();
                
                /**
                 * Gets (as xml) the "ISIN8" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN8();
                
                /**
                 * True if has "ISIN8" element
                 */
                boolean isSetISIN8();
                
                /**
                 * Sets the "ISIN8" element
                 */
                void setISIN8(java.lang.String isin8);
                
                /**
                 * Sets (as xml) the "ISIN8" element
                 */
                void xsetISIN8(tr.com.mkk.ksp.common.message.v0005.ISIN isin8);
                
                /**
                 * Unsets the "ISIN8" element
                 */
                void unsetISIN8();
                
                /**
                 * Gets the "MIC8" element
                 */
                java.lang.String getMIC8();
                
                /**
                 * Gets (as xml) the "MIC8" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC8();
                
                /**
                 * True if has "MIC8" element
                 */
                boolean isSetMIC8();
                
                /**
                 * Sets the "MIC8" element
                 */
                void setMIC8(java.lang.String mic8);
                
                /**
                 * Sets (as xml) the "MIC8" element
                 */
                void xsetMIC8(tr.com.mkk.ksp.common.message.v0005.MICCode mic8);
                
                /**
                 * Unsets the "MIC8" element
                 */
                void unsetMIC8();
                
                /**
                 * Gets the "Amount8" element
                 */
                java.math.BigDecimal getAmount8();
                
                /**
                 * Gets (as xml) the "Amount8" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount8();
                
                /**
                 * True if has "Amount8" element
                 */
                boolean isSetAmount8();
                
                /**
                 * Sets the "Amount8" element
                 */
                void setAmount8(java.math.BigDecimal amount8);
                
                /**
                 * Sets (as xml) the "Amount8" element
                 */
                void xsetAmount8(tr.com.mkk.ksp.common.message.v0005.AmountType amount8);
                
                /**
                 * Unsets the "Amount8" element
                 */
                void unsetAmount8();
                
                /**
                 * Gets the "ISIN9" element
                 */
                java.lang.String getISIN9();
                
                /**
                 * Gets (as xml) the "ISIN9" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN9();
                
                /**
                 * True if has "ISIN9" element
                 */
                boolean isSetISIN9();
                
                /**
                 * Sets the "ISIN9" element
                 */
                void setISIN9(java.lang.String isin9);
                
                /**
                 * Sets (as xml) the "ISIN9" element
                 */
                void xsetISIN9(tr.com.mkk.ksp.common.message.v0005.ISIN isin9);
                
                /**
                 * Unsets the "ISIN9" element
                 */
                void unsetISIN9();
                
                /**
                 * Gets the "MIC9" element
                 */
                java.lang.String getMIC9();
                
                /**
                 * Gets (as xml) the "MIC9" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC9();
                
                /**
                 * True if has "MIC9" element
                 */
                boolean isSetMIC9();
                
                /**
                 * Sets the "MIC9" element
                 */
                void setMIC9(java.lang.String mic9);
                
                /**
                 * Sets (as xml) the "MIC9" element
                 */
                void xsetMIC9(tr.com.mkk.ksp.common.message.v0005.MICCode mic9);
                
                /**
                 * Unsets the "MIC9" element
                 */
                void unsetMIC9();
                
                /**
                 * Gets the "Amount9" element
                 */
                java.math.BigDecimal getAmount9();
                
                /**
                 * Gets (as xml) the "Amount9" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount9();
                
                /**
                 * True if has "Amount9" element
                 */
                boolean isSetAmount9();
                
                /**
                 * Sets the "Amount9" element
                 */
                void setAmount9(java.math.BigDecimal amount9);
                
                /**
                 * Sets (as xml) the "Amount9" element
                 */
                void xsetAmount9(tr.com.mkk.ksp.common.message.v0005.AmountType amount9);
                
                /**
                 * Unsets the "Amount9" element
                 */
                void unsetAmount9();
                
                /**
                 * Gets the "ISIN10" element
                 */
                java.lang.String getISIN10();
                
                /**
                 * Gets (as xml) the "ISIN10" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ISIN xgetISIN10();
                
                /**
                 * True if has "ISIN10" element
                 */
                boolean isSetISIN10();
                
                /**
                 * Sets the "ISIN10" element
                 */
                void setISIN10(java.lang.String isin10);
                
                /**
                 * Sets (as xml) the "ISIN10" element
                 */
                void xsetISIN10(tr.com.mkk.ksp.common.message.v0005.ISIN isin10);
                
                /**
                 * Unsets the "ISIN10" element
                 */
                void unsetISIN10();
                
                /**
                 * Gets the "MIC10" element
                 */
                java.lang.String getMIC10();
                
                /**
                 * Gets (as xml) the "MIC10" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MICCode xgetMIC10();
                
                /**
                 * True if has "MIC10" element
                 */
                boolean isSetMIC10();
                
                /**
                 * Sets the "MIC10" element
                 */
                void setMIC10(java.lang.String mic10);
                
                /**
                 * Sets (as xml) the "MIC10" element
                 */
                void xsetMIC10(tr.com.mkk.ksp.common.message.v0005.MICCode mic10);
                
                /**
                 * Unsets the "MIC10" element
                 */
                void unsetMIC10();
                
                /**
                 * Gets the "Amount10" element
                 */
                java.math.BigDecimal getAmount10();
                
                /**
                 * Gets (as xml) the "Amount10" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetAmount10();
                
                /**
                 * True if has "Amount10" element
                 */
                boolean isSetAmount10();
                
                /**
                 * Sets the "Amount10" element
                 */
                void setAmount10(java.math.BigDecimal amount10);
                
                /**
                 * Sets (as xml) the "Amount10" element
                 */
                void xsetAmount10(tr.com.mkk.ksp.common.message.v0005.AmountType amount10);
                
                /**
                 * Unsets the "Amount10" element
                 */
                void unsetAmount10();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NewRedemptionISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML OSBANotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface OSBANotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OSBANotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("osbanotification619eelemtype");
                
                /**
                 * Gets the "ProcessType" element
                 */
                java.lang.String getProcessType();
                
                /**
                 * Gets (as xml) the "ProcessType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.OSBAOpType xgetProcessType();
                
                /**
                 * Sets the "ProcessType" element
                 */
                void setProcessType(java.lang.String processType);
                
                /**
                 * Sets (as xml) the "ProcessType" element
                 */
                void xsetProcessType(tr.com.mkk.ksp.common.message.v0005.OSBAOpType processType);
                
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
                 * Gets the "TransTime" element
                 */
                java.lang.String getTransTime();
                
                /**
                 * Gets (as xml) the "TransTime" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetTransTime();
                
                /**
                 * True if has "TransTime" element
                 */
                boolean isSetTransTime();
                
                /**
                 * Sets the "TransTime" element
                 */
                void setTransTime(java.lang.String transTime);
                
                /**
                 * Sets (as xml) the "TransTime" element
                 */
                void xsetTransTime(tr.com.mkk.ksp.common.message.v0005.DateTimeType transTime);
                
                /**
                 * Unsets the "TransTime" element
                 */
                void unsetTransTime();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OSBANotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML VarantData(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface VarantData extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VarantData.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("varantdata4e3aelemtype");
                
                /**
                 * Gets the "VarantISIN" element
                 */
                java.lang.String getVarantISIN();
                
                /**
                 * Gets (as xml) the "VarantISIN" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN xgetVarantISIN();
                
                /**
                 * Sets the "VarantISIN" element
                 */
                void setVarantISIN(java.lang.String varantISIN);
                
                /**
                 * Sets (as xml) the "VarantISIN" element
                 */
                void xsetVarantISIN(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN varantISIN);
                
                /**
                 * Gets the "VarantType" element
                 */
                java.lang.String getVarantType();
                
                /**
                 * Gets (as xml) the "VarantType" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType xgetVarantType();
                
                /**
                 * True if has "VarantType" element
                 */
                boolean isSetVarantType();
                
                /**
                 * Sets the "VarantType" element
                 */
                void setVarantType(java.lang.String varantType);
                
                /**
                 * Sets (as xml) the "VarantType" element
                 */
                void xsetVarantType(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType varantType);
                
                /**
                 * Unsets the "VarantType" element
                 */
                void unsetVarantType();
                
                /**
                 * Gets the "MarketMbrCode" element
                 */
                java.lang.String getMarketMbrCode();
                
                /**
                 * Gets (as xml) the "MarketMbrCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMarketMbrCode();
                
                /**
                 * True if has "MarketMbrCode" element
                 */
                boolean isSetMarketMbrCode();
                
                /**
                 * Sets the "MarketMbrCode" element
                 */
                void setMarketMbrCode(java.lang.String marketMbrCode);
                
                /**
                 * Sets (as xml) the "MarketMbrCode" element
                 */
                void xsetMarketMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode marketMbrCode);
                
                /**
                 * Unsets the "MarketMbrCode" element
                 */
                void unsetMarketMbrCode();
                
                /**
                 * Gets the "Price" element
                 */
                java.math.BigDecimal getPrice();
                
                /**
                 * Gets (as xml) the "Price" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price xgetPrice();
                
                /**
                 * True if has "Price" element
                 */
                boolean isSetPrice();
                
                /**
                 * Sets the "Price" element
                 */
                void setPrice(java.math.BigDecimal price);
                
                /**
                 * Sets (as xml) the "Price" element
                 */
                void xsetPrice(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price price);
                
                /**
                 * Unsets the "Price" element
                 */
                void unsetPrice();
                
                /**
                 * Gets the "RedemptionDate" element
                 */
                java.lang.String getRedemptionDate();
                
                /**
                 * Gets (as xml) the "RedemptionDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetRedemptionDate();
                
                /**
                 * Sets the "RedemptionDate" element
                 */
                void setRedemptionDate(java.lang.String redemptionDate);
                
                /**
                 * Sets (as xml) the "RedemptionDate" element
                 */
                void xsetRedemptionDate(tr.com.mkk.ksp.common.message.v0005.DateType redemptionDate);
                
                /**
                 * Gets the "PonDate" element
                 */
                java.lang.String getPonDate();
                
                /**
                 * Gets (as xml) the "PonDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetPonDate();
                
                /**
                 * True if has "PonDate" element
                 */
                boolean isSetPonDate();
                
                /**
                 * Sets the "PonDate" element
                 */
                void setPonDate(java.lang.String ponDate);
                
                /**
                 * Sets (as xml) the "PonDate" element
                 */
                void xsetPonDate(tr.com.mkk.ksp.common.message.v0005.DateType ponDate);
                
                /**
                 * Unsets the "PonDate" element
                 */
                void unsetPonDate();
                
                /**
                 * Gets the "ExportNom" element
                 */
                java.math.BigDecimal getExportNom();
                
                /**
                 * Gets (as xml) the "ExportNom" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom xgetExportNom();
                
                /**
                 * True if has "ExportNom" element
                 */
                boolean isSetExportNom();
                
                /**
                 * Sets the "ExportNom" element
                 */
                void setExportNom(java.math.BigDecimal exportNom);
                
                /**
                 * Sets (as xml) the "ExportNom" element
                 */
                void xsetExportNom(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom exportNom);
                
                /**
                 * Unsets the "ExportNom" element
                 */
                void unsetExportNom();
                
                /**
                 * Gets the "Property" element
                 */
                java.lang.String getProperty();
                
                /**
                 * Gets (as xml) the "Property" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property xgetProperty();
                
                /**
                 * True if has "Property" element
                 */
                boolean isSetProperty();
                
                /**
                 * Sets the "Property" element
                 */
                void setProperty(java.lang.String property);
                
                /**
                 * Sets (as xml) the "Property" element
                 */
                void xsetProperty(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property property);
                
                /**
                 * Unsets the "Property" element
                 */
                void unsetProperty();
                
                /**
                 * Gets the "Method" element
                 */
                java.lang.String getMethod();
                
                /**
                 * Gets (as xml) the "Method" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method xgetMethod();
                
                /**
                 * True if has "Method" element
                 */
                boolean isSetMethod();
                
                /**
                 * Sets the "Method" element
                 */
                void setMethod(java.lang.String method);
                
                /**
                 * Sets (as xml) the "Method" element
                 */
                void xsetMethod(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method method);
                
                /**
                 * Unsets the "Method" element
                 */
                void unsetMethod();
                
                /**
                 * Gets the "Ratio" element
                 */
                java.math.BigDecimal getRatio();
                
                /**
                 * Gets (as xml) the "Ratio" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio xgetRatio();
                
                /**
                 * True if has "Ratio" element
                 */
                boolean isSetRatio();
                
                /**
                 * Sets the "Ratio" element
                 */
                void setRatio(java.math.BigDecimal ratio);
                
                /**
                 * Sets (as xml) the "Ratio" element
                 */
                void xsetRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio ratio);
                
                /**
                 * Unsets the "Ratio" element
                 */
                void unsetRatio();
                
                /**
                 * Gets the "ValidationDate" element
                 */
                java.lang.String getValidationDate();
                
                /**
                 * Gets (as xml) the "ValidationDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValidationDate();
                
                /**
                 * True if has "ValidationDate" element
                 */
                boolean isSetValidationDate();
                
                /**
                 * Sets the "ValidationDate" element
                 */
                void setValidationDate(java.lang.String validationDate);
                
                /**
                 * Sets (as xml) the "ValidationDate" element
                 */
                void xsetValidationDate(tr.com.mkk.ksp.common.message.v0005.DateType validationDate);
                
                /**
                 * Unsets the "ValidationDate" element
                 */
                void unsetValidationDate();
                
                /**
                 * Gets the "PriceMat" element
                 */
                java.lang.String getPriceMat();
                
                /**
                 * Gets (as xml) the "PriceMat" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat xgetPriceMat();
                
                /**
                 * True if has "PriceMat" element
                 */
                boolean isSetPriceMat();
                
                /**
                 * Sets the "PriceMat" element
                 */
                void setPriceMat(java.lang.String priceMat);
                
                /**
                 * Sets (as xml) the "PriceMat" element
                 */
                void xsetPriceMat(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat priceMat);
                
                /**
                 * Unsets the "PriceMat" element
                 */
                void unsetPriceMat();
                
                /**
                 * Gets the "VarantDataDetay" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay getVarantDataDetay();
                
                /**
                 * True if has "VarantDataDetay" element
                 */
                boolean isSetVarantDataDetay();
                
                /**
                 * Sets the "VarantDataDetay" element
                 */
                void setVarantDataDetay(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay varantDataDetay);
                
                /**
                 * Appends and returns a new empty "VarantDataDetay" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay addNewVarantDataDetay();
                
                /**
                 * Unsets the "VarantDataDetay" element
                 */
                void unsetVarantDataDetay();
                
                /**
                 * Gets the "CFICode" element
                 */
                java.lang.String getCFICode();
                
                /**
                 * Gets (as xml) the "CFICode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CFI xgetCFICode();
                
                /**
                 * True if has "CFICode" element
                 */
                boolean isSetCFICode();
                
                /**
                 * Sets the "CFICode" element
                 */
                void setCFICode(java.lang.String cfiCode);
                
                /**
                 * Sets (as xml) the "CFICode" element
                 */
                void xsetCFICode(tr.com.mkk.ksp.common.message.v0005.CFI cfiCode);
                
                /**
                 * Unsets the "CFICode" element
                 */
                void unsetCFICode();
                
                /**
                 * Gets the "IssuerMBRCode" element
                 */
                java.lang.String getIssuerMBRCode();
                
                /**
                 * Gets (as xml) the "IssuerMBRCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetIssuerMBRCode();
                
                /**
                 * True if has "IssuerMBRCode" element
                 */
                boolean isSetIssuerMBRCode();
                
                /**
                 * Sets the "IssuerMBRCode" element
                 */
                void setIssuerMBRCode(java.lang.String issuerMBRCode);
                
                /**
                 * Sets (as xml) the "IssuerMBRCode" element
                 */
                void xsetIssuerMBRCode(tr.com.mkk.ksp.common.message.v0005.MemberCode issuerMBRCode);
                
                /**
                 * Unsets the "IssuerMBRCode" element
                 */
                void unsetIssuerMBRCode();
                
                /**
                 * Gets the "SecType" element
                 */
                java.lang.String getSecType();
                
                /**
                 * Gets (as xml) the "SecType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SecurityType xgetSecType();
                
                /**
                 * True if has "SecType" element
                 */
                boolean isSetSecType();
                
                /**
                 * Sets the "SecType" element
                 */
                void setSecType(java.lang.String secType);
                
                /**
                 * Sets (as xml) the "SecType" element
                 */
                void xsetSecType(tr.com.mkk.ksp.common.message.v0005.SecurityType secType);
                
                /**
                 * Unsets the "SecType" element
                 */
                void unsetSecType();
                
                /**
                 * Gets the "OpType" element
                 */
                java.lang.String getOpType();
                
                /**
                 * Gets (as xml) the "OpType" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType xgetOpType();
                
                /**
                 * Sets the "OpType" element
                 */
                void setOpType(java.lang.String opType);
                
                /**
                 * Sets (as xml) the "OpType" element
                 */
                void xsetOpType(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType opType);
                
                /**
                 * Gets the "ISINDesc" element
                 */
                java.lang.String getISINDesc();
                
                /**
                 * Gets (as xml) the "ISINDesc" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc xgetISINDesc();
                
                /**
                 * True if has "ISINDesc" element
                 */
                boolean isSetISINDesc();
                
                /**
                 * Sets the "ISINDesc" element
                 */
                void setISINDesc(java.lang.String isinDesc);
                
                /**
                 * Sets (as xml) the "ISINDesc" element
                 */
                void xsetISINDesc(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc isinDesc);
                
                /**
                 * Unsets the "ISINDesc" element
                 */
                void unsetISINDesc();
                
                /**
                 * Gets the "ExchangeCode" element
                 */
                java.lang.String getExchangeCode();
                
                /**
                 * Gets (as xml) the "ExchangeCode" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode xgetExchangeCode();
                
                /**
                 * True if has "ExchangeCode" element
                 */
                boolean isSetExchangeCode();
                
                /**
                 * Sets the "ExchangeCode" element
                 */
                void setExchangeCode(java.lang.String exchangeCode);
                
                /**
                 * Sets (as xml) the "ExchangeCode" element
                 */
                void xsetExchangeCode(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode exchangeCode);
                
                /**
                 * Unsets the "ExchangeCode" element
                 */
                void unsetExchangeCode();
                
                /**
                 * Gets the "IssuerMbrTitle" element
                 */
                java.lang.String getIssuerMbrTitle();
                
                /**
                 * Gets (as xml) the "IssuerMbrTitle" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle xgetIssuerMbrTitle();
                
                /**
                 * Sets the "IssuerMbrTitle" element
                 */
                void setIssuerMbrTitle(java.lang.String issuerMbrTitle);
                
                /**
                 * Sets (as xml) the "IssuerMbrTitle" element
                 */
                void xsetIssuerMbrTitle(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle issuerMbrTitle);
                
                /**
                 * An XML VarantISIN(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$VarantISIN.
                 */
                public interface VarantISIN extends tr.com.mkk.ksp.common.message.v0005.ISIN
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VarantISIN.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("varantisin2d6felemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML VarantType(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$VarantType.
                 */
                public interface VarantType extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VarantType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("varanttypec904elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Price(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$Price.
                 */
                public interface Price extends org.apache.xmlbeans.XmlDecimal
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Price.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("price1385elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Price) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ExportNom(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$ExportNom.
                 */
                public interface ExportNom extends org.apache.xmlbeans.XmlDecimal
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExportNom.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exportnom46f6elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExportNom) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Property(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$Property.
                 */
                public interface Property extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Property.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("property9309elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Property) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Method(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$Method.
                 */
                public interface Method extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Method.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("method827delemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Method) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Ratio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$Ratio.
                 */
                public interface Ratio extends org.apache.xmlbeans.XmlDecimal
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Ratio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ratio9f83elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.Ratio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML PriceMat(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$PriceMat.
                 */
                public interface PriceMat extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PriceMat.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pricematd847elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.PriceMat) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML VarantDataDetay(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface VarantDataDetay extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VarantDataDetay.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("varantdatadetay5b4delemtype");
                    
                    /**
                     * Gets the "DealMbrCode" element
                     */
                    java.lang.String getDealMbrCode();
                    
                    /**
                     * Gets (as xml) the "DealMbrCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetDealMbrCode();
                    
                    /**
                     * True if has "DealMbrCode" element
                     */
                    boolean isSetDealMbrCode();
                    
                    /**
                     * Sets the "DealMbrCode" element
                     */
                    void setDealMbrCode(java.lang.String dealMbrCode);
                    
                    /**
                     * Sets (as xml) the "DealMbrCode" element
                     */
                    void xsetDealMbrCode(tr.com.mkk.ksp.common.message.v0005.MemberCode dealMbrCode);
                    
                    /**
                     * Unsets the "DealMbrCode" element
                     */
                    void unsetDealMbrCode();
                    
                    /**
                     * Gets the "DealAccNo" element
                     */
                    java.lang.String getDealAccNo();
                    
                    /**
                     * Gets (as xml) the "DealAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetDealAccNo();
                    
                    /**
                     * True if has "DealAccNo" element
                     */
                    boolean isSetDealAccNo();
                    
                    /**
                     * Sets the "DealAccNo" element
                     */
                    void setDealAccNo(java.lang.String dealAccNo);
                    
                    /**
                     * Sets (as xml) the "DealAccNo" element
                     */
                    void xsetDealAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber dealAccNo);
                    
                    /**
                     * Unsets the "DealAccNo" element
                     */
                    void unsetDealAccNo();
                    
                    /**
                     * Gets array of all "VarantDataDetay2" elements
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2[] getVarantDataDetay2Array();
                    
                    /**
                     * Gets ith "VarantDataDetay2" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 getVarantDataDetay2Array(int i);
                    
                    /**
                     * Returns number of "VarantDataDetay2" element
                     */
                    int sizeOfVarantDataDetay2Array();
                    
                    /**
                     * Sets array of all "VarantDataDetay2" element
                     */
                    void setVarantDataDetay2Array(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2[] varantDataDetay2Array);
                    
                    /**
                     * Sets ith "VarantDataDetay2" element
                     */
                    void setVarantDataDetay2Array(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 varantDataDetay2);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "VarantDataDetay2" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 insertNewVarantDataDetay2(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "VarantDataDetay2" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 addNewVarantDataDetay2();
                    
                    /**
                     * Removes the ith "VarantDataDetay2" element
                     */
                    void removeVarantDataDetay2(int i);
                    
                    /**
                     * An XML VarantDataDetay2(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface VarantDataDetay2 extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VarantDataDetay2.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("varantdatadetay261e0elemtype");
                      
                      /**
                       * Gets the "PivotISIN" element
                       */
                      java.lang.String getPivotISIN();
                      
                      /**
                       * Gets (as xml) the "PivotISIN" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN xgetPivotISIN();
                      
                      /**
                       * Sets the "PivotISIN" element
                       */
                      void setPivotISIN(java.lang.String pivotISIN);
                      
                      /**
                       * Sets (as xml) the "PivotISIN" element
                       */
                      void xsetPivotISIN(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN pivotISIN);
                      
                      /**
                       * Gets the "SecChangeRatio" element
                       */
                      java.math.BigDecimal getSecChangeRatio();
                      
                      /**
                       * Gets (as xml) the "SecChangeRatio" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio xgetSecChangeRatio();
                      
                      /**
                       * Sets the "SecChangeRatio" element
                       */
                      void setSecChangeRatio(java.math.BigDecimal secChangeRatio);
                      
                      /**
                       * Sets (as xml) the "SecChangeRatio" element
                       */
                      void xsetSecChangeRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio secChangeRatio);
                      
                      /**
                       * An XML PivotISIN(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                       *
                       * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$VarantDataDetay$VarantDataDetay2$PivotISIN.
                       */
                      public interface PivotISIN extends org.apache.xmlbeans.XmlString
                      {
                        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                          org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PivotISIN.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pivotisinc53delemtype");
                        
                        /**
                         * A factory class with static methods for creating instances
                         * of this type.
                         */
                        
                        public static final class Factory
                        {
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN newValue(java.lang.Object obj) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN) type.newValue( obj ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN newInstance() {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN newInstance(org.apache.xmlbeans.XmlOptions options) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.PivotISIN) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                          
                          private Factory() { } // No instance of this class allowed
                        }
                      }
                      
                      /**
                       * An XML SecChangeRatio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                       *
                       * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$VarantDataDetay$VarantDataDetay2$SecChangeRatio.
                       */
                      public interface SecChangeRatio extends org.apache.xmlbeans.XmlDecimal
                      {
                        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                          org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecChangeRatio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("secchangeratio39c6elemtype");
                        
                        /**
                         * A factory class with static methods for creating instances
                         * of this type.
                         */
                        
                        public static final class Factory
                        {
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio newValue(java.lang.Object obj) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio) type.newValue( obj ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio newInstance() {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio newInstance(org.apache.xmlbeans.XmlOptions options) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2.SecChangeRatio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                          
                          private Factory() { } // No instance of this class allowed
                        }
                      }
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2 newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay.VarantDataDetay2) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.VarantDataDetay) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML OpType(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$OpType.
                 */
                public interface OpType extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OpType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("optype4663elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.OpType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ISINDesc(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$ISINDesc.
                 */
                public interface ISINDesc extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ISINDesc.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("isindesc311eelemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ISINDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ExchangeCode(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$ExchangeCode.
                 */
                public interface ExchangeCode extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExchangeCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exchangecodea34eelemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.ExchangeCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML IssuerMbrTitle(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$VarantData$IssuerMbrTitle.
                 */
                public interface IssuerMbrTitle extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(IssuerMbrTitle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("issuermbrtitle9ccaelemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData.IssuerMbrTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.VarantData) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PublicDisclosure(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface PublicDisclosure extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PublicDisclosure.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("publicdisclosureef46elemtype");
                
                /**
                 * Gets the "DVCA-ACK" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK getDVCAACK();
                
                /**
                 * Sets the "DVCA-ACK" element
                 */
                void setDVCAACK(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK dvcaack);
                
                /**
                 * Appends and returns a new empty "DVCA-ACK" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK addNewDVCAACK();
                
                /**
                 * An XML DVCA-ACK(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface DVCAACK extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DVCAACK.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dvcaack061eelemtype");
                    
                    /**
                     * Gets the "CorpActnNtfctn" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn getCorpActnNtfctn();
                    
                    /**
                     * Sets the "CorpActnNtfctn" element
                     */
                    void setCorpActnNtfctn(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn corpActnNtfctn);
                    
                    /**
                     * Appends and returns a new empty "CorpActnNtfctn" element
                     */
                    tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn addNewCorpActnNtfctn();
                    
                    /**
                     * An XML CorpActnNtfctn(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface CorpActnNtfctn extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorpActnNtfctn.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("corpactnntfctn739delemtype");
                      
                      /**
                       * Gets the "NtfcnGnlInf" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf getNtfcnGnlInf();
                      
                      /**
                       * Sets the "NtfcnGnlInf" element
                       */
                      void setNtfcnGnlInf(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf ntfcnGnlInf);
                      
                      /**
                       * Appends and returns a new empty "NtfcnGnlInf" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf addNewNtfcnGnlInf();
                      
                      /**
                       * Gets the "UndrlygScty" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty getUndrlygScty();
                      
                      /**
                       * Sets the "UndrlygScty" element
                       */
                      void setUndrlygScty(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty undrlygScty);
                      
                      /**
                       * Appends and returns a new empty "UndrlygScty" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty addNewUndrlygScty();
                      
                      /**
                       * Gets the "CorpActnDtls" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls getCorpActnDtls();
                      
                      /**
                       * Sets the "CorpActnDtls" element
                       */
                      void setCorpActnDtls(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls corpActnDtls);
                      
                      /**
                       * Appends and returns a new empty "CorpActnDtls" element
                       */
                      tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls addNewCorpActnDtls();
                      
                      /**
                       * An XML NtfcnGnlInf(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                       *
                       * This is a complex type.
                       */
                      public interface NtfcnGnlInf extends org.apache.xmlbeans.XmlObject
                      {
                        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                          org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NtfcnGnlInf.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ntfcngnlinf1d4aelemtype");
                        
                        /**
                         * Gets the "Ref" element
                         */
                        java.math.BigInteger getRef();
                        
                        /**
                         * Gets (as xml) the "Ref" element
                         */
                        tr.com.mkk.ksp.common.message.v0005.MessageId xgetRef();
                        
                        /**
                         * Sets the "Ref" element
                         */
                        void setRef(java.math.BigInteger ref);
                        
                        /**
                         * Sets (as xml) the "Ref" element
                         */
                        void xsetRef(tr.com.mkk.ksp.common.message.v0005.MessageId ref);
                        
                        /**
                         * Gets the "Id" element
                         */
                        java.lang.String getId();
                        
                        /**
                         * Gets (as xml) the "Id" element
                         */
                        tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType xgetId();
                        
                        /**
                         * Sets the "Id" element
                         */
                        void setId(java.lang.String id);
                        
                        /**
                         * Sets (as xml) the "Id" element
                         */
                        void xsetId(tr.com.mkk.ksp.common.message.v0005.RightIssueReferenceNumberType id);
                        
                        /**
                         * Gets the "NtfcnTp" element
                         */
                        java.lang.String getNtfcnTp();
                        
                        /**
                         * Gets (as xml) the "NtfcnTp" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp xgetNtfcnTp();
                        
                        /**
                         * Sets the "NtfcnTp" element
                         */
                        void setNtfcnTp(java.lang.String ntfcnTp);
                        
                        /**
                         * Sets (as xml) the "NtfcnTp" element
                         */
                        void xsetNtfcnTp(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp ntfcnTp);
                        
                        /**
                         * Gets the "Evtp" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp getEvtp();
                        
                        /**
                         * Sets the "Evtp" element
                         */
                        void setEvtp(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp evtp);
                        
                        /**
                         * Appends and returns a new empty "Evtp" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp addNewEvtp();
                        
                        /**
                         * Gets the "MndtryVlntryEvtTp" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp getMndtryVlntryEvtTp();
                        
                        /**
                         * Sets the "MndtryVlntryEvtTp" element
                         */
                        void setMndtryVlntryEvtTp(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp mndtryVlntryEvtTp);
                        
                        /**
                         * Appends and returns a new empty "MndtryVlntryEvtTp" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp addNewMndtryVlntryEvtTp();
                        
                        /**
                         * Gets the "CreDtm" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm getCreDtm();
                        
                        /**
                         * Sets the "CreDtm" element
                         */
                        void setCreDtm(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm creDtm);
                        
                        /**
                         * Appends and returns a new empty "CreDtm" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm addNewCreDtm();
                        
                        /**
                         * Gets the "EvtCmpltnsSts" element
                         */
                        java.lang.String getEvtCmpltnsSts();
                        
                        /**
                         * Gets (as xml) the "EvtCmpltnsSts" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts xgetEvtCmpltnsSts();
                        
                        /**
                         * Sets the "EvtCmpltnsSts" element
                         */
                        void setEvtCmpltnsSts(java.lang.String evtCmpltnsSts);
                        
                        /**
                         * Sets (as xml) the "EvtCmpltnsSts" element
                         */
                        void xsetEvtCmpltnsSts(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts evtCmpltnsSts);
                        
                        /**
                         * An XML NtfcnTp(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$NtfcnGnlInf$NtfcnTp.
                         */
                        public interface NtfcnTp extends org.apache.xmlbeans.XmlString
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NtfcnTp.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ntfcntp1577elemtype");
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp newValue(java.lang.Object obj) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp) type.newValue( obj ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.NtfcnTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * An XML Evtp(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is a complex type.
                         */
                        public interface Evtp extends org.apache.xmlbeans.XmlObject
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Evtp.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("evtp8801elemtype");
                          
                          /**
                           * Gets the "Cd" element
                           */
                          java.lang.String getCd();
                          
                          /**
                           * Gets (as xml) the "Cd" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd xgetCd();
                          
                          /**
                           * Sets the "Cd" element
                           */
                          void setCd(java.lang.String cd);
                          
                          /**
                           * Sets (as xml) the "Cd" element
                           */
                          void xsetCd(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd cd);
                          
                          /**
                           * An XML Cd(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$NtfcnGnlInf$Evtp$Cd.
                           */
                          public interface Cd extends org.apache.xmlbeans.XmlString
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Cd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cdfbdeelemtype");
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd newValue(java.lang.Object obj) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd) type.newValue( obj ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.Evtp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * An XML MndtryVlntryEvtTp(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is a complex type.
                         */
                        public interface MndtryVlntryEvtTp extends org.apache.xmlbeans.XmlObject
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MndtryVlntryEvtTp.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mndtryvlntryevttp08daelemtype");
                          
                          /**
                           * Gets the "Cd" element
                           */
                          java.lang.String getCd();
                          
                          /**
                           * Gets (as xml) the "Cd" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd xgetCd();
                          
                          /**
                           * Sets the "Cd" element
                           */
                          void setCd(java.lang.String cd);
                          
                          /**
                           * Sets (as xml) the "Cd" element
                           */
                          void xsetCd(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd cd);
                          
                          /**
                           * An XML Cd(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$NtfcnGnlInf$MndtryVlntryEvtTp$Cd.
                           */
                          public interface Cd extends org.apache.xmlbeans.XmlString
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Cd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cd841delemtype");
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd newValue(java.lang.Object obj) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd) type.newValue( obj ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.MndtryVlntryEvtTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * An XML CreDtm(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is a complex type.
                         */
                        public interface CreDtm extends org.apache.xmlbeans.XmlObject
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreDtm.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("credtmc087elemtype");
                          
                          /**
                           * Gets the "Dt" element
                           */
                          java.lang.String getDt();
                          
                          /**
                           * Gets (as xml) the "Dt" element
                           */
                          tr.com.mkk.ksp.common.message.v0005.DateTimeType xgetDt();
                          
                          /**
                           * Sets the "Dt" element
                           */
                          void setDt(java.lang.String dt);
                          
                          /**
                           * Sets (as xml) the "Dt" element
                           */
                          void xsetDt(tr.com.mkk.ksp.common.message.v0005.DateTimeType dt);
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.CreDtm) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * An XML EvtCmpltnsSts(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$NtfcnGnlInf$EvtCmpltnsSts.
                         */
                        public interface EvtCmpltnsSts extends org.apache.xmlbeans.XmlString
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EvtCmpltnsSts.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("evtcmpltnssts9a5celemtype");
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts newValue(java.lang.Object obj) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts) type.newValue( obj ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf.EvtCmpltnsSts) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * A factory class with static methods for creating instances
                         * of this type.
                         */
                        
                        public static final class Factory
                        {
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf newInstance() {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf newInstance(org.apache.xmlbeans.XmlOptions options) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.NtfcnGnlInf) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                          
                          private Factory() { } // No instance of this class allowed
                        }
                      }
                      
                      /**
                       * An XML UndrlygScty(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                       *
                       * This is a complex type.
                       */
                      public interface UndrlygScty extends org.apache.xmlbeans.XmlObject
                      {
                        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                          org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UndrlygScty.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("undrlygsctyf629elemtype");
                        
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
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty newInstance() {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty newInstance(org.apache.xmlbeans.XmlOptions options) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.UndrlygScty) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                          
                          private Factory() { } // No instance of this class allowed
                        }
                      }
                      
                      /**
                       * An XML CorpActnDtls(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                       *
                       * This is a complex type.
                       */
                      public interface CorpActnDtls extends org.apache.xmlbeans.XmlObject
                      {
                        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                          org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorpActnDtls.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("corpactndtls1364elemtype");
                        
                        /**
                         * Gets the "DtDtIs" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs getDtDtIs();
                        
                        /**
                         * Sets the "DtDtIs" element
                         */
                        void setDtDtIs(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs dtDtIs);
                        
                        /**
                         * Appends and returns a new empty "DtDtIs" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs addNewDtDtIs();
                        
                        /**
                         * Gets the "CorpActnOptnDtls" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls getCorpActnOptnDtls();
                        
                        /**
                         * Sets the "CorpActnOptnDtls" element
                         */
                        void setCorpActnOptnDtls(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls corpActnOptnDtls);
                        
                        /**
                         * Appends and returns a new empty "CorpActnOptnDtls" element
                         */
                        tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls addNewCorpActnOptnDtls();
                        
                        /**
                         * An XML DtDtIs(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is a complex type.
                         */
                        public interface DtDtIs extends org.apache.xmlbeans.XmlObject
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DtDtIs.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dtdtisbbaaelemtype");
                          
                          /**
                           * Gets the "RcrdDte" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte getRcrdDte();
                          
                          /**
                           * Sets the "RcrdDte" element
                           */
                          void setRcrdDte(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte rcrdDte);
                          
                          /**
                           * Appends and returns a new empty "RcrdDte" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte addNewRcrdDte();
                          
                          /**
                           * Gets the "ExDvddDte" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte getExDvddDte();
                          
                          /**
                           * Sets the "ExDvddDte" element
                           */
                          void setExDvddDte(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte exDvddDte);
                          
                          /**
                           * Appends and returns a new empty "ExDvddDte" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte addNewExDvddDte();
                          
                          /**
                           * Gets the "PyDate" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate getPyDate();
                          
                          /**
                           * Sets the "PyDate" element
                           */
                          void setPyDate(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate pyDate);
                          
                          /**
                           * Appends and returns a new empty "PyDate" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate addNewPyDate();
                          
                          /**
                           * An XML RcrdDte(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface RcrdDte extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcrdDte.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcrddte6b6celemtype");
                            
                            /**
                             * Gets the "Dt" element
                             */
                            java.lang.String getDt();
                            
                            /**
                             * Gets (as xml) the "Dt" element
                             */
                            tr.com.mkk.ksp.common.message.v0005.DateType xgetDt();
                            
                            /**
                             * Sets the "Dt" element
                             */
                            void setDt(java.lang.String dt);
                            
                            /**
                             * Sets (as xml) the "Dt" element
                             */
                            void xsetDt(tr.com.mkk.ksp.common.message.v0005.DateType dt);
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.RcrdDte) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * An XML ExDvddDte(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface ExDvddDte extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExDvddDte.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("exdvdddte6b2eelemtype");
                            
                            /**
                             * Gets the "Dte" element
                             */
                            java.lang.String getDte();
                            
                            /**
                             * Gets (as xml) the "Dte" element
                             */
                            tr.com.mkk.ksp.common.message.v0005.DateType xgetDte();
                            
                            /**
                             * Sets the "Dte" element
                             */
                            void setDte(java.lang.String dte);
                            
                            /**
                             * Sets (as xml) the "Dte" element
                             */
                            void xsetDte(tr.com.mkk.ksp.common.message.v0005.DateType dte);
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.ExDvddDte) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * An XML PyDate(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface PyDate extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PyDate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("pydate2377elemtype");
                            
                            /**
                             * Gets the "Dtp" element
                             */
                            java.lang.String getDtp();
                            
                            /**
                             * Gets (as xml) the "Dtp" element
                             */
                            tr.com.mkk.ksp.common.message.v0005.DateType xgetDtp();
                            
                            /**
                             * Sets the "Dtp" element
                             */
                            void setDtp(java.lang.String dtp);
                            
                            /**
                             * Sets (as xml) the "Dtp" element
                             */
                            void xsetDtp(tr.com.mkk.ksp.common.message.v0005.DateType dtp);
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs.PyDate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.DtDtIs) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * An XML CorpActnOptnDtls(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                         *
                         * This is a complex type.
                         */
                        public interface CorpActnOptnDtls extends org.apache.xmlbeans.XmlObject
                        {
                          public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorpActnOptnDtls.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("corpactnoptndtls4df8elemtype");
                          
                          /**
                           * Gets the "OptnNb" element
                           */
                          java.math.BigInteger getOptnNb();
                          
                          /**
                           * Gets (as xml) the "OptnNb" element
                           */
                          org.apache.xmlbeans.XmlInteger xgetOptnNb();
                          
                          /**
                           * Sets the "OptnNb" element
                           */
                          void setOptnNb(java.math.BigInteger optnNb);
                          
                          /**
                           * Sets (as xml) the "OptnNb" element
                           */
                          void xsetOptnNb(org.apache.xmlbeans.XmlInteger optnNb);
                          
                          /**
                           * Gets the "OptnTp" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp getOptnTp();
                          
                          /**
                           * Sets the "OptnTp" element
                           */
                          void setOptnTp(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp optnTp);
                          
                          /**
                           * Appends and returns a new empty "OptnTp" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp addNewOptnTp();
                          
                          /**
                           * Gets the "DfltProcOrStgInstr" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr getDfltProcOrStgInstr();
                          
                          /**
                           * Sets the "DfltProcOrStgInstr" element
                           */
                          void setDfltProcOrStgInstr(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr dfltProcOrStgInstr);
                          
                          /**
                           * Appends and returns a new empty "DfltProcOrStgInstr" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr addNewDfltProcOrStgInstr();
                          
                          /**
                           * Gets the "RateAndAmtDtls" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls getRateAndAmtDtls();
                          
                          /**
                           * Sets the "RateAndAmtDtls" element
                           */
                          void setRateAndAmtDtls(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls rateAndAmtDtls);
                          
                          /**
                           * Appends and returns a new empty "RateAndAmtDtls" element
                           */
                          tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls addNewRateAndAmtDtls();
                          
                          /**
                           * An XML OptnTp(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface OptnTp extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OptnTp.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("optntpb2e5elemtype");
                            
                            /**
                             * Gets the "Cd" element
                             */
                            java.lang.String getCd();
                            
                            /**
                             * Gets (as xml) the "Cd" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd xgetCd();
                            
                            /**
                             * Sets the "Cd" element
                             */
                            void setCd(java.lang.String cd);
                            
                            /**
                             * Sets (as xml) the "Cd" element
                             */
                            void xsetCd(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd cd);
                            
                            /**
                             * An XML Cd(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                             *
                             * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$CorpActnDtls$CorpActnOptnDtls$OptnTp$Cd.
                             */
                            public interface Cd extends org.apache.xmlbeans.XmlString
                            {
                              public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Cd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cd3302elemtype");
                              
                              /**
                               * A factory class with static methods for creating instances
                               * of this type.
                               */
                              
                              public static final class Factory
                              {
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd newValue(java.lang.Object obj) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd) type.newValue( obj ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd newInstance() {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd newInstance(org.apache.xmlbeans.XmlOptions options) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp.Cd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                                
                                private Factory() { } // No instance of this class allowed
                              }
                            }
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.OptnTp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * An XML DfltProcOrStgInstr(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface DfltProcOrStgInstr extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DfltProcOrStgInstr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dfltprocorstginstr9513elemtype");
                            
                            /**
                             * Gets the "DfltOptnInd" element
                             */
                            java.lang.String getDfltOptnInd();
                            
                            /**
                             * Gets (as xml) the "DfltOptnInd" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd xgetDfltOptnInd();
                            
                            /**
                             * Sets the "DfltOptnInd" element
                             */
                            void setDfltOptnInd(java.lang.String dfltOptnInd);
                            
                            /**
                             * Sets (as xml) the "DfltOptnInd" element
                             */
                            void xsetDfltOptnInd(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd dfltOptnInd);
                            
                            /**
                             * An XML DfltOptnInd(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                             *
                             * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$PublicDisclosure$DVCAACK$CorpActnNtfctn$CorpActnDtls$CorpActnOptnDtls$DfltProcOrStgInstr$DfltOptnInd.
                             */
                            public interface DfltOptnInd extends org.apache.xmlbeans.XmlString
                            {
                              public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DfltOptnInd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("dfltoptnindb739elemtype");
                              
                              /**
                               * A factory class with static methods for creating instances
                               * of this type.
                               */
                              
                              public static final class Factory
                              {
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd newValue(java.lang.Object obj) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd) type.newValue( obj ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd newInstance() {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd newInstance(org.apache.xmlbeans.XmlOptions options) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr.DfltOptnInd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                                
                                private Factory() { } // No instance of this class allowed
                              }
                            }
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.DfltProcOrStgInstr) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * An XML RateAndAmtDtls(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                           *
                           * This is a complex type.
                           */
                          public interface RateAndAmtDtls extends org.apache.xmlbeans.XmlObject
                          {
                            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                              org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RateAndAmtDtls.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rateandamtdtls6f94elemtype");
                            
                            /**
                             * Gets the "GrssDvddRate" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate getGrssDvddRate();
                            
                            /**
                             * Sets the "GrssDvddRate" element
                             */
                            void setGrssDvddRate(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate grssDvddRate);
                            
                            /**
                             * Appends and returns a new empty "GrssDvddRate" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate addNewGrssDvddRate();
                            
                            /**
                             * Gets the "NetDvddRate" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate getNetDvddRate();
                            
                            /**
                             * Sets the "NetDvddRate" element
                             */
                            void setNetDvddRate(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate netDvddRate);
                            
                            /**
                             * Appends and returns a new empty "NetDvddRate" element
                             */
                            tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate addNewNetDvddRate();
                            
                            /**
                             * An XML GrssDvddRate(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                             *
                             * This is a complex type.
                             */
                            public interface GrssDvddRate extends org.apache.xmlbeans.XmlObject
                            {
                              public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GrssDvddRate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("grssdvddrate6a8delemtype");
                              
                              /**
                               * Gets the "Amt" element
                               */
                              java.math.BigDecimal getAmt();
                              
                              /**
                               * Gets (as xml) the "Amt" element
                               */
                              tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType xgetAmt();
                              
                              /**
                               * Sets the "Amt" element
                               */
                              void setAmt(java.math.BigDecimal amt);
                              
                              /**
                               * Sets (as xml) the "Amt" element
                               */
                              void xsetAmt(tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType amt);
                              
                              /**
                               * A factory class with static methods for creating instances
                               * of this type.
                               */
                              
                              public static final class Factory
                              {
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate newInstance() {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate newInstance(org.apache.xmlbeans.XmlOptions options) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.GrssDvddRate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                                
                                private Factory() { } // No instance of this class allowed
                              }
                            }
                            
                            /**
                             * An XML NetDvddRate(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                             *
                             * This is a complex type.
                             */
                            public interface NetDvddRate extends org.apache.xmlbeans.XmlObject
                            {
                              public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NetDvddRate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("netdvddratebd2felemtype");
                              
                              /**
                               * Gets the "Amt" element
                               */
                              java.math.BigDecimal getAmt();
                              
                              /**
                               * Gets (as xml) the "Amt" element
                               */
                              tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType xgetAmt();
                              
                              /**
                               * Sets the "Amt" element
                               */
                              void setAmt(java.math.BigDecimal amt);
                              
                              /**
                               * Sets (as xml) the "Amt" element
                               */
                              void xsetAmt(tr.com.mkk.ksp.common.message.v0005.RightUsingRatioType amt);
                              
                              /**
                               * A factory class with static methods for creating instances
                               * of this type.
                               */
                              
                              public static final class Factory
                              {
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate newInstance() {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                                
                                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate newInstance(org.apache.xmlbeans.XmlOptions options) {
                                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls.NetDvddRate) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                                
                                private Factory() { } // No instance of this class allowed
                              }
                            }
                            
                            /**
                             * A factory class with static methods for creating instances
                             * of this type.
                             */
                            
                            public static final class Factory
                            {
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls newInstance() {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                              
                              public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls newInstance(org.apache.xmlbeans.XmlOptions options) {
                                return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls.RateAndAmtDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                              
                              private Factory() { } // No instance of this class allowed
                            }
                          }
                          
                          /**
                           * A factory class with static methods for creating instances
                           * of this type.
                           */
                          
                          public static final class Factory
                          {
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls newInstance() {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                            
                            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls newInstance(org.apache.xmlbeans.XmlOptions options) {
                              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls.CorpActnOptnDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                            
                            private Factory() { } // No instance of this class allowed
                          }
                        }
                        
                        /**
                         * A factory class with static methods for creating instances
                         * of this type.
                         */
                        
                        public static final class Factory
                        {
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls newInstance() {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                          
                          public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls newInstance(org.apache.xmlbeans.XmlOptions options) {
                            return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn.CorpActnDtls) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                          
                          private Factory() { } // No instance of this class allowed
                        }
                      }
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn newInstance() {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK.CorpActnNtfctn) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure.DVCAACK) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.PublicDisclosure) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RedemptionTotalAmount(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface RedemptionTotalAmount extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RedemptionTotalAmount.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("redemptiontotalamount33f1elemtype");
                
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
                 * Gets the "Member" element
                 */
                java.lang.String getMember();
                
                /**
                 * Gets (as xml) the "Member" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetMember();
                
                /**
                 * Sets the "Member" element
                 */
                void setMember(java.lang.String member);
                
                /**
                 * Sets (as xml) the "Member" element
                 */
                void xsetMember(tr.com.mkk.ksp.common.message.v0005.MemberCode member);
                
                /**
                 * Gets the "Account" element
                 */
                java.lang.String getAccount();
                
                /**
                 * Gets (as xml) the "Account" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccount();
                
                /**
                 * Sets the "Account" element
                 */
                void setAccount(java.lang.String account);
                
                /**
                 * Sets (as xml) the "Account" element
                 */
                void xsetAccount(tr.com.mkk.ksp.common.message.v0005.AccountNumber account);
                
                /**
                 * Gets the "Nominal" element
                 */
                java.math.BigDecimal getNominal();
                
                /**
                 * Gets (as xml) the "Nominal" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal xgetNominal();
                
                /**
                 * Sets the "Nominal" element
                 */
                void setNominal(java.math.BigDecimal nominal);
                
                /**
                 * Sets (as xml) the "Nominal" element
                 */
                void xsetNominal(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal nominal);
                
                /**
                 * Gets the "Ratio" element
                 */
                java.math.BigDecimal getRatio();
                
                /**
                 * Gets (as xml) the "Ratio" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio xgetRatio();
                
                /**
                 * Sets the "Ratio" element
                 */
                void setRatio(java.math.BigDecimal ratio);
                
                /**
                 * Sets (as xml) the "Ratio" element
                 */
                void xsetRatio(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio ratio);
                
                /**
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * Gets the "Sequence" element
                 */
                java.math.BigDecimal getSequence();
                
                /**
                 * Gets (as xml) the "Sequence" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetSequence();
                
                /**
                 * Sets the "Sequence" element
                 */
                void setSequence(java.math.BigDecimal sequence);
                
                /**
                 * Sets (as xml) the "Sequence" element
                 */
                void xsetSequence(tr.com.mkk.ksp.common.message.v0005.CRINumber sequence);
                
                /**
                 * An XML Nominal(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RedemptionTotalAmount$Nominal.
                 */
                public interface Nominal extends org.apache.xmlbeans.XmlDecimal
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Nominal.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("nominal8319elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Nominal) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML Ratio(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$RedemptionTotalAmount$Ratio.
                 */
                public interface Ratio extends org.apache.xmlbeans.XmlDecimal
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Ratio.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("ratio6b08elemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount.Ratio) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RedemptionTotalAmount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RequestCorrbankAccBalance(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface RequestCorrbankAccBalance extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RequestCorrbankAccBalance.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("requestcorrbankaccbalance64b2elemtype");
                
                /**
                 * Gets the "Message" element
                 */
                java.lang.String getMessage();
                
                /**
                 * Gets (as xml) the "Message" element
                 */
                org.apache.xmlbeans.XmlString xgetMessage();
                
                /**
                 * Sets the "Message" element
                 */
                void setMessage(java.lang.String message);
                
                /**
                 * Sets (as xml) the "Message" element
                 */
                void xsetMessage(org.apache.xmlbeans.XmlString message);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.RequestCorrbankAccBalance) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML EmtiaNotif(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface EmtiaNotif extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EmtiaNotif.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("emtianotif683celemtype");
                
                /**
                 * Gets the "Emtia" element
                 */
                java.lang.String getEmtia();
                
                /**
                 * Gets (as xml) the "Emtia" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia xgetEmtia();
                
                /**
                 * Sets the "Emtia" element
                 */
                void setEmtia(java.lang.String emtia);
                
                /**
                 * Sets (as xml) the "Emtia" element
                 */
                void xsetEmtia(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia emtia);
                
                /**
                 * Gets the "EmtiaDesc" element
                 */
                java.lang.String getEmtiaDesc();
                
                /**
                 * Gets (as xml) the "EmtiaDesc" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc xgetEmtiaDesc();
                
                /**
                 * Sets the "EmtiaDesc" element
                 */
                void setEmtiaDesc(java.lang.String emtiaDesc);
                
                /**
                 * Sets (as xml) the "EmtiaDesc" element
                 */
                void xsetEmtiaDesc(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc emtiaDesc);
                
                /**
                 * Gets the "OpStat" element
                 */
                java.lang.String getOpStat();
                
                /**
                 * Gets (as xml) the "OpStat" element
                 */
                tr.com.mkk.ksp.common.message.v0005.OperationType xgetOpStat();
                
                /**
                 * Sets the "OpStat" element
                 */
                void setOpStat(java.lang.String opStat);
                
                /**
                 * Sets (as xml) the "OpStat" element
                 */
                void xsetOpStat(tr.com.mkk.ksp.common.message.v0005.OperationType opStat);
                
                /**
                 * An XML Emtia(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$EmtiaNotif$Emtia.
                 */
                public interface Emtia extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Emtia.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("emtiad10celemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.Emtia) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML EmtiaDesc(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is an atomic type that is a restriction of tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument$Message$ReturnMessageBody$EmtiaNotif$EmtiaDesc.
                 */
                public interface EmtiaDesc extends org.apache.xmlbeans.XmlString
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EmtiaDesc.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("emtiadesc37bbelemtype");
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc newValue(java.lang.Object obj) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc) type.newValue( obj ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif.EmtiaDesc) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.EmtiaNotif) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML OPPRegistryNoNotification(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface OPPRegistryNoNotification extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OPPRegistryNoNotification.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("oppregistrynonotificationa898elemtype");
                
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
                 * Gets the "InvsNumber" element
                 */
                java.math.BigDecimal getInvsNumber();
                
                /**
                 * Gets (as xml) the "InvsNumber" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetInvsNumber();
                
                /**
                 * Sets the "InvsNumber" element
                 */
                void setInvsNumber(java.math.BigDecimal invsNumber);
                
                /**
                 * Sets (as xml) the "InvsNumber" element
                 */
                void xsetInvsNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber invsNumber);
                
                /**
                 * Gets the "AccountJointType" element
                 */
                java.lang.String getAccountJointType();
                
                /**
                 * Gets (as xml) the "AccountJointType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountJointType xgetAccountJointType();
                
                /**
                 * Sets the "AccountJointType" element
                 */
                void setAccountJointType(java.lang.String accountJointType);
                
                /**
                 * Sets (as xml) the "AccountJointType" element
                 */
                void xsetAccountJointType(tr.com.mkk.ksp.common.message.v0005.AccountJointType accountJointType);
                
                /**
                 * Gets the "ErrorCode" element
                 */
                java.lang.String getErrorCode();
                
                /**
                 * Gets (as xml) the "ErrorCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ErrorCode xgetErrorCode();
                
                /**
                 * Sets the "ErrorCode" element
                 */
                void setErrorCode(java.lang.String errorCode);
                
                /**
                 * Sets (as xml) the "ErrorCode" element
                 */
                void xsetErrorCode(tr.com.mkk.ksp.common.message.v0005.ErrorCode errorCode);
                
                /**
                 * Gets array of all "OPPAccountParticipants" elements
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants[] getOPPAccountParticipantsArray();
                
                /**
                 * Gets ith "OPPAccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants getOPPAccountParticipantsArray(int i);
                
                /**
                 * Returns number of "OPPAccountParticipants" element
                 */
                int sizeOfOPPAccountParticipantsArray();
                
                /**
                 * Sets array of all "OPPAccountParticipants" element
                 */
                void setOPPAccountParticipantsArray(tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants[] oppAccountParticipantsArray);
                
                /**
                 * Sets ith "OPPAccountParticipants" element
                 */
                void setOPPAccountParticipantsArray(int i, tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants oppAccountParticipants);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "OPPAccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants insertNewOPPAccountParticipants(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "OPPAccountParticipants" element
                 */
                tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants addNewOPPAccountParticipants();
                
                /**
                 * Removes the ith "OPPAccountParticipants" element
                 */
                void removeOPPAccountParticipants(int i);
                
                /**
                 * An XML OPPAccountParticipants(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface OPPAccountParticipants extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OPPAccountParticipants.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("oppaccountparticipantsa212elemtype");
                    
                    /**
                     * Gets the "RegNo" element
                     */
                    java.lang.String getRegNo();
                    
                    /**
                     * Gets (as xml) the "RegNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber xgetRegNo();
                    
                    /**
                     * Sets the "RegNo" element
                     */
                    void setRegNo(java.lang.String regNo);
                    
                    /**
                     * Sets (as xml) the "RegNo" element
                     */
                    void xsetRegNo(tr.com.mkk.ksp.common.message.v0005.CRIRegisterNumber regNo);
                    
                    /**
                     * Gets the "PartnershipRatio" element
                     */
                    java.math.BigDecimal getPartnershipRatio();
                    
                    /**
                     * Gets (as xml) the "PartnershipRatio" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio xgetPartnershipRatio();
                    
                    /**
                     * Sets the "PartnershipRatio" element
                     */
                    void setPartnershipRatio(java.math.BigDecimal partnershipRatio);
                    
                    /**
                     * Sets (as xml) the "PartnershipRatio" element
                     */
                    void xsetPartnershipRatio(tr.com.mkk.ksp.common.message.v0005.AccountPartnershipRatio partnershipRatio);
                    
                    /**
                     * Gets the "IdentityNo" element
                     */
                    java.lang.String getIdentityNo();
                    
                    /**
                     * Gets (as xml) the "IdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber xgetIdentityNo();
                    
                    /**
                     * True if has "IdentityNo" element
                     */
                    boolean isSetIdentityNo();
                    
                    /**
                     * Sets the "IdentityNo" element
                     */
                    void setIdentityNo(java.lang.String identityNo);
                    
                    /**
                     * Sets (as xml) the "IdentityNo" element
                     */
                    void xsetIdentityNo(tr.com.mkk.ksp.common.message.v0005.InvestorIdentityNumber identityNo);
                    
                    /**
                     * Unsets the "IdentityNo" element
                     */
                    void unsetIdentityNo();
                    
                    /**
                     * Gets the "TaxIdentityNo" element
                     */
                    java.lang.String getTaxIdentityNo();
                    
                    /**
                     * Gets (as xml) the "TaxIdentityNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TaxIdNumber xgetTaxIdentityNo();
                    
                    /**
                     * True if has "TaxIdentityNo" element
                     */
                    boolean isSetTaxIdentityNo();
                    
                    /**
                     * Sets the "TaxIdentityNo" element
                     */
                    void setTaxIdentityNo(java.lang.String taxIdentityNo);
                    
                    /**
                     * Sets (as xml) the "TaxIdentityNo" element
                     */
                    void xsetTaxIdentityNo(tr.com.mkk.ksp.common.message.v0005.TaxIdNumber taxIdentityNo);
                    
                    /**
                     * Unsets the "TaxIdentityNo" element
                     */
                    void unsetTaxIdentityNo();
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants newInstance() {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification.OPPAccountParticipants) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.OPPRegistryNoNotification) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML NparRepaymentCashEntry(@http://ksp.mkk.com.tr/notification/message/RRR/v0_005).
             *
             * This is a complex type.
             */
            public interface NparRepaymentCashEntry extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(NparRepaymentCashEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("nparrepaymentcashentry2eefelemtype");
                
                /**
                 * Gets the "EFTInquiryNo" element
                 */
                java.math.BigDecimal getEFTInquiryNo();
                
                /**
                 * Gets (as xml) the "EFTInquiryNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetEFTInquiryNo();
                
                /**
                 * Sets the "EFTInquiryNo" element
                 */
                void setEFTInquiryNo(java.math.BigDecimal eftInquiryNo);
                
                /**
                 * Sets (as xml) the "EFTInquiryNo" element
                 */
                void xsetEFTInquiryNo(tr.com.mkk.ksp.common.message.v0005.CRINumber eftInquiryNo);
                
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
                 * Gets the "Amount" element
                 */
                java.math.BigDecimal getAmount();
                
                /**
                 * Gets (as xml) the "Amount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.TLAmountType xgetAmount();
                
                /**
                 * Sets the "Amount" element
                 */
                void setAmount(java.math.BigDecimal amount);
                
                /**
                 * Sets (as xml) the "Amount" element
                 */
                void xsetAmount(tr.com.mkk.ksp.common.message.v0005.TLAmountType amount);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry newInstance() {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody.NparRepaymentCashEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody newInstance() {
                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message.ReturnMessageBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message newInstance() {
              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument.Message) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument newInstance() {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.notification.message.rrr.v0005.MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
