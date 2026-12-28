/*
 * An XML document type.
 * Localname: LoanMessage
 * Namespace: http://ksp.mkk.com.tr/ohsp/message/OD/v0_005
 * Java type: tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument
 *
 * Automatically generated - do not modify.
 */
package tr.com.mkk.ksp.ohsp.message.od.v0005;


/**
 * A document containing one LoanMessage(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005) element.
 *
 * This is a complex type.
 */
public interface LoanMessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanMessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("loanmessage7076doctype");
    
    /**
     * Gets the "LoanMessage" element
     */
    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage getLoanMessage();
    
    /**
     * Sets the "LoanMessage" element
     */
    void setLoanMessage(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage loanMessage);
    
    /**
     * Appends and returns a new empty "LoanMessage" element
     */
    tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage addNewLoanMessage();
    
    /**
     * An XML LoanMessage(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
     *
     * This is a complex type.
     */
    public interface LoanMessage extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanMessage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("loanmessage5553elemtype");
        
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
         * Gets the "LoanBody" element
         */
        tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody getLoanBody();
        
        /**
         * Sets the "LoanBody" element
         */
        void setLoanBody(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody loanBody);
        
        /**
         * Appends and returns a new empty "LoanBody" element
         */
        tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody addNewLoanBody();
        
        /**
         * An XML LoanBody(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
         *
         * This is a complex type.
         */
        public interface LoanBody extends org.apache.xmlbeans.XmlObject
        {
            public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanBody.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("loanbody71a5elemtype");
            
            /**
             * Gets array of all "MakeContract" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[] getMakeContractArray();
            
            /**
             * Gets ith "MakeContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract getMakeContractArray(int i);
            
            /**
             * Returns number of "MakeContract" element
             */
            int sizeOfMakeContractArray();
            
            /**
             * Sets array of all "MakeContract" element
             */
            void setMakeContractArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract[] makeContractArray);
            
            /**
             * Sets ith "MakeContract" element
             */
            void setMakeContractArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract makeContract);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MakeContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract insertNewMakeContract(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MakeContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract addNewMakeContract();
            
            /**
             * Removes the ith "MakeContract" element
             */
            void removeMakeContract(int i);
            
            /**
             * Gets array of all "PreOffer" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[] getPreOfferArray();
            
            /**
             * Gets ith "PreOffer" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer getPreOfferArray(int i);
            
            /**
             * Returns number of "PreOffer" element
             */
            int sizeOfPreOfferArray();
            
            /**
             * Sets array of all "PreOffer" element
             */
            void setPreOfferArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer[] preOfferArray);
            
            /**
             * Sets ith "PreOffer" element
             */
            void setPreOfferArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer preOffer);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreOffer" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer insertNewPreOffer(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreOffer" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer addNewPreOffer();
            
            /**
             * Removes the ith "PreOffer" element
             */
            void removePreOffer(int i);
            
            /**
             * Gets array of all "MakeContractClose" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[] getMakeContractCloseArray();
            
            /**
             * Gets ith "MakeContractClose" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose getMakeContractCloseArray(int i);
            
            /**
             * Returns number of "MakeContractClose" element
             */
            int sizeOfMakeContractCloseArray();
            
            /**
             * Sets array of all "MakeContractClose" element
             */
            void setMakeContractCloseArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose[] makeContractCloseArray);
            
            /**
             * Sets ith "MakeContractClose" element
             */
            void setMakeContractCloseArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose makeContractClose);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "MakeContractClose" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose insertNewMakeContractClose(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "MakeContractClose" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose addNewMakeContractClose();
            
            /**
             * Removes the ith "MakeContractClose" element
             */
            void removeMakeContractClose(int i);
            
            /**
             * Gets array of all "PreDemandControl" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[] getPreDemandControlArray();
            
            /**
             * Gets ith "PreDemandControl" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl getPreDemandControlArray(int i);
            
            /**
             * Returns number of "PreDemandControl" element
             */
            int sizeOfPreDemandControlArray();
            
            /**
             * Sets array of all "PreDemandControl" element
             */
            void setPreDemandControlArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl[] preDemandControlArray);
            
            /**
             * Sets ith "PreDemandControl" element
             */
            void setPreDemandControlArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl preDemandControl);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreDemandControl" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl insertNewPreDemandControl(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreDemandControl" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl addNewPreDemandControl();
            
            /**
             * Removes the ith "PreDemandControl" element
             */
            void removePreDemandControl(int i);
            
            /**
             * Gets array of all "ContractIncreaseCancel" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[] getContractIncreaseCancelArray();
            
            /**
             * Gets ith "ContractIncreaseCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel getContractIncreaseCancelArray(int i);
            
            /**
             * Returns number of "ContractIncreaseCancel" element
             */
            int sizeOfContractIncreaseCancelArray();
            
            /**
             * Sets array of all "ContractIncreaseCancel" element
             */
            void setContractIncreaseCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel[] contractIncreaseCancelArray);
            
            /**
             * Sets ith "ContractIncreaseCancel" element
             */
            void setContractIncreaseCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel contractIncreaseCancel);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractIncreaseCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel insertNewContractIncreaseCancel(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractIncreaseCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel addNewContractIncreaseCancel();
            
            /**
             * Removes the ith "ContractIncreaseCancel" element
             */
            void removeContractIncreaseCancel(int i);
            
            /**
             * Gets array of all "ContractIncrease" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[] getContractIncreaseArray();
            
            /**
             * Gets ith "ContractIncrease" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease getContractIncreaseArray(int i);
            
            /**
             * Returns number of "ContractIncrease" element
             */
            int sizeOfContractIncreaseArray();
            
            /**
             * Sets array of all "ContractIncrease" element
             */
            void setContractIncreaseArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease[] contractIncreaseArray);
            
            /**
             * Sets ith "ContractIncrease" element
             */
            void setContractIncreaseArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease contractIncrease);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractIncrease" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease insertNewContractIncrease(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractIncrease" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease addNewContractIncrease();
            
            /**
             * Removes the ith "ContractIncrease" element
             */
            void removeContractIncrease(int i);
            
            /**
             * Gets array of all "PreOfferCancel" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[] getPreOfferCancelArray();
            
            /**
             * Gets ith "PreOfferCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel getPreOfferCancelArray(int i);
            
            /**
             * Returns number of "PreOfferCancel" element
             */
            int sizeOfPreOfferCancelArray();
            
            /**
             * Sets array of all "PreOfferCancel" element
             */
            void setPreOfferCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel[] preOfferCancelArray);
            
            /**
             * Sets ith "PreOfferCancel" element
             */
            void setPreOfferCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel preOfferCancel);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "PreOfferCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel insertNewPreOfferCancel(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "PreOfferCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel addNewPreOfferCancel();
            
            /**
             * Removes the ith "PreOfferCancel" element
             */
            void removePreOfferCancel(int i);
            
            /**
             * Gets array of all "ContractCancel" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[] getContractCancelArray();
            
            /**
             * Gets ith "ContractCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel getContractCancelArray(int i);
            
            /**
             * Returns number of "ContractCancel" element
             */
            int sizeOfContractCancelArray();
            
            /**
             * Sets array of all "ContractCancel" element
             */
            void setContractCancelArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel[] contractCancelArray);
            
            /**
             * Sets ith "ContractCancel" element
             */
            void setContractCancelArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel contractCancel);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "ContractCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel insertNewContractCancel(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "ContractCancel" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel addNewContractCancel();
            
            /**
             * Removes the ith "ContractCancel" element
             */
            void removeContractCancel(int i);
            
            /**
             * Gets array of all "AccountRegistryInfos" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[] getAccountRegistryInfosArray();
            
            /**
             * Gets ith "AccountRegistryInfos" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos getAccountRegistryInfosArray(int i);
            
            /**
             * Returns number of "AccountRegistryInfos" element
             */
            int sizeOfAccountRegistryInfosArray();
            
            /**
             * Sets array of all "AccountRegistryInfos" element
             */
            void setAccountRegistryInfosArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos[] accountRegistryInfosArray);
            
            /**
             * Sets ith "AccountRegistryInfos" element
             */
            void setAccountRegistryInfosArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos accountRegistryInfos);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "AccountRegistryInfos" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos insertNewAccountRegistryInfos(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "AccountRegistryInfos" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos addNewAccountRegistryInfos();
            
            /**
             * Removes the ith "AccountRegistryInfos" element
             */
            void removeAccountRegistryInfos(int i);
            
            /**
             * Gets array of all "RenewalContract" elements
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[] getRenewalContractArray();
            
            /**
             * Gets ith "RenewalContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract getRenewalContractArray(int i);
            
            /**
             * Returns number of "RenewalContract" element
             */
            int sizeOfRenewalContractArray();
            
            /**
             * Sets array of all "RenewalContract" element
             */
            void setRenewalContractArray(tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract[] renewalContractArray);
            
            /**
             * Sets ith "RenewalContract" element
             */
            void setRenewalContractArray(int i, tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract renewalContract);
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "RenewalContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract insertNewRenewalContract(int i);
            
            /**
             * Appends and returns a new empty value (as xml) as the last "RenewalContract" element
             */
            tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract addNewRenewalContract();
            
            /**
             * Removes the ith "RenewalContract" element
             */
            void removeRenewalContract(int i);
            
            /**
             * An XML MakeContract(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface MakeContract extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeContract.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makecontractf181elemtype");
                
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
                 * Gets the "OrderType" element
                 */
                java.lang.String getOrderType();
                
                /**
                 * Gets (as xml) the "OrderType" element
                 */
                tr.com.mkk.ksp.common.message.v0005.OrderType xgetOrderType();
                
                /**
                 * Sets the "OrderType" element
                 */
                void setOrderType(java.lang.String orderType);
                
                /**
                 * Sets (as xml) the "OrderType" element
                 */
                void xsetOrderType(tr.com.mkk.ksp.common.message.v0005.OrderType orderType);
                
                /**
                 * Gets the "ContractDate" element
                 */
                java.lang.String getContractDate();
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate();
                
                /**
                 * True if has "ContractDate" element
                 */
                boolean isSetContractDate();
                
                /**
                 * Sets the "ContractDate" element
                 */
                void setContractDate(java.lang.String contractDate);
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate);
                
                /**
                 * Unsets the "ContractDate" element
                 */
                void unsetContractDate();
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * True if has "ContractNo" element
                 */
                boolean isSetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
                /**
                 * Unsets the "ContractNo" element
                 */
                void unsetContractNo();
                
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
                 * Gets the "LendInstCode" element
                 */
                java.lang.String getLendInstCode();
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode();
                
                /**
                 * True if has "LendInstCode" element
                 */
                boolean isSetLendInstCode();
                
                /**
                 * Sets the "LendInstCode" element
                 */
                void setLendInstCode(java.lang.String lendInstCode);
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode);
                
                /**
                 * Unsets the "LendInstCode" element
                 */
                void unsetLendInstCode();
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                java.lang.String getLendInvsAccNo();
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo();
                
                /**
                 * True if has "LendInvsAccNo" element
                 */
                boolean isSetLendInvsAccNo();
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                void setLendInvsAccNo(java.lang.String lendInvsAccNo);
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo);
                
                /**
                 * Unsets the "LendInvsAccNo" element
                 */
                void unsetLendInvsAccNo();
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                java.lang.String getBorrowInstCode();
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode();
                
                /**
                 * True if has "BorrowInstCode" element
                 */
                boolean isSetBorrowInstCode();
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                void setBorrowInstCode(java.lang.String borrowInstCode);
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode);
                
                /**
                 * Unsets the "BorrowInstCode" element
                 */
                void unsetBorrowInstCode();
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                java.lang.String getBorrowInvsAccNo();
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo();
                
                /**
                 * True if has "BorrowInvsAccNo" element
                 */
                boolean isSetBorrowInvsAccNo();
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo);
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo);
                
                /**
                 * Unsets the "BorrowInvsAccNo" element
                 */
                void unsetBorrowInvsAccNo();
                
                /**
                 * Gets the "InvsAccType" element
                 */
                java.lang.String getInvsAccType();
                
                /**
                 * Gets (as xml) the "InvsAccType" element
                 */
                tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetInvsAccType();
                
                /**
                 * True if has "InvsAccType" element
                 */
                boolean isSetInvsAccType();
                
                /**
                 * Sets the "InvsAccType" element
                 */
                void setInvsAccType(java.lang.String invsAccType);
                
                /**
                 * Sets (as xml) the "InvsAccType" element
                 */
                void xsetInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend invsAccType);
                
                /**
                 * Unsets the "InvsAccType" element
                 */
                void unsetInvsAccType();
                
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
                 * Gets the "CancelAmount" element
                 */
                java.math.BigDecimal getCancelAmount();
                
                /**
                 * Gets (as xml) the "CancelAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetCancelAmount();
                
                /**
                 * True if has "CancelAmount" element
                 */
                boolean isSetCancelAmount();
                
                /**
                 * Sets the "CancelAmount" element
                 */
                void setCancelAmount(java.math.BigDecimal cancelAmount);
                
                /**
                 * Sets (as xml) the "CancelAmount" element
                 */
                void xsetCancelAmount(tr.com.mkk.ksp.common.message.v0005.AmountType cancelAmount);
                
                /**
                 * Unsets the "CancelAmount" element
                 */
                void unsetCancelAmount();
                
                /**
                 * Gets the "BlockAmount" element
                 */
                java.math.BigDecimal getBlockAmount();
                
                /**
                 * Gets (as xml) the "BlockAmount" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AmountType xgetBlockAmount();
                
                /**
                 * True if has "BlockAmount" element
                 */
                boolean isSetBlockAmount();
                
                /**
                 * Sets the "BlockAmount" element
                 */
                void setBlockAmount(java.math.BigDecimal blockAmount);
                
                /**
                 * Sets (as xml) the "BlockAmount" element
                 */
                void xsetBlockAmount(tr.com.mkk.ksp.common.message.v0005.AmountType blockAmount);
                
                /**
                 * Unsets the "BlockAmount" element
                 */
                void unsetBlockAmount();
                
                /**
                 * Gets the "MaturityDate" element
                 */
                java.lang.String getMaturityDate();
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate();
                
                /**
                 * True if has "MaturityDate" element
                 */
                boolean isSetMaturityDate();
                
                /**
                 * Sets the "MaturityDate" element
                 */
                void setMaturityDate(java.lang.String maturityDate);
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate);
                
                /**
                 * Unsets the "MaturityDate" element
                 */
                void unsetMaturityDate();
                
                /**
                 * Gets the "CommissionRatio" element
                 */
                java.math.BigDecimal getCommissionRatio();
                
                /**
                 * Gets (as xml) the "CommissionRatio" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRatio();
                
                /**
                 * True if has "CommissionRatio" element
                 */
                boolean isSetCommissionRatio();
                
                /**
                 * Sets the "CommissionRatio" element
                 */
                void setCommissionRatio(java.math.BigDecimal commissionRatio);
                
                /**
                 * Sets (as xml) the "CommissionRatio" element
                 */
                void xsetCommissionRatio(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRatio);
                
                /**
                 * Unsets the "CommissionRatio" element
                 */
                void unsetCommissionRatio();
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PreOffer(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface PreOffer extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PreOffer.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("preoffer175aelemtype");
                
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
                 * Gets the "LendInstCode" element
                 */
                java.lang.String getLendInstCode();
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode();
                
                /**
                 * Sets the "LendInstCode" element
                 */
                void setLendInstCode(java.lang.String lendInstCode);
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode);
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                java.lang.String getLendInvsAccNo();
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo();
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                void setLendInvsAccNo(java.lang.String lendInvsAccNo);
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo);
                
                /**
                 * Gets the "LendInvsAccType" element
                 */
                java.lang.String getLendInvsAccType();
                
                /**
                 * Gets (as xml) the "LendInvsAccType" element
                 */
                tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetLendInvsAccType();
                
                /**
                 * Sets the "LendInvsAccType" element
                 */
                void setLendInvsAccType(java.lang.String lendInvsAccType);
                
                /**
                 * Sets (as xml) the "LendInvsAccType" element
                 */
                void xsetLendInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend lendInvsAccType);
                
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
                 * Gets the "MaturityDate" element
                 */
                java.lang.String getMaturityDate();
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate();
                
                /**
                 * Sets the "MaturityDate" element
                 */
                void setMaturityDate(java.lang.String maturityDate);
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOffer) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML MakeContractClose(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface MakeContractClose extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MakeContractClose.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("makecontractclose96a9elemtype");
                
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
                 * Gets the "ContractDate" element
                 */
                java.lang.String getContractDate();
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate();
                
                /**
                 * Sets the "ContractDate" element
                 */
                void setContractDate(java.lang.String contractDate);
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate);
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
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
                 * Gets the "BorrowInvsSubAccCode" element
                 */
                java.lang.String getBorrowInvsSubAccCode();
                
                /**
                 * Gets (as xml) the "BorrowInvsSubAccCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.SubAccountCode xgetBorrowInvsSubAccCode();
                
                /**
                 * Sets the "BorrowInvsSubAccCode" element
                 */
                void setBorrowInvsSubAccCode(java.lang.String borrowInvsSubAccCode);
                
                /**
                 * Sets (as xml) the "BorrowInvsSubAccCode" element
                 */
                void xsetBorrowInvsSubAccCode(tr.com.mkk.ksp.common.message.v0005.SubAccountCode borrowInvsSubAccCode);
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                java.lang.String getBorrowInstCode();
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode();
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                void setBorrowInstCode(java.lang.String borrowInstCode);
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode);
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                java.lang.String getBorrowInvsAccNo();
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo();
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo);
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo);
                
                /**
                 * Gets the "LendInstCode" element
                 */
                java.lang.String getLendInstCode();
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode();
                
                /**
                 * Sets the "LendInstCode" element
                 */
                void setLendInstCode(java.lang.String lendInstCode);
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode);
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                java.lang.String getLendInvsAccNo();
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo();
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                void setLendInvsAccNo(java.lang.String lendInvsAccNo);
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo);
                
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
                 * Gets the "CloseInfo" element
                 */
                java.lang.String getCloseInfo();
                
                /**
                 * Gets (as xml) the "CloseInfo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType xgetCloseInfo();
                
                /**
                 * Sets the "CloseInfo" element
                 */
                void setCloseInfo(java.lang.String closeInfo);
                
                /**
                 * Sets (as xml) the "CloseInfo" element
                 */
                void xsetCloseInfo(tr.com.mkk.ksp.common.message.v0005.LoanCloseInfoType closeInfo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.MakeContractClose) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PreDemandControl(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface PreDemandControl extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PreDemandControl.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("predemandcontrole990elemtype");
                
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
                 * Gets the "BorrowInstCode" element
                 */
                java.lang.String getBorrowInstCode();
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode();
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                void setBorrowInstCode(java.lang.String borrowInstCode);
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode);
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                java.lang.String getBorrowInvsAccNo();
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo();
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo);
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo);
                
                /**
                 * Gets the "BorrowInvsAccType" element
                 */
                java.lang.String getBorrowInvsAccType();
                
                /**
                 * Gets (as xml) the "BorrowInvsAccType" element
                 */
                tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend xgetBorrowInvsAccType();
                
                /**
                 * Sets the "BorrowInvsAccType" element
                 */
                void setBorrowInvsAccType(java.lang.String borrowInvsAccType);
                
                /**
                 * Sets (as xml) the "BorrowInvsAccType" element
                 */
                void xsetBorrowInvsAccType(tr.com.mkk.ksp.ohsp.message.od.v0005.AccClassTypeForLend borrowInvsAccType);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreDemandControl) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ContractIncreaseCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface ContractIncreaseCancel extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContractIncreaseCancel.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("contractincreasecancel006felemtype");
                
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
                 * Gets the "ContractDate" element
                 */
                java.lang.String getContractDate();
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate();
                
                /**
                 * Sets the "ContractDate" element
                 */
                void setContractDate(java.lang.String contractDate);
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate);
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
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
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncreaseCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ContractIncrease(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface ContractIncrease extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContractIncrease.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("contractincreased7d5elemtype");
                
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
                 * Gets the "ContractDate" element
                 */
                java.lang.String getContractDate();
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate();
                
                /**
                 * Sets the "ContractDate" element
                 */
                void setContractDate(java.lang.String contractDate);
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate);
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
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
                 * Gets the "LendInstCode" element
                 */
                java.lang.String getLendInstCode();
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode();
                
                /**
                 * Sets the "LendInstCode" element
                 */
                void setLendInstCode(java.lang.String lendInstCode);
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode);
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                java.lang.String getLendInvsAccNo();
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo();
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                void setLendInvsAccNo(java.lang.String lendInvsAccNo);
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo);
                
                /**
                 * Gets the "BorrowInstCode" element
                 */
                java.lang.String getBorrowInstCode();
                
                /**
                 * Gets (as xml) the "BorrowInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetBorrowInstCode();
                
                /**
                 * Sets the "BorrowInstCode" element
                 */
                void setBorrowInstCode(java.lang.String borrowInstCode);
                
                /**
                 * Sets (as xml) the "BorrowInstCode" element
                 */
                void xsetBorrowInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode borrowInstCode);
                
                /**
                 * Gets the "BorrowInvsAccNo" element
                 */
                java.lang.String getBorrowInvsAccNo();
                
                /**
                 * Gets (as xml) the "BorrowInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetBorrowInvsAccNo();
                
                /**
                 * Sets the "BorrowInvsAccNo" element
                 */
                void setBorrowInvsAccNo(java.lang.String borrowInvsAccNo);
                
                /**
                 * Sets (as xml) the "BorrowInvsAccNo" element
                 */
                void xsetBorrowInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber borrowInvsAccNo);
                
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
                 * Gets the "MaturityDate" element
                 */
                java.lang.String getMaturityDate();
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate();
                
                /**
                 * Sets the "MaturityDate" element
                 */
                void setMaturityDate(java.lang.String maturityDate);
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate);
                
                /**
                 * Gets the "CommissionRatio" element
                 */
                java.math.BigDecimal getCommissionRatio();
                
                /**
                 * Gets (as xml) the "CommissionRatio" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRatio();
                
                /**
                 * Sets the "CommissionRatio" element
                 */
                void setCommissionRatio(java.math.BigDecimal commissionRatio);
                
                /**
                 * Sets (as xml) the "CommissionRatio" element
                 */
                void xsetCommissionRatio(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRatio);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractIncrease) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML PreOfferCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface PreOfferCancel extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PreOfferCancel.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("preoffercancelc834elemtype");
                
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
                 * Gets the "LendInstCode" element
                 */
                java.lang.String getLendInstCode();
                
                /**
                 * Gets (as xml) the "LendInstCode" element
                 */
                tr.com.mkk.ksp.common.message.v0005.MemberCode xgetLendInstCode();
                
                /**
                 * Sets the "LendInstCode" element
                 */
                void setLendInstCode(java.lang.String lendInstCode);
                
                /**
                 * Sets (as xml) the "LendInstCode" element
                 */
                void xsetLendInstCode(tr.com.mkk.ksp.common.message.v0005.MemberCode lendInstCode);
                
                /**
                 * Gets the "LendInvsAccNo" element
                 */
                java.lang.String getLendInvsAccNo();
                
                /**
                 * Gets (as xml) the "LendInvsAccNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.AccountNumber xgetLendInvsAccNo();
                
                /**
                 * Sets the "LendInvsAccNo" element
                 */
                void setLendInvsAccNo(java.lang.String lendInvsAccNo);
                
                /**
                 * Sets (as xml) the "LendInvsAccNo" element
                 */
                void xsetLendInvsAccNo(tr.com.mkk.ksp.common.message.v0005.AccountNumber lendInvsAccNo);
                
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
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.PreOfferCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML ContractCancel(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface ContractCancel extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContractCancel.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("contractcancel2e8delemtype");
                
                /**
                 * Gets the "ContractDate" element
                 */
                java.lang.String getContractDate();
                
                /**
                 * Gets (as xml) the "ContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetContractDate();
                
                /**
                 * Sets the "ContractDate" element
                 */
                void setContractDate(java.lang.String contractDate);
                
                /**
                 * Sets (as xml) the "ContractDate" element
                 */
                void xsetContractDate(tr.com.mkk.ksp.common.message.v0005.DateType contractDate);
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
                /**
                 * A factory class with static methods for creating instances
                 * of this type.
                 */
                
                public static final class Factory
                {
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.ContractCancel) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML AccountRegistryInfos(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface AccountRegistryInfos extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountRegistryInfos.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("accountregistryinfos6efcelemtype");
                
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
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.AccountRegistryInfos) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * An XML RenewalContract(@http://ksp.mkk.com.tr/ohsp/message/OD/v0_005).
             *
             * This is a complex type.
             */
            public interface RenewalContract extends org.apache.xmlbeans.XmlObject
            {
                public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
                    org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RenewalContract.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA63A6FC053C59391609440FE724F52D3").resolveHandle("renewalcontract3b9belemtype");
                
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
                 * Gets the "RenewedContractNo" element
                 */
                java.math.BigDecimal getRenewedContractNo();
                
                /**
                 * Gets (as xml) the "RenewedContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetRenewedContractNo();
                
                /**
                 * True if has "RenewedContractNo" element
                 */
                boolean isSetRenewedContractNo();
                
                /**
                 * Sets the "RenewedContractNo" element
                 */
                void setRenewedContractNo(java.math.BigDecimal renewedContractNo);
                
                /**
                 * Sets (as xml) the "RenewedContractNo" element
                 */
                void xsetRenewedContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber renewedContractNo);
                
                /**
                 * Unsets the "RenewedContractNo" element
                 */
                void unsetRenewedContractNo();
                
                /**
                 * Gets the "RenewedContractDate" element
                 */
                java.lang.String getRenewedContractDate();
                
                /**
                 * Gets (as xml) the "RenewedContractDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetRenewedContractDate();
                
                /**
                 * True if has "RenewedContractDate" element
                 */
                boolean isSetRenewedContractDate();
                
                /**
                 * Sets the "RenewedContractDate" element
                 */
                void setRenewedContractDate(java.lang.String renewedContractDate);
                
                /**
                 * Sets (as xml) the "RenewedContractDate" element
                 */
                void xsetRenewedContractDate(tr.com.mkk.ksp.common.message.v0005.DateType renewedContractDate);
                
                /**
                 * Unsets the "RenewedContractDate" element
                 */
                void unsetRenewedContractDate();
                
                /**
                 * Gets the "ContractNo" element
                 */
                java.math.BigDecimal getContractNo();
                
                /**
                 * Gets (as xml) the "ContractNo" element
                 */
                tr.com.mkk.ksp.common.message.v0005.CRINumber xgetContractNo();
                
                /**
                 * True if has "ContractNo" element
                 */
                boolean isSetContractNo();
                
                /**
                 * Sets the "ContractNo" element
                 */
                void setContractNo(java.math.BigDecimal contractNo);
                
                /**
                 * Sets (as xml) the "ContractNo" element
                 */
                void xsetContractNo(tr.com.mkk.ksp.common.message.v0005.CRINumber contractNo);
                
                /**
                 * Unsets the "ContractNo" element
                 */
                void unsetContractNo();
                
                /**
                 * Gets the "ValueDate" element
                 */
                java.lang.String getValueDate();
                
                /**
                 * Gets (as xml) the "ValueDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetValueDate();
                
                /**
                 * True if has "ValueDate" element
                 */
                boolean isSetValueDate();
                
                /**
                 * Sets the "ValueDate" element
                 */
                void setValueDate(java.lang.String valueDate);
                
                /**
                 * Sets (as xml) the "ValueDate" element
                 */
                void xsetValueDate(tr.com.mkk.ksp.common.message.v0005.DateType valueDate);
                
                /**
                 * Unsets the "ValueDate" element
                 */
                void unsetValueDate();
                
                /**
                 * Gets the "MaturityDate" element
                 */
                java.lang.String getMaturityDate();
                
                /**
                 * Gets (as xml) the "MaturityDate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.DateType xgetMaturityDate();
                
                /**
                 * True if has "MaturityDate" element
                 */
                boolean isSetMaturityDate();
                
                /**
                 * Sets the "MaturityDate" element
                 */
                void setMaturityDate(java.lang.String maturityDate);
                
                /**
                 * Sets (as xml) the "MaturityDate" element
                 */
                void xsetMaturityDate(tr.com.mkk.ksp.common.message.v0005.DateType maturityDate);
                
                /**
                 * Unsets the "MaturityDate" element
                 */
                void unsetMaturityDate();
                
                /**
                 * Gets the "CommissionRate" element
                 */
                java.math.BigDecimal getCommissionRate();
                
                /**
                 * Gets (as xml) the "CommissionRate" element
                 */
                tr.com.mkk.ksp.common.message.v0005.ContractRatioType xgetCommissionRate();
                
                /**
                 * True if has "CommissionRate" element
                 */
                boolean isSetCommissionRate();
                
                /**
                 * Sets the "CommissionRate" element
                 */
                void setCommissionRate(java.math.BigDecimal commissionRate);
                
                /**
                 * Sets (as xml) the "CommissionRate" element
                 */
                void xsetCommissionRate(tr.com.mkk.ksp.common.message.v0005.ContractRatioType commissionRate);
                
                /**
                 * Unsets the "CommissionRate" element
                 */
                void unsetCommissionRate();
                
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
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract newInstance() {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                    
                    public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract newInstance(org.apache.xmlbeans.XmlOptions options) {
                      return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody.RenewalContract) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                    
                    private Factory() { } // No instance of this class allowed
                }
            }
            
            /**
             * A factory class with static methods for creating instances
             * of this type.
             */
            
            public static final class Factory
            {
                public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody newInstance() {
                  return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
                
                public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody newInstance(org.apache.xmlbeans.XmlOptions options) {
                  return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage.LoanBody) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
                
                private Factory() { } // No instance of this class allowed
            }
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage newInstance() {
              return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument.LoanMessage) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument newInstance() {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (tr.com.mkk.ksp.ohsp.message.od.v0005.LoanMessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
