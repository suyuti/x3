/*
 * An XML document type.
 * Localname: SecurityTransferMessage
 * Namespace: http://ksp.mkk.com.tr/transfer/message/KT/v0_005
 * Java type: tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.transfer.message.kt.v0005;


/**
 * A document containing one SecurityTransferMessage(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005) element.
 *
 * This is a complex type.
 */
public interface SecurityTransferMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransferMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransfermessagea272doctype");
    
    /**
     * Gets the "SecurityTransferMessage" element
     */
    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage getSecurityTransferMessage();
    
    /**
     * Sets the "SecurityTransferMessage" element
     */
    void setSecurityTransferMessage(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage securityTransferMessage);
    
    /**
     * Appends and returns a new empty "SecurityTransferMessage" element
     */
    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage addNewSecurityTransferMessage();
    
    /**
     * An XML SecurityTransferMessage(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
     *
     * This is a complex type.
     */
    public interface SecurityTransferMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransferMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransfermessage4eeaelemtype");
        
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
         * Gets the "SecurityTransferBody" element
         */
        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody getSecurityTransferBody();
        
        /**
         * Sets the "SecurityTransferBody" element
         */
        void setSecurityTransferBody(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody securityTransferBody);
        
        /**
         * Appends and returns a new empty "SecurityTransferBody" element
         */
        tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody addNewSecurityTransferBody();
        
        /**
         * An XML SecurityTransferBody(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
         *
         * This is a complex type.
         */
        public interface SecurityTransferBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransferBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransferbodydc41elemtype");
            
            /**
             * Gets the "SecurityTransfer" element
             */
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer getSecurityTransfer();
            
            /**
             * True if has "SecurityTransfer" element
             */
            boolean isSetSecurityTransfer();
            
            /**
             * Sets the "SecurityTransfer" element
             */
            void setSecurityTransfer(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer securityTransfer);
            
            /**
             * Appends and returns a new empty "SecurityTransfer" element
             */
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer addNewSecurityTransfer();
            
            /**
             * Unsets the "SecurityTransfer" element
             */
            void unsetSecurityTransfer();
            
            /**
             * Gets the "MbrStrategy" element
             */
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy getMbrStrategy();
            
            /**
             * True if has "MbrStrategy" element
             */
            boolean isSetMbrStrategy();
            
            /**
             * Sets the "MbrStrategy" element
             */
            void setMbrStrategy(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy mbrStrategy);
            
            /**
             * Appends and returns a new empty "MbrStrategy" element
             */
            tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy addNewMbrStrategy();
            
            /**
             * Unsets the "MbrStrategy" element
             */
            void unsetMbrStrategy();
            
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
             * An XML SecurityTransfer(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
             *
             * This is a complex type.
             */
            public interface SecurityTransfer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitytransferf7c8elemtype");
                
                /**
                 * Gets array of all "TransferEntryCredit" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[] getTransferEntryCreditArray();
                
                /**
                 * Gets ith "TransferEntryCredit" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit getTransferEntryCreditArray(int i);
                
                /**
                 * Returns number of "TransferEntryCredit" element
                 */
                int sizeOfTransferEntryCreditArray();
                
                /**
                 * Sets array of all "TransferEntryCredit" element
                 */
                void setTransferEntryCreditArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit[] transferEntryCreditArray);
                
                /**
                 * Sets ith "TransferEntryCredit" element
                 */
                void setTransferEntryCreditArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit transferEntryCredit);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TransferEntryCredit" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit insertNewTransferEntryCredit(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TransferEntryCredit" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit addNewTransferEntryCredit();
                
                /**
                 * Removes the ith "TransferEntryCredit" element
                 */
                void removeTransferEntryCredit(int i);
                
                /**
                 * Gets array of all "TransferEntry" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[] getTransferEntryArray();
                
                /**
                 * Gets ith "TransferEntry" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry getTransferEntryArray(int i);
                
                /**
                 * Returns number of "TransferEntry" element
                 */
                int sizeOfTransferEntryArray();
                
                /**
                 * Sets array of all "TransferEntry" element
                 */
                void setTransferEntryArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry[] transferEntryArray);
                
                /**
                 * Sets ith "TransferEntry" element
                 */
                void setTransferEntryArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry transferEntry);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "TransferEntry" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry insertNewTransferEntry(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "TransferEntry" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry addNewTransferEntry();
                
                /**
                 * Removes the ith "TransferEntry" element
                 */
                void removeTransferEntry(int i);
                
                /**
                 * Gets array of all "ProcessTransfer" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[] getProcessTransferArray();
                
                /**
                 * Gets ith "ProcessTransfer" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer getProcessTransferArray(int i);
                
                /**
                 * Returns number of "ProcessTransfer" element
                 */
                int sizeOfProcessTransferArray();
                
                /**
                 * Sets array of all "ProcessTransfer" element
                 */
                void setProcessTransferArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer[] processTransferArray);
                
                /**
                 * Sets ith "ProcessTransfer" element
                 */
                void setProcessTransferArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer processTransfer);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "ProcessTransfer" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer insertNewProcessTransfer(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "ProcessTransfer" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer addNewProcessTransfer();
                
                /**
                 * Removes the ith "ProcessTransfer" element
                 */
                void removeProcessTransfer(int i);
                
                /**
                 * Gets array of all "CancelRequestOrder" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[] getCancelRequestOrderArray();
                
                /**
                 * Gets ith "CancelRequestOrder" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder getCancelRequestOrderArray(int i);
                
                /**
                 * Returns number of "CancelRequestOrder" element
                 */
                int sizeOfCancelRequestOrderArray();
                
                /**
                 * Sets array of all "CancelRequestOrder" element
                 */
                void setCancelRequestOrderArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder[] cancelRequestOrderArray);
                
                /**
                 * Sets ith "CancelRequestOrder" element
                 */
                void setCancelRequestOrderArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder cancelRequestOrder);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "CancelRequestOrder" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder insertNewCancelRequestOrder(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "CancelRequestOrder" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder addNewCancelRequestOrder();
                
                /**
                 * Removes the ith "CancelRequestOrder" element
                 */
                void removeCancelRequestOrder(int i);
                
                /**
                 * Gets the "ReceiveAccount" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount getReceiveAccount();
                
                /**
                 * True if has "ReceiveAccount" element
                 */
                boolean isSetReceiveAccount();
                
                /**
                 * Sets the "ReceiveAccount" element
                 */
                void setReceiveAccount(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount receiveAccount);
                
                /**
                 * Appends and returns a new empty "ReceiveAccount" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount addNewReceiveAccount();
                
                /**
                 * Unsets the "ReceiveAccount" element
                 */
                void unsetReceiveAccount();
                
                /**
                 * An XML TransferEntryCredit(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface TransferEntryCredit extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransferEntryCredit.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("transferentrycreditc8dcelemtype");
                    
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
                     * Gets the "ReasonCode" element
                     */
                    java.lang.String getReasonCode();
                    
                    /**
                     * Gets (as xml) the "ReasonCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode xgetReasonCode();
                    
                    /**
                     * True if has "ReasonCode" element
                     */
                    boolean isSetReasonCode();
                    
                    /**
                     * Sets the "ReasonCode" element
                     */
                    void setReasonCode(java.lang.String reasonCode);
                    
                    /**
                     * Sets (as xml) the "ReasonCode" element
                     */
                    void xsetReasonCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferReasonCode reasonCode);
                    
                    /**
                     * Unsets the "ReasonCode" element
                     */
                    void unsetReasonCode();
                    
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
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntryCredit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML TransferEntry(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface TransferEntry extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransferEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("transferentryf5d5elemtype");
                    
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
                     * Gets the "SendInvsRef" element
                     */
                    java.lang.String getSendInvsRef();
                    
                    /**
                     * Gets (as xml) the "SendInvsRef" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef xgetSendInvsRef();
                    
                    /**
                     * True if has "SendInvsRef" element
                     */
                    boolean isSetSendInvsRef();
                    
                    /**
                     * Sets the "SendInvsRef" element
                     */
                    void setSendInvsRef(java.lang.String sendInvsRef);
                    
                    /**
                     * Sets (as xml) the "SendInvsRef" element
                     */
                    void xsetSendInvsRef(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef sendInvsRef);
                    
                    /**
                     * Unsets the "SendInvsRef" element
                     */
                    void unsetSendInvsRef();
                    
                    /**
                     * Gets the "SendInvsRefKey" element
                     */
                    java.lang.String getSendInvsRefKey();
                    
                    /**
                     * Gets (as xml) the "SendInvsRefKey" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey xgetSendInvsRefKey();
                    
                    /**
                     * True if has "SendInvsRefKey" element
                     */
                    boolean isSetSendInvsRefKey();
                    
                    /**
                     * Sets the "SendInvsRefKey" element
                     */
                    void setSendInvsRefKey(java.lang.String sendInvsRefKey);
                    
                    /**
                     * Sets (as xml) the "SendInvsRefKey" element
                     */
                    void xsetSendInvsRefKey(tr.com.mkk.ksp.common.message.v0005.TransferInvestorReferenceKey sendInvsRefKey);
                    
                    /**
                     * Unsets the "SendInvsRefKey" element
                     */
                    void unsetSendInvsRefKey();
                    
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
                     * Gets the "RcvInstRef" element
                     */
                    java.lang.String getRcvInstRef();
                    
                    /**
                     * Gets (as xml) the "RcvInstRef" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef xgetRcvInstRef();
                    
                    /**
                     * True if has "RcvInstRef" element
                     */
                    boolean isSetRcvInstRef();
                    
                    /**
                     * Sets the "RcvInstRef" element
                     */
                    void setRcvInstRef(java.lang.String rcvInstRef);
                    
                    /**
                     * Sets (as xml) the "RcvInstRef" element
                     */
                    void xsetRcvInstRef(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef rcvInstRef);
                    
                    /**
                     * Unsets the "RcvInstRef" element
                     */
                    void unsetRcvInstRef();
                    
                    /**
                     * Gets the "RcvInvsAccNo" element
                     */
                    java.lang.String getRcvInvsAccNo();
                    
                    /**
                     * Gets (as xml) the "RcvInvsAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetRcvInvsAccNo();
                    
                    /**
                     * True if has "RcvInvsAccNo" element
                     */
                    boolean isSetRcvInvsAccNo();
                    
                    /**
                     * Sets the "RcvInvsAccNo" element
                     */
                    void setRcvInvsAccNo(java.lang.String rcvInvsAccNo);
                    
                    /**
                     * Sets (as xml) the "RcvInvsAccNo" element
                     */
                    void xsetRcvInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber rcvInvsAccNo);
                    
                    /**
                     * Unsets the "RcvInvsAccNo" element
                     */
                    void unsetRcvInvsAccNo();
                    
                    /**
                     * Gets the "RcvInvsSubAccNo" element
                     */
                    java.lang.String getRcvInvsSubAccNo();
                    
                    /**
                     * Gets (as xml) the "RcvInvsSubAccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetRcvInvsSubAccNo();
                    
                    /**
                     * True if has "RcvInvsSubAccNo" element
                     */
                    boolean isSetRcvInvsSubAccNo();
                    
                    /**
                     * Sets the "RcvInvsSubAccNo" element
                     */
                    void setRcvInvsSubAccNo(java.lang.String rcvInvsSubAccNo);
                    
                    /**
                     * Sets (as xml) the "RcvInvsSubAccNo" element
                     */
                    void xsetRcvInvsSubAccNo(tr.com.mkk.ksp.common.message.v0005.SubAccountCode rcvInvsSubAccNo);
                    
                    /**
                     * Unsets the "RcvInvsSubAccNo" element
                     */
                    void unsetRcvInvsSubAccNo();
                    
                    /**
                     * Gets the "RcvInvsName" element
                     */
                    java.lang.String getRcvInvsName();
                    
                    /**
                     * Gets (as xml) the "RcvInvsName" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsName();
                    
                    /**
                     * True if has "RcvInvsName" element
                     */
                    boolean isSetRcvInvsName();
                    
                    /**
                     * Sets the "RcvInvsName" element
                     */
                    void setRcvInvsName(java.lang.String rcvInvsName);
                    
                    /**
                     * Sets (as xml) the "RcvInvsName" element
                     */
                    void xsetRcvInvsName(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsName);
                    
                    /**
                     * Unsets the "RcvInvsName" element
                     */
                    void unsetRcvInvsName();
                    
                    /**
                     * Gets the "RcvInvsSurname" element
                     */
                    java.lang.String getRcvInvsSurname();
                    
                    /**
                     * Gets (as xml) the "RcvInvsSurname" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.InvestorName xgetRcvInvsSurname();
                    
                    /**
                     * True if has "RcvInvsSurname" element
                     */
                    boolean isSetRcvInvsSurname();
                    
                    /**
                     * Sets the "RcvInvsSurname" element
                     */
                    void setRcvInvsSurname(java.lang.String rcvInvsSurname);
                    
                    /**
                     * Sets (as xml) the "RcvInvsSurname" element
                     */
                    void xsetRcvInvsSurname(tr.com.mkk.ksp.common.message.v0005.InvestorName rcvInvsSurname);
                    
                    /**
                     * Unsets the "RcvInvsSurname" element
                     */
                    void unsetRcvInvsSurname();
                    
                    /**
                     * Gets the "RcvInvsTitle" element
                     */
                    java.lang.String getRcvInvsTitle();
                    
                    /**
                     * Gets (as xml) the "RcvInvsTitle" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle xgetRcvInvsTitle();
                    
                    /**
                     * True if has "RcvInvsTitle" element
                     */
                    boolean isSetRcvInvsTitle();
                    
                    /**
                     * Sets the "RcvInvsTitle" element
                     */
                    void setRcvInvsTitle(java.lang.String rcvInvsTitle);
                    
                    /**
                     * Sets (as xml) the "RcvInvsTitle" element
                     */
                    void xsetRcvInvsTitle(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle rcvInvsTitle);
                    
                    /**
                     * Unsets the "RcvInvsTitle" element
                     */
                    void unsetRcvInvsTitle();
                    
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
                     * Gets the "BlockageCode" element
                     */
                    java.lang.String getBlockageCode();
                    
                    /**
                     * Gets (as xml) the "BlockageCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode xgetBlockageCode();
                    
                    /**
                     * Sets the "BlockageCode" element
                     */
                    void setBlockageCode(java.lang.String blockageCode);
                    
                    /**
                     * Sets (as xml) the "BlockageCode" element
                     */
                    void xsetBlockageCode(tr.com.mkk.ksp.common.message.v0005.SecurityTransferBlockageCode blockageCode);
                    
                    /**
                     * Gets the "IsPieceBlockage" element
                     */
                    java.lang.String getIsPieceBlockage();
                    
                    /**
                     * Gets (as xml) the "IsPieceBlockage" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceBlockage();
                    
                    /**
                     * True if has "IsPieceBlockage" element
                     */
                    boolean isSetIsPieceBlockage();
                    
                    /**
                     * Sets the "IsPieceBlockage" element
                     */
                    void setIsPieceBlockage(java.lang.String isPieceBlockage);
                    
                    /**
                     * Sets (as xml) the "IsPieceBlockage" element
                     */
                    void xsetIsPieceBlockage(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceBlockage);
                    
                    /**
                     * Unsets the "IsPieceBlockage" element
                     */
                    void unsetIsPieceBlockage();
                    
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
                     * Gets the "IsPieceTransfer" element
                     */
                    java.lang.String getIsPieceTransfer();
                    
                    /**
                     * Gets (as xml) the "IsPieceTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsPieceTransfer();
                    
                    /**
                     * True if has "IsPieceTransfer" element
                     */
                    boolean isSetIsPieceTransfer();
                    
                    /**
                     * Sets the "IsPieceTransfer" element
                     */
                    void setIsPieceTransfer(java.lang.String isPieceTransfer);
                    
                    /**
                     * Sets (as xml) the "IsPieceTransfer" element
                     */
                    void xsetIsPieceTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isPieceTransfer);
                    
                    /**
                     * Unsets the "IsPieceTransfer" element
                     */
                    void unsetIsPieceTransfer();
                    
                    /**
                     * Gets the "IsGuaranteed" element
                     */
                    java.lang.String getIsGuaranteed();
                    
                    /**
                     * Gets (as xml) the "IsGuaranteed" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsGuaranteed();
                    
                    /**
                     * True if has "IsGuaranteed" element
                     */
                    boolean isSetIsGuaranteed();
                    
                    /**
                     * Sets the "IsGuaranteed" element
                     */
                    void setIsGuaranteed(java.lang.String isGuaranteed);
                    
                    /**
                     * Sets (as xml) the "IsGuaranteed" element
                     */
                    void xsetIsGuaranteed(tr.com.mkk.ksp.common.message.v0005.YesNo isGuaranteed);
                    
                    /**
                     * Unsets the "IsGuaranteed" element
                     */
                    void unsetIsGuaranteed();
                    
                    /**
                     * Gets the "IsImmediateOrder" element
                     */
                    java.lang.String getIsImmediateOrder();
                    
                    /**
                     * Gets (as xml) the "IsImmediateOrder" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsImmediateOrder();
                    
                    /**
                     * True if has "IsImmediateOrder" element
                     */
                    boolean isSetIsImmediateOrder();
                    
                    /**
                     * Sets the "IsImmediateOrder" element
                     */
                    void setIsImmediateOrder(java.lang.String isImmediateOrder);
                    
                    /**
                     * Sets (as xml) the "IsImmediateOrder" element
                     */
                    void xsetIsImmediateOrder(tr.com.mkk.ksp.common.message.v0005.YesNo isImmediateOrder);
                    
                    /**
                     * Unsets the "IsImmediateOrder" element
                     */
                    void unsetIsImmediateOrder();
                    
                    /**
                     * Gets the "Priority" element
                     */
                    int getPriority();
                    
                    /**
                     * Gets (as xml) the "Priority" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberPriority xgetPriority();
                    
                    /**
                     * Sets the "Priority" element
                     */
                    void setPriority(int priority);
                    
                    /**
                     * Sets (as xml) the "Priority" element
                     */
                    void xsetPriority(tr.com.mkk.ksp.common.message.v0005.MemberPriority priority);
                    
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
                     * An XML SendInvsRef(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$SendInvsRef.
                     */
                    public interface SendInvsRef extends tr.com.mkk.ksp.common.message.v0005.MessageReference
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SendInvsRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("sendinvsref7100elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef newInstance() {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.SendInvsRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML RcvInstRef(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$RcvInstRef.
                     */
                    public interface RcvInstRef extends tr.com.mkk.ksp.common.message.v0005.MessageReference
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvInstRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvinstrefce51elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef newInstance() {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInstRef) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * An XML RcvInvsTitle(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is an atomic type that is a restriction of tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument$SecurityTransferMessage$SecurityTransferBody$SecurityTransfer$TransferEntry$RcvInvsTitle.
                     */
                    public interface RcvInvsTitle extends tr.com.mkk.ksp.common.message.v0005.InvestorTitle
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvInvsTitle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvinvstitlecd88elemtype");
                      
                      /**
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle newValue(java.lang.Object obj) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle) type.newValue( obj ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle newInstance() {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry.RcvInvsTitle) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.TransferEntry) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ProcessTransfer(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ProcessTransfer extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProcessTransfer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("processtransfer4b42elemtype");
                    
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
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ProcessTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML CancelRequestOrder(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface CancelRequestOrder extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CancelRequestOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("cancelrequestordera2d3elemtype");
                    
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
                     * Gets the "IsCompletedPartCancel" element
                     */
                    java.lang.String getIsCompletedPartCancel();
                    
                    /**
                     * Gets (as xml) the "IsCompletedPartCancel" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCompletedPartCancel();
                    
                    /**
                     * Sets the "IsCompletedPartCancel" element
                     */
                    void setIsCompletedPartCancel(java.lang.String isCompletedPartCancel);
                    
                    /**
                     * Sets (as xml) the "IsCompletedPartCancel" element
                     */
                    void xsetIsCompletedPartCancel(tr.com.mkk.ksp.common.message.v0005.YesNo isCompletedPartCancel);
                    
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
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.CancelRequestOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML ReceiveAccount(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface ReceiveAccount extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReceiveAccount.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("receiveaccountd682elemtype");
                    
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
                     * Gets the "TotalAccountNumber" element
                     */
                    java.math.BigDecimal getTotalAccountNumber();
                    
                    /**
                     * Gets (as xml) the "TotalAccountNumber" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.CRINumber xgetTotalAccountNumber();
                    
                    /**
                     * Sets the "TotalAccountNumber" element
                     */
                    void setTotalAccountNumber(java.math.BigDecimal totalAccountNumber);
                    
                    /**
                     * Sets (as xml) the "TotalAccountNumber" element
                     */
                    void xsetTotalAccountNumber(tr.com.mkk.ksp.common.message.v0005.CRINumber totalAccountNumber);
                    
                    /**
                     * Gets array of all "RcvAccountOrder" elements
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[] getRcvAccountOrderArray();
                    
                    /**
                     * Gets ith "RcvAccountOrder" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder getRcvAccountOrderArray(int i);
                    
                    /**
                     * Returns number of "RcvAccountOrder" element
                     */
                    int sizeOfRcvAccountOrderArray();
                    
                    /**
                     * Sets array of all "RcvAccountOrder" element
                     */
                    void setRcvAccountOrderArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder[] rcvAccountOrderArray);
                    
                    /**
                     * Sets ith "RcvAccountOrder" element
                     */
                    void setRcvAccountOrderArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder rcvAccountOrder);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "RcvAccountOrder" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder insertNewRcvAccountOrder(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "RcvAccountOrder" element
                     */
                    tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder addNewRcvAccountOrder();
                    
                    /**
                     * Removes the ith "RcvAccountOrder" element
                     */
                    void removeRcvAccountOrder(int i);
                    
                    /**
                     * An XML RcvAccountOrder(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                     *
                     * This is a complex type.
                     */
                    public interface RcvAccountOrder extends org.apache.xmlbeans.XmlObject
                    {
                      public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RcvAccountOrder.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("rcvaccountorderd8f4elemtype");
                      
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
                       * A factory class with static methods for creating instances
                       * of this type.
                       */
                      
                      public static final class Factory
                      {
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder newInstance() {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                        
                        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder newInstance(org.apache.xmlbeans.XmlOptions options) {
                          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount.RcvAccountOrder) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                        
                        private Factory() { } // No instance of this class allowed
                      }
                    }
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer.ReceiveAccount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer newInstance() {
                      return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.SecurityTransfer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MbrStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
             *
             * This is a complex type.
             */
            public interface MbrStrategy extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MbrStrategy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("mbrstrategy5a9delemtype");
                
                /**
                 * Gets array of all "UserSecurityLimitDetails" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[] getUserSecurityLimitDetailsArray();
                
                /**
                 * Gets ith "UserSecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails getUserSecurityLimitDetailsArray(int i);
                
                /**
                 * Returns number of "UserSecurityLimitDetails" element
                 */
                int sizeOfUserSecurityLimitDetailsArray();
                
                /**
                 * Sets array of all "UserSecurityLimitDetails" element
                 */
                void setUserSecurityLimitDetailsArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails[] userSecurityLimitDetailsArray);
                
                /**
                 * Sets ith "UserSecurityLimitDetails" element
                 */
                void setUserSecurityLimitDetailsArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails userSecurityLimitDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UserSecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails insertNewUserSecurityLimitDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UserSecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails addNewUserSecurityLimitDetails();
                
                /**
                 * Removes the ith "UserSecurityLimitDetails" element
                 */
                void removeUserSecurityLimitDetails(int i);
                
                /**
                 * Gets array of all "UserInstructionStrategy" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[] getUserInstructionStrategyArray();
                
                /**
                 * Gets ith "UserInstructionStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy getUserInstructionStrategyArray(int i);
                
                /**
                 * Returns number of "UserInstructionStrategy" element
                 */
                int sizeOfUserInstructionStrategyArray();
                
                /**
                 * Sets array of all "UserInstructionStrategy" element
                 */
                void setUserInstructionStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy[] userInstructionStrategyArray);
                
                /**
                 * Sets ith "UserInstructionStrategy" element
                 */
                void setUserInstructionStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy userInstructionStrategy);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "UserInstructionStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy insertNewUserInstructionStrategy(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "UserInstructionStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy addNewUserInstructionStrategy();
                
                /**
                 * Removes the ith "UserInstructionStrategy" element
                 */
                void removeUserInstructionStrategy(int i);
                
                /**
                 * Gets array of all "InvestorStrategy" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[] getInvestorStrategyArray();
                
                /**
                 * Gets ith "InvestorStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy getInvestorStrategyArray(int i);
                
                /**
                 * Returns number of "InvestorStrategy" element
                 */
                int sizeOfInvestorStrategyArray();
                
                /**
                 * Sets array of all "InvestorStrategy" element
                 */
                void setInvestorStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy[] investorStrategyArray);
                
                /**
                 * Sets ith "InvestorStrategy" element
                 */
                void setInvestorStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy investorStrategy);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "InvestorStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy insertNewInvestorStrategy(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "InvestorStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy addNewInvestorStrategy();
                
                /**
                 * Removes the ith "InvestorStrategy" element
                 */
                void removeInvestorStrategy(int i);
                
                /**
                 * Gets array of all "MemberStrategy" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[] getMemberStrategyArray();
                
                /**
                 * Gets ith "MemberStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy getMemberStrategyArray(int i);
                
                /**
                 * Returns number of "MemberStrategy" element
                 */
                int sizeOfMemberStrategyArray();
                
                /**
                 * Sets array of all "MemberStrategy" element
                 */
                void setMemberStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy[] memberStrategyArray);
                
                /**
                 * Sets ith "MemberStrategy" element
                 */
                void setMemberStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy memberStrategy);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "MemberStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy insertNewMemberStrategy(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "MemberStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy addNewMemberStrategy();
                
                /**
                 * Removes the ith "MemberStrategy" element
                 */
                void removeMemberStrategy(int i);
                
                /**
                 * Gets array of all "SecurityLimitDetails" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[] getSecurityLimitDetailsArray();
                
                /**
                 * Gets ith "SecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails getSecurityLimitDetailsArray(int i);
                
                /**
                 * Returns number of "SecurityLimitDetails" element
                 */
                int sizeOfSecurityLimitDetailsArray();
                
                /**
                 * Sets array of all "SecurityLimitDetails" element
                 */
                void setSecurityLimitDetailsArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails[] securityLimitDetailsArray);
                
                /**
                 * Sets ith "SecurityLimitDetails" element
                 */
                void setSecurityLimitDetailsArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails securityLimitDetails);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "SecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails insertNewSecurityLimitDetails(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "SecurityLimitDetails" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails addNewSecurityLimitDetails();
                
                /**
                 * Removes the ith "SecurityLimitDetails" element
                 */
                void removeSecurityLimitDetails(int i);
                
                /**
                 * Gets array of all "AkSkOtoTransStrategy" elements
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[] getAkSkOtoTransStrategyArray();
                
                /**
                 * Gets ith "AkSkOtoTransStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy getAkSkOtoTransStrategyArray(int i);
                
                /**
                 * Returns number of "AkSkOtoTransStrategy" element
                 */
                int sizeOfAkSkOtoTransStrategyArray();
                
                /**
                 * Sets array of all "AkSkOtoTransStrategy" element
                 */
                void setAkSkOtoTransStrategyArray(tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy[] akSkOtoTransStrategyArray);
                
                /**
                 * Sets ith "AkSkOtoTransStrategy" element
                 */
                void setAkSkOtoTransStrategyArray(int i, tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy akSkOtoTransStrategy);
                
                /**
                 * Inserts and returns a new empty value (as xml) as the ith "AkSkOtoTransStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy insertNewAkSkOtoTransStrategy(int i);
                
                /**
                 * Appends and returns a new empty value (as xml) as the last "AkSkOtoTransStrategy" element
                 */
                tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy addNewAkSkOtoTransStrategy();
                
                /**
                 * Removes the ith "AkSkOtoTransStrategy" element
                 */
                void removeAkSkOtoTransStrategy(int i);
                
                /**
                 * An XML UserSecurityLimitDetails(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface UserSecurityLimitDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UserSecurityLimitDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("usersecuritylimitdetailse3abelemtype");
                    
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
                     * Gets the "UserCode" element
                     */
                    java.lang.String getUserCode();
                    
                    /**
                     * Gets (as xml) the "UserCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.UserType xgetUserCode();
                    
                    /**
                     * Sets the "UserCode" element
                     */
                    void setUserCode(java.lang.String userCode);
                    
                    /**
                     * Sets (as xml) the "UserCode" element
                     */
                    void xsetUserCode(tr.com.mkk.ksp.common.message.v0005.UserType userCode);
                    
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
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserSecurityLimitDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML UserInstructionStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface UserInstructionStrategy extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UserInstructionStrategy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("userinstructionstrategy7cbfelemtype");
                    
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
                     * Gets the "Type" element
                     */
                    java.lang.String getType();
                    
                    /**
                     * Gets (as xml) the "Type" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MessageTypeCode xgetType();
                    
                    /**
                     * Sets the "Type" element
                     */
                    void setType(java.lang.String type);
                    
                    /**
                     * Sets (as xml) the "Type" element
                     */
                    void xsetType(tr.com.mkk.ksp.common.message.v0005.MessageTypeCode type);
                    
                    /**
                     * Gets the "Function" element
                     */
                    java.lang.String getFunction();
                    
                    /**
                     * Gets (as xml) the "Function" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode xgetFunction();
                    
                    /**
                     * Sets the "Function" element
                     */
                    void setFunction(java.lang.String function);
                    
                    /**
                     * Sets (as xml) the "Function" element
                     */
                    void xsetFunction(tr.com.mkk.ksp.common.message.v0005.MessagePurposeCode function);
                    
                    /**
                     * Gets the "UserCode" element
                     */
                    java.lang.String getUserCode();
                    
                    /**
                     * Gets (as xml) the "UserCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.UserType xgetUserCode();
                    
                    /**
                     * Sets the "UserCode" element
                     */
                    void setUserCode(java.lang.String userCode);
                    
                    /**
                     * Sets (as xml) the "UserCode" element
                     */
                    void xsetUserCode(tr.com.mkk.ksp.common.message.v0005.UserType userCode);
                    
                    /**
                     * Gets array of all "ForMember" elements
                     */
                    java.lang.String[] getForMemberArray();
                    
                    /**
                     * Gets ith "ForMember" element
                     */
                    java.lang.String getForMemberArray(int i);
                    
                    /**
                     * Gets (as xml) array of all "ForMember" elements
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode[] xgetForMemberArray();
                    
                    /**
                     * Gets (as xml) ith "ForMember" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMemberArray(int i);
                    
                    /**
                     * Returns number of "ForMember" element
                     */
                    int sizeOfForMemberArray();
                    
                    /**
                     * Sets array of all "ForMember" element
                     */
                    void setForMemberArray(java.lang.String[] forMemberArray);
                    
                    /**
                     * Sets ith "ForMember" element
                     */
                    void setForMemberArray(int i, java.lang.String forMember);
                    
                    /**
                     * Sets (as xml) array of all "ForMember" element
                     */
                    void xsetForMemberArray(tr.com.mkk.ksp.common.message.v0005.MemberCode[] forMemberArray);
                    
                    /**
                     * Sets (as xml) ith "ForMember" element
                     */
                    void xsetForMemberArray(int i, tr.com.mkk.ksp.common.message.v0005.MemberCode forMember);
                    
                    /**
                     * Inserts the value as the ith "ForMember" element
                     */
                    void insertForMember(int i, java.lang.String forMember);
                    
                    /**
                     * Appends the value as the last "ForMember" element
                     */
                    void addForMember(java.lang.String forMember);
                    
                    /**
                     * Inserts and returns a new empty value (as xml) as the ith "ForMember" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode insertNewForMember(int i);
                    
                    /**
                     * Appends and returns a new empty value (as xml) as the last "ForMember" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode addNewForMember();
                    
                    /**
                     * Removes the ith "ForMember" element
                     */
                    void removeForMember(int i);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.UserInstructionStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML InvestorStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface InvestorStrategy extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InvestorStrategy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("investorstrategy46c4elemtype");
                    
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
                     * Gets the "AccNo" element
                     */
                    java.lang.String getAccNo();
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccNo();
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    void setAccNo(java.lang.String accNo);
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.InvestorStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML MemberStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface MemberStrategy extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MemberStrategy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("memberstrategy3e46elemtype");
                    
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
                     * Gets the "ForInstCode" element
                     */
                    java.lang.String getForInstCode();
                    
                    /**
                     * Gets (as xml) the "ForInstCode" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForInstCode();
                    
                    /**
                     * Sets the "ForInstCode" element
                     */
                    void setForInstCode(java.lang.String forInstCode);
                    
                    /**
                     * Sets (as xml) the "ForInstCode" element
                     */
                    void xsetForInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode forInstCode);
                    
                    /**
                     * Gets the "IsDirectTransfer" element
                     */
                    java.lang.String getIsDirectTransfer();
                    
                    /**
                     * Gets (as xml) the "IsDirectTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsDirectTransfer();
                    
                    /**
                     * Sets the "IsDirectTransfer" element
                     */
                    void setIsDirectTransfer(java.lang.String isDirectTransfer);
                    
                    /**
                     * Sets (as xml) the "IsDirectTransfer" element
                     */
                    void xsetIsDirectTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isDirectTransfer);
                    
                    /**
                     * Gets the "DirectTransferStrategy" element
                     */
                    java.lang.String getDirectTransferStrategy();
                    
                    /**
                     * Gets (as xml) the "DirectTransferStrategy" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TransferStrategyType xgetDirectTransferStrategy();
                    
                    /**
                     * Sets the "DirectTransferStrategy" element
                     */
                    void setDirectTransferStrategy(java.lang.String directTransferStrategy);
                    
                    /**
                     * Sets (as xml) the "DirectTransferStrategy" element
                     */
                    void xsetDirectTransferStrategy(tr.com.mkk.ksp.common.message.v0005.TransferStrategyType directTransferStrategy);
                    
                    /**
                     * Gets the "IsCounterAppTransfer" element
                     */
                    java.lang.String getIsCounterAppTransfer();
                    
                    /**
                     * Gets (as xml) the "IsCounterAppTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCounterAppTransfer();
                    
                    /**
                     * Sets the "IsCounterAppTransfer" element
                     */
                    void setIsCounterAppTransfer(java.lang.String isCounterAppTransfer);
                    
                    /**
                     * Sets (as xml) the "IsCounterAppTransfer" element
                     */
                    void xsetIsCounterAppTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isCounterAppTransfer);
                    
                    /**
                     * Gets the "CounterAppTransferStrategy" element
                     */
                    java.lang.String getCounterAppTransferStrategy();
                    
                    /**
                     * Gets (as xml) the "CounterAppTransferStrategy" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.TransferStrategyType xgetCounterAppTransferStrategy();
                    
                    /**
                     * Sets the "CounterAppTransferStrategy" element
                     */
                    void setCounterAppTransferStrategy(java.lang.String counterAppTransferStrategy);
                    
                    /**
                     * Sets (as xml) the "CounterAppTransferStrategy" element
                     */
                    void xsetCounterAppTransferStrategy(tr.com.mkk.ksp.common.message.v0005.TransferStrategyType counterAppTransferStrategy);
                    
                    /**
                     * Gets the "IsCounterEnteredTransfer" element
                     */
                    java.lang.String getIsCounterEnteredTransfer();
                    
                    /**
                     * Gets (as xml) the "IsCounterEnteredTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCounterEnteredTransfer();
                    
                    /**
                     * Sets the "IsCounterEnteredTransfer" element
                     */
                    void setIsCounterEnteredTransfer(java.lang.String isCounterEnteredTransfer);
                    
                    /**
                     * Sets (as xml) the "IsCounterEnteredTransfer" element
                     */
                    void xsetIsCounterEnteredTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isCounterEnteredTransfer);
                    
                    /**
                     * Gets the "IsMixedTransfer" element
                     */
                    java.lang.String getIsMixedTransfer();
                    
                    /**
                     * Gets (as xml) the "IsMixedTransfer" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsMixedTransfer();
                    
                    /**
                     * Sets the "IsMixedTransfer" element
                     */
                    void setIsMixedTransfer(java.lang.String isMixedTransfer);
                    
                    /**
                     * Sets (as xml) the "IsMixedTransfer" element
                     */
                    void xsetIsMixedTransfer(tr.com.mkk.ksp.common.message.v0005.YesNo isMixedTransfer);
                    
                    /**
                     * Gets the "IsCustomerInfoDisplay" element
                     */
                    java.lang.String getIsCustomerInfoDisplay();
                    
                    /**
                     * Gets (as xml) the "IsCustomerInfoDisplay" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.YesNo xgetIsCustomerInfoDisplay();
                    
                    /**
                     * Sets the "IsCustomerInfoDisplay" element
                     */
                    void setIsCustomerInfoDisplay(java.lang.String isCustomerInfoDisplay);
                    
                    /**
                     * Sets (as xml) the "IsCustomerInfoDisplay" element
                     */
                    void xsetIsCustomerInfoDisplay(tr.com.mkk.ksp.common.message.v0005.YesNo isCustomerInfoDisplay);
                    
                    /**
                     * Gets the "DailyTransactionLimit" element
                     */
                    java.math.BigDecimal getDailyTransactionLimit();
                    
                    /**
                     * Gets (as xml) the "DailyTransactionLimit" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AmountType xgetDailyTransactionLimit();
                    
                    /**
                     * Sets the "DailyTransactionLimit" element
                     */
                    void setDailyTransactionLimit(java.math.BigDecimal dailyTransactionLimit);
                    
                    /**
                     * Sets (as xml) the "DailyTransactionLimit" element
                     */
                    void xsetDailyTransactionLimit(tr.com.mkk.ksp.common.message.v0005.AmountType dailyTransactionLimit);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.MemberStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML SecurityLimitDetails(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface SecurityLimitDetails extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecurityLimitDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("securitylimitdetailsad00elemtype");
                    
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
                     * Gets the "ForMember" element
                     */
                    java.lang.String getForMember();
                    
                    /**
                     * Gets (as xml) the "ForMember" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.MemberCode xgetForMember();
                    
                    /**
                     * Sets the "ForMember" element
                     */
                    void setForMember(java.lang.String forMember);
                    
                    /**
                     * Sets (as xml) the "ForMember" element
                     */
                    void xsetForMember(tr.com.mkk.ksp.common.message.v0005.MemberCode forMember);
                    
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
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.SecurityLimitDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * An XML AkSkOtoTransStrategy(@http://ksp.mkk.com.tr/transfer/message/KT/v0_005).
                 *
                 * This is a complex type.
                 */
                public interface AkSkOtoTransStrategy extends org.apache.xmlbeans.XmlObject
                {
                    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                      org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AkSkOtoTransStrategy.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("akskototransstrategy780celemtype");
                    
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
                     * Gets the "AccNo" element
                     */
                    java.lang.String getAccNo();
                    
                    /**
                     * Gets (as xml) the "AccNo" element
                     */
                    tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetAccNo();
                    
                    /**
                     * Sets the "AccNo" element
                     */
                    void setAccNo(java.lang.String accNo);
                    
                    /**
                     * Sets (as xml) the "AccNo" element
                     */
                    void xsetAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber accNo);
                    
                    /**
                     * A factory class with static methods for creating instances
                     * of this type.
                     */
                    
                    public static final class Factory
                    {
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy newInstance() {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                      
                      public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy newInstance(org.apache.xmlbeans.XmlOptions options) {
                        return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy.AkSkOtoTransStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                      
                      private Factory() { } // No instance of this class allowed
                    }
                }
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy newInstance() {
                      return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody.MbrStrategy) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody newInstance() {
                  return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage.SecurityTransferBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage newInstance() {
              return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument.SecurityTransferMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument newInstance() {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.transfer.message.kt.v0005.SecurityTransferMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
